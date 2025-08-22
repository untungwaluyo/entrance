package com.facetec.sdk;

import android.os.Process;

final class al {

    /* renamed from: a  reason: collision with root package name */
    public static int f9704a;

    /* renamed from: d  reason: collision with root package name */
    public static int f9705d;

    /* renamed from: b  reason: collision with root package name */
    public final int f9706b;

    /* renamed from: c  reason: collision with root package name */
    public final int f9707c;

    public al(int i6, int i9) {
        this.f9706b = i6;
        this.f9707c = i9;
    }

    public static int b() {
        int i6 = f9705d;
        int i9 = i6 % 8713170;
        f9705d = i6 + 1;
        if (i9 != 0) {
            return f9704a;
        }
        int myPid = Process.myPid();
        f9704a = myPid;
        return myPid;
    }
}
