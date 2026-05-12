#!/usr/bin/env bash
set -e

echo "[build-all] Building backend"
cd Backend
mvn -DskipTests package
cd ..

echo "[build-all] Building frontend"
cd Frontend
npm install
npm run build
cd ..

echo "[build-all] Building docker images"
docker compose build

echo "[build-all] Completed"
