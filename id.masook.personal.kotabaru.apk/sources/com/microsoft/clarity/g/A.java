package com.microsoft.clarity.g;

import D1.a;
import V7.l;
import android.content.SharedPreferences;
import com.microsoft.clarity.i.F;
import com.microsoft.clarity.i.p;
import com.microsoft.clarity.q.g;
import kotlin.jvm.internal.k;

public final class A {

    /* renamed from: a  reason: collision with root package name */
    public final a f14728a;

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f14729b;

    /* renamed from: c  reason: collision with root package name */
    public final F f14730c;

    /* renamed from: d  reason: collision with root package name */
    public final b0 f14731d;

    public A(a aVar, SharedPreferences sharedPreferences, F f9, b0 b0Var) {
        k.f(aVar, "referrerClient");
        k.f(sharedPreferences, "preferences");
        k.f(f9, "callback");
        k.f(b0Var, "telemetryTracker");
        this.f14728a = aVar;
        this.f14729b = sharedPreferences;
        this.f14730c = f9;
        this.f14731d = b0Var;
    }

    public final void onInstallReferrerServiceDisconnected() {
    }

    public final void onInstallReferrerSetupFinished(int i6) {
        g.a((V7.a) new C0747y(i6, this), (l) new C0748z(this), (p) null, 26);
    }
}
