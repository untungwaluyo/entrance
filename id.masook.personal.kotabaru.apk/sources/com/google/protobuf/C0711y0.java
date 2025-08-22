package com.google.protobuf;

/* renamed from: com.google.protobuf.y0  reason: case insensitive filesystem */
public final class C0711y0 implements E0 {

    /* renamed from: a  reason: collision with root package name */
    public E0[] f14587a;

    public final Y0 a(Class cls) {
        for (E0 e0 : this.f14587a) {
            if (e0.b(cls)) {
                return e0.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public final boolean b(Class cls) {
        for (E0 b9 : this.f14587a) {
            if (b9.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
