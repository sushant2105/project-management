#  Project Management App

A **Project Management REST API** built using **Spring Boot**, **Spring Security (JWT)**, **JPA/Hibernate**, and **MySQL**.  
This application allows users to **register, authenticate, create projects, manage tasks**, and search tasks securely.

---

##  Tech Stack

- **Java 17**
- **Spring Boot 3.x**
- **Spring Security + JWT**
- **Spring Data JPA (Hibernate)**
- **MySQL / H2 (for testing)**
- **Maven**

---

##  Setup Instructions

### 1. Prerequisites
Make sure you have the following installed:
- Java 17+
- Maven 3.8+
- MySQL 8+

---

### 2. Database Configuration
Log into MySQL and create the  database:

CREATE DATABASE taskmaster;

---


##  Database Schema

The database consists of three main entities: User, Project, and Task.

- A User stores account details such as username, email, and password. Each user can own multiple Projects.
- A Project contains information like name, description, creation time, and last update time, and it is linked to exactly one user. Each project can have multiple Tasks.
- A Task represents an individual work item with a title, description, status, priority, optional due date, and audit timestamps, and every task belongs to exactly one project.


---


##  API Endpoints


### 1. Authentication
- Method, Endpoint,	Description
- POST,	/api/auth/register,	Register new user
- POST,	/api/auth/login,	Login & get JWT


### 2. Projects
- Method,	Endpoint,	Description
- GET,	/api/projects,	Get all projects
- POST,	/api/projects,	Create project
- GET,	/api/projects/{id},	Get project by ID
- PUT,	/api/projects/{id},	Update project
- DELETE,	/api/projects/{id},	Delete project



### 3. Tasks
- Method,	Endpoint,	Description
- POST,	/api/projects/{projectId}/tasks,	Create task
- GET,	/api/projects/{projectId}/tasks,	Get tasks by project
- PUT,	/api/tasks/{taskId},	Update task
- DELETE,	/api/tasks/{taskId},	Delete task
- GET,	/api/tasks/search?keyword=&sortBy=,	Search tasks


