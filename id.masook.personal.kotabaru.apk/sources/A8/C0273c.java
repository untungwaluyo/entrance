package a8;

/* renamed from: a8.c  reason: case insensitive filesystem */
public final class C0273c extends C0271a {

    /* renamed from: d  reason: collision with root package name */
    public static final C0273c f6755d = new C0271a(1, 0, 1);

    public final boolean a(int i6) {
        if (this.f6748a > i6 || i6 > this.f6749b) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        r3 = (a8.C0273c) r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof a8.C0273c
            if (r0 == 0) goto L_0x0023
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L_0x0013
            r0 = r3
            a8.c r0 = (a8.C0273c) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0021
        L_0x0013:
            a8.c r3 = (a8.C0273c) r3
            int r0 = r3.f6748a
            int r1 = r2.f6748a
            if (r1 != r0) goto L_0x0023
            int r3 = r3.f6749b
            int r0 = r2.f6749b
            if (r0 != r3) goto L_0x0023
        L_0x0021:
            r3 = 1
            goto L_0x0024
        L_0x0023:
            r3 = 0
        L_0x0024:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.C0273c.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f6748a * 31) + this.f6749b;
    }

    public final boolean isEmpty() {
        if (this.f6748a > this.f6749b) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return this.f6748a + ".." + this.f6749b;
    }
}
