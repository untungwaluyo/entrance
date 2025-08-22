package com.google.android.gms.internal.measurement;

import android.os.Build;
import android.os.UserManager;

public abstract class D1 {

    /* renamed from: a  reason: collision with root package name */
    public static UserManager f13217a;

    /* renamed from: b  reason: collision with root package name */
    public static volatile boolean f13218b = (!a());

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
