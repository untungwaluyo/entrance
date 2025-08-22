package com.google.protobuf;

public enum J1 {
    STRING(K1.STRING, 2),
    GROUP(r14, 3),
    MESSAGE(r14, 2),
    ENUM(K1.ENUM, 0);
    

    /* renamed from: a  reason: collision with root package name */
    public final K1 f14388a;

    /* renamed from: b  reason: collision with root package name */
    public final int f14389b;

    /* access modifiers changed from: public */
    J1(K1 k12, int i6) {
        this.f14388a = k12;
        this.f14389b = i6;
    }

    public boolean a() {
        return !(this instanceof F1);
    }
}
