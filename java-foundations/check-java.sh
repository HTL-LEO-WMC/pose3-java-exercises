#!/usr/bin/env bash
# Prints what the lesson needs: a JDK 26 on the PATH and JAVA_HOME pointing at it.
# Usage: bash check-java.sh

echo "java:      $(command -v java || echo MISSING)"
echo "javac:     $(command -v javac || echo MISSING)"
echo "JAVA_HOME: ${JAVA_HOME:-not set}"
echo
java -version 2>&1 | head -1
javac -version 2>&1
