package com.facetec.sdk;

import android.os.Process;

public final class fc {

    /* renamed from: b  reason: collision with root package name */
    public static int f11256b;

    /* renamed from: e  reason: collision with root package name */
    public static int f11257e;

    public static void b(boolean z9) {
        if (!z9) {
            throw new IllegalArgumentException();
        }
    }

    public static int b() {
        int i6 = f11256b;
        int i9 = i6 % 9696574;
        f11256b = i6 + 1;
        if (i9 != 0) {
            return f11257e;
        }
        int myTid = Process.myTid();
        f11257e = myTid;
        return myTid;
    }
}
