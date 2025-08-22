package com.facetec.sdk;

import android.os.Process;
import android.support.v4.media.session.h;
import java.util.Date;

public final class oy {

    /* renamed from: c  reason: collision with root package name */
    public static int f12403c;

    /* renamed from: e  reason: collision with root package name */
    public static int f12404e;

    /* renamed from: a  reason: collision with root package name */
    public final oo f12405a;

    /* renamed from: b  reason: collision with root package name */
    public final on f12406b;

    public static class a {

        /* renamed from: n  reason: collision with root package name */
        public static int f12407n;

        /* renamed from: o  reason: collision with root package name */
        public static int f12408o;

        /* renamed from: a  reason: collision with root package name */
        final on f12409a;

        /* renamed from: b  reason: collision with root package name */
        final long f12410b;

        /* renamed from: c  reason: collision with root package name */
        String f12411c;

        /* renamed from: d  reason: collision with root package name */
        Date f12412d;

        /* renamed from: e  reason: collision with root package name */
        final oo f12413e;

        /* renamed from: f  reason: collision with root package name */
        Date f12414f;

        /* renamed from: g  reason: collision with root package name */
        String f12415g;

        /* renamed from: h  reason: collision with root package name */
        long f12416h;

        /* renamed from: i  reason: collision with root package name */
        Date f12417i;
        long j;

        /* renamed from: k  reason: collision with root package name */
        int f12418k = -1;

        /* renamed from: m  reason: collision with root package name */
        String f12419m;

        public a(long j5, on onVar, oo ooVar) {
            this.f12410b = j5;
            this.f12409a = onVar;
            this.f12413e = ooVar;
            if (ooVar != null) {
                this.f12416h = ooVar.i();
                this.j = ooVar.h();
                od e9 = ooVar.e();
                int a3 = e9.a();
                for (int i6 = 0; i6 < a3; i6++) {
                    String d9 = e9.d(i6);
                    String c9 = e9.c(i6);
                    if ("Date".equalsIgnoreCase(d9)) {
                        this.f12412d = pk.b(c9);
                        this.f12411c = c9;
                    } else if ("Expires".equalsIgnoreCase(d9)) {
                        this.f12414f = pk.b(c9);
                    } else if ("Last-Modified".equalsIgnoreCase(d9)) {
                        this.f12417i = pk.b(c9);
                        this.f12415g = c9;
                    } else if ("ETag".equalsIgnoreCase(d9)) {
                        this.f12419m = c9;
                    } else if ("Age".equalsIgnoreCase(d9)) {
                        this.f12418k = pm.c(c9, -1);
                    }
                }
            }
        }

        public static int c() {
            int i6 = f12408o;
            int i9 = i6 % 8096292;
            f12408o = i6 + 1;
            if (i9 != 0) {
                return f12407n;
            }
            int i10 = h.i(1497676318);
            f12407n = i10;
            return i10;
        }
    }

    public oy(on onVar, oo ooVar) {
        this.f12406b = onVar;
        this.f12405a = ooVar;
    }

    public static int a() {
        int i6 = f12403c;
        int i9 = i6 % 9157221;
        f12403c = i6 + 1;
        if (i9 != 0) {
            return f12404e;
        }
        int myTid = Process.myTid();
        f12404e = myTid;
        return myTid;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0056, code lost:
        if (r3.f().e() == false) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0058, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean d(com.facetec.sdk.oo r3, com.facetec.sdk.on r4) {
        /*
            int r0 = r3.b()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L_0x0059
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L_0x0059
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L_0x0059
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L_0x0059
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L_0x0059
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L_0x0059
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L_0x0031
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L_0x0059
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L_0x0059
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L_0x0059
            switch(r0) {
                case 300: goto L_0x0059;
                case 301: goto L_0x0059;
                case 302: goto L_0x0031;
                default: goto L_0x0030;
            }
        L_0x0030:
            goto L_0x0058
        L_0x0031:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.e(r0)
            if (r0 != 0) goto L_0x0059
            com.facetec.sdk.nn r0 = r3.f()
            int r0 = r0.c()
            r1 = -1
            if (r0 != r1) goto L_0x0059
            com.facetec.sdk.nn r0 = r3.f()
            boolean r0 = r0.b()
            if (r0 != 0) goto L_0x0059
            com.facetec.sdk.nn r0 = r3.f()
            boolean r0 = r0.e()
            if (r0 != 0) goto L_0x0059
        L_0x0058:
            return r2
        L_0x0059:
            com.facetec.sdk.nn r3 = r3.f()
            boolean r3 = r3.a()
            if (r3 != 0) goto L_0x006f
            com.facetec.sdk.nn r3 = r4.g()
            boolean r3 = r3.a()
            if (r3 != 0) goto L_0x006f
            r3 = 1
            return r3
        L_0x006f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.oy.d(com.facetec.sdk.oo, com.facetec.sdk.on):boolean");
    }
}
