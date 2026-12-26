# Traffic Signal System

## 1. Functional Requirements

1. The system should control traffic signals at a single intersection (4 traffic lights as a unit)
2. The system should manage automatic cycling through phases (NORTH → EAST → SOUTH → WEST)
3. The system should handle emergency vehicle priority requests by PAUSING the automatic cycle
4. During emergency: ALL signals turn RED, emergency direction gets GREEN, then resume cycle from pause
5. The system should track vehicle count at each approach
6. The system should prevent conflicting signals from being active simultaneously
7. The system should have configurable signal durations (RED, YELLOW, GREEN) for each direction
8. The system should allow dynamic adjustment of signal durations based on traffic conditions

## Edge Cases

- Emergency vehicle request during signal change
- Invalid signal state transitions (handled by State Pattern)
- Cycle pause/resume during emergency
```[cite: 1]