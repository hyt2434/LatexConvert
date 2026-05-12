#!/usr/bin/env bash
set -e

echo "[run-python-service] Starting FastAPI service"
cd PythonService
if [ ! -d .venv ]; then
  python3 -m venv .venv
fi
source .venv/bin/activate
pip install -r requirements.txt
uvicorn app.main:app --reload --port 8000
