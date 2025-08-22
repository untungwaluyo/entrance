package io.sentry;

import io.sentry.util.a;

/* renamed from: io.sentry.q  reason: case insensitive filesystem */
public final class C1245q implements C1187b0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19304a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f19305b;

    public /* synthetic */ C1245q(Object obj, int i6) {
        this.f19304a = i6;
        this.f19305b = obj;
    }

    public final void close() {
        switch (this.f19304a) {
            case 0:
                r.f19318a.set((X) this.f19305b);
                return;
            default:
                ((a) this.f19305b).unlock();
                return;
        }
    }
}
