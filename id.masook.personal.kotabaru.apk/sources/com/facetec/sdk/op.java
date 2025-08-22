package com.facetec.sdk;

import com.facetec.sdk.od;
import com.facetec.sdk.oo;
import java.io.IOException;
import java.net.Socket;
import javax.net.ssl.SSLSocket;

public abstract class op {

    /* renamed from: c  reason: collision with root package name */
    public static int f12331c;

    /* renamed from: d  reason: collision with root package name */
    public static op f12332d;

    /* renamed from: e  reason: collision with root package name */
    public static int f12333e;

    public static int d() {
        int i6 = f12331c;
        int i9 = i6 % 8497829;
        f12331c = i6 + 1;
        if (i9 != 0) {
            return f12333e;
        }
        int i10 = (int) Runtime.getRuntime().totalMemory();
        f12333e = i10;
        return i10;
    }

    public abstract void a(od.d dVar, String str, String str2);

    public abstract boolean a(nm nmVar, nm nmVar2);

    public abstract pd b(nr nrVar);

    public abstract boolean b(nr nrVar, pc pcVar);

    public abstract IOException c(no noVar, IOException iOException);

    public abstract Socket d(nr nrVar, nm nmVar, pi piVar);

    public abstract void d(nr nrVar, pc pcVar);

    public abstract void d(ns nsVar, SSLSocket sSLSocket, boolean z9);

    public abstract int e(oo.e eVar);

    public abstract pc e(nr nrVar, nm nmVar, pi piVar, ol olVar);

    public abstract void e(od.d dVar, String str);
}
