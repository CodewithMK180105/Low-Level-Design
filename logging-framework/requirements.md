# Logging Framework

# FUNCTIONAL REQUIREMENTS

## 1. Log Levels with Priority System

- Support 5 log levels: `DEBUG`, `INFO`, `WARNING`, `ERROR`, `FATAL`.
- Each level has a priority:
  - `DEBUG` - 1
  - `INFO` - 2
  - `WARNING` - 3
  - `ERROR` - 4
  - `FATAL` - 5
- Only log messages with priority greater than the configured level.

**Example:**

```java
logger.setLevel(LogLevel.WARNING);

logger.debug("This won't be logged"); // Skipped
logger.info("This won't be logged");  // Skipped



logger.warning("This will be logged");  // Logged
logger.error("This will be logged");  // Skipped
```

## 2. Log Message Structure

Each log message contains: timestamp, level, message text, and optional source.

- **Timestamp:** When the log was created.
- **Level:** Severity of the message.
- **Message:** What happened.
- **Source:** Which class/method generated the log (optional).

**Example:**

```java
// Creates: [2024-01-15 10:30:45] [ERROR] [Payment Service.processPayment] - Payment failed for user 123

logger.error("Payment failed for user {}", userId);
```

## 3. Multiple Output Destinations

- **Console:** Display logs in terminal/console (for development).
- **File:** Save logs to a file (for production).
- **Database:** Store logs in database (for analysis).

- Same log message can go to multiple destinations simultaneously.

## 4. Configuration System

- Set logging level for entire application.
- Choose which output destinations to use.
- Configure formatting rules.
- Simple configuration without complex filtering.

## 5. Thread Safety

- Multiple threads can log simultaneously without data corruption.
- No lost or mixed-up log messages.
- Thread-safe operations for all logging components.

## 6. Extensibility

- Easy to add new output destinations (email, network, cloud storage).
- Easy to add new log levels if needed.
- Easy to add custom formatting.

## 7. Message Formatting

- Customize how log messages appear in output.
- Control timestamp format, level display, and message layout.
- Different formats for different destinations.

---

# NON-FUNCTIONAL REQUIREMENTS

1. **Thread Safety:** Handle concurrent logging without data corruption.
2. **Performance:** Minimal overhead for logging operations.
3. **Extensibility:** Easy to add new log levels and destinations.
4. **Configurability:** Runtime configuration changes.
5. **Memory Efficiency:** Reasonable memory usage.

# EDGE CASES

1. Multiple threads logging simultaneously (writing in same lines).
2. Invalid log levels or configurations.
3. File system full during file logging.
4. Database connection failure during database logging.

---

# NON-FUNCTIONAL REQUIREMENTS

1. **Thread Safety:** Handle concurrent logging without data corruption.
2. **Performance:** Minimal overhead for logging operations.
3. **Extensibility:** Easy to add new log levels and destinations.
4. **Configurability:** Runtime configuration changes.
5. **Memory Efficiency:** Reasonable memory usage.

# EDGE CASES

1. Multiple threads logging simultaneously (writing in same lines).
2. Invalid log levels or configurations.
3. File system full during file logging.
4. Database connection failure during database logging.