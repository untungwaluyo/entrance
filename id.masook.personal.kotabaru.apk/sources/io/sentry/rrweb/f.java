package io.sentry.rrweb;

import V2.n;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;

public enum f implements C1269y0 {
    MouseUp,
    MouseDown,
    Click,
    ContextMenu,
    DblClick,
    Focus,
    Blur,
    TouchStart,
    TouchMove_Departed,
    TouchEnd,
    TouchCancel;

    public void serialize(V0 v0, ILogger iLogger) {
        ((n) v0).D((long) ordinal());
    }
}
