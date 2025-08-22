package Z1;

public final class b implements d, c {

    /* renamed from: a  reason: collision with root package name */
    public final Object f6595a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f6596b;

    /* renamed from: c  reason: collision with root package name */
    public volatile c f6597c;

    /* renamed from: d  reason: collision with root package name */
    public volatile c f6598d;

    /* renamed from: e  reason: collision with root package name */
    public int f6599e = 3;

    /* renamed from: f  reason: collision with root package name */
    public int f6600f = 3;

    public b(Object obj, d dVar) {
        this.f6595a = obj;
        this.f6596b = dVar;
    }

    /* JADX WARNING: type inference failed for: r4v2, types: [Z1.d, java.lang.Object] */
    public final void a(c cVar) {
        synchronized (this.f6595a) {
            try {
                if (cVar.equals(this.f6597c)) {
                    this.f6599e = 4;
                } else if (cVar.equals(this.f6598d)) {
                    this.f6600f = 4;
                }
                ? r42 = this.f6596b;
                if (r42 != 0) {
                    r42.a(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f6595a) {
            try {
                if (this.f6599e == 1) {
                    this.f6599e = 2;
                    this.f6597c.b();
                }
                if (this.f6600f == 1) {
                    this.f6600f = 2;
                    this.f6598d.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z9;
        synchronized (this.f6595a) {
            try {
                if (!this.f6597c.c()) {
                    if (!this.f6598d.c()) {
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
        synchronized (this.f6595a) {
            try {
                this.f6599e = 3;
                this.f6597c.clear();
                if (this.f6600f != 3) {
                    this.f6600f = 3;
                    this.f6598d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(c cVar) {
        if (!(cVar instanceof b)) {
            return false;
        }
        b bVar = (b) cVar;
        if (!this.f6597c.d(bVar.f6597c) || !this.f6598d.d(bVar.f6598d)) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        boolean z9;
        synchronized (this.f6595a) {
            try {
                if (this.f6599e == 3 && this.f6600f == 3) {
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
    public final boolean f(c cVar) {
        boolean z9;
        synchronized (this.f6595a) {
            ? r12 = this.f6596b;
            if ((r12 == 0 || r12.f(this)) && cVar.equals(this.f6597c)) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        return z9;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [Z1.d, java.lang.Object] */
    public final boolean g(c cVar) {
        boolean z9;
        synchronized (this.f6595a) {
            ? r02 = this.f6596b;
            if (r02 != 0) {
                if (!r02.g(this)) {
                    z9 = false;
                }
            }
            z9 = true;
        }
        return z9;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [Z1.d, java.lang.Object] */
    public final d h() {
        d dVar;
        synchronized (this.f6595a) {
            try {
                ? r12 = this.f6596b;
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
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001e, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0029, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(Z1.c r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f6595a
            monitor-enter(r0)
            Z1.c r1 = r2.f6598d     // Catch:{ all -> 0x001b }
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x001b }
            r1 = 5
            if (r3 != 0) goto L_0x001f
            r2.f6599e = r1     // Catch:{ all -> 0x001b }
            int r3 = r2.f6600f     // Catch:{ all -> 0x001b }
            r1 = 1
            if (r3 == r1) goto L_0x001d
            r2.f6600f = r1     // Catch:{ all -> 0x001b }
            Z1.c r3 = r2.f6598d     // Catch:{ all -> 0x001b }
            r3.j()     // Catch:{ all -> 0x001b }
            goto L_0x001d
        L_0x001b:
            r3 = move-exception
            goto L_0x002a
        L_0x001d:
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            return
        L_0x001f:
            r2.f6600f = r1     // Catch:{ all -> 0x001b }
            java.lang.Object r3 = r2.f6596b     // Catch:{ all -> 0x001b }
            if (r3 == 0) goto L_0x0028
            r3.i(r2)     // Catch:{ all -> 0x001b }
        L_0x0028:
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            return
        L_0x002a:
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.b.i(Z1.c):void");
    }

    public final boolean isRunning() {
        boolean z9;
        synchronized (this.f6595a) {
            try {
                z9 = true;
                if (this.f6599e != 1) {
                    if (this.f6600f != 1) {
                        z9 = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    public final void j() {
        synchronized (this.f6595a) {
            try {
                if (this.f6599e != 1) {
                    this.f6599e = 1;
                    this.f6597c.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean k() {
        boolean z9;
        synchronized (this.f6595a) {
            try {
                if (this.f6599e != 4) {
                    if (this.f6600f != 4) {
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

    /* JADX WARNING: type inference failed for: r1v0, types: [Z1.d, java.lang.Object] */
    public final boolean l(c cVar) {
        boolean z9;
        boolean z10;
        int i6;
        synchronized (this.f6595a) {
            ? r12 = this.f6596b;
            z9 = false;
            if (r12 == 0 || r12.l(this)) {
                if (this.f6599e != 5) {
                    z10 = cVar.equals(this.f6597c);
                } else if (!cVar.equals(this.f6598d) || !((i6 = this.f6600f) == 4 || i6 == 5)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    z9 = true;
                }
            }
        }
        return z9;
    }
}
