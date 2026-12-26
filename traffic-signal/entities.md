## 2. Identify Core Entities

### 1. Intersection (Core Entity)
- `id`: int [PK]
- `name`: String
- `trafficLights`: TrafficLight[] (4 lights: NORTH, SOUTH, EAST, WEST)
- `isEmergencyMode`: boolean
- `emergencyDirection`: Direction (nullable)
- `isCyclePaused`: boolean

### 2. IntersectionCycle
- `intersectionId`: int [FK]
- `currentPhase`: int (0=NORTH, 1=EAST, 2=SOUTH, 3=WEST)
- `isPaused`: boolean
- `pausedAtPhase`: int
- `phaseStartTime`: long (timestamp)

### 3. TrafficLight
- `direction`: Enum (NORTH, SOUTH, EAST, WEST)
- `currentState`: TrafficLightState (State Pattern implementation)
- `// Valid transitions: RED → GREEN → YELLOW → RED`
- `// Invalid transitions: RED → YELLOW, GREEN → RED (blocked by state pattern)`

### 4. SignalTiming (NEW)
- `intersectionId`: int [FK]
- `direction`: Enum (NORTH, SOUTH, EAST, WEST)
- `greenDuration`: int (seconds)
- `isDynamic`: boolean (for traffic-based adjustment)
- `// yellowDuration is a constant (3 seconds) for safety`

### 5. VehicleCounter
- `direction`: Enum (NORTH, SOUTH, EAST, WEST)
- `count`: int
- `lastUpdate`: long (timestamp)

### 6. EmergencyRequest
- `id`: int [PK]
- `intersectionId`: int [FK]
- `direction`: Enum (NORTH, SOUTH, EAST, WEST)
- `duration`: int (seconds)
- `isActive`: boolean

### 7. TrafficLightState (State Pattern Interface)
- `// State interface for traffic light state management`

### 8. RedState (Concrete State)
- `// Concrete state for RED traffic light`

### 9. GreenState (Concrete State)
- `// Concrete state for GREEN traffic light`

### 10. YellowState (Concrete State)
- `// Concrete state for YELLOW traffic light`

### 11. OffState (Concrete State)
- `// Concrete state for OFF traffic light`
```[cite: 2]