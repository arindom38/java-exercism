public class LogLine {
    private final LogLevel logLevel;
    private final String shortLog;
    public LogLine(String logLine) {
        this.logLevel = extractLogLevelFromLogLine(logLine);
        this.shortLog = convertToShortLog(logLevel, logLine);
    }

    public LogLevel getLogLevel() {
        return logLevel;
    }

    public String getOutputForShortLog() {
        return shortLog;
    }

    private LogLevel extractLogLevelFromLogLine(String logLine){
        String extractedLogCode = logLine.substring(logLine.indexOf("[")+1,logLine.indexOf("]"));
        return switch (extractedLogCode){
            case "TRC" -> LogLevel.TRACE;
            case "DBG" -> LogLevel.DEBUG;
            case "INF" -> LogLevel.INFO;
            case "WRN" -> LogLevel.WARNING;
            case "ERR" -> LogLevel.ERROR;
            case "FTL" -> LogLevel.FATAL;
            default -> LogLevel.UNKNOWN;
        };
    }

    private String convertToShortLog(LogLevel logLevel,String logLine){
        return logLevel.getShortLogVal() + ":" + logLine.split(":")[1].trim();
    }
}
