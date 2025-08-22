package com.facetec.sdk;

import android.os.Process;

public final class dx extends Exception {

    /* renamed from: c  reason: collision with root package name */
    public static int f10987c;

    /* renamed from: e  reason: collision with root package name */
    public static int f10988e;

    public static int d() {
        int i6 = f10988e;
        int i9 = i6 % 8962410;
        f10988e = i6 + 1;
        if (i9 != 0) {
            return f10987c;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f10987c = elapsedCpuTime;
        return elapsedCpuTime;
    }
}
