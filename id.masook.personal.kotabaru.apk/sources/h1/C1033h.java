package h1;

/* renamed from: h1.h  reason: case insensitive filesystem */
public final class C1033h {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f16883a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f16884b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f16885c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f16886d;

    public C1033h(boolean z9, boolean z10, boolean z11, boolean z12) {
        this.f16883a = z9;
        this.f16884b = z10;
        this.f16885c = z11;
        this.f16886d = z12;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (h1.C1033h) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof h1.C1033h
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            h1.h r5 = (h1.C1033h) r5
            boolean r1 = r5.f16883a
            boolean r3 = r4.f16883a
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            boolean r1 = r4.f16884b
            boolean r3 = r5.f16884b
            if (r1 == r3) goto L_0x001a
            return r2
        L_0x001a:
            boolean r1 = r4.f16885c
            boolean r3 = r5.f16885c
            if (r1 == r3) goto L_0x0021
            return r2
        L_0x0021:
            boolean r1 = r4.f16886d
            boolean r5 = r5.f16886d
            if (r1 == r5) goto L_0x0028
            return r2
        L_0x0028:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.C1033h.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11 = 1237;
        if (this.f16883a) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i12 = i6 * 31;
        if (this.f16884b) {
            i9 = 1231;
        } else {
            i9 = 1237;
        }
        int i13 = (i12 + i9) * 31;
        if (this.f16885c) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int i14 = (i13 + i10) * 31;
        if (this.f16886d) {
            i11 = 1231;
        }
        return i14 + i11;
    }

    public final String toString() {
        return "NetworkState(isConnected=" + this.f16883a + ", isValidated=" + this.f16884b + ", isMetered=" + this.f16885c + ", isNotRoaming=" + this.f16886d + ')';
    }
}
