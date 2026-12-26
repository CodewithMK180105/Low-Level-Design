## 7. Edge Case Solutions

1. Emergency vehicle request during signal change – PAUSE the automatic cycle and handle emergency immediately
2. Invalid signal state transitions – State Pattern enforces valid transitions (Red → Green → Yellow → Red) with emergency override
3. Cycle pause/resume during emergency – Maintain exact pause state and resume from same phase
4. Dynamic timing adjustment during active cycle – Apply timing changes to next cycle, not current
5. Traffic-based timing conflicts – Validate timing changes within safe ranges (min/max durations)
6. State transition exceptions – Handle `InvalidStateTransitionException` gracefully with logging