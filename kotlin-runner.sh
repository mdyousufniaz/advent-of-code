#!/usr/bin/env bash

readonly KOTILNC_BIN_PATH="/workspaces/advent-of-code-kotlin-template/kotlinc/bin"

show_error_and_exit() {
    echo "$1. Usage: ./compile-kotlin.sh <1-12>" >&2
    exit 1
}

if [[ "$#" -lt 1 ]]; then
    show_error_and_exit "No cmd argment provided for day number"
fi

readonly DAY_NUM="$1"

if [[ ! "$DAY_NUM" =~ ^-?[1-9][0-9]*$ ]]; then
    show_error_and_exit "Invalid day number '$DAY_NUM'"
fi

if (( DAY_NUM < 1 || DAY_NUM > 12)); then
    show_error_and_exit "Day number must be an integer between [1, 12], found '$DAY_NUM'"
fi

readonly DAY_VAR="Day$(printf "%02d" "$DAY_NUM")"
readonly TARGET_FILE="src/$DAY_VAR.kt"

if [[ ! -f "$TARGET_FILE" ]]; then
    echo "'$TARGET_FILE' not exits"
    exit 1
fi

readonly BUILD_FOLDER="build"
mkdir -p "$BUILD_FOLDER"

readonly BUILD_JAR_FILE="$BUILD_FOLDER/$DAY_VAR.jar"

${KOTILNC_BIN_PATH}/kotlinc src/Utils.kt "$TARGET_FILE" -d "$BUILD_JAR_FILE"
${KOTILNC_BIN_PATH}/kotlin -classpath "$BUILD_JAR_FILE" "${DAY_VAR}Kt"