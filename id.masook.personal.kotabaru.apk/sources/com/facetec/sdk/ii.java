package com.facetec.sdk;

import android.os.Process;

public class ii {

    /* renamed from: b  reason: collision with root package name */
    public static int f11868b;

    /* renamed from: d  reason: collision with root package name */
    public static int f11869d;

    public static int e() {
        int i6 = f11868b;
        int i9 = i6 % 5172463;
        f11868b = i6 + 1;
        if (i9 != 0) {
            return f11869d;
        }
        int myPid = Process.myPid();
        f11869d = myPid;
        return myPid;
    }
}
