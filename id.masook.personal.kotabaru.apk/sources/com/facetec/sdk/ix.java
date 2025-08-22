package com.facetec.sdk;

import android.os.Process;

public class ix {

    /* renamed from: c  reason: collision with root package name */
    public static int f11898c;

    /* renamed from: d  reason: collision with root package name */
    public static int f11899d;

    public static int e() {
        int i6 = f11899d;
        int i9 = i6 % 7154807;
        f11899d = i6 + 1;
        if (i9 != 0) {
            return f11898c;
        }
        int myPid = Process.myPid();
        f11898c = myPid;
        return myPid;
    }
}
