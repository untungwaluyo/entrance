package w8;

import H0.C0010h;
import I8.A;
import I8.B;
import I8.F;
import I8.G;
import V3.b;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import kotlin.jvm.internal.k;
import q8.C1619C;
import q8.C1620D;
import q8.C1621E;
import q8.C1627K;
import q8.C1628L;
import q8.C1654t;
import q8.C1656v;
import r8.C1683e;
import v8.c;
import v8.d;
import v8.e;

public final class g implements d {

    /* renamed from: g  reason: collision with root package name */
    public static final C1654t f23947g = b.I("OkHttp-Response-Body", "Truncated");

    /* renamed from: a  reason: collision with root package name */
    public final C1619C f23948a;

    /* renamed from: b  reason: collision with root package name */
    public final c f23949b;

    /* renamed from: c  reason: collision with root package name */
    public final B f23950c;

    /* renamed from: d  reason: collision with root package name */
    public final A f23951d;

    /* renamed from: e  reason: collision with root package name */
    public int f23952e;

    /* renamed from: f  reason: collision with root package name */
    public final C0010h f23953f;

    static {
        C1654t tVar = C1654t.f22613b;
    }

    public g(C1619C c9, c cVar, B b9, A a3) {
        k.f(b9, "source");
        k.f(a3, "sink");
        this.f23948a = c9;
        this.f23949b = cVar;
        this.f23950c = b9;
        this.f23951d = a3;
        this.f23953f = new C0010h(b9);
    }

    public final void a() {
        this.f23951d.flush();
    }

    public final boolean b() {
        if (this.f23952e == 6) {
            return true;
        }
        return false;
    }

    public final void c() {
        this.f23951d.flush();
    }

    public final void cancel() {
        this.f23949b.cancel();
    }

    public final G d(C1628L l5) {
        G aVar;
        boolean a3 = e.a(l5);
        C1621E e9 = l5.f22478a;
        if (!a3) {
            return j(e9.f22450a, 0);
        }
        if ("chunked".equalsIgnoreCase(C1628L.c("Transfer-Encoding", l5))) {
            C1656v vVar = e9.f22450a;
            if (this.f23952e == 4) {
                this.f23952e = 5;
                aVar = new c(this, vVar);
            } else {
                throw new IllegalStateException(("state: " + this.f23952e).toString());
            }
        } else {
            long f9 = C1683e.f(l5);
            if (f9 != -1) {
                return j(e9.f22450a, f9);
            }
            C1656v vVar2 = e9.f22450a;
            if (this.f23952e == 4) {
                this.f23952e = 5;
                this.f23949b.g();
                k.f(vVar2, "url");
                aVar = new a(this, vVar2);
            } else {
                throw new IllegalStateException(("state: " + this.f23952e).toString());
            }
        }
        return aVar;
    }

    public final c e() {
        return this.f23949b;
    }

    public final long f(C1628L l5) {
        if (!e.a(l5)) {
            return 0;
        }
        if ("chunked".equalsIgnoreCase(C1628L.c("Transfer-Encoding", l5))) {
            return -1;
        }
        return C1683e.f(l5);
    }

    public final C1627K g(boolean z9) {
        C0010h hVar = this.f23953f;
        int i6 = this.f23952e;
        if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3) {
            try {
                String y8 = ((B) hVar.f1666c).y(hVar.f1665b);
                hVar.f1665b -= (long) y8.length();
                E4.b u9 = Q2.e.u(y8);
                int i9 = u9.f1009b;
                C1627K k2 = new C1627K();
                k2.f22466b = (C1620D) u9.f1011d;
                k2.f22467c = i9;
                k2.f22468d = (String) u9.f1010c;
                Y1.e eVar = new Y1.e(2);
                while (true) {
                    String y9 = ((B) hVar.f1666c).y(hVar.f1665b);
                    hVar.f1665b -= (long) y9.length();
                    if (y9.length() == 0) {
                        break;
                    }
                    eVar.b(y9);
                }
                k2.c(eVar.e());
                if (z9 && i9 == 100) {
                    return null;
                }
                if (i9 == 100) {
                    this.f23952e = 3;
                    return k2;
                } else if (102 > i9 || i9 >= 200) {
                    this.f23952e = 4;
                    return k2;
                } else {
                    this.f23952e = 3;
                    return k2;
                }
            } catch (EOFException e9) {
                throw new IOException(A1.c.j("unexpected end of stream on ", this.f23949b.e().f22500a.f22518h.i()), e9);
            }
        } else {
            throw new IllegalStateException(("state: " + this.f23952e).toString());
        }
    }

    public final F h(C1621E e9, long j) {
        if ("chunked".equalsIgnoreCase(e9.a("Transfer-Encoding"))) {
            if (this.f23952e == 1) {
                this.f23952e = 2;
                return new b(this);
            }
            throw new IllegalStateException(("state: " + this.f23952e).toString());
        } else if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        } else if (this.f23952e == 1) {
            this.f23952e = 2;
            return new e(this);
        } else {
            throw new IllegalStateException(("state: " + this.f23952e).toString());
        }
    }

    public final void i(C1621E e9) {
        Proxy.Type type = this.f23949b.e().f22501b.type();
        k.e(type, "type(...)");
        StringBuilder sb = new StringBuilder();
        sb.append(e9.f22451b);
        sb.append(' ');
        C1656v vVar = e9.f22450a;
        if (vVar.f() || type != Proxy.Type.HTTP) {
            String b9 = vVar.b();
            String d9 = vVar.d();
            if (d9 != null) {
                b9 = b9 + '?' + d9;
            }
            sb.append(b9);
        } else {
            sb.append(vVar);
        }
        sb.append(" HTTP/1.1");
        k(e9.f22452c, sb.toString());
    }

    public final d j(C1656v vVar, long j) {
        if (this.f23952e == 4) {
            this.f23952e = 5;
            return new d(this, vVar, j);
        }
        throw new IllegalStateException(("state: " + this.f23952e).toString());
    }

    public final void k(C1654t tVar, String str) {
        k.f(tVar, "headers");
        k.f(str, "requestLine");
        if (this.f23952e == 0) {
            A a3 = this.f23951d;
            a3.f0(str);
            a3.f0("\r\n");
            int size = tVar.size();
            for (int i6 = 0; i6 < size; i6++) {
                a3.f0(tVar.b(i6));
                a3.f0(": ");
                a3.f0(tVar.f(i6));
                a3.f0("\r\n");
            }
            a3.f0("\r\n");
            this.f23952e = 1;
            return;
        }
        throw new IllegalStateException(("state: " + this.f23952e).toString());
    }
}
