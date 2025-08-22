package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0674h0;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.i  reason: case insensitive filesystem */
public enum C0791i implements C0674h0 {
    ModeColorFilter(0),
    MatrixColorFilter(1),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f15304a;

    /* access modifiers changed from: public */
    C0791i(int i6) {
        this.f15304a = i6;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15304a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
