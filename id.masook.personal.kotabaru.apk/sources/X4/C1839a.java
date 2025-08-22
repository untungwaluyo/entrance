package x4;

/* renamed from: x4.a  reason: case insensitive filesystem */
public final class C1839a implements e {

    /* renamed from: a  reason: collision with root package name */
    public final int f24145a;

    public C1839a(int i6) {
        this.f24145a = i6;
    }

    public final Class annotationType() {
        return e.class;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (x4.C1839a) ((x4.e) r5);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof x4.e
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            x4.e r5 = (x4.e) r5
            x4.a r5 = (x4.C1839a) r5
            int r1 = r5.f24145a
            int r3 = r4.f24145a
            if (r3 != r1) goto L_0x0020
            x4.d r1 = x4.d.f24147a
            r5.getClass()
            boolean r5 = r1.equals(r1)
            if (r5 == 0) goto L_0x0020
            goto L_0x0021
        L_0x0020:
            r0 = 0
        L_0x0021:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x4.C1839a.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (14552422 ^ this.f24145a) + (d.f24147a.hashCode() ^ 2041407134);
    }

    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f24145a + "intEncoding=" + d.f24147a + ')';
    }
}
