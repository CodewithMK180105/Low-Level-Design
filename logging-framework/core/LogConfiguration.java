package core;

public class LogConfiguration {
    private LogLevel rootLevel;

    public LogConfiguration() {
        this.rootLevel = LogLevel.INFO; // Default log level
    }

    public LogConfiguration(LogLevel rootLevel) {
        this.rootLevel = rootLevel;
    }

    public LogLevel getLogLevel() {
        return rootLevel;
    }

    public void setRootLevel(LogLevel rootLevel) {
        this.rootLevel = rootLevel;
    }

    @Override
    public String toString() {
        return String.format("LogConfiguration{rootLevel=%s}", rootLevel);
    }
}