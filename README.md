# 🚀 Job Portal Backend (Spring Boot)

## 📌 Project Overview

This is a backend application for a Job Portal system built using Spring Boot and MySQL. It allows users to register and will later support job applications, authentication, and AI-based job matching.

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* MySQL

## ✅ Features (Day 1)

* User Registration API
* Database integration with MySQL
* Layered architecture (Controller, Service, Repository)

## 📂 Project Structure

com.naveen.jobportal

* controller
* service
* repository
* entity

## ▶️ How to Run

1. Clone the repository
2. Configure MySQL in `application.properties`
3. Run the Spring Boot application
4. Test API using Postman

## 📬 API Endpoint

### Register User

POST /api/users/register

Request Body:

```json
{
  "name": "Naveen",
  "email": "naveen@gmail.com",
  "password": "1234"
}
```

## 🚧 Future Enhancements

* Login with JWT authentication
* Resume upload
* Job posting & application system
* AI-based skill matching

---

💡 This project is being built step-by-step as part of a full-stack learning journey.
