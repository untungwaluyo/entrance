package com.facetec.sdk;

import android.os.Process;

public class ik {

    /* renamed from: a  reason: collision with root package name */
    public static int f11872a;

    /* renamed from: e  reason: collision with root package name */
    public static int f11873e;

    public static int c() {
        int i6 = f11872a;
        int i9 = i6 % 7134605;
        f11872a = i6 + 1;
        if (i9 != 0) {
            return f11873e;
        }
        int myTid = Process.myTid();
        f11873e = myTid;
        return myTid;
    }
}
