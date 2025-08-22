package io.sentry.protocol;

import V2.n;
import io.sentry.C1245q;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import io.sentry.util.a;
import io.sentry.x2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;

/* renamed from: io.sentry.protocol.c  reason: case insensitive filesystem */
public class C1240c implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f19132a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    public final a f19133b = new ReentrantLock();

    /* JADX WARNING: type inference failed for: r0v1, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public C1240c() {
    }

    public boolean a(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.f19132a.containsKey(obj);
    }

    public Set b() {
        return this.f19132a.entrySet();
    }

    public Object c(String str) {
        if (str == null) {
            return null;
        }
        return this.f19132a.get(str);
    }

    public C1238a d() {
        return (C1238a) u(C1238a.class, "app");
    }

    public C1243f e() {
        return (C1243f) u(C1243f.class, "device");
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1240c)) {
            return false;
        }
        return this.f19132a.equals(((C1240c) obj).f19132a);
    }

    public m f() {
        return (m) u(m.class, "os");
    }

    public v g() {
        return (v) u(v.class, "runtime");
    }

    public x2 h() {
        return (x2) u(x2.class, "trace");
    }

    public final int hashCode() {
        return this.f19132a.hashCode();
    }

    public Enumeration i() {
        return this.f19132a.keys();
    }

    public Object j(Object obj, String str) {
        if (str == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f19132a;
        if (obj == null) {
            return concurrentHashMap.remove(str);
        }
        return concurrentHashMap.put(str, obj);
    }

    public void k(C1240c cVar) {
        if (cVar != null) {
            this.f19132a.putAll(cVar.f19132a);
        }
    }

    public void l(C1238a aVar) {
        j(aVar, "app");
    }

    public void m(C1239b bVar) {
        j(bVar, "browser");
    }

    public void n(C1243f fVar) {
        j(fVar, "device");
    }

    public void o(i iVar) {
        j(iVar, "gpu");
    }

    public void p(m mVar) {
        j(mVar, "os");
    }

    public void q(p pVar) {
        C1245q a3 = this.f19133b.a();
        try {
            j(pVar, "response");
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public void r(v vVar) {
        j(vVar, "runtime");
    }

    public void s(B b9) {
        j(b9, "spring");
    }

    public void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        ArrayList<String> list = Collections.list(i());
        Collections.sort(list);
        for (String str : list) {
            Object c9 = c(str);
            if (c9 != null) {
                nVar.p(str);
                nVar.E(iLogger, c9);
            }
        }
        nVar.f();
    }

    public void t(x2 x2Var) {
        u0.y(x2Var, "traceContext is required");
        j(x2Var, "trace");
    }

    public final Object u(Class cls, String str) {
        Object c9 = c(str);
        if (cls.isInstance(c9)) {
            return cls.cast(c9);
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    /* JADX WARNING: type inference failed for: r3v1 */
    /* JADX WARNING: type inference failed for: r0v7, types: [io.sentry.protocol.B, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v8, types: [io.sentry.protocol.p, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v9, types: [java.lang.Object, io.sentry.b1] */
    /* JADX WARNING: type inference failed for: r0v11, types: [io.sentry.protocol.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v12, types: [java.lang.Object, io.sentry.protocol.g] */
    /* JADX WARNING: type inference failed for: r0v13, types: [io.sentry.protocol.v, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v14, types: [java.lang.Object, io.sentry.protocol.m] */
    /* JADX WARNING: type inference failed for: r0v15, types: [io.sentry.protocol.f, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v10, types: [java.util.TimeZone] */
    /* JADX WARNING: type inference failed for: r0v16, types: [io.sentry.protocol.b, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v17, types: [io.sentry.protocol.a, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v13, types: [java.util.List] */
    /* JADX WARNING: type inference failed for: r3v15 */
    /* JADX WARNING: type inference failed for: r3v16 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1240c(io.sentry.protocol.C1240c r6) {
        /*
            r5 = this;
            r5.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r5.f19132a = r0
            io.sentry.util.a r0 = new io.sentry.util.a
            r0.<init>()
            r5.f19133b = r0
            java.util.Set r6 = r6.b()
            java.util.Iterator r6 = r6.iterator()
        L_0x0019:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x031e
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r0 == 0) goto L_0x0019
            java.lang.Object r1 = r0.getValue()
            java.lang.String r2 = "app"
            java.lang.Object r3 = r0.getKey()
            boolean r2 = r2.equals(r3)
            r3 = 0
            if (r2 == 0) goto L_0x008e
            boolean r2 = r1 instanceof io.sentry.protocol.C1238a
            if (r2 == 0) goto L_0x008e
            io.sentry.protocol.a r0 = new io.sentry.protocol.a
            io.sentry.protocol.a r1 = (io.sentry.protocol.C1238a) r1
            r0.<init>()
            java.lang.String r2 = r1.f19122g
            r0.f19122g = r2
            java.lang.String r2 = r1.f19116a
            r0.f19116a = r2
            java.lang.String r2 = r1.f19120e
            r0.f19120e = r2
            java.util.Date r2 = r1.f19117b
            r0.f19117b = r2
            java.lang.String r2 = r1.f19121f
            r0.f19121f = r2
            java.lang.String r2 = r1.f19119d
            r0.f19119d = r2
            java.lang.String r2 = r1.f19118c
            r0.f19118c = r2
            java.util.AbstractMap r2 = r1.f19123h
            java.util.concurrent.ConcurrentHashMap r2 = c1.K.s(r2)
            r0.f19123h = r2
            java.lang.Boolean r2 = r1.f19125k
            r0.f19125k = r2
            java.util.List r2 = r1.f19124i
            if (r2 == 0) goto L_0x0074
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
        L_0x0074:
            r0.f19124i = r3
            java.lang.String r2 = r1.j
            r0.j = r2
            java.lang.Boolean r2 = r1.f19126l
            r0.f19126l = r2
            java.util.List r2 = r1.f19127m
            r0.f19127m = r2
            java.util.concurrent.ConcurrentHashMap r1 = r1.f19128n
            java.util.concurrent.ConcurrentHashMap r1 = c1.K.s(r1)
            r0.f19128n = r1
            r5.l(r0)
            goto L_0x0019
        L_0x008e:
            java.lang.String r2 = "browser"
            java.lang.Object r4 = r0.getKey()
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L_0x00ba
            boolean r2 = r1 instanceof io.sentry.protocol.C1239b
            if (r2 == 0) goto L_0x00ba
            io.sentry.protocol.b r0 = new io.sentry.protocol.b
            io.sentry.protocol.b r1 = (io.sentry.protocol.C1239b) r1
            r0.<init>()
            java.lang.String r2 = r1.f19129a
            r0.f19129a = r2
            java.lang.String r2 = r1.f19130b
            r0.f19130b = r2
            java.util.concurrent.ConcurrentHashMap r1 = r1.f19131c
            java.util.concurrent.ConcurrentHashMap r1 = c1.K.s(r1)
            r0.f19131c = r1
            r5.m(r0)
            goto L_0x0019
        L_0x00ba:
            java.lang.String r2 = "device"
            java.lang.Object r4 = r0.getKey()
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L_0x0179
            boolean r2 = r1 instanceof io.sentry.protocol.C1243f
            if (r2 == 0) goto L_0x0179
            io.sentry.protocol.f r0 = new io.sentry.protocol.f
            io.sentry.protocol.f r1 = (io.sentry.protocol.C1243f) r1
            r0.<init>()
            java.lang.String r2 = r1.f19146a
            r0.f19146a = r2
            java.lang.String r2 = r1.f19147b
            r0.f19147b = r2
            java.lang.String r2 = r1.f19148c
            r0.f19148c = r2
            java.lang.String r2 = r1.f19149d
            r0.f19149d = r2
            java.lang.String r2 = r1.f19150e
            r0.f19150e = r2
            java.lang.String r2 = r1.f19151f
            r0.f19151f = r2
            java.lang.Boolean r2 = r1.f19154i
            r0.f19154i = r2
            java.lang.Boolean r2 = r1.j
            r0.j = r2
            io.sentry.protocol.e r2 = r1.f19155k
            r0.f19155k = r2
            java.lang.Boolean r2 = r1.f19156l
            r0.f19156l = r2
            java.lang.Long r2 = r1.f19157m
            r0.f19157m = r2
            java.lang.Long r2 = r1.f19158n
            r0.f19158n = r2
            java.lang.Long r2 = r1.f19159o
            r0.f19159o = r2
            java.lang.Boolean r2 = r1.f19160p
            r0.f19160p = r2
            java.lang.Long r2 = r1.f19161q
            r0.f19161q = r2
            java.lang.Long r2 = r1.f19162r
            r0.f19162r = r2
            java.lang.Long r2 = r1.f19163s
            r0.f19163s = r2
            java.lang.Long r2 = r1.f19164t
            r0.f19164t = r2
            java.lang.Integer r2 = r1.f19165u
            r0.f19165u = r2
            java.lang.Integer r2 = r1.f19166v
            r0.f19166v = r2
            java.lang.Float r2 = r1.f19167w
            r0.f19167w = r2
            java.lang.Integer r2 = r1.x
            r0.x = r2
            java.util.Date r2 = r1.f19168y
            r0.f19168y = r2
            java.lang.String r2 = r1.f19137A
            r0.f19137A = r2
            java.lang.String r2 = r1.f19139C
            r0.f19139C = r2
            java.lang.Float r2 = r1.f19140D
            r0.f19140D = r2
            java.lang.Float r2 = r1.f19153h
            r0.f19153h = r2
            java.lang.String[] r2 = r1.f19152g
            if (r2 == 0) goto L_0x0148
            java.lang.Object r2 = r2.clone()
            java.lang.String[] r2 = (java.lang.String[]) r2
            goto L_0x0149
        L_0x0148:
            r2 = r3
        L_0x0149:
            r0.f19152g = r2
            java.lang.String r2 = r1.f19138B
            r0.f19138B = r2
            java.util.TimeZone r2 = r1.f19169z
            if (r2 == 0) goto L_0x015a
            java.lang.Object r2 = r2.clone()
            r3 = r2
            java.util.TimeZone r3 = (java.util.TimeZone) r3
        L_0x015a:
            r0.f19169z = r3
            java.lang.Integer r2 = r1.f19141E
            r0.f19141E = r2
            java.lang.Double r2 = r1.f19142F
            r0.f19142F = r2
            java.lang.String r2 = r1.f19143G
            r0.f19143G = r2
            java.lang.String r2 = r1.f19144H
            r0.f19144H = r2
            java.util.concurrent.ConcurrentHashMap r1 = r1.f19145I
            java.util.concurrent.ConcurrentHashMap r1 = c1.K.s(r1)
            r0.f19145I = r1
            r5.n(r0)
            goto L_0x0019
        L_0x0179:
            java.lang.String r2 = "os"
            java.lang.Object r3 = r0.getKey()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x01b5
            boolean r2 = r1 instanceof io.sentry.protocol.m
            if (r2 == 0) goto L_0x01b5
            io.sentry.protocol.m r0 = new io.sentry.protocol.m
            io.sentry.protocol.m r1 = (io.sentry.protocol.m) r1
            r0.<init>()
            java.lang.String r2 = r1.f19208a
            r0.f19208a = r2
            java.lang.String r2 = r1.f19209b
            r0.f19209b = r2
            java.lang.String r2 = r1.f19210c
            r0.f19210c = r2
            java.lang.String r2 = r1.f19211d
            r0.f19211d = r2
            java.lang.String r2 = r1.f19212e
            r0.f19212e = r2
            java.lang.Boolean r2 = r1.f19213f
            r0.f19213f = r2
            java.util.concurrent.ConcurrentHashMap r1 = r1.f19214g
            java.util.concurrent.ConcurrentHashMap r1 = c1.K.s(r1)
            r0.f19214g = r1
            r5.p(r0)
            goto L_0x0019
        L_0x01b5:
            java.lang.String r2 = "runtime"
            java.lang.Object r3 = r0.getKey()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x01e5
            boolean r2 = r1 instanceof io.sentry.protocol.v
            if (r2 == 0) goto L_0x01e5
            io.sentry.protocol.v r0 = new io.sentry.protocol.v
            io.sentry.protocol.v r1 = (io.sentry.protocol.v) r1
            r0.<init>()
            java.lang.String r2 = r1.f19254a
            r0.f19254a = r2
            java.lang.String r2 = r1.f19255b
            r0.f19255b = r2
            java.lang.String r2 = r1.f19256c
            r0.f19256c = r2
            java.util.concurrent.ConcurrentHashMap r1 = r1.f19257d
            java.util.concurrent.ConcurrentHashMap r1 = c1.K.s(r1)
            r0.f19257d = r1
            r5.r(r0)
            goto L_0x0019
        L_0x01e5:
            java.lang.Object r2 = r0.getKey()
            java.lang.String r3 = "feedback"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x0221
            boolean r2 = r1 instanceof io.sentry.protocol.C1244g
            if (r2 == 0) goto L_0x0221
            io.sentry.protocol.g r0 = new io.sentry.protocol.g
            io.sentry.protocol.g r1 = (io.sentry.protocol.C1244g) r1
            r0.<init>()
            java.lang.String r2 = r1.f19170a
            r0.f19170a = r2
            java.lang.String r2 = r1.f19171b
            r0.f19171b = r2
            java.lang.String r2 = r1.f19172c
            r0.f19172c = r2
            io.sentry.protocol.t r2 = r1.f19173d
            r0.f19173d = r2
            io.sentry.protocol.t r2 = r1.f19174e
            r0.f19174e = r2
            java.lang.String r2 = r1.f19175f
            r0.f19175f = r2
            java.util.AbstractMap r1 = r1.f19176g
            java.util.concurrent.ConcurrentHashMap r1 = c1.K.s(r1)
            r0.f19176g = r1
            r5.j(r0, r3)
            goto L_0x0019
        L_0x0221:
            java.lang.String r2 = "gpu"
            java.lang.Object r3 = r0.getKey()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0269
            boolean r2 = r1 instanceof io.sentry.protocol.i
            if (r2 == 0) goto L_0x0269
            io.sentry.protocol.i r0 = new io.sentry.protocol.i
            io.sentry.protocol.i r1 = (io.sentry.protocol.i) r1
            r0.<init>()
            java.lang.String r2 = r1.f19181a
            r0.f19181a = r2
            java.lang.Integer r2 = r1.f19182b
            r0.f19182b = r2
            java.lang.String r2 = r1.f19183c
            r0.f19183c = r2
            java.lang.String r2 = r1.f19184d
            r0.f19184d = r2
            java.lang.Integer r2 = r1.f19185e
            r0.f19185e = r2
            java.lang.String r2 = r1.f19186f
            r0.f19186f = r2
            java.lang.Boolean r2 = r1.f19187g
            r0.f19187g = r2
            java.lang.String r2 = r1.f19188h
            r0.f19188h = r2
            java.lang.String r2 = r1.f19189i
            r0.f19189i = r2
            java.util.concurrent.ConcurrentHashMap r1 = r1.j
            java.util.concurrent.ConcurrentHashMap r1 = c1.K.s(r1)
            r0.j = r1
            r5.o(r0)
            goto L_0x0019
        L_0x0269:
            java.lang.String r2 = "trace"
            java.lang.Object r3 = r0.getKey()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0285
            boolean r2 = r1 instanceof io.sentry.x2
            if (r2 == 0) goto L_0x0285
            io.sentry.x2 r0 = new io.sentry.x2
            io.sentry.x2 r1 = (io.sentry.x2) r1
            r0.<init>(r1)
            r5.t(r0)
            goto L_0x0019
        L_0x0285:
            java.lang.Object r2 = r0.getKey()
            java.lang.String r3 = "profile"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x02af
            boolean r2 = r1 instanceof io.sentry.C1188b1
            if (r2 == 0) goto L_0x02af
            io.sentry.b1 r0 = new io.sentry.b1
            io.sentry.b1 r1 = (io.sentry.C1188b1) r1
            r0.<init>()
            io.sentry.protocol.t r2 = r1.f18838a
            r0.f18838a = r2
            java.util.concurrent.ConcurrentHashMap r1 = r1.f18839b
            java.util.concurrent.ConcurrentHashMap r1 = c1.K.s(r1)
            if (r1 == 0) goto L_0x02aa
            r0.f18839b = r1
        L_0x02aa:
            r5.j(r0, r3)
            goto L_0x0019
        L_0x02af:
            java.lang.String r2 = "response"
            java.lang.Object r3 = r0.getKey()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x02eb
            boolean r2 = r1 instanceof io.sentry.protocol.p
            if (r2 == 0) goto L_0x02eb
            io.sentry.protocol.p r0 = new io.sentry.protocol.p
            io.sentry.protocol.p r1 = (io.sentry.protocol.p) r1
            r0.<init>()
            java.lang.String r2 = r1.f19226a
            r0.f19226a = r2
            java.util.concurrent.ConcurrentHashMap r2 = r1.f19227b
            java.util.concurrent.ConcurrentHashMap r2 = c1.K.s(r2)
            r0.f19227b = r2
            java.util.concurrent.ConcurrentHashMap r2 = r1.f19231f
            java.util.concurrent.ConcurrentHashMap r2 = c1.K.s(r2)
            r0.f19231f = r2
            java.lang.Integer r2 = r1.f19228c
            r0.f19228c = r2
            java.lang.Long r2 = r1.f19229d
            r0.f19229d = r2
            java.lang.Object r1 = r1.f19230e
            r0.f19230e = r1
            r5.q(r0)
            goto L_0x0019
        L_0x02eb:
            java.lang.String r2 = "spring"
            java.lang.Object r3 = r0.getKey()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0313
            boolean r2 = r1 instanceof io.sentry.protocol.B
            if (r2 == 0) goto L_0x0313
            io.sentry.protocol.B r0 = new io.sentry.protocol.B
            io.sentry.protocol.B r1 = (io.sentry.protocol.B) r1
            r0.<init>()
            java.lang.String[] r2 = r1.f19091a
            r0.f19091a = r2
            java.util.concurrent.ConcurrentHashMap r1 = r1.f19092b
            java.util.concurrent.ConcurrentHashMap r1 = c1.K.s(r1)
            r0.f19092b = r1
            r5.s(r0)
            goto L_0x0019
        L_0x0313:
            java.lang.Object r0 = r0.getKey()
            java.lang.String r0 = (java.lang.String) r0
            r5.j(r1, r0)
            goto L_0x0019
        L_0x031e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.protocol.C1240c.<init>(io.sentry.protocol.c):void");
    }
}
