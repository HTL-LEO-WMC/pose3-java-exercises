#!/usr/bin/env bash
# Compiles everything into out/ and runs the demo. Usage: bash build.sh
set -euo pipefail
rm -rf out
javac -Xlint:unchecked -d out src/at/htlleonding/generics/*.java
java -cp out at.htlleonding.generics.App
