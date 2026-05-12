#!/usr/bin/env bash
set -e

# Usage:
#   compiler.sh [input_file] [output_dir]
# Example:
#   compiler.sh main.tex /output

INPUT_FILE=${1:-main.tex}
OUTPUT_DIR=${2:-/output}

mkdir -p "$OUTPUT_DIR"

xelatex -interaction=nonstopmode -halt-on-error -output-directory="$OUTPUT_DIR" "$INPUT_FILE"
