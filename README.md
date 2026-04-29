# 📦 Order Management Backend API

A production-style backend REST API built using **Java, Spring Boot, Spring Data JPA, MySQL, JUnit 5, and Mockito**.

This project manages customer orders with complete CRUD operations, proper HTTP status codes, exception handling, and unit testing.

---

# 🚀 Project Overview

The **Order Management Backend API** is designed to manage order records in an e-commerce or business environment.

You can:

- Create new orders
- Get all orders
- Get order by ID
- Update existing orders
- Delete orders
- Handle invalid requests gracefully
- Test service layer logic using JUnit & Mockito

---

# ✨ Features

✅ Create Order  
✅ Get All Orders  
✅ Get Order By ID  
✅ Update Order  
✅ Delete Order  
✅ Proper HTTP Status Codes  
✅ Global Exception Handling  
✅ Custom Exception Class  
✅ JUnit 5 Testing  
✅ Mockito Mocking  
✅ MySQL Database Integration  
✅ Layered Architecture

---

# 🛠️ Tech Stack

| Technology | Purpose |
|-----------|---------|
| Java 21 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Web | REST API Development |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Mapping |
| MySQL | Relational Database |
| Maven | Build Tool |
| Lombok | Boilerplate Code Reduction |
| JUnit 5 | Unit Testing |
| Mockito | Mocking Framework |

---

# 📂 Project Structure

```text
order-management-backend
│── src/main/java/com/code/order_management
│   ├── controller
│   │   └── OrderController.java
│   ├── entity
│   │   └── Order.java
│   ├── repository
│   │   └── OrderRepository.java
│   ├── service
│   │   ├── OrderService.java
│   │   └── OrderServiceImpl.java
│   ├── exception
│   │   ├── GlobalExceptionHandler.java
│   │   └── ResourceNotFoundException.java
│   └── OrderManagementApplication.java
│
│── src/main/resources
│   └── application.properties
│
│── src/test/java/com/code/order_management
│   └── service
│       └── OrderServiceTest.java
│
│── pom.xml
│── README.md


🔌 API Endpoints
| Method | Endpoint     | Description     | Status Code   |
| ------ | ------------ | --------------- | ------------- |
| POST   | /orders      | Create Order    | 201 CREATED   |
| GET    | /orders      | Get All Orders  | 200 OK        |
| GET    | /orders/{id} | Get Order By ID | 200 OK        |
| PUT    | /orders/{id} | Update Order    | 200 OK        |
| DELETE | /orders/{id} | Delete Order    | 200 OK        |
| GET    | Invalid ID   | Order Not Found | 404 NOT FOUND |


🧪 Testing
Unit testing implemented using:
✅ JUnit 5
✅ Mockito

👨‍💻 Author
Harshil Patel
