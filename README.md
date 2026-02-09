# Java Product Polymorphism

Study project focused on **inheritance and polymorphism in Java**, using a simple product hierarchy.

## 📚 Concepts covered
- Inheritance
- Polymorphism
- Method overriding
- Abstract thinking with base classes
- Date handling with `LocalDate`
- Formatting output with `String.format`

## 🧩 Project structure
```text
src/
├── application/
│ └── Program.java
└── entities/
├── Product.java
├── UsedProduct.java
└── ImportedProduct.java

## 🛒 Product types
- **Product**: common product with name and price
- **UsedProduct**: product with manufacture date
- **ImportedProduct**: product with customs fee

Each product implements its own version of the `priceTag()` method, demonstrating polymorphism.

## ▶️ Example output
PRICE TAGS:
Notebook $ 1100.00
iPhone (used) $ 400.00 (Manufacture date: 15/03/2018)
Tablet $ 260.00 (Customs fee: $ 20.00)

## 🚀 How to run
1. Clone the repository
2. Open the project in your IDE
3. Run `Program.java`
4. Follow the console instructions

## 🛠 Technologies
- Java
- Java Collections
- Java Time API

---

This project was created for learning purposes and to practice core OOP concepts in Java.
