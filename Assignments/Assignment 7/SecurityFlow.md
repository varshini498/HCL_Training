# Security Flow – Spring Security and JWT

## 1. Login-to-Protected-Request Flow

```mermaid
flowchart TD
    A[Client enters username and password] --> B[POST /auth/login]
    B --> C[Authentication Manager]
    C --> D{Valid credentials?}
    D -->|No| E[401 Unauthorized]
    D -->|Yes| F[Generate signed JWT]
    F --> G[Return JWT to client]
    G --> H[Request protected endpoint with Bearer token]
    H --> I{Valid signature and expiry?}
    I -->|No| J[401 Unauthorized]
    I -->|Yes| K{Required role available?}
    K -->|No| L[403 Forbidden]
    K -->|Yes| M[200 OK - Access granted]
```

## 2. Flow Explanation

1. The client submits the username and password.
2. Spring Security authenticates the credentials.
3. If the credentials are valid, a signed JWT is generated.
4. The client sends the JWT in the Authorization header.
5. Spring Security validates the token signature and expiry.
6. The user's role is checked against the requested endpoint.
7. Access is granted or denied based on authentication and authorization.

## 3. Token Expiry

- The JWT expires after 3600 seconds (1 hour).
- The expiry time is stored in the exp claim.
- Expired tokens are rejected with 401 Unauthorized, subject to the configured clock tolerance.
- The user must log in again to obtain a new token.

## 4. Signature Validation

- JWT tokens are signed using the HS256 algorithm.
- The server validates the signature using the secret key.
- Modified tokens or tokens with invalid signatures are rejected.
- Signature validation ensures token integrity and authenticity.

## 5. Refresh-Token Risks

- Stolen refresh tokens may allow unauthorized access.
- Long-lived refresh tokens increase security risks.
- Insecure storage may expose refresh tokens.
- Reusable refresh tokens may lead to replay attacks.
- Refresh-token rotation, secure storage and revocation can reduce these risks.

