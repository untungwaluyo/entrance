package com.microsoft.clarity.g;

import D1.a;
import D1.c;
import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.k;

public final class B {

    /* renamed from: a  reason: collision with root package name */
    public final b0 f14732a;

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f14733b;

    /* renamed from: c  reason: collision with root package name */
    public final a f14734c;

    public B(Context context, b0 b0Var) {
        k.f(context, "context");
        k.f(b0Var, "telemetryTracker");
        this.f14732a = b0Var;
        this.f14733b = context.getSharedPreferences("CLARITY_SHARED_PREFERENCES", 0);
        this.f14734c = new c(context);
    }
}
