package com.google.android.gms.internal.measurement;

import I4.w;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.u2  reason: case insensitive filesystem */
public final class C0619u2 extends C0552h {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f13652c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0619u2(String str, int i6) {
        super(str);
        this.f13652c = i6;
    }

    public final C0582n d(w wVar, List list) {
        switch (this.f13652c) {
            case 0:
                return C0582n.f13587f0;
            case 1:
            case 2:
                return this;
            case 3:
                return new C0547g(Double.valueOf(0.0d));
            default:
                return C0582n.f13587f0;
        }
    }
}
