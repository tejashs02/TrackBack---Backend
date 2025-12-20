#!/bin/bash

echo "🛑 Stopping TrackBack services..."

# Stop Docker containers
echo "Stopping infrastructure services..."
docker-compose down

# Kill Java processes (Spring Boot services)
echo "Stopping Spring Boot services..."
pkill -f "spring-boot:run"
pkill -f "java.*trackback"

echo "✅ All services stopped!"