package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0674h0;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.v0  reason: case insensitive filesystem */
public enum C0817v0 implements C0674h0 {
    AddRRectPathVerb(0),
    ClosePathVerb(1),
    ConicPathVerb(2),
    CubicPathVerb(3),
    DonePathVerb(4),
    LinePathVerb(5),
    MovePathVerb(6),
    QuadPathVerb(7),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f15407a;

    /* access modifiers changed from: public */
    C0817v0(int i6) {
        this.f15407a = i6;
    }

    public static C0817v0 a(int i6) {
        switch (i6) {
            case 0:
                return AddRRectPathVerb;
            case 1:
                return ClosePathVerb;
            case 2:
                return ConicPathVerb;
            case 3:
                return CubicPathVerb;
            case 4:
                return DonePathVerb;
            case 5:
                return LinePathVerb;
            case 6:
                return MovePathVerb;
            case 7:
                return QuadPathVerb;
            default:
                return null;
        }
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15407a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
