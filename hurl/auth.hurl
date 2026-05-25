# Auth API Tests

# 1. Login with admin credentials (PermitAll)
POST http://localhost:8080/api/auth/login
Content-Type: application/json
{
  "usernameOrEmail": "admin@mail.com",
  "password": "password"
}

HTTP 200
[Asserts]
header "Content-Type" contains "application/json"
jsonpath "$.status" == "success"
jsonpath "$.data.access_token" exists
jsonpath "$.data.refresh_token" exists

[Captures]
admin_token: jsonpath "$.data.access_token"
admin_refresh_token: jsonpath "$.data.refresh_token"


# 2. Get current user profile (RolesAllowed: ADMIN, STAFF)
GET http://localhost:8080/api/auth/me
Authorization: Bearer {{admin_token}}

HTTP 200
[Asserts]
header "Content-Type" contains "application/json"
jsonpath "$.status" == "success"
jsonpath "$.data.username" == "admin"


# 3. Refresh token (PermitAll)
POST http://localhost:8080/api/auth/refresh
Content-Type: application/json
{
  "refreshToken": "{{admin_refresh_token}}"
}

HTTP 200
[Asserts]
header "Content-Type" contains "application/json"
jsonpath "$.status" == "success"
jsonpath "$.data.access_token" exists


# 4. Register a new user (PermitAll)
POST http://localhost:8080/api/auth/register
Content-Type: application/json
{
  "username": "auth_register_test",
  "firstname": "Auth",
  "lastname": "Register",
  "email": "auth_register_test@mail.com",
  "password": "password",
  "confirmPassword": "password",
  "roleNames": ["ROLE_USER"]
}

HTTP 200
[Asserts]
header "Content-Type" contains "application/json"
jsonpath "$.status" == "success"
jsonpath "$.data.username" == "auth_register_test"