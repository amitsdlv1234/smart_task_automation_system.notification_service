

# 📌 **Notification Service – Smart Task Automation System**

The **Notification Service** is responsible for sending notifications triggered by the Automation Engine.
It supports:

✔ Email-based notifications (SMTP)
✔ Log-based notifications (for dev/testing)
✔ REST API communication
✔ DTO-based request/response
✔ Global error handling

This service is intentionally lightweight and stateless, making it ideal for microservice architecture.

---

## 🚀 **Features**

* Send email notifications via SMTP
* Log notifications to console
* Simple REST API endpoint
* Works as a standalone microservice
* No database required
* Fully compatible with Automation Service

---

## 🧱 **Tech Stack**

* Java 17
* Spring Boot 3.x
* Spring Web
* Spring Mail
* Lombok
* Postman (API Testing)

---

# 📂 **Project Structure**

```
notification-service/
│
├── controller/
│     └── NotificationController.java
│
├── service/
│     └── NotificationService.java
│
├── dto/
│     ├── NotificationRequestDTO.java
│     └── NotificationResponseDTO.java
│
├── exception/
│     └── GlobalExceptionHandler.java
│
└── NotificationServiceApplication.java
```

---

# ⚙️ **Configuration**

Add this in `application.properties`:

```
server.port=8083
spring.application.name=notification-service

spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=YOUR_EMAIL@gmail.com
spring.mail.password=YOUR_APP_PASSWORD
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

🔔 **Important:**
Gmail requires an **App Password**, not your normal password.
Generate from Google → Security → App Passwords.

---

# 📘 **API Endpoints**

### 📤 **Send Notification**

**POST** `/api/notifications/send`

### ✔ Request Body (Email)

```json
{
  "to": "receiver@gmail.com",
  "subject": "Task Reminder",
  "message": "Your task is due tomorrow!",
  "type": "EMAIL"
}
```

### ✔ Request Body (Log)

```json
{
  "to": "Amit",
  "subject": "Test Notification",
  "message": "Log notification only",
  "type": "LOG"
}
```

---

# 📦 **Response Format**

```json
{
  "status": "SUCCESS",
  "detail": "Email sent to receiver@gmail.com"
}
```

Or (for logs):

```json
{
  "status": "SUCCESS",
  "detail": "Logged notification"
}
```

---

# 🧪 **Postman Testing**

### 1️⃣ Email Notification

POST → `http://localhost:8083/api/notifications/send`

```
{
  "to": "test@gmail.com",
  "subject": "Reminder",
  "message": "Your task is pending",
  "type": "EMAIL"
}
```

### 2️⃣ Log Notification

POST → `http://localhost:8083/api/notifications/send`

```
{
  "to": "Amit",
  "subject": "Test Log",
  "message": "This is only a log",
  "type": "LOG"
}
```

**Console Output:**

```
====== NOTIFICATION ======
To: Amit
Subject: Test Log
Message: This is only a log
==========================
```

---

# 🛡️ **Error Handling**

Handled globally using:

```
@RestControllerAdvice
```

Example error response:

```json
{
  "timestamp": "2025-02-17T12:15:30",
  "status": 500,
  "error": "Notification Error",
  "message": "Could not send email"
}
```

---

# ▶️ **How to Run**

### 1. Install dependencies

```
mvn clean install
```

### 2. Run application

```
mvn spring-boot:run
```

### 3. Service runs at:

```
http://localhost:8083
```

---

# 🔌 **How It Connects to Automation Service**

Automation Service sends:

```
POST http://localhost:8083/api/notifications/send
```

with:

✔ Email reminder
✔ Due date alert
✔ Task pending notification
✔ Rule-based triggers

---

# 🎯 Summary

The **Notification Service** is a lightweight, production-ready microservice that:

* Sends EMAIL notifications
* Supports LOG-based fallback
* Uses simple DTOs
* Requires no database
* Integrates cleanly with Rule & Task microservices
* Perfect for interview explanation

---
