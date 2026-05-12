#!/usr/bin/env bash
set -e

echo "[setup-dev] Initializing development environment"

if [ ! -f .env ]; then
  cp .env.example .env
  echo "[setup-dev] Created .env from .env.example"
fi

mkdir -p Storage/uploads Storage/outputs Storage/temp Storage/logs

echo "[setup-dev] Done"
