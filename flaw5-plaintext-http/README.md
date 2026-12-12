# Flaw 5: Plaintext HTTP and No TLS

## 1. Vulnerability Description

Plaintext HTTP communication does not encrypt data transmitted between a client and a server.

When login credentials are submitted through an HTTP connection, sensitive information such as usernames and passwords may be exposed to an attacker who can observe the network traffic.

**Vulnerable Endpoint:**

```http
POST /login
```

## 2. Security Impact

Transmitting login credentials without encryption creates a risk of credential exposure. An attacker with access to the communication path may be able to read sensitive information transmitted through the HTTP request.

## 3. Secure Implementation

The vulnerability is addressed by configuring **HTTPS using Transport Layer Security (TLS)**.

The implementation includes:

- `VulnerableLoginController.java` – Demonstrates a login endpoint that accepts form data over HTTP.
- `application.properties` – Configures HTTPS, the server port, and the PKCS12 keystore.

The HTTPS configuration is:

```properties
server.port=8443
server.ssl.enabled=true
server.ssl.key-store=classpath:keystore.p12
server.ssl.key-store-password=${KEYSTORE_PASSWORD}
server.ssl.key-store-type=PKCS12
server.ssl.key-alias=securitydemo
```

The keystore password is supplied through an environment variable rather than being hardcoded in the configuration shared publicly.

## 4. Testing and Results

The implementation is tested using cURL to compare HTTP and HTTPS communication.

### HTTP Communication

A login request is sent through an HTTP connection.

**Expected Result:** The request data, including the submitted form parameters, can be observed in the client-side HTTP trace.

### HTTPS Communication

The same login request is sent through an HTTPS connection.

**Expected Result:** The connection is established using TLS, and the server returns HTTP 200 OK.

The `-k` option may be used during local testing because the demonstration uses a self-signed certificate. It skips certificate verification but does not disable TLS encryption.

## 5. Conclusion

The implementation demonstrates how HTTPS and TLS protect data transmitted between clients and servers by encrypting communication. Using HTTPS helps prevent sensitive login credentials from being exposed through passive network observation.
