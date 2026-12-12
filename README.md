
# GovE-Citizen Security Improvements

## Project Overview
This repository contains secure code implementations for selected vulnerabilities identified in the GovE-Citizen case study for TTTN3133 Secure Programming.

## Project Scope
This repository focuses on:

- Flaw 4: Privilege Escalation
- Flaw 5: Plaintext HTTP and No TLS

## Vulnerabilities and Improvements

### Flaw 4: Privilege Escalation
- Vulnerability: Insufficient server-side authorization.
- Proposed improvement: Implement server-side access control and role verification.
- Testing: Verify that unauthorized users cannot perform administrative actions.

### Flaw 5: Plaintext HTTP and No TLS
- Vulnerability: Login credentials are transmitted without transport encryption.
- Proposed improvement: Configure HTTPS using TLS.
- Testing: Verify secure HTTPS communication.

## Repository Structure

- `flaw4-privilege-escalation/` – Flaw 4 implementation.
- `flaw5-plaintext-http/` – Flaw 5 implementation.

## Technologies
To be confirmed based on the selected implementation.

## Author
GitHub: [fifi-natasha](https://github.com/fifi-natasha)

## Course
TTTN3133 Secure Programming  
Semester I 2026/2027
