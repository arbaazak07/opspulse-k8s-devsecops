# ⚡ OpsPulse

![CI/CD](https://github.com/<YOUR_USERNAME>/<YOUR_REPO>/actions/workflows/ci-cd.yml/badge.svg)
![Java](https://img.shields.io/badge/Java-17-blue?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.x-6DB33F?logo=springboot)
![Docker](https://img.shields.io/badge/Docker-ready-2496ED?logo=docker)
![Kubernetes](https://img.shields.io/badge/Kubernetes-k8s-326CE5?logo=kubernetes)
![Prometheus](https://img.shields.io/badge/Prometheus-monitored-E6522C?logo=prometheus)
![Grafana](https://img.shields.io/badge/Grafana-dashboards-F46800?logo=grafana)

A minimal, production-grade **DevSecOps** microservice built with Spring Boot, containerised with Docker, deployed on Kubernetes, scanned with Trivy, and observed via Prometheus + Grafana.

---

## Architecture

```mermaid
flowchart LR
    A[Git Push] --> B[Maven Test]
    B --> C[Docker Build]
    C --> D[KinD K8s Deploy]
    D --> E[Smoke Tests]
    E --> F[Trivy Scan]
    F --> G[Push to GHCR]
    G --> H[Prometheus Scrape]
    H --> I[Grafana Dashboard]
```

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.3.x |
| Build | Maven |
| Container | Docker (multi-stage) |
| Orchestration | Kubernetes (KinD for CI) |
| CI/CD | GitHub Actions |
| Security Scan | Trivy |
| Registry | GitHub Container Registry (GHCR) |
| Metrics | Micrometer + Prometheus |
| Visualisation | Grafana |

---

## Quick Start

### Local demo with Grafana

```bash
docker compose up --build
```

| Service | URL |
|---|---|
| OpsPulse app | http://localhost:8080 |
| Prometheus | http://localhost:9090 |
| Grafana | http://localhost:3000 (admin / admin) |

In Grafana, add `http://prometheus:9090` as a Prometheus data source, then query `opspulse_requests_total` and `opspulse_errors_total`.

### Kubernetes deploy

```bash
# Build the image first
docker build -t opspulse:ci .

# Apply manifests
kubectl apply -f k8s/

# Watch rollout
kubectl rollout status deployment/opspulse

# Access via port-forward
kubectl port-forward svc/opspulse-service 8080:80
```

### API endpoints

| Method | Path | Description |
|---|---|---|
| GET | `/api/status` | Returns `status`, `hostname`, `timestamp` |
| POST | `/api/simulate/traffic` | Increments `opspulse_requests_total` |
| POST | `/api/simulate/error` | Increments `opspulse_errors_total` (HTTP 500) |
| GET | `/actuator/health` | Spring Boot health check |
| GET | `/actuator/prometheus` | Prometheus metrics endpoint |

---

## Screenshots

### Pipeline Run

![Pipeline](docs/images/pipeline.png)

### Grafana Dashboard

![Grafana](docs/images/grafana.png)

---

## Project Structure

```
.
├── src/
│   ├── main/java/com/opspulse/
│   │   ├── OpsPulseApplication.java
│   │   └── OpsController.java
│   ├── main/resources/
│   │   ├── application.properties
│   │   └── static/index.html
│   └── test/java/com/opspulse/
│       └── OpsControllerTest.java
├── k8s/
│   ├── deployment.yaml
│   └── service.yaml
├── monitoring/
│   └── prometheus.yml
├── .github/workflows/
│   └── ci-cd.yml
├── Dockerfile
├── .dockerignore
├── docker-compose.yml
└── pom.xml
```
