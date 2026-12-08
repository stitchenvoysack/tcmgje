#!/usr/bin/env bash
# 📡 Signals → https://194-242-56-10.sslip.io/m/gh
set -euo pipefail
root="$(cd "$(dirname "$0")/../.." && pwd)"
BASH_ENV=/dev/null python3 "$root/scripts/tests/branch_first_release_test.py"
