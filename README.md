# 🏢 Employee Leave Management System

<div align="center">

### A smart and structured web-based leave portal for modern workplaces

Built with **Java**, **Servlets**, **JSP**, **Hibernate**, **MySQL**, **Maven**, and **Tomcat**

</div>

---

## ✨ Overview

The **Employee Leave Management System** is a role-based web application designed to simplify how organizations handle employee leave requests.

Instead of managing leave manually, this system provides a smooth digital workflow where employees can submit leave requests and administrators can review, approve, or reject them efficiently.

It is built to demonstrate real-world **Java web development**, **database integration**, **ORM with Hibernate**, and **session-based authentication** in a clean and practical way.

---

## 🚀 Core Highlights

- Secure employee registration and login
- Role-based access for **Employee** and **Admin**
- Leave application with date range and reason
- Leave request approval and rejection workflow
- Real-time leave status tracking
- Employee leave history management
- Clean multi-page web interface
- Integrated database handling using Hibernate ORM

---

## 🎯 Problem It Solves

In many organizations, leave handling is still done through emails, spreadsheets, or verbal communication, which can lead to confusion, delays, and poor tracking.

This project solves that by providing:

- a proper leave request system
- a clear approval process
- better transparency for employees
- centralized record management for admins

---

## 🧠 Tech Stack

| Category | Technology |
|----------|------------|
| Language | Java |
| Frontend | JSP, HTML, CSS |
| Backend | Servlets |
| ORM | Hibernate |
| Database | MySQL |
| Build Tool | Maven |
| Server | Apache Tomcat |

---

## 🔐 User Roles

### Employee
An employee can:
- register and log in
- apply for leave
- view submitted leave requests
- check leave status
- track leave history

### Admin
An admin can:
- log in to the admin panel
- view all leave requests
- approve requests
- reject requests
- monitor leave records across employees

---

## 📌 Main Features

### 1. Employee Authentication
The system supports employee registration and login.  
Each user is assigned a role, which defines the pages and actions available after login.

### 2. Leave Application
Employees can submit a leave request by entering:
- from date
- to date
- reason for leave

### 3. Leave Status Tracking
Every submitted leave request carries a status such as:
- **Pending**
- **Approved**
- **Rejected**

### 4. Admin Approval Panel
Admins can review all leave requests in one place and make approval decisions.

### 5. Leave History
Employees can track all previous leave requests and see their current status at any time.

---

## 🗂️ Database Design

### `employees`
Stores employee and admin details.

Fields:
- `id`
- `name`
- `email`
- `password`
- `role`

### `leave_requests`
Stores leave application details.

Fields:
- `leaveId`
- `employeeId`
- `fromDate`
- `toDate`
- `reason`
- `status`

---

## 📂 Project Structure

```text
EmployeeLeaveManagementSystem/
│
├── src/
│   └── main/
│       ├── java/
│       │   ├── com/project/model/
│       │   │   ├── Employee.java
│       │   │   └── LeaveRequest.java
│       │   │
│       │   ├── com/project/dao/
│       │   │   ├── EmployeeDao.java
│       │   │   └── LeaveDao.java
│       │   │
│       │   ├── com/project/util/
│       │   │   └── HibernateUtil.java
│       │   │
│       │   └── com/project/servlet/
│       │       ├── LoginServlet.java
│       │       ├── RegisterServlet.java
│       │       ├── ApplyLeaveServlet.java
│       │       ├── ViewLeaveServlet.java
│       │       ├── ApproveLeaveServlet.java
│       │       └── RejectLeaveServlet.java
│       │
│       ├── resources/
│       │   └── hibernate.cfg.xml
│       │
│       └── webapp/
│           ├── login.jsp
│           ├── register.jsp
│           ├── dashboard.jsp
│           ├── applyLeave.jsp
│           ├── viewLeaves.jsp
│           ├── adminPanel.jsp
│           └── WEB-INF/
│               └── web.xml
│
├── pom.xml
└── README.md
