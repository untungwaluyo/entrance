package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0674h0;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.h0  reason: case insensitive filesystem */
public enum C0790h0 implements C0674h0 {
    LayerDrawLooper(0),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f15299a;

    /* access modifiers changed from: public */
    C0790h0(int i6) {
        this.f15299a = i6;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15299a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
