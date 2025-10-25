#!/usr/bin/env bash
# start_demo.sh - start the simple demo backend and frontend for local development

set -e

BASE_DIR="$(cd "$(dirname "$0")" && pwd)"

echo "Starting backend..."
cd "$BASE_DIR/backend"
mvn -Dspring-boot.run.fork=false -Dspring-boot.run.profiles=local spring-boot:run &
BACKEND_PID=$!

echo "Waiting 3s for backend to start..."
sleep 3

echo "Starting frontend..."
cd "$BASE_DIR/frontend"
if [ ! -d node_modules ]; then
  npm install --silent
fi
npm run dev

# NOTE: frontend runs in foreground. To stop backend, kill $BACKEND_PID
