package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import b3.C0367k1;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.c0  reason: case insensitive filesystem */
public final class C0528c0 extends C0631x implements N {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0367k1 f13498g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0528c0(Y y8, C0367k1 k1Var) {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
        this.f13498g = k1Var;
        Objects.requireNonNull(y8);
    }

    public final void a() {
        this.f13498g.run();
    }

    public final boolean d(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 2) {
            return false;
        }
        a();
        return true;
    }
}
