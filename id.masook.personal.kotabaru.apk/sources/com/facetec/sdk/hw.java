package com.facetec.sdk;

import android.os.Process;

public class hw {

    /* renamed from: b  reason: collision with root package name */
    public static int f11837b;

    /* renamed from: d  reason: collision with root package name */
    public static int f11838d;

    public static int e() {
        int i6 = f11838d;
        int i9 = i6 % 6559834;
        f11838d = i6 + 1;
        if (i9 != 0) {
            return f11837b;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f11837b = elapsedCpuTime;
        return elapsedCpuTime;
    }
}
