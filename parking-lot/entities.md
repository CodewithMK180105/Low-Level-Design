# Step - 2: Identify core entities

1. **Vehicle**
   * `id`: UUID [PK]
   * `licensePlate`: String
   * `vehicleType`: Enum (BIKE, CAR, TRUCK, EV)

2. **ParkingSlot**
   * `id`: UUID [PK]
   * `slotType`: Enum (BIKE, CAR, TRUCK, EV)
   * `isOccupied`: boolean
   * `floorNumber`: int

3. **Floor**
   * `id`: UUID [PK]
   * `floorNumber`: int
   * `slots`: List<ParkingSlot>

4. **Ticket**
   * `id`: UUID [PK]
   * `vehicleId`: UUID [FK -> Vehicle.id]
   * `slotId`: UUID [FK -> ParkingSlot.id]
   * `entryTime`: Timestamp
   * `isActive`: boolean

5. **Receipt**
   * `id`: UUID [PK]
   * `ticketId`: UUID [FK -> Ticket.id]
   * `exitTime`: Timestamp
   * `totalFee`: Double
   * `paymentStatus`: Enum (PENDING, SUCCESS, FAILED)

6. **PricingRule**
   * `id`: UUID [PK]
   * `vehicleType`: Enum
   * `ratePerHour`: Double
   * `flatRate`: Double
   * `ruleType`: Enum (FLAT, HOURLY)

7. **Payment**
   * `id`: UUID [PK]
   * `ticketId`: UUID [FK -> Ticket.id]
   * `amount`: Double
   * `gateway`: Enum (RAZORPAY, STRIPE)
   * `status`: Enum (PENDING, SUCCESS, FAILED)

### DTO's

8. **EntryResult**
   * `success`: boolean
   * `ticket`: Ticket (if successful)
   * `message`: String

9. **ExitResult**
   * `success`: boolean
   * `receipt`: Receipt (if successful)
   * `message`: String