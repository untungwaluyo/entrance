package io.sentry.rrweb;

import V2.n;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;

public enum c implements C1269y0 {
    DomContentLoaded,
    Load,
    FullSnapshot,
    IncrementalSnapshot,
    Meta,
    Custom,
    Plugin;

    public void serialize(V0 v0, ILogger iLogger) {
        ((n) v0).D((long) ordinal());
    }
}
