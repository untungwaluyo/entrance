package B8;

import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import kotlin.jvm.internal.k;

public final class d extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public static final d f435a = new Handler();

    public final void publish(LogRecord logRecord) {
        int i6;
        k.f(logRecord, "record");
        CopyOnWriteArraySet copyOnWriteArraySet = c.f433a;
        String loggerName = logRecord.getLoggerName();
        k.e(loggerName, "getLoggerName(...)");
        int intValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (intValue > level.intValue()) {
            i6 = 5;
        } else if (logRecord.getLevel().intValue() == level.intValue()) {
            i6 = 4;
        } else {
            i6 = 3;
        }
        String message = logRecord.getMessage();
        k.e(message, "getMessage(...)");
        c.a(loggerName, i6, message, logRecord.getThrown());
    }

    public final void close() {
    }

    public final void flush() {
    }
}
