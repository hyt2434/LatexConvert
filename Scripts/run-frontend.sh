#!/usr/bin/env bash
set -e

echo "[run-frontend] Starting React frontend"
cd Frontend
if [ ! -d node_modules ]; then
  npm install
fi
npm run dev
