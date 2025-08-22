package com.facetec.sdk;

import android.os.Process;

public class ir {

    /* renamed from: b  reason: collision with root package name */
    public static int f11886b;

    /* renamed from: e  reason: collision with root package name */
    public static int f11887e;

    public static int e() {
        int i6 = f11886b;
        int i9 = i6 % 8509006;
        f11886b = i6 + 1;
        if (i9 != 0) {
            return f11887e;
        }
        int myTid = Process.myTid();
        f11887e = myTid;
        return myTid;
    }
}
