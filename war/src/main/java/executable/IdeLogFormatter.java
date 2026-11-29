package executable;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.SimpleFormatter;

/** Adds English level names and ANSI colors to the standard console format. */
public class IdeLogFormatter extends SimpleFormatter {
    private static final String RESET = "\u001B[0m";
    private static final Level INFO = new DisplayLevel("INFO", Level.INFO.intValue());
    private static final Level WARNING = new DisplayLevel("WARNING", Level.WARNING.intValue());
    private static final Level ERROR = new DisplayLevel("ERROR", Level.SEVERE.intValue());

    @Override
    public synchronized String format(LogRecord record) {
        int severity = record.getLevel().intValue();
        Level displayLevel = severity >= Level.SEVERE.intValue() ? ERROR
                : severity >= Level.WARNING.intValue() ? WARNING
                : severity >= Level.INFO.intValue() ? INFO : record.getLevel();
        String color = severity >= Level.SEVERE.intValue() ? "\u001B[31m"
                : severity >= Level.WARNING.intValue() ? "\u001B[33m" : "\u001B[38;2;255;255;255m";

        // Keep the original record unchanged for other handlers, and let SimpleFormatter
        // continue to format dates, localized messages, parameters, and exceptions.
        LogRecord copy = new LogRecord(displayLevel, record.getMessage());
        copy.setInstant(record.getInstant());
        copy.setLoggerName(record.getLoggerName());
        copy.setSourceClassName(record.getSourceClassName());
        copy.setSourceMethodName(record.getSourceMethodName());
        copy.setResourceBundle(record.getResourceBundle());
        copy.setResourceBundleName(record.getResourceBundleName());
        copy.setParameters(record.getParameters());
        copy.setThrown(record.getThrown());
        return color + super.format(copy) + RESET;
    }

    private static final class DisplayLevel extends Level {
        private static final long serialVersionUID = 1L;

        private DisplayLevel(String name, int value) {
            super(name, value);
        }
    }
}
