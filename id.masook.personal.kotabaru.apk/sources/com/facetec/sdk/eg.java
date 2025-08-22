package com.facetec.sdk;

import android.os.Process;

public final class eg extends en {

    /* renamed from: d  reason: collision with root package name */
    public static int f11137d;

    /* renamed from: e  reason: collision with root package name */
    public static int f11138e;

    public eg(String str) {
        super(str);
    }

    public static int b() {
        int i6 = f11138e;
        int i9 = i6 % 5713208;
        f11138e = i6 + 1;
        if (i9 != 0) {
            return f11137d;
        }
        int myPid = Process.myPid();
        f11137d = myPid;
        return myPid;
    }

    public eg(String str, Throwable th) {
        super(str, th);
    }

    public eg(Throwable th) {
        super(th);
    }
}
