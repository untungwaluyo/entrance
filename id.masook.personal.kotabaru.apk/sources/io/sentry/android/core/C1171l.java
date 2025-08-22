package io.sentry.android.core;

import android.os.Debug;
import d2.j;
import io.sentry.U;
import io.sentry.X0;
import io.sentry.Y1;

/* renamed from: io.sentry.android.core.l  reason: case insensitive filesystem */
public final class C1171l implements U {
    public final void a(X0 x02) {
        x02.f18181a = new j(Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory(), Debug.getNativeHeapSize() - Debug.getNativeHeapFreeSize(), new Y1());
    }

    public final void b() {
    }
}
