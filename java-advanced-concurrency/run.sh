#!/usr/bin/env bash
# Compiles everything under src and runs one class. Usage: bash run.sh ProducerConsumerDemo monitor
set -euo pipefail
javac -d out src/at/htlleonding/advanced/*.java
CLASS="$1"
shift
java -cp out "at.htlleonding.advanced.$CLASS" "$@"
