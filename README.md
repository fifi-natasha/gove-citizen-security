# GovE-Citizen Security Improvements

## Project Overview

This repository contains the implementation and testing of security improvements for selected vulnerabilities identified in the GovE-Citizen case study. The project is developed as part of **TTTN3133 Secure Programming**.

The main objective is to demonstrate how security vulnerabilities can be identified, exploited in a controlled environment, and mitigated through appropriate security mechanisms.

## Project Scope

This repository focuses on two security vulnerabilities:

- **Flaw 4: Privilege Escalation** : Insufficient server-side authorization that may allow unauthorized users to perform administrative operations.
- **Flaw 5: Plaintext HTTP and No TLS** : Transmission of login credentials over an unencrypted HTTP connection.

## Vulnerabilities and Security Improvements

### Flaw 4: Privilege Escalation

**Vulnerability:**  
The vulnerable endpoint does not enforce server-side authorization, allowing users without administrative privileges to access administrative functionality.

**Security Improvement:**  
Implement server-side role-based access control (RBAC) using Spring Security to restrict administrative operations to users with the ADMIN role.

**Testing:**  
Verify that a CITIZEN account receives HTTP 403 Forbidden, while an ADMIN account can successfully access the protected endpoint.

### Flaw 5: Plaintext HTTP and No TLS

**Vulnerability:**  
Login credentials are transmitted through an unencrypted HTTP connection, exposing sensitive information to potential interception.

**Security Improvement:**  
Configure HTTPS using Transport Layer Security (TLS) to encrypt communication between the client and server.

**Testing:**  
Compare the HTTP request trace with the HTTPS connection output to demonstrate the difference between unencrypted and encrypted communication.

## Repository Structure

```text
gove-citizen-security/
│
├── flaw4-privilege-escalation/
│   ├── VulnerableController.java
│   ├── SecureController.java
│   └── README.md
│
├── flaw5-plaintext-http/
│   ├── VulnerableLoginController.java
│   └── README.md
│
├── .gitignore
└── README.md
```

## Technologies Used

- Java 21
- Spring Boot
- Spring Security
- Apache Maven
- HTTPS / TLS
- cURL
- GitHub

## Testing Environment

The implementations are tested in a local development environment using HTTP and HTTPS requests through cURL.

The HTTPS configuration uses a PKCS12 keystore for TLS demonstration.

## Author

GitHub: [fifi-natasha](https://github.com/fifi-natasha)

## Course Information

**Course:** TTTN3133 Secure Programming  
**Semester:** Semester I, 2026/2027
