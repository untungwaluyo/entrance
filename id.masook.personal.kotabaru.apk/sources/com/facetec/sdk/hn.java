package com.facetec.sdk;

import android.os.Process;

public class hn {

    /* renamed from: b  reason: collision with root package name */
    public static int f11819b;

    /* renamed from: e  reason: collision with root package name */
    public static int f11820e;

    public static int e() {
        int i6 = f11819b;
        int i9 = i6 % 8446453;
        f11819b = i6 + 1;
        if (i9 != 0) {
            return f11820e;
        }
        int myTid = Process.myTid();
        f11820e = myTid;
        return myTid;
    }
}
