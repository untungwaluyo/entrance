package i7;

import V7.a;

/* renamed from: i7.a  reason: case insensitive filesystem */
public final class C1121a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f17450a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f17451b;

    public C1121a(a aVar) {
        this.f17450a = false;
        this.f17451b = aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r3 = (i7.C1121a) r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            if (r2 == r3) goto L_0x001b
            boolean r0 = r3 instanceof i7.C1121a
            if (r0 == 0) goto L_0x0019
            i7.a r3 = (i7.C1121a) r3
            boolean r0 = r3.f17450a
            boolean r1 = r2.f17450a
            if (r1 != r0) goto L_0x0019
            java.lang.Object r0 = r2.f17451b
            java.lang.Object r3 = r3.f17451b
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
        throw new UnsupportedOperationException("Method not decompiled: i7.C1121a.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        boolean z9 = this.f17450a;
        if (z9) {
            z9 = true;
        }
        int i9 = (z9 ? 1 : 0) * true;
        Object obj = this.f17451b;
        if (obj != null) {
            i6 = obj.hashCode();
        } else {
            i6 = 0;
        }
        return i9 + i6;
    }

    public final String toString() {
        return "Operation(cancellable=" + this.f17450a + ", function=" + this.f17451b + ")";
    }

    public C1121a(boolean z9, a aVar) {
        this.f17450a = z9;
        this.f17451b = aVar;
    }
}
