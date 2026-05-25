# Transactions API Tests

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

# 2. Get all transactions
GET http://localhost:8080/api/transaction?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 3. Create a new transaction
POST http://localhost:8080/api/transaction/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "orderID": 1,
  "merchantID": 1,
  "paymentMethod": "CASH",
  "amount": 30000,
  "paymentStatus": "SUCCESS"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
[Captures]
new_transaction_id: jsonpath "$.data.id"

# 4. Get active transactions
GET http://localhost:8080/api/transaction/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 5. Get transaction by ID
GET http://localhost:8080/api/transaction/{{new_transaction_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_transaction_id}}

# 6. Find transactions by merchant ID
GET http://localhost:8080/api/transaction/merchant/1?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 7. Update transaction
POST http://localhost:8080/api/transaction/update/{{new_transaction_id}}
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "orderID": 1,
  "merchantID": 1,
  "paymentMethod": "QRIS",
  "amount": 32000,
  "paymentStatus": "SUCCESS"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 8. Get monthly success stats
GET http://localhost:8080/api/transaction/monthly-success?year=2026&month=5
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Get yearly success stats
GET http://localhost:8080/api/transaction/yearly-success?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Get monthly failed stats
GET http://localhost:8080/api/transaction/monthly-failed?year=2026&month=5
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 11. Get yearly failed stats
GET http://localhost:8080/api/transaction/yearly-failed?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 12. Get merchant monthly success stats
GET http://localhost:8080/api/transaction/merchant/monthly-success?merchantId=1&year=2026&month=5
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 13. Get merchant yearly success stats
GET http://localhost:8080/api/transaction/merchant/yearly-success?merchantId=1&year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 14. Get monthly method stats (success)
GET http://localhost:8080/api/transaction/monthly-method-success?year=2026&month=5
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 15. Get yearly method stats (success)
GET http://localhost:8080/api/transaction/yearly-method-success?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 16. Trash transaction
POST http://localhost:8080/api/transaction/trashed/{{new_transaction_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 17. Get trashed transactions
GET http://localhost:8080/api/transaction/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 18. Restore transaction
POST http://localhost:8080/api/transaction/restore/{{new_transaction_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 19. Trash transaction again for deletion
POST http://localhost:8080/api/transaction/trashed/{{new_transaction_id}}
Authorization: Bearer {{admin_token}}
HTTP 200

# 20. Delete transaction permanently
DELETE http://localhost:8080/api/transaction/permanent/{{new_transaction_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
