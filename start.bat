@echo off
echo 🚀 Starting Balance API Simple...

REM Check if Docker is running
docker info >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Docker is not running. Please start Docker and try again.
    pause
    exit /b 1
)

REM Start infrastructure
echo 📦 Starting infrastructure (PostgreSQL + LocalStack)...
docker-compose up -d

REM Wait for services to be ready
echo ⏳ Waiting for services to be ready...
timeout /t 30 /nobreak >nul

REM Check if services are healthy
echo 🔍 Checking service health...

REM Check PostgreSQL
docker-compose exec postgres pg_isready -U balance_user -d balance_db >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ PostgreSQL is not ready. Please check logs: docker-compose logs postgres
    pause
    exit /b 1
)

REM Check LocalStack
curl -f http://localhost:4566/_localstack/health >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ LocalStack is not ready. Please check logs: docker-compose logs localstack
    pause
    exit /b 1
)

echo ✅ Infrastructure is ready!

REM Start the application
echo 🏃 Starting Balance API Simple application...
call mvnw.cmd spring-boot:run

echo 🎉 Balance API Simple is running!
echo 📊 Health check: http://localhost:8080/api/v1/balance/health
echo 📚 Documentation: README.md
pause
