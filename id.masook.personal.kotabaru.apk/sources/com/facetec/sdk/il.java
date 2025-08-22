package com.facetec.sdk;

import android.os.Process;

public class il {

    /* renamed from: a  reason: collision with root package name */
    public static int f11874a;

    /* renamed from: b  reason: collision with root package name */
    public static int f11875b;

    public static int e() {
        int i6 = f11874a;
        int i9 = i6 % 6001056;
        f11874a = i6 + 1;
        if (i9 != 0) {
            return f11875b;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f11875b = elapsedCpuTime;
        return elapsedCpuTime;
    }
}
