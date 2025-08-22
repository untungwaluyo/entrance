package io.sentry.cache;

import io.sentry.Q;
import io.sentry.android.core.SentryAndroidOptions;

public final class d implements Q {

    /* renamed from: a  reason: collision with root package name */
    public final SentryAndroidOptions f18861a;

    public d(SentryAndroidOptions sentryAndroidOptions) {
        this.f18861a = sentryAndroidOptions;
    }

    public final void a(String str) {
        a.a(this.f18861a, ".options-cache", str);
    }

    public final void b(Object obj, String str) {
        a.d(this.f18861a, obj, ".options-cache", str);
    }
}
