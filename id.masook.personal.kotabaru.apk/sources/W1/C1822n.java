package w1;

import p1.h;
import p1.u;
import r1.c;
import r1.r;
import v1.C1782a;
import x1.b;

/* renamed from: w1.n  reason: case insensitive filesystem */
public final class C1822n implements C1810b {

    /* renamed from: a  reason: collision with root package name */
    public final String f23866a;

    /* renamed from: b  reason: collision with root package name */
    public final int f23867b;

    /* renamed from: c  reason: collision with root package name */
    public final C1782a f23868c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f23869d;

    public C1822n(String str, int i6, C1782a aVar, boolean z9) {
        this.f23866a = str;
        this.f23867b = i6;
        this.f23868c = aVar;
        this.f23869d = z9;
    }

    public final c a(u uVar, h hVar, b bVar) {
        return new r(uVar, bVar, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.f23866a);
        sb.append(", index=");
        return android.support.v4.media.session.h.o(sb, this.f23867b, '}');
    }
}
