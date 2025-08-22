package com.facetec.sdk;

import android.os.Process;
import java.io.IOException;

public final class gq extends IOException {

    /* renamed from: a  reason: collision with root package name */
    public static int f11736a;

    /* renamed from: d  reason: collision with root package name */
    public static int f11737d;

    public gq(String str) {
        super(str);
    }

    public static int e() {
        int i6 = f11736a;
        int i9 = i6 % 5411494;
        f11736a = i6 + 1;
        if (i9 != 0) {
            return f11737d;
        }
        int myPid = Process.myPid();
        f11737d = myPid;
        return myPid;
    }
}
