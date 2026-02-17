# Kastella MyAcademy Deployment Guide

## Quick Start

### Prerequisites
- Docker & Docker BuildX
- kubectl configured for cloud.kosickaakademia.sk
- Maven
- Docker Hub access (prestosvk account)

### Deploy Commands

```powershell
cd C:\Users\Prest\Desktop\projekt\filip\hibernatemyacademy

# Option 1: Use the deployment script (recommended)
.\deploy.ps1

# Option 2: Manual deployment
# Build application
mvn clean package -DskipTests

# Build and push Docker image for ARM64
docker buildx build --platform linux/arm64 -t prestosvk/kastella-backend:v1 --push .

# Deploy to Kubernetes
kubectl apply -f deployment/k8s/

# Check status
kubectl get all -n kastella

# View logs
kubectl logs -f deployment/kastella-backend -n kastella
```

## Configuration Details

### Namespace: `kastella`
All resources deployed in the `kastella` namespace.

### Docker Image
- **Registry**: Docker Hub (prestosvk)
- **Image**: prestosvk/kastella-backend:v1
- **Architecture**: ARM64 (for cluster compatibility)

### Database
- **Host**: mysql.kosickaakademia.sk:3306
- **Database**: my_academy
- **User**: mysqluser
- **Password**: Kosice2025!
- **Note**: External database, no MySQL deployment needed

### Endpoints
- **Test**: https://cloud.kosickaakademia.sk:8443/kastella/test
- **Student**: https://cloud.kosickaakademia.sk:8443/kastella/student/{id}
- **All Students**: https://cloud.kosickaakademia.sk:8443/kastella/students

### Path Routing
- External path: `/kastella/*`
- Internal path: `/*` (prefix stripped by Traefik middleware)

## Files Created

### Application Code
- `src/main/java/com/project/MyAcademy/controller/StudentController.java` - REST controller
- `src/main/resources/application-prod.yml` - Production configuration

### Docker
- `Dockerfile` - Multi-stage build with Java 17 runtime
- `.dockerignore` - Exclude unnecessary files from image

### Kubernetes Manifests (deployment/k8s/)
- `namespace.yaml` - Creates kastella namespace
- `secret.yaml` - Database credentials
- `configmap.yaml` - Application configuration
- `deployment.yaml` - Pod deployment specs
- `services.yaml` - ClusterIP service
- `middleware.yaml` - Traefik path stripping
- `ingress.yaml` - Route /kastella to service

### Deployment
- `deploy.ps1` - Automated deployment script

## Troubleshooting

### Check Pod Status
```powershell
kubectl get pods -n kastella
kubectl describe pod -l app=kastella-backend -n kastella
```

### View Logs
```powershell
kubectl logs -f deployment/kastella-backend -n kastella
```

### Restart Deployment
```powershell
kubectl rollout restart deployment/kastella-backend -n kastella
```

### Delete and Redeploy
```powershell
kubectl delete namespace kastella
kubectl apply -f deployment/k8s/
```

## Common Issues

### ImagePullBackOff
- Ensure Docker image is public on Docker Hub
- Check image name matches deployment.yaml

### CrashLoopBackOff
- Check logs for database connection errors
- Verify database credentials in secret.yaml
- Ensure database is accessible from cluster

### 504 Gateway Timeout
- Check if pods are running: `kubectl get pods -n kastella`
- Verify health checks are passing
- Check application logs for startup errors

## Author
Filip Kastella
