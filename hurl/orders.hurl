# Orders API Tests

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

# 2. Get all orders
GET http://localhost:8080/api/order?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 3. Create a new order
POST http://localhost:8080/api/order/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "merchantId": 1,
  "cashierId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 2,
      "price": 15000
    }
  ]
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
[Captures]
new_order_id: jsonpath "$.data.id"

# 4. Get active orders
GET http://localhost:8080/api/order/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 5. Get order by ID
GET http://localhost:8080/api/order/{{new_order_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_order_id}}

# 6. Find orders by merchant
GET http://localhost:8080/api/order/merchant/1?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 7. Update order
POST http://localhost:8080/api/order/update/{{new_order_id}}
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "orderId": {{new_order_id}},
  "cashierId": 1,
  "items": [
    {
      "orderItemId": 1,
      "productId": 1,
      "quantity": 3,
      "price": 15000
    }
  ]
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 8. Get monthly revenue stats
GET http://localhost:8080/api/order/monthly-revenue?yearMonth=202605
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Get yearly revenue stats
GET http://localhost:8080/api/order/yearly-revenue?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Get monthly total revenue stats
GET http://localhost:8080/api/order/monthly-total-revenue?year=2026&month=5
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 11. Get yearly total revenue stats
GET http://localhost:8080/api/order/yearly-total-revenue?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 12. Get merchant monthly revenue stats
GET http://localhost:8080/api/order/merchant/monthly-revenue?merchantId=1&year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 13. Get merchant yearly revenue stats
GET http://localhost:8080/api/order/merchant/yearly-revenue?merchantId=1&year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 14. Get merchant monthly total revenue stats
GET http://localhost:8080/api/order/merchant/monthly-total-revenue?merchantId=1&year=2026&month=5
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 15. Get merchant yearly total revenue stats
GET http://localhost:8080/api/order/merchant/yearly-total-revenue?merchantId=1&year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 16. Trash order
POST http://localhost:8080/api/order/trashed/{{new_order_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 17. Get trashed orders
GET http://localhost:8080/api/order/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 18. Restore order
POST http://localhost:8080/api/order/restore/{{new_order_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 19. Trash order again for deletion
POST http://localhost:8080/api/order/trashed/{{new_order_id}}
Authorization: Bearer {{admin_token}}
HTTP 200

# 20. Delete order permanently
DELETE http://localhost:8080/api/order/permanent/{{new_order_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
