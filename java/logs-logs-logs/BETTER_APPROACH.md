# Logs, Logs, Logs! - alternative approach

Your solution in `src/main/java/` is left unchanged. This is a reference version, kept outside `src/` so it doesn't clash with your classes.

What changes:
- The three-letter code lives on the enum, next to its short value, and `LogLevel.fromCode()` replaces the `switch` in `LogLine`. Adding a level then means editing one place.
- The message is taken with `indexOf("]: ")` + `substring`, not `split(":")[1]`. `split` cuts off any message that itself contains a colon, e.g. `[ERR]: Disk: full` would give `6:Disk` instead of `6:Disk: full`.

```java
public enum LogLevel {
    TRACE("TRC", 1),
    DEBUG("DBG", 2),
    INFO("INF", 4),
    WARNING("WRN", 5),
    ERROR("ERR", 6),
    FATAL("FTL", 42),
    UNKNOWN("", 0);

    private final String code;
    private final int shortValue;

    LogLevel(String code, int shortValue) {
        this.code = code;
        this.shortValue = shortValue;
    }

    public int getShortValue() {
        return shortValue;
    }

    public static LogLevel fromCode(String code) {
        for (LogLevel level : values()) {
            if (level.code.equals(code)) {
                return level;
            }
        }
        return UNKNOWN;
    }
}
```

```java
public class LogLine {
    private static final String SEPARATOR = "]: ";

    private final LogLevel logLevel;
    private final String message;

    public LogLine(String logLine) {
        int end = logLine.indexOf(SEPARATOR);
        this.logLevel = LogLevel.fromCode(logLine.substring(1, end));
        this.message = logLine.substring(end + SEPARATOR.length());
    }

    public LogLevel getLogLevel() {
        return logLevel;
    }

    public String getOutputForShortLog() {
        return logLevel.getShortValue() + ":" + message;
    }
}
```
