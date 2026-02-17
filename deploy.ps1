# Quick deployment script for Kastella REST API
# Run this script from the hibernatemyacademy project root

Write-Host "=====================================" -ForegroundColor Cyan
Write-Host "Kastella REST API Deployment" -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host ""

# Variables
$NAMESPACE = "kastella"
$IMAGE_NAME = "prestosvk/kastella-backend"
$IMAGE_TAG = "v1"

# Check if kubectl is available
Write-Host "Checking prerequisites..." -ForegroundColor Yellow
if (!(Get-Command kubectl -ErrorAction SilentlyContinue)) {
    Write-Host "ERROR: kubectl not found. Please install kubectl first." -ForegroundColor Red
    exit 1
}

Write-Host "✓ kubectl found" -ForegroundColor Green

# Step 1: Build the application
Write-Host ""
Write-Host "Step 1: Building application..." -ForegroundColor Yellow
mvn clean package -DskipTests

if ($LASTEXITCODE -ne 0) {
    Write-Host "ERROR: Maven build failed" -ForegroundColor Red
    exit 1
}
Write-Host "✓ Application built successfully" -ForegroundColor Green

# Step 2: Build and push Docker image for ARM64
Write-Host ""
Write-Host "Step 2: Building Docker image for ARM64..." -ForegroundColor Yellow
Write-Host "Image: ${IMAGE_NAME}:${IMAGE_TAG}" -ForegroundColor Cyan

$buildImage = Read-Host "Do you want to build and push Docker image? (y/n)"
if ($buildImage -eq "y") {
    # Build for ARM64 architecture
    docker buildx build --platform linux/arm64 -t "${IMAGE_NAME}:${IMAGE_TAG}" --push .
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ Docker image built and pushed successfully" -ForegroundColor Green
    } else {
        Write-Host "ERROR: Docker build failed" -ForegroundColor Red
        exit 1
    }
}

# Step 3: Deploy to Kubernetes
Write-Host ""
Write-Host "Step 3: Deploying to Kubernetes..." -ForegroundColor Yellow

$deploy = Read-Host "Deploy to cluster? (y/n)"
if ($deploy -eq "y") {
    Write-Host "Creating namespace..." -ForegroundColor Cyan
    kubectl apply -f deployment\k8s\namespace.yaml
    
    Write-Host "Applying secrets..." -ForegroundColor Cyan
    kubectl apply -f deployment\k8s\secret.yaml
    
    Write-Host "Applying configmap..." -ForegroundColor Cyan
    kubectl apply -f deployment\k8s\configmap.yaml
    
    Write-Host "Applying middleware..." -ForegroundColor Cyan
    kubectl apply -f deployment\k8s\middleware.yaml
    
    Write-Host "Deploying backend..." -ForegroundColor Cyan
    kubectl apply -f deployment\k8s\deployment.yaml
    
    Write-Host "Applying service..." -ForegroundColor Cyan
    kubectl apply -f deployment\k8s\services.yaml
    
    Write-Host "Applying ingress..." -ForegroundColor Cyan
    kubectl apply -f deployment\k8s\ingress.yaml
    
    Write-Host "✓ All resources applied" -ForegroundColor Green
    
    # Wait for pods
    Write-Host ""
    Write-Host "Waiting for pods to start..." -ForegroundColor Yellow
    kubectl wait --for=condition=ready pod -l app=kastella-backend -n $NAMESPACE --timeout=300s
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ Pods are ready" -ForegroundColor Green
    } else {
        Write-Host "⚠ Timeout waiting for pods. Check status with: kubectl get pods -n $NAMESPACE" -ForegroundColor Yellow
    }
}

# Step 4: Show status
Write-Host ""
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host "Deployment Status" -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan

kubectl get all -n $NAMESPACE

Write-Host ""
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host "Access URLs:" -ForegroundColor Cyan
Write-Host "  Test:     https://cloud.kosickaakademia.sk:8443/kastella/test" -ForegroundColor Green
Write-Host "  Student:  https://cloud.kosickaakademia.sk:8443/kastella/student/{id}" -ForegroundColor Green
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "View logs with:" -ForegroundColor Yellow
Write-Host "  kubectl logs -f deployment/kastella-backend -n $NAMESPACE" -ForegroundColor White
Write-Host ""
Write-Host "Check pod status with:" -ForegroundColor Yellow
Write-Host "  kubectl describe pod -l app=kastella-backend -n $NAMESPACE" -ForegroundColor White
Write-Host ""
