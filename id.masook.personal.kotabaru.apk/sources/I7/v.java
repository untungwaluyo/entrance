package I7;

public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final int f2839a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2840b;

    public v(int i6, Object obj) {
        this.f2839a = i6;
        this.f2840b = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (I7.v) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof I7.v
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            I7.v r5 = (I7.v) r5
            int r1 = r5.f2839a
            int r3 = r4.f2839a
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            java.lang.Object r1 = r4.f2840b
            java.lang.Object r5 = r5.f2840b
            boolean r5 = kotlin.jvm.internal.k.a(r1, r5)
            if (r5 != 0) goto L_0x001e
            return r2
        L_0x001e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I7.v.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        int i9 = this.f2839a * 31;
        Object obj = this.f2840b;
        if (obj == null) {
            i6 = 0;
        } else {
            i6 = obj.hashCode();
        }
        return i9 + i6;
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f2839a + ", value=" + this.f2840b + ')';
    }
}
