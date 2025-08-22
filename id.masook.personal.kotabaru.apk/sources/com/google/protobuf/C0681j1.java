package com.google.protobuf;

/* renamed from: com.google.protobuf.j1  reason: case insensitive filesystem */
public enum C0681j1 implements C0674h0 {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    SYNTAX_EDITIONS(2),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f14509a;

    /* access modifiers changed from: public */
    C0681j1(int i6) {
        this.f14509a = i6;
    }

    public static C0681j1 a(int i6) {
        if (i6 == 0) {
            return SYNTAX_PROTO2;
        }
        if (i6 == 1) {
            return SYNTAX_PROTO3;
        }
        if (i6 != 2) {
            return null;
        }
        return SYNTAX_EDITIONS;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f14509a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
