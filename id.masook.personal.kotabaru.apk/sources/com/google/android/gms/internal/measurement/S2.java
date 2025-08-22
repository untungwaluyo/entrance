package com.google.android.gms.internal.measurement;

public final class S2 extends IllegalArgumentException {
    public S2(int i6, int i9) {
        super(V1.a(i9, i6, (byte) 32, "Unpaired surrogate at index ", " of "));
    }
}
