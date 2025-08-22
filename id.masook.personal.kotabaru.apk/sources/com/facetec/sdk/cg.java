package com.facetec.sdk;

import java.lang.reflect.Type;
import java.util.ArrayList;

public final class cg extends ey implements gw {

    /* renamed from: b  reason: collision with root package name */
    private go f10468b;

    /* renamed from: d  reason: collision with root package name */
    private gt f10469d;

    /* renamed from: e  reason: collision with root package name */
    private ea f10470e;

    public cg(ea eaVar, gt gtVar, go goVar) {
        this.f10470e = eaVar;
        this.f10469d = gtVar;
        this.f10468b = goVar;
    }

    public final void b(gr grVar, Object obj) {
        if (obj == null) {
            grVar.f();
            return;
        }
        C0489m mVar = (C0489m) obj;
        ea eaVar = this.f10470e;
        go goVar = this.f10468b;
        grVar.d();
        if (mVar != mVar.f11966d) {
            goVar.b(grVar, 2);
            grVar.b(mVar.f11966d);
        }
        if (mVar != mVar.f11964b) {
            goVar.b(grVar, 1);
            C0501s sVar = mVar.f11964b;
            Class<C0501s> cls = C0501s.class;
            Type b9 = gp.b(cls, sVar);
            ey<?> d9 = eaVar.d(gj.d(b9));
            if (cls != b9 && !gp.d(d9)) {
                ey<?> c9 = eaVar.c(cls);
                if (gp.d(c9)) {
                    d9 = c9;
                }
            }
            d9.b(grVar, sVar);
        }
        if (mVar != mVar.f11963a) {
            goVar.b(grVar, 7);
            C0487l lVar = new C0487l();
            ArrayList<String> arrayList = mVar.f11963a;
            Type a3 = lVar.a();
            Type b10 = gp.b(a3, arrayList);
            ey<?> d10 = eaVar.d(gj.d(b10));
            if (a3 != b10 && !gp.d(d10)) {
                ey<?> d11 = eaVar.d(lVar);
                if (gp.d(d11)) {
                    d10 = d11;
                }
            }
            d10.b(grVar, arrayList);
        }
        if (mVar != mVar.f11967e) {
            goVar.b(grVar, 8);
            grVar.b(mVar.f11967e);
        }
        if (mVar != mVar.f11965c) {
            goVar.b(grVar, 4);
            grVar.b(mVar.f11965c);
        }
        if (mVar != mVar.f11970h) {
            goVar.b(grVar, 10);
            grVar.b(mVar.f11970h);
        }
        if (mVar != mVar.f11969g) {
            goVar.b(grVar, 5);
            grVar.b(mVar.f11969g);
        }
        if (mVar != mVar.j) {
            goVar.b(grVar, 6);
            grVar.b(mVar.j);
        }
        goVar.b(grVar, 12);
        grVar.d(mVar.f11971i);
        goVar.b(grVar, 11);
        grVar.b((Number) Integer.valueOf(mVar.f11968f));
        grVar.b();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0051, code lost:
        r8.m();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(com.facetec.sdk.gm r8) {
        /*
            r7 = this;
            com.facetec.sdk.gi r0 = r8.h()
            com.facetec.sdk.gi r1 = com.facetec.sdk.gi.NULL
            r2 = 0
            if (r0 != r1) goto L_0x000d
            r8.n()
            return r2
        L_0x000d:
            com.facetec.sdk.m r0 = new com.facetec.sdk.m
            r0.<init>()
            com.facetec.sdk.ea r1 = r7.f10470e
            com.facetec.sdk.gt r3 = r7.f10469d
            r8.c()
        L_0x0019:
            boolean r4 = r8.d()
            if (r4 == 0) goto L_0x0140
            int r4 = r3.a(r8)
            com.facetec.sdk.gi r5 = r8.h()
            com.facetec.sdk.gi r6 = com.facetec.sdk.gi.NULL
            if (r5 == r6) goto L_0x002d
            r5 = 1
            goto L_0x002e
        L_0x002d:
            r5 = 0
        L_0x002e:
            switch(r4) {
                case 0: goto L_0x012f;
                case 1: goto L_0x0110;
                case 2: goto L_0x00f1;
                case 3: goto L_0x0031;
                case 4: goto L_0x00d2;
                case 5: goto L_0x0031;
                case 6: goto L_0x00bc;
                case 7: goto L_0x00a7;
                case 8: goto L_0x008f;
                case 9: goto L_0x0072;
                case 10: goto L_0x0031;
                case 11: goto L_0x0055;
                case 12: goto L_0x0035;
                default: goto L_0x0031;
            }
        L_0x0031:
            r8.n()
            goto L_0x0019
        L_0x0035:
            if (r5 == 0) goto L_0x004f
            com.facetec.sdk.gi r4 = r8.h()
            com.facetec.sdk.gi r5 = com.facetec.sdk.gi.BOOLEAN
            if (r4 == r5) goto L_0x0046
            java.lang.String r4 = r8.f()
        L_0x0043:
            r0.f11965c = r4
            goto L_0x0019
        L_0x0046:
            boolean r4 = r8.g()
            java.lang.String r4 = java.lang.Boolean.toString(r4)
            goto L_0x0043
        L_0x004f:
            r0.f11965c = r2
        L_0x0051:
            r8.m()
            goto L_0x0019
        L_0x0055:
            if (r5 == 0) goto L_0x006f
            com.facetec.sdk.gi r4 = r8.h()
            com.facetec.sdk.gi r5 = com.facetec.sdk.gi.BOOLEAN
            if (r4 == r5) goto L_0x0066
            java.lang.String r4 = r8.f()
        L_0x0063:
            r0.f11969g = r4
            goto L_0x0019
        L_0x0066:
            boolean r4 = r8.g()
            java.lang.String r4 = java.lang.Boolean.toString(r4)
            goto L_0x0063
        L_0x006f:
            r0.f11969g = r2
            goto L_0x0051
        L_0x0072:
            if (r5 == 0) goto L_0x008c
            com.facetec.sdk.gi r4 = r8.h()
            com.facetec.sdk.gi r5 = com.facetec.sdk.gi.BOOLEAN
            if (r4 == r5) goto L_0x0083
            java.lang.String r4 = r8.f()
        L_0x0080:
            r0.j = r4
            goto L_0x0019
        L_0x0083:
            boolean r4 = r8.g()
            java.lang.String r4 = java.lang.Boolean.toString(r4)
            goto L_0x0080
        L_0x008c:
            r0.j = r2
            goto L_0x0051
        L_0x008f:
            if (r5 == 0) goto L_0x00a4
            com.facetec.sdk.l r4 = new com.facetec.sdk.l
            r4.<init>()
            com.facetec.sdk.ey r4 = r1.d(r4)
            java.lang.Object r4 = r4.b(r8)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            r0.f11963a = r4
            goto L_0x0019
        L_0x00a4:
            r0.f11963a = r2
            goto L_0x0051
        L_0x00a7:
            if (r5 == 0) goto L_0x00b9
            java.lang.Class<com.facetec.sdk.s> r4 = com.facetec.sdk.C0501s.class
            com.facetec.sdk.ey r4 = r1.c(r4)
            java.lang.Object r4 = r4.b(r8)
            com.facetec.sdk.s r4 = (com.facetec.sdk.C0501s) r4
            r0.f11964b = r4
            goto L_0x0019
        L_0x00b9:
            r0.f11964b = r2
            goto L_0x0051
        L_0x00bc:
            if (r5 == 0) goto L_0x0051
            java.lang.Class<java.lang.Boolean> r4 = java.lang.Boolean.class
            com.facetec.sdk.ey r4 = r1.c(r4)
            java.lang.Object r4 = r4.b(r8)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            r0.f11971i = r4
            goto L_0x0019
        L_0x00d2:
            if (r5 == 0) goto L_0x00ed
            com.facetec.sdk.gi r4 = r8.h()
            com.facetec.sdk.gi r5 = com.facetec.sdk.gi.BOOLEAN
            if (r4 == r5) goto L_0x00e4
            java.lang.String r4 = r8.f()
        L_0x00e0:
            r0.f11967e = r4
            goto L_0x0019
        L_0x00e4:
            boolean r4 = r8.g()
            java.lang.String r4 = java.lang.Boolean.toString(r4)
            goto L_0x00e0
        L_0x00ed:
            r0.f11967e = r2
            goto L_0x0051
        L_0x00f1:
            if (r5 == 0) goto L_0x010c
            com.facetec.sdk.gi r4 = r8.h()
            com.facetec.sdk.gi r5 = com.facetec.sdk.gi.BOOLEAN
            if (r4 == r5) goto L_0x0103
            java.lang.String r4 = r8.f()
        L_0x00ff:
            r0.f11970h = r4
            goto L_0x0019
        L_0x0103:
            boolean r4 = r8.g()
            java.lang.String r4 = java.lang.Boolean.toString(r4)
            goto L_0x00ff
        L_0x010c:
            r0.f11970h = r2
            goto L_0x0051
        L_0x0110:
            if (r5 == 0) goto L_0x012b
            com.facetec.sdk.gi r4 = r8.h()
            com.facetec.sdk.gi r5 = com.facetec.sdk.gi.BOOLEAN
            if (r4 == r5) goto L_0x0122
            java.lang.String r4 = r8.f()
        L_0x011e:
            r0.f11966d = r4
            goto L_0x0019
        L_0x0122:
            boolean r4 = r8.g()
            java.lang.String r4 = java.lang.Boolean.toString(r4)
            goto L_0x011e
        L_0x012b:
            r0.f11966d = r2
            goto L_0x0051
        L_0x012f:
            if (r5 == 0) goto L_0x0051
            int r4 = r8.k()     // Catch:{ NumberFormatException -> 0x0139 }
            r0.f11968f = r4     // Catch:{ NumberFormatException -> 0x0139 }
            goto L_0x0019
        L_0x0139:
            r8 = move-exception
            com.facetec.sdk.ep r0 = new com.facetec.sdk.ep
            r0.<init>((java.lang.Throwable) r8)
            throw r0
        L_0x0140:
            r8.b()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cg.b(com.facetec.sdk.gm):java.lang.Object");
    }
}
