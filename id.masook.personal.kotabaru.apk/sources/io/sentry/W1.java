package io.sentry;

import V2.n;
import java.util.Locale;

public enum W1 implements C1269y0 {
    TRACE(1),
    DEBUG(5),
    INFO(9),
    WARN(13),
    ERROR(17),
    FATAL(21);
    
    private final int severityNumber;

    private W1(int i6) {
        this.severityNumber = i6;
    }

    public int getSeverityNumber() {
        return this.severityNumber;
    }

    public void serialize(V0 v0, ILogger iLogger) {
        ((n) v0).H(name().toLowerCase(Locale.ROOT));
    }
}
