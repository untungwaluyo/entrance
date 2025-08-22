package io.sentry.util;

import io.sentry.C1245q;
import java.util.concurrent.locks.ReentrantLock;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f19460a = null;

    /* renamed from: b  reason: collision with root package name */
    public final c f19461b;

    /* renamed from: c  reason: collision with root package name */
    public final a f19462c = new ReentrantLock();

    /* JADX WARNING: type inference failed for: r0v1, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public d(c cVar) {
        this.f19461b = cVar;
    }

    public final Object a() {
        if (this.f19460a == null) {
            C1245q a3 = this.f19462c.a();
            try {
                if (this.f19460a == null) {
                    this.f19460a = this.f19461b.g();
                }
                a3.close();
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        return this.f19460a;
        throw th;
    }

    public final void b(Object obj) {
        C1245q a3 = this.f19462c.a();
        try {
            this.f19460a = obj;
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }
}
