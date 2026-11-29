package executable;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.SimpleFormatter;

/** Formats development console logs with a color for each severity. */
public class IdeLogFormatter extends SimpleFormatter {
    private static final String RESET = "\u001B[0m";

    @Override
    public synchronized String format(LogRecord record) {
        int level = record.getLevel().intValue();
        String color = level >= Level.SEVERE.intValue() ? "\u001B[31m"
                : level >= Level.WARNING.intValue() ? "\u001B[33m"
                : "\u001B[32m";
        return color + super.format(record) + RESET;
    }
}
