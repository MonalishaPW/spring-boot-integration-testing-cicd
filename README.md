# Spring Boot Integration Testing & CI/CD Pipeline Simulation (Yuva Internship - Week 5)

## 📌 Project Overview
This repository contains the complete implementation for **Week 5 Task: Integration Testing and Continuous Deployment Simulation** developed for the Yuva Tech Backend Internship.

It showcases full-stack backend module integration testing using **JUnit 5**, **Spring Boot Test**, and **MockMvc**, along with an automated **CI/CD simulation pipeline powered by GitHub Actions**.

---

## 🚀 Key Modules & Capabilities
1. **End-to-End Integration Testing:** Verifies Controller, Service, and Repository interactions against an in-memory test database.
2. **Data Validation & Error Handling:** Unit and integration validation tests verifying HTTP 201, HTTP 400 (Bad Request), and HTTP 409 (Conflict).
3. **Automated GitHub Actions CI/CD Pipeline:** Triggers on push/PR to run tests, package artifacts, and simulate continuous deployment.

---

## 🛠 Tech Stack
- **Java 17 (LTS)**
- **Spring Boot 3.2.3** (Spring Web, Spring Data JPA, Validation, Test Starter)
- **JUnit 5 & MockMvc**
- **H2 Database**
- **GitHub Actions (CI/CD)**

---

## 🚦 CI/CD Workflow (`.github/workflows/ci-cd-pipeline.yml`)
1. **Checkout Code:** Retrieves latest codebase from branch.
2. **Setup JDK 17:** Configures Temurin Java distribution with Maven caching.
3. **Run Integration Tests:** Executes `mvn clean test` across all test suites.
4. **Build & Package:** Builds executable `.jar` artifact.
5. **Simulated Deployment:** Simulates successful deployment to cloud staging environment.
