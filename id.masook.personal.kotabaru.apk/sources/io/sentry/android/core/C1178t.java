package io.sentry.android.core;

import io.sentry.hints.a;
import io.sentry.hints.k;

/* renamed from: io.sentry.android.core.t  reason: case insensitive filesystem */
public final class C1178t implements a, k {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f18617a;

    public C1178t(boolean z9) {
        this.f18617a = z9;
    }

    public final Long b() {
        return null;
    }

    public final boolean c() {
        return true;
    }

    public final String e() {
        if (this.f18617a) {
            return "anr_background";
        }
        return "anr_foreground";
    }
}
