## 6. Discuss OOP principles and design patterns

### DESIGN PATTERNS USED:
1. **Strategy Pattern** – Different appenders (Console, File, Database) and formatters (Simple, Detailed)
2. **Chain of Responsibility Pattern** – Filter chain processing
3. **Builder Pattern** – `LogMessage` construction

### OOP PRINCIPLES APPLIED:
1. **Single Responsibility** – Each class has one clear purpose
2. **Open/Closed** – Easy to add new appenders without modifying existing code
3. **Liskov Substitution** – All appenders are interchangeable
4. **Interface Segregation** – Clean `LogAppender` interface
5. **Dependency Inversion** – Depend on `LogAppender` interface, not concrete implementations
6. **Encapsulation** – Internal state protected, clean public APIs

### SOLID PRINCIPLES:
1. **Single Responsibility:** Logger handles logging, Appenders handle output, Formatters handle formatting, Filters handle filtering
2. **Open/Closed:** New appenders, formatters, and filters can be added without changing existing code
3. **Liskov Substitution:** Any `LogAppender`, `LogFormatter`, or `LogFilter` can replace another
4. **Interface Segregation:** Each interface has only necessary methods for its responsibility
5. **Dependency Inversion:** Logger depends on `LogAppender`, `LogFormatter`, and `LogFilter` interfaces
```[cite: 4]