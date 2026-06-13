# 🏏 IPL Tournament Management System

A Java-based web application for managing an IPL cricket tournament — teams, players, matches, and a live points table.

---

## 📋 Table of Contents
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Project Setup (Eclipse)](#project-setup-eclipse)
- [Running the Application](#running-the-application)
- [Features](#features)
- [Assumptions](#assumptions)
- [Default Credentials](#default-credentials)

---

## Technologies Used

| Layer       | Technology                        |
|-------------|-----------------------------------|
| Backend     | Java (Servlets, JSP)              |
| Frontend    | HTML5, CSS3, JavaScript           |
| Database    | MySQL 8.x                         |
| Connectivity| JDBC (MySQL Connector/J)          |
| Server      | Apache Tomcat 9 / 10              |
| Build Tool  | Maven 3.x (optional)              |

---

## Project Structure

```
IPL_Tournament_System/
├── database/
│   └── ipl_db.sql                  ← Database schema + sample data
├── src/
│   ├── controller/
│   │   ├── LoginServlet.java
│   │   ├── TeamServlet.java
│   │   ├── PlayerServlet.java
│   │   └── MatchServlet.java
│   ├── dao/
│   │   ├── DBConnection.java
│   │   ├── LoginDAO.java
│   │   ├── TeamDAO.java
│   │   ├── PlayerDAO.java
│   │   └── MatchDAO.java
│   └── model/
│       ├── Team.java
│       ├── Player.java
│       └── Match.java
├── WebContent/
│   ├── css/
│   │   └── style.css
│   ├── js/
│   │   └── validation.js
│   ├── pages/
│   │   ├── dashboard.jsp
│   │   ├── team.jsp
│   │   ├── player.jsp
│   │   ├── match.jsp
│   │   ├── points.jsp
│   │   └── error.jsp
│   ├── WEB-INF/
│   │   ├── web.xml
│   │   └── lib/                    ← Place mysql-connector-j-8.x.jar here
│   └── login.jsp
├── pom.xml                         ← Maven build config
└── README.md
```

---

## Prerequisites

Install the following before running:

1. **JDK 11+** — https://adoptium.net
2. **Eclipse IDE (Enterprise Edition)** — https://www.eclipse.org/downloads/
3. **Apache Tomcat 9 or 10** — https://tomcat.apache.org
4. **MySQL Server 8.x + MySQL Workbench** — https://dev.mysql.com/downloads/
5. **MySQL Connector/J** — https://dev.mysql.com/downloads/connector/j/
   - Download the JAR and place it in `WebContent/WEB-INF/lib/`

---

## Database Setup

1. Open MySQL Workbench (or MySQL CLI).
2. Run the provided SQL script:

```sql
source /path/to/IPL_Tournament_System/database/ipl_db.sql
```

Or copy-paste the contents of `database/ipl_db.sql` into Workbench and execute.

3. Update the database password in `src/dao/DBConnection.java`:

```java
private static final String PASSWORD = "your_mysql_password";
```

---

## Project Setup (Eclipse)

1. Open Eclipse IDE (Enterprise Edition).
2. **File → Import → Existing Maven Projects** → Select the project root folder.
3. Right-click the project → **Build Path → Configure Build Path**.
4. Ensure `mysql-connector-j-8.x.jar` is listed under **Libraries**.
5. Right-click the project → **Properties → Targeted Runtimes** → select your Tomcat server.

### Manual (without Maven)
1. **File → New → Dynamic Web Project**
2. Project Name: `IPL_Tournament_System`
3. Target Runtime: Apache Tomcat 9.x
4. Copy all source files to their respective packages under `src/`
5. Copy `WebContent/` files to `WebContent/`
6. Copy `mysql-connector-j.jar` → `WebContent/WEB-INF/lib/`

---

## Running the Application

1. Start MySQL server.
2. In Eclipse: right-click project → **Run As → Run on Server** → select Tomcat.
3. Open your browser and navigate to:

```
http://localhost:8080/IPL_Tournament_System/login.jsp
```

---

## Features

| Feature         | Description                                           |
|-----------------|-------------------------------------------------------|
| 🔐 Admin Login  | Secure session-based authentication                   |
| 🏟️ Teams        | Add, view, and delete IPL franchise teams             |
| 🏏 Players      | Add players with roles, assign to teams               |
| 📋 Matches      | Record match results; winner gets +2 points           |
| 🏆 Points Table | Live standings sorted by points (with medals 🥇🥈🥉) |
| 🚪 Logout       | Secure session invalidation                           |

---

## Default Credentials

| Username | Password |
|----------|----------|
| `admin`  | `admin`  |

> ⚠️ **Change these before deploying to any public environment!**

---

## Assumptions

The following assumptions were made where the source document was silent:

1. **Player role** is stored as a free-text string (`Batsman`, `Bowler`, `All-Rounder`, `Wicket-Keeper`).
2. **Match deletion** does not reverse points — points are permanent once awarded (per original spec).
3. **Transaction safety** — `MatchDAO.addMatch()` uses a DB transaction so either both the match insert and points update succeed, or neither does.
4. **Password storage** — plain text as per original spec; BCrypt hashing is recommended for production.
5. **Pages folder** — JSPs are placed in `WebContent/pages/` for cleaner structure; only `login.jsp` sits at the root.
6. **Sample data** — four IPL teams and eight players are inserted for easy testing.
