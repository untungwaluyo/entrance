package u8;

import A8.h;
import I7.n;
import I8.A;
import I8.B;
import I8.l;
import K7.a;
import com.bumptech.glide.d;
import d8.m;
import io.sentry.hints.i;
import java.io.IOException;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import q8.C1619C;
import q8.C1620D;
import q8.C1621E;
import q8.C1627K;
import q8.C1628L;
import q8.C1633Q;
import q8.C1635a;
import q8.C1644j;
import q8.C1646l;
import q8.C1649o;
import q8.C1651q;
import q8.C1653s;
import q8.C1656v;
import r8.C1681c;
import r8.C1683e;
import t8.C1745c;
import v8.c;
import w8.g;

public final class e implements u, c {

    /* renamed from: a  reason: collision with root package name */
    public final C1745c f23505a;

    /* renamed from: b  reason: collision with root package name */
    public final q f23506b;

    /* renamed from: c  reason: collision with root package name */
    public final int f23507c;

    /* renamed from: d  reason: collision with root package name */
    public final int f23508d;

    /* renamed from: e  reason: collision with root package name */
    public final int f23509e;

    /* renamed from: f  reason: collision with root package name */
    public final int f23510f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f23511g;

    /* renamed from: h  reason: collision with root package name */
    public final C1780a f23512h;

    /* renamed from: i  reason: collision with root package name */
    public final r f23513i;
    public final C1633Q j;

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f23514k;

    /* renamed from: l  reason: collision with root package name */
    public final int f23515l;

    /* renamed from: m  reason: collision with root package name */
    public final C1621E f23516m;

    /* renamed from: n  reason: collision with root package name */
    public final int f23517n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f23518o;

    /* renamed from: p  reason: collision with root package name */
    public volatile boolean f23519p;

    /* renamed from: q  reason: collision with root package name */
    public Socket f23520q;

    /* renamed from: r  reason: collision with root package name */
    public Socket f23521r;

    /* renamed from: s  reason: collision with root package name */
    public C1653s f23522s;

    /* renamed from: t  reason: collision with root package name */
    public C1620D f23523t;

    /* renamed from: u  reason: collision with root package name */
    public B f23524u;

    /* renamed from: v  reason: collision with root package name */
    public A f23525v;

    /* renamed from: w  reason: collision with root package name */
    public p f23526w;

    public e(C1745c cVar, q qVar, int i6, int i9, int i10, int i11, boolean z9, C1780a aVar, r rVar, C1633Q q5, ArrayList arrayList, int i12, C1621E e9, int i13, boolean z10) {
        r rVar2 = rVar;
        C1633Q q9 = q5;
        k.f(cVar, "taskRunner");
        k.f(qVar, "connectionPool");
        k.f(aVar, "user");
        k.f(rVar2, "routePlanner");
        k.f(q9, "route");
        this.f23505a = cVar;
        this.f23506b = qVar;
        this.f23507c = i6;
        this.f23508d = i9;
        this.f23509e = i10;
        this.f23510f = i11;
        this.f23511g = z9;
        this.f23512h = aVar;
        this.f23513i = rVar2;
        this.j = q9;
        this.f23514k = arrayList;
        this.f23515l = i12;
        this.f23516m = e9;
        this.f23517n = i13;
        this.f23518o = z10;
    }

    public final void a(o oVar, IOException iOException) {
        k.f(oVar, "call");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0165, code lost:
        if ((r0 instanceof javax.net.ssl.SSLPeerUnverifiedException) != false) goto L_0x0167;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x016a, code lost:
        if ((r0 instanceof javax.net.ssl.SSLException) != false) goto L_0x016c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0178, code lost:
        r0 = r1.f23521r;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x017a, code lost:
        if (r0 != null) goto L_0x017c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x017c, code lost:
        r8.C1683e.c(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x017f, code lost:
        r8.C1683e.c(r20);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0188, code lost:
        r2 = r1.f23521r;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x018a, code lost:
        if (r2 != null) goto L_0x018c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x018c, code lost:
        r8.C1683e.c(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x018f, code lost:
        r8.C1683e.c(r20);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002d, code lost:
        r20 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0044, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x012d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x012e, code lost:
        r20 = r13;
        r13 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0140, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0141, code lost:
        r20 = r13;
        r13 = null;
        r12 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x014e, code lost:
        if ((r0 instanceof java.net.ProtocolException) != false) goto L_0x0150;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0153, code lost:
        if ((r0 instanceof java.io.InterruptedIOException) != false) goto L_0x0155;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0158, code lost:
        if ((r0 instanceof javax.net.ssl.SSLHandshakeException) == false) goto L_0x0163;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0188  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0044 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:21:0x0048] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x014c A[Catch:{ all -> 0x0126 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final u8.t b() {
        /*
            r21 = this;
            r1 = r21
            java.net.Socket r13 = r1.f23520q
            if (r13 == 0) goto L_0x019b
            boolean r0 = r21.d()
            if (r0 != 0) goto L_0x0193
            q8.Q r14 = r1.j
            q8.a r0 = r14.f22500a
            q8.a r2 = r14.f22500a
            java.util.List r0 = r0.j
            u8.a r15 = r1.f23512h
            r15.b(r1)
            r12 = 0
            r16 = 0
            q8.E r3 = r1.f23516m     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            if (r3 == 0) goto L_0x0048
            u8.t r3 = r21.j()     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            u8.u r4 = r3.f23601b     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            if (r4 != 0) goto L_0x0036
            java.lang.Throwable r4 = r3.f23602c     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            if (r4 == 0) goto L_0x0048
            goto L_0x0036
        L_0x002d:
            r20 = r13
            goto L_0x0183
        L_0x0031:
            r20 = r13
            r13 = r12
            goto L_0x0145
        L_0x0036:
            r15.n(r1)
            java.net.Socket r0 = r1.f23521r
            if (r0 == 0) goto L_0x0040
            r8.C1683e.c(r0)
        L_0x0040:
            r8.C1683e.c(r13)
            return r3
        L_0x0044:
            r0 = move-exception
            goto L_0x002d
        L_0x0046:
            r0 = move-exception
            goto L_0x0031
        L_0x0048:
            javax.net.ssl.SSLSocketFactory r3 = r2.f22513c     // Catch:{ IOException -> 0x0140, all -> 0x0044 }
            r11 = 1
            java.lang.String r4 = "sink"
            java.lang.String r5 = "source"
            if (r3 == 0) goto L_0x00b9
            I8.B r3 = r1.f23524u     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            if (r3 == 0) goto L_0x00b5
            I8.i r3 = r3.f2851b     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            boolean r3 = r3.p()     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            if (r3 == 0) goto L_0x00ad
            I8.A r3 = r1.f23525v     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            if (r3 == 0) goto L_0x00a9
            I8.i r3 = r3.f2848b     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            boolean r3 = r3.p()     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            if (r3 == 0) goto L_0x00ad
            u8.o r3 = r15.f23497a     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            r3.getClass()     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            javax.net.ssl.SSLSocketFactory r3 = r2.f22513c     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            q8.v r2 = r2.f22518h     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            java.lang.String r6 = r2.f22626d     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            int r2 = r2.f22627e     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            java.net.Socket r2 = r3.createSocket(r13, r6, r2, r11)     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            java.lang.String r3 = "null cannot be cast to non-null type javax.net.ssl.SSLSocket"
            kotlin.jvm.internal.k.d(r2, r3)     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            javax.net.ssl.SSLSocket r2 = (javax.net.ssl.SSLSocket) r2     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            u8.e r3 = r1.l(r0, r2)     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            int r6 = r3.f23517n     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            java.lang.Object r6 = r0.get(r6)     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            q8.o r6 = (q8.C1649o) r6     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            u8.e r7 = r3.k(r0, r2)     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            boolean r0 = r3.f23518o     // Catch:{ IOException -> 0x00a7, all -> 0x0044 }
            r6.a(r2, r0)     // Catch:{ IOException -> 0x00a7, all -> 0x0044 }
            r1.i(r2, r6)     // Catch:{ IOException -> 0x00a7, all -> 0x0044 }
            u8.o r0 = r15.f23497a     // Catch:{ IOException -> 0x00a7, all -> 0x0044 }
            r0.getClass()     // Catch:{ IOException -> 0x00a7, all -> 0x0044 }
            r17 = r7
            goto L_0x00cc
        L_0x00a1:
            r20 = r13
            r13 = r12
            r12 = r7
            goto L_0x0145
        L_0x00a7:
            r0 = move-exception
            goto L_0x00a1
        L_0x00a9:
            kotlin.jvm.internal.k.m(r4)     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            throw r12     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
        L_0x00ad:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            java.lang.String r2 = "TLS tunnel buffered too many bytes!"
            r0.<init>(r2)     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            throw r0     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
        L_0x00b5:
            kotlin.jvm.internal.k.m(r5)     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            throw r12     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
        L_0x00b9:
            r1.f23521r = r13     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            java.util.List r0 = r2.f22519i     // Catch:{ IOException -> 0x0140, all -> 0x0044 }
            q8.D r2 = q8.C1620D.H2_PRIOR_KNOWLEDGE     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            boolean r0 = r0.contains(r2)     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            if (r0 == 0) goto L_0x00c6
            goto L_0x00c8
        L_0x00c6:
            q8.D r2 = q8.C1620D.HTTP_1_1     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
        L_0x00c8:
            r1.f23523t = r2     // Catch:{ IOException -> 0x0046, all -> 0x0044 }
            r17 = r12
        L_0x00cc:
            u8.p r0 = new u8.p     // Catch:{ IOException -> 0x012d, all -> 0x0044 }
            t8.c r3 = r1.f23505a     // Catch:{ IOException -> 0x012d, all -> 0x0044 }
            u8.q r6 = r1.f23506b     // Catch:{ IOException -> 0x012d, all -> 0x0044 }
            q8.Q r7 = r1.j     // Catch:{ IOException -> 0x012d, all -> 0x0044 }
            java.net.Socket r8 = r1.f23521r     // Catch:{ IOException -> 0x012d, all -> 0x0044 }
            kotlin.jvm.internal.k.c(r8)     // Catch:{ IOException -> 0x012d, all -> 0x0044 }
            q8.s r9 = r1.f23522s     // Catch:{ IOException -> 0x012d, all -> 0x0044 }
            q8.D r10 = r1.f23523t     // Catch:{ IOException -> 0x012d, all -> 0x0044 }
            kotlin.jvm.internal.k.c(r10)     // Catch:{ IOException -> 0x012d, all -> 0x0044 }
            I8.B r2 = r1.f23524u     // Catch:{ IOException -> 0x012d, all -> 0x0044 }
            if (r2 == 0) goto L_0x0139
            I8.A r5 = r1.f23525v     // Catch:{ IOException -> 0x012d, all -> 0x0044 }
            if (r5 == 0) goto L_0x0132
            u8.q r4 = r1.f23506b     // Catch:{ IOException -> 0x012d, all -> 0x0044 }
            u8.f r4 = r4.f23579a     // Catch:{ IOException -> 0x012d, all -> 0x0044 }
            r18 = r2
            r2 = r0
            r19 = r4
            r4 = r6
            r20 = r5
            r5 = r7
            r6 = r13
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r18
            r18 = 1
            r11 = r20
            r20 = r13
            r13 = r12
            r12 = r19
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch:{ IOException -> 0x0129 }
            r1.f23526w = r0     // Catch:{ IOException -> 0x0129 }
            r0.j()     // Catch:{ IOException -> 0x0129 }
            r15.c(r14)     // Catch:{ IOException -> 0x0129 }
            u8.t r0 = new u8.t     // Catch:{ IOException -> 0x0124, all -> 0x0122 }
            r2 = 6
            r0.<init>(r1, r13, r13, r2)     // Catch:{ IOException -> 0x0124, all -> 0x0122 }
            r15.n(r1)
            return r0
        L_0x0119:
            r16 = 1
            goto L_0x0183
        L_0x011d:
            r12 = r17
            r16 = 1
            goto L_0x0145
        L_0x0122:
            r0 = move-exception
            goto L_0x0119
        L_0x0124:
            r0 = move-exception
            goto L_0x011d
        L_0x0126:
            r0 = move-exception
            goto L_0x0183
        L_0x0129:
            r0 = move-exception
        L_0x012a:
            r12 = r17
            goto L_0x0145
        L_0x012d:
            r0 = move-exception
            r20 = r13
            r13 = r12
            goto L_0x012a
        L_0x0132:
            r20 = r13
            r13 = r12
            kotlin.jvm.internal.k.m(r4)     // Catch:{ IOException -> 0x0129 }
            throw r13     // Catch:{ IOException -> 0x0129 }
        L_0x0139:
            r20 = r13
            r13 = r12
            kotlin.jvm.internal.k.m(r5)     // Catch:{ IOException -> 0x0129 }
            throw r13     // Catch:{ IOException -> 0x0129 }
        L_0x0140:
            r0 = move-exception
            r20 = r13
            r13 = r12
            r12 = r13
        L_0x0145:
            r15.e(r14, r0)     // Catch:{ all -> 0x0126 }
            boolean r2 = r1.f23511g     // Catch:{ all -> 0x0126 }
            if (r2 == 0) goto L_0x016d
            boolean r2 = r0 instanceof java.net.ProtocolException     // Catch:{ all -> 0x0126 }
            if (r2 == 0) goto L_0x0151
            goto L_0x016d
        L_0x0151:
            boolean r2 = r0 instanceof java.io.InterruptedIOException     // Catch:{ all -> 0x0126 }
            if (r2 == 0) goto L_0x0156
            goto L_0x016d
        L_0x0156:
            boolean r2 = r0 instanceof javax.net.ssl.SSLHandshakeException     // Catch:{ all -> 0x0126 }
            if (r2 == 0) goto L_0x0163
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0126 }
            boolean r2 = r2 instanceof java.security.cert.CertificateException     // Catch:{ all -> 0x0126 }
            if (r2 == 0) goto L_0x0163
            goto L_0x016d
        L_0x0163:
            boolean r2 = r0 instanceof javax.net.ssl.SSLPeerUnverifiedException     // Catch:{ all -> 0x0126 }
            if (r2 == 0) goto L_0x0168
            goto L_0x016d
        L_0x0168:
            boolean r2 = r0 instanceof javax.net.ssl.SSLException     // Catch:{ all -> 0x0126 }
            if (r2 == 0) goto L_0x016d
            goto L_0x016e
        L_0x016d:
            r12 = r13
        L_0x016e:
            u8.t r2 = new u8.t     // Catch:{ all -> 0x0126 }
            r2.<init>(r1, r12, r0)     // Catch:{ all -> 0x0126 }
            r15.n(r1)
            if (r16 != 0) goto L_0x0182
            java.net.Socket r0 = r1.f23521r
            if (r0 == 0) goto L_0x017f
            r8.C1683e.c(r0)
        L_0x017f:
            r8.C1683e.c(r20)
        L_0x0182:
            return r2
        L_0x0183:
            r15.n(r1)
            if (r16 != 0) goto L_0x0192
            java.net.Socket r2 = r1.f23521r
            if (r2 == 0) goto L_0x018f
            r8.C1683e.c(r2)
        L_0x018f:
            r8.C1683e.c(r20)
        L_0x0192:
            throw r0
        L_0x0193:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "already connected"
            r0.<init>(r2)
            throw r0
        L_0x019b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "TCP not connected"
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u8.e.b():u8.t");
    }

    public final p c() {
        this.f23512h.o(this.j);
        p pVar = this.f23526w;
        k.c(pVar);
        C1780a aVar = this.f23512h;
        C1633Q q5 = this.j;
        aVar.getClass();
        k.f(pVar, "connection");
        k.f(q5, "route");
        aVar.f23498b.getClass();
        k.f(aVar.f23497a, "call");
        s c9 = this.f23513i.c(this, this.f23514k);
        if (c9 != null) {
            return c9.f23599a;
        }
        synchronized (pVar) {
            q qVar = this.f23506b;
            qVar.getClass();
            TimeZone timeZone = C1683e.f22887a;
            qVar.f23584f.add(pVar);
            qVar.f23582d.d(qVar.f23583e, 0);
            this.f23512h.a(pVar);
        }
        this.f23512h.g(pVar);
        this.f23512h.h(pVar);
        return pVar;
    }

    public final void cancel() {
        this.f23519p = true;
        Socket socket = this.f23520q;
        if (socket != null) {
            C1683e.c(socket);
        }
    }

    public final boolean d() {
        if (this.f23523t != null) {
            return true;
        }
        return false;
    }

    public final C1633Q e() {
        return this.j;
    }

    public final t f() {
        Socket socket;
        Socket socket2;
        C1633Q q5 = this.j;
        if (this.f23520q == null) {
            C1780a aVar = this.f23512h;
            aVar.b(this);
            boolean z9 = false;
            try {
                aVar.f(q5);
                h();
                z9 = true;
                t tVar = new t(this, (e) null, (Throwable) null, 6);
                aVar.n(this);
                return tVar;
            } catch (IOException e9) {
                q5.f22500a.getClass();
                Proxy proxy = q5.f22501b;
                if (proxy.type() != Proxy.Type.DIRECT) {
                    C1635a aVar2 = q5.f22500a;
                    aVar2.f22517g.connectFailed(aVar2.f22518h.j(), proxy.address(), e9);
                }
                aVar.e(q5, e9);
                t tVar2 = new t(this, (e) null, e9, 2);
                aVar.n(this);
                if (!z9 && (socket = this.f23520q) != null) {
                    C1683e.c(socket);
                }
                return tVar2;
            } catch (Throwable th) {
                aVar.n(this);
                if (!z9 && (socket2 = this.f23520q) != null) {
                    C1683e.c(socket2);
                }
                throw th;
            }
        } else {
            throw new IllegalStateException("TCP already connected");
        }
    }

    public final void h() {
        int i6;
        Socket socket;
        Proxy.Type type = this.j.f22501b.type();
        if (type == null) {
            i6 = -1;
        } else {
            i6 = d.f23504a[type.ordinal()];
        }
        if (i6 == 1 || i6 == 2) {
            socket = this.j.f22500a.f22512b.createSocket();
            k.c(socket);
        } else {
            socket = new Socket(this.j.f22501b);
        }
        this.f23520q = socket;
        if (!this.f23519p) {
            socket.setSoTimeout(this.f23510f);
            try {
                h hVar = h.f160a;
                h.f160a.f(socket, this.j.f22502c, this.f23509e);
                try {
                    this.f23524u = d.b(d.F(socket));
                    this.f23525v = d.a(d.D(socket));
                } catch (NullPointerException e9) {
                    if (k.a(e9.getMessage(), "throw with null exception")) {
                        throw new IOException(e9);
                    }
                }
            } catch (ConnectException e10) {
                ConnectException connectException = new ConnectException("Failed to connect to " + this.j.f22502c);
                connectException.initCause(e10);
                throw connectException;
            }
        } else {
            throw new IOException("canceled");
        }
    }

    public final void i(SSLSocket sSLSocket, C1649o oVar) {
        String str;
        C1620D d9;
        C1635a aVar = this.j.f22500a;
        try {
            if (oVar.f22588b) {
                h hVar = h.f160a;
                h.f160a.e(sSLSocket, aVar.f22518h.f22626d, aVar.f22519i);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            k.c(session);
            C1653s g5 = Q2.e.g(session);
            E8.c cVar = aVar.f22514d;
            k.c(cVar);
            if (!cVar.verify(aVar.f22518h.f22626d, session)) {
                List a3 = g5.a();
                if (!a3.isEmpty()) {
                    Object obj = a3.get(0);
                    k.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate = (X509Certificate) obj;
                    StringBuilder sb = new StringBuilder("\n            |Hostname ");
                    sb.append(aVar.f22518h.f22626d);
                    sb.append(" not verified:\n            |    certificate: ");
                    C1644j jVar = C1644j.f22552c;
                    StringBuilder sb2 = new StringBuilder("sha256/");
                    l lVar = l.f2894d;
                    byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                    k.e(encoded, "getEncoded(...)");
                    sb2.append(i.x(encoded).c("SHA-256").a());
                    sb.append(sb2.toString());
                    sb.append("\n            |    DN: ");
                    sb.append(x509Certificate.getSubjectDN().getName());
                    sb.append("\n            |    subjectAltNames: ");
                    sb.append(n.g0(E8.c.a(x509Certificate, 7), E8.c.a(x509Certificate, 2)));
                    sb.append("\n            ");
                    throw new SSLPeerUnverifiedException(m.u(sb.toString()));
                }
                throw new SSLPeerUnverifiedException("Hostname " + aVar.f22518h.f22626d + " not verified (no certificates)");
            }
            C1644j jVar2 = aVar.f22515e;
            k.c(jVar2);
            this.f23522s = new C1653s(g5.f22609a, g5.f22610b, g5.f22611c, new c(jVar2, g5, aVar));
            k.f(aVar.f22518h.f22626d, "hostname");
            Iterator it = jVar2.f22553a.iterator();
            if (!it.hasNext()) {
                if (oVar.f22588b) {
                    h hVar2 = h.f160a;
                    str = h.f160a.g(sSLSocket);
                } else {
                    str = null;
                }
                this.f23521r = sSLSocket;
                this.f23524u = d.b(d.F(sSLSocket));
                this.f23525v = d.a(d.D(sSLSocket));
                if (str != null) {
                    C1620D.f22441b.getClass();
                    d9 = C1651q.e(str);
                } else {
                    d9 = C1620D.HTTP_1_1;
                }
                this.f23523t = d9;
                h hVar3 = h.f160a;
                h.f160a.getClass();
                return;
            }
            it.next().getClass();
            throw new ClassCastException();
        } catch (Throwable th) {
            h hVar4 = h.f160a;
            h.f160a.getClass();
            C1683e.c(sSLSocket);
            throw th;
        }
    }

    public final t j() {
        C1621E e9 = this.f23516m;
        k.c(e9);
        C1633Q q5 = this.j;
        C1656v vVar = q5.f22500a.f22518h;
        String str = "CONNECT " + C1683e.j(vVar, true) + " HTTP/1.1";
        B b9 = this.f23524u;
        if (b9 != null) {
            A a3 = this.f23525v;
            if (a3 != null) {
                g gVar = new g((C1619C) null, this, b9, a3);
                B b10 = this.f23524u;
                if (b10 != null) {
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    b10.f2850a.G().g((long) this.f23507c, timeUnit);
                    A a7 = this.f23525v;
                    if (a7 != null) {
                        a7.f2847a.G().g((long) this.f23508d, timeUnit);
                        gVar.k(e9.f22452c, str);
                        gVar.a();
                        C1627K g5 = gVar.g(false);
                        k.c(g5);
                        g5.f22465a = e9;
                        C1628L a9 = g5.a();
                        long f9 = C1683e.f(a9);
                        if (f9 != -1) {
                            w8.d j5 = gVar.j(a9.f22478a.f22450a, f9);
                            C1683e.h(j5, Integer.MAX_VALUE, timeUnit);
                            j5.close();
                        }
                        int i6 = a9.f22481d;
                        if (i6 == 200) {
                            return new t(this, (e) null, (Throwable) null, 6);
                        }
                        if (i6 == 407) {
                            q5.f22500a.f22516f.getClass();
                            throw new IOException("Failed to authenticate with proxy");
                        }
                        throw new IOException(j.e(i6, "Unexpected response code for CONNECT: "));
                    }
                    k.m("sink");
                    throw null;
                }
                k.m("source");
                throw null;
            }
            k.m("sink");
            throw null;
        }
        k.m("source");
        throw null;
    }

    public final e k(List list, SSLSocket sSLSocket) {
        boolean z9;
        int i6;
        List list2 = list;
        k.f(list2, "connectionSpecs");
        int i9 = this.f23517n;
        int i10 = i9 + 1;
        int size = list.size();
        while (i10 < size) {
            C1649o oVar = (C1649o) list2.get(i10);
            oVar.getClass();
            if (oVar.f22587a) {
                String[] strArr = oVar.f22590d;
                if (strArr != null) {
                    if (!C1681c.g(a.f3607b, strArr, sSLSocket.getEnabledProtocols())) {
                        continue;
                    }
                }
                String[] strArr2 = oVar.f22589c;
                if (strArr2 != null) {
                    if (!C1681c.g(C1646l.f22556c, strArr2, sSLSocket.getEnabledCipherSuites())) {
                    }
                }
                if (i9 != -1) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                C1621E e9 = null;
                if (true && true) {
                    i6 = this.f23515l;
                } else {
                    i6 = 0;
                }
                if (true && true) {
                    e9 = this.f23516m;
                }
                C1621E e10 = e9;
                if (true && true) {
                    i10 = this.f23517n;
                }
                int i11 = i10;
                if (true && true) {
                    z9 = this.f23518o;
                }
                ArrayList arrayList = this.f23514k;
                boolean z10 = this.f23511g;
                C1780a aVar = this.f23512h;
                return new e(this.f23505a, this.f23506b, this.f23507c, this.f23508d, this.f23509e, this.f23510f, z10, aVar, this.f23513i, this.j, arrayList, i6, e10, i11, z9);
            }
            i10++;
        }
        return null;
    }

    public final e l(List list, SSLSocket sSLSocket) {
        k.f(list, "connectionSpecs");
        if (this.f23517n != -1) {
            return this;
        }
        e k2 = k(list, sSLSocket);
        if (k2 != null) {
            return k2;
        }
        StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f23518o);
        sb.append(", modes=");
        sb.append(list);
        sb.append(", supported protocols=");
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        k.c(enabledProtocols);
        String arrays = Arrays.toString(enabledProtocols);
        k.e(arrays, "toString(...)");
        sb.append(arrays);
        throw new UnknownServiceException(sb.toString());
    }

    public final u retry() {
        return new e(this.f23505a, this.f23506b, this.f23507c, this.f23508d, this.f23509e, this.f23510f, this.f23511g, this.f23512h, this.f23513i, this.j, this.f23514k, this.f23515l, this.f23516m, this.f23517n, this.f23518o);
    }

    public final void g() {
    }
}
