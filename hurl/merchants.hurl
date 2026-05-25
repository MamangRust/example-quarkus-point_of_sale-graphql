# Merchants API Tests

# 1. Login as admin
POST http://localhost:8080/api/auth/login
Content-Type: application/json
{
  "usernameOrEmail": "admin@mail.com",
  "password": "password"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.access_token" exists
[Captures]
admin_token: jsonpath "$.data.access_token"

# 2. Get all merchants
GET http://localhost:8080/api/merchant?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 3. Create a new merchant
POST http://localhost:8080/api/merchant/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "userId": 1,
  "name": "Hurl Test Merchant",
  "description": "Merchant for automated Hurl testing",
  "address": "123 Test St",
  "contactEmail": "testmerchant@example.com",
  "contactPhone": "+1234567890",
  "status": "ACTIVE"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
[Captures]
new_merchant_id: jsonpath "$.data.id"

# 4. Get active merchants
GET http://localhost:8080/api/merchant/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 5. Get merchant by ID
GET http://localhost:8080/api/merchant/{{new_merchant_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_merchant_id}}

# 6. Update merchant
POST http://localhost:8080/api/merchant/update/{{new_merchant_id}}
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "merchantId": {{new_merchant_id}},
  "userId": 1,
  "name": "Hurl Test Merchant Updated",
  "description": "Merchant updated description",
  "address": "456 Test Rd",
  "contactEmail": "updateteste@example.com",
  "contactPhone": "+0987654321",
  "status": "ACTIVE"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 7. Trash merchant
POST http://localhost:8080/api/merchant/trashed/{{new_merchant_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 8. Get trashed merchants
GET http://localhost:8080/api/merchant/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Restore merchant
POST http://localhost:8080/api/merchant/restore/{{new_merchant_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Trash merchant again for deletion
POST http://localhost:8080/api/merchant/trashed/{{new_merchant_id}}
Authorization: Bearer {{admin_token}}
HTTP 200

# 11. Delete merchant permanently
DELETE http://localhost:8080/api/merchant/permanent/{{new_merchant_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
