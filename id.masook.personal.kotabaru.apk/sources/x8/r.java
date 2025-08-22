package x8;

import I8.F;
import I8.G;
import I8.l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import q8.C1619C;
import q8.C1620D;
import q8.C1621E;
import q8.C1628L;
import q8.C1654t;
import q8.C1656v;
import r8.C1683e;
import u8.p;
import v8.c;
import v8.d;
import v8.e;
import v8.f;

public final class r implements d {

    /* renamed from: g  reason: collision with root package name */
    public static final List f24286g = C1683e.l(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"});

    /* renamed from: h  reason: collision with root package name */
    public static final List f24287h = C1683e.l(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});

    /* renamed from: a  reason: collision with root package name */
    public final p f24288a;

    /* renamed from: b  reason: collision with root package name */
    public final f f24289b;

    /* renamed from: c  reason: collision with root package name */
    public final q f24290c;

    /* renamed from: d  reason: collision with root package name */
    public volatile y f24291d;

    /* renamed from: e  reason: collision with root package name */
    public final C1620D f24292e;

    /* renamed from: f  reason: collision with root package name */
    public volatile boolean f24293f;

    public r(C1619C c9, p pVar, f fVar, q qVar) {
        k.f(c9, "client");
        k.f(qVar, "http2Connection");
        this.f24288a = pVar;
        this.f24289b = fVar;
        this.f24290c = qVar;
        C1620D d9 = C1620D.H2_PRIOR_KNOWLEDGE;
        this.f24292e = !c9.f22434s.contains(d9) ? C1620D.HTTP_2 : d9;
    }

    public final void a() {
        y yVar = this.f24291d;
        k.c(yVar);
        yVar.f24323i.close();
    }

    public final boolean b() {
        boolean z9;
        y yVar = this.f24291d;
        if (yVar == null) {
            return false;
        }
        synchronized (yVar) {
            w wVar = yVar.f24322h;
            if (!wVar.f24309b || !wVar.f24311d.p()) {
                z9 = false;
            } else {
                z9 = true;
            }
        }
        if (z9) {
            return true;
        }
        return false;
    }

    public final void c() {
        this.f24290c.flush();
    }

    public final void cancel() {
        this.f24293f = true;
        y yVar = this.f24291d;
        if (yVar != null) {
            yVar.e(C1846b.CANCEL);
        }
    }

    public final G d(C1628L l5) {
        y yVar = this.f24291d;
        k.c(yVar);
        return yVar.f24322h;
    }

    public final c e() {
        return this.f24288a;
    }

    public final long f(C1628L l5) {
        if (!e.a(l5)) {
            return 0;
        }
        return C1683e.f(l5);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002a, code lost:
        if (r3 == false) goto L_0x002d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final q8.C1627K g(boolean r11) {
        /*
            r10 = this;
            x8.y r0 = r10.f24291d
            if (r0 == 0) goto L_0x00e1
            monitor-enter(r0)
        L_0x0005:
            java.util.ArrayDeque r1 = r0.f24320f     // Catch:{ all -> 0x0035 }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x0035 }
            r2 = 0
            if (r1 == 0) goto L_0x004c
            x8.b r1 = r0.f()     // Catch:{ all -> 0x0035 }
            if (r1 != 0) goto L_0x004c
            r1 = 1
            if (r11 != 0) goto L_0x002c
            x8.q r3 = r0.f24316b     // Catch:{ all -> 0x0035 }
            r3.getClass()     // Catch:{ all -> 0x0035 }
            x8.v r3 = r0.f24323i     // Catch:{ all -> 0x0035 }
            boolean r4 = r3.f24306c     // Catch:{ all -> 0x0035 }
            if (r4 != 0) goto L_0x0029
            boolean r3 = r3.f24304a     // Catch:{ all -> 0x0035 }
            if (r3 == 0) goto L_0x0027
            goto L_0x0029
        L_0x0027:
            r3 = 0
            goto L_0x002a
        L_0x0029:
            r3 = 1
        L_0x002a:
            if (r3 == 0) goto L_0x002d
        L_0x002c:
            r2 = 1
        L_0x002d:
            if (r2 == 0) goto L_0x0038
            x8.x r1 = r0.j     // Catch:{ all -> 0x0035 }
            r1.h()     // Catch:{ all -> 0x0035 }
            goto L_0x0038
        L_0x0035:
            r11 = move-exception
            goto L_0x00df
        L_0x0038:
            r0.k()     // Catch:{ all -> 0x0043 }
            if (r2 == 0) goto L_0x0005
            x8.x r1 = r0.j     // Catch:{ all -> 0x0035 }
            r1.k()     // Catch:{ all -> 0x0035 }
            goto L_0x0005
        L_0x0043:
            r11 = move-exception
            if (r2 == 0) goto L_0x004b
            x8.x r1 = r0.j     // Catch:{ all -> 0x0035 }
            r1.k()     // Catch:{ all -> 0x0035 }
        L_0x004b:
            throw r11     // Catch:{ all -> 0x0035 }
        L_0x004c:
            java.util.ArrayDeque r1 = r0.f24320f     // Catch:{ all -> 0x0035 }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x0035 }
            if (r1 != 0) goto L_0x00cd
            java.util.ArrayDeque r1 = r0.f24320f     // Catch:{ all -> 0x0035 }
            java.lang.Object r1 = r1.removeFirst()     // Catch:{ all -> 0x0035 }
            java.lang.String r3 = "removeFirst(...)"
            kotlin.jvm.internal.k.e(r1, r3)     // Catch:{ all -> 0x0035 }
            q8.t r1 = (q8.C1654t) r1     // Catch:{ all -> 0x0035 }
            monitor-exit(r0)
            q8.D r0 = r10.f24292e
            java.lang.String r3 = "protocol"
            kotlin.jvm.internal.k.f(r0, r3)
            Y1.e r3 = new Y1.e
            r4 = 2
            r3.<init>(r4)
            int r4 = r1.size()
            r5 = 0
            r6 = r5
        L_0x0075:
            if (r2 >= r4) goto L_0x00a0
            java.lang.String r7 = r1.b(r2)
            java.lang.String r8 = r1.f(r2)
            java.lang.String r9 = ":status"
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto L_0x0092
            java.lang.String r6 = "HTTP/1.1 "
            java.lang.String r6 = r6.concat(r8)
            E4.b r6 = Q2.e.u(r6)
            goto L_0x009d
        L_0x0092:
            java.util.List r9 = f24287h
            boolean r9 = r9.contains(r7)
            if (r9 != 0) goto L_0x009d
            r3.c(r7, r8)
        L_0x009d:
            int r2 = r2 + 1
            goto L_0x0075
        L_0x00a0:
            if (r6 == 0) goto L_0x00c5
            q8.K r1 = new q8.K
            r1.<init>()
            r1.f22466b = r0
            int r0 = r6.f1009b
            r1.f22467c = r0
            java.lang.Object r0 = r6.f1010c
            java.lang.String r0 = (java.lang.String) r0
            r1.f22468d = r0
            q8.t r0 = r3.e()
            r1.c(r0)
            if (r11 == 0) goto L_0x00c3
            int r11 = r1.f22467c
            r0 = 100
            if (r11 != r0) goto L_0x00c3
            goto L_0x00c4
        L_0x00c3:
            r5 = r1
        L_0x00c4:
            return r5
        L_0x00c5:
            java.net.ProtocolException r11 = new java.net.ProtocolException
            java.lang.String r0 = "Expected ':status' header not present"
            r11.<init>(r0)
            throw r11
        L_0x00cd:
            java.io.IOException r11 = r0.f24326m     // Catch:{ all -> 0x0035 }
            if (r11 == 0) goto L_0x00d2
            goto L_0x00de
        L_0x00d2:
            x8.D r11 = new x8.D     // Catch:{ all -> 0x0035 }
            x8.b r1 = r0.f()     // Catch:{ all -> 0x0035 }
            kotlin.jvm.internal.k.c(r1)     // Catch:{ all -> 0x0035 }
            r11.<init>(r1)     // Catch:{ all -> 0x0035 }
        L_0x00de:
            throw r11     // Catch:{ all -> 0x0035 }
        L_0x00df:
            monitor-exit(r0)
            throw r11
        L_0x00e1:
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r0 = "stream wasn't created"
            r11.<init>(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.r.g(boolean):q8.K");
    }

    public final F h(C1621E e9, long j) {
        y yVar = this.f24291d;
        k.c(yVar);
        return yVar.f24323i;
    }

    public final void i(C1621E e9) {
        boolean z9;
        int i6;
        y yVar;
        if (this.f24291d == null) {
            boolean z10 = true;
            if (e9.f22453d != null) {
                z9 = true;
            } else {
                z9 = false;
            }
            C1654t tVar = e9.f22452c;
            ArrayList arrayList = new ArrayList(tVar.size() + 4);
            arrayList.add(new C1848d(C1848d.f24215f, e9.f22451b));
            l lVar = C1848d.f24216g;
            C1656v vVar = e9.f22450a;
            k.f(vVar, "url");
            String b9 = vVar.b();
            String d9 = vVar.d();
            if (d9 != null) {
                b9 = b9 + '?' + d9;
            }
            arrayList.add(new C1848d(lVar, b9));
            String a3 = e9.a("Host");
            if (a3 != null) {
                arrayList.add(new C1848d(C1848d.f24218i, a3));
            }
            arrayList.add(new C1848d(C1848d.f24217h, vVar.f22623a));
            int size = tVar.size();
            for (int i9 = 0; i9 < size; i9++) {
                String b10 = tVar.b(i9);
                Locale locale = Locale.US;
                k.e(locale, "US");
                String lowerCase = b10.toLowerCase(locale);
                k.e(lowerCase, "toLowerCase(...)");
                if (!f24286g.contains(lowerCase) || (lowerCase.equals("te") && tVar.f(i9).equals("trailers"))) {
                    arrayList.add(new C1848d(lowerCase, tVar.f(i9)));
                }
            }
            q qVar = this.f24290c;
            qVar.getClass();
            boolean z11 = !z9;
            synchronized (qVar.f24284w) {
                synchronized (qVar) {
                    try {
                        if (qVar.f24267e > 1073741823) {
                            qVar.o(C1846b.REFUSED_STREAM);
                        }
                        if (!qVar.f24268f) {
                            i6 = qVar.f24267e;
                            qVar.f24267e = i6 + 2;
                            yVar = new y(i6, qVar, z11, false, (C1654t) null);
                            if (z9 && qVar.f24281t < qVar.f24282u) {
                                if (yVar.f24318d < yVar.f24319e) {
                                    z10 = false;
                                }
                            }
                            if (yVar.h()) {
                                qVar.f24264b.put(Integer.valueOf(i6), yVar);
                            }
                        } else {
                            throw new IOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                qVar.f24284w.e(z11, i6, arrayList);
            }
            if (z10) {
                qVar.f24284w.flush();
            }
            this.f24291d = yVar;
            if (!this.f24293f) {
                y yVar2 = this.f24291d;
                k.c(yVar2);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                yVar2.j.g((long) this.f24289b.f23796g, timeUnit);
                y yVar3 = this.f24291d;
                k.c(yVar3);
                yVar3.f24324k.g((long) this.f24289b.f23797h, timeUnit);
                return;
            }
            y yVar4 = this.f24291d;
            k.c(yVar4);
            yVar4.e(C1846b.CANCEL);
            throw new IOException("Canceled");
        }
    }
}
