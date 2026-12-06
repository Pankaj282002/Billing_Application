# Billing Application

A console-based **billing system in Core Java**, built to practise layered architecture, OOP, and the Java Collections Framework. The project is under active development: the user-registration foundation is in place, and the billing features are on the roadmap.

![Java](https://img.shields.io/badge/Java-22-orange)
![Build](https://img.shields.io/badge/build-Eclipse%20%7C%20javac-blue)
![Status](https://img.shields.io/badge/status-in%20development-yellow)

---

## Table of Contents

1. [Overview](#overview)
2. [Project Status](#project-status)
3. [Architecture](#architecture)
4. [Project Structure](#project-structure)
5. [Domain Model](#domain-model)
6. [Tech Stack](#tech-stack)
7. [Getting Started](#getting-started)
8. [Usage](#usage)
9. [Known Limitations](#known-limitations)
10. [Roadmap](#roadmap)
11. [Author](#author)

---

## Overview

Billing Application models a small shop's workflow with two kinds of users:

- **Customer**: registers, browses products, and receives bills.
- **Admin**: manages products and stock, and views sales.

The codebase follows a **three-layer architecture** (Client → Service → Repository) with programming to interfaces, so the in-memory storage can later be replaced by a database (JDBC/JPA) without changing the business logic.

## Project Status

| Area | Status |
|---|---|
| Domain model (`User`, `CustomerLogin`, `AdminLogin`) | Done |
| Service and repository interfaces | Done |
| Customer registration (in-memory) | Done |
| Admin registration | In progress |
| Console menu (Customer / Admin) | In progress (skeleton) |
| Login and authentication | Planned |
| Product and inventory management | Planned |
| Cart, bill generation, GST | Planned |
| Persistence (MySQL via JDBC) | Planned |
| Unit tests (JUnit 5) | Planned |

## Architecture

```
┌───────────────────────┐
│  Client (Console UI)  │  BillingApplication
└───────────┬───────────┘
            │
┌───────────▼───────────┐
│     Service Layer     │  UserRegisterService / Impl
└───────────┬───────────┘
            │
┌───────────▼───────────┐
│    Repository Layer   │  UserRegisterRepository / Impl (in-memory)
└───────────┬───────────┘
            │
┌───────────▼───────────┐
│      Model Layer      │  User, CustomerLogin, AdminLogin
└───────────────────────┘
```

**Design principles used:** separation of concerns, interface-based design, inheritance (`CustomerLogin` and `AdminLogin` extend `User`), method overloading (`registerUser`).

## Project Structure

```
Billing_Application/
├── src/
│   ├── module-info.java
│   └── org/pankaj/
│       ├── clientapp/
│       │   └── BillingApplication.java      # Entry point, console menu
│       ├── model/
│       │   ├── User.java                    # Base class
│       │   ├── CustomerLogin.java           # Customer (adds address)
│       │   └── AdminLogin.java              # Admin
│       ├── repository/
│       │   ├── UserRegisterRepository.java
│       │   └── UserRegisterRepositoryImpl.java
│       └── service/
│           ├── UserRegisterService.java
│           └── UserRegisterServiceImpl.java
└── README.md
```

## Domain Model

```mermaid
classDiagram
    class User {
        -String name
        -String email
        -String contact
        -String username
        -String password
    }
    class CustomerLogin {
        -String address
        -String role = "customer"
    }
    class AdminLogin {
        -String role = "admin"
    }
    User <|-- CustomerLogin
    User <|-- AdminLogin
```

## Tech Stack

| Category | Technology |
|---|---|
| Language | Java 22 |
| Modules | Java Platform Module System (`module-info.java`) |
| Data structures | Java Collections Framework (`List`) |
| IDE | Eclipse |
| Version control | Git, GitHub |

## Getting Started

### Prerequisites

- JDK 22 or later (`java -version`)
- Eclipse IDE, or any terminal

### Run in Eclipse

1. Clone the repository:
   ```bash
   git clone https://github.com/Pankaj282002/Billing_Application.git
   ```
2. In Eclipse: **File → Import → Existing Projects into Workspace** and select the cloned folder.
3. Right-click `BillingApplication.java` → **Run As → Java Application**.

### Run from the command line

```bash
# compile
javac -d out $(find src -name "*.java")

# run
java -p out -m Billing_Application/org.pankaj.clientapp.BillingApplication
```

## Usage

On start, the main menu is shown:

```
1 : Customer master
2 : Admin Master
3 : Exit
```

Enter the number of your choice. The Customer and Admin sub-menus are being implemented (see [Roadmap](#roadmap)).

## Known Limitations

- Data is stored in memory only and is lost when the program exits.
- Passwords are stored as plain text (to be replaced with hashing).
- Admin registration is not implemented yet.
- There are no automated tests yet.

## Roadmap

- [ ] Complete the Customer and Admin menus
- [ ] Registration with validation (email format, unique username)
- [ ] Login with password hashing
- [ ] Product catalogue and stock management (`Product`, `Inventory`)
- [ ] Cart and bill generation (`Bill`, `BillItem`) with GST calculation
- [ ] Printable bill / invoice (text or PDF)
- [ ] Replace in-memory storage with MySQL using JDBC
- [ ] Custom exceptions and logging
- [ ] JUnit 5 + Mockito tests for the service layer
- [ ] Migrate to Spring Boot REST API

## Author

**Pankaj Patil**
GitHub: [@Pankaj282002](https://github.com/Pankaj282002)
LinkedIn: [linkedin.com/in/patilpankaj2712](https://linkedin.com/in/patilpankaj2712/)
