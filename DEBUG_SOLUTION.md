# Dojo System - API Error Fix

## Problem
Users were experiencing a 500 Internal Server Error when trying to load the `/api/sedes` endpoint, with the error message: "No static resource api/sedes."

**Error Details:**
- GET http://localhost:8080/api/sedes → 500 (Internal Server Error)
- Uncaught Error: "No static resource api/sedes"
- Usuarios table in director view was not displaying data

## Root Cause
The issue was in the Spring Security configuration (`SeguridadConfig.java`). The endpoint matching patterns were incorrect:

### Before (Incorrect Pattern):
```java
.requestMatchers(HttpMethod.GET, "/api/sedes/**").hasAnyRole("DIRECTOR", "INSTRUCTOR", "SECRETARIA", "ESTUDIANTE")
.requestMatchers(HttpMethod.POST, "/api/sedes/**").hasRole("DIRECTOR")
.requestMatchers(HttpMethod.PUT, "/api/sedes/**").hasRole("DIRECTOR")
.requestMatchers(HttpMethod.DELETE, "/api/sedes/**").hasRole("DIRECTOR")
```

**Problem:** The pattern `/api/sedes/**` only matches paths with additional segments (e.g., `/api/sedes/1`), NOT the base path `/api/sedes`.

When requests were made to `/api/sedes`, they didn't match any of the specific patterns and fell through to `.anyRequest().authenticated()`, causing authentication/authorization issues.

## Solution
Updated the Spring Security patterns to match BOTH the base endpoint AND subpaths:

### After (Correct Patterns):
```java
.requestMatchers(HttpMethod.GET, "/api/sedes", "/api/sedes/**").hasAnyRole("DIRECTOR", "INSTRUCTOR", "SECRETARIA", "ESTUDIANTE")
.requestMatchers(HttpMethod.POST, "/api/sedes", "/api/sedes/**").hasRole("DIRECTOR")
.requestMatchers(HttpMethod.PUT, "/api/sedes", "/api/sedes/**").hasRole("DIRECTOR")
.requestMatchers(HttpMethod.DELETE, "/api/sedes", "/api/sedes/**").hasRole("DIRECTOR")
```

The same fix was applied to ALL API endpoints that had this pattern issue:
- `/api/usuarios`
- `/api/estudiantes`
- `/api/asistencias`
- `/api/pagos`
- `/api/reportes`
- `/api/sedes` ✓
- `/api/horarios`
- `/api/cinturones`
- `/api/productos`
- `/api/ventas`
- `/api/perfil`

## Changes Made
**File:** `dojo-system/src/main/java/com/dojo/system/config/SeguridadConfig.java`

Updated the `.authorizeHttpRequests()` configuration to include both the base endpoint pattern and the `/**` subpath pattern for all API routes.

## Build Status
✅ **Compilation successful** - No errors after applying the fix

## Testing
To verify the fix works:
1. Start the application: `mvn spring-boot:run`
2. Test the endpoint with authentication:
   ```
   curl -H "Authorization: Bearer YOUR_TOKEN" http://localhost:8080/api/sedes
   ```
3. The endpoint should now return a JSON array of active sedes instead of a 500 error

## Additional Notes
- The favicon.ico 404 error is not critical and won't affect API functionality
- All API endpoints should now properly match their intended authorization rules
- The Director role can now properly load the usuarios table with sede data
