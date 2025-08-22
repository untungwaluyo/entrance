package x8;

import I8.l;
import io.sentry.hints.i;
import kotlin.jvm.internal.k;

/* renamed from: x8.d  reason: case insensitive filesystem */
public final class C1848d {

    /* renamed from: d  reason: collision with root package name */
    public static final l f24213d = i.u(":");

    /* renamed from: e  reason: collision with root package name */
    public static final l f24214e = i.u(":status");

    /* renamed from: f  reason: collision with root package name */
    public static final l f24215f = i.u(":method");

    /* renamed from: g  reason: collision with root package name */
    public static final l f24216g = i.u(":path");

    /* renamed from: h  reason: collision with root package name */
    public static final l f24217h = i.u(":scheme");

    /* renamed from: i  reason: collision with root package name */
    public static final l f24218i = i.u(":authority");

    /* renamed from: a  reason: collision with root package name */
    public final l f24219a;

    /* renamed from: b  reason: collision with root package name */
    public final l f24220b;

    /* renamed from: c  reason: collision with root package name */
    public final int f24221c;

    static {
        l lVar = l.f2894d;
    }

    public C1848d(l lVar, l lVar2) {
        k.f(lVar, "name");
        k.f(lVar2, "value");
        this.f24219a = lVar;
        this.f24220b = lVar2;
        this.f24221c = lVar2.d() + lVar.d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1848d)) {
            return false;
        }
        C1848d dVar = (C1848d) obj;
        if (k.a(this.f24219a, dVar.f24219a) && k.a(this.f24220b, dVar.f24220b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f24220b.hashCode() + (this.f24219a.hashCode() * 31);
    }

    public final String toString() {
        return this.f24219a.r() + ": " + this.f24220b.r();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C1848d(String str, String str2) {
        this(i.u(str), i.u(str2));
        l lVar = l.f2894d;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C1848d(l lVar, String str) {
        this(lVar, i.u(str));
        k.f(lVar, "name");
        k.f(str, "value");
        l lVar2 = l.f2894d;
    }
}
