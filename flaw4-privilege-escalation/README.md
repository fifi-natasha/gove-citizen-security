# Flaw 4: Privilege Escalation

## 1. Vulnerability Description

Privilege escalation occurs when a user gains access to functionality or permissions beyond their authorized privileges.

In this implementation, the vulnerable administrative endpoint does not perform server-side authorization checks. Consequently, a standard user may send a request to the endpoint and attempt to perform an administrative operation.

**Vulnerable Endpoint:**

```http
POST /admin/dashboard/users/role-update
```

## 2. Security Impact

Insufficient server-side authorization may allow unauthorized users to access administrative functionality and perform actions that should be restricted to administrators.

## 3. Secure Implementation

The vulnerability is addressed using **Role-Based Access Control (RBAC)** with Spring Security.

The implementation includes:

- `VulnerableController.java` – Demonstrates the endpoint without server-side authorization.
- `SecureController.java` – Provides the protected administrative endpoint.
- `SecurityConfig.java` – Defines user roles and enforces server-side access control.

The secure endpoint is restricted to users with the ADMIN role.

```java
.requestMatchers(HttpMethod.POST,
    "/secure/admin/dashboard/users/role-update")
.hasRole("ADMIN")
```

This ensures that only authenticated users with the required administrative role can access the protected functionality.

## 4. Testing and Results

The implementation is tested using cURL requests with different user roles.

### Vulnerable Endpoint

A request can be sent to the vulnerable endpoint without authentication.

**Expected Result:** HTTP 200 OK.

### Secure Endpoint – CITIZEN Account

A standard citizen account attempts to access the protected administrative endpoint.

**Expected Result:** HTTP 403 Forbidden.

### Secure Endpoint – ADMIN Account

An administrator account accesses the protected administrative endpoint.

**Expected Result:** HTTP 200 OK.

## 5. Conclusion

The implementation demonstrates the importance of enforcing authorization on the server side. By applying role-based access control through Spring Security, administrative functionality is restricted to authorized users, reducing the risk of privilege escalation.
