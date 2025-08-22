package com.facetec.sdk;

import com.facetec.sdk.bn;

public final class bp {

    /* renamed from: a  reason: collision with root package name */
    public static int f10192a;

    /* renamed from: e  reason: collision with root package name */
    public static int f10193e;

    /* renamed from: b  reason: collision with root package name */
    bv f10194b = bv.FRONT_AND_BACK;

    /* renamed from: c  reason: collision with root package name */
    boolean f10195c = false;

    /* renamed from: d  reason: collision with root package name */
    bn.c f10196d = bn.c.FRONT;
    private boolean j = true;

    public static bp b(boolean z9, bv bvVar, bn.c cVar) {
        bp bpVar = new bp();
        bpVar.j = false;
        bpVar.f10195c = z9;
        bpVar.f10194b = bvVar;
        bpVar.f10196d = cVar;
        return bpVar;
    }

    public static int d() {
        int i6 = f10193e;
        int i9 = i6 % 6922860;
        f10193e = i6 + 1;
        if (i9 != 0) {
            return f10192a;
        }
        int i10 = (int) Runtime.getRuntime().totalMemory();
        f10192a = i10;
        return i10;
    }
}
