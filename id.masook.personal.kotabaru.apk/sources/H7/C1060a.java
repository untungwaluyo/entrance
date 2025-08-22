package h7;

import S0.b;

/* renamed from: h7.a  reason: case insensitive filesystem */
public final class C1060a {

    /* renamed from: a  reason: collision with root package name */
    public final int f17138a;

    /* renamed from: b  reason: collision with root package name */
    public final C1062c f17139b;

    /* renamed from: c  reason: collision with root package name */
    public final b f17140c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f17141d;

    public C1060a(int i6, C1062c cVar, b bVar, boolean z9) {
        this.f17138a = i6;
        this.f17139b = cVar;
        this.f17140c = bVar;
        this.f17141d = z9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r3 = (h7.C1060a) r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            if (r2 == r3) goto L_0x002b
            boolean r0 = r3 instanceof h7.C1060a
            if (r0 == 0) goto L_0x0029
            h7.a r3 = (h7.C1060a) r3
            int r0 = r3.f17138a
            int r1 = r2.f17138a
            if (r1 != r0) goto L_0x0029
            h7.c r0 = r2.f17139b
            h7.c r1 = r3.f17139b
            boolean r0 = kotlin.jvm.internal.k.a(r0, r1)
            if (r0 == 0) goto L_0x0029
            S0.b r0 = r2.f17140c
            S0.b r1 = r3.f17140c
            boolean r0 = kotlin.jvm.internal.k.a(r0, r1)
            if (r0 == 0) goto L_0x0029
            boolean r0 = r2.f17141d
            boolean r3 = r3.f17141d
            if (r0 != r3) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r3 = 0
            return r3
        L_0x002b:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: h7.C1060a.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        int i9 = this.f17138a * 31;
        int i10 = 0;
        C1062c cVar = this.f17139b;
        if (cVar != null) {
            i6 = cVar.hashCode();
        } else {
            i6 = 0;
        }
        int i11 = (i9 + i6) * 31;
        b bVar = this.f17140c;
        if (bVar != null) {
            i10 = bVar.hashCode();
        }
        int i12 = (i11 + i10) * 31;
        boolean z9 = this.f17141d;
        if (z9) {
            z9 = true;
        }
        return i12 + (z9 ? 1 : 0);
    }

    public final String toString() {
        return "Characteristics(cameraId=" + this.f17138a + ", lensPosition=" + this.f17139b + ", cameraOrientation=" + this.f17140c + ", isMirrored=" + this.f17141d + ")";
    }
}
