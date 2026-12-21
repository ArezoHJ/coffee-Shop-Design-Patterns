# Coffee Shop – Design Patterns

A small Java 11 project demonstrating the Singleton and Decorator design patterns.

## Program diagram

```mermaid
classDiagram
    class AppConfig {
        -AppConfig()
        +getInstance() AppConfig$
        +displaySettings() void
    }
    class InstanceHolder {
        -INSTANCE: AppConfig$
    }
    AppConfig ..> InstanceHolder : initialized by

    class Coffee {
        <<interface>>
        +getCost() double
        +getDescription() String
    }
    class SimpleCoffee
    class CoffeeDecorator {
        <<abstract>>
        #coffee: Coffee
    }
    class MilkDecorator
    class ChocolateDecorator
    class WhippedCreamDecorator

    Coffee <|.. SimpleCoffee
    Coffee <|.. CoffeeDecorator
    CoffeeDecorator *-- Coffee : wraps
    CoffeeDecorator <|-- MilkDecorator
    CoffeeDecorator <|-- ChocolateDecorator
    CoffeeDecorator <|-- WhippedCreamDecorator
```

## What is Singleton?

Singleton ensures that a class has one shared instance and provides a single way to access it. `AppConfig` uses a private constructor and a thread-safe initialization-on-demand holder, and `displaySettings()` prints the shop configuration.

## What is Decorator?

Decorator wraps an object with another object that implements the same interface, adding behavior without changing the wrapped class. Here, each coffee decorator adds an ingredient to the description and its price to the total.

## Why did you choose these patterns?

The shop configuration should be shared consistently, so Singleton is a natural fit for `AppConfig`. Coffee customizations can be combined in different ways, so Decorator lets us add milk, chocolate, and whipped cream without creating a separate class for every combination.

## Coffee prices

- Simple coffee: $2.00
- Milk: +$0.50
- Chocolate: +$0.75
- Whipped cream: +$0.70

## How can we run the project?

Install Java 11 or later and Maven, then run the tests:

```bash
mvn test
```

Run the demo:

```bash
mvn compile exec:java
```
