package com.facetec.sdk;

import android.os.Process;

public class hp {

    /* renamed from: a  reason: collision with root package name */
    public static int f11823a;

    /* renamed from: e  reason: collision with root package name */
    public static int f11824e;

    public static int c() {
        int i6 = f11824e;
        int i9 = i6 % 5220615;
        f11824e = i6 + 1;
        if (i9 != 0) {
            return f11823a;
        }
        int myPid = Process.myPid();
        f11823a = myPid;
        return myPid;
    }
}
