package d5;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final int f15721a;

    /* renamed from: b  reason: collision with root package name */
    public final int f15722b;

    /* renamed from: c  reason: collision with root package name */
    public final int f15723c;

    /* renamed from: d  reason: collision with root package name */
    public final String f15724d;

    public j(String str, int i6, int i9, int i10) {
        this.f15721a = i6;
        this.f15722b = i9;
        this.f15723c = i10;
        this.f15724d = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (d5.j) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof d5.j
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            d5.j r5 = (d5.j) r5
            int r1 = r5.f15721a
            int r3 = r4.f15721a
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            int r1 = r4.f15722b
            int r3 = r5.f15722b
            if (r1 == r3) goto L_0x001a
            return r2
        L_0x001a:
            int r1 = r4.f15723c
            int r3 = r5.f15723c
            if (r1 == r3) goto L_0x0021
            return r2
        L_0x0021:
            java.lang.String r1 = r4.f15724d
            java.lang.String r5 = r5.f15724d
            boolean r5 = kotlin.jvm.internal.k.a(r1, r5)
            if (r5 != 0) goto L_0x002c
            return r2
        L_0x002c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d5.j.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        int i9 = ((((this.f15721a * 31) + this.f15722b) * 31) + this.f15723c) * 31;
        String str = this.f15724d;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        return i9 + i6;
    }

    public final String toString() {
        return "ViewConfig(dayViewRes=" + this.f15721a + ", monthHeaderRes=" + this.f15722b + ", monthFooterRes=" + this.f15723c + ", monthViewClass=" + this.f15724d + ')';
    }
}
