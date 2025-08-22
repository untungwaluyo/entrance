package com.microsoft.clarity.n;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.k;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f15234a;

    public d(Context context) {
        k.f(context, "context");
        this.f15234a = context.getSharedPreferences("CLARITY_SHARED_PREFERENCES", 0);
    }

    public final void a(String str) {
        k.f(str, "userId");
        SharedPreferences.Editor edit = this.f15234a.edit();
        edit.putString("CLARITY_USER_ID", str);
        edit.apply();
    }
}
