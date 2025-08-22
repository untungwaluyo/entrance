package u8;

import I8.A;
import I8.B;
import h0.C1015a;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.k;
import p.h1;
import q8.C1619C;
import q8.C1620D;
import q8.C1633Q;
import q8.C1635a;
import q8.C1647m;
import q8.C1653s;
import r8.C1683e;
import t8.C1744b;
import t8.C1745c;
import v8.c;
import x8.C;
import x8.C1845a;
import x8.C1846b;
import x8.C1847c;
import x8.D;
import x8.h;
import x8.n;
import x8.q;
import x8.y;
import x8.z;

public final class p extends n implements C1647m, c {

    /* renamed from: b  reason: collision with root package name */
    public final C1745c f23561b;

    /* renamed from: c  reason: collision with root package name */
    public final q f23562c;

    /* renamed from: d  reason: collision with root package name */
    public final C1633Q f23563d;

    /* renamed from: e  reason: collision with root package name */
    public final Socket f23564e;

    /* renamed from: f  reason: collision with root package name */
    public final Socket f23565f;

    /* renamed from: g  reason: collision with root package name */
    public final C1653s f23566g;

    /* renamed from: h  reason: collision with root package name */
    public final C1620D f23567h;

    /* renamed from: i  reason: collision with root package name */
    public final B f23568i;
    public final A j;

    /* renamed from: k  reason: collision with root package name */
    public final f f23569k;

    /* renamed from: l  reason: collision with root package name */
    public q f23570l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f23571m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f23572n;

    /* renamed from: o  reason: collision with root package name */
    public int f23573o;

    /* renamed from: p  reason: collision with root package name */
    public int f23574p;

    /* renamed from: q  reason: collision with root package name */
    public int f23575q;

    /* renamed from: r  reason: collision with root package name */
    public int f23576r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f23577s = new ArrayList();

    /* renamed from: t  reason: collision with root package name */
    public long f23578t = Long.MAX_VALUE;

    public p(C1745c cVar, q qVar, C1633Q q5, Socket socket, Socket socket2, C1653s sVar, C1620D d9, B b9, A a3, f fVar) {
        k.f(cVar, "taskRunner");
        k.f(qVar, "connectionPool");
        k.f(q5, "route");
        k.f(socket, "rawSocket");
        k.f(socket2, "socket");
        k.f(d9, "protocol");
        k.f(b9, "source");
        k.f(a3, "sink");
        this.f23561b = cVar;
        this.f23562c = qVar;
        this.f23563d = q5;
        this.f23564e = socket;
        this.f23565f = socket2;
        this.f23566g = sVar;
        this.f23567h = d9;
        this.f23568i = b9;
        this.j = a3;
        this.f23569k = fVar;
    }

    public static void d(C1619C c9, C1633Q q5, IOException iOException) {
        k.f(c9, "client");
        k.f(q5, "failedRoute");
        k.f(iOException, "failure");
        if (q5.f22501b.type() != Proxy.Type.DIRECT) {
            C1635a aVar = q5.f22500a;
            aVar.f22517g.connectFailed(aVar.f22518h.j(), q5.f22501b.address(), iOException);
        }
        C1015a aVar2 = c9.f22440z;
        synchronized (aVar2) {
            ((LinkedHashSet) aVar2.f16829a).add(q5);
        }
    }

    public final void a(o oVar, IOException iOException) {
        boolean z9;
        k.f(oVar, "call");
        synchronized (this) {
            try {
                if (!(iOException instanceof D)) {
                    if (this.f23570l != null) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9 || (iOException instanceof C1845a)) {
                        this.f23571m = true;
                        if (this.f23574p == 0) {
                            if (iOException != null) {
                                d(oVar.f23547a, this.f23563d, iOException);
                            }
                            this.f23573o++;
                        }
                    }
                } else if (((D) iOException).f24202a == C1846b.REFUSED_STREAM) {
                    int i6 = this.f23575q + 1;
                    this.f23575q = i6;
                    if (i6 > 1) {
                        this.f23571m = true;
                        this.f23573o++;
                    }
                } else if (((D) iOException).f24202a != C1846b.CANCEL || !oVar.f23558m) {
                    this.f23571m = true;
                    this.f23573o++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(q qVar, C c9) {
        int i6;
        k.f(qVar, "connection");
        k.f(c9, "settings");
        synchronized (this) {
            try {
                int i9 = this.f23576r;
                if ((c9.f24200a & 8) != 0) {
                    i6 = c9.f24201b[3];
                } else {
                    i6 = Integer.MAX_VALUE;
                }
                this.f23576r = i6;
                if (i6 < i9) {
                    q qVar2 = this.f23562c;
                    C1635a aVar = this.f23563d.f22500a;
                    qVar2.getClass();
                    k.f(aVar, "address");
                    if (qVar2.f23581c.get(aVar) != null) {
                        throw new ClassCastException();
                    }
                } else if (i6 > i9) {
                    q qVar3 = this.f23562c;
                    qVar3.f23582d.d(qVar3.f23583e, 0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(y yVar) {
        yVar.c(C1846b.REFUSED_STREAM, (IOException) null);
    }

    public final void cancel() {
        C1683e.c(this.f23564e);
    }

    public final C1633Q e() {
        return this.f23563d;
    }

    public final void f() {
        synchronized (this) {
            this.f23574p++;
        }
    }

    public final void g() {
        synchronized (this) {
            this.f23571m = true;
        }
        this.f23569k.getClass();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00b0, code lost:
        if (E8.c.c(r1, (java.security.cert.X509Certificate) r11) != false) goto L_0x00b2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h(q8.C1635a r10, java.util.ArrayList r11) {
        /*
            r9 = this;
            java.lang.String r0 = "hostname"
            java.lang.String r1 = "address"
            kotlin.jvm.internal.k.f(r10, r1)
            java.util.TimeZone r1 = r8.C1683e.f22887a
            java.util.ArrayList r1 = r9.f23577s
            int r1 = r1.size()
            int r2 = r9.f23576r
            r3 = 0
            if (r1 >= r2) goto L_0x00e0
            boolean r1 = r9.f23571m
            if (r1 == 0) goto L_0x001a
            goto L_0x00e0
        L_0x001a:
            q8.Q r1 = r9.f23563d
            q8.a r2 = r1.f22500a
            boolean r2 = r2.a(r10)
            if (r2 != 0) goto L_0x0025
            return r3
        L_0x0025:
            q8.v r2 = r10.f22518h
            java.lang.String r4 = r2.f22626d
            q8.a r5 = r1.f22500a
            q8.v r6 = r5.f22518h
            java.lang.String r6 = r6.f22626d
            boolean r4 = kotlin.jvm.internal.k.a(r4, r6)
            r6 = 1
            if (r4 == 0) goto L_0x0037
            return r6
        L_0x0037:
            x8.q r4 = r9.f23570l
            if (r4 != 0) goto L_0x003c
            return r3
        L_0x003c:
            if (r11 == 0) goto L_0x00e0
            boolean r4 = r11.isEmpty()
            if (r4 == 0) goto L_0x0046
            goto L_0x00e0
        L_0x0046:
            java.util.Iterator r11 = r11.iterator()
        L_0x004a:
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto L_0x00e0
            java.lang.Object r4 = r11.next()
            q8.Q r4 = (q8.C1633Q) r4
            java.net.Proxy r7 = r4.f22501b
            java.net.Proxy$Type r7 = r7.type()
            java.net.Proxy$Type r8 = java.net.Proxy.Type.DIRECT
            if (r7 != r8) goto L_0x004a
            java.net.Proxy r7 = r1.f22501b
            java.net.Proxy$Type r7 = r7.type()
            if (r7 != r8) goto L_0x004a
            java.net.InetSocketAddress r4 = r4.f22502c
            java.net.InetSocketAddress r7 = r1.f22502c
            boolean r4 = kotlin.jvm.internal.k.a(r7, r4)
            if (r4 == 0) goto L_0x004a
            E8.c r11 = E8.c.f1038a
            E8.c r1 = r10.f22514d
            if (r1 == r11) goto L_0x0079
            return r3
        L_0x0079:
            java.util.TimeZone r11 = r8.C1683e.f22887a
            q8.v r11 = r5.f22518h
            int r1 = r11.f22627e
            int r4 = r2.f22627e
            if (r4 == r1) goto L_0x0084
            goto L_0x00e0
        L_0x0084:
            java.lang.String r11 = r11.f22626d
            java.lang.String r1 = r2.f22626d
            boolean r11 = kotlin.jvm.internal.k.a(r1, r11)
            q8.s r2 = r9.f23566g
            if (r11 == 0) goto L_0x0091
            goto L_0x00b2
        L_0x0091:
            boolean r11 = r9.f23572n
            if (r11 != 0) goto L_0x00e0
            if (r2 == 0) goto L_0x00e0
            java.util.List r11 = r2.a()
            boolean r4 = r11.isEmpty()
            if (r4 != 0) goto L_0x00e0
            java.lang.Object r11 = r11.get(r3)
            java.lang.String r4 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            kotlin.jvm.internal.k.d(r11, r4)
            java.security.cert.X509Certificate r11 = (java.security.cert.X509Certificate) r11
            boolean r11 = E8.c.c(r1, r11)
            if (r11 == 0) goto L_0x00e0
        L_0x00b2:
            q8.j r10 = r10.f22515e     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
            kotlin.jvm.internal.k.c(r10)     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
            kotlin.jvm.internal.k.c(r2)     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
            java.util.List r11 = r2.a()     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
            kotlin.jvm.internal.k.f(r1, r0)     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
            java.lang.String r0 = "peerCertificates"
            kotlin.jvm.internal.k.f(r11, r0)     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
            java.util.Set r10 = r10.f22553a     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
            java.util.Iterator r10 = r10.iterator()     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
            boolean r11 = r10.hasNext()     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
            if (r11 != 0) goto L_0x00d3
            return r6
        L_0x00d3:
            java.lang.Object r10 = r10.next()     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
            r10.getClass()     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
            java.lang.ClassCastException r10 = new java.lang.ClassCastException     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
            r10.<init>()     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
            throw r10     // Catch:{ SSLPeerUnverifiedException -> 0x00e0 }
        L_0x00e0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: u8.p.h(q8.a, java.util.ArrayList):boolean");
    }

    public final boolean i(boolean z9) {
        long j5;
        int soTimeout;
        TimeZone timeZone = C1683e.f22887a;
        long nanoTime = System.nanoTime();
        if (this.f23564e.isClosed() || this.f23565f.isClosed() || this.f23565f.isInputShutdown() || this.f23565f.isOutputShutdown()) {
            return false;
        }
        q qVar = this.f23570l;
        if (qVar != null) {
            return qVar.e(nanoTime);
        }
        synchronized (this) {
            j5 = nanoTime - this.f23578t;
        }
        if (j5 < 10000000000L || !z9) {
            return true;
        }
        Socket socket = this.f23565f;
        B b9 = this.f23568i;
        k.f(socket, "<this>");
        k.f(b9, "source");
        try {
            soTimeout = socket.getSoTimeout();
            socket.setSoTimeout(1);
            boolean z10 = !b9.b();
            socket.setSoTimeout(soTimeout);
            return z10;
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        } catch (Throwable th) {
            socket.setSoTimeout(soTimeout);
            throw th;
        }
    }

    public final void j() {
        int i6;
        this.f23578t = System.nanoTime();
        C1620D d9 = this.f23567h;
        if (d9 == C1620D.HTTP_2 || d9 == C1620D.H2_PRIOR_KNOWLEDGE) {
            this.f23565f.setSoTimeout(0);
            C1847c cVar = C1847c.f24212a;
            h1 h1Var = new h1(this.f23561b);
            Socket socket = this.f23565f;
            String str = this.f23563d.f22500a.f22518h.f22626d;
            B b9 = this.f23568i;
            A a3 = this.j;
            k.f(socket, "socket");
            k.f(str, "peerName");
            k.f(b9, "source");
            k.f(a3, "sink");
            h1Var.f21812b = socket;
            String str2 = C1683e.f22888b + ' ' + str;
            k.f(str2, "<set-?>");
            h1Var.f21813c = str2;
            h1Var.f21814d = b9;
            h1Var.f21815e = a3;
            h1Var.f21816f = this;
            h1Var.f21817g = cVar;
            q qVar = new q(h1Var);
            this.f23570l = qVar;
            C c9 = q.f24262z;
            if ((c9.f24200a & 8) != 0) {
                i6 = c9.f24201b[3];
            } else {
                i6 = Integer.MAX_VALUE;
            }
            this.f23576r = i6;
            z zVar = qVar.f24284w;
            synchronized (zVar) {
                try {
                    if (!zVar.f24331d) {
                        Logger logger = z.f24327f;
                        if (logger.isLoggable(Level.FINE)) {
                            logger.fine(C1683e.e(">> CONNECTION " + h.f24239a.e(), new Object[0]));
                        }
                        zVar.f24328a.V(h.f24239a);
                        zVar.f24328a.flush();
                    } else {
                        throw new IOException("closed");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            qVar.f24284w.p(qVar.f24278q);
            int a7 = qVar.f24278q.a();
            if (a7 != 65535) {
                qVar.f24284w.r(0, (long) (a7 - 65535));
            }
            C1744b.c(qVar.f24269g.d(), qVar.f24265c, qVar.x);
        }
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        C1633Q q5 = this.f23563d;
        sb.append(q5.f22500a.f22518h.f22626d);
        sb.append(':');
        sb.append(q5.f22500a.f22518h.f22627e);
        sb.append(", proxy=");
        sb.append(q5.f22501b);
        sb.append(" hostAddress=");
        sb.append(q5.f22502c);
        sb.append(" cipherSuite=");
        C1653s sVar = this.f23566g;
        if (sVar == null || (obj = sVar.f22610b) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f23567h);
        sb.append('}');
        return sb.toString();
    }
}
