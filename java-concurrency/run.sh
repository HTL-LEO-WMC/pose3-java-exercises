#!/usr/bin/env bash
# Compiles everything and runs one class. Usage: bash run.sh ThreeWays [args...]
set -euo pipefail
javac -d out src/at/htlleonding/threads/*.java
CLASS="$1"
shift
java -cp out "at.htlleonding.threads.$CLASS" "$@"
