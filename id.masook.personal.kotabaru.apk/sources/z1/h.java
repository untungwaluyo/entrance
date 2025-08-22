package Z1;

import A1.c;

public final class h implements d, c {

    /* renamed from: a  reason: collision with root package name */
    public final Object f6635a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f6636b;

    /* renamed from: c  reason: collision with root package name */
    public volatile g f6637c;

    /* renamed from: d  reason: collision with root package name */
    public volatile c f6638d;

    /* renamed from: e  reason: collision with root package name */
    public int f6639e = 3;

    /* renamed from: f  reason: collision with root package name */
    public int f6640f = 3;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6641g;

    public h(Object obj, d dVar) {
        this.f6636b = obj;
        this.f6635a = dVar;
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [Z1.d, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0029, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(Z1.c r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f6636b
            monitor-enter(r0)
            Z1.c r1 = r2.f6638d     // Catch:{ all -> 0x0010 }
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x0010 }
            r1 = 4
            if (r3 == 0) goto L_0x0012
            r2.f6640f = r1     // Catch:{ all -> 0x0010 }
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return
        L_0x0010:
            r3 = move-exception
            goto L_0x002a
        L_0x0012:
            r2.f6639e = r1     // Catch:{ all -> 0x0010 }
            java.lang.Object r3 = r2.f6635a     // Catch:{ all -> 0x0010 }
            if (r3 == 0) goto L_0x001b
            r3.a(r2)     // Catch:{ all -> 0x0010 }
        L_0x001b:
            int r3 = r2.f6640f     // Catch:{ all -> 0x0010 }
            boolean r3 = A1.c.a(r3)     // Catch:{ all -> 0x0010 }
            if (r3 != 0) goto L_0x0028
            Z1.c r3 = r2.f6638d     // Catch:{ all -> 0x0010 }
            r3.clear()     // Catch:{ all -> 0x0010 }
        L_0x0028:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return
        L_0x002a:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.h.a(Z1.c):void");
    }

    public final void b() {
        synchronized (this.f6636b) {
            try {
                if (!c.a(this.f6640f)) {
                    this.f6640f = 2;
                    this.f6638d.b();
                }
                if (!c.a(this.f6639e)) {
                    this.f6639e = 2;
                    this.f6637c.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z9;
        synchronized (this.f6636b) {
            try {
                if (!this.f6638d.c()) {
                    if (!this.f6637c.c()) {
                        z9 = false;
                    }
                }
                z9 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    public final void clear() {
        synchronized (this.f6636b) {
            this.f6641g = false;
            this.f6639e = 3;
            this.f6640f = 3;
            this.f6638d.clear();
            this.f6637c.clear();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x002d A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(Z1.c r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof Z1.h
            r1 = 0
            if (r0 == 0) goto L_0x002e
            Z1.h r4 = (Z1.h) r4
            Z1.g r0 = r3.f6637c
            if (r0 != 0) goto L_0x0010
            Z1.g r0 = r4.f6637c
            if (r0 != 0) goto L_0x002e
            goto L_0x001a
        L_0x0010:
            Z1.g r0 = r3.f6637c
            Z1.g r2 = r4.f6637c
            boolean r0 = r0.d(r2)
            if (r0 == 0) goto L_0x002e
        L_0x001a:
            Z1.c r0 = r3.f6638d
            if (r0 != 0) goto L_0x0023
            Z1.c r4 = r4.f6638d
            if (r4 != 0) goto L_0x002e
            goto L_0x002d
        L_0x0023:
            Z1.c r0 = r3.f6638d
            Z1.c r4 = r4.f6638d
            boolean r4 = r0.d(r4)
            if (r4 == 0) goto L_0x002e
        L_0x002d:
            r1 = 1
        L_0x002e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.h.d(Z1.c):boolean");
    }

    public final boolean e() {
        boolean z9;
        synchronized (this.f6636b) {
            if (this.f6639e == 3) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        return z9;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [Z1.d, java.lang.Object] */
    public final boolean f(c cVar) {
        boolean z9;
        synchronized (this.f6636b) {
            try {
                ? r12 = this.f6635a;
                if ((r12 == 0 || r12.f(this)) && cVar.equals(this.f6637c) && this.f6639e != 2) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [Z1.d, java.lang.Object] */
    public final boolean g(c cVar) {
        boolean z9;
        synchronized (this.f6636b) {
            try {
                ? r12 = this.f6635a;
                if (r12 == 0 || r12.g(this)) {
                    if (!cVar.equals(this.f6637c)) {
                        if (this.f6639e != 4) {
                        }
                    }
                    z9 = true;
                }
                z9 = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [Z1.d, java.lang.Object] */
    public final d h() {
        d dVar;
        synchronized (this.f6636b) {
            try {
                ? r12 = this.f6635a;
                if (r12 != 0) {
                    dVar = r12.h();
                } else {
                    dVar = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [Z1.d, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(Z1.c r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f6636b
            monitor-enter(r0)
            Z1.g r1 = r2.f6637c     // Catch:{ all -> 0x0010 }
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x0010 }
            r1 = 5
            if (r3 != 0) goto L_0x0012
            r2.f6640f = r1     // Catch:{ all -> 0x0010 }
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return
        L_0x0010:
            r3 = move-exception
            goto L_0x001d
        L_0x0012:
            r2.f6639e = r1     // Catch:{ all -> 0x0010 }
            java.lang.Object r3 = r2.f6635a     // Catch:{ all -> 0x0010 }
            if (r3 == 0) goto L_0x001b
            r3.i(r2)     // Catch:{ all -> 0x0010 }
        L_0x001b:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return
        L_0x001d:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.h.i(Z1.c):void");
    }

    public final boolean isRunning() {
        boolean z9;
        synchronized (this.f6636b) {
            z9 = true;
            if (this.f6639e != 1) {
                z9 = false;
            }
        }
        return z9;
    }

    public final void j() {
        synchronized (this.f6636b) {
            try {
                this.f6641g = true;
                if (!(this.f6639e == 4 || this.f6640f == 1)) {
                    this.f6640f = 1;
                    this.f6638d.j();
                }
                if (this.f6641g && this.f6639e != 1) {
                    this.f6639e = 1;
                    this.f6637c.j();
                }
                this.f6641g = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean k() {
        boolean z9;
        synchronized (this.f6636b) {
            if (this.f6639e == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        return z9;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [Z1.d, java.lang.Object] */
    public final boolean l(c cVar) {
        boolean z9;
        synchronized (this.f6636b) {
            try {
                ? r12 = this.f6635a;
                if ((r12 == 0 || r12.l(this)) && cVar.equals(this.f6637c) && !c()) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z9;
    }
}
