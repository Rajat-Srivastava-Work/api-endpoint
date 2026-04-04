# Food Delivery App Frontend - Setup & Connection Guide

## Project Structure

### Created Folder Structure
```
food-delivery-frontend/src/app/
├── components/
│   ├── restaurant-list/
│   ├── customer-registration/
│   ├── items-list/
│   ├── cart/
│   └── order-history/
├── models/
│   ├── address.model.ts
│   ├── customer.model.ts
│   ├── restaurant.model.ts
│   ├── item.model.ts
│   ├── order.model.ts
│   ├── food.model.ts
│   ├── cart.model.ts
│   ├── bill.model.ts
│   └── auth.model.ts
├── services/
│   ├── restaurant.service.ts
│   ├── customer.service.ts
│   ├── item.service.ts
│   ├── cart.service.ts
│   ├── order.service.ts
│   ├── bill.service.ts
│   └── auth.service.ts
├── app.component.ts
├── app.component.html
├── app.routes.ts
├── app.config.ts
└── environment.ts
```

## Backend API Endpoints Mapped to Frontend

### 1. Restaurant Management
- **List all restaurants**: GET `/api/restaurants`
  - Component: `RestaurantListComponent`
  - Service: `RestaurantService.getAllRestaurants()`

- **Get restaurant by city**: GET `/api/restaurants/city/{city}`
  - Service: `RestaurantService.getRestaurantsByCity(city)`

- **Create restaurant**: POST `/api/restaurants`
  - Component: `CustomerRegistrationComponent` (can be extended)
  - Service: `RestaurantService.createRestaurant(restaurant)`

### 2. Customer Management
- **Register customer**: POST `/api/customers`
  - Component: `CustomerRegistrationComponent`
  - Service: `CustomerService.createCustomer(customer)`

- **Get customer by ID**: GET `/api/customers/{id}`
  - Service: `CustomerService.getCustomerById(id)`

- **Update customer**: PUT `/api/customers/{id}`
  - Service: `CustomerService.updateCustomer(id, customer)`

### 3. Menu Items
- **Get all items**: GET `/api/items`
  - Component: `ItemsListComponent`
  - Service: `ItemService.getAllItems()`

- **Get items by category**: GET `/api/items/category/{category}`
  - Component: `ItemsListComponent` (filter feature)
  - Service: `ItemService.getItemsByCategory(category)`

- **Get items by restaurant**: GET `/api/items/restaurant/{restaurantId}`
  - Service: `ItemService.getItemsByRestaurant(restaurantId)`

- **Search items**: GET `/api/items/search/{itemName}`
  - Service: `ItemService.searchItemsByName(itemName)`

### 4. Shopping Cart
- **Add to cart**: POST `/api/cart/add/{customerId}`
  - Component: `ItemsListComponent` (button action)
  - Service: `CartService.addToCart(customerId, itemId, quantity)`
  - Request body: `{ itemId: number, quantity: number }`

- **View cart**: GET `/api/cart/{customerId}`
  - Component: `CartComponent`
  - Service: `CartService.getCart(customerId)`

- **Get cart items**: GET `/api/cart/items/{customerId}`
  - Component: `CartComponent`
  - Service: `CartService.getCartItems(customerId)`

- **Clear cart**: DELETE `/api/cart/clear/{customerId}`
  - Component: `CartComponent` (Clear Cart button)
  - Service: `CartService.clearCart(customerId)`

### 5. Orders
- **Place order**: POST `/api/orders`
  - Component: `CartComponent` (Checkout button)
  - Service: `OrderService.placeOrder(customerId)`
  - Request body: `{ customerId: number }`

- **Get customer orders**: GET `/api/orders/customer/{customerId}`
  - Component: `OrderHistoryComponent`
  - Service: `OrderService.getOrdersByCustomer(customerId)`

- **Get order details**: GET `/api/orders/{id}`
  - Service: `OrderService.getOrderById(id)`

- **Update order status**: PUT `/api/orders/{orderId}/status?status={status}`
  - Service: `OrderService.updateOrderStatus(orderId, status)`

### 6. Billing & Payment
- **Generate bill**: POST `/api/bills/{orderId}`
  - Service: `BillService.generateBill(orderId)`

- **Get bill by order**: GET `/api/bills/order/{orderId}`
  - Service: `BillService.getBillByOrderId(orderId)`

- **Get payment options**: GET `/api/bills/payment-options`
  - Service: `BillService.getPaymentOptions()`

- **Pay bill**: PUT `/api/bills/{billId}/pay`
  - Service: `BillService.payBill(billId, paymentRequest)`
  - Request body: `{ paymentMethod: "CASH_ON_DELIVERY" | "ONLINE" | "UPI" }`

### 7. Authentication
- **Login**: POST `/api/auth/login`
  - Service: `AuthService.login(loginDto)`
  - Request body: `{ email: string, password: string }`

- **Register**: POST `/api/auth/register`
  - Service: `AuthService.register(user)`

## Components Overview

### RestaurantListComponent
- **Path**: `/restaurants`
- **Features**: 
  - Displays list of all approved restaurants
  - Shows restaurant details (name, manager, contact, city)
  - Card-based layout with Bootstrap styling

### CustomerRegistrationComponent
- **Path**: `/register`
- **Features**:
  - Form to register new customers
  - Collects customer details (name, age, email, mobile, address)
  - Submits to backend and stores customer record

### ItemsListComponent
- **Path**: `/items`
- **Features**:
  - Displays menu items from all restaurants
  - Filter items by category
  - Shows item details (name, category, price, quantity)
  - Add to cart functionality (ready to implement)

### CartComponent
- **Path**: `/cart`
- **Features**:
  - View items in customer's cart
  - Display total price
  - Clear cart functionality
  - Proceed to checkout button

### OrderHistoryComponent
- **Path**: `/orders`
- **Features**:
  - View customer's past orders
  - Display order status with color badges
  - Show order date and total amount

## Services

### RestaurantService
- `getAllRestaurants()`
- `getRestaurantById(id)`
- `getRestaurantsByCity(city)`
- `createRestaurant(restaurant)`
- `updateRestaurant(id, restaurant)`
- `deleteRestaurant(id)`

### CustomerService
- `getAllCustomers()`
- `getCustomerById(id)`
- `createCustomer(customer)`
- `updateCustomer(id, customer)`
- `deleteCustomer(id)`

### ItemService
- `getAllItems()`
- `getItemById(id)`
- `createItem(item)`
- `createItemForRestaurant(restaurantId, item)`
- `updateItem(id, item)`
- `deleteItem(id)`
- `getItemsByCategory(category)`
- `getItemsByRestaurant(restaurantId)`
- `searchItemsByName(itemName)`

### CartService
- `addToCart(customerId, itemId, quantity)`
- `getCart(customerId)`
- `viewCart(customerId)`
- `getCartItems(customerId)`
- `clearCart(customerId)`

### OrderService
- `placeOrder(customerId)`
- `getAllOrders()`
- `getOrderById(id)`
- `getOrdersByCustomer(customerId)`
- `getOrdersByRestaurant(restaurantId)`
- `deleteOrder(id)`
- `updateOrderStatus(orderId, status)`

### BillService
- `generateBill(orderId)`
- `getBillByOrderId(orderId)`
- `getBillsByCustomer(customerId)`
- `getPaymentOptions()`
- `payBill(billId, paymentRequest)`
- `updatePaymentStatus(billId, status)`

### AuthService
- `login(loginDto)`
- `register(user)`

## Models / Interfaces

All TypeScript models and interfaces are located in `src/app/models/`:

1. **address.model.ts**: `Address`, `Caddress`
2. **customer.model.ts**: `Customer`, `CustomerViewDto`
3. **restaurant.model.ts**: `Restaurant`, `RestaurantViewDto`
4. **item.model.ts**: `Item`
5. **order.model.ts**: `Order`, `OrderStatus` enum
6. **food.model.ts**: `Food`
7. **cart.model.ts**: `FoodCart`
8. **bill.model.ts**: `Bill`, `BillPaymentRequest`
9. **auth.model.ts**: `LoginDTO`, `AuthResponse`

## Setup Instructions

### 1. Install Dependencies
```bash
npm install
```

### 2. Run Frontend Development Server
```bash
npm start
# or
ng serve
```
The app will run on `http://localhost:4200`

### 3. Ensure Backend is Running
Backend API must be running on `http://localhost:8080`

### 4. Configure API Base URL
The API base URL is configured in `src/app/environment.ts`:
```typescript
export const environment = {
  production: false,
  apiBaseUrl: 'http://localhost:8080/api'
};
```

## Styling
- **Framework**: Bootstrap 5.3.8
- **Integration**: `@import '~bootstrap/dist/css/bootstrap.min.css'` in `src/styles.css`
- **Components**: All components use Bootstrap utility classes
- **Color Scheme**: Uses Bootstrap default color scheme (blue primary, green success, etc.)

## Current Status
✅ All models created
✅ All services created with API endpoint mappings
✅ All core components created
✅ Routing configured
✅ Bootstrap integration done
✅ API base URL configuration done

## Next Steps (To Implement)
1. Add authentication/login component
2. Implement state management (NgRx or Services)
3. Add form validation
4. Create payment processing component
5. Add order tracking features
6. Implement restaurant dashboard (for admins)
7. Add user profile management
8. Add wishlist/favorites feature
9. Implement real-time order updates (WebSocket)
10. Add unit tests for services and components

## API Connection Summary
- **Backend Base URL**: `http://localhost:8080`
- **API Endpoints Base**: `http://localhost:8080/api`
- **All services use HttpClient**: `provideHttpClient()` configured in `app.config.ts`
- **HTTP Methods**: GET, POST, PUT, DELETE as per RESTful conventions
- **Content-Type**: application/json (default Angular HttpClient)
