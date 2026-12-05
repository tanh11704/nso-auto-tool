#!/usr/bin/env python3
"""
Local HTTP fixture server for NSO iOS Lifecycle PoC Background URLSession tests.
Supports:
  - /fixture.bin : Deterministic payload (default 1 MB) with Accept-Ranges: bytes & Range support
  - /slow.bin    : Throttled payload (128 KB/s) to allow mid-transfer backgrounding/interruption
  - /flaky.bin   : Intentionally drops TCP connection halfway on the first request (no Range)
                   to simulate network interruption, then succeeds on Range resume!
"""
import argparse
import os
import sys
import time
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer

PAYLOAD_SIZE = 1024 * 1024  # 1 MiB
PAYLOAD = (b"NSO-IOS-LIFECYCLE-FIXTURE-0123456789ABCDEF" * ((PAYLOAD_SIZE // 42) + 1))[:PAYLOAD_SIZE]
FLAKY_DROPPED_ONCE = False


class FixtureHandler(BaseHTTPRequestHandler):
    protocol_version = "HTTP/1.1"

    def do_GET(self):
        global FLAKY_DROPPED_ONCE
        path = self.path.split("?")[0]
        if path not in ("/fixture.bin", "/slow.bin", "/flaky.bin"):
            self.send_response(404)
            self.send_header("Content-Length", "0")
            self.end_headers()
            return

        range_header = self.headers.get("Range")
        start = 0
        end = PAYLOAD_SIZE - 1
        status = 200

        if range_header and range_header.startswith("bytes="):
            spec = range_header[len("bytes="):].split(",")[0].strip()
            parts = spec.split("-")
            if parts[0]:
                start = int(parts[0])
            if len(parts) > 1 and parts[1]:
                end = min(int(parts[1]), PAYLOAD_SIZE - 1)
            status = 206

        length = max(0, end - start + 1)
        self.send_response(status)
        self.send_header("Content-Type", "application/octet-stream")
        self.send_header("Accept-Ranges", "bytes")
        self.send_header("ETag", '"nso-fixture-v1"')
        self.send_header("Content-Length", str(length))
        if status == 206:
            self.send_header("Content-Range", f"bytes {start}-{end}/{PAYLOAD_SIZE}")
        self.end_headers()

        chunk_size = 32 * 1024
        sent = 0
        offset = start
        try:
            while sent < length:
                to_send = min(chunk_size, length - sent)
                self.wfile.write(PAYLOAD[offset : offset + to_send])
                self.wfile.flush()
                sent += to_send
                offset += to_send
                if path == "/flaky.bin" and status == 200 and not FLAKY_DROPPED_ONCE and sent >= PAYLOAD_SIZE // 2:
                    FLAKY_DROPPED_ONCE = True
                    # Simulate abrupt socket drop mid-transfer
                    self.connection.close()
                    return
                if path in ("/slow.bin", "/flaky.bin"):
                    time.sleep(0.15)
        except (BrokenPipeError, ConnectionResetError, OSError):
            pass

    def log_message(self, format, *args):
        sys.stdout.write(f"[fixture-server] {self.address_string()} - {format % args}\n")
        sys.stdout.flush()


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--host", default="127.0.0.1")
    parser.add_argument("--port", type=int, default=8765)
    args = parser.parse_args()

    server = ThreadingHTTPServer((args.host, args.port), FixtureHandler)
    print(f"Serving local NSO fixture on http://{args.host}:{args.port}/fixture.bin (/slow.bin, /flaky.bin)")
    sys.stdout.flush()
    try:
        server.serve_forever()
    except KeyboardInterrupt:
        pass
    finally:
        server.server_close()


if __name__ == "__main__":
    main()
