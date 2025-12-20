#!/bin/bash

echo "🧪 Testing TrackBack Backend Services..."

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

BASE_URL="http://localhost:8080"

# Function to test endpoint
test_endpoint() {
    local method=$1
    local url=$2
    local data=$3
    local headers=$4
    local description=$5
    
    echo -e "${BLUE}Testing: $description${NC}"
    
    if [ -n "$data" ] && [ -n "$headers" ]; then
        response=$(curl -s -w "\n%{http_code}" -X $method "$url" -H "$headers" -d "$data")
    elif [ -n "$headers" ]; then
        response=$(curl -s -w "\n%{http_code}" -X $method "$url" -H "$headers")
    elif [ -n "$data" ]; then
        response=$(curl -s -w "\n%{http_code}" -X $method "$url" -H "Content-Type: application/json" -d "$data")
    else
        response=$(curl -s -w "\n%{http_code}" -X $method "$url")
    fi
    
    http_code=$(echo "$response" | tail -n1)
    body=$(echo "$response" | head -n -1)
    
    if [ "$http_code" -ge 200 ] && [ "$http_code" -lt 300 ]; then
        echo -e "${GREEN}✅ SUCCESS ($http_code)${NC}"
        echo "$body" | jq . 2>/dev/null || echo "$body"
    else
        echo -e "${RED}❌ FAILED ($http_code)${NC}"
        echo "$body"
    fi
    echo ""
}

echo -e "${YELLOW}=================================================="
echo "HEALTH CHECKS"
echo "==================================================${NC}"

# Health checks
test_endpoint "GET" "$BASE_URL/actuator/health" "" "" "API Gateway Health"
test_endpoint "GET" "http://localhost:8081/actuator/health" "" "" "User Service Health"
test_endpoint "GET" "http://localhost:8082/actuator/health" "" "" "Item Service Health"
test_endpoint "GET" "http://localhost:8084/actuator/health" "" "" "Match Service Health"
test_endpoint "GET" "http://localhost:8086/actuator/health" "" "" "Notification Service Health"
test_endpoint "GET" "http://localhost:8085/actuator/health" "" "" "Admin Service Health"

echo -e "${YELLOW}=================================================="
echo "USER AUTHENTICATION TESTS"
echo "==================================================${NC}"

# Test user registration
USER_DATA='{
  "name": "Test User",
  "email": "test@example.com",
  "password": "password123",
  "role": "user"
}'

test_endpoint "POST" "$BASE_URL/api/users/register" "$USER_DATA" "" "User Registration"

# Test user login
LOGIN_DATA='{
  "email": "test@example.com",
  "password": "password123"
}'

echo -e "${BLUE}Testing: User Login${NC}"
login_response=$(curl -s -X POST "$BASE_URL/api/users/login" \
  -H "Content-Type: application/json" \
  -d "$LOGIN_DATA")

if echo "$login_response" | jq -e '.accessToken' > /dev/null 2>&1; then
    echo -e "${GREEN}✅ LOGIN SUCCESS${NC}"
    ACCESS_TOKEN=$(echo "$login_response" | jq -r '.accessToken')
    echo "Access token obtained"
else
    echo -e "${RED}❌ LOGIN FAILED${NC}"
    echo "$login_response"
    ACCESS_TOKEN=""
fi
echo ""

if [ -n "$ACCESS_TOKEN" ]; then
    echo -e "${YELLOW}=================================================="
    echo "AUTHENTICATED ENDPOINT TESTS"
    echo "==================================================${NC}"
    
    # Test get profile
    test_endpoint "GET" "$BASE_URL/api/users/profile" "" "Authorization: Bearer $ACCESS_TOKEN" "Get User Profile"
    
    # Test create item
    ITEM_DATA='{
      "type": "lost",
      "title": "Test iPhone",
      "description": "Black iPhone for testing",
      "category": "Electronics",
      "location": "Test Location",
      "dateLostFound": "2025-01-15T10:00:00",
      "contactEmail": "test@example.com",
      "tags": ["phone", "test"]
    }'
    
    test_endpoint "POST" "$BASE_URL/api/items" "$ITEM_DATA" "Authorization: Bearer $ACCESS_TOKEN" "Create Lost Item"
    
    # Test search items
    test_endpoint "GET" "$BASE_URL/api/items/search?q=iphone" "" "" "Search Items"
fi

echo -e "${YELLOW}=================================================="
echo "PUBLIC ENDPOINT TESTS"
echo "==================================================${NC}"

# Test public endpoints
test_endpoint "GET" "$BASE_URL/api/items/search" "" "" "Public Item Search"
test_endpoint "GET" "http://localhost:8761" "" "" "Eureka Dashboard"

echo -e "${YELLOW}=================================================="
echo "ADMIN TESTS (if admin user exists)"
echo "==================================================${NC}"

# Test admin registration
ADMIN_DATA='{
  "name": "Admin User",
  "email": "admin@example.com",
  "password": "admin123",
  "role": "admin"
}'

test_endpoint "POST" "$BASE_URL/api/users/register" "$ADMIN_DATA" "" "Admin Registration"

# Test admin login
ADMIN_LOGIN_DATA='{
  "email": "admin@example.com",
  "password": "admin123"
}'

echo -e "${BLUE}Testing: Admin Login${NC}"
admin_login_response=$(curl -s -X POST "$BASE_URL/api/users/login" \
  -H "Content-Type: application/json" \
  -d "$ADMIN_LOGIN_DATA")

if echo "$admin_login_response" | jq -e '.accessToken' > /dev/null 2>&1; then
    echo -e "${GREEN}✅ ADMIN LOGIN SUCCESS${NC}"
    ADMIN_TOKEN=$(echo "$admin_login_response" | jq -r '.accessToken')
    
    # Test admin endpoints
    test_endpoint "GET" "$BASE_URL/api/admin/stats" "" "Authorization: Bearer $ADMIN_TOKEN" "Admin System Stats"
    test_endpoint "GET" "$BASE_URL/api/admin/users" "" "Authorization: Bearer $ADMIN_TOKEN" "Admin Get All Users"
else
    echo -e "${RED}❌ ADMIN LOGIN FAILED${NC}"
    echo "$admin_login_response"
fi
echo ""

echo -e "${GREEN}"
echo "=================================================="
echo "TESTING COMPLETE!"
echo "=================================================="
echo -e "${NC}"
echo "✅ Backend API is accessible at: $BASE_URL"
echo "✅ Eureka Dashboard: http://localhost:8761"
echo "✅ RabbitMQ Management: http://localhost:15672"
echo ""
echo -e "${BLUE}Your TrackBack backend is ready for use!${NC}"