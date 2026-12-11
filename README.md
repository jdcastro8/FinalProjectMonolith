# Bronco Kitchen - Restaurant Ordering System

## Final Project Part 1: Monolithic Application

## 1. Project Overview

Bronco Kitchen is a Java-based restaurant ordering system that allows customers to create customized food orders, apply discounts, submit simulated payments, and track the progress of their orders.

The application was developed to demonstrate the practical implementation of seven object-oriented design patterns within a monolithic architecture.

All components operate within a single Java application without requiring external services or databases.

## 2. Application Context

Restaurants need an organized way to manage customer orders, food customization, pricing, payment processing, and order status updates.

Bronco Kitchen simulates this process through an interactive console application. Customers can select multiple menu items, add toppings, choose a discount, view an itemized receipt, submit payment, and receive notifications as their order progresses.

## 3. Functional Requirements

1. Display available restaurant menu items.
2. Accept customer information.
3. Allow customers to select multiple menu items.
4. Support customizable food toppings.
5. Support interchangeable discount options.
6. Calculate subtotals, discounts, taxes, and final totals.
7. Display an itemized receipt.
8. Validate simulated payments.
9. Prevent unpaid orders from entering preparation.
10. Track order status.
11. Notify customers when order status changes.
12. Reject invalid customer input and empty orders.

## 4. Nonfunctional Requirements

- Maintainability through separation of responsibilities.
- Extensibility through object-oriented design patterns.
- Reliability through input validation and automated testing.
- Usability through an interactive console interface.
- Consistent monetary rounding.
- Portability through Java and Maven.
- Single-process deployment.

## 5. Primary Use Cases

| Use Case | Description |
|---|---|
| Enter Customer Information | Customer provides a valid name. |
| View Menu | Customer views available food items and prices. |
| Select Food | Customer adds one or more menu items. |
| Customize Food | Customer adds optional toppings. |
| Apply Discount | Customer selects an available discount strategy. |
| Checkout | System calculates and displays an itemized receipt. |
| Submit Payment | System validates the simulated payment amount. |
| Track Order | Order progresses through its lifecycle. |
| Receive Notifications | Customer receives automatic status updates. |

## 6. System Architecture

Bronco Kitchen uses a monolithic architecture. All presentation, application, and domain components operate within a single Java application and JVM.

### Presentation Components

- RestaurantApp: Application entry point.
- InputHandler: Customer input and validation.
- ReceiptPrinter: Receipt presentation.

### Application Components

- RestaurantService: Coordinates the complete ordering workflow.
- MenuService: Handles menu item, topping, and discount selection.
- PaymentProcessor: Validates simulated payments.

### Domain Components

- Order and OrderBuilder.
- Menu items and menu item factories.
- Menu item decorators.
- Discount strategies.
- Order states.
- Order observers.
- RestaurantConfig.

A monolithic architecture was selected because the application is relatively small and its components are closely related. Independent network services would introduce unnecessary deployment and communication complexity for this particular system.

## 7. Design Patterns

### Singleton

Implementation: RestaurantConfig.java

RestaurantConfig maintains a single configuration instance containing the restaurant name and tax rate.

This pattern ensures that all components access the same configuration rather than creating separate configuration objects.

### Factory Method

Implementation: MenuItemFactory.java, BurgerFactory.java, PizzaFactory.java, SaladFactory.java

Concrete factories create their corresponding menu items through a shared factory abstraction.

This pattern separates menu item creation from the application workflow and makes new menu item types easier to introduce.

### Builder

Implementation: OrderBuilder.java and Order.java

OrderBuilder constructs an order incrementally by collecting customer information, menu items, and a discount strategy.

This pattern simplifies the construction of orders with multiple configurable components and prevents incomplete orders from being created.

### Decorator

Implementation: MenuItemDecorator.java, CheeseDecorator.java, BaconDecorator.java, AvocadoDecorator.java

Decorators wrap existing menu items to add toppings and modify their names and prices.

This pattern supports flexible combinations of toppings without requiring a separate class for every possible food combination.

### Strategy

Implementation: DiscountStrategy.java, NoDiscount.java, StudentDiscount.java, SeniorDiscount.java, PromotionalDiscount.java

Each discount strategy implements a common interface and provides its own pricing algorithm.

This pattern allows the application to select different discount calculations without changing the Order class.

### Observer

Implementation: OrderObserver.java, CustomerNotifier.java, Order.java

The Order class maintains registered observers and notifies them whenever its status changes.

This pattern separates customer notifications from the order status transition logic and supports additional observers.

### State

Implementation: OrderState.java, PendingState.java, PreparingState.java, ReadyState.java, CompletedState.java

Each order state defines its status and the behavior required to transition to the next state.

This pattern organizes state-specific behavior into separate classes and prevents invalid transitions, such as preparing an unpaid order or advancing a completed order.

## 8. UML and Architecture Diagrams

The following diagrams are included in the docs/diagrams directory:

- Architecture.puml
- UseCase.puml
- CreationalPatterns.puml
- StructuralPatterns.puml
- BehavioralPatterns.puml
- OrderSequence.puml

The diagrams document the system architecture, use cases, design pattern relationships, and customer order workflow.

## 9. Request-to-Response Flow

1. RestaurantApp initializes the application.
2. RestaurantService requests customer information through InputHandler.
3. MenuService creates menu items using concrete factories.
4. Decorators apply optional food toppings.
5. OrderBuilder collects customer information and menu items.
6. A discount strategy is selected and assigned to the order.
7. OrderBuilder constructs the completed Order object.
8. ReceiptPrinter displays the calculated order information.
9. PaymentProcessor validates the customer's payment.
10. OrderState implementations control order status transitions.
11. CustomerNotifier receives and displays status notifications.
12. The application displays the completed order status.

All requests are handled through local method calls within the same application process.

## 10. Technologies

- Java 21
- Maven
- JUnit 5
- IntelliJ IDEA
- PlantUML
- Git
- GitHub
- ChatGPT for AI-assisted development

## 11. Installation and Setup

### Prerequisites

- Java Development Kit 21
- IntelliJ IDEA
- Git
- Maven support through IntelliJ IDEA

### Running the Application

1. Clone or download this GitHub repository.
2. Open the project in IntelliJ IDEA.
3. Configure the project SDK to Java 21.
4. Allow IntelliJ to import the Maven dependencies.
5. Navigate to src/main/java/org/example/RestaurantApp.java.
6. Right-click RestaurantApp.java and select Run.
7. Follow the interactive console prompts.

### Running the Tests

1. Open the Maven tool window in IntelliJ IDEA.
2. Expand FinalProjectMonolith.
3. Expand Lifecycle.
4. Execute clean.
5. Execute test.

Alternatively, if Maven is installed and available through the system terminal, execute:

    mvn clean test

## 12. Example Customer Order

Customer: Julian

Menu items:

- Burger with cheese and bacon: $13.49
- Pizza: $12.99

Subtotal: $26.48

Student discount: $2.65

Tax: $2.26

Final total: $26.09

Payment: $30.00

Change: $3.91

The order then progresses through Pending, Preparing, Ready, and Completed.

The customer receives a notification after each status transition.

## 13. Testing

The final implementation contains 68 automated tests, consisting of 61 unit tests and 7 acceptance tests.

Unit tests verify:

- Singleton configuration.
- Menu item creation.
- Food customization.
- Order construction.
- Discount calculations.
- Monetary rounding.
- Payment validation.
- Order state transitions.
- Observer notifications.
- Menu service operations.
- Input validation.
- Receipt formatting.

Acceptance tests verify complete customer workflows, including successful ordering, invalid input, insufficient payments, empty orders, discounts, and status notifications.

## 14. Refactoring

The initial application was functional but concentrated too many responsibilities within RestaurantApp.

The refactored application separates responsibilities into InputHandler, MenuService, ReceiptPrinter, and RestaurantService.

Monetary calculations were also improved using BigDecimal to ensure consistent rounding.

The number of automated tests increased from 52 to 68 following refactoring.

Additional details are available in REFACTORING.md.

The following Git tags identify the two versions:

- part1-before-refactoring
- part1-after-refactoring

## 15. AI-Assisted Development

ChatGPT was used to assist with project planning, source code generation, design pattern implementation, testing, refactoring, and documentation.

The prompts and development process are documented in AI_PROMPTS.md.

## 16. Project Limitations

The application is an educational simulation rather than a production restaurant system.

Payments are simulated and no real financial transactions occur. Orders and notifications are stored in memory and are not persisted after the application closes.

Discount eligibility is not independently verified. Restaurant operations are simulated by manually advancing order status through the console.

These limitations allow the project to focus on software architecture, object-oriented design patterns, and automated testing.