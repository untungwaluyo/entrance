package com.facetec.sdk;

public final class pt {

    /* renamed from: a  reason: collision with root package name */
    public static final qz f12575a = qz.b(":status");

    /* renamed from: b  reason: collision with root package name */
    public static final qz f12576b = qz.b(":method");

    /* renamed from: c  reason: collision with root package name */
    public static final qz f12577c = qz.b(":path");

    /* renamed from: d  reason: collision with root package name */
    public static final qz f12578d = qz.b(":scheme");

    /* renamed from: e  reason: collision with root package name */
    public static final qz f12579e = qz.b(":");
    public static final qz j = qz.b(":authority");

    /* renamed from: g  reason: collision with root package name */
    final int f12580g;

    /* renamed from: h  reason: collision with root package name */
    public final qz f12581h;

    /* renamed from: i  reason: collision with root package name */
    public final qz f12582i;

    public interface a {
    }

    public pt(String str, String str2) {
        this(qz.b(str), qz.b(str2));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pt) {
            pt ptVar = (pt) obj;
            if (!this.f12582i.equals(ptVar.f12582i) || !this.f12581h.equals(ptVar.f12581h)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f12581h.hashCode() + ((this.f12582i.hashCode() + 527) * 31);
    }

    public final String toString() {
        return or.b("%s: %s", this.f12582i.b(), this.f12581h.b());
    }

    public pt(qz qzVar, String str) {
        this(qzVar, qz.b(str));
    }

    public pt(qz qzVar, qz qzVar2) {
        this.f12582i = qzVar;
        this.f12581h = qzVar2;
        this.f12580g = qzVar2.i() + qzVar.i() + 32;
    }
}
