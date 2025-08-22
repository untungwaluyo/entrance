package e5;

import android.support.v4.media.session.h;

/* renamed from: e5.a  reason: case insensitive filesystem */
public final class C0873a {

    /* renamed from: a  reason: collision with root package name */
    public final int f15877a;

    /* renamed from: b  reason: collision with root package name */
    public final int f15878b;

    public C0873a(int i6, int i9) {
        this.f15877a = i6;
        this.f15878b = i9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (e5.C0873a) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof e5.C0873a
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            e5.a r5 = (e5.C0873a) r5
            int r1 = r5.f15877a
            int r3 = r4.f15877a
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            int r1 = r4.f15878b
            int r5 = r5.f15878b
            if (r1 == r5) goto L_0x001a
            return r2
        L_0x001a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.C0873a.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (this.f15877a * 31) + this.f15878b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Size(width=");
        sb.append(this.f15877a);
        sb.append(", height=");
        return h.o(sb, this.f15878b, ')');
    }
}
