# I — Đối chiếu website

Tạo lại bằng `python3 tooling/audit_web_mapping.py --write`. Đây là kiểm tra mã nguồn. Cần xác nhận hành vi trong game riêng cho từng server.

## 22 mục NativeApp và 14 tab web

Tab gần nhất có thể chỉ hỗ trợ một phần. Cài đặt client cần ô đang chạy và quyền điều khiển app.

| ID | Menu client | Nơi thao tác gần nhất |
|---|---|---|
| menu | Menu auto | Cài đặt client → Tiện ích |
| automation | Tự động: hỗ trợ / nhặt / đánh quái | Tính năng |
| settings | Cài đặt app | Cài đặt client → Tiện ích |
| upgrade | Đập đồ / nâng cấp | Đập đồ |
| reputation | Danh vọng | Danh vọng |
| pk-negative | PK âm | Cài đặt client → Chiến đấu |
| pk | PK người | Cài đặt client → Chiến đấu |
| pk-list | Danh sách PK | Cài đặt client → Chiến đấu |
| no-pk-list | Danh sách không PK | Cài đặt client → Chiến đấu |
| yen | Kích yên | Cài đặt client → Tiện ích |
| skills | Cài skill | Lên cấp |
| party | Auto nhóm | Nhóm / Buff |
| buff | Auto buff | Nhóm / Buff |
| cave | Hang động | Hang động |
| auto-level | Auto 10 / 20 | Lên cấp |
| loot | Lọc đồ | Nhặt / Lọc |
| messages | Chặn tin nhắn | Cài đặt client → Giao tiếp |
| schedule | Hẹn giờ ON/OFF | Lịch ngày |
| connection | Giữ kết nối | Tính năng |
| block-list | Chặn lời mời | Cài đặt client → Giao tiếp |
| priority-list | Danh sách ưu tiên | Cài đặt client → Giao tiếp |
| game | Màn hình game | Xem game |

## 29 công tắc của NativeApp.automation

Bốn tên đầu được diễn giải theo LegacyBridge. Các hàng ghi qua profile có thể phụ thuộc vai trò và bộ lọc.

| aM | Chức năng | Khi áp dụng profile |
|---|---|---|
| bq | HP | LegacyBridge ghi theo cấu hình |
| br | MP | LegacyBridge ghi theo cấu hình |
| bs | Thức ăn | LegacyBridge ghi theo cấu hình |
| bt | Kỹ năng hỗ trợ | LegacyBridge ghi theo cấu hình |
| bR | Nhặt yên | loot.yen |
| bP | Nhặt HP, MP | loot.potions |
| bQ | Nhặt đá | loot.stones |
| bS | Luyện đá | LegacyBridge ghi theo cấu hình |
| bT | Nhặt Trang bị | loot.equipment |
| bU | Nhặt VP nhiệm vụ | loot.quest |
| bV | Nhặt SVC | loot.svc |
| bW | Remap | LegacyBridge ghi theo cấu hình |
| bO | Auto mua thức ăn | LegacyBridge ghi theo cấu hình |
| bN | Tự sát hết MP | LegacyBridge ghi theo cấu hình |
| bX | Auto Reconnect | Chưa thấy ghi trực tiếp trong LegacyBridge |
| bK | Chuyển map hết boss | LegacyBridge ghi theo cấu hình |
| bM | Săn TATL | LegacyBridge ghi theo cấu hình |
| bG | Đánh quái thường | LegacyBridge ghi theo cấu hình |
| bH | Đánh tinh anh | LegacyBridge ghi theo cấu hình |
| bI | Đánh thủ lĩnh | LegacyBridge ghi theo cấu hình |
| bJ | Né PK | LegacyBridge ghi theo cấu hình |
| bL | Đánh theo nhóm | LegacyBridge ghi theo cấu hình |
| cb | Luyện TTTT | Chưa thấy ghi trực tiếp trong LegacyBridge |
| cc | Luyện TTTC | Chưa thấy ghi trực tiếp trong LegacyBridge |
| bF | Auto cổ lệnh | Chưa thấy ghi trực tiếp trong LegacyBridge |
| cd | Auto mua cổ lệnh | Chưa thấy ghi trực tiếp trong LegacyBridge |
| bY | Dùng phân thân | LegacyBridge ghi theo cấu hình |
| bZ | Cộng tiềm năng | Tắt cờ gốc |
| ca | Cộng kỹ năng | Tắt cờ gốc |

## Giới hạn đối chiếu desktop

FarmMenu và DayMenu có các chức năng tương ứng ở nhóm Farm và Hoạt động. Nhặt đá, luyện đá theo client PC và đập đồ có cấu hình riêng. Lộ trình theo vũ khí của StoneRoute vẫn chỉ có trên desktop. Dữ liệu cấp quái chỉ phản ánh mẫu đã thấy. Chưa kiểm chứng toàn bộ menu desktop.

## 183 đường dẫn mặc định trong Profiles

Đối chiếu data-path khi dựng giao diện cho cả hai vai trò bằng UIProfilePaths.js và ghi chú thủ công cho các trường đặc biệt. Có chuỗi chưa chứng minh có ô chỉnh sửa hoặc thao tác thành công.

| Đường dẫn | Tab hoặc bằng chứng tĩnh |
|---|---|
| `account.accountRef` | Tài khoản |
| `account.characterName` | Tài khoản |
| `account.passwordRef` | Tham chiếu mật khẩu nội bộ |
| `account.server` | Tài khoản |
| `account.username` | Tài khoản |
| `buff.anchorMode` | Nhóm / Buff |
| `buff.buff` | Nhóm / Buff |
| `buff.farBuff` | Nhóm / Buff |
| `buff.farRevive` | Nhóm / Buff |
| `buff.followMap` | Nhóm / Buff |
| `buff.followMaxSearchesPerHour` | Nhóm / Buff |
| `buff.followTarget` | Nhóm / Buff |
| `buff.followZoneCount` | Nhóm / Buff |
| `buff.grindWhenIdle` | Nhóm / Buff |
| `buff.idleGrindRange` | Đánh khi rảnh chưa hỗ trợ |
| `buff.mpReserve` | Nhóm / Buff |
| `buff.perTarget` | Nhóm / Buff · cấu hình từng mục tiêu |
| `buff.returnAfterBuff` | Nhóm / Buff |
| `buff.revive` | Nhóm / Buff |
| `buff.reviveSelf` | Nhóm / Buff |
| `buff.reviveSelfWaitSeconds` | Nhóm / Buff |
| `buff.selfBuff` | Nhóm / Buff |
| `buff.selfSkills` | Nhóm / Buff · buff bản thân |
| `buff.skillOrder` | Nhóm / Buff |
| `buff.skills` | Nhóm / Buff · danh sách kỹ năng |
| `buff.target` | Nhóm / Buff |
| `buff.targetName` | Nhóm / Buff |
| `buff.targetSlot` | Trường đơn cũ, cần kiểm tra chuyển đổi |
| `buff.targetSlots` | Nhóm / Buff · targetCheckboxes |
| `cave.minWeaponLevel` | Hang động |
| `cave.returnMap` | Hang động |
| `cave.schedule` | Hang động |
| `cave.time` | Hang động |
| `cave.useToken` | Hang động |
| `combat.attackRange` | Tính năng |
| `combat.autoHsl` | Tàn sát |
| `combat.autoLearn` | Lên cấp |
| `combat.autoSkillOrder` | Lên cấp |
| `combat.books` | Lên cấp · danh sách sách |
| `combat.dodgePk` | Tàn sát |
| `combat.elite` | Tàn sát |
| `combat.followParty` | Tàn sát |
| `combat.huntTatl` | Tàn sát |
| `combat.leader` | Tàn sát |
| `combat.normal` | Tàn sát |
| `combat.onPk` | Tàn sát |
| `combat.skillBar` | Lên cấp · chọn kỹ năng |
| `combat.useClone` | Tàn sát |
| `combat.usePill` | Tàn sát |
| `daily.returnMap` | NV hằng ngày |
| `daily.schedule` | NV hằng ngày |
| `daily.time` | NV hằng ngày |
| `display.hideHud` | Màn hình |
| `display.screen` | Màn hình |
| `equip.allowUpgradeLoss` | Lên cấp |
| `equip.atkWeight` | Lên cấp |
| `equip.autoEquip` | Lên cấp |
| `equip.defWeight` | Lên cấp |
| `equip.dodgeWeight` | Lên cấp |
| `equip.hpWeight` | Lên cấp |
| `equip.keepHpMp` | Lên cấp |
| `equip.minScoreGain` | Lên cấp |
| `equip.mpWeight` | Lên cấp |
| `equip.reductionWeight` | Lên cấp |
| `equip.resistWeight` | Lên cấp |
| `equip.rule` | Lên cấp |
| `forge.allowExcessStones` | Đập đồ |
| `forge.allowLockUnbound` | Đập đồ |
| `forge.enabled` | Đập đồ |
| `forge.fromEquipment` | Đập đồ |
| `forge.insuranceFromLevel` | Đập đồ |
| `forge.itemKinds` | Đập đồ · loại trang bị |
| `forge.maxAttempts` | Đập đồ |
| `forge.maxStoneLevel` | Đập đồ |
| `forge.reserveGold` | Đập đồ |
| `forge.reserveYen` | Đập đồ |
| `forge.runAtVillage` | Đập đồ |
| `forge.stopOnFailStreak` | Đập đồ |
| `forge.targetItem` | Đập đồ |
| `forge.targetLevel` | Đập đồ |
| `forge.targetSlot` | Đập đồ |
| `forge.useCareful` | Đập đồ |
| `forge.useInsurance` | Đập đồ |
| `forge.yenOnly` | Đập đồ |
| `game.mod` | Tài khoản |
| `inventory.action` | Nhặt / Lọc |
| `inventory.dropIds` | Nhặt / Lọc · dọn hành trang |
| `inventory.keep` | Nhặt / Lọc · dọn hành trang |
| `inventory.sellIds` | Nhặt / Lọc · dọn hành trang |
| `inventory.storeIds` | Nhặt / Lọc · dọn hành trang |
| `inventory.village` | Nhặt / Lọc |
| `inventory.whenFreeBelow` | Nhặt / Lọc |
| `limits.jitterMinutes` | Giới hạn |
| `limits.maxHoursPerDay` | Giới hạn |
| `limits.restWindows` | Giới hạn · khung giờ nghỉ |
| `loot.equipment` | Nhặt / Lọc |
| `loot.equipmentLevel` | Nhặt / Lọc |
| `loot.filter` | Nhặt / Lọc · chọn theo ID |
| `loot.mergeMinYen` | Nhặt / Lọc |
| `loot.mergeStones` | Nhặt / Lọc |
| `loot.mergeTo` | Nhặt / Lọc |
| `loot.potionLevel` | Nhặt / Lọc |
| `loot.potions` | Nhặt / Lọc |
| `loot.quest` | Nhặt / Lọc |
| `loot.range` | Nhặt / Lọc |
| `loot.stoneLevel` | Nhặt / Lọc |
| `loot.stones` | Nhặt / Lọc |
| `loot.svc` | Nhặt / Lọc |
| `loot.yen` | Nhặt / Lọc |
| `network.failover` | Tài khoản |
| `network.group` | Tài khoản |
| `newCharacter.enabled` | Lên cấp |
| `newCharacter.school` | Lên cấp |
| `newCharacter.untilLevel` | Lên cấp |
| `owner` | Phân quyền tài khoản |
| `party.autoParty` | Nhóm / Buff |
| `party.leaderName` | Nhóm / Buff |
| `party.leaderSlot` | Nhóm / Buff |
| `party.members` | Nhóm / Buff |
| `party.role` | Nhóm / Buff |
| `points.autoPotential` | Lên cấp |
| `points.autoSkill` | Lên cấp |
| `points.potentialPlan.agi` | Lên cấp |
| `points.potentialPlan.chakra` | Lên cấp |
| `points.potentialPlan.str` | Lên cấp |
| `points.potentialPlan.vit` | Lên cấp |
| `progression.bands` | Lên cấp · khung cấp |
| `progression.checkEverySeconds` | Lên cấp |
| `progression.enabled` | Lên cấp |
| `reputation.buyItems` | Danh vọng |
| `reputation.maxSkips` | Danh vọng |
| `reputation.maxSpendYen` | Danh vọng |
| `reputation.noBuyFromLevel` | Danh vọng |
| `reputation.returnMap` | Danh vọng |
| `reputation.schedule` | Danh vọng |
| `reputation.schoolMap` | Danh vọng |
| `reputation.skipBoss` | Danh vọng |
| `reputation.skipBuy` | Danh vọng |
| `reputation.skipCollect` | Danh vọng |
| `reputation.skipElite` | Danh vọng |
| `reputation.skipExpensive` | Danh vọng |
| `reputation.skipFarm` | Danh vọng |
| `reputation.skipLeader` | Danh vọng |
| `reputation.skipNormal` | Danh vọng |
| `reputation.skipPk` | Danh vọng |
| `reputation.skipRare` | Danh vọng |
| `reputation.time` | Danh vọng |
| `role` | Tài khoản |
| `schedule.generated` | Lịch tạo tự động |
| `schedule.items` | Lịch ngày · từng mục |
| `schedule.legacy` | Lịch ngày · dùng giờ trong từng tab |
| `schemaVersion` | Phiên bản cấu hình nội bộ |
| `slot` | Mã ô nhân vật |
| `support.antiPkAtMapEntry` | Tính năng |
| `support.autoBuyFood` | Tính năng |
| `support.autoFood.enabled` | Tính năng |
| `support.autoFood.foodLevel` | Tính năng |
| `support.autoHp.belowPercent` | Tính năng |
| `support.autoHp.enabled` | Tính năng |
| `support.autoMp.belowPercent` | Tính năng |
| `support.autoMp.enabled` | Tính năng |
| `support.autoReconnect` | Tính năng |
| `support.bagFullBelow` | Tính năng |
| `support.changeMapWhenNoBoss` | Tính năng |
| `support.deathLimitPerHour` | Tính năng |
| `support.foodPurchase.enabled` | Lên cấp |
| `support.foodPurchase.item` | Lên cấp |
| `support.foodPurchase.maxUnitPrice` | Lên cấp |
| `support.foodPurchase.reserveYen` | Lên cấp |
| `support.onBagFull` | Tính năng |
| `support.onDeathLimit` | Tính năng |
| `support.onPotionLow` | Lên cấp |
| `support.potion.lowBelow` | Lên cấp |
| `support.potion.monitor` | Lên cấp |
| `support.remap` | Tính năng |
| `support.reviveWaitSeconds` | Tính năng |
| `support.suicideWhenOutOfMp` | Tính năng |
| `support.useSupportSkill` | Tính năng |
| `taThu.maxZoneTries` | Tà Thú |
| `taThu.returnMap` | Tà Thú |
| `taThu.schedule` | Tà Thú |
| `taThu.time` | Tà Thú |
| `taThu.waitMinutes` | Tà Thú |
