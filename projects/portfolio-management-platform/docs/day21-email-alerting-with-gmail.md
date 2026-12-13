# Day 21 - Email Alerting using Gmail

## Objective

Send email alerts using Gmail SMTP.

---

## Why Use Email Alerts?

Monitoring dashboards are useful only when someone is watching them.

Email alerts notify engineers automatically.

---

## Requirements

- Gmail Account
- Two Factor Authentication Enabled
- App Password Generated

---

## Gmail SMTP

```text
smtp.gmail.com:587
```

---

## Alertmanager Configuration

alertmanager.yml

```yaml
global:
  smtp_smarthost: 'smtp.gmail.com:587'
  smtp_from: 'yourgmail@gmail.com'
  smtp_auth_username: 'yourgmail@gmail.com'
  smtp_auth_password: 'APP_PASSWORD'

route:
  receiver: gmail-alert

receivers:

- name: gmail-alert

  email_configs:
  - to: 'yourgmail@gmail.com'
    send_resolved: true
```

---

## Flow

```text
Risk Service Down
        ↓
Prometheus
        ↓
Alertmanager
        ↓
Email Received
```

---

## Interview Questions

### Why is App Password required?

Google blocks normal password authentication for SMTP.

### What happens when a service goes down?

Prometheus detects the issue.

Alertmanager sends notification.