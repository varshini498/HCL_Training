# JWT Authentication Flow

```mermaid
sequenceDiagram
    participant C as Client
    participant A as Auth Controller
    participant D as Database
    participant J as JWT Service
    participant F as JWT Filter
    participant B as Books API

    C->>A: POST /auth/login
    A->>D: Verify credentials
    D-->>A: User details
    A->>J: Generate tokens
    J-->>C: Access and refresh tokens

    C->>F: GET /api/v1/books + Bearer token
    F->>J: Validate token

    alt Valid token
        F->>B: Authenticated request
        B-->>C: 200 OK
    else Invalid or expired token
        F-->>C: 401 Unauthorized
    end

    C->>A: POST /auth/refresh
    A->>J: Validate and rotate refresh token
    J-->>C: New access and refresh tokens

    C->>A: POST /auth/logout
    A->>J: Revoke supplied tokens
    A-->>C: 204 No Content
```