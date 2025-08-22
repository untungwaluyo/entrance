package q8;

import E1.c;
import O2.a;
import java.io.Closeable;
import kotlin.jvm.internal.k;

/* renamed from: q8.L  reason: case insensitive filesystem */
public final class C1628L implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final C1621E f22478a;

    /* renamed from: b  reason: collision with root package name */
    public final C1620D f22479b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22480c;

    /* renamed from: d  reason: collision with root package name */
    public final int f22481d;

    /* renamed from: e  reason: collision with root package name */
    public final C1653s f22482e;

    /* renamed from: f  reason: collision with root package name */
    public final C1654t f22483f;

    /* renamed from: g  reason: collision with root package name */
    public final C1632P f22484g;

    /* renamed from: h  reason: collision with root package name */
    public final C1628L f22485h;

    /* renamed from: i  reason: collision with root package name */
    public final C1628L f22486i;
    public final C1628L j;

    /* renamed from: k  reason: collision with root package name */
    public final long f22487k;

    /* renamed from: l  reason: collision with root package name */
    public final long f22488l;

    /* renamed from: m  reason: collision with root package name */
    public final c f22489m;

    /* renamed from: n  reason: collision with root package name */
    public final C1626J f22490n;

    /* renamed from: o  reason: collision with root package name */
    public C1641g f22491o;

    /* renamed from: p  reason: collision with root package name */
    public final boolean f22492p;

    public C1628L(C1621E e9, C1620D d9, String str, int i6, C1653s sVar, C1654t tVar, C1632P p5, C1628L l5, C1628L l7, C1628L l8, long j5, long j9, c cVar, C1626J j10) {
        int i9 = i6;
        C1626J j11 = j10;
        k.f(e9, "request");
        k.f(d9, "protocol");
        k.f(str, "message");
        k.f(p5, "body");
        k.f(j11, "trailersSource");
        this.f22478a = e9;
        this.f22479b = d9;
        this.f22480c = str;
        this.f22481d = i9;
        this.f22482e = sVar;
        this.f22483f = tVar;
        this.f22484g = p5;
        this.f22485h = l5;
        this.f22486i = l7;
        this.j = l8;
        this.f22487k = j5;
        this.f22488l = j9;
        this.f22489m = cVar;
        this.f22490n = j11;
        boolean z9 = false;
        if (200 <= i9 && i9 < 300) {
            z9 = true;
        }
        this.f22492p = z9;
    }

    public static String c(String str, C1628L l5) {
        l5.getClass();
        k.f(str, "name");
        String a3 = l5.f22483f.a(str);
        if (a3 == null) {
            return null;
        }
        return a3;
    }

    public final C1641g b() {
        C1641g gVar = this.f22491o;
        if (gVar != null) {
            return gVar;
        }
        int i6 = C1641g.f22539n;
        C1641g j5 = a.j(this.f22483f);
        this.f22491o = j5;
        return j5;
    }

    public final void close() {
        this.f22484g.close();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [q8.K, java.lang.Object] */
    public final C1627K e() {
        ? obj = new Object();
        obj.f22467c = -1;
        obj.f22471g = C1632P.EMPTY;
        obj.f22477n = C1626J.f22464a;
        obj.f22465a = this.f22478a;
        obj.f22466b = this.f22479b;
        obj.f22467c = this.f22481d;
        obj.f22468d = this.f22480c;
        obj.f22469e = this.f22482e;
        obj.f22470f = this.f22483f.c();
        obj.f22471g = this.f22484g;
        obj.f22472h = this.f22485h;
        obj.f22473i = this.f22486i;
        obj.j = this.j;
        obj.f22474k = this.f22487k;
        obj.f22475l = this.f22488l;
        obj.f22476m = this.f22489m;
        obj.f22477n = this.f22490n;
        return obj;
    }

    public final String toString() {
        return "Response{protocol=" + this.f22479b + ", code=" + this.f22481d + ", message=" + this.f22480c + ", url=" + this.f22478a.f22450a + '}';
    }
}
