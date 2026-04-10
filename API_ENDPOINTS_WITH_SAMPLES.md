# FoodDeliveryApp API Endpoints with Sample Data

## Base URL: `http://localhost:8080`

---

## 1. Admin Controller (`/api/admin`)

### GET `/api/admin/restaurants`
**Description:** Get all restaurants (Admin only)  
**Headers:** `Authorization: Bearer <admin-token>`  
**Response:** Array of `RestaurantViewDto` with authorization status
```json
[
  {
    "restaurantId": 1,
    "restaurantName": "Pizza Palace",
    "managerName": "John Doe",
    "contactNumber": "9876543210",
    "authorizationStatus": "PENDING",
    "address": {
      "city": "Mumbai",
      "street": "MG Road",
      "zip": "400001"
    }
  }
]
```

### GET `/api/admin/customers`
**Description:** Get all customers (Admin only)  
**Headers:** `Authorization: Bearer <admin-token>`  
**Response:** Array of CustomerViewDto (without email/password)
```json
[
  {
    "customerId": 1,
    "firstName": "Alice",
    "lastName": "Smith",
    "age": 25,
    "mobileNumber": "9123456789",
    "address": {
      "city": "Mumbai",
      "doorNo": "45",
      "street": "Park Street"
    }
  }
]
```

### PUT `/api/admin/restaurants/{id}/approve`
**Description:** Approve a restaurant authorization request (Admin only)  
**Headers:** `Authorization: Bearer <admin-token>`  
**Response:** Restaurant approval confirmation with `authorizationStatus = APPROVED`

### PUT `/api/admin/restaurants/{id}/reject`
**Description:** Reject a restaurant authorization request (Admin only)  
**Headers:** `Authorization: Bearer <admin-token>`  
**Response:** Restaurant rejection confirmation with `authorizationStatus = REJECTED`

### DELETE `/api/admin/restaurants/{id}`
**Description:** Delete restaurant by ID (Admin only)  
**Headers:** `Authorization: Bearer <admin-token>`  
**Response:** `"Restaurant deleted successfully"`

### DELETE `/api/admin/customers/{id}`
**Description:** Delete customer by ID (Admin only)  
**Headers:** `Authorization: Bearer <admin-token>`  
**Response:** `"Customer deleted successfully"`

---

## 2. Restaurant Controller (`/api/restaurants`)

### POST `/api/restaurants`
**Description:** Create new restaurant. The `authorizationStatus` is set to `PENDING` by default.  
**Request Body:**
```json
{
  "restaurantName": "Burger King",
  "managerName": "Mike Johnson",
  "contactNumber": "9876543211",
  "restaurantEmail": "burger@king.com",
  "password": "restaurant123",
  "address": {
    "city": "Delhi",
    "street": "Connaught Place",
    "zip": "110001"
  }
}
```
**Response:** Restaurant entity with generated ID

### PUT `/api/restaurants/update/{id}`
**Description:** Update restaurant by ID  
**Request Body:** Same as POST with updated fields  
**Response:** Updated restaurant entity

### DELETE `/api/restaurants/delete/{id}`
**Description:** Delete restaurant by ID  
**Response:** `"Restaurant deleted with ID: {id}"`

### GET `/api/restaurants/view/{id}`
**Description:** Get restaurant by ID  
**Response:** RestaurantViewDto (without email/password)

### GET `/api/restaurants`
**Description:** Get all restaurants  
**Response:** Array of RestaurantViewDto

### GET `/api/restaurants/city/{city}`
**Description:** Get restaurants by city  
**Response:** Array of RestaurantViewDto for specified city

### POST `/api/restaurants/{restaurantId}/items`
**Description:** Add item to restaurant  
**Request Body:**
```json
{
  "itemName": "Cheese Burger",
  "category": "FastFood",
  "quantity": 25,
  "cost": 180
}
```
**Response:** Item entity with restaurant association

### GET `/api/restaurants/{restaurantId}/items`
**Description:** Get items for specific restaurant  
**Response:** Array of Item entities

### GET `/api/restaurants/items/category/{category}`
**Description:** Get items by category  
**Response:** Array of Item entities

### GET `/api/restaurants/items/restaurant/{restaurantId}`
**Description:** Get items by restaurant ID  
**Response:** Array of Item entities

### GET `/api/restaurants/items/name/{itemName}`
**Description:** Search items by name  
**Response:** Array of Item entities matching search term

---

## 3. Customer Controller (`/api/customers`)

### GET `/api/customers`
**Description:** Get all customers  
**Response:** Array of CustomerViewDto (without email/password)

### POST `/api/customers`
**Description:** Create new customer  
**Request Body:**
```json
{
  "firstName": "Bob",
  "lastName": "Wilson",
  "age": 30,
  "mobileNumber": "9123456790",
  "email": "bob@example.com",
  "password": "customer123",
  "address": {
    "city": "Bangalore",
    "doorNo": "123",
    "street": "MG Road"
  }
}
```
**Response:** Customer entity with generated ID

### GET `/api/customers/{id}`
**Description:** Get customer by ID  
**Response:** CustomerViewDto (without email/password)

### PUT `/api/customers/{id}`
**Description:** Update customer by ID  
**Request Body:** Same as POST with updated fields  
**Response:** Updated customer entity

### DELETE `/api/customers/{id}`
**Description:** Delete customer by ID  
**Response:** `"Customer deleted successfully"`

---

## 4. Item Controller (`/api/items`)

### GET `/api/items`
**Description:** Get all items  
**Response:** Array of Item entities

### GET `/api/items/{id}`
**Description:** Get item by ID  
**Response:** Item entity

### POST `/api/items`
**Description:** Create new item (without restaurant association)  
**Request Body:**
```json
{
  "itemName": "French Fries",
  "category": "Sides",
  "quantity": 50,
  "cost": 80
}
```
**Response:** Item entity with generated ID

### POST `/api/items/restaurant/{restaurantId}`
**Description:** Add item to specific restaurant  
**Request Body:** Same as above  
**Response:** Item entity with restaurant association

### PUT `/api/items/{id}`
**Description:** Update item by ID  
**Request Body:** Item fields to update  
**Response:** Updated item entity

### DELETE `/api/items/{id}`
**Description:** Delete item by ID  
**Response:** `"Item deleted successfully"`

### GET `/api/items/category/{category}`
**Description:** Get items by category  
**Response:** Array of Item entities

### GET `/api/items/restaurant/{restaurantId}`
**Description:** Get items by restaurant ID  
**Response:** Array of Item entities

### GET `/api/items/search/{itemName}`
**Description:** Search items by name  
**Response:** Array of Item entities matching search term

---

## 5. FoodCart Controller (`/api/cart`)

### POST `/api/cart/add/{customerId}`
**Description:** Add item to customer's cart  
**Request Body:**
```json
{
  "itemId": 1,
  "quantity": 2
}
```
**Response:** FoodCart entity with updated items

### GET `/api/cart/{customerId}`
**Description:** Get customer's cart  
**Response:** FoodCart entity with all items

### GET `/api/cart/view/{customerId}`
**Description:** View customer's cart (alias for above)  
**Response:** FoodCart entity

### GET `/api/cart/items/{customerId}`
**Description:** Get items in customer's cart  
**Response:** Array of Item entities in cart

### DELETE `/api/cart/clear/{customerId}`
**Description:** Clear customer's cart  
**Response:** `"Cart cleared for customer: {customerId}"`

---

## 6. Order Controller (`/api/orders`)

### POST `/api/orders`
**Description:** Place new order from customer's cart  
**Request Body:**
```json
{
  "customerId": 1
}
```
**Response:** Order entity with generated ID

### GET `/api/orders`
**Description:** Get all orders  
**Response:** Array of Order entities

### GET `/api/orders/customer/{customerId}`
**Description:** Get all orders placed by a specific customer  
**Response:** Array of Order entities for the given customer
```json
[
  {
    "orderId": 1,
    "customerId": 1,
    "totalAmount": 850.0,
    "status": "PLACED",
    "orderDate": "2026-03-30T22:30:00"
  }
]
```

### GET `/api/orders/restaurant/{restaurantId}`
**Description:** Get all orders that contain food items from a specific restaurant  
**Response:** Array of Order entities for the given restaurant
```json
[
  {
    "orderId": 1,
    "customerId": 1,
    "totalAmount": 850.0,
    "status": "PLACED",
    "orderDate": "2026-03-30T22:30:00"
  }
]
```

### GET `/api/orders/{id}`
**Description:** Get order by ID  
**Response:** Order entity

### DELETE `/api/orders/{id}`
**Description:** Delete order by ID  
**Response:** `"Order deleted"`

### PUT `/api/orders/{orderId}/status`
**Description:** Update order status  
**Request Body:** Query param `status=PENDING|CONFIRMED|DELIVERED|CANCELLED`  
**Response:** Updated Order entity

---

## 7. Billing Controller (`/api/bills`)

### POST `/api/bills/{orderId}`
**Description:** Generate bill for order  
**Response:** Bill entity with calculated total

### GET `/api/bills/order/{orderId}`
**Description:** Get bill by order ID  
**Response:** Bill entity

### GET `/api/bills/customer/{customerId}`
**Description:** Get all bills for customer  
**Response:** Array of Bill entities

### GET `/api/bills/payment-options`
**Description:** Get the available payment options for the user  
**Response:** `["CASH_ON_DELIVERY", "ONLINE", "UPI"]`

### PUT `/api/bills/{billId}/pay`
**Description:** Pay a bill using one of the supported methods. When payment succeeds, `paymentStatus` is automatically updated to `PAID`.  
**Request Body:**
```json
{
  "paymentMethod": "CASH_ON_DELIVERY"
}
```
**Allowed Values:** `CASH_ON_DELIVERY`, `ONLINE`, `UPI`  
**Response:** Updated Bill entity with `paymentMethod` and `paymentStatus = PAID`

### PUT `/api/bills/{billId}/status`
**Description:** Update payment status manually (optional/admin use)  
**Request Body:** Query param `status=PENDING|PAID|CANCELLED`  
**Response:** Updated Bill entity

---

## 8. Auth Controller (`/api/auth`)

### POST `/api/auth/login`
**Description:** User login  
**Request Body:**
```json
{
  "email": "user@example.com",
  "password": "password123"
}
```
**Response:** Auth token and user details

### POST `/api/auth/register`
**Description:** User registration  
**Request Body:** User details (customer or restaurant)  
**Response:** Registration confirmation

---

## 9. Food Controller (`/api/foods`)

### POST `/api/foods`
**Description:** Add food item (legacy endpoint)  
**Request Body:** Food creation data  
**Response:** Food entity

### GET `/api/foods`
**Description:** Get all foods  
**Response:** Array of Food entities

### GET `/api/foods/{id}`
**Description:** Get food by ID  
**Response:** Food entity

### PUT `/api/foods/{id}`
**Description:** Update food by ID  
**Request Body:** Updated food data  
**Response:** Updated Food entity

### DELETE `/api/foods/{id}`
**Description:** Delete food by ID  
**Response:** `"Food deleted successfully"`

---

## Sample Data Flow

1. **Create Restaurant:**
   ```bash
   curl -X POST "http://localhost:8080/api/restaurants" \
     -H "Content-Type: application/json" \
     -d '{"restaurantName":"Pizza Hut","managerName":"Tom","contactNumber":"9999999999","restaurantEmail":"pizza@test.com","password":"pass","address":{"city":"Mumbai","street":"Andheri","zip":"400001"}}'
   ```

2. **Add Items to Restaurant:**
   ```bash
   curl -X POST "http://localhost:8080/api/items/restaurant/1" \
     -H "Content-Type: application/json" \
     -d '{"itemName":"Margherita Pizza","category":"Pizza","quantity":10,"cost":200}'
   ```

3. **Create Customer:**
   ```bash
   curl -X POST "http://localhost:8080/api/customers" \
     -H "Content-Type: application/json" \
     -d '{"firstName":"John","lastName":"Doe","age":25,"mobileNumber":"8888888888","email":"john@test.com","password":"pass","address":{"city":"Mumbai","doorNo":"10","street":"Bandra"}}'
   ```

4. **Add to Cart:**
   ```bash
   curl -X POST "http://localhost:8080/api/cart/add/1" \
     -H "Content-Type: application/json" \
     -d '{"itemId":1,"quantity":2}'
   ```

5. **Place Order:**
   ```bash
   curl -X POST "http://localhost:8080/api/orders" \
     -H "Content-Type: application/json" \
     -d '{"customerId":1}'
   ```

6. **View Orders by Customer:**
   ```bash
   curl -X GET "http://localhost:8080/api/orders/customer/1"
   ```

7. **View Orders by Restaurant:**
   ```bash
   curl -X GET "http://localhost:8080/api/orders/restaurant/1"
   ```

8. **Generate Bill:**
   ```bash
   curl -X POST "http://localhost:8080/api/bills/1"
   ```

9. **Check Payment Options:**
   ```bash
   curl -X GET "http://localhost:8080/api/bills/payment-options"
   ```

10. **Pay Bill:**
   ```bash
   curl -X PUT "http://localhost:8080/api/bills/1/pay" \
     -H "Content-Type: application/json" \
     -d '{"paymentMethod":"UPI"}'
   ```

---

## Error Responses

- **400 Bad Request:** Invalid input data
- **403 Forbidden:** Insufficient permissions (admin endpoints)
- **404 Not Found:** Resource not found
- **500 Internal Server Error:** Server error (check logs)

## Authentication Notes

- Admin endpoints require `Authorization: Bearer <admin-token>` header
- Regular endpoints may require user authentication depending on security configuration
- Check `AuthController` for login/registration endpoints