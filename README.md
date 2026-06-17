# Secure User Authentication System

## Project Overview

The Secure User Authentication System is a web-based application developed using Spring Boot, MySQL, HTML, CSS, and JavaScript. This project allows users to register, login securely, and access protected dashboards based on their role.

This project is created as part of the InternPe Java Development Internship task.

## Features

- User registration
- Secure login
- Password hashing using BCrypt
- Role-based access control
- Admin dashboard
- User dashboard
- Protected pages
- Logout functionality
- MySQL database integration
- Simple and responsive frontend

## Technologies Used

### Backend
- Java
- Spring Boot
- Spring Web
- Spring Security
- Spring Data JPA
- Hibernate

### Frontend
- HTML
- CSS
- JavaScript

### Database
- MySQL

### IDE
- Eclipse IDE

## User Roles

### Admin
- Can login to admin dashboard
- Can view registered users

### User
- Can register and login
- Can access user dashboard

## Project Structure

```text
secure-user-authentication-system
│
├── src/main/java/com/project
│   ├── controller
│   │   └── AuthController.java
│   ├── model
│   │   ├── User.java
│   │   └── LoginRequest.java
│   ├── repository
│   │   └── UserRepository.java
│   ├── service
│   │   └── AuthService.java
│   ├── security
│   │   └── SecurityConfig.java
│   └── SecureAuthSystemApplication.java
│
├── src/main/resources
│   ├── static
│   │   ├── register.html
│   │   ├── login.html
│   │   ├── dashboard.html
│   │   ├── admin.html
│   │   └── style.css
│   └── application.properties
│
└── pom.xml
