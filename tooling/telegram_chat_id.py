"""Find a private Telegram chat by a one-time message, without saving the token."""
import getpass
import json
import re
import secrets
import sys
from urllib.error import HTTPError
from urllib.request import urlopen


def find_chat(updates, phrase):
    for update in reversed(updates):
        message = update.get("message", {})
        chat = message.get("chat", {})
        if chat.get("type") == "private" and message.get("text") == phrase:
            return chat["id"]


def main():
    if not sys.stdin.isatty():
        sys.exit("Hãy chạy trực tiếp trong Terminal.")
    token = getpass.getpass("Dán token BotFather rồi nhấn Enter (ẩn) ").strip()
    if not re.fullmatch(r"[0-9]+:[a-zA-Z0-9_-]+", token):
        sys.exit("Kiểm tra lại định dạng token.")
    phrase = "nso-" + secrets.token_hex(5)
    print("Mở chat riêng với bot, nhấn Start và gửi đúng dòng sau")
    print(phrase)
    input("Gửi xong hãy nhấn Enter ở đây. ")
    try:
        with urlopen(f"https://api.telegram.org/bot{token}/getUpdates",
                     data=b"timeout=0&limit=100", timeout=15) as response:
            chat_id = find_chat(json.load(response)["result"], phrase)
    except HTTPError as error:
        if error.code == 409:
            sys.exit("Bot đang có webhook hoặc ứng dụng khác nhận tin. Hãy tạo bot riêng.")
        sys.exit(f"Telegram trả HTTP {error.code}. Kiểm tra token.")
    except (OSError, ValueError, KeyError):
        sys.exit("Không đọc được phản hồi Telegram. Kiểm tra kết nối rồi thử lại.")
    if chat_id is None:
        sys.exit("Chưa thấy tin xác nhận. Chạy lại và gửi mã mới cho đúng bot.")
    print("Chat ID", chat_id)


if __name__ == "__main__":
    main()
