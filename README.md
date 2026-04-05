# 🚀 API Rate Limiter Service

A Spring Boot–based API Rate Limiter using the **Token Bucket Algorithm**.
This service limits the number of requests a user can make within a specific time window.

---

## 📌 Features

* ✅ Token Bucket Algorithm implementation
* ✅ Per-user rate limiting
* ✅ Automatic token refill
* ✅ HTTP 429 (Too Many Requests) handling
* ✅ Custom response headers
* ✅ Interceptor-based request filtering
* ✅ Unit tested (JUnit)
* ✅ Postman collection included

---

## 🛠 Tech Stack

* Java 17+
* Spring Boot
* Maven
* JUnit 5
* Postman

---

## 🏗 Architecture Diagram

This diagram shows how requests flow through the system:

![Architecture](architecture.png)

---

## ⚙️ Configuration

Configured in `application.yaml`:

```yaml
ratelimiter:
  capacity: 20
  refillRate: 2
```

* **capacity** → max tokens per user
* **refillRate** → tokens added per second

---

## 📡 API Endpoints

### 1️⃣ Get Remaining Tokens

```http
GET /api/tokens?userId={userId}
```

**Example:**

```http
GET http://localhost:8080/api/tokens?userId=kriti
```

**Response:**

```json
19
```

---

### 2️⃣ Check Rate Limit

```http
GET /api/check?userId={userId}
```

**Success Response:**

```json
Request Allowed
```

**If limit exceeded:**

```http
429 Too Many Requests
```

---

### 3️⃣ Reset Bucket

```http
POST /api/reset?userId={userId}
```

**Response:**

```json
Bucket Reset
```

---

## ⚠️ Rate Limiting Behavior

* Each request consumes **1 token**
* If tokens = 0 → request blocked
* Tokens refill automatically over time
* Response returns:

```http
429 Too Many Requests
```

---

## 📬 Response Headers

When rate limit is applied:

```
X-Rate-Limit-Capacity: 20
X-Rate-Limit-Remaining: 5
X-Rate-Limit-Refill-Rate: 2
```

---

## 🧪 Running Tests

```bash
mvn test
```

✔ All unit tests cover:

* Token consumption
* Refill logic
* Limit exceeded case
* Reset functionality

---

## ▶️ Running the Application

```bash
mvn spring-boot:run
```

Server runs at:

```
http://localhost:8080
```

---

## 📦 Postman Collection

Included file:

```
rate-limiter-api.postman_collection.json
```

👉 Import into Postman to test APIs quickly.

---

## 📁 Project Structure

```
src/main/java/com/kriti/ratelimiter
│
├── config
├── controller
├── interceptor
├── model
├── service
└── exception
```

---

## 💡 How It Works

* Each user gets a **token bucket**
* Tokens decrease per request
* Tokens refill over time
* Interceptor blocks request if tokens exhausted

---

## 🏁 Conclusion

This project demonstrates:

✔ Backend design
✔ API standards
✔ Clean architecture
✔ Rate limiting logic

---

## 👨‍💻 Author

**Kriti Raj**

---

## ⭐ Notes

This project is part of an internship assignment and demonstrates practical implementation of API rate limiting.

---
