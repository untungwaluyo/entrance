package com.facetec.sdk;

import android.os.Process;
import java.security.cert.Certificate;
import java.util.List;

public abstract class qv {

    /* renamed from: a  reason: collision with root package name */
    public static int f12912a;

    /* renamed from: b  reason: collision with root package name */
    public static int f12913b;

    public static int d() {
        int i6 = f12913b;
        int i9 = i6 % 7728880;
        f12913b = i6 + 1;
        if (i9 != 0) {
            return f12912a;
        }
        int myPid = Process.myPid();
        f12912a = myPid;
        return myPid;
    }

    public abstract List<Certificate> d(List<Certificate> list, String str);
}
