package s7;

import A1.c;
import a8.C0271a;

/* renamed from: s7.g  reason: case insensitive filesystem */
public final class C1729g implements C1730h {

    /* renamed from: a  reason: collision with root package name */
    public final int f23248a;

    /* renamed from: b  reason: collision with root package name */
    public final int f23249b;

    public C1729g(int i6, int i9) {
        new C0271a(i6, i9, 1);
        this.f23248a = i6;
        this.f23249b = i9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r3 = (s7.C1729g) r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            if (r2 == r3) goto L_0x0017
            boolean r0 = r3 instanceof s7.C1729g
            if (r0 == 0) goto L_0x0015
            s7.g r3 = (s7.C1729g) r3
            int r0 = r3.f23248a
            int r1 = r2.f23248a
            if (r1 != r0) goto L_0x0015
            int r0 = r2.f23249b
            int r3 = r3.f23249b
            if (r0 != r3) goto L_0x0015
            goto L_0x0017
        L_0x0015:
            r3 = 0
            return r3
        L_0x0017:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: s7.C1729g.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (this.f23248a * 31) + this.f23249b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FpsRange(min=");
        sb.append(this.f23248a);
        sb.append(", max=");
        return c.l(sb, this.f23249b, ")");
    }
}
