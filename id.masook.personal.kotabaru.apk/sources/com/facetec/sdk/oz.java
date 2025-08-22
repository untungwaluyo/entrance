package com.facetec.sdk;

import android.os.SystemClock;
import com.facetec.sdk.ob;

public final class oz implements ob {

    /* renamed from: c  reason: collision with root package name */
    public static int f12420c;

    /* renamed from: e  reason: collision with root package name */
    public static int f12421e;

    /* renamed from: d  reason: collision with root package name */
    private of f12422d;

    public oz(of ofVar) {
        this.f12422d = ofVar;
    }

    public final oo b(ob.b bVar) {
        pj pjVar = (pj) bVar;
        on c9 = pjVar.c();
        pi b9 = pjVar.b();
        return pjVar.e(c9, b9, b9.b(this.f12422d, bVar, !c9.d().equals("GET")), b9.b());
    }

    public static int b() {
        int i6 = f12420c;
        int i9 = i6 % 6182788;
        f12420c = i6 + 1;
        if (i9 != 0) {
            return f12421e;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f12421e = elapsedRealtime;
        return elapsedRealtime;
    }
}
