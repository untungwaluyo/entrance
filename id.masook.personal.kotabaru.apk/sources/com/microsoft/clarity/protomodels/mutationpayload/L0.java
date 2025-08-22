package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0674h0;

public enum L0 implements C0674h0 {
    ImageShader(0),
    LinearGradientShader(1),
    RadialGradientShader(2),
    SweepGradientShader(3),
    LocalMatrixShader(4),
    Color4Shader(5),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f15286a;

    /* access modifiers changed from: public */
    L0(int i6) {
        this.f15286a = i6;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15286a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
