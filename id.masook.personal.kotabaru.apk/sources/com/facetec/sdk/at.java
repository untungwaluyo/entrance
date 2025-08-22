package com.facetec.sdk;

import android.os.Process;

final class at extends Exception {

    /* renamed from: b  reason: collision with root package name */
    public static int f9832b;

    /* renamed from: d  reason: collision with root package name */
    public static int f9833d;

    public at(String str) {
        super(str);
    }

    public static int b() {
        int i6 = f9832b;
        int i9 = i6 % 7630506;
        f9832b = i6 + 1;
        if (i9 != 0) {
            return f9833d;
        }
        int myUid = Process.myUid();
        f9833d = myUid;
        return myUid;
    }

    public at(Throwable th) {
        super(th.getMessage(), th);
    }

    public at(String str, Throwable th) {
        super(str, th);
    }
}
