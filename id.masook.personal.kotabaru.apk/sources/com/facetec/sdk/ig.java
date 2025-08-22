package com.facetec.sdk;

import android.os.Process;

public class ig {

    /* renamed from: d  reason: collision with root package name */
    public static int f11864d;

    /* renamed from: e  reason: collision with root package name */
    public static int f11865e;

    public static int d() {
        int i6 = f11865e;
        int i9 = i6 % 6741368;
        f11865e = i6 + 1;
        if (i9 != 0) {
            return f11864d;
        }
        int myTid = Process.myTid();
        f11864d = myTid;
        return myTid;
    }
}
