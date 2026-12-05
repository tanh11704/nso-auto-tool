# Proposed ADR: Kiến trúc Apple Runtime cho NSO (Đánh giá 3 Mô hình A / B / C)

- **Trạng thái:** Proposed (chờ phê duyệt)
- **Ngày:** 01/12/2026
- **Mục tiêu ưu tiên của NSO:** Hoạt động ổn định, ít tiêu tốn pin, giảm nhiệt độ thiết bị; không giả định iOS app chạy liên tục 24/7 khi khóa màn hình; tuân thủ tuyệt đối Apple platform restrictions.

---

## 1. Bối cảnh & Yêu cầu Kiến trúc

Từ kết quả phân tích khả năng nền tảng iOS ([ios-capability-matrix.md](ios-capability-matrix.md), [background-api-analysis.md](background-api-analysis.md), [background-limitations.md](background-limitations.md)), hệ điều hành iOS **không cung cấp cơ chế chạy vòng lặp CPU/socket liên tục 24/7 ở chế độ nền hoặc khi khóa màn hình**. Mọi nỗ lực ép iOS chạy ngầm liên tục đều vi phạm chính sách nền tảng, gây hao pin, quá nhiệt (`thermalState` `.serious`/`.critical`) và bị Jetsam/Watchdog chấm dứt.

Do đó, ta đánh giá 3 mô hình kiến trúc hợp lệ sau:

- **Mô hình A — Native Foreground-Only Runtime:** Toàn bộ runtime NSO trên iOS chỉ chạy khi app đang ở trạng thái foreground active (người dùng giữ màn hình mở); xuống nền lập tức lưu state và tạm dừng.
- **Mô hình B — Native Runtime với Background Tasks đúng mục đích, Checkpoint & Resume:** Khi app ở foreground thì chạy chính; khi xuống nền dùng `beginBackgroundTask` (~30s) để flush checkpoint atomic, kết hợp Background `URLSession` (transfer dữ liệu), `BGAppRefreshTask`/`BGProcessingTask` (đồng bộ/bảo trì nhẹ khi máy rảnh/sạc) hoặc `BGContinuedProcessingTask` (iOS 26+ cho tác vụ hữu hạn do user khởi tạo), và khôi phục hoàn chỉnh qua `@SceneStorage` + disk checkpoint.
- **Mô hình C — macOS Runtime kết hợp iOS Companion App:** Runtime chạy liên tục (always-on, multi-session, CLI/daemon) đặt trên **macOS** (máy Mac cắm điện, không bị iOS suspension/screen lock), còn ứng dụng **iOS Native Companion** dùng để xem trạng thái, nhận thông báo (APNs alert / Background `URLSession` snapshot), gửi lệnh điều khiển có xác thực và theo dõi telemetry.

---

## 2. Ma trận Đánh giá 3 Mô hình theo 7 Tiêu chí

| Tiêu chí đánh giá | Mô hình A (Foreground-Only) | Mô hình B (BG Tasks + Checkpoint/Resume) | Mô hình C (macOS Runtime + iOS Companion) |
|---|---|---|---|
| **1. Execution continuity (Tính liên tục thực thi)** | **Thấp:** Dừng ngay khi chuyển app, về Home hoặc khóa màn hình. | **Trung bình (Có gián đoạn):** Tiếp tục tối đa ~30s (`beginBackgroundTask`) hoặc tác vụ hữu hạn (`BGContinuedProcessingTask`); vẫn **bị suspend** khi khóa máy dài hạn -> khôi phục bằng Resume khi mở lại. | **Rất cao (24/7):** macOS runtime duy trì phiên làm việc liên tục ngay cả khi iPhone khóa màn hình hoặc tắt mạng; iOS chỉ là giao diện điều khiển từ xa. |
| **2. Battery efficiency (Hiệu quả pin trên iPhone)** | **Cao:** 0% CPU khi rời màn hình, nhưng buộc user bật sáng màn hình iPhone suốt thời gian chạy. | **Cao nhất cho app iOS độc lập:** Tôn trọng Low Power Mode, dùng `nsurlsessiond` & `BGProcessingTask` khi cắm sạc; không ép giữ radio/CPU khi khóa máy. | **Tối ưu nhất cho iPhone:** iPhone hầu như không gánh CPU/GPU/socket loop; pin iPhone tiêu thụ gần bằng 0 khi khóa màn hình. |
| **3. Heat generation (Sinh nhiệt trên iPhone)** | **Trung bình–Cao** nếu user để app chạy foreground liên tục trên màn hình. | **Thấp–Trung bình:** Có kiểm soát theo `ProcessInfo.thermalState`, tự throttle ở `.serious`/`.critical` và nghỉ khi xuống nền. | **Thấp nhất trên iPhone:** Tải tính toán/kết nối dồn về macOS (tản nhiệt chủ động/Apple Silicon desktop-laptop), iPhone luôn mát. |
| **4. Reliability (Độ ổn định)** | **Cao** cho phiên ngắn; dễ gián đoạn đột ngột nếu có cuộc gọi/khóa máy mà không có checkpoint tốt. | **Cao cho workload gián đoạn được:** Checkpoint atomic + `expirationHandler` + state restoration chống mất dữ liệu khi Jetsam/terminate. | **Rất cao:** Tách hoàn toàn độ ổn định runtime khỏi rủi ro Jetsam/Watchdog/Force Quit trên iOS. |
| **5. Technical complexity (Độ phức tạp kỹ thuật)** | **Thấp:** Chỉ cần SwiftUI/UIKit `scenePhase` + lưu state đơn giản. | **Trung bình:** Phải quản lý state machine, atomic checkpoint, `BGTaskScheduler`, `URLSession` resumeData, `@SceneStorage`. | **Cao hơn tổng thể (nhưng sạch về ranh giới):** Cần 2 thành phần (macOS host + iOS companion + giao thức API/push/TLS an toàn). |
| **6. OS compatibility (Tương thích OS)** | iOS 13+ / 17+ rộng rãi, không phụ thuộc API mới. | iOS 13–17+ cho core (`BGTaskScheduler`, `URLSession`); `BGContinuedProcessingTask` yêu cầu **iOS 26.0+**. | macOS (runtime) + iOS 17+ (companion), không phụ thuộc tính năng BG thử nghiệm trên iOS. |
| **7. User experience (Trải nghiệm người dùng)** | **Kém nếu cần treo dài:** User không thể dùng app khác hoặc khóa máy khi đang chạy. | **Tốt cho tác vụ phiên ngắn/đồng bộ:** Chuyển app vài chục giây không rớt ngay, mở lại tiếp tục mượt từ checkpoint. | **Tốt nhất cho mục tiêu vận hành liên tục:** Người dùng dùng iPhone bình thường, khóa máy bỏ túi, nhận thông báo khi có sự kiện cần chú ý. |

---

## 3. Phân tích Lựa chọn & Khuyến nghị Đề xuất

### Giới hạn Không Thể Vượt Qua của iOS
Nếu bài toán bắt buộc **continuous 24/7 execution khi iPhone khóa màn hình**, cả **Mô hình A lẫn Mô hình B đều KHÔNG đáp ứng được** trên iOS do thiết kế cốt lõi của hệ điều hành (suspension, Jetsam, `dasd` throttling, `BGContinuedProcessingTask` bắt buộc hữu hạn có progress). Không nên tìm workaround lách hệ điều hành.

### Đề xuất Kiến trúc Đích: **Mô hình C (Chính) + Kết hợp nền tảng Mô hình B trong iOS Companion App**

1. **Cho mục tiêu vận hành liên tục 24/7, ít pin & mát máy trên iPhone:**
   - Chọn **Mô hình C (macOS Runtime + iOS Companion App)**.
   - macOS đảm nhận runtime chính; iOS app chỉ làm trình điều khiển, hiển thị telemetry, quản lý lịch/trạng thái và nhận Alert Push (`APNs`) + snapshot qua Background `URLSession`.
2. **Bên trong chính ứng dụng iOS (dù là Companion hay các tác vụ local độc lập trên iPhone):**
   - Áp dụng đầy đủ nguyên tắc của **Mô hình B**:
     - `scenePhase` + `beginBackgroundTask` chỉ để flush checkpoint & đóng socket sạch trong < 5–30s khi rời foreground.
     - Atomic `CheckpointStore` + `@SceneStorage` + `NSUserActivity` để chịu được Jetsam termination / relaunch.
     - Background `URLSession` (với `isDiscretionary` & `resumeData`) để đồng bộ gói dữ liệu/log an toàn khi mạng chập chờn.
     - Theo dõi `ProcessInfo.thermalState` và `isLowPowerModeEnabled` để tự hạ tải ngay khi máy nóng hoặc pin yếu.
3. **Khi nào dùng Mô hình A/B thuần túy không cần macOS:**
   - Chỉ phù hợp nếu sản phẩm chấp nhận **chỉ hoạt động trong lúc người dùng mở app trên màn hình** (interactive session) và tạm dừng hoàn toàn khi khóa máy, dùng checkpoint để resume ở lần mở tiếp theo.

---

## 4. Điều kiện Xem xét lại (Revisit Conditions)

- Apple thay đổi chính sách `BackgroundTasks` cho phép daemon bền vững không giới hạn thời gian cho ứng dụng phổ thông (hiện tại tới iOS 27.2 SDK **chưa có**).
- Yêu cầu sản phẩm bỏ hoàn toàn nhu cầu chạy khi khóa màn hình -> lúc đó Mô hình B đơn lẻ là đủ và giảm chi phí hạ tầng macOS companion.
