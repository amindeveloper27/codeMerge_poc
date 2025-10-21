# Interceptor.ts Explanation

This document explains the functionality of the `Interceptor` class found in `src/app/Interceptor.ts` of the banking web application.

## Overview
The `Interceptor` is an Angular HTTP interceptor that processes all outgoing HTTP requests and incoming responses. It is responsible for:
- Caching responses for GET/POST requests
- Encrypting sensitive URL parameters
- Handling errors and session validation
- Ensuring security and performance

## Step-by-Step Functionality

### 1. Dependencies
The class injects several services:
- `Router`: For navigation
- `CommonService`: Shared logic (caching, error handling, etc.)
- `FccGlobalConfiguration`, `FccGlobalConstantService`: Configuration/constants
- `SessionValidateService`: Session management
- `EncryptionService`: Encrypting sensitive data

### 2. Main Intercept Logic
- **Captcha Reset**: If the request body contains a `captcha`, it resets a retry counter.
- **Encryption**: For certain GET requests, it encrypts sensitive URL parameters using `handleEncryption`.
- **URL Encoding**: Ensures query parameters are properly encoded.
- **Caching Flags**: Checks headers to determine if the request should be cached or if the cache should be invalidated.
- **Request Cloning**: Clones the request to add no-cache headers and possibly update the URL.
- **Caching Logic**:
  - For POST/PUT (not marked for cache): Forwards the request and handles errors.
  - For GET/POST with cache: Checks if a cached response exists, otherwise makes the request, caches the response, and returns it.
  - For other GETs: Uses a custom cache key to store/retrieve responses.
- **Returns**: An observable of the HTTP event (response or error).

### 3. Cache Key Generation
Builds a unique key for each request based on method, URL, and body to identify cached responses.

### 4. Error Handling
The `handleError` method:
- Deletes the request from cache if needed.
- Handles specific HTTP status codes (like 0, 404) and navigates to an error page or reloads the app.
- Handles localization file errors differently (no redirect).
- Handles session invalidation by calling session validation logic.
- Returns an observable error for further handling.

### 5. Encryption Handling
The `handleEncryption` method:
- Checks if request parameters need encryption.
- Iterates over parameters that require encryption, encrypts their values, and updates the request.
- Handles both flat and nested parameters (e.g., JSON in query string).

### 6. Parameter Extraction
The `extractParametersFromUrl` method parses the query string into a map for easy access.

### 7. Request Conversion
The `returnConvertedRequest` and `returenNestedConvertedRequest` methods:
- Replace parameter values in the URL with their encrypted versions.
- Clone the request with the updated URL or parameters.

### 8. JSON Check
The `isJSON` method checks if a string is valid JSON (used for nested parameter encryption).

## Mermaid Diagram: Interceptor Flow

```mermaid
flowchart TD
    A[HTTP Request Initiated] --> B{Is body contains 'captcha'?}
    B -- Yes --> C[Reset retry counter]
    B -- No --> D
    C --> D{Is GET & needs encryption?}
    D -- Yes --> E[Encrypt sensitive params]
    D -- No --> F
    E --> F[Encode URL params]
    F --> G{Special model URL?}
    G -- Yes --> H[Use urlWithParams]
    G -- No --> I[Use encoded URL]
    H --> J[Clone request with no-cache headers]
    I --> J
    J --> K{POST/PUT & not cached?}
    K -- Yes --> L[Send request, handle errors]
    K -- No --> M{Cached GET/POST?}
    M -- Yes --> N{Invalidate cache or not in cache?}
    N -- Yes --> O[Send request, cache response]
    N -- No --> P[Return cached response]
    O --> P
    M -- No --> Q{GET in buffer?}
    Q -- Yes --> R[Return buffer response]
    Q -- No --> S[Send request, buffer response]
    S --> R
    L --> T[Handle error]
    P --> T
    R --> T
    S --> T
    T --> U[Return HTTP Event/Error]
```

## Summary
This interceptor ensures that all HTTP requests are secure (encrypting sensitive parameters), efficient (caching GET/POST responses), and robust (handling errors and session issues gracefully). It’s a critical part of your banking web app’s security and performance infrastructure.
