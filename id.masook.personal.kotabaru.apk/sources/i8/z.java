package I8;

public final class z implements G {

    /* renamed from: a  reason: collision with root package name */
    public final k f2926a;

    /* renamed from: b  reason: collision with root package name */
    public final C0109i f2927b;

    /* renamed from: c  reason: collision with root package name */
    public C f2928c;

    /* renamed from: d  reason: collision with root package name */
    public int f2929d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2930e;

    /* renamed from: f  reason: collision with root package name */
    public long f2931f;

    public z(k kVar) {
        int i6;
        this.f2926a = kVar;
        C0109i F4 = kVar.F();
        this.f2927b = F4;
        C c9 = F4.f2892a;
        this.f2928c = c9;
        if (c9 != null) {
            i6 = c9.f2854b;
        } else {
            i6 = -1;
        }
        this.f2929d = i6;
    }

    public final I G() {
        return this.f2926a.G();
    }

    public final void close() {
        this.f2930e = true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
        if (r3 == r5.f2854b) goto L_0x002b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long h(I8.C0109i r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.k.f(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L_0x006c
            boolean r3 = r8.f2930e
            if (r3 != 0) goto L_0x0064
            I8.C r3 = r8.f2928c
            I8.i r4 = r8.f2927b
            if (r3 == 0) goto L_0x002b
            I8.C r5 = r4.f2892a
            if (r3 != r5) goto L_0x0023
            int r3 = r8.f2929d
            kotlin.jvm.internal.k.c(r5)
            int r5 = r5.f2854b
            if (r3 != r5) goto L_0x0023
            goto L_0x002b
        L_0x0023:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L_0x002b:
            if (r2 != 0) goto L_0x002e
            return r0
        L_0x002e:
            long r0 = r8.f2931f
            r2 = 1
            long r0 = r0 + r2
            I8.k r2 = r8.f2926a
            boolean r0 = r2.L(r0)
            if (r0 != 0) goto L_0x003e
            r9 = -1
            return r9
        L_0x003e:
            I8.C r0 = r8.f2928c
            if (r0 != 0) goto L_0x004c
            I8.C r0 = r4.f2892a
            if (r0 == 0) goto L_0x004c
            r8.f2928c = r0
            int r0 = r0.f2854b
            r8.f2929d = r0
        L_0x004c:
            long r0 = r4.f2893b
            long r2 = r8.f2931f
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            I8.i r2 = r8.f2927b
            long r4 = r8.f2931f
            r3 = r9
            r6 = r10
            r2.o(r3, r4, r6)
            long r0 = r8.f2931f
            long r0 = r0 + r10
            r8.f2931f = r0
            return r10
        L_0x0064:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L_0x006c:
            java.lang.String r9 = "byteCount < 0: "
            java.lang.String r9 = A1.c.h(r10, r9)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: I8.z.h(I8.i, long):long");
    }
}
