package com.facetec.sdk;

import android.os.Process;

public abstract class nz {

    /* renamed from: b  reason: collision with root package name */
    public static final nz f12107b = new nz() {
    };

    public interface e {
        nz c();
    }

    public static e d(nz nzVar) {
        return new e() {

            /* renamed from: c  reason: collision with root package name */
            public static int f12108c;

            /* renamed from: d  reason: collision with root package name */
            public static int f12109d;

            public static int b() {
                int i6 = f12109d;
                int i9 = i6 % 5437717;
                f12109d = i6 + 1;
                if (i9 != 0) {
                    return f12108c;
                }
                int myTid = Process.myTid();
                f12108c = myTid;
                return myTid;
            }

            public final nz c() {
                return nz.this;
            }
        };
    }
}
