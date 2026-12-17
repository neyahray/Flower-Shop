# Flower Shop

A web application for managing a flower shop, built with Spring Boot, JdbcTemplate, PostgreSQL and Thymeleaf.


## Domain description

Customers browse the flower catalog, filter it by category and color, collect flowers in a bouquet (cart) and place an order.
The shop reserves the flowers in stock when the order is placed, and a simulated payment step confirms or cancels the order.
Administrators manage flowers, orders, employees and suppliers in a separate Admin Panel.

### Entities and relationships

| Entity | Description |
|---|---|
| `Flower` | name, category, color, stem size, price, stock quantity, image |
| `Customer` | name and phone (created automatically at checkout, found by phone) |
| `Order` | status, priority (regular or urgent), priority fee, creation time |
| `OrderItem` | flower, quantity and the unit price at the moment of the order |
| `Employee` | name and position |
| `Supplier` | company name and the flowers it supplies |

Relationships:

- Customer 1:N Order
- Employee 1:N Order (an employee is assigned to a confirmed order)
- Order 1:N OrderItem
- Order N:M Flower (through `OrderItem`)
- Supplier N:M Flower (table `supplier_flowers`)

### Business rules

- Stock is reserved when an order is placed and returned only when the order is cancelled.
- Order lifecycle: `PENDING` -> `CONFIRMED` -> `COMPLETED`; `PENDING` and `CONFIRMED` can be `CANCELLED`.
- Placing an order is one database transaction: if any item is out of stock, nothing is saved.
- An urgent order costs 5 dollars extra and is shown first in the admin order list.
- An employee must be assigned before a confirmed order can be completed.
- The unit price is copied into the order item, so later price changes do not affect old orders.

## Architecture

```
controller  ->  service  ->  repository (interface)  ->  JdbcTemplate  ->  PostgreSQL
```

- `model`: domain classes with encapsulation, `equals`, `hashCode` and `toString`
- `repository`: interfaces plus JDBC implementations (`JdbcFlowerRepository` and others)
- `service`: business logic, validation and custom exceptions
- `exception`: custom exceptions (all extend `ShopException`) and a global handler (`@ControllerAdvice`)
- `controller`: Spring MVC controllers returning Thymeleaf templates
- `config`: session-based protection of `/admin/**` (`HandlerInterceptor`)
- Dependencies are injected through constructors (Spring IoC / DI).

## Requirements

- Java 17 or newer (developed on JDK 24)
- Maven (or the Maven wrapper from the project)
- PostgreSQL

## Database setup

1. Create an empty database:

```sql
CREATE DATABASE flower_shop_springboot;
```

2. Open `src/main/resources/application.properties` and set your PostgreSQL password:

```
spring.datasource.url=jdbc:postgresql://localhost:5432/flower_shop_springboot
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD
```

The tables are created and filled automatically on every start:
`schema.sql` drops and recreates all tables, `data.sql` inserts sample flowers, customers, employees and suppliers.
This means the data you create while the app is running is reset on the next start.

## Build and run

```
mvn spring-boot:run
```

Then open http://localhost:8080 (it redirects to the shop).

## Admin access

Open `/admin/login` (or the "Staff login" link in the footer of the shop).
The credentials are for demonstration only:

- username: `admin`
- password: `admin123`

## Endpoints

### Customer flow

| Method | URL | Description |
|---|---|---|
| GET | `/` | redirects to `/shop` |
| GET | `/shop` | catalog, optional filters `category` and `color` |
| GET | `/cart` | the bouquet (cart) |
| POST | `/cart/add` | add a flower to the cart |
| POST | `/cart/decrease` | remove one piece of a flower |
| POST | `/cart/update` | change the quantity |
| POST | `/cart/remove` | remove a flower from the cart |
| GET | `/order/checkout` | checkout form (name, phone, priority) |
| POST | `/order/checkout` | place the order, reserve the stock |
| GET | `/order/{id}/payment` | simulated payment page |
| POST | `/order/{id}/pay` | successful payment, order becomes `CONFIRMED` |
| POST | `/order/{id}/fail` | simulated payment failure, order is cancelled, stock is returned |
| GET | `/order/{id}` | order result page |

### Admin panel (login required)

| Method | URL | Description |
|---|---|---|
| GET, POST | `/admin/login` | login |
| POST | `/admin/logout` | logout |
| GET | `/admin/flowers` | list of flowers |
| GET, POST | `/admin/flowers/new`, `/admin/flowers/save` | add a flower |
| GET, POST | `/admin/flowers/edit/{id}`, `/admin/flowers/update/{id}` | edit a flower |
| POST | `/admin/flowers/delete/{id}` | delete a flower |
| GET | `/admin/orders` | all orders, urgent first |
| POST | `/admin/orders/{id}/assign` | assign an employee to a confirmed order |
| POST | `/admin/orders/{id}/complete` | mark the order as completed |
| POST | `/admin/orders/{id}/cancel` | cancel the order, stock is returned |
| GET | `/admin/employees` | list of employees |
| GET, POST | `/admin/employees/new`, `/admin/employees/save` | add an employee |
| GET, POST | `/admin/employees/edit/{id}`, `/admin/employees/update/{id}` | edit an employee |
| POST | `/admin/employees/delete/{id}` | delete an employee |
| GET | `/admin/suppliers` | list of suppliers with their flowers |
| GET, POST | `/admin/suppliers/new`, `/admin/suppliers/save` | add a supplier |
| GET, POST | `/admin/suppliers/edit/{id}`, `/admin/suppliers/update/{id}` | edit a supplier |
| POST | `/admin/suppliers/delete/{id}` | delete a supplier |
| GET | `/admin/suppliers/{id}/flowers` | flowers of a supplier |
| POST | `/admin/suppliers/{id}/flowers/add` | link a flower to the supplier |
| POST | `/admin/suppliers/{id}/flowers/remove` | unlink a flower from the supplier |

## Project structure

```
src/main/java/com/example/demo
├── config/
├── controller/
├── exception/
├── model/
├── repository/
└── service/
src/main/resources
├── static/css/            style.css and flower images
├── templates/             Thymeleaf pages and shared fragments
├── application.properties
├── schema.sql
└── data.sql
```

## Notes

- Flower photos are matched automatically by the file name `color-category.jpg` (for example `red-rose.jpg`) in `static/css/images`.
- The payment step is a simulation: there are two buttons, one for a successful payment and one for a failure.
- Admin login is a simple session-based demo and is not meant for production use.
