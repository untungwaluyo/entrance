package com.google.protobuf;

public final class Z extends E {

    /* renamed from: a  reason: collision with root package name */
    public final G0 f14464a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f14465b;

    /* renamed from: c  reason: collision with root package name */
    public final G0 f14466c;

    /* renamed from: d  reason: collision with root package name */
    public final Y f14467d;

    public Z(G0 g0, Object obj, G0 g02, Y y8) {
        if (g0 != null) {
            if (y8.f14457b == J1.MESSAGE && g02 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f14464a = g0;
            this.f14465b = obj;
            this.f14466c = g02;
            this.f14467d = y8;
            return;
        }
        throw new IllegalArgumentException("Null containingTypeDefaultInstance");
    }

    public final Object a(Object obj) {
        if (this.f14467d.f14457b.f14388a != K1.ENUM) {
            return obj;
        }
        ((Integer) obj).intValue();
        throw null;
    }

    public final Object b(Object obj) {
        if (this.f14467d.f14457b.f14388a == K1.ENUM) {
            return Integer.valueOf(((C0674h0) obj).getNumber());
        }
        return obj;
    }
}
