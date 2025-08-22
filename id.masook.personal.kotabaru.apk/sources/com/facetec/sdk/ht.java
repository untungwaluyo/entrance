package com.facetec.sdk;

import android.os.Process;

public class ht {

    /* renamed from: a  reason: collision with root package name */
    public static int f11831a;

    /* renamed from: b  reason: collision with root package name */
    public static int f11832b;

    public static int e() {
        int i6 = f11831a;
        int i9 = i6 % 7812377;
        f11831a = i6 + 1;
        if (i9 != 0) {
            return f11832b;
        }
        int myPid = Process.myPid();
        f11832b = myPid;
        return myPid;
    }
}
