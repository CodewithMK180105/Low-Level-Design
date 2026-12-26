### 1. Intersection Management Flows

#### a) Intersection Creation Flow
- Create intersection → Initialize 4 traffic lights → Set default signal timings → Start automatic cycle

#### b) Intersection Status Flow
- Request status → Return all signal states, cycle info, and current timings

### 2. Automatic Cycle Management Flows

#### a) Normal Cycle Flow
- Cycle through phases: NORTH → EAST → SOUTH → WEST
- Each phase: GREEN (configurable duration) → YELLOW (configurable duration) → RED → Next phase
- State Pattern ensures valid transitions: RED → GREEN → YELLOW → RED

#### b) Cycle Pause/Resume Flow
- Pause cycle → Remember current phase → Resume from same phase

### 3. Signal Timing Management Flows

#### a) Timing Configuration Flow
- Set signal timing → Update SignalTiming for direction → Apply to next cycle

#### b) Dynamic Timing Adjustment Flow
- Traffic condition detected → Calculate optimal timing → Update SignalTiming → Apply immediately

### 4. Emergency Management Flows

#### a) Emergency Request Flow
- Emergency request → PAUSE cycle → ALL signals transition to RED (following proper state sequence) → Emergency direction GREEN → Wait duration → Resume cycle from pause

#### b) Emergency End Flow
- End emergency → All signals transition to RED (following proper state sequence) → Resume cycle from paused phase

### 5. Vehicle Counting Flows

#### a) Count Update Flow
- Vehicle detected → Update count for direction → Trigger dynamic timing adjustment if enabled (in future)

#### b) Count Query Flow
- Request count → Return vehicle count for direction

### 6. State Transition Flows

#### a) Valid State Transition Flow
- `TrafficLight.turnGreen()` → `currentState.turnGreen(this)` → `setState(new GreenState())`

#### b) Invalid State Transition Flow
- `TrafficLight.turnYellow()` → `currentState.turnYellow(this)` → throws `InvalidStateTransitionException`

#### c) Emergency State Transition Flow
- Emergency transition → Check current state → Follow proper sequence (GREEN → YELLOW → RED) → Handle each state appropriately → Log transition sequence
```[cite: 4, 5]