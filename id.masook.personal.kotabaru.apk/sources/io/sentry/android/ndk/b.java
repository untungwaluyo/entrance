package io.sentry.android.ndk;

import B5.d;
import io.sentry.C1198e;
import io.sentry.C1231n1;
import io.sentry.C1247q1;
import io.sentry.S1;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.ndk.NativeScope;
import io.sentry.protocol.E;
import io.sentry.x2;
import k4.u0;

public final class b extends C1247q1 {

    /* renamed from: a  reason: collision with root package name */
    public final SentryAndroidOptions f18633a;

    /* renamed from: b  reason: collision with root package name */
    public final NativeScope f18634b;

    /* JADX WARNING: type inference failed for: r0v0, types: [io.sentry.ndk.NativeScope, java.lang.Object] */
    public b(SentryAndroidOptions sentryAndroidOptions) {
        ? obj = new Object();
        u0.y(sentryAndroidOptions, "The SentryOptions object is required.");
        this.f18633a = sentryAndroidOptions;
        this.f18634b = obj;
    }

    public final void a(E e9) {
        SentryAndroidOptions sentryAndroidOptions = this.f18633a;
        try {
            sentryAndroidOptions.getExecutorService().submit(new d((Object) this, (Object) e9, 27));
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().m(S1.ERROR, th, "Scope sync setUser has an error.", new Object[0]);
        }
    }

    public final void c(C1198e eVar) {
        SentryAndroidOptions sentryAndroidOptions = this.f18633a;
        try {
            sentryAndroidOptions.getExecutorService().submit(new d((Object) this, (Object) eVar, 26));
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().m(S1.ERROR, th, "Scope sync addBreadcrumb has an error.", new Object[0]);
        }
    }

    public final void d(x2 x2Var, C1231n1 n1Var) {
        SentryAndroidOptions sentryAndroidOptions = this.f18633a;
        if (x2Var != null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(new d((Object) this, (Object) x2Var, 28));
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().m(S1.ERROR, th, "Scope sync setTrace failed.", new Object[0]);
            }
        }
    }
}
