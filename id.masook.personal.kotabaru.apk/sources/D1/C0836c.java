package d1;

import I4.w;
import android.content.Context;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import c1.C0433b;
import c1.G;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import l1.q;

/* renamed from: d1.c  reason: case insensitive filesystem */
public final class C0836c {

    /* renamed from: a  reason: collision with root package name */
    public PowerManager.WakeLock f15588a = null;

    /* renamed from: b  reason: collision with root package name */
    public final Context f15589b;

    /* renamed from: c  reason: collision with root package name */
    public final C0433b f15590c;

    /* renamed from: d  reason: collision with root package name */
    public final w f15591d;

    /* renamed from: e  reason: collision with root package name */
    public final WorkDatabase f15592e;

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f15593f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f15594g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    public final HashMap f15595h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    public final HashSet f15596i = new HashSet();
    public final ArrayList j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    public final Object f15597k = new Object();

    static {
        G.c("Processor");
    }

    public C0836c(Context context, C0433b bVar, w wVar, WorkDatabase workDatabase) {
        this.f15589b = context;
        this.f15590c = bVar;
        this.f15591d = wVar;
        this.f15592e = workDatabase;
    }

    public static boolean e(E e9, int i6) {
        if (e9 != null) {
            e9.f15576m.z(new t(i6));
            G.b().getClass();
            return true;
        }
        G.b().getClass();
        return false;
    }

    public final void a(C0834a aVar) {
        synchronized (this.f15597k) {
            this.j.add(aVar);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:13|14|15|16|17|18|(1:20)) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x003f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final d1.E b(java.lang.String r5) {
        /*
            r4 = this;
            java.util.HashMap r0 = r4.f15593f
            java.lang.Object r0 = r0.remove(r5)
            d1.E r0 = (d1.E) r0
            if (r0 == 0) goto L_0x000c
            r1 = 1
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            if (r1 != 0) goto L_0x0017
            java.util.HashMap r0 = r4.f15594g
            java.lang.Object r0 = r0.remove(r5)
            d1.E r0 = (d1.E) r0
        L_0x0017:
            java.util.HashMap r2 = r4.f15595h
            r2.remove(r5)
            if (r1 == 0) goto L_0x0057
            java.lang.Object r5 = r4.f15597k
            monitor-enter(r5)
            java.util.HashMap r1 = r4.f15593f     // Catch:{ all -> 0x0051 }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x0051 }
            if (r1 == 0) goto L_0x0053
            android.content.Context r1 = r4.f15589b     // Catch:{ all -> 0x0051 }
            int r2 = k1.C1320a.j     // Catch:{ all -> 0x0051 }
            android.content.Intent r2 = new android.content.Intent     // Catch:{ all -> 0x0051 }
            java.lang.Class<androidx.work.impl.foreground.SystemForegroundService> r3 = androidx.work.impl.foreground.SystemForegroundService.class
            r2.<init>(r1, r3)     // Catch:{ all -> 0x0051 }
            java.lang.String r1 = "ACTION_STOP_FOREGROUND"
            r2.setAction(r1)     // Catch:{ all -> 0x0051 }
            android.content.Context r1 = r4.f15589b     // Catch:{ all -> 0x003f }
            r1.startService(r2)     // Catch:{ all -> 0x003f }
            goto L_0x0046
        L_0x003f:
            c1.G r1 = c1.G.b()     // Catch:{ all -> 0x0051 }
            r1.getClass()     // Catch:{ all -> 0x0051 }
        L_0x0046:
            android.os.PowerManager$WakeLock r1 = r4.f15588a     // Catch:{ all -> 0x0051 }
            if (r1 == 0) goto L_0x0053
            r1.release()     // Catch:{ all -> 0x0051 }
            r1 = 0
            r4.f15588a = r1     // Catch:{ all -> 0x0051 }
            goto L_0x0053
        L_0x0051:
            r0 = move-exception
            goto L_0x0055
        L_0x0053:
            monitor-exit(r5)     // Catch:{ all -> 0x0051 }
            goto L_0x0057
        L_0x0055:
            monitor-exit(r5)     // Catch:{ all -> 0x0051 }
            throw r0
        L_0x0057:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.C0836c.b(java.lang.String):d1.E");
    }

    public final q c(String str) {
        synchronized (this.f15597k) {
            try {
                E d9 = d(str);
                if (d9 == null) {
                    return null;
                }
                q qVar = d9.f15565a;
                return qVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final E d(String str) {
        E e9 = (E) this.f15593f.get(str);
        if (e9 == null) {
            return (E) this.f15594g.get(str);
        }
        return e9;
    }

    public final boolean f(String str) {
        boolean z9;
        synchronized (this.f15597k) {
            if (d(str) != null) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        return z9;
    }

    public final void g(C0834a aVar) {
        synchronized (this.f15597k) {
            this.j.remove(aVar);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0081, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h(d1.i r12, V2.n r13) {
        /*
            r11 = this;
            l1.j r13 = r12.f15610a
            java.lang.String r0 = r13.f20361a
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            androidx.work.impl.WorkDatabase r1 = r11.f15592e
            c4.f r2 = new c4.f
            r3 = 1
            r2.<init>(r11, r8, r0, r3)
            A6.f r3 = new A6.f
            r4 = 7
            r3.<init>(r2, r4)
            java.lang.Object r1 = r1.s(r3)
            r7 = r1
            l1.q r7 = (l1.q) r7
            r1 = 0
            if (r7 != 0) goto L_0x003c
            c1.G r12 = c1.G.b()
            r13.toString()
            r12.getClass()
            I4.w r12 = r11.f15591d
            B5.d r0 = new B5.d
            r2 = 15
            r0.<init>((java.lang.Object) r11, (java.lang.Object) r13, (int) r2)
            java.lang.Object r12 = r12.f2686e
            H2.m r12 = (H2.m) r12
            r12.execute(r0)
            return r1
        L_0x003c:
            java.lang.Object r9 = r11.f15597k
            monitor-enter(r9)
            boolean r2 = r11.f(r0)     // Catch:{ all -> 0x006d }
            if (r2 == 0) goto L_0x0082
            java.util.HashMap r2 = r11.f15595h     // Catch:{ all -> 0x006d }
            java.lang.Object r0 = r2.get(r0)     // Catch:{ all -> 0x006d }
            java.util.Set r0 = (java.util.Set) r0     // Catch:{ all -> 0x006d }
            java.util.Iterator r2 = r0.iterator()     // Catch:{ all -> 0x006d }
            java.lang.Object r2 = r2.next()     // Catch:{ all -> 0x006d }
            d1.i r2 = (d1.i) r2     // Catch:{ all -> 0x006d }
            l1.j r2 = r2.f15610a     // Catch:{ all -> 0x006d }
            int r2 = r2.f20362b     // Catch:{ all -> 0x006d }
            int r3 = r13.f20362b     // Catch:{ all -> 0x006d }
            if (r2 != r3) goto L_0x0070
            r0.add(r12)     // Catch:{ all -> 0x006d }
            c1.G r12 = c1.G.b()     // Catch:{ all -> 0x006d }
            r13.toString()     // Catch:{ all -> 0x006d }
            r12.getClass()     // Catch:{ all -> 0x006d }
            goto L_0x0080
        L_0x006d:
            r12 = move-exception
            goto L_0x00f9
        L_0x0070:
            I4.w r12 = r11.f15591d     // Catch:{ all -> 0x006d }
            B5.d r0 = new B5.d     // Catch:{ all -> 0x006d }
            r2 = 15
            r0.<init>((java.lang.Object) r11, (java.lang.Object) r13, (int) r2)     // Catch:{ all -> 0x006d }
            java.lang.Object r12 = r12.f2686e     // Catch:{ all -> 0x006d }
            H2.m r12 = (H2.m) r12     // Catch:{ all -> 0x006d }
            r12.execute(r0)     // Catch:{ all -> 0x006d }
        L_0x0080:
            monitor-exit(r9)     // Catch:{ all -> 0x006d }
            return r1
        L_0x0082:
            int r2 = r7.f20402t     // Catch:{ all -> 0x006d }
            int r3 = r13.f20362b     // Catch:{ all -> 0x006d }
            if (r2 == r3) goto L_0x009a
            I4.w r12 = r11.f15591d     // Catch:{ all -> 0x006d }
            B5.d r0 = new B5.d     // Catch:{ all -> 0x006d }
            r2 = 15
            r0.<init>((java.lang.Object) r11, (java.lang.Object) r13, (int) r2)     // Catch:{ all -> 0x006d }
            java.lang.Object r12 = r12.f2686e     // Catch:{ all -> 0x006d }
            H2.m r12 = (H2.m) r12     // Catch:{ all -> 0x006d }
            r12.execute(r0)     // Catch:{ all -> 0x006d }
            monitor-exit(r9)     // Catch:{ all -> 0x006d }
            return r1
        L_0x009a:
            n4.b r10 = new n4.b     // Catch:{ all -> 0x006d }
            android.content.Context r2 = r11.f15589b     // Catch:{ all -> 0x006d }
            c1.b r3 = r11.f15590c     // Catch:{ all -> 0x006d }
            I4.w r4 = r11.f15591d     // Catch:{ all -> 0x006d }
            androidx.work.impl.WorkDatabase r6 = r11.f15592e     // Catch:{ all -> 0x006d }
            r1 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x006d }
            d1.E r1 = new d1.E     // Catch:{ all -> 0x006d }
            r1.<init>(r10)     // Catch:{ all -> 0x006d }
            I4.w r2 = r1.f15568d     // Catch:{ all -> 0x006d }
            java.lang.Object r2 = r2.f2684c     // Catch:{ all -> 0x006d }
            f8.r r2 = (f8.r) r2     // Catch:{ all -> 0x006d }
            f8.Z r3 = f8.C0966w.c()     // Catch:{ all -> 0x006d }
            r2.getClass()     // Catch:{ all -> 0x006d }
            L7.i r2 = Q2.e.w(r2, r3)     // Catch:{ all -> 0x006d }
            d1.A r3 = new d1.A     // Catch:{ all -> 0x006d }
            r4 = 0
            r3.<init>(r1, r4)     // Catch:{ all -> 0x006d }
            y.l r2 = com.bumptech.glide.d.u(r2, r3)     // Catch:{ all -> 0x006d }
            I4.h r3 = new I4.h     // Catch:{ all -> 0x006d }
            r4 = 5
            r3.<init>(r11, r2, r1, r4)     // Catch:{ all -> 0x006d }
            I4.w r4 = r11.f15591d     // Catch:{ all -> 0x006d }
            java.lang.Object r4 = r4.f2686e     // Catch:{ all -> 0x006d }
            H2.m r4 = (H2.m) r4     // Catch:{ all -> 0x006d }
            y.k r2 = r2.f24363b     // Catch:{ all -> 0x006d }
            r2.b(r3, r4)     // Catch:{ all -> 0x006d }
            java.util.HashMap r2 = r11.f15594g     // Catch:{ all -> 0x006d }
            r2.put(r0, r1)     // Catch:{ all -> 0x006d }
            java.util.HashSet r1 = new java.util.HashSet     // Catch:{ all -> 0x006d }
            r1.<init>()     // Catch:{ all -> 0x006d }
            r1.add(r12)     // Catch:{ all -> 0x006d }
            java.util.HashMap r12 = r11.f15595h     // Catch:{ all -> 0x006d }
            r12.put(r0, r1)     // Catch:{ all -> 0x006d }
            monitor-exit(r9)     // Catch:{ all -> 0x006d }
            c1.G r12 = c1.G.b()
            r13.toString()
            r12.getClass()
            r12 = 1
            return r12
        L_0x00f9:
            monitor-exit(r9)     // Catch:{ all -> 0x006d }
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.C0836c.h(d1.i, V2.n):boolean");
    }

    public final void i(i iVar, int i6) {
        String str = iVar.f15610a.f20361a;
        synchronized (this.f15597k) {
            try {
                if (this.f15593f.get(str) != null) {
                    G.b().getClass();
                    return;
                }
                Set set = (Set) this.f15595h.get(str);
                if (set != null) {
                    if (set.contains(iVar)) {
                        E b9 = b(str);
                        e(b9, i6);
                    }
                }
            } finally {
            }
        }
    }
}
