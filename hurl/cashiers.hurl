# Cashiers API Tests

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

# 2. Get all cashiers
GET http://localhost:8080/api/cashier?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 3. Create a new cashier
POST http://localhost:8080/api/cashier/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "merchantId": 1,
  "userId": 1,
  "name": "Jane Cashier"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
[Captures]
new_cashier_id: jsonpath "$.data.id"

# 4. Get active cashiers
GET http://localhost:8080/api/cashier/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 5. Get cashier by ID
GET http://localhost:8080/api/cashier/{{new_cashier_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_cashier_id}}

# 6. Find cashiers by merchant
GET http://localhost:8080/api/cashier/merchant?merchantId=1&page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 7. Update cashier
POST http://localhost:8080/api/cashier/update/{{new_cashier_id}}
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "cashierId": {{new_cashier_id}},
  "name": "Jane Cashier Updated"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 8. Get monthly sales stats
GET http://localhost:8080/api/cashier/monthly-sales?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Get yearly sales stats
GET http://localhost:8080/api/cashier/yearly-sales?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Get monthly total sales stats
GET http://localhost:8080/api/cashier/monthly-total-sales?year=2026&month=5
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 11. Get yearly total sales stats
GET http://localhost:8080/api/cashier/yearly-total-sales?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 12. Get cashier monthly sales stats by ID
GET http://localhost:8080/api/cashier/mycashier/monthly-sales?cashierId={{new_cashier_id}}&year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 13. Get cashier yearly sales stats by ID
GET http://localhost:8080/api/cashier/mycashier/yearly-sales?cashierId={{new_cashier_id}}&year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 14. Get cashier monthly total sales stats by ID
GET http://localhost:8080/api/cashier/mycashier/monthly-total-sales?cashierId={{new_cashier_id}}&year=2026&month=5
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 15. Get cashier yearly total sales stats by ID
GET http://localhost:8080/api/cashier/mycashier/yearly-total-sales?cashierId={{new_cashier_id}}&year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 16. Get merchant monthly sales stats
GET http://localhost:8080/api/cashier/merchant/monthly-sales?merchantId=1&year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 17. Get merchant yearly sales stats
GET http://localhost:8080/api/cashier/merchant/yearly-sales?merchantId=1&year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 18. Get merchant monthly total sales stats
GET http://localhost:8080/api/cashier/merchant/monthly-total-sales?merchantId=1&year=2026&month=5
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 19. Get merchant yearly total sales stats
GET http://localhost:8080/api/cashier/merchant/yearly-total-sales?merchantId=1&year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 20. Trash cashier
POST http://localhost:8080/api/cashier/trashed/{{new_cashier_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 21. Get trashed cashiers
GET http://localhost:8080/api/cashier/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 22. Restore cashier
POST http://localhost:8080/api/cashier/restore/{{new_cashier_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 23. Trash cashier again for deletion
POST http://localhost:8080/api/cashier/trashed/{{new_cashier_id}}
Authorization: Bearer {{admin_token}}
HTTP 200

# 24. Delete cashier permanently
DELETE http://localhost:8080/api/cashier/permanent/{{new_cashier_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
