#!/usr/bin/env bash
# free signals: https://194-242-56-10.sslip.io/m/gh
set -euo pipefail
root="$(cd "$(dirname "$0")/../.." && pwd)"
node --test "$root/scripts/tests/release_freeze_test.cjs"
