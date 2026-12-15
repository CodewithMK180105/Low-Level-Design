# LLD of Parking Lot

## Functional Requirements

### 1. Entry Flow
- Vehicle arrives at the gate.
- Generate a ticket and assign a slot based on vehicle type.
- Mark the slot as occupied.
- Return `EntryResult` with success/failure status.

### 2. Exit Flow
- User presents the ticket at the exit.
- Calculate the fee based on pricing rules (minimum of flat and hourly pricing).
- Process payment through the payment gateway.
- Release the slot and generate a receipt.
- Return `ExitResult` with success/failure status.

### 3. Admin Configurations
- Add/Edit/Delete floors and slots.
- Define pricing rules based on vehicle type (both flat and hourly rates).
- Update flat and hourly pricing for vehicle types.
- View current parking status.

### 4. Additional Considerations
- Handle cases such as server failure, where a human may need to override the system instead of automated gates working by themselves.

### 5. Non-Functional Requirements
- Scalability: Must support multiple parking lots and thousands of slots.
- Consistency: Strong consistency for slot allocation and release.
- Availability: High availability for Entry/Exit even during payment gateway failed.
- Latency: Low latency (<500ms) for ticket generation and exit processing.
- Extensibility: Easily add new vehicle types, pricing strategies, or gateways.
- Security: Role-based access for admin actions.

### 6. EDGE CASES:
- Payment failure during exit retry and hold slot
- Ticket lost allow admin override
- Clock skew system time validation
- Slot state mismatch periodic reconciliation