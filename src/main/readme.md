# Login System using Java Servlets & Hibernate

A **web-based login and registration system** developed using **Java Servlets, Hibernate ORM, and MySQL/PostgreSQL**.  
This project demonstrates **authentication flow, database persistence using Hibernate, and MVC-based web application structure**.

---

## 🚀 Features

- User Registration  
- User Login Authentication  
- Session Management  
- Secure database interaction using Hibernate ORM  
- MVC architecture (Servlets + JSP)  
- Input validation and error handling  

---

## 🛠 Tech Stack

- **Java**
- **Servlets & JSP**
- **Hibernate (ORM)**
- **MySQL / PostgreSQL**
- **HTML, CSS**
- **Apache Tomcat**
- **Maven**
- **Eclipse IDE**

---

## 🏗 Architecture

- **Controller:** Servlets  
- **Model:** Hibernate Entity Classes  
- **View:** JSP pages  
- **Persistence:** Hibernate ORM  

---

## 🗄️ Database Structure

**Table Name:** `users`

```sql
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);
