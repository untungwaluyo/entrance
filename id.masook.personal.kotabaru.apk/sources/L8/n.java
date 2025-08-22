package L8;

public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final Object f3872a;

    /* renamed from: b  reason: collision with root package name */
    public final l f3873b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f3874c = true;

    public n(Object obj, l lVar) {
        this.f3872a = obj;
        this.f3873b = lVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r4 = (L8.n) r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof L8.n
            r1 = 0
            if (r0 == 0) goto L_0x0018
            L8.n r4 = (L8.n) r4
            java.lang.Object r0 = r4.f3872a
            java.lang.Object r2 = r3.f3872a
            if (r2 != r0) goto L_0x0018
            L8.l r0 = r3.f3873b
            L8.l r4 = r4.f3873b
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x0018
            r1 = 1
        L_0x0018:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: L8.n.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return this.f3873b.f3869f.hashCode() + this.f3872a.hashCode();
    }
}
