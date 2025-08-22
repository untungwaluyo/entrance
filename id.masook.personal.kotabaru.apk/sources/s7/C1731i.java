package s7;

import A1.c;

/* renamed from: s7.i  reason: case insensitive filesystem */
public final class C1731i implements C1730h {

    /* renamed from: a  reason: collision with root package name */
    public final int f23250a;

    /* renamed from: b  reason: collision with root package name */
    public final int f23251b;

    public C1731i(int i6, int i9) {
        this.f23250a = i6;
        this.f23251b = i9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r3 = (s7.C1731i) r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            if (r2 == r3) goto L_0x0017
            boolean r0 = r3 instanceof s7.C1731i
            if (r0 == 0) goto L_0x0015
            s7.i r3 = (s7.C1731i) r3
            int r0 = r3.f23250a
            int r1 = r2.f23250a
            if (r1 != r0) goto L_0x0015
            int r0 = r2.f23251b
            int r3 = r3.f23251b
            if (r0 != r3) goto L_0x0015
            goto L_0x0017
        L_0x0015:
            r3 = 0
            return r3
        L_0x0017:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: s7.C1731i.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (this.f23250a * 31) + this.f23251b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Resolution(width=");
        sb.append(this.f23250a);
        sb.append(", height=");
        return c.l(sb, this.f23251b, ")");
    }
}
