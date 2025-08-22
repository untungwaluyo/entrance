package io.sentry.rrweb;

import V2.n;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;

public enum d implements C1269y0 {
    Mutation,
    MouseMove,
    MouseInteraction,
    Scroll,
    ViewportResize,
    Input,
    TouchMove,
    MediaInteraction,
    StyleSheetRule,
    CanvasMutation,
    Font,
    Log,
    Drag,
    StyleDeclaration,
    Selection,
    AdoptedStyleSheet,
    CustomElement;

    public void serialize(V0 v0, ILogger iLogger) {
        ((n) v0).D((long) ordinal());
    }
}
