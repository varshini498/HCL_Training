# Day 39 – AI Integration (Security)

## Objective

Review representative AI-generated security configurations, identify vulnerabilities and provide corrected implementations.

**Note:** These are practice configurations prepared because the trainer-provided configurations were unavailable.

## Configuration 1 – Insecure Spring Security Configuration

### Vulnerable Code

```java
http
    .csrf(csrf -> csrf.disable())
    .authorizeHttpRequests(auth -> auth
        .requestMatchers("/api/**").permitAll()
        .anyRequest().permitAll()
    );
```

### Identified Flaws

| Flaw | Risk |
|---|---|
| Broad permitAll | Unauthorized API access |
| All remaining endpoints are public | Sensitive endpoints exposed |
| Missing role-based authorization | Privilege escalation |
| CSRF disabled without justification | Potential CSRF attacks when cookie-based authentication is used |

### Corrected Code

```java
http
    .csrf(csrf -> csrf.disable())
    .sessionManagement(session ->
        session.sessionCreationPolicy(
            SessionCreationPolicy.STATELESS
        )
    )
    .authorizeHttpRequests(auth -> auth
        .requestMatchers(
            HttpMethod.POST, "/auth/login"
        ).permitAll()
        .requestMatchers("/api/admin/**")
            .hasRole("ADMIN")
        .requestMatchers("/api/**")
            .hasAnyRole("USER", "ADMIN")
        .anyRequest().denyAll()
    );
```

CSRF is disabled here because the application is assumed to use stateless bearer-token authentication without authentication cookies. A JWT validation filter must also be configured.

## Configuration 2 – Insecure JWT Implementation

### Vulnerable Code

```java
private String secret = "123456";

public String generateToken(String username) {

    System.out.println("Generating token for " + username);

    String token = Jwts.builder()
        .subject(username)
        .signWith(getSigningKey())
        .compact();

    System.out.println(token);

    return token;
}
```

### Identified Flaws

| Flaw | Risk |
|---|---|
| Hardcoded secret | Secret exposure |
| Weak signing key | Insecure signing or key rejection |
| Missing expiration | Tokens remain valid indefinitely |
| Complete token printed in logs | Token theft |
| Missing issued-at claim | Reduced token traceability |

### Corrected Code

```java
@Value("${jwt.secret}")
private String secret;

private SecretKey getSigningKey() {
    return Keys.hmacShaKeyFor(
        Decoders.BASE64.decode(secret)
    );
}

public String generateToken(String username) {

    long now = System.currentTimeMillis();

    return Jwts.builder()
        .id(UUID.randomUUID().toString())
        .subject(username)
        .claim("type", "access")
        .issuedAt(new Date(now))
        .expiration(new Date(now + 300000))
        .signWith(getSigningKey())
        .compact();
}
```

### Configuration

```properties
jwt.secret=${JWT_SECRET}
```

Use a securely generated signing key of at least 256 bits for HS256. Never log complete access or refresh tokens.

## Configuration 3 – Missing Resource Ownership Checks

### Vulnerable Code

```java
@GetMapping("/students/{id}")
public Student getStudent(@PathVariable Long id) {

    return studentRepository.findById(id)
        .orElseThrow();
}
```

### Identified Flaws

| Flaw | Risk |
|---|---|
| Missing authentication requirement | Unauthorized access |
| Missing ownership validation | IDOR vulnerability |
| Missing role-based authorization | Privilege escalation |
| Returning complete entity | Possible sensitive data exposure |

### Corrected Code

```java
@PreAuthorize("hasAnyRole('STUDENT', 'ADMIN')")
@GetMapping("/students/{id}")
public StudentResponse getStudent(
        @PathVariable Long id,
        Authentication authentication) {

    Student student = studentRepository.findById(id)
        .orElseThrow(() ->
            new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Student not found"
            )
        );

    boolean isAdmin = authentication.getAuthorities()
        .stream()
        .anyMatch(authority ->
            authority.getAuthority().equals("ROLE_ADMIN")
        );

    if (!isAdmin &&
        !student.getUsername().equals(authentication.getName())) {

        throw new ResponseStatusException(
            HttpStatus.FORBIDDEN,
            "Access denied"
        );
    }

    return new StudentResponse(
        student.getId(),
        student.getName()
    );
}
```

The corrected implementation allows students to access only their own records while administrators can access all student records. Method security must be enabled.


## Conclusion

Three representative security configurations were reviewed. Security vulnerabilities were identified, their risks were documented and corrected code examples were provided.

AI-generated security code must be manually reviewed before implementation. Authentication, authorization, token validation, secret management and resource ownership must be verified independently.

The corrected snippets are illustrative and have not been compiled or runtime-tested as standalone applications.