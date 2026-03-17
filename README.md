📚 Bookstore Management System API
A robust and scalable Backend REST API built with Spring Boot 3.x, focusing on high-level security, data integrity, and automated documentation. This project implements a secure bookstore environment with distinct roles for Admins and Customers.

🌟 Key Highlights
Role-Based Access Control (RBAC): Granular security using Spring Security for Admin and Customer roles.

JWT Authentication: Stateless security implementation for secure API communication.

Admin Quota Logic: Custom business logic to restrict administrative accounts to a maximum of 5.

Scalable Review System: Supports long-form feedback using MySQL TEXT columns and JPA optimization.

Interactive Documentation: Fully integrated with Swagger UI for real-time API testing.

🛠️ Tech Stack
Backend: Java 17, Spring Boot 3.x (JPA, Security)

Database: MySQL 8.0

Security: JWT (JSON Web Tokens)

Documentation: OpenAPI 3.0 (Swagger)

Build Tool: Maven

🚀 Getting Started
Prerequisites
JDK 17 or higher

MySQL Server 8.0

Local Setup
Clone the repository:

Bash
git clone https://github.com/rajan-gupta/bookstore-management-api.git
Update src/main/resources/application.yml:

YAML
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/bookstore_db?createDatabaseIfNotExist=true
    username: your_username
    password: your_password

app:
  security:
    max-admins: 5
Run the application:

Bash
mvn spring-boot:run
📖 API Endpoints
The API is organized into logical modules. Below is the list of available endpoints. 
You can also explore and test these via the Swagger UI.
🔐 Authentication & Security
Method	Endpoint	Description	Access
POST	/api/register	User/Admin Registration	Public
POST	/api/login	Login and receive JWT Token	Public

📚 Book Management
Method	Endpoint	Description	Access
GET	/api/v1/books	List all books (Paginated)	Public
GET	/api/v1/books/{id}	Get specific book details	Public
POST	/api/v1/books	Add a new book	Admin
PUT	/api/v1/books/{id}	Update book details	Admin
DELETE	/api/v1/books/{id}	Remove book from store	Admin

⭐ Customer Reviews
Method	Endpoint	Description	Access
POST	/api/v1/reviews/book/{id}	Post a rating (1-5) and comment	Customer
PUT	/api/v1/reviews/{id}	Update your existing review	Customer
DELETE	/api/v1/reviews/{id}	Delete a review (Moderation)	Admin

📦 Order Operations
Method	Endpoint	Description	Access
POST	/api/v1/orders	Place a new book order	Customer
GET	/api/v1/orders/user	View my personal order history	Customer

### 📸 Technical Showcase

<p align="center">
  <img width="1850" alt="Swagger API Dashboard" src="https://github.com/user-attachments/assets/4d519560-2aa6-4468-986a-9d7caf3d59d8" />
  <br>
  <i><b>Figure 1:</b> Comprehensive API Ecosystem via Swagger UI with JWT Integration.</i>
</p>

---

<p align="center">
  <img width="1797" alt="Order & Resource Management" src="https://github.com/user-attachments/assets/3a1b5e47-ac86-49b4-b5dd-804780f5cafd" />
  <br>
  <i><b>Figure 2:</b> Secured Resource Management showcasing Order lifecycle and Role-Based Access.</i>
</p>

---

<p align="center">
  <img width="1808" alt="Database Persistence" src="https://github.com/user-attachments/assets/9e4b9815-216e-4c13-957b-b839437eb0e2" />
  <br>
  <i><b>Figure 3:</b> Reliable Data Persistence illustrating real-time Order status tracking in MySQL.</i>
</p>

🛡️ License
This project is licensed under the MIT License.

Developed by Rajan Gupta LinkedIn:https://www.linkedin.com/in/rajan-gupta-64a932287/
