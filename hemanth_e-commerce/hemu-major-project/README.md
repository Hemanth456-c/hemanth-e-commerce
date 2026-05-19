# Mini E-Commerce (ShopEase)

Intermediate-level e-commerce project built per the course PRD: **Spring MVC**, **Spring JDBC**, **HTML/CSS/JavaScript**, and **LocalStorage** cart persistence.

## Features

- Product listing and detail pages (data from H2 via Spring JDBC)
- Search and filter by category
- Shopping cart with quantity controls
- Cart persisted in browser `localStorage`
- Simulated checkout with form validation
- Mock login/signup (session-based)
- Responsive layout (Flexbox + media queries)

## Prerequisites

- **Java 17+**
- **Maven 3.8+**

## Run the application

```bash
cd c:\Users\TECQNIO\Documents\hemu-major-project
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080) in your browser.

### Demo login

- Email: `demo@shop.com`
- Password: `demo123`

### H2 database console

While the app is running: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

- JDBC URL: `jdbc:h2:mem:ecommerce`
- Username: `sa`
- Password: *(empty)*

## Project structure (Spring MVC)

```
src/main/java/com/ecommerce/
  controller/     # MVC controllers (views + REST order API)
  service/        # Business logic
  dao/            # Spring JDBC data access
  model/          # Domain models
  config/         # Web MVC configuration

src/main/resources/
  templates/      # Thymeleaf HTML views
  static/css/     # Stylesheets
  static/js/      # Cart, checkout, UI scripts
  schema.sql      # Database schema
  data.sql        # Sample products
```

## Phases (PRD milestones)

1. **Phase 1** — Spring Boot setup, JDBC schema, sample products  
2. **Phase 2** — Product listing and detail pages  
3. **Phase 3** — Cart + LocalStorage (`static/js/cart.js`)  
4. **Phase 4** — Checkout simulation (`/checkout`, `/api/orders`)  
5. **Phase 5** — Search, filters, responsive CSS  
