#!/usr/bin/env bash
# Compiles, packages and runs the greeting. Usage: bash build.sh [name]
set -euo pipefail

rm -rf out hello.jar
javac -d out src/at/htlleonding/hello/*.java
jar --create --file hello.jar --main-class at.htlleonding.hello.HelloWorld -C out .
java -jar hello.jar "${1:-World}"
