package q8;

import E1.c;
import Y1.e;
import kotlin.jvm.internal.k;

/* renamed from: q8.K  reason: case insensitive filesystem */
public final class C1627K {

    /* renamed from: a  reason: collision with root package name */
    public C1621E f22465a;

    /* renamed from: b  reason: collision with root package name */
    public C1620D f22466b;

    /* renamed from: c  reason: collision with root package name */
    public int f22467c = -1;

    /* renamed from: d  reason: collision with root package name */
    public String f22468d;

    /* renamed from: e  reason: collision with root package name */
    public C1653s f22469e;

    /* renamed from: f  reason: collision with root package name */
    public e f22470f = new e(2);

    /* renamed from: g  reason: collision with root package name */
    public C1632P f22471g = C1632P.EMPTY;

    /* renamed from: h  reason: collision with root package name */
    public C1628L f22472h;

    /* renamed from: i  reason: collision with root package name */
    public C1628L f22473i;
    public C1628L j;

    /* renamed from: k  reason: collision with root package name */
    public long f22474k;

    /* renamed from: l  reason: collision with root package name */
    public long f22475l;

    /* renamed from: m  reason: collision with root package name */
    public c f22476m;

    /* renamed from: n  reason: collision with root package name */
    public C1626J f22477n = C1626J.f22464a;

    public static void b(String str, C1628L l5) {
        if (l5 == null) {
            return;
        }
        if (l5.f22485h != null) {
            throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
        } else if (l5.f22486i != null) {
            throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
        } else if (l5.j != null) {
            throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
        }
    }

    public final C1628L a() {
        int i6 = this.f22467c;
        if (i6 >= 0) {
            C1621E e9 = this.f22465a;
            if (e9 != null) {
                C1620D d9 = this.f22466b;
                if (d9 != null) {
                    String str = this.f22468d;
                    if (str != null) {
                        return new C1628L(e9, d9, str, i6, this.f22469e, this.f22470f.e(), this.f22471g, this.f22472h, this.f22473i, this.j, this.f22474k, this.f22475l, this.f22476m, this.f22477n);
                    }
                    throw new IllegalStateException("message == null");
                }
                throw new IllegalStateException("protocol == null");
            }
            throw new IllegalStateException("request == null");
        }
        throw new IllegalStateException(("code < 0: " + this.f22467c).toString());
    }

    public final void c(C1654t tVar) {
        k.f(tVar, "headers");
        this.f22470f = tVar.c();
    }
}
