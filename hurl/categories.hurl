# Categories API Tests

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

# 2. Get all categories
GET http://localhost:8080/api/category?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 3. Create a new category
POST http://localhost:8080/api/category/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "name": "Food and Beverage",
  "description": "Snacks, drinks, meals and coffee",
  "slugCategory": "food-and-beverage"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
[Captures]
new_category_id: jsonpath "$.data.id"

# 4. Get active categories
GET http://localhost:8080/api/category/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 5. Get category by ID
GET http://localhost:8080/api/category/{{new_category_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_category_id}}

# 6. Update category
POST http://localhost:8080/api/category/update/{{new_category_id}}
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "categoryId": {{new_category_id}},
  "name": "Food and Drinks",
  "description": "Food and drinks updated description",
  "slugCategory": "food-and-drinks"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 7. Get monthly total pricing stats
GET http://localhost:8080/api/category/monthly-total-pricing?year=2026&month=5
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 8. Get yearly total pricing stats
GET http://localhost:8080/api/category/yearly-total-pricing?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Get merchant monthly total pricing stats
GET http://localhost:8080/api/category/merchant/monthly-total-pricing?merchantId=1&year=2026&month=5
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Get merchant yearly total pricing stats
GET http://localhost:8080/api/category/merchant/yearly-total-pricing?merchantId=1&year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 11. Get category monthly total pricing stats by ID
GET http://localhost:8080/api/category/mycategory/monthly-total-pricing?categoryId={{new_category_id}}&year=2026&month=5
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 12. Get category yearly total pricing stats by ID
GET http://localhost:8080/api/category/mycategory/yearly-total-pricing?categoryId={{new_category_id}}&year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 13. Get monthly pricing stats
GET http://localhost:8080/api/category/monthly-pricing?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 14. Get yearly pricing stats
GET http://localhost:8080/api/category/yearly-pricing?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 15. Trash category
POST http://localhost:8080/api/category/trashed/{{new_category_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 16. Get trashed categories
GET http://localhost:8080/api/category/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 17. Restore category
POST http://localhost:8080/api/category/restore/{{new_category_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 18. Trash category again for deletion
POST http://localhost:8080/api/category/trashed/{{new_category_id}}
Authorization: Bearer {{admin_token}}
HTTP 200

# 19. Delete category permanently
DELETE http://localhost:8080/api/category/permanent/{{new_category_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
