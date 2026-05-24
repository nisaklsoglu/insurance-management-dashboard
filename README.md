# SafeHaven Insurance Admin Panel

This project is a technical assessment for the Webellian Engineer Internship (Java & JavaScript).

It is an internal admin panel for managing insurance products and their associated covers in a clean and functional way.

---

## 🚀 Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring Data JPA
- H2 In-Memory Database
- JUnit 5 & Mockito

### Frontend
- React (JavaScript)
- Vite
- Axios
- Bootstrap

---

## 📦 Features

### Product Management
- View all insurance products
- Create new products
- Edit existing products
- Delete products
- Activate / deactivate products

### Cover Management
- Add covers to a product
- Edit covers
- Delete covers

---

## 🔍 Filtering System

Supports dynamic filtering:
- Product name
- Product type (LIFE, HOME, TRAVEL, AUTO)
- Active status
- Base premium (min/max)

### Example Queries

GET /api/products?active=true  
GET /api/products?type=TRAVEL  
GET /api/products?name=travel  
GET /api/products?minPremium=500  
GET /api/products?maxPremium=1000  

---

## ⚙️ Backend Filtering Logic

Implemented using Spring Data JPA Specifications for flexible querying.

---

## 🎨 Frontend Filtering

Axios is used to dynamically send query parameters.

---

## 🧪 Testing

- Unit Tests (Service + Controller)
- Integration Tests with H2 database

---

## 🖥️ How to Run

### Backend

cd backend  
mvn spring-boot:run  

Runs on: http://localhost:8080

---

### Frontend

cd frontend  
npm install  
npm run dev  

Runs on: http://localhost:5173

---

## 🔗 API Base URL

http://localhost:8080/api

---

## 💡 Notes

- Uses H2 in-memory database (resets on restart)
- Focused on functionality and clean architecture

---

## ✨ Bonus

- Dynamic filtering
- Clean UI
- Test coverage

---

## 🚀 Summary

Full-stack admin panel with:
- REST API
- Filtering
- Clean structure
- Testing
