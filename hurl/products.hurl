# Products API Tests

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

# 2. Get all products
GET http://localhost:8080/api/product?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 3. Create a new product (Multipart)
POST http://localhost:8080/api/product/create
Authorization: Bearer {{admin_token}}
[MultipartFormData]
merchantId: 1
categoryId: 1
name: Espresso Beans
description: Fresh roasted dark espresso beans
price: 55000
countInStock: 80
brand: Starbucks
weight: 250
rating: 5
slugProduct: espresso-beans
imageProduct: file,product_image.jpg;
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
[Captures]
new_product_id: jsonpath "$.data.id"

# 4. Get active products
GET http://localhost:8080/api/product/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 5. Get product by ID
GET http://localhost:8080/api/product/{{new_product_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_product_id}}

# 6. Find products by merchant ID
GET http://localhost:8080/api/product/merchant/1?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 7. Find products by category name
GET http://localhost:8080/api/product/category/coffee?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 8. Update product (Multipart)
POST http://localhost:8080/api/product/update/{{new_product_id}}
Authorization: Bearer {{admin_token}}
[MultipartFormData]
merchantId: 1
categoryId: 1
name: Premium Espresso Beans
description: Special selection fresh roasted dark espresso beans
price: 60000
countInStock: 75
brand: Starbucks Reserve
weight: 250
rating: 5
slugProduct: premium-espresso-beans
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Trash product
POST http://localhost:8080/api/product/trashed/{{new_product_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Get trashed products
GET http://localhost:8080/api/product/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 11. Restore product
POST http://localhost:8080/api/product/restore/{{new_product_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 12. Trash product again for deletion
POST http://localhost:8080/api/product/trashed/{{new_product_id}}
Authorization: Bearer {{admin_token}}
HTTP 200

# 13. Delete product permanently
DELETE http://localhost:8080/api/product/permanent/{{new_product_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
