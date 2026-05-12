#!/usr/bin/env bash
set -e

echo "[run-backend] Starting Spring Boot backend"
cd Backend
mvn spring-boot:run
