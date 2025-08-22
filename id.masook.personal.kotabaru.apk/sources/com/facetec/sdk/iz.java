package com.facetec.sdk;

import android.os.Process;

public class iz {

    /* renamed from: b  reason: collision with root package name */
    public static int f11902b;

    /* renamed from: d  reason: collision with root package name */
    public static int f11903d;

    public static int b() {
        int i6 = f11903d;
        int i9 = i6 % 8742851;
        f11903d = i6 + 1;
        if (i9 != 0) {
            return f11902b;
        }
        int myPid = Process.myPid();
        f11902b = myPid;
        return myPid;
    }
}
