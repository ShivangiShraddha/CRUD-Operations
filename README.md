🎓 Student Management CRUD Application
(Spring Boot + Thymeleaf + MySQL)
This project is a simple CRUD (Create, Read, Update, Delete) web application developed using Spring Boot and Thymeleaf, connected with a MySQL database.
It allows users to register, view, update, and delete student records through a web interface and also test all operations through Postman REST APIs.

🚀 Features

Register new students

View list of all students

Edit and update existing student details

Delete student records

Works both through Web UI (Thymeleaf) and Postman API

Connected to MySQL database for data storage

🛠️ Technologies Used

Backend: Spring Boot (Java)

Frontend: HTML, Thymeleaf

Database: MySQL

ORM: Spring Data JPA (Hibernate)

Build Tool: Maven

Testing Tool: Postman

📂 Project Structure

Entity: Defines the Student data model

Repository: Handles database operations

Service & Implementation: Contains business logic for managing students

Web Controller: Manages Thymeleaf web pages (register, update, delete)

REST Controller: Exposes APIs for Postman testing

Template (register.html): Web form for adding and updating students

⚙️ Main Functionalities

Register Student – Add a new student record through the web form.

View Students – Display all registered students on the webpage.

Update Student – Edit existing details of a student.

Delete Student – Remove a student record from the database.

API Testing – All CRUD operations can also be tested using Postman.

🌐 REST API Endpoints

POST → /api/students → Add new student

GET → /api/students → View all students

GET → /api/students/{id} → View student by ID

PUT → /api/students/{id} → Update student details

DELETE → /api/students/{id} → Delete student

🧩 Database Configuration

Configured in application.properties to connect with MySQL.
Uses mysql database with automatic table creation via Hibernate.
