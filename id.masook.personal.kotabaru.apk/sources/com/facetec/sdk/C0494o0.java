package com.facetec.sdk;

import com.facetec.sdk.bf;

/* renamed from: com.facetec.sdk.o0  reason: case insensitive filesystem */
public final /* synthetic */ class C0494o0 implements bf.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12115a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bf f12116b;

    public /* synthetic */ C0494o0(bf bfVar, int i6) {
        this.f12115a = i6;
        this.f12116b = bfVar;
    }

    public final byte[] getIdScanBytes(String str) {
        switch (this.f12115a) {
            case 0:
                return this.f12116b.j(str);
            default:
                return this.f12116b.h(str);
        }
    }
}
