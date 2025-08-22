package M4;

/* renamed from: M4.k  reason: case insensitive filesystem */
public final class C0129k {

    /* renamed from: a  reason: collision with root package name */
    public final C0128j f4090a;

    /* renamed from: b  reason: collision with root package name */
    public final C0128j f4091b;

    /* renamed from: c  reason: collision with root package name */
    public final double f4092c;

    public C0129k(C0128j jVar, C0128j jVar2, double d9) {
        this.f4090a = jVar;
        this.f4091b = jVar2;
        this.f4092c = d9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r8 = (M4.C0129k) r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r8 instanceof M4.C0129k
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            M4.k r8 = (M4.C0129k) r8
            M4.j r1 = r8.f4090a
            M4.j r3 = r7.f4090a
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            M4.j r1 = r7.f4091b
            M4.j r3 = r8.f4091b
            if (r1 == r3) goto L_0x001a
            return r2
        L_0x001a:
            double r3 = r7.f4092c
            double r5 = r8.f4092c
            int r8 = java.lang.Double.compare(r3, r5)
            if (r8 == 0) goto L_0x0025
            return r2
        L_0x0025:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.C0129k.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode = this.f4091b.hashCode();
        long doubleToLongBits = Double.doubleToLongBits(this.f4092c);
        return ((hashCode + (this.f4090a.hashCode() * 31)) * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    public final String toString() {
        return "DataCollectionStatus(performance=" + this.f4090a + ", crashlytics=" + this.f4091b + ", sessionSamplingRate=" + this.f4092c + ')';
    }
}
