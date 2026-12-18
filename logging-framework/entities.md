## 1. LogLevel

- **Enum:** `DEBUG`, `INFO`, `WARNING`, `ERROR`, `FATAL`
- **Attributes:**
  - `priority: int` (for comparison)
- **Methods:**
  - `isGreaterOrEqual(LogLevel other): boolean`

## 2. LogMessage

- **Attributes:**
  - `timestamp: Timestamp`
  - `level: LogLevel`
  - `message: String`
  - `source: String` (optional - class/method name)

## 3. LogConfiguration

- **Attributes:**
  - `rootLevel: LogLevel`
- Simple configuration for the logging framework.