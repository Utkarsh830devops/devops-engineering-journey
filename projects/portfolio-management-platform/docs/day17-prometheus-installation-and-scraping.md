# Day 17 - Prometheus Installation and Scraping

## Objective

Learn how Prometheus collects metrics from Spring Boot applications.

---

## What is Prometheus?

Prometheus is an open-source monitoring and alerting system.

It collects metrics from applications and stores them as time-series data.

---

## Monitoring Architecture

```text
Spring Boot
      ↓
Actuator
      ↓
Prometheus
```

---

## Pull Model

Prometheus uses a pull model.

```text
Prometheus
      ↓
Requests Metrics
      ↓
Application
```

---

## Prometheus Installation

```bash
docker run -d \
--name prometheus \
-p 9090:9090 \
prom/prometheus
```

---

## Configuration

prometheus.yml

```yaml
global:
  scrape_interval: 15s

scrape_configs:

- job_name: trade

  metrics_path: '/actuator/prometheus'

  static_configs:
    - targets:
      - '192.168.56.20:8086'
```

---

## Verify

```text
http://SERVER-IP:9090
```

Status → Targets

Target should be:

```text
UP
```

---

## Interview Questions

### What is Prometheus?

Prometheus is a monitoring and alerting platform used to collect and store metrics.

### What is a scrape?

The process of collecting metrics from a target.