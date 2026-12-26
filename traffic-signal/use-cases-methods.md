### 1. IntersectionController Use Cases

#### a) Intersection Creation Use Case
- `createIntersection()` → `IntersectionService.createIntersection()` → `IntersectionRepository.save()` → Intersection created with 4 traffic lights and default timings

#### b) Intersection Status Use Case
- `getIntersection()` → `IntersectionService.getIntersection()` → `IntersectionRepository.findById()` → Intersection with all traffic light states and timings returned

#### c) Automatic Cycle Use Case
- `startCycle()` → `IntersectionService.startAutomaticCycle()` → Timer schedules cycle with configurable durations → Automatic cycling begins

#### d) Cycle Pause/Resume Use Case
- `EmergencyService.requestEmergency()` → `IntersectionService.pauseCycle()` → Cycle paused at current phase → `EmergencyService.endEmergency()` → `IntersectionService.resumeCycle()` → Cycle resumes from paused phase

#### e) Emergency Request Use Case
- `requestEmergency()` → `EmergencyService.requestEmergency()` → `IntersectionService.pauseCycle()` → `IntersectionService.emergencySetAllSignalsToRed()` → Emergency direction GREEN → Timer for resume

---

### 2. EmergencyController Use Cases

#### a) Emergency Request Use Case
- `requestEmergency()` → `EmergencyService.requestEmergency()` → `IntersectionService.pauseCycle()` → `IntersectionService.emergencySetAllSignalsToRed()` → Emergency direction GREEN → Timer for resume

#### b) Emergency End Use Case
- `endEmergency()` → `EmergencyService.endEmergency()` → `IntersectionService.emergencySetAllSignalsToRed()` → `IntersectionService.resumeCycle()` → Cycle resumes from paused state

---

### 3. TrafficController Use Cases

#### a) Vehicle Count Update Use Case
- `updateVehicleCount()` → `TrafficService.updateVehicleCount()` → `TrafficRepository.updateCount()` → Count updated → Trigger dynamic timing adjustment if enabled

#### b) Vehicle Count Query Use Case
- `getVehicleCount()` → `TrafficService.getVehicleCount()` → `TrafficRepository.getCount()` → Count returned

#### c) Dynamic Timing Trigger Use Case
- `updateVehicleCount()` → `TrafficService.updateVehicleCount()` → `TrafficRepository.updateCount()` → `TimingService.adjustTimingBasedOnTraffic()` → `TimingRepository.updateSignalTiming()` → Dynamic timing applied

---

### 4. TimingController Use Cases

#### a) Signal Timing Configuration Use Case
- `setSignalTiming()` → `TimingService.setSignalTiming()` → `TimingRepository.updateSignalTiming()` → Signal timing updated for direction

#### b) Dynamic Timing Adjustment Use Case
- `adjustTimingBasedOnTraffic()` → `TimingService.adjustTimingBasedOnTraffic()` → Calculate optimal duration → Update timing → Apply to next cycle

#### c) Dynamic Timing Enable/Disable Use Case
- `enableDynamicTiming()` → `TimingService.enableDynamicTiming()` → `TimingRepository.updateSignalTiming()` → Dynamic timing enabled/disabled for direction

---

### 5. State Pattern Use Cases

#### a) Valid State Transition Use Case
- `TrafficLight.turnGreen()` → `currentState.turnGreen(this)` → `setState(new GreenState())` → State changed successfully

#### b) Invalid State Transition Use Case
- `TrafficLight.turnYellow()` → `currentState.turnYellow(this)` → throws `InvalidStateTransitionException` → Transition blocked

#### c) State Query Use Case
- `TrafficLight.getCurrentStateName()` → `currentState.getStateName()` → Returns current state name

#### d) Emergency State Transition Use Case
- `emergencyTransitionToRed()` → Check current state → GREEN → YELLOW → RED → YELLOW → RED → RED → (no change) → Log transition sequence