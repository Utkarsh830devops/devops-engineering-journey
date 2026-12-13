# Day 18 - Grafana Dashboard

## Objective

Visualize Prometheus metrics using Grafana.

---

## What is Grafana?

Grafana is a visualization platform.

It creates dashboards from monitoring data.

---

## Architecture

```text
Spring Boot
      ↓
Prometheus
      ↓
Grafana
```

---

## Installation

```bash
docker run -d \
--name grafana \
-p 3000:3000 \
grafana/grafana
```

---

## Login

```text
URL:
http://SERVER-IP:3000

Username:
admin

Password:
admin
```

---

## Add Prometheus Data Source

Connection → Data Sources

Prometheus URL:

```text
http://SERVER-IP:9090
```

---

## Useful Queries

Services Status:

```promql
up
```

Memory:

```promql
jvm_memory_used_bytes
```

Uptime:

```promql
process_uptime_seconds
```

HTTP Requests:

```promql
http_server_requests_seconds_count
```

---

## Interview Questions

### What is Grafana?

Grafana is used for visualization and dashboard creation.

### Difference between Prometheus and Grafana?

Prometheus stores metrics.

Grafana visualizes metrics.