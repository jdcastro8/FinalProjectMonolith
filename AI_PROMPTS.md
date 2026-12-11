# AI-Assisted Development Documentation

## AI Tool

ChatGPT

## Prompt 1: Final Project Assistance

The final project instructions were provided to ChatGPT with the following request:

"I have a final to do and Im going to give you the instructions. You will help me step by step as we have done before on github. At the end I will need/want a script to help with both videos described in the instructions where I explain the application and code implementation."

## Prompt 2: Begin Development

"start"

ChatGPT provided instructions for creating the IntelliJ Maven project, initializing Git, configuring GitHub, and establishing the project structure.

## Prompt 3: Maven Configuration and Documentation

"ok"

ChatGPT provided Maven configuration, JUnit 5 dependencies, project requirements, use cases, architecture planning, and initial documentation.

## Prompt 4: Maven Troubleshooting

"im at 2.5 step but mvnn is not recognized is there another way to do it"

ChatGPT provided an alternative method for executing Maven through IntelliJ's built-in Maven panel.

## Prompt 5: Initial Design Pattern Implementation

"done"

ChatGPT generated the initial implementation of the Singleton, Factory Method, and Decorator design patterns, including corresponding unit tests.

## Prompt 6: Clarification of Java File Types

"im at 3.3 but i need better instructions like if its a class, or interface. dont leave things to chance. ALSO to clarify, i am creating these classes IN org.example, correct?"

ChatGPT clarified the package structure and identified which Java files were classes, abstract classes, and interfaces.

## Prompt 7: Builder and Strategy Implementation

"ok im caught up i think were at step 4"

ChatGPT generated the Builder and Strategy implementations for constructing customer orders and calculating discounts. Additional unit tests were provided.

## Prompt 8: Observer, State, and Payment Processing

"done"

ChatGPT generated the Observer and State design patterns, simulated payment processing, and additional unit tests for order notifications and valid state transitions.

## Prompt 9: Interactive Application and Acceptance Testing

"done"

ChatGPT generated an interactive console application that allows customers to select menu items, customize food, choose discounts, submit payments, and track order status.

Acceptance tests were generated to verify complete customer workflows, invalid input handling, payment validation, and order notifications.

## AI-Assisted Design Decisions

The Restaurant Ordering System was selected because its ordering workflow provides practical opportunities to implement seven object-oriented design patterns.

The application uses a monolithic architecture because all functionality can operate within one Java application without requiring independent network services.

JUnit 5 was selected for unit and acceptance testing.

The initial implementation was designed to establish functional behavior before refactoring. The interactive application currently combines user input, menu selection, order creation, payment processing, and receipt presentation within the application driver.

The next development stage will focus on separating these responsibilities while preserving the existing application behavior.


## Prompt 10: Application Refactoring

"done"

After completing the initial interactive application and acceptance tests, ChatGPT provided instructions for refactoring the monolithic application.

The refactoring separated input validation, menu operations, receipt formatting, and application workflow into specialized classes.

ChatGPT also identified an inconsistency in monetary rounding and provided an improved implementation using BigDecimal.

Additional unit tests and updated acceptance test expectations were provided to verify the refactored implementation.

The original implementation was preserved through Git version control to allow a direct comparison between the initial and refactored application.

## Prompt 11: UML Diagrams and Final Documentation

"done"

After completing the refactoring stage, ChatGPT provided PlantUML source files documenting the final monolithic application.

The documentation included a system architecture diagram, use case diagram, three class diagrams covering the seven design patterns, and a sequence diagram demonstrating the complete customer ordering workflow.

ChatGPT also provided a final README containing the project context, functional and nonfunctional requirements, design pattern justifications, architecture rationale, installation instructions, testing information, refactoring summary, and application limitations.