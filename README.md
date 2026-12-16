<p align="center"><img src="logo.svg" width="100" alt="Sukshma logo"></p>

<h1 align="center">Sukshma</h1>

**Online Instrument Verification and Certificate Portal**

A Java full stack web application that manages the verification of measuring instruments, from registration and inspection to approval and a downloadable PDF certificate. Built as a hackathon prototype for the Sukshma Tech team.

## Features

- Customer registration and login with BCrypt password hashing
- Role-based access for Customer, Officer and Admin
- Instrument registration with unique serial numbers
- Verification requests with assignment to officers
- Multiple inspection readings with automatic error calculation and pass/fail result
- Admin approval or rejection
- PDF certificate download and public certificate validation

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3.4, Spring Security, Spring Data JPA |
| Frontend | Thymeleaf, HTML, CSS, JavaScript |
| Database | H2 (default), MySQL 8 (optional) |
| PDF | OpenPDF |
| Build | Maven |

## Screenshots

## Screenshots

### Home
![Home page](home.png)

### Dashboard
![Dashboard](dashboard.png)

### Instrument Registration
![Instrument registration form](register-instrument.png)

### Inspection Record
![Inspection readings](inspection.png)

### Certificates
![Certificates list](certificates.png)

## Getting Started

**Requirements:** JDK 17 or newer and Maven 3.9 or newer.

```bash
git clone https://github.com/bharathkumaritte/sukshma.git
cd sukshma
mvn spring-boot:run
```

Open http://localhost:8080. No database setup is needed, as data is stored in the `data/` folder using H2.

To use MySQL instead, set `DB_USERNAME` and `DB_PASSWORD`, then run:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

## Demo Accounts

| Role | Email | Password |
|---|---|---|
| Admin | admin@sukshma.in | Admin@123 |
| Officer | officer@sukshma.in | Officer@123 |

Customers sign up on the registration page. These accounts are for local demonstration only.

## Workflow

1. The customer registers an instrument and submits a verification request.
2. The admin assigns the request to an officer.
3. The officer records readings and sends it for approval.
4. The admin approves or rejects it. Approval is blocked if any reading exceeds tolerance.
5. The customer downloads the PDF certificate, which anyone can validate by its number.

## Limitations

- This is a prototype. Its certificates are demonstration records, not legal metrological certification.
- Tolerances must be entered by an authorized user from the relevant standard.
- QR codes, email alerts, audit trail, pagination and production hardening are not included.
