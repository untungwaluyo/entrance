package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0674h0;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.q0  reason: case insensitive filesystem */
public enum C0808q0 implements C0674h0 {
    DashPathEffect(0),
    CornerPathEffect(1),
    Path1DPathEffect(2),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f15393a;

    /* access modifiers changed from: public */
    C0808q0(int i6) {
        this.f15393a = i6;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15393a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
