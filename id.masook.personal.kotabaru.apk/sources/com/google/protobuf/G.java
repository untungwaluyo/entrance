package com.google.protobuf;

public final class G {

    /* renamed from: a  reason: collision with root package name */
    public final G0 f14359a;

    /* renamed from: b  reason: collision with root package name */
    public final int f14360b;

    public G(int i6, G0 g0) {
        this.f14359a = g0;
        this.f14360b = i6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r4 = (com.google.protobuf.G) r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.google.protobuf.G
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            com.google.protobuf.G r4 = (com.google.protobuf.G) r4
            com.google.protobuf.G0 r0 = r4.f14359a
            com.google.protobuf.G0 r2 = r3.f14359a
            if (r2 != r0) goto L_0x0015
            int r0 = r3.f14360b
            int r4 = r4.f14360b
            if (r0 != r4) goto L_0x0015
            r1 = 1
        L_0x0015:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.G.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f14359a) * 65535) + this.f14360b;
    }
}
