# Refactoring Summary

## Initial Implementation

The initial implementation of the Restaurant Ordering System successfully demonstrated all seven required design patterns and supported a complete interactive ordering workflow.

However, the RestaurantApp class was responsible for too many tasks. It handled customer input, input validation, menu selection, food customization, discount selection, receipt formatting, payment processing, and order status tracking.

Although the application was functional, combining these responsibilities made the code more difficult to maintain and extend.

## Refactoring Changes

### 1. Separation of Responsibilities

The original RestaurantApp class was divided into smaller classes with more specific responsibilities.

- InputHandler handles customer input and validation.
- MenuService handles menu selection, food customization, and discount selection.
- ReceiptPrinter handles receipt formatting.
- RestaurantService coordinates the ordering workflow.
- RestaurantApp initializes and starts the application.

This improves the Single Responsibility Principle and makes individual components easier to understand and test.

### 2. Simplified Object Selection

Repeated conditional statements used for selecting menu items, toppings, and discounts were replaced with switch expressions inside MenuService.

This makes the selection logic shorter and easier to maintain while preserving the Factory Method, Decorator, and Strategy design patterns.

### 3. Improved Monetary Calculations

The original application used double calculations and rounded only the final order total. This could cause the displayed receipt amounts to differ from the displayed total.

The refactored Order class uses BigDecimal for consistent monetary rounding and addition. Discounts and taxes are rounded to two decimal places before calculating the final total.

For example, an order containing a customized burger and pizza with a student discount previously displayed a total of $26.10, even though the displayed receipt amounts added up to $26.09.

The refactored implementation displays the correct total of $26.09.

### 4. Improved Testability

Separating the application into smaller classes allows individual responsibilities to be tested independently.

Additional unit tests were created for MenuService, InputHandler, and ReceiptPrinter. A regression test was also added to verify that receipt amounts match the final order total.

## Before and After Comparison

| Area | Before | After |
|---|---|---|
| Application entry point | Large class containing the complete workflow | Small class responsible for initialization |
| Input validation | Mixed with application logic | Dedicated InputHandler |
| Menu operations | Mixed with customer interaction | Dedicated MenuService |
| Receipt formatting | Inside RestaurantApp | Dedicated ReceiptPrinter |
| Workflow coordination | Inside RestaurantApp | Dedicated RestaurantService |
| Monetary calculations | Final total rounding | Consistent monetary rounding |
| Unit tests | 45 | 61 |
| Acceptance tests | 7 | 7 |
| Total tests | 52 | 68 |

## Preserved Design Patterns

All seven original design patterns remain implemented:

1. Singleton
2. Factory Method
3. Builder
4. Decorator
5. Strategy
6. Observer
7. State

The refactoring improves the organization of these patterns without removing their original functionality.

## Final Application Flow

RestaurantApp initializes InputHandler and RestaurantService. RestaurantService collects customer information, delegates menu operations to MenuService, and constructs an Order using OrderBuilder.

ReceiptPrinter displays the order information. PaymentProcessor validates the payment. The Order then progresses through its State implementations, notifying registered observers whenever its status changes.

All components continue to operate within one Java application, preserving the monolithic architecture.

## Version Control

The original working application is preserved in the Git tag part1-before-refactoring.

The refactored application is preserved in the Git tag part1-after-refactoring.

These checkpoints allow the original and improved implementations to be compared directly.