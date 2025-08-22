package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0674h0;

public enum C0 implements C0674h0 {
    CubicSampling(0),
    NonCubicSampling(1),
    AnisoSampling(2),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f15273a;

    /* access modifiers changed from: public */
    C0(int i6) {
        this.f15273a = i6;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15273a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
