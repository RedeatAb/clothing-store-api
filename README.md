# Clothing Store - E-Commerce API

## Project Overview

The Clothing Store is a full-stack e-commerce application developed as part of my Year Up United Java Application Development Capstone.

The application allows users to browse clothing products, filter products by category, price, and color, manage their shopping carts, and update their personal profiles.

The backend was developed using Java, Spring Boot, and MySQL and integrated with a starter frontend built using HTML, CSS, and JavaScript.

Through this project, I strengthened my understanding of REST APIs, database management, authentication, debugging, unit testing, and layered application architecture.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- MySQL
- JWT Authentication
- Maven
- HTML, CSS, and JavaScript
- JUnit 5
- Mockito
- Insomnia
- IntelliJ IDEA
- Git and GitHub

## Project Features

### Phase 1 - Category Management

- Retrieve all categories.
- Retrieve a specific category by ID.
- Retrieve products belonging to a category.
- Create, update, and delete categories.
- Restrict category modifications to administrators.

### Phase 2 - Product Management and Bug Fixes

- Retrieve and browse clothing products.
- Filter products by category.
- Filter products by minimum and maximum price.
- Filter products by color.
- Fix an issue where non-featured products were excluded from search results.
- Fix an issue where product stock quantities were not updating correctly.

### Phase 3 - Shopping Cart

- Retrieve the authenticated user's shopping cart.
- Add products to the shopping cart.
- Increase the quantity of existing products.
- Update product quantities through the API.
- Calculate shopping cart totals.
- Clear the shopping cart.
- Store shopping cart information in MySQL.
- Restrict users to their own shopping carts.

### Phase 4 - User Profile

- Retrieve the authenticated user's profile.
- Update personal and contact information.
- Preserve the original user ID during updates.
- Store profile information in MySQL.
- Restrict users to their own profiles.

## Authentication and Security

The application uses Spring Security and JWT authentication to protect endpoints and manage user access.

- User registration through the REST API.
- User login and logout.
- JWT-based authentication.
- Role-based authorization.
- Administrator-only product and category modifications.
- Authenticated shopping cart and profile operations.

## Application Architecture

The application follows a layered architecture to separate responsibilities and improve maintainability.



### Controller Layer

Handles incoming HTTP requests and returns responses to the client.

### Service Layer

Contains business logic, validation, and application functionality.

### Repository Layer

Communicates with the database using Spring Data JPA.

### Model Layer

Represents database entities and application data structures.

### Security Layer

Handles authentication, authorization, and JWT validation.

## Database

The application uses a MySQL relational database named `clothingstore`.

The main database tables include:

- users
- profiles
- products
- categories
- shopping_cart

Relationships between these tables allow the application to associate products with categories and shopping carts and profiles with individual users.

## REST API Endpoints


## Application Screenshots

### Home Page

The home page displays available clothing products, images, prices, descriptions, and filtering options.

![Home Page](screenshots/home.png)

### Product Filtering

Users can filter products by category, minimum price, maximum price, and color.

![Product Filtering](screenshots/filters.png)

### Shopping Cart

Authenticated users can add products to their shopping carts and increase product quantities.

![Shopping Cart](screenshots/cart.png)

### User Profile

Users can view and update their personal and contact information.

![User Profile](screenshots/profile.png)

## Unit Testing

I implemented unit tests using JUnit 5 and Mockito to verify the functionality of the service layer independently of the database.

| Test Class | Number of Tests |
|------------|-----------------|
| ProductServiceTest | 6 |
| CategoryServiceTest | 6 |
| ShoppingCartServiceTest | 6 |
| ProfileServiceTest | 4 |
| Total Service Unit Tests | 22 |

The tests cover:

- Product filtering
- Product stock updates
- Category CRUD operations
- Shopping cart retrieval
- Adding products to the shopping cart
- Updating product quantities
- Clearing the shopping cart
- Invalid quantity validation
- Profile creation and retrieval
- Profile updates
- Exception handling

### Running the Tests

Run the following command from the project directory:

```bash
./mvnw test
```

For Windows PowerShell:

```powershell
.\mvnw.cmd test
```

### Test Results

![Unit Test Results](screenshots/unit-tests.png)


```


## Installation and Setup

### Prerequisites

- Java 17 or compatible JDK
- MySQL Server
- MySQL Workbench
- IntelliJ IDEA
- Git
- Maven or the included Maven Wrapper

## Future Improvements

- Implement checkout and order processing.
- Add order history.
- Add a frontend registration form.
- Improve shopping cart quantity controls.
- Display the calculated shopping cart total on the frontend.
- Improve input validation and error handling.
- Improve product image handling.
- Enhance the user interface and responsive design.

## Author

**Redeat Abera**

Year Up United - Java Application Development

