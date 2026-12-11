# EduCampus – Integrated Student Portal & Grade Roster Engine

## 1. Project Overview

EduCampus is an Integrated Student Portal and Grade Roster Engine developed as part of the **TTTN3133 Secure Programming** course project for Semester I 2026/2027.

This project focuses on identifying common security vulnerabilities in a student portal system and implementing secure coding practices to reduce security risks.

The project provides vulnerable and secure implementations for six identified security flaws. Each vulnerable implementation demonstrates a security weakness, while the corresponding secure implementation applies appropriate mitigation techniques.

## 2. Project Objectives

- Identify and analyse security vulnerabilities in the EduCampus system.
- Demonstrate how common vulnerabilities can affect an application.
- Implement secure coding techniques to mitigate identified vulnerabilities.
- Perform Static Application Security Testing (SAST) using Semgrep.
- Analyse SAST findings and identify potential false positives.

## 3. Identified Security Vulnerabilities

The project covers the following six security flaws:

| No. | Security Flaw | Mitigation |
|---|---|---|
| 1 | Stored Cross-Site Scripting (XSS) | Input validation and output encoding |
| 2 | Session Fixation and No Session Timeout | Secure session management |
| 3 | File Upload and Path Traversal | File validation and secure file handling |
| 4 | Stack Trace Exposure and Log Forging | Error handling and secure logging |
| 5 | SQL Injection in Grade Analytics | Prepared statements |
| 6 | Hardcoded Database Password | Environment variables |

Each security flaw contains vulnerable and secure code implementations for comparison.

## 4. Repository Structure

The repository is organised into folders according to the identified security flaws.

```text
EduCampus/
│
├── documentation/
|   ├── diagrams/
|   └── final report/
|
├── database
|   ├── DBConnection.java
|   └── DBConnectionTest.java
|
├── flaw1/
|   ├── screenshots/
│   ├── vulnerable/
│   └── secure/
│
├── flaw2/
|   ├── screenshots/
│   ├── vulnerable/
│   └── secure/
│
├── flaw3/
|   ├── screenshots/
│   ├── vulnerable/
│   └── secure/
│
├── flaw4/
|   ├── screenshots/
│   ├── vulnerable/
│   └── secure/
│
├── flaw5/
|   ├── screenshots/
│   ├── vulnerable/
│   └── secure/
│
├── flaw6/
|   ├── screenshots/
│   ├── vulnerable/
│   └── secure/
│
├── SAST/
|   ├── SAST audit report/
│   ├── Scan_Results/
│   └── Screenshots/
│
└── README.md
```

## 5. Tools and Technologies

The project uses the following tools and technologies:

- **Programming Language:** Java
- **Web Technologies:** HTML
- **Database Connectivity:** JDBC
- **Database:** MySQL
- **IDE:** NetBeans
- **Version Control:** Git and GitHub
- **SAST Tool:** Semgrep

## 6. Static Application Security Testing (SAST)

Static Application Security Testing (SAST) was conducted using Semgrep to identify potential security issues in the project's source code.

The scan results are summarised below:

| Scan Information | Results |
|---|---:|
| Files Scanned | 19 |
| Rules Executed | 182 |
| Code Findings | 17 |

The findings were reviewed through manual analysis to distinguish genuine security issues from potential false positives.

Detailed scan results and false positive analysis are documented in the separate SAST Audit Report.

## 7. Secure Coding Practices

The secure implementations apply relevant secure coding practices, including:

- Input validation and whitelisting.
- Output encoding.
- Secure session management.
- Secure file upload handling.
- Prepared statements for database queries.
- Environment variables for sensitive database credentials.
- Secure error handling and logging.

## 8. Disclaimer

This project is developed for educational and academic purposes as part of the Secure Programming course. The vulnerable implementations are intentionally created to demonstrate security weaknesses in a controlled project environment.
