# Restaurant Ordering System

## Project Context

The Restaurant Ordering System is a monolithic Java application designed to simulate the process of ordering food at a restaurant. Customers can view menu items, customize their meals, create orders, apply discounts, make simulated payments, and track the status of their orders.

The purpose of this project is to demonstrate how multiple software design patterns can work together within a single application while keeping the code organized, maintainable, and testable.

## Functional Requirements

1. Display available restaurant menu items and prices.
2. Allow customers to select and customize food items.
3. Allow customers to create orders containing multiple items.
4. Calculate the total cost of an order.
5. Support different discount options.
6. Process simulated customer payments.
7. Track order status throughout the ordering process.
8. Notify customers when their order status changes.

## Nonfunctional Requirements

1. The application must run as a single deployable system.
2. The code must follow object-oriented programming principles.
3. The application must implement at least seven design patterns.
4. The application must include unit tests and acceptance tests.
5. The code should be maintainable and easy to extend.
6. The application should validate invalid customer inputs.

## Use Cases

### Use Case 1: Browse Menu

Actor: Customer

The customer views the available food items and their prices.

### Use Case 2: Customize Meal

Actor: Customer

The customer selects a food item and adds optional toppings or extras.

### Use Case 3: Create Order

Actor: Customer

The customer adds selected food items to an order and reviews the total.

### Use Case 4: Apply Discount

Actor: Customer

The customer selects an applicable discount, and the system recalculates the order total.

### Use Case 5: Process Payment

Actor: Customer

The customer submits a simulated payment to confirm the order.

### Use Case 6: Update Order Status

Actor: Restaurant Staff

The restaurant updates the order status as the food is prepared and completed.

### Use Case 7: Receive Notification

Actor: Customer

The customer receives a notification whenever the order status changes.

## Architecture

The application follows a monolithic architecture. All components operate within a single Java application and communicate through direct method calls.

The application will contain components responsible for menu items, order management, discounts, payment processing, and customer notifications.

## Planned Design Patterns

| Design Pattern | Purpose |
|---|---|
| Singleton | Manage centralized restaurant configuration. |
| Factory Method | Create different types of menu items. |
| Builder | Construct customer orders. |
| Decorator | Add toppings and extras to food items. |
| Strategy | Support interchangeable discount calculations. |
| Observer | Notify customers about order status changes. |
| State | Manage order status and valid transitions. |

## Technologies

- Java 21
- Maven
- JUnit 5
- IntelliJ IDEA
- Git and GitHub
- PlantUML

## Testing

The application will include unit tests for individual components and acceptance tests for complete customer ordering scenarios.

## Refactoring

Refactoring changes and their benefits will be documented after the initial implementation is completed.

## AI-Assisted Development

This project uses ChatGPT to assist with application planning, code generation, design pattern implementation, testing, refactoring, and documentation. Development prompts will be documented separately.