package io.sentry.android.core.performance;

import android.os.Looper;
import io.sentry.C1199e0;
import io.sentry.C1224l0;
import io.sentry.E1;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f18568a;

    /* renamed from: b  reason: collision with root package name */
    public E1 f18569b = null;

    /* renamed from: c  reason: collision with root package name */
    public E1 f18570c = null;

    /* renamed from: d  reason: collision with root package name */
    public C1199e0 f18571d = null;

    /* renamed from: e  reason: collision with root package name */
    public C1199e0 f18572e = null;

    public b(String str) {
        this.f18568a = str;
    }

    public static C1199e0 a(C1199e0 e0Var, String str, E1 e12) {
        C1199e0 e9 = e0Var.e(str, e12, C1224l0.SENTRY);
        e9.r(Long.valueOf(Looper.getMainLooper().getThread().getId()), "thread.id");
        e9.r("main", "thread.name");
        Boolean bool = Boolean.TRUE;
        e9.r(bool, "ui.contributes_to_ttid");
        e9.r(bool, "ui.contributes_to_ttfd");
        return e9;
    }
}
