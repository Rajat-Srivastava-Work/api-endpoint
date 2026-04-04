# Food Delivery App - Backend to Frontend Integration Map

## Quick Reference: API Endpoints & Service Methods

### Restaurants
| Endpoint | Method | Service Method | Component |
|----------|--------|-----------------|-----------|
| `/api/restaurants` | GET | `getAllRestaurants()` | RestaurantListComponent |
| `/api/restaurants/{id}` | GET | `getRestaurantById(id)` | - |
| `/api/restaurants/city/{city}` | GET | `getRestaurantsByCity(city)` | RestaurantListComponent (filter) |
| `/api/restaurants` | POST | `createRestaurant(restaurant)` | CustomerRegistrationComponent |
| `/api/restaurants/update/{id}` | PUT | `updateRestaurant(id, restaurant)` | - |
| `/api/restaurants/delete/{id}` | DELETE | `deleteRestaurant(id)` | - |
| `/api/restaurants/{id}/items` | POST | `addItemToRestaurant(id, item)` | - |
| `/api/restaurants/{id}/items` | GET | `getItemsForRestaurant(id)` | ItemsListComponent |

### Customers
| Endpoint | Method | Service Method | Component |
|----------|--------|-----------------|-----------|
| `/api/customers` | GET | `getAllCustomers()` | - |
| `/api/customers/{id}` | GET | `getCustomerById(id)` | - |
| `/api/customers` | POST | `createCustomer(customer)` | CustomerRegistrationComponent |
| `/api/customers/{id}` | PUT | `updateCustomer(id, customer)` | - |
| `/api/customers/{id}` | DELETE | `deleteCustomer(id)` | - |

### Menu Items
| Endpoint | Method | Service Method | Component |
|----------|--------|-----------------|-----------|
| `/api/items` | GET | `getAllItems()` | ItemsListComponent |
| `/api/items/{id}` | GET | `getItemById(id)` | - |
| `/api/items` | POST | `createItem(item)` | - |
| `/api/items/restaurant/{restaurantId}` | POST | `createItemForRestaurant(restaurantId, item)` | - |
| `/api/items/{id}` | PUT | `updateItem(id, item)` | - |
| `/api/items/{id}` | DELETE | `deleteItem(id)` | - |
| `/api/items/category/{category}` | GET | `getItemsByCategory(category)` | ItemsListComponent (filter) |
| `/api/items/restaurant/{restaurantId}` | GET | `getItemsByRestaurant(restaurantId)` | ItemsListComponent |
| `/api/items/search/{itemName}` | GET | `searchItemsByName(itemName)` | ItemsListComponent (search) |

### Shopping Cart
| Endpoint | Method | Service Method | Component |
|----------|--------|-----------------|-----------|
| `/api/cart/add/{customerId}` | POST | `addToCart(customerId, itemId, quantity)` | ItemsListComponent |
| `/api/cart/{customerId}` | GET | `getCart(customerId)` | CartComponent |
| `/api/cart/view/{customerId}` | GET | `viewCart(customerId)` | CartComponent |
| `/api/cart/items/{customerId}` | GET | `getCartItems(customerId)` | CartComponent |
| `/api/cart/clear/{customerId}` | DELETE | `clearCart(customerId)` | CartComponent |

### Orders
| Endpoint | Method | Service Method | Component |
|----------|--------|-----------------|-----------|
| `/api/orders` | POST | `placeOrder(customerId)` | CartComponent |
| `/api/orders` | GET | `getAllOrders()` | - |
| `/api/orders/{id}` | GET | `getOrderById(id)` | - |
| `/api/orders/customer/{customerId}` | GET | `getOrdersByCustomer(customerId)` | OrderHistoryComponent |
| `/api/orders/restaurant/{restaurantId}` | GET | `getOrdersByRestaurant(restaurantId)` | - |
| `/api/orders/{id}` | DELETE | `deleteOrder(id)` | - |
| `/api/orders/{orderId}/status` | PUT | `updateOrderStatus(orderId, status)` | OrderHistoryComponent |

### Billing & Payment
| Endpoint | Method | Service Method | Component |
|----------|--------|-----------------|-----------|
| `/api/bills/{orderId}` | POST | `generateBill(orderId)` | CartComponent (after order) |
| `/api/bills/order/{orderId}` | GET | `getBillByOrderId(orderId)` | - |
| `/api/bills/customer/{customerId}` | GET | `getBillsByCustomer(customerId)` | - |
| `/api/bills/payment-options` | GET | `getPaymentOptions()` | (Payment component) |
| `/api/bills/{billId}/pay` | PUT | `payBill(billId, paymentRequest)` | (Payment component) |
| `/api/bills/{billId}/status` | PUT | `updatePaymentStatus(billId, status)` | - |

### Authentication
| Endpoint | Method | Service Method | Component |
|----------|--------|-----------------|-----------|
| `/api/auth/login` | POST | `login(loginDto)` | (Login component) |
| `/api/auth/register` | POST | `register(user)` | CustomerRegistrationComponent |

## Request/Response Examples

### Add to Cart Request
```typescript
// Usage in ItemsListComponent
this.cartService.addToCart(1, 5, 2).subscribe(response => {
  console.log('Item added to cart', response);
});

// Request Body (sent by service)
{
  "itemId": 5,
  "quantity": 2
}
```

### Place Order Request
```typescript
// Usage in CartComponent
this.orderService.placeOrder(1).subscribe(response => {
  console.log('Order placed', response);
});

// Request Body (sent by service)
{
  "customerId": 1
}
```

### Pay Bill Request
```typescript
// Usage (Payment component - to be created)
this.billService.payBill(1, {
  paymentMethod: 'CASH_ON_DELIVERY'
}).subscribe(response => {
  console.log('Bill paid', response);
});

// Request Body (sent by service)
{
  "paymentMethod": "CASH_ON_DELIVERY" // or "ONLINE" or "UPI"
}
```

## Frontend File Organization

```
src/app/
├── components/          # All UI components
│   ├── restaurant-list/ # Shows all restaurants
│   ├── items-list/      # Shows menu items with filter
│   ├── cart/            # Shopping cart view
│   ├── order-history/   # Customer's past orders
│   └── customer-registration/ # New customer signup
├── models/              # TypeScript interfaces
│   ├── restaurant.model.ts
│   ├── customer.model.ts
│   ├── item.model.ts
│   ├── cart.model.ts
│   ├── order.model.ts
│   └── ...
├── services/            # API communication services
│   ├── restaurant.service.ts
│   ├── customer.service.ts
│   ├── item.service.ts
│   ├── cart.service.ts
│   ├── order.service.ts
│   ├── bill.service.ts
│   └── auth.service.ts
├── app.routes.ts        # Route configuration
├── app.config.ts        # App configuration (HttpClient)
└── app.component.html   # Main layout with navbar
```

## How to Use

1. **Inject service into component**:
   ```typescript
   constructor(private restaurantService: RestaurantService) { }
   ```

2. **Call service method**:
   ```typescript
   ngOnInit() {
     this.restaurantService.getAllRestaurants().subscribe({
       next: (data) => this.restaurants = data,
       error: (error) => console.error('Error:', error)
     });
   }
   ```

3. **Service handles all HTTP logic** - components just work with data

## Styling
- **Bootstrap 5 classes** used throughout
- **Standalone components** (No NgModule required)
- **Responsive design** with Bootstrap grid system

## Testing API Connection
To test if backend is running:
```bash
curl http://localhost:8080/api/restaurants
```

If you get JSON response, the backend is working!

## Common HTTP Methods
- `GET` - Retrieve data
- `POST` - Create new record
- `PUT` - Update existing record
- `DELETE` - Remove record

All services use Angular's HttpClient with proper error handling.
