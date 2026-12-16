# STEP 5: CORE USE CASES & METHODS

## 1. Entry Use Case

`enterVehicle()`

**Interaction Flow:**

`enterVehicle()` → `SlotService.allocateSlot()` → `TicketService.generateTicket()` → `TicketRepository.save()` → Return `EntryResult`

## 2. Exit Use Case

`exitVehicle()`

**Interaction Flow:**

`exitVehicle()` → `TicketService.getTicket()` → `PricingService.calculateFee()` → `PaymentService.processPayment()` → `PaymentGatewayAdapter.pay()` → `SlotService.releaseSlot()` → `ReceiptService.generateReceipt()` → Return `ExitResult`

## 3. Admin Use Cases

### Add Floor

`addFloor()` → `AdminService` → `FloorRepository.save()`

### Add Slot

`addSlot()` → `AdminService` → `SlotRepository.save()`

### Update Pricing

`updatePricing()` → `AdminService` → `PricingRuleRepository.save()`