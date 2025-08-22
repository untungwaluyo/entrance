package io.sentry.android.core;

import io.sentry.C1245q;
import io.sentry.util.a;
import java.util.concurrent.locks.ReentrantLock;

public final class B {

    /* renamed from: c  reason: collision with root package name */
    public static final B f18256c = new B();

    /* renamed from: a  reason: collision with root package name */
    public final a f18257a = new ReentrantLock();

    /* renamed from: b  reason: collision with root package name */
    public Boolean f18258b = null;

    public final void a(boolean z9) {
        C1245q a3 = this.f18257a.a();
        try {
            this.f18258b = Boolean.valueOf(z9);
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }
}
