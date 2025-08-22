package w1;

import p1.h;
import p1.u;
import r1.c;
import r1.t;
import v1.C1783b;
import x1.b;

/* renamed from: w1.p  reason: case insensitive filesystem */
public final class C1824p implements C1810b {

    /* renamed from: a  reason: collision with root package name */
    public final int f23879a;

    /* renamed from: b  reason: collision with root package name */
    public final C1783b f23880b;

    /* renamed from: c  reason: collision with root package name */
    public final C1783b f23881c;

    /* renamed from: d  reason: collision with root package name */
    public final C1783b f23882d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f23883e;

    public C1824p(String str, int i6, C1783b bVar, C1783b bVar2, C1783b bVar3, boolean z9) {
        this.f23879a = i6;
        this.f23880b = bVar;
        this.f23881c = bVar2;
        this.f23882d = bVar3;
        this.f23883e = z9;
    }

    public final c a(u uVar, h hVar, b bVar) {
        return new t(bVar, this);
    }

    public final String toString() {
        return "Trim Path: {start: " + this.f23880b + ", end: " + this.f23881c + ", offset: " + this.f23882d + "}";
    }
}
