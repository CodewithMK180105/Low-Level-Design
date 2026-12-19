## 1. Basic Logging Flow

→ Application creates a log message  
→ Logger processes the message  
→ If the message passes the log level check
→ Logger sends it to output destinations  
→ Each destination writes the message  

## 2. Configuration Flow (Real-Time)

→ Application sets `LogConfiguration`  
→ Logger updates its settings  
→ All future log messages follow the new configuration  

## 3. Multi-Threaded Flow

→ Multiple threads create log messages simultaneously  
→ Thread-safe Logger processes each request  
→ Each destination handles concurrent writes safely  

## 4. Formatting Flow

→ `LogMessage` reaches the destination  
→ Destination formats the message  
→ Formatted message is written to the output