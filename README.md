📘 User & Post Management REST API

A Spring Boot + JPA + MySQL CRUD Application

This project is a fully functional RESTful API built using Spring Boot, Spring Data JPA, and MySQL. It provides complete CRUD operations for Users and their associated Posts, demonstrating real one-to-many relational mapping and clean API design.

🚀 Features
✔ User Management

Create a new user

Get all users

Get a specific user by ID

Update user details

Delete a user

✔ Post Management

Create a post for a specific user

Get all posts of a user

Get a specific post

Delete or update posts (if implemented)

✔ Technical Highlights

One-to-Many relationship (User → Posts)

JPA/Hibernate ORM with entity mappings

MySQL integration for persistent storage

HATEOAS support for hypermedia navigation

Proper exception handling & HTTP response codes

JSON-based REST endpoints

API tested thoroughly using Postman

🏗 Project Structure
src/main/java
 └── com.example.demo
      ├── entity
      │    ├── User.java
      │    └── Post.java
      ├── repository
      │    ├── UserRepository.java
      │    └── PostRepository.java
      ├── controller
      │    └── UserController.java
      ├── service (if implemented)
      └── DemoApplication.java

🔧 Technologies Used
Layer	Technology
Backend Framework	Spring Boot
ORM & Persistence	Spring Data JPA, Hibernate
Database	MySQL
API Format	REST + JSON
Tools	Maven, Postman
Language	Java
📡 API Endpoints
Users
Method	Endpoint	Description
GET	/users	Get all users
GET	/users/{id}	Get a user by ID
POST	/users	Create a new user
PUT	/users/{id}	Update user
DELETE	/users/{id}	Delete a user
Posts
Method	Endpoint	Description
GET	/users/{id}/posts	Get all posts of a user
POST	/users/{id}/posts	Create a post for a user
GET	/posts/{postId}	Get individual post details
DELETE	/posts/{postId}	Delete a post
🗄 Database Schema
User Table
Field	Type
id	INT (Primary Key)
name	VARCHAR
dob	DATE (if used)
Post Table
Field	Type
id	INT (Primary Key)
description	TEXT
user_id	INT (Foreign Key → User)
⚙️ Running the Project
1. Configure MySQL

Create a database:

CREATE DATABASE userposts;

2. Update application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/userposts
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

3. Build & Run
mvn spring-boot:run

🔍 Sample JSON Inputs
Create User
{
  "name": "John Doe",
  "dob": "1990-03-20"
}

Create Post
{
  "description": "My first post!"
}

✔ What This Project Demonstrates

Strong understanding of Spring Boot backend development

Clean REST API design

Relational JPA mappings and entity lifecycle

Practical MySQL integration

API testing and debugging workflows

📄 License

This project is open-source and free to use for learning or development purposes.