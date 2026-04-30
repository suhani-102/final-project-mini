# Library Management System - DevOps CI/CD Pipeline

A simple Library Management System web application built with **Spring Boot**, designed to demonstrate a complete CI/CD pipeline using an integrated DevOps toolchain.

## Application Features

- View all books in the library catalog
- Add new books (Title, Author, ISBN, Genre)
- Edit existing book details
- Delete books from the catalog
- Search books by title, author, or ISBN

## Tech Stack

| Component | Technology |
|-----------|-----------|
| Application | Java 17, Spring Boot 3.2 |
| Template Engine | Thymeleaf + Bootstrap 5 |
| Database | H2 (In-Memory) |
| Build Tool | Maven 3.9 |
| Containerization | Docker (Multi-stage build) |
| CI/CD Pipeline | Jenkins |
| Container Orchestration | Kubernetes |
| Configuration Management | Ansible |
| Version Control | Git |

## Project Structure

```
library-management-system/
├── src/main/java/com/library/
│   ├── LibraryApplication.java          # Main Spring Boot application
│   ├── controller/BookController.java   # Web controller (CRUD endpoints)
│   ├── model/Book.java                  # JPA Entity
│   ├── repository/BookRepository.java   # Data access layer
│   └── service/BookService.java         # Business logic
├── src/main/resources/
│   ├── templates/                       # Thymeleaf HTML templates
│   ├── static/css/style.css             # Custom styles
│   ├── application.properties           # App configuration
│   └── data.sql                         # Sample data
├── src/test/java/com/library/           # Unit tests
├── Dockerfile                           # Multi-stage Docker build
├── Jenkinsfile                          # CI/CD pipeline definition
├── k8s/                                 # Kubernetes manifests
│   ├── namespace.yaml
│   ├── deployment.yaml
│   └── service.yaml
├── ansible/                             # Ansible automation
│   ├── playbook.yaml
│   ├── inventory
│   └── roles/deploy/tasks/main.yaml
└── pom.xml                              # Maven build configuration
```

## Quick Start (Local Development)

### Prerequisites
- Java 17+
- Maven 3.9+

### Run Locally
```bash
# Build the application
mvn clean package

# Run the application
java -jar target/library-management-system-1.0.0.jar

# Access the application
# Open browser: http://localhost:8080
```

## Docker

### Build and Run with Docker
```bash
# Build Docker image
docker build -t library-management-system:latest .

# Run Docker container
docker run -d -p 8080:8080 --name library-app library-management-system:latest

# Verify container is running
docker ps

# Check logs
docker logs library-app

# Access the application
# Open browser: http://localhost:8080

# Stop and remove container
docker stop library-app && docker rm library-app
```

## Kubernetes Deployment

### Deploy to Kubernetes
```bash
# Apply all Kubernetes manifests
kubectl apply -f k8s/namespace.yaml
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml

# Check deployment status
kubectl get all -n library-system

# Access via NodePort
# Open browser: http://localhost:30080

# Or use port-forward
kubectl port-forward svc/library-app-service 8080:8080 -n library-system

# Clean up
kubectl delete namespace library-system
```

## Jenkins CI/CD Pipeline

### Pipeline Stages
1. **Checkout** - Clone source code from Git
2. **Build** - Compile with Maven (`mvn clean compile`)
3. **Test** - Run unit tests (`mvn test`)
4. **Package** - Create JAR artifact (`mvn package`)
5. **Code Analysis** - SonarQube integration (configurable)
6. **Docker Build** - Build Docker image
7. **Docker Push** - Push image to Docker Hub
8. **Deploy to Kubernetes** - Apply K8s manifests
9. **Run Ansible** - Execute deployment playbook
10. **Verify Deployment** - Confirm pods and services are running

### Jenkins Setup
1. Install Jenkins with required plugins (Pipeline, Docker, Kubernetes CLI)
2. Configure Docker Hub credentials (`dockerhub-credentials`)
3. Configure Maven installation (`Maven-3.9`)
4. Create a Pipeline job pointing to this repository's `Jenkinsfile`

## Ansible Deployment

### Run Ansible Playbook
```bash
# Run the deployment playbook
ansible-playbook -i ansible/inventory ansible/playbook.yaml

# The playbook will:
# 1. Verify Docker and kubectl are installed
# 2. Build the Docker image
# 3. Deploy to Kubernetes
# 4. Verify pods and services are running
# 5. Display access information
```

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/` | List all books |
| GET | `/add` | Show add book form |
| POST | `/save` | Save a new/updated book |
| GET | `/edit/{id}` | Show edit book form |
| GET | `/delete/{id}` | Delete a book |
| GET | `/search?keyword=` | Search books |
| GET | `/actuator/health` | Health check endpoint |
| GET | `/h2-console` | H2 database console |

## Screenshots

Screenshots should be captured for the following:
1. Application running in browser (book list, add, edit, search)
2. Jenkins pipeline execution (all stages passing)
3. Docker output (`docker ps`, `docker images`)
4. Kubernetes output (`kubectl get all -n library-system`)
