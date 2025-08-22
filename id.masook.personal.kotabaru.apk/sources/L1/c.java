package L1;

import B5.d;
import E1.e;
import K5.h;
import android.content.SharedPreferences;
import android.os.Handler;
import android.util.Log;
import b3.C0357h0;
import b3.C0389s0;
import b3.H;
import b3.K1;
import com.google.android.gms.internal.measurement.C0529c1;
import d1.i;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.jvm.internal.k;

public final class c implements a {

    /* renamed from: a  reason: collision with root package name */
    public long f3688a;

    /* renamed from: b  reason: collision with root package name */
    public Object f3689b;

    /* renamed from: c  reason: collision with root package name */
    public Object f3690c;

    /* renamed from: d  reason: collision with root package name */
    public Object f3691d;

    /* renamed from: e  reason: collision with root package name */
    public Object f3692e;

    public /* synthetic */ c(K1 k12) {
        Objects.requireNonNull(k12);
        this.f3692e = k12;
    }

    public void a(i iVar) {
        Runnable runnable;
        k.f(iVar, "token");
        synchronized (this.f3691d) {
            runnable = (Runnable) ((LinkedHashMap) this.f3692e).remove(iVar);
        }
        if (runnable != null) {
            ((Handler) ((K4.c) this.f3689b).f3545b).removeCallbacks(runnable);
        }
    }

    public synchronized e b() {
        try {
            if (((e) this.f3692e) == null) {
                this.f3692e = e.r((File) this.f3690c, this.f3688a);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return (e) this.f3692e;
    }

    public void c(i iVar) {
        k.f(iVar, "token");
        d dVar = new d((Object) this, (Object) iVar, 16);
        synchronized (this.f3691d) {
            Runnable runnable = (Runnable) ((LinkedHashMap) this.f3692e).put(iVar, dVar);
        }
        ((Handler) ((K4.c) this.f3689b).f3545b).postDelayed(dVar, this.f3688a);
    }

    public boolean d(long j, C0529c1 c1Var) {
        if (((ArrayList) this.f3691d) == null) {
            this.f3691d = new ArrayList();
        }
        if (((ArrayList) this.f3690c) == null) {
            this.f3690c = new ArrayList();
        }
        if (!((ArrayList) this.f3691d).isEmpty() && ((((C0529c1) ((ArrayList) this.f3691d).get(0)).u() / 1000) / 60) / 60 != ((c1Var.u() / 1000) / 60) / 60) {
            return false;
        }
        long k2 = this.f3688a + ((long) c1Var.k());
        K1 k12 = (K1) this.f3692e;
        if (!k12.d0().w((String) null, H.f8164f1)) {
            k12.d0();
            if (k2 >= ((long) Math.max(0, ((Integer) H.j.a((Object) null)).intValue()))) {
                return false;
            }
        } else if (!((ArrayList) this.f3691d).isEmpty()) {
            k12.d0();
            if (k2 >= ((long) Math.max(0, ((Integer) H.j.a((Object) null)).intValue()))) {
                return false;
            }
        }
        this.f3688a = k2;
        ((ArrayList) this.f3691d).add(c1Var);
        ((ArrayList) this.f3690c).add(Long.valueOf(j));
        int size = ((ArrayList) this.f3691d).size();
        k12.d0();
        if (size >= Math.max(1, ((Integer) H.f8175k.a((Object) null)).intValue())) {
            return false;
        }
        return true;
    }

    public void e() {
        C0357h0 h0Var = (C0357h0) this.f3692e;
        h0Var.m();
        ((C0389s0) h0Var.f2148b).f8741k.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor edit = h0Var.q().edit();
        edit.remove((String) this.f3690c);
        edit.remove((String) this.f3691d);
        edit.putLong((String) this.f3689b, currentTimeMillis);
        edit.apply();
    }

    public File j(H1.e eVar) {
        String x = ((h) this.f3689b).x(eVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(eVar);
        }
        try {
            K4.c n5 = b().n(x);
            if (n5 != null) {
                return ((File[]) n5.f3545b)[0];
            }
            return null;
        } catch (IOException unused) {
            Log.isLoggable("DiskLruCacheWrapper", 5);
            return null;
        }
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x008e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void n(H1.e r7, C.c r8) {
        /*
            r6 = this;
            java.lang.String r0 = "Had two simultaneous puts for: "
            java.lang.Object r1 = r6.f3689b
            K5.h r1 = (K5.h) r1
            java.lang.String r1 = r1.x(r7)
            java.lang.Object r2 = r6.f3691d
            K5.h r2 = (K5.h) r2
            monitor-enter(r2)
            java.lang.Object r3 = r2.f3555b     // Catch:{ all -> 0x002b }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x002b }
            java.lang.Object r3 = r3.get(r1)     // Catch:{ all -> 0x002b }
            L1.b r3 = (L1.b) r3     // Catch:{ all -> 0x002b }
            if (r3 != 0) goto L_0x002e
            java.lang.Object r3 = r2.f3556c     // Catch:{ all -> 0x002b }
            K4.c r3 = (K4.c) r3     // Catch:{ all -> 0x002b }
            L1.b r3 = r3.H()     // Catch:{ all -> 0x002b }
            java.lang.Object r4 = r2.f3555b     // Catch:{ all -> 0x002b }
            java.util.HashMap r4 = (java.util.HashMap) r4     // Catch:{ all -> 0x002b }
            r4.put(r1, r3)     // Catch:{ all -> 0x002b }
            goto L_0x002e
        L_0x002b:
            r7 = move-exception
            goto L_0x00af
        L_0x002e:
            int r4 = r3.f3687b     // Catch:{ all -> 0x002b }
            r5 = 1
            int r4 = r4 + r5
            r3.f3687b = r4     // Catch:{ all -> 0x002b }
            monitor-exit(r2)     // Catch:{ all -> 0x002b }
            java.util.concurrent.locks.ReentrantLock r2 = r3.f3686a
            r2.lock()
            java.lang.String r2 = "DiskLruCacheWrapper"
            r3 = 2
            boolean r2 = android.util.Log.isLoggable(r2, r3)     // Catch:{ all -> 0x0047 }
            if (r2 == 0) goto L_0x0049
            java.util.Objects.toString(r7)     // Catch:{ all -> 0x0047 }
            goto L_0x0049
        L_0x0047:
            r7 = move-exception
            goto L_0x00a7
        L_0x0049:
            E1.e r7 = r6.b()     // Catch:{ IOException -> 0x0099 }
            K4.c r2 = r7.n(r1)     // Catch:{ IOException -> 0x0099 }
            if (r2 == 0) goto L_0x005b
            java.lang.Object r7 = r6.f3691d
            K5.h r7 = (K5.h) r7
            r7.G(r1)
            return
        L_0x005b:
            E1.c r7 = r7.d(r1)     // Catch:{ IOException -> 0x0099 }
            if (r7 == 0) goto L_0x008f
            java.io.File r0 = r7.h()     // Catch:{ all -> 0x0086 }
            java.lang.Object r2 = r8.f464c     // Catch:{ all -> 0x0086 }
            java.lang.Object r3 = r8.f465d     // Catch:{ all -> 0x0086 }
            H1.h r3 = (H1.h) r3     // Catch:{ all -> 0x0086 }
            java.lang.Object r8 = r8.f463b     // Catch:{ all -> 0x0086 }
            H1.b r8 = (H1.b) r8     // Catch:{ all -> 0x0086 }
            boolean r8 = r8.f(r2, r0, r3)     // Catch:{ all -> 0x0086 }
            if (r8 == 0) goto L_0x007e
            java.lang.Object r8 = r7.f909e     // Catch:{ all -> 0x0086 }
            E1.e r8 = (E1.e) r8     // Catch:{ all -> 0x0086 }
            E1.e.a(r8, r7, r5)     // Catch:{ all -> 0x0086 }
            r7.f907c = r5     // Catch:{ all -> 0x0086 }
        L_0x007e:
            boolean r8 = r7.f907c     // Catch:{ IOException -> 0x0099 }
            if (r8 != 0) goto L_0x009f
            r7.c()     // Catch:{ IOException -> 0x009f }
            goto L_0x009f
        L_0x0086:
            r8 = move-exception
            boolean r0 = r7.f907c     // Catch:{ IOException -> 0x0099 }
            if (r0 != 0) goto L_0x008e
            r7.c()     // Catch:{ IOException -> 0x008e }
        L_0x008e:
            throw r8     // Catch:{ IOException -> 0x0099 }
        L_0x008f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x0099 }
            java.lang.String r8 = r0.concat(r1)     // Catch:{ IOException -> 0x0099 }
            r7.<init>(r8)     // Catch:{ IOException -> 0x0099 }
            throw r7     // Catch:{ IOException -> 0x0099 }
        L_0x0099:
            java.lang.String r7 = "DiskLruCacheWrapper"
            r8 = 5
            android.util.Log.isLoggable(r7, r8)     // Catch:{ all -> 0x0047 }
        L_0x009f:
            java.lang.Object r7 = r6.f3691d
            K5.h r7 = (K5.h) r7
            r7.G(r1)
            return
        L_0x00a7:
            java.lang.Object r8 = r6.f3691d
            K5.h r8 = (K5.h) r8
            r8.G(r1)
            throw r7
        L_0x00af:
            monitor-exit(r2)     // Catch:{ all -> 0x002b }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: L1.c.n(H1.e, C.c):void");
    }
}
