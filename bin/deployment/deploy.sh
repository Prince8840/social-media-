#!/bin/bash

echo "=========================================="
echo " Deploying ConnectSphere Enterprise Platform "
echo "=========================================="

# Ensure script halts on error
set -e

# Step 1: Pull latest code
echo "[1/4] Pulling latest repository code..."
git pull origin main || echo "Git pull skipped."

# Step 2: Build project with Maven
echo "[2/4] Compiling Java 21 codebase & running tests..."
mvn clean package

# Step 3: Restart Docker Services
echo "[3/4] Building Docker containers..."
docker-compose down
docker-compose up --build -d

# Step 4: Healthcheck
echo "[4/4] Verifying platform application startup status..."
sleep 10
curl -f http://localhost:8080/login || (echo "Deployment healthcheck failed!" && exit 1)

echo "=========================================="
echo " Deployment Complete! http://localhost:8080 "
echo "=========================================="
