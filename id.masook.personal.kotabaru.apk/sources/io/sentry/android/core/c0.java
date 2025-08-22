package io.sentry.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import io.sentry.C1255t1;
import io.sentry.android.core.internal.util.f;

public final class c0 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final C1255t1 f18414a;

    /* renamed from: b  reason: collision with root package name */
    public final SentryAndroidOptions f18415b;

    /* renamed from: c  reason: collision with root package name */
    public final f f18416c = new f(0, 60000);

    /* renamed from: d  reason: collision with root package name */
    public final char[] f18417d = new char[64];

    public c0(C1255t1 t1Var, SentryAndroidOptions sentryAndroidOptions) {
        this.f18414a = t1Var;
        this.f18415b = sentryAndroidOptions;
    }

    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        boolean equals = "android.intent.action.BATTERY_CHANGED".equals(action);
        if (!equals || !this.f18416c.a()) {
            try {
                this.f18415b.getExecutorService().submit(new b0(this, System.currentTimeMillis(), intent, action, equals));
            } catch (Throwable unused) {
            }
        }
    }
}
