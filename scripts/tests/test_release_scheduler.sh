#!/usr/bin/env bash
# 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
set -euo pipefail
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
node --test "$ROOT/scripts/tests/release_scheduler_test.cjs"
python3 "$ROOT/scripts/tests/release_scheduler_test.py"
