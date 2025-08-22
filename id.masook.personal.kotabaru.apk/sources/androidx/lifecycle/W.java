package androidx.lifecycle;

import kotlin.jvm.internal.k;

public final class W implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final C0324x f7606a;

    /* renamed from: b  reason: collision with root package name */
    public final C0315n f7607b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7608c;

    public W(C0324x xVar, C0315n nVar) {
        k.f(xVar, "registry");
        k.f(nVar, "event");
        this.f7606a = xVar;
        this.f7607b = nVar;
    }

    public final void run() {
        if (!this.f7608c) {
            this.f7606a.d(this.f7607b);
            this.f7608c = true;
        }
    }
}
