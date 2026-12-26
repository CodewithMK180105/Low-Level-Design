## Controllers

### 1. IntersectionController (Main Controller)
- `void createIntersection(int id, String name)`
- `Intersection getIntersection(int intersectionId)`
- `void startCycle(int intersectionId)`
- `void displayStatus(int intersectionId)`

### 2. EmergencyController (Emergency Management)
- `void requestEmergency(int intersectionId, Enum direction, int duration)`
- `void endEmergency(int intersectionId)`

### 3. TrafficController
- `void updateVehicleCount(Enum direction, int count)`
- `int getVehicleCount(Enum direction)`

### 4. TimingController (Timing Management)
- `void setSignalTiming(int intersectionId, Enum direction, int greenDuration)`
- `void enableDynamicTiming(int intersectionId, Enum direction, boolean enable)`
- `SignalTiming getSignalTiming(int intersectionId, Enum direction)`

## Services

### 1. IntersectionService (Core Service)
- `void createIntersection(int id, String name)`
- `Intersection getIntersection(int intersectionId)`
- `void startAutomaticCycle(int intersectionId)`
- `void pauseCycle(int intersectionId)`
- `void resumeCycle(int intersectionId)`
- `IntersectionCycle getCycle(int intersectionId)`
- `void setAllSignalsToRed(int intersectionId)`
- `void emergencySetAllSignalsToRed(int intersectionId)`
- `void setSignalToGreen(int intersectionId, Direction direction)`
- `void setSignalToYellow(int intersectionId, Direction direction)`
- `void setSignalToRed(int intersectionId, Direction direction)`
- `void setSignalToOff(int intersectionId, Direction direction)`

### 2. EmergencyService (Core Emergency Service)
- `void requestEmergency(int intersectionId, Enum direction, int duration)`
- `void endEmergency(int intersectionId)`
- `EmergencyRequest getActiveEmergency(int intersectionId)`

### 3. TrafficService
- `void updateVehicleCount(Enum direction, int count)`
- `int getVehicleCount(Enum direction)`

### 4. TimingService (Timing Management)
- `void setSignalTiming(int intersectionId, Enum direction, int greenDuration)`
- `void enableDynamicTiming(int intersectionId, Enum direction, boolean enable)`
- `SignalTiming getSignalTiming(int intersectionId, Enum direction)`
- `void adjustTimingBasedOnTraffic(int intersectionId, Enum direction)`
- `int calculateOptimalGreenDuration(int vehicleCount)`

## Repositories

### 1. IntersectionRepository
- `void save(Intersection intersection)`
- `Intersection findById(int intersectionId)`
- `void updateCycle(int intersectionId, IntersectionCycle cycle)`
- `void updateEmergencyMode(int intersectionId, boolean emergencyMode, Enum direction)`

### 2. EmergencyRepository
- `void save(EmergencyRequest request)`
- `EmergencyRequest getActiveEmergency(int intersectionId)`
- `void updateStatus(int requestId, boolean isActive)`

### 3. TrafficRepository
- `void updateCount(Enum direction, int count)`
- `int getCount(Enum direction)`

### 4. TimingRepository (Timing Data Access)
- `void saveSignalTiming(SignalTiming timing)`
- `SignalTiming getSignalTiming(int intersectionId, Enum direction)`
- `void updateSignalTiming(int intersectionId, Enum direction, int greenDuration)`

