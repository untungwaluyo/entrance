package com.facetec.sdk;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public final class ec {

    /* renamed from: c  reason: collision with root package name */
    public static int f11108c;

    /* renamed from: e  reason: collision with root package name */
    public static int f11109e;

    /* renamed from: a  reason: collision with root package name */
    private eq f11110a = eq.f11155b;

    /* renamed from: b  reason: collision with root package name */
    private ff f11111b = ff.f11276a;

    /* renamed from: d  reason: collision with root package name */
    private ee f11112d = ed.f11129a;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11113f = false;

    /* renamed from: g  reason: collision with root package name */
    private final List<ex> f11114g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final Map<Type, ei<?>> f11115h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    private final List<ex> f11116i = new ArrayList();
    private String j = ea.f11059d;

    /* renamed from: k  reason: collision with root package name */
    private boolean f11117k = true;

    /* renamed from: l  reason: collision with root package name */
    private int f11118l = 2;

    /* renamed from: m  reason: collision with root package name */
    private boolean f11119m = false;

    /* renamed from: n  reason: collision with root package name */
    private int f11120n = 2;

    /* renamed from: o  reason: collision with root package name */
    private boolean f11121o = false;

    /* renamed from: p  reason: collision with root package name */
    private er f11122p = ea.f11057a;

    /* renamed from: q  reason: collision with root package name */
    private boolean f11123q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f11124r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f11125s = true;

    /* renamed from: t  reason: collision with root package name */
    private boolean f11126t = false;

    /* renamed from: v  reason: collision with root package name */
    private er f11127v = ea.f11058c;

    /* renamed from: w  reason: collision with root package name */
    private final LinkedList<et> f11128w = new LinkedList<>();

    public static int b() {
        int i6 = f11109e;
        int i9 = i6 % 9379181;
        f11109e = i6 + 1;
        if (i9 != 0) {
            return f11108c;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f11108c = freeMemory;
        return freeMemory;
    }

    public final ec d() {
        this.f11117k = false;
        return this;
    }

    public final ea e() {
        ArrayList arrayList = r1;
        ArrayList arrayList2 = new ArrayList(this.f11114g.size() + this.f11116i.size() + 3);
        arrayList2.addAll(this.f11116i);
        Collections.reverse(arrayList2);
        ArrayList arrayList3 = new ArrayList(this.f11114g);
        Collections.reverse(arrayList3);
        arrayList2.addAll(arrayList3);
        e(this.j, this.f11120n, this.f11118l, arrayList2);
        ff ffVar = this.f11111b;
        ee eeVar = this.f11112d;
        HashMap hashMap = r5;
        HashMap hashMap2 = new HashMap(this.f11115h);
        boolean z9 = this.f11113f;
        boolean z10 = this.f11121o;
        boolean z11 = this.f11123q;
        boolean z12 = this.f11117k;
        boolean z13 = this.f11126t;
        boolean z14 = this.f11124r;
        boolean z15 = this.f11119m;
        boolean z16 = this.f11125s;
        eq eqVar = this.f11110a;
        String str = this.j;
        int i6 = this.f11120n;
        int i9 = this.f11118l;
        ArrayList arrayList4 = r1;
        ff ffVar2 = ffVar;
        ArrayList arrayList5 = new ArrayList(this.f11116i);
        ArrayList arrayList6 = r1;
        ArrayList arrayList7 = new ArrayList(this.f11114g);
        er erVar = this.f11122p;
        er erVar2 = this.f11127v;
        ArrayList arrayList8 = r1;
        ArrayList arrayList9 = new ArrayList(this.f11128w);
        return new ea(ffVar2, eeVar, hashMap, z9, z10, z11, z12, z13, z14, z15, z16, eqVar, str, i6, i9, arrayList4, arrayList6, arrayList, erVar, erVar2, arrayList8);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void e(java.lang.String r4, int r5, int r6, java.util.List<com.facetec.sdk.ex> r7) {
        /*
            boolean r0 = com.facetec.sdk.gl.f11708d
            r1 = 0
            if (r4 == 0) goto L_0x0026
            java.lang.String r2 = r4.trim()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x0026
            com.facetec.sdk.fs$a<java.util.Date> r5 = com.facetec.sdk.fs.a.f11396c
            com.facetec.sdk.ex r5 = r5.e((java.lang.String) r4)
            if (r0 == 0) goto L_0x0024
            com.facetec.sdk.fs$a<? extends java.util.Date> r6 = com.facetec.sdk.gl.f11705a
            com.facetec.sdk.ex r1 = r6.e((java.lang.String) r4)
            com.facetec.sdk.fs$a<? extends java.util.Date> r6 = com.facetec.sdk.gl.f11707c
            com.facetec.sdk.ex r4 = r6.e((java.lang.String) r4)
            goto L_0x0045
        L_0x0024:
            r4 = r1
            goto L_0x0045
        L_0x0026:
            r4 = 2
            if (r5 == r4) goto L_0x0050
            if (r6 == r4) goto L_0x0050
            com.facetec.sdk.fs$a<java.util.Date> r4 = com.facetec.sdk.fs.a.f11396c
            com.facetec.sdk.ex r4 = r4.d(r5, r6)
            if (r0 == 0) goto L_0x0043
            com.facetec.sdk.fs$a<? extends java.util.Date> r1 = com.facetec.sdk.gl.f11705a
            com.facetec.sdk.ex r1 = r1.d(r5, r6)
            com.facetec.sdk.fs$a<? extends java.util.Date> r2 = com.facetec.sdk.gl.f11707c
            com.facetec.sdk.ex r5 = r2.d(r5, r6)
            r3 = r5
            r5 = r4
            r4 = r3
            goto L_0x0045
        L_0x0043:
            r5 = r4
            goto L_0x0024
        L_0x0045:
            r7.add(r5)
            if (r0 == 0) goto L_0x0050
            r7.add(r1)
            r7.add(r4)
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ec.e(java.lang.String, int, int, java.util.List):void");
    }
}
