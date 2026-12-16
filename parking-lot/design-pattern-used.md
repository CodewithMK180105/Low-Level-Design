# STEP 6: OOP Principles and Design Patterns

## 1. Design Patterns Used

1. **Adapter Pattern**
   - To integrate with different payment gateways (Razorpay, Stripe).

2. **Repository Pattern**
   - For data access abstraction.

3. **Service Layer Pattern**
   - For business logic separation.

## 2. OOP Principles Applied

1. **Interface Segregation Principle**
   - Separate responsibilities through interfaces (e.g., `PaymentGatewayAdapter`).

2. **Dependency Inversion Principle**
   - Services depend on interfaces, not concrete implementations.

3. **Single Responsibility Principle**
   - Each class has one clear purpose.

4. **Open/Closed Principle**
   - Easy to extend with new vehicle types, pricing strategies, and payment gateways.

5. **Encapsulation**
   - Domain objects encapsulate their data and behavior.