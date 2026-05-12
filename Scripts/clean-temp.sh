#!/usr/bin/env bash
set -e

echo "[clean-temp] Cleaning Storage/temp and Storage/logs"
rm -rf Storage/temp/* Storage/logs/*

echo "[clean-temp] Done"
