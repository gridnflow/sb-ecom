# SB Ecom

A Spring Boot REST API for an e-commerce backend: categories, products, cart, addresses, orders, and JWT-based auth.

## Why this idea

E-commerce is one of the classic projects for learning a backend framework end to end, since it naturally needs relational data modeling (users, products, orders), auth, and CRUD across several related resources. I built this to work through Spring Boot, Spring Security, and JPA together on something with enough moving parts to be realistic. The repo history is a single squashed commit, so this was likely built in one local session (or following along with a course/tutorial) before being pushed, rather than iterated on commit-by-commit.

## How it works

Built with Spring Boot, Spring Data JPA, PostgreSQL, Spring Security, and JWT (`jjwt`).

- **Auth:** `AuthController` plus the `security/jwt` package (`JwtUtils`, `AuthTokenFilter`, `AuthEntryPointJwt`) issues and validates JWTs, stored in an HTTP-only cookie (`springBootEcom`). `UserDetailsServiceImpl`/`UserDetailsImpl` wire Spring Security to the `User`/`Role` JPA entities, with roles modeled via the `AppRole` enum.
- **Catalog:** `CategoryController` and `ProductController` expose public endpoints (`/api/public/categories`, `/api/public/products`, keyword search) and admin-only endpoints (`/api/admin/categories/{id}/product`, product update/delete, image upload) for managing categories and products. `FileServiceImpl` handles product image uploads to a local `images/` directory.
- **Cart & checkout:** `CartService`/`CartServiceImpl` manage per-user carts and cart items; `OrderService`/`OrderServiceImpl` turn a cart into an `Order` with associated `OrderItem`s, `Address`, and `Payment` records.
- **Data layer:** one JPA repository per entity (`ProductRepository`, `OrderRepository`, `CartRepository`, etc.), DTOs in `payload/` for request/response shaping, and `ModelMapper` for entity-DTO conversion.
- **Error handling:** a global `@ControllerAdvice` (`MyGlobalExceptionHandler`) plus custom `APIException`/`ResourceNotFoundException` for consistent error responses.

Database is PostgreSQL (`spring.jpa.hibernate.ddl-auto=update`, so tables are generated from the entities on startup); an MySQL config is left commented out in `application.properties` from earlier experimentation.

## Status

This is an early-stage/learning-stage project — core resources and auth are in place, but it hasn't been deployed or covered with tests beyond the default Spring Boot test scaffold.

## Running locally

1. Create a PostgreSQL database named `ecommerce` (or update `spring.datasource.url`/credentials in `src/main/resources/application.properties`).
2. `./mvnw spring-boot:run`
