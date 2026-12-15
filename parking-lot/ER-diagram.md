```mermaid
erDiagram
    VEHICLE ||--o{ TICKET : generates
    PARKING_SLOT ||--o{ TICKET : assigned_to
    FLOOR ||--|{ PARKING_SLOT : contains
    TICKET ||--o| RECEIPT : settles
    TICKET ||--o{ PAYMENT : paid_via

    VEHICLE {
        UUID id PK
        String licensePlate
        Enum vehicleType "BIKE, CAR, TRUCK, EV"
    }

    PARKING_SLOT {
        UUID id PK
        Enum slotType "BIKE, CAR, TRUCK, EV"
        boolean isOccupied
        int floorNumber
    }

    FLOOR {
        UUID id PK
        int floorNumber
        List slots
    }

    TICKET {
        UUID id PK
        UUID vehicleId FK
        UUID slotId FK
        Timestamp entryTime
        boolean isActive
    }

    RECEIPT {
        UUID id PK
        UUID ticketId FK
        Timestamp exitTime
        Double totalFee
        Enum paymentStatus "PENDING, SUCCESS, FAILED"
    }

    PRICING_RULE {
        UUID id PK
        Enum vehicleType
        Double ratePerHour
        Double flatRate
        Enum ruleType "FLAT, HOURLY"
    }

    PAYMENT {
        UUID id PK
        UUID ticketId FK
        Double amount
        Enum gateway "RAZORPAY, STRIPE"
        Enum status "PENDING, SUCCESS, FAILED"
    }