# Day 19 - Node Exporter

## Objective

Monitor Linux server resources.

---

## What is Node Exporter?

Node Exporter collects operating system metrics.

Examples:

- CPU
- Memory
- Disk
- Network

---

## Why Use Node Exporter?

Application monitoring is not enough.

We also need:

```text
Server Health
```

---

## Installation

```bash
docker run -d \
--name node-exporter \
-p 9100:9100 \
prom/node-exporter
```

---

## Verify

```text
http://SERVER-IP:9100/metrics
```

---

## Add to Prometheus

```yaml
- job_name: ubuntu-agent

  static_configs:
    - targets:
      - '192.168.56.20:9100'
```

---

## Useful Queries

CPU:

```promql
100 - (avg(rate(node_cpu_seconds_total{mode="idle"}[5m])) * 100)
```

Memory:

```promql
(node_memory_MemTotal_bytes - node_memory_MemAvailable_bytes)
/
node_memory_MemTotal_bytes
* 100
```

---

## Interview Questions

### What is Node Exporter?

Node Exporter collects Linux server metrics for Prometheus.