# Architecture Layers

Client/UI -> Controller Layer (HTTP/API) -> Service Layer -> Repository Layer -> Domain Layer

## Controllers

### 1. EntryController
- `EntryResult enterVehicle(String licensePlate, VehicleType vehicleType)`

### 2. ExitController
- `ExitResult exitVehicle(UUID ticketId)`

### 3. AdminController
- `void addFloor(int floorNumber)`
- `void addSlot(int floorNumber, VehicleType slotType)`
- `void updatePricing(VehicleType vehicleType, double ratePerHour, double flatRate)`
- `void updateFlatPricing(VehicleType vehicleType, double flatRate)`
- `void updateHourlyPricing(VehicleType vehicleType, double ratePerHour)`

---

## Service Layer / Class Responsibilities

### 1. TicketService
- `Ticket generateTicket(Vehicle vehicle, ParkingSlot slot)`
- `Ticket getTicket(UUID ticketId)`

### 2. SlotService
- `ParkingSlot allocateSlot(VehicleType vehicleType)`
- `void releaseSlot(UUID slotId)`

### 3. PricingService
- `double calculateFee(Ticket ticket)`
  - Returns the minimum of flat and hourly pricing.

### 4. PaymentService
- `boolean processPayment(UUID ticketId, double amount)`

### 5. ReceiptService
- `Receipt generateReceipt(Ticket ticket, double fee, boolean paymentSuccess)`

### 6. AdminService
- `void addFloor(int floorNumber)`
- `void addSlot(int floorNumber, VehicleType slotType)`
- `void updatePricing(VehicleType vehicleType, double ratePerHour, double flatRate)`
- `void updateFlatPricing(VehicleType vehicleType, double flatRate)`
- `void updateHourlyPricing(VehicleType vehicleType, double ratePerHour)`

Note: Try to connect the repository with the service.

---

## Repositories

---

### 1. TicketRepository
- `void save(Ticket ticket)`
- `Ticket findById(UUID ticketId)`
- `List<Ticket> findActiveTickets()`
- `void deactivateTicket(UUID ticketId)`

### 2. SlotRepository
- `void save(ParkingSlot slot)`
- `ParkingSlot findById(UUID slotId)`
- `ParkingSlot findAvailableSlot(VehicleType vehicleType)`

### 3. FloorRepository
- `void save(Floor floor)`
- `Floor findByFloorNumber(int floorNumber)`

### 4. PricingRuleRepository
- `void save(PricingRule rule)`
- `PricingRule findByVehicleType(VehicleType vehicleType)`

### 5. PaymentRepository
- `void save(Payment payment)`
- `Payment findByTicketId(UUID ticketId)`

---

## Interfaces

### 1. PaymentGatewayAdapter
- `boolean pay(UUID ticketId, double amount)`

---

## Implementations

### 1. RazorpayAdapter
- Implements `PaymentGatewayAdapter`.

### 2. StripeAdapter
- Implements `PaymentGatewayAdapter`.