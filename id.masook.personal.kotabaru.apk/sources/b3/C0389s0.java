package b3;

import F3.e;
import I.y;
import I2.D;
import M2.a;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.U;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: b3.s0  reason: case insensitive filesystem */
public final class C0389s0 implements A0 {

    /* renamed from: E  reason: collision with root package name */
    public static volatile C0389s0 f8727E;

    /* renamed from: A  reason: collision with root package name */
    public int f8728A;

    /* renamed from: B  reason: collision with root package name */
    public int f8729B;

    /* renamed from: C  reason: collision with root package name */
    public final AtomicInteger f8730C = new AtomicInteger(0);

    /* renamed from: D  reason: collision with root package name */
    public final long f8731D;

    /* renamed from: a  reason: collision with root package name */
    public final Context f8732a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f8733b;

    /* renamed from: c  reason: collision with root package name */
    public final e f8734c;

    /* renamed from: d  reason: collision with root package name */
    public final C0353g f8735d;

    /* renamed from: e  reason: collision with root package name */
    public final C0357h0 f8736e;

    /* renamed from: f  reason: collision with root package name */
    public final Y f8737f;

    /* renamed from: g  reason: collision with root package name */
    public final C0381p0 f8738g;

    /* renamed from: h  reason: collision with root package name */
    public final v1 f8739h;

    /* renamed from: i  reason: collision with root package name */
    public final P1 f8740i;
    public final T j;

    /* renamed from: k  reason: collision with root package name */
    public final a f8741k;

    /* renamed from: l  reason: collision with root package name */
    public final C0343c1 f8742l;

    /* renamed from: m  reason: collision with root package name */
    public final R0 f8743m;

    /* renamed from: n  reason: collision with root package name */
    public final D f8744n;

    /* renamed from: o  reason: collision with root package name */
    public final U0 f8745o;

    /* renamed from: p  reason: collision with root package name */
    public final String f8746p;

    /* renamed from: q  reason: collision with root package name */
    public S f8747q;

    /* renamed from: r  reason: collision with root package name */
    public C0376n1 f8748r;

    /* renamed from: s  reason: collision with root package name */
    public r f8749s;

    /* renamed from: t  reason: collision with root package name */
    public P f8750t;

    /* renamed from: u  reason: collision with root package name */
    public V0 f8751u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f8752v = false;

    /* renamed from: w  reason: collision with root package name */
    public Boolean f8753w;
    public long x;

    /* renamed from: y  reason: collision with root package name */
    public volatile Boolean f8754y;

    /* renamed from: z  reason: collision with root package name */
    public volatile boolean f8755z;

    /* JADX WARNING: type inference failed for: r3v5, types: [I.y, b3.g] */
    /* JADX WARNING: type inference failed for: r5v2, types: [b3.U0, b3.z0] */
    /* JADX WARNING: type inference failed for: r6v4, types: [java.lang.Object, S3.f] */
    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public C0389s0(b3.H0 r12) {
        /*
            r11 = this;
            r11.<init>()
            r0 = 0
            r11.f8752v = r0
            java.util.concurrent.atomic.AtomicInteger r1 = new java.util.concurrent.atomic.AtomicInteger
            r1.<init>(r0)
            r11.f8730C = r1
            android.content.Context r1 = r12.f8205a
            F3.e r2 = new F3.e
            r3 = 20
            r2.<init>((int) r3)
            r11.f8734c = r2
            b3.F0.f8086k = r2
            r11.f8732a = r1
            boolean r2 = r12.f8209e
            r11.f8733b = r2
            java.lang.Boolean r2 = r12.f8206b
            r11.f8754y = r2
            java.lang.String r2 = r12.f8211g
            r11.f8746p = r2
            r2 = 1
            r11.f8755z = r2
            com.google.android.gms.internal.measurement.E1 r3 = com.google.android.gms.internal.measurement.N1.f13296h
            if (r3 != 0) goto L_0x0084
            if (r1 != 0) goto L_0x0032
            goto L_0x0084
        L_0x0032:
            java.lang.Object r3 = com.google.android.gms.internal.measurement.N1.f13295g
            monitor-enter(r3)
            com.google.android.gms.internal.measurement.E1 r4 = com.google.android.gms.internal.measurement.N1.f13296h     // Catch:{ all -> 0x007e }
            if (r4 != 0) goto L_0x0080
            monitor-enter(r3)     // Catch:{ all -> 0x007e }
            com.google.android.gms.internal.measurement.E1 r4 = com.google.android.gms.internal.measurement.N1.f13296h     // Catch:{ all -> 0x0056 }
            android.content.Context r5 = r1.getApplicationContext()     // Catch:{ all -> 0x0056 }
            if (r5 == 0) goto L_0x0043
            goto L_0x0044
        L_0x0043:
            r5 = r1
        L_0x0044:
            if (r4 == 0) goto L_0x004a
            android.content.Context r6 = r4.f13223a     // Catch:{ all -> 0x0056 }
            if (r6 == r5) goto L_0x007a
        L_0x004a:
            if (r4 == 0) goto L_0x0058
            com.google.android.gms.internal.measurement.F1.c()     // Catch:{ all -> 0x0056 }
            com.google.android.gms.internal.measurement.P1.a()     // Catch:{ all -> 0x0056 }
            com.google.android.gms.internal.measurement.I1.f()     // Catch:{ all -> 0x0056 }
            goto L_0x0058
        L_0x0056:
            r12 = move-exception
            goto L_0x007c
        L_0x0058:
            com.google.android.gms.internal.measurement.v2 r4 = new com.google.android.gms.internal.measurement.v2     // Catch:{ all -> 0x0056 }
            r4.<init>((java.lang.Object) r5)     // Catch:{ all -> 0x0056 }
            boolean r6 = r4 instanceof java.io.Serializable     // Catch:{ all -> 0x0056 }
            if (r6 == 0) goto L_0x0067
            S3.e r6 = new S3.e     // Catch:{ all -> 0x0056 }
            r6.<init>(r4)     // Catch:{ all -> 0x0056 }
            goto L_0x006e
        L_0x0067:
            S3.f r6 = new S3.f     // Catch:{ all -> 0x0056 }
            r6.<init>()     // Catch:{ all -> 0x0056 }
            r6.f5281a = r4     // Catch:{ all -> 0x0056 }
        L_0x006e:
            com.google.android.gms.internal.measurement.E1 r4 = new com.google.android.gms.internal.measurement.E1     // Catch:{ all -> 0x0056 }
            r4.<init>(r5, r6)     // Catch:{ all -> 0x0056 }
            com.google.android.gms.internal.measurement.N1.f13296h = r4     // Catch:{ all -> 0x0056 }
            java.util.concurrent.atomic.AtomicInteger r4 = com.google.android.gms.internal.measurement.N1.f13297i     // Catch:{ all -> 0x0056 }
            r4.incrementAndGet()     // Catch:{ all -> 0x0056 }
        L_0x007a:
            monitor-exit(r3)     // Catch:{ all -> 0x0056 }
            goto L_0x0080
        L_0x007c:
            monitor-exit(r3)     // Catch:{ all -> 0x0056 }
            throw r12     // Catch:{ all -> 0x007e }
        L_0x007e:
            r12 = move-exception
            goto L_0x0082
        L_0x0080:
            monitor-exit(r3)     // Catch:{ all -> 0x007e }
            goto L_0x0084
        L_0x0082:
            monitor-exit(r3)     // Catch:{ all -> 0x007e }
            throw r12
        L_0x0084:
            M2.a r3 = M2.a.f3912a
            r11.f8741k = r3
            java.lang.Long r3 = r12.f8210f
            if (r3 == 0) goto L_0x0091
            long r3 = r3.longValue()
            goto L_0x0095
        L_0x0091:
            long r3 = java.lang.System.currentTimeMillis()
        L_0x0095:
            r11.f8731D = r3
            b3.g r3 = new b3.g
            r3.<init>((b3.C0389s0) r11)
            d4.b r4 = d4.C0846b.f15690d
            r3.f8561e = r4
            r11.f8735d = r3
            b3.h0 r3 = new b3.h0
            r3.<init>(r11)
            r3.p()
            r11.f8736e = r3
            b3.Y r3 = new b3.Y
            r3.<init>(r11)
            r3.p()
            r11.f8737f = r3
            b3.P1 r4 = new b3.P1
            r4.<init>(r11)
            r4.p()
            r11.f8740i = r4
            b3.i0 r4 = new b3.i0
            r4.<init>(r11, r12)
            b3.T r5 = new b3.T
            r5.<init>(r4)
            r11.j = r5
            b3.D r4 = new b3.D
            r4.<init>(r11)
            r11.f8744n = r4
            b3.c1 r4 = new b3.c1
            r4.<init>(r11)
            r4.o()
            r11.f8742l = r4
            b3.R0 r4 = new b3.R0
            r4.<init>(r11)
            r4.o()
            r11.f8743m = r4
            b3.v1 r5 = new b3.v1
            r5.<init>(r11)
            r5.o()
            r11.f8739h = r5
            b3.U0 r5 = new b3.U0
            r5.<init>(r11)
            r5.p()
            r11.f8745o = r5
            b3.p0 r5 = new b3.p0
            r5.<init>(r11)
            r5.p()
            r11.f8738g = r5
            com.google.android.gms.internal.measurement.U r6 = r12.f8208d
            if (r6 == 0) goto L_0x0112
            long r6 = r6.f13347b
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 == 0) goto L_0x0112
            goto L_0x0113
        L_0x0112:
            r0 = 1
        L_0x0113:
            android.content.Context r1 = r1.getApplicationContext()
            boolean r1 = r1 instanceof android.app.Application
            if (r1 == 0) goto L_0x0160
            k(r4)
            java.lang.Object r1 = r4.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            android.content.Context r1 = r1.f8732a
            android.content.Context r1 = r1.getApplicationContext()
            boolean r1 = r1 instanceof android.app.Application
            if (r1 == 0) goto L_0x016a
            java.lang.Object r1 = r4.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            android.content.Context r1 = r1.f8732a
            android.content.Context r1 = r1.getApplicationContext()
            android.app.Application r1 = (android.app.Application) r1
            I4.l r2 = r4.f8328d
            if (r2 != 0) goto L_0x0143
            I4.l r2 = new I4.l
            r2.<init>(r4)
            r4.f8328d = r2
        L_0x0143:
            if (r0 == 0) goto L_0x016a
            I4.l r0 = r4.f8328d
            r1.unregisterActivityLifecycleCallbacks(r0)
            I4.l r0 = r4.f8328d
            r1.registerActivityLifecycleCallbacks(r0)
            java.lang.Object r0 = r4.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.Y r0 = r0.f8737f
            l(r0)
            b3.W r0 = r0.f8428o
            java.lang.String r1 = "Registered activity lifecycle callback"
            r0.a(r1)
            goto L_0x016a
        L_0x0160:
            l(r3)
            b3.W r0 = r3.j
            java.lang.String r1 = "Application context is not an Application"
            r0.a(r1)
        L_0x016a:
            U3.a r0 = new U3.a
            r0.<init>((b3.C0389s0) r11, (b3.H0) r12)
            r5.v(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0389s0.<init>(b3.H0):void");
    }

    public static final void i(E e9) {
        if (e9 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void j(y yVar) {
        if (yVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void k(J j5) {
        if (j5 == null) {
            throw new IllegalStateException("Component not created");
        } else if (!j5.f8216c) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(j5.getClass())));
        }
    }

    public static final void l(C0404z0 z0Var) {
        if (z0Var == null) {
            throw new IllegalStateException("Component not created");
        } else if (!z0Var.f8838c) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(z0Var.getClass())));
        }
    }

    public static C0389s0 r(Context context, U u9, Long l5) {
        Bundle bundle;
        if (u9 != null) {
            Bundle bundle2 = u9.f13349d;
            boolean z9 = u9.f13348c;
            u9 = new U(u9.f13346a, u9.f13347b, z9, bundle2, (String) null);
        }
        D.g(context);
        D.g(context.getApplicationContext());
        if (f8727E == null) {
            synchronized (C0389s0.class) {
                try {
                    if (f8727E == null) {
                        f8727E = new C0389s0(new H0(context, u9, l5));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (!(u9 == null || (bundle = u9.f13349d) == null || !bundle.containsKey("dataCollectionDefaultEnabled"))) {
            D.g(f8727E);
            f8727E.f8754y = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        D.g(f8727E);
        return f8727E;
    }

    public final Y a() {
        Y y8 = this.f8737f;
        l(y8);
        return y8;
    }

    public final boolean b() {
        if (f() == 0) {
            return true;
        }
        return false;
    }

    public final C0381p0 c() {
        C0381p0 p0Var = this.f8738g;
        l(p0Var);
        return p0Var;
    }

    public final Context d() {
        return this.f8732a;
    }

    public final a e() {
        return this.f8741k;
    }

    public final int f() {
        Boolean bool;
        C0381p0 p0Var = this.f8738g;
        l(p0Var);
        p0Var.m();
        C0353g gVar = this.f8735d;
        if (gVar.z()) {
            return 1;
        }
        l(p0Var);
        p0Var.m();
        if (!this.f8755z) {
            return 8;
        }
        C0357h0 h0Var = this.f8736e;
        j(h0Var);
        h0Var.m();
        if (h0Var.q().contains("measurement_enabled")) {
            bool = Boolean.valueOf(h0Var.q().getBoolean("measurement_enabled", true));
        } else {
            bool = null;
        }
        if (bool == null) {
            e eVar = ((C0389s0) gVar.f2148b).f8734c;
            Boolean y8 = gVar.y("firebase_analytics_collection_enabled");
            if (y8 != null) {
                if (y8.booleanValue()) {
                    return 0;
                }
                return 4;
            } else if (this.f8754y == null || this.f8754y.booleanValue()) {
                return 0;
            } else {
                return 7;
            }
        } else if (bool.booleanValue()) {
            return 0;
        } else {
            return 3;
        }
    }

    public final e g() {
        return this.f8734c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0032, code lost:
        if (java.lang.Math.abs(android.os.SystemClock.elapsedRealtime() - r7.x) > 1000) goto L_0x0034;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h() {
        /*
            r7 = this;
            boolean r0 = r7.f8752v
            if (r0 == 0) goto L_0x0096
            b3.p0 r0 = r7.f8738g
            l(r0)
            r0.m()
            java.lang.Boolean r0 = r7.f8753w
            M2.a r1 = r7.f8741k
            if (r0 == 0) goto L_0x0034
            long r2 = r7.x
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x0034
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x008f
            r1.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r4 = r7.x
            long r2 = r2 - r4
            long r2 = java.lang.Math.abs(r2)
            r4 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x008f
        L_0x0034:
            r1.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            r7.x = r0
            b3.P1 r0 = r7.f8740i
            j(r0)
            java.lang.String r1 = "android.permission.INTERNET"
            boolean r1 = r0.K(r1)
            r2 = 0
            if (r1 == 0) goto L_0x0075
            java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r1 = r0.K(r1)
            if (r1 == 0) goto L_0x0075
            android.content.Context r1 = r7.f8732a
            L1.d r3 = O2.b.a(r1)
            boolean r3 = r3.c()
            r4 = 1
            if (r3 != 0) goto L_0x0074
            b3.g r3 = r7.f8735d
            boolean r3 = r3.p()
            if (r3 != 0) goto L_0x0074
            boolean r3 = b3.P1.d0(r1)
            if (r3 == 0) goto L_0x0075
            boolean r1 = b3.P1.F(r1)
            if (r1 == 0) goto L_0x0075
        L_0x0074:
            r2 = 1
        L_0x0075:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            r7.f8753w = r1
            if (r2 == 0) goto L_0x008f
            b3.P r1 = r7.q()
            java.lang.String r1 = r1.t()
            boolean r0 = r0.q(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r7.f8753w = r0
        L_0x008f:
            java.lang.Boolean r0 = r7.f8753w
            boolean r0 = r0.booleanValue()
            return r0
        L_0x0096:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "AppMeasurement is not initialized"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0389s0.h():boolean");
    }

    public final T m() {
        return this.j;
    }

    public final S n() {
        k(this.f8747q);
        return this.f8747q;
    }

    public final C0376n1 o() {
        k(this.f8748r);
        return this.f8748r;
    }

    public final r p() {
        l(this.f8749s);
        return this.f8749s;
    }

    public final P q() {
        k(this.f8750t);
        return this.f8750t;
    }
}
