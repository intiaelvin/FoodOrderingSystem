# Food Ordering System

**Course:** IT-OOPROG21 Final Project
**Section:** ( 2E )

## Members

| Member | Section |
|--------|---------|
| Intia Elvin V. | 2E |
| Taytayan Bryce | 2E |

## About

A Java console application for a canteen. The customer views the menu, orders meals and desserts, and gets a receipt with the subtotal, discount, total and estimated waiting time.

## Features

- View the menu with prices, remaining stock and preparation time
- Add multiple items and quantities to one order
- Every meal comes with a free drink
- 20% discount for PWD customers only
- Stock goes down after each order, and the new stock shows when the menu is listed again
- Estimated waiting time shown in hours and minutes
- Rejects item codes that do not exist, quantities below 1, quantities above stock, and invalid menu choices

## Menu

| Code | Item | Price (PHP) | Prep time |
|------|------|-------------|-----------|
| M01 | Chicken Adobo + Iced Tea | 75 | 15 min |
| M02 | Pork Sinigang + Cola | 85 | 20 min |
| M03 | Fried Chicken + Iced Tea | 90 | 15 min |
| S01 | Leche Flan | 35 | 5 min |
| S02 | Halo-Halo | 50 | 5 min |
| S03 | Turon | 25 | 8 min |

## Class Diagram

```mermaid
classDiagram
  class MenuItem {
    <<abstract>>
    -String code
    -String name
    -double price
    -int stock
    +computePrice(int qty)* double
    +displayInfo()* void
    +hasEnoughStock(int qty) boolean
    +reduceStock(int qty) void
  }
  class Discountable {
    <<interface>>
    +applyDiscount(double amount) double
  }
  class Preparable {
    <<interface>>
    +getPrepMinutes() int
  }
  class Meal
  class Dessert
  class OrderingApp
  MenuItem <|-- Meal
  MenuItem <|-- Dessert
  Discountable <|.. Meal
  Discountable <|.. Dessert
  Preparable <|.. Meal
  Preparable <|.. Dessert
  OrderingApp --> MenuItem : uses
```

## OOP Concepts Used

- **Classes and constructors:** `new Meal("M01", "Chicken Adobo", 75, 20, true, "Iced Tea", 15)`
- **Encapsulation:** private fields in `MenuItem`, with stock changed only through `reduceStock()`
- **Inheritance and abstraction:** `MenuItem` is abstract, with `Meal` and `Dessert` as subclasses and abstract methods `computePrice` and `displayInfo`
- **Polymorphism:** a `MenuItem[]` array and a loop that calls the overridden methods
- **Interfaces:** `Discountable` and `Preparable`, used through interface-type references
- **Program logic:** arrays, methods, conditions, loops, a menu loop with `switch`, and input checks

## Member Contributions

| Member | Contributions |
|--------|---------------|
| Intia Elvin V. | MenuItem, Meal, OrderingApp main menu loop, loadMenu, viewMenu, findItem, printReceipt, updateStock, formatTime, readInt |
| Taytayan Bryce | Discountable, Preparable, Dessert, placeOrder |


## How to Run

1. Install the JDK (Java 17 or higher).
2. Clone or download this repository.
3. In the project folder, run:

```
javac *.java
java OrderingApp
```


## Sample Run

```
[1] View menu  [2] Place order  [0] Exit
Choose: 2
Enter item code (X to finish): M01
Quantity: 2
Enter item code (X to finish): X
Are you a PWD? (yes/no): yes
```

