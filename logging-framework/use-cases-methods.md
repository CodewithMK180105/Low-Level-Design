## 5. Core use cases and methods

### BASIC LOGGING USE CASE:
- Application calls `logger.info("message")` -> `LoggerImpl.log(LogLevel.INFO, "message")` ->
- `LogMessage.Builder().level(INFO).message("message").build()` ->
- Check `level.isGreaterOrEqual(loggerLevel)` ->
- For each appender: `appender.isEnabled(level)` -> `appender.append(logMessage)` ->
- `appender.getFormatter().format(logMessage)` -> Write formatted message

### CONFIGURATION USE CASE:
- Application calls `logger.setLevel(LogLevel.WARNING)` ->
- `LoggerImpl.setLevel(LogLevel.WARNING)` ->
- Future `logger.log()` calls use new level for filtering

### MULTI-THREADED USE CASE:
- Thread1: `logger.info("msg1")` + Thread2: `logger.error("msg2")` ->
- `LoggerImpl.log()` with `synchronized` keyword ->
- `Collections.synchronizedList` for appenders/filters ->
- Concurrent `appender.append()` calls -> No data corruption

### FILTERING USE CASE:
- `LoggerImpl.log()` creates `LogMessage` ->
- For each filter in filters list: `filter.shouldLog(logMessage)` ->
- If any filter returns false -> return early (message dropped) ->
- If all filters pass -> proceed to appenders

### FORMATTING USE CASE:
- `appender.append(logMessage)` ->
- `LogFormatter formatter = appender.getFormatter()` ->
- `String formatted = formatter.format(logMessage)` ->
- Write formatted string to destination (console/file/database)
```[cite: 2, 3]