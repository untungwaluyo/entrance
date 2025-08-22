package io.sentry.android.core;

import android.os.SystemClock;
import io.sentry.C1227m0;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.m2;
import io.sentry.util.a;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;

public abstract class T {

    /* renamed from: a  reason: collision with root package name */
    public static final long f18361a = SystemClock.uptimeMillis();

    /* renamed from: b  reason: collision with root package name */
    public static final a f18362b = new ReentrantLock();

    public static void a(m2 m2Var, boolean z9, boolean z10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C1227m0 next : m2Var.getIntegrations()) {
            if (z9 && (next instanceof FragmentLifecycleIntegration)) {
                arrayList2.add(next);
            }
            if (z10 && (next instanceof SentryTimberIntegration)) {
                arrayList.add(next);
            }
        }
        if (arrayList2.size() > 1) {
            for (int i6 = 0; i6 < arrayList2.size() - 1; i6++) {
                m2Var.getIntegrations().remove((C1227m0) arrayList2.get(i6));
            }
        }
        if (arrayList.size() > 1) {
            for (int i9 = 0; i9 < arrayList.size() - 1; i9++) {
                m2Var.getIntegrations().remove((C1227m0) arrayList.get(i9));
            }
        }
    }
}
