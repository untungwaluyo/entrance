package io.sentry;

import V2.n;
import java.util.Locale;

public enum n2 implements C1269y0 {
    SESSION,
    BUFFER;

    public void serialize(V0 v0, ILogger iLogger) {
        ((n) v0).H(name().toLowerCase(Locale.ROOT));
    }
}
