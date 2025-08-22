package R8;

import A1.c;
import D8.a;
import I8.l;
import Y1.e;
import android.support.v4.media.session.h;
import com.facebook.stetho.server.http.HttpHeaders;
import g6.V;
import io.sentry.C1219j1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.k;
import q8.C1617A;
import q8.C1619C;
import q8.C1621E;
import q8.C1624H;
import q8.C1625I;
import q8.C1627K;
import q8.C1628L;
import q8.C1632P;
import q8.C1642h;
import q8.C1652r;
import q8.C1655u;
import q8.C1656v;
import q8.C1659y;
import r8.C1681c;
import r8.C1683e;
import u8.o;

/* renamed from: R8.x  reason: case insensitive filesystem */
public final class C0187x implements C0168d {

    /* renamed from: a  reason: collision with root package name */
    public final O f5213a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f5214b;

    /* renamed from: c  reason: collision with root package name */
    public final Object[] f5215c;

    /* renamed from: d  reason: collision with root package name */
    public final C1642h f5216d;

    /* renamed from: e  reason: collision with root package name */
    public final C0175k f5217e;

    /* renamed from: f  reason: collision with root package name */
    public volatile boolean f5218f;

    /* renamed from: g  reason: collision with root package name */
    public o f5219g;

    /* renamed from: h  reason: collision with root package name */
    public Throwable f5220h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5221i;

    public C0187x(O o5, Object obj, Object[] objArr, C1642h hVar, C0175k kVar) {
        this.f5213a = o5;
        this.f5214b = obj;
        this.f5215c = objArr;
        this.f5216d = hVar;
        this.f5217e = kVar;
    }

    public final o a() {
        C1656v vVar;
        O o5 = this.f5213a;
        Object[] objArr = this.f5215c;
        int length = objArr.length;
        X[] xArr = o5.j;
        if (length == xArr.length) {
            M m4 = new M(o5.f5156c, o5.f5155b, o5.f5157d, o5.f5158e, o5.f5159f, o5.f5160g, o5.f5161h, o5.f5162i);
            if (o5.f5163k) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i6 = 0; i6 < length; i6++) {
                arrayList.add(objArr[i6]);
                xArr[i6].a(m4, objArr[i6]);
            }
            C1655u uVar = m4.f5124d;
            if (uVar != null) {
                vVar = uVar.a();
            } else {
                String str = m4.f5123c;
                C1656v vVar2 = m4.f5122b;
                vVar2.getClass();
                k.f(str, "link");
                C1655u h5 = vVar2.h(str);
                if (h5 != null) {
                    vVar = h5.a();
                } else {
                    vVar = null;
                }
                if (vVar == null) {
                    throw new IllegalArgumentException("Malformed URL. Base: " + vVar2 + ", Relative: " + m4.f5123c);
                }
            }
            L l5 = m4.f5130k;
            if (l5 == null) {
                C1219j1 j1Var = m4.j;
                if (j1Var != null) {
                    l5 = new C1652r((ArrayList) j1Var.f19015b, (ArrayList) j1Var.f19016c);
                } else {
                    V v9 = m4.f5129i;
                    if (v9 != null) {
                        ArrayList arrayList2 = (ArrayList) v9.f16484d;
                        if (!arrayList2.isEmpty()) {
                            l5 = new C1617A((l) v9.f16482b, (C1659y) v9.f16483c, C1683e.k(arrayList2));
                        } else {
                            throw new IllegalStateException("Multipart body must have at least one part.");
                        }
                    } else if (m4.f5128h) {
                        int i9 = C1625I.f22463a;
                        long j = (long) 0;
                        C1681c.a(j, j, j);
                        l5 = new C1624H((C1659y) null, 0, new byte[0]);
                    }
                }
            }
            C1659y yVar = m4.f5127g;
            e eVar = m4.f5126f;
            if (yVar != null) {
                if (l5 != null) {
                    l5 = new L(l5, yVar);
                } else {
                    eVar.a(HttpHeaders.CONTENT_TYPE, yVar.f22634a);
                }
            }
            a aVar = m4.f5125e;
            aVar.getClass();
            aVar.f671c = vVar;
            aVar.f672d = eVar.e().c();
            aVar.p(m4.f5121a, l5);
            aVar.z(new C0181q(this.f5214b, o5.f5154a, arrayList), C0181q.class);
            C1621E e9 = new C1621E(aVar);
            C1619C c9 = (C1619C) this.f5216d;
            c9.getClass();
            return new o(c9, e9);
        }
        throw new IllegalArgumentException(c.l(h.r(length, "Argument count (", ") doesn't match expected count ("), xArr.length, ")"));
    }

    public final o b() {
        o oVar = this.f5219g;
        if (oVar != null) {
            return oVar;
        }
        Throwable th = this.f5220h;
        if (th == null) {
            try {
                o a3 = a();
                this.f5219g = a3;
                return a3;
            } catch (IOException | Error | RuntimeException e9) {
                X.s(e9);
                this.f5220h = e9;
                throw e9;
            }
        } else if (th instanceof IOException) {
            throw ((IOException) th);
        } else if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        } else {
            throw ((Error) th);
        }
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [I8.i, java.lang.Object, I8.k] */
    public final P c(C1628L l5) {
        C1627K e9 = l5.e();
        C1632P p5 = l5.f22484g;
        e9.f22471g = new C0186w(p5.contentType(), p5.contentLength());
        C1628L a3 = e9.a();
        boolean z9 = a3.f22492p;
        int i6 = a3.f22481d;
        if (i6 < 200 || i6 >= 300) {
            try {
                ? obj = new Object();
                p5.source().R(obj);
                C1632P create = C1632P.create(p5.contentType(), p5.contentLength(), (I8.k) obj);
                Objects.requireNonNull(create, "body == null");
                if (!z9) {
                    return new P(a3, (Object) null, create);
                }
                throw new IllegalArgumentException("rawResponse should not be successful response");
            } finally {
                p5.close();
            }
        } else if (i6 == 204 || i6 == 205) {
            p5.close();
            if (z9) {
                return new P(a3, (Object) null, (C1632P) null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } else {
            C0185v vVar = new C0185v(p5);
            try {
                Object k2 = this.f5217e.k(vVar);
                if (z9) {
                    return new P(a3, k2, (C1632P) null);
                }
                throw new IllegalArgumentException("rawResponse must be successful response");
            } catch (RuntimeException e10) {
                IOException iOException = vVar.f5210c;
                if (iOException == null) {
                    throw e10;
                }
                throw iOException;
            }
        }
    }

    public final void cancel() {
        o oVar;
        this.f5218f = true;
        synchronized (this) {
            oVar = this.f5219g;
        }
        if (oVar != null) {
            oVar.cancel();
        }
    }

    public final Object clone() {
        return new C0187x(this.f5213a, this.f5214b, this.f5215c, this.f5216d, this.f5217e);
    }

    public final void n0(C0171g gVar) {
        o oVar;
        Throwable th;
        synchronized (this) {
            try {
                if (!this.f5221i) {
                    this.f5221i = true;
                    oVar = this.f5219g;
                    th = this.f5220h;
                    if (oVar == null && th == null) {
                        o a3 = a();
                        this.f5219g = a3;
                        oVar = a3;
                    }
                } else {
                    throw new IllegalStateException("Already executed.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (th != null) {
            gVar.t(this, th);
            return;
        }
        if (this.f5218f) {
            oVar.cancel();
        }
        oVar.c(new K5.h((C0168d) this, gVar, 22));
    }

    public final C0168d r() {
        return new C0187x(this.f5213a, this.f5214b, this.f5215c, this.f5216d, this.f5217e);
    }

    public final boolean u() {
        boolean z9 = true;
        if (this.f5218f) {
            return true;
        }
        synchronized (this) {
            o oVar = this.f5219g;
            if (oVar == null || !oVar.f23558m) {
                z9 = false;
            }
        }
        return z9;
    }

    public final synchronized C1621E x() {
        try {
        } catch (IOException e9) {
            throw new RuntimeException("Unable to create request.", e9);
        }
        return b().f23548b;
    }
}
