package s7;

import java.util.List;

public final class p extends q {

    /* renamed from: a  reason: collision with root package name */
    public final int f23273a;

    /* renamed from: b  reason: collision with root package name */
    public final List f23274b;

    public p(int i6, List list) {
        this.f23273a = i6;
        this.f23274b = list;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r3 = (s7.p) r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            if (r2 == r3) goto L_0x001b
            boolean r0 = r3 instanceof s7.p
            if (r0 == 0) goto L_0x0019
            s7.p r3 = (s7.p) r3
            int r0 = r3.f23273a
            int r1 = r2.f23273a
            if (r1 != r0) goto L_0x0019
            java.util.List r0 = r2.f23274b
            java.util.List r3 = r3.f23274b
            boolean r3 = kotlin.jvm.internal.k.a(r0, r3)
            if (r3 == 0) goto L_0x0019
            goto L_0x001b
        L_0x0019:
            r3 = 0
            return r3
        L_0x001b:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: s7.p.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        int i9 = this.f23273a * 31;
        List list = this.f23274b;
        if (list != null) {
            i6 = list.hashCode();
        } else {
            i6 = 0;
        }
        return i9 + i6;
    }

    public final String toString() {
        return "Zoom.VariableZoom(maxZoom=" + this.f23273a + ", zoomRatios=" + this.f23274b + ')';
    }
}
