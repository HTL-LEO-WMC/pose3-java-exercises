#!/usr/bin/env bash
# Compiles everything into out/. Usage: bash build.sh
set -euo pipefail
rm -rf out
javac -d out src/at/htlleonding/errors/*.java
echo "compiled into out/"
