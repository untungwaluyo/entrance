package com.bumptech.glide;

import E2.e;
import U1.c;
import W1.b;
import W1.g;
import W1.i;
import W1.u;
import W1.v;
import Z1.a;
import Z1.f;
import a2.C0261c;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

public final class m implements ComponentCallbacks2, i {

    /* renamed from: k  reason: collision with root package name */
    public static final f f9298k;

    /* renamed from: a  reason: collision with root package name */
    public final b f9299a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f9300b;

    /* renamed from: c  reason: collision with root package name */
    public final g f9301c;

    /* renamed from: d  reason: collision with root package name */
    public final u f9302d;

    /* renamed from: e  reason: collision with root package name */
    public final W1.m f9303e;

    /* renamed from: f  reason: collision with root package name */
    public final v f9304f = new v();

    /* renamed from: g  reason: collision with root package name */
    public final e f9305g;

    /* renamed from: h  reason: collision with root package name */
    public final b f9306h;

    /* renamed from: i  reason: collision with root package name */
    public final CopyOnWriteArrayList f9307i;
    public f j;

    static {
        f fVar = (f) new a().d(Bitmap.class);
        fVar.f6591n = true;
        f9298k = fVar;
        ((f) new a().d(c.class)).f6591n = true;
        f fVar2 = (f) ((f) ((f) new a().e(J1.m.f3036c)).m()).q(true);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: W1.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: W1.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: W1.c} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m(com.bumptech.glide.b r7, W1.g r8, W1.m r9, android.content.Context r10) {
        /*
            r6 = this;
            W1.u r0 = new W1.u
            r1 = 2
            r0.<init>((int) r1)
            d4.b r1 = r7.f9222f
            r6.<init>()
            W1.v r2 = new W1.v
            r2.<init>()
            r6.f9304f = r2
            E2.e r2 = new E2.e
            r3 = 21
            r2.<init>((java.lang.Object) r6, (int) r3)
            r6.f9305g = r2
            r6.f9299a = r7
            r6.f9301c = r8
            r6.f9303e = r9
            r6.f9302d = r0
            r6.f9300b = r10
            android.content.Context r9 = r10.getApplicationContext()
            com.bumptech.glide.l r10 = new com.bumptech.glide.l
            r10.<init>(r6, r0)
            r1.getClass()
            java.lang.String r0 = "android.permission.ACCESS_NETWORK_STATE"
            int r0 = K.e.a(r9, r0)
            r1 = 0
            r3 = 1
            if (r0 != 0) goto L_0x003d
            r0 = 1
            goto L_0x003e
        L_0x003d:
            r0 = 0
        L_0x003e:
            java.lang.String r4 = "ConnectivityMonitor"
            r5 = 3
            android.util.Log.isLoggable(r4, r5)
            if (r0 == 0) goto L_0x004c
            W1.c r0 = new W1.c
            r0.<init>(r9, r10)
            goto L_0x0051
        L_0x004c:
            W1.k r0 = new W1.k
            r0.<init>()
        L_0x0051:
            r6.f9306h = r0
            java.util.ArrayList r9 = r7.f9223g
            monitor-enter(r9)
            java.util.ArrayList r10 = r7.f9223g     // Catch:{ all -> 0x0096 }
            boolean r10 = r10.contains(r6)     // Catch:{ all -> 0x0096 }
            if (r10 != 0) goto L_0x0098
            java.util.ArrayList r10 = r7.f9223g     // Catch:{ all -> 0x0096 }
            r10.add(r6)     // Catch:{ all -> 0x0096 }
            monitor-exit(r9)     // Catch:{ all -> 0x0096 }
            char[] r9 = d2.m.f15672a
            android.os.Looper r9 = android.os.Looper.myLooper()
            android.os.Looper r10 = android.os.Looper.getMainLooper()
            if (r9 != r10) goto L_0x0071
            r1 = 1
        L_0x0071:
            if (r1 != 0) goto L_0x007b
            android.os.Handler r9 = d2.m.f()
            r9.post(r2)
            goto L_0x007e
        L_0x007b:
            r8.d(r6)
        L_0x007e:
            r8.d(r0)
            java.util.concurrent.CopyOnWriteArrayList r8 = new java.util.concurrent.CopyOnWriteArrayList
            com.bumptech.glide.e r9 = r7.f9219c
            java.util.List r9 = r9.f9237e
            r8.<init>(r9)
            r6.f9307i = r8
            com.bumptech.glide.e r7 = r7.f9219c
            Z1.f r7 = r7.a()
            r6.p(r7)
            return
        L_0x0096:
            r7 = move-exception
            goto L_0x00a0
        L_0x0098:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0096 }
            java.lang.String r8 = "Cannot register already registered manager"
            r7.<init>(r8)     // Catch:{ all -> 0x0096 }
            throw r7     // Catch:{ all -> 0x0096 }
        L_0x00a0:
            monitor-exit(r9)     // Catch:{ all -> 0x0096 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.m.<init>(com.bumptech.glide.b, W1.g, W1.m, android.content.Context):void");
    }

    public final synchronized void a() {
        this.f9304f.a();
        n();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002f, code lost:
        if (r1 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0031, code lost:
        r5.i((Z1.c) null);
        r1.clear();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(a2.C0261c r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L_0x0003
            return
        L_0x0003:
            boolean r0 = r4.q(r5)
            Z1.c r1 = r5.f()
            if (r0 != 0) goto L_0x003b
            com.bumptech.glide.b r0 = r4.f9299a
            java.util.ArrayList r2 = r0.f9223g
            monitor-enter(r2)
            java.util.ArrayList r0 = r0.f9223g     // Catch:{ all -> 0x002c }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x002c }
        L_0x0018:
            boolean r3 = r0.hasNext()     // Catch:{ all -> 0x002c }
            if (r3 == 0) goto L_0x002e
            java.lang.Object r3 = r0.next()     // Catch:{ all -> 0x002c }
            com.bumptech.glide.m r3 = (com.bumptech.glide.m) r3     // Catch:{ all -> 0x002c }
            boolean r3 = r3.q(r5)     // Catch:{ all -> 0x002c }
            if (r3 == 0) goto L_0x0018
            monitor-exit(r2)     // Catch:{ all -> 0x002c }
            goto L_0x003b
        L_0x002c:
            r5 = move-exception
            goto L_0x0039
        L_0x002e:
            monitor-exit(r2)     // Catch:{ all -> 0x002c }
            if (r1 == 0) goto L_0x003b
            r0 = 0
            r5.i(r0)
            r1.clear()
            goto L_0x003b
        L_0x0039:
            monitor-exit(r2)     // Catch:{ all -> 0x002c }
            throw r5
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.m.b(a2.c):void");
    }

    public final synchronized void c() {
        o();
        this.f9304f.c();
    }

    public final synchronized void d() {
        this.f9304f.d();
        e();
        u uVar = this.f9302d;
        Iterator it = d2.m.e((Set) uVar.f6192c).iterator();
        while (it.hasNext()) {
            uVar.b((Z1.c) it.next());
        }
        ((HashSet) uVar.f6193d).clear();
        this.f9301c.b(this);
        this.f9301c.b(this.f9306h);
        d2.m.f().removeCallbacks(this.f9305g);
        this.f9299a.c(this);
    }

    public final synchronized void e() {
        try {
            Iterator it = d2.m.e(this.f9304f.f6194a).iterator();
            while (it.hasNext()) {
                b((C0261c) it.next());
            }
            this.f9304f.f6194a.clear();
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void n() {
        u uVar = this.f9302d;
        uVar.f6191b = true;
        Iterator it = d2.m.e((Set) uVar.f6192c).iterator();
        while (it.hasNext()) {
            Z1.c cVar = (Z1.c) it.next();
            if (cVar.isRunning()) {
                cVar.b();
                ((HashSet) uVar.f6193d).add(cVar);
            }
        }
    }

    public final synchronized void o() {
        u uVar = this.f9302d;
        uVar.f6191b = false;
        Iterator it = d2.m.e((Set) uVar.f6192c).iterator();
        while (it.hasNext()) {
            Z1.c cVar = (Z1.c) it.next();
            if (!cVar.k() && !cVar.isRunning()) {
                cVar.j();
            }
        }
        ((HashSet) uVar.f6193d).clear();
    }

    public final void onConfigurationChanged(Configuration configuration) {
    }

    public final void onLowMemory() {
    }

    public final void onTrimMemory(int i6) {
    }

    public final synchronized void p(f fVar) {
        f fVar2 = (f) fVar.clone();
        fVar2.b();
        this.j = fVar2;
    }

    public final synchronized boolean q(C0261c cVar) {
        Z1.c f9 = cVar.f();
        if (f9 == null) {
            return true;
        }
        if (!this.f9302d.b(f9)) {
            return false;
        }
        this.f9304f.f6194a.remove(cVar);
        cVar.i((Z1.c) null);
        return true;
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.f9302d + ", treeNode=" + this.f9303e + "}";
    }
}
