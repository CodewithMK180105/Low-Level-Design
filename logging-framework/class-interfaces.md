# Logging Framework – Class and Interface Design

## 1. Core Interfaces (Fundamental Classes and Interfaces)

### 1. Logger

- `void debug(String message)`
- `void info(String message)`
- `void warning(String message)`
- `void error(String message)`
- `void fatal(String message)`
- `void log(LogLevel level, String message)`
- `void setLevel(LogLevel level)`
- `void addAppender(LogAppender appender)`
- `void addFilter(LogFilter filter)`
- `void removeFilter(LogFilter filter)`
- `List<LogAppender> getAppenders()`
- `List<LogFilter> getFilters()`

### 2. LogAppender

- `void append(LogMessage message)`
- `void setLevel(LogLevel level)`
- `LogLevel getLevel()`
- `boolean isEnabled(LogLevel level)`
- `void setFormatter(LogFormatter formatter)`
- `LogFormatter getFormatter()`

### 3. LogFormatter

- `String format(LogMessage message)`
- `void setPattern(String pattern)`
- `String getPattern()`
- `void setDateFormat(String dateFormat)`

### 4. LogFilter

- `boolean shouldLog(LogMessage message)`
- `void setLevel(LogLevel level)`
- `LogLevel getLevel()`

---

## 2. Implementation Classes

### 1. ConsoleAppender implements LogAppender

- Writes to `System.out` / `System.err` based on level.
- Uses formatter to format messages before output.

### 2. FileAppender implements LogAppender

- Writes to specified file with timestamp.
- Uses formatter to format messages before writing.

### 3. DatabaseAppender implements LogAppender

- Writes to database table.
- Uses formatter to format messages before storage.

### 4. SimpleFormatter implements LogFormatter

- Default format: `[LEVEL] TIMESTAMP - MESSAGE`
- Configurable date format and pattern.

### 5. DetailedFormatter implements LogFormatter

- Extended format: `[LEVEL] TIMESTAMP [SOURCE] - MESSAGE`
- Includes source information when available.

### 6. LevelFilter implements LogFilter

- Filters messages based on minimum log level.
- Only allows messages where `level >= configured level`.

### 7. SourceFilter implements LogFilter

- Filters messages based on source/class name.
- Can include or exclude specific packages/classes.

---

## 3. Core Classes

### 1. LogLevel

- Enum with priority values.
- `isGreaterOrEqual(LogLevel other)` method.

### 2. LogMessage

- Immutable data class.
- Builder pattern for construction.