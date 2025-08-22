package com.google.protobuf;

public enum L implements C0674h0 {
    CARDINALITY_UNKNOWN(0),
    CARDINALITY_OPTIONAL(1),
    CARDINALITY_REQUIRED(2),
    CARDINALITY_REPEATED(3),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f14409a;

    /* access modifiers changed from: public */
    L(int i6) {
        this.f14409a = i6;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f14409a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
