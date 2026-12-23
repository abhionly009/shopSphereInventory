# Inventory Service

Its primary responsibility is to maintain product stock, reserve stock for orders, release reservations when orders fail, and track inventory movements.

## Endpoints

### Inventory Related

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/inventory` | Create inventory for a product |
| `PUT` | `/api/inventory/{productId}` | Update inventory details |
| `GET` | `/api/inventory/{productId}` | Get inventory by product ID |
| `GET` | `/api/inventory` | Get all inventory records |
| `DELETE` | `/api/inventory/{productId}` | Delete inventory record |
| `PATCH` | `/api/inventory/{productId}/stock` | Adjust stock quantity |

### Reserve Inventory

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/inventory/reservations` | Reserve stock for an order |
| `GET` | `/api/inventory/reservations/{reservationId}` | Get reservation details |
| `GET` | `/api/inventory/reservations/order/{orderId}` | Get reservations by order |
| `POST` | `/api/inventory/reservations/{reservationId}/confirm` | Confirm reservation |
| `POST` | `/api/inventory/reservations/{reservationId}/release` | Release reserved stock |

### Stock Availability

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/inventory/{productId}/availability` | Check product availability |
| `POST` | `/api/inventory/availability/check` | Check availability of multiple products |
