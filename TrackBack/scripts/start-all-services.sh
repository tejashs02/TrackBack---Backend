#!/bin/bash

echo "🚀 Starting TrackBack Microservices..."

# Function to start a service in a new terminal
start_service() {
    local service_name=$1
    local port=$2
    
    echo "Starting $service_name on port $port..."
    
    # For macOS
    if [[ "$OSTYPE" == "darwin"* ]]; then
        osascript -e "tell application \"Terminal\" to do script \"cd $(pwd)/$service_name && mvn spring-boot:run\""
    # For Linux with gnome-terminal
    elif command -v gnome-terminal &> /dev/null; then
        gnome-terminal --tab --title="$service_name" -- bash -c "cd $service_name && mvn spring-boot:run; exec bash"
    # For Windows with Git Bash
    elif [[ "$OSTYPE" == "msys" ]]; then
        start "cmd" /k "cd $service_name && mvn spring-boot:run"
    else
        echo "Please start $service_name manually: cd $service_name && mvn spring-boot:run"
    fi
    
    sleep 2
}

# Start infrastructure first
echo "📦 Starting infrastructure services..."
docker-compose up -d

echo "⏳ Waiting for databases to be ready..."
sleep 10

# Start services in order
start_service "eureka-server" "8761"
sleep 15

start_service "api-gateway" "8080"
sleep 10

start_service "user-service" "8081"
sleep 10

start_service "item-service" "8082"
sleep 10

start_service "match-service" "8084"
sleep 10

start_service "notification-service" "8086"
sleep 10

start_service "admin-service" "8085"

echo "✅ All services are starting up!"
echo ""
echo "🌐 Service URLs:"
echo "  - Frontend: http://localhost:3000"
echo "  - API Gateway: http://localhost:8080"
echo "  - Eureka Dashboard: http://localhost:8761"
echo "  - RabbitMQ Management: http://localhost:15672"
echo ""
echo "⏰ Please wait 2-3 minutes for all services to fully start up."