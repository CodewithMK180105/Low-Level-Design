## State Pattern Implementation

### 1. TrafficLightState (Interface)
- `+ void turnGreen(TrafficLight trafficLight)`
- `+ void turnYellow(TrafficLight trafficLight)`
- `+ void turnRed(TrafficLight trafficLight)`
- `+ void turnOff(TrafficLight trafficLight)`
- `+ String getStateName()`
- `+ boolean canTransitionTo(TrafficLightState newState)`

### 2. RedState (Concrete State)
- `+ void turnGreen(TrafficLight trafficLight)` // Valid transition
- `+ void turnYellow(TrafficLight trafficLight)` // Invalid - throws exception
- `+ void turnRed(TrafficLight trafficLight)` // No change
- `+ void turnOff(TrafficLight trafficLight)` // Valid transition
- `+ String getStateName()` // Returns "RED"

### 3. GreenState (Concrete State)
- `+ void turnGreen(TrafficLight trafficLight)` // No change
- `+ void turnYellow(TrafficLight trafficLight)` // Valid transition
- `+ void turnRed(TrafficLight trafficLight)` // Invalid - throws exception
- `+ void turnOff(TrafficLight trafficLight)` // Valid transition
- `+ String getStateName()` // Returns "GREEN"

### 4. YellowState (Concrete State)
- `+ void turnGreen(TrafficLight trafficLight)` // Invalid - throws exception
- `+ void turnYellow(TrafficLight trafficLight)` // No change
- `+ void turnRed(TrafficLight trafficLight)` // Valid transition
- `+ void turnOff(TrafficLight trafficLight)` // Valid transition
- `+ String getStateName()` // Returns "YELLOW"

### 5. OffState (Concrete State)
- `+ void turnGreen(TrafficLight trafficLight)` // Valid transition
- `+ void turnYellow(TrafficLight trafficLight)` // Valid transition
- `+ void turnRed(TrafficLight trafficLight)` // Valid transition
- `+ void turnOff(TrafficLight trafficLight)` // No change
- `+ String getStateName()` // Returns "OFF"

### 6. TrafficLight (Context - Uses State Pattern)
- `- direction: Direction`
- `- currentState: TrafficLightState`
- `+ void setState(TrafficLightState newState)`
- `+ void turnGreen()`
- `+ void turnYellow()`
- `+ void turnRed()`
- `+ void turnOff()`
- `+ String getCurrentStateName()`
- `+ boolean canTransitionTo(TrafficLightState newState)`

### 7. Intersection (Enhanced with Emergency Methods)
- `- id: int`
- `- name: String`
- `- trafficLights: Map<Direction, TrafficLight>`
- `- isEmergencyMode: boolean`
- `- emergencyDirection: Direction`
- `- isCyclePaused: boolean`
- `+ void setAllSignalsToRed()` // Enhanced with proper state... *(cut off)*
- `+ void emergencyTransitionToRed(Direction direction)` // E... *(cut off)*
- `+ void setSignalToGreen(Direction direction)`
- `+ void setSignalToYellow(Direction direction)`
- `+ void setSignalToRed(Direction direction)`
- `+ void setSignalToOff(Direction direction)`
```[cite: 9]