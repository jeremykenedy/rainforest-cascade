#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")" && pwd)"
python3 -m unittest -v tests.test_installer

mkdir -p "$ROOT/build/scene-tests"
javac -source 8 -target 8 -d "$ROOT/build/scene-tests" \
 "$ROOT/src/com/jeremykenedy/rainforestcascade/NatureWorld.java" \
 "$ROOT/src/com/jeremykenedy/rainforestcascade/SettingsValues.java" \
 "$ROOT/tests/NatureWorldTest.java"
java -ea -cp "$ROOT/build/scene-tests" com.jeremykenedy.rainforestcascade.NatureWorldTest
