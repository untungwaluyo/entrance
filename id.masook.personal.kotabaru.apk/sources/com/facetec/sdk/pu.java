package com.facetec.sdk;

import android.os.Process;
import java.io.IOException;

public final class pu extends IOException {

    /* renamed from: c  reason: collision with root package name */
    public static int f12583c;

    /* renamed from: d  reason: collision with root package name */
    public static int f12584d;

    public static int e() {
        int i6 = f12583c;
        int i9 = i6 % 8406008;
        f12583c = i6 + 1;
        if (i9 != 0) {
            return f12584d;
        }
        int myPid = Process.myPid();
        f12584d = myPid;
        return myPid;
    }
}
