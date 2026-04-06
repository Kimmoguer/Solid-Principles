# SOLID Principles Refactoring - Order Management Example

## Problem Description

The original code presents an `Order` interface and an `OrderAction` class that handles several different responsibilities in one design. These responsibilities include calculating the total cost of an order, placing the order, generating an invoice, and sending an email notification.

This design creates several object-oriented design problems:

- The class violates the **Single Responsibility Principle (SRP)** because one class is responsible for multiple unrelated tasks.
- The interface violates the **Interface Segregation Principle (ISP)** because it forces all implementations to include methods that may not always be needed, such as invoice generation and email notification.
- The design also weakens the **Dependency Inversion Principle (DIP)** because the system logic is tightly tied to a concrete implementation instead of depending on smaller, focused abstractions.
- In addition, the `calculateTotal()` method only prints the total instead of returning it, which reduces reusability and makes the code less flexible.

Because of these issues, the code is harder to maintain, extend, test, and reuse. Any future change, such as adding a new type of invoice generator or replacing email notifications with SMS notifications, would likely require modifying existing code instead of extending the system cleanly.

## Objective

The goal of this refactoring is to improve the code by applying **SOLID principles** in object-oriented programming. The system should be redesigned so that:

- each class has only one clear responsibility,
- interfaces are small and specific,
- high-level components depend on abstractions rather than concrete classes,
- and the code becomes easier to extend without changing existing functionality.

## Expected Result

After refactoring, the order management system should have separate components for:

- total calculation,
- order placement,
- invoice generation,
- and notification handling.
<img width="1614" height="3645" alt="Visitor Design Pattern" src="https://github.com/user-attachments/assets/c03687cc-081b-460b-8d5a-c354dd488760" />

This results in a cleaner and more modular design that is easier to understand, test, maintain, and expand.

![Uploading Visitor Design Pattern.png…]()
