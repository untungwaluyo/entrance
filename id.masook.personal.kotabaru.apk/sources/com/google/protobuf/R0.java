package com.google.protobuf;

public enum R0 implements C0674h0 {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f14444a;

    /* access modifiers changed from: public */
    R0(int i6) {
        this.f14444a = i6;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f14444a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
