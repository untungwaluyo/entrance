package io.sentry.protocol;

import V2.n;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.Locale;

/* renamed from: io.sentry.protocol.e  reason: case insensitive filesystem */
public enum C1242e implements C1269y0 {
    PORTRAIT,
    LANDSCAPE;

    public void serialize(V0 v0, ILogger iLogger) {
        ((n) v0).H(toString().toLowerCase(Locale.ROOT));
    }
}
