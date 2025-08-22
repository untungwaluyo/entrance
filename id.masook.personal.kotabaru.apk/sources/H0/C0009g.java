package H0;

import L8.h;
import c5.C0459a;

/* renamed from: H0.g  reason: case insensitive filesystem */
public final class C0009g {

    /* renamed from: a  reason: collision with root package name */
    public final h f1658a;

    /* renamed from: b  reason: collision with root package name */
    public int f1659b = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f1660c = -1;

    /* renamed from: d  reason: collision with root package name */
    public int f1661d = -1;

    public C0009g(h hVar) {
        this.f1658a = hVar;
    }

    public final void a() {
        int i6 = this.f1659b;
        if (i6 != 0) {
            h hVar = this.f1658a;
            if (i6 == 1) {
                hVar.z(this.f1660c, this.f1661d);
            } else if (i6 == 2) {
                hVar.A(this.f1660c, this.f1661d);
            } else if (i6 == 3) {
                ((H) hVar.f3856b).f1582a.d(this.f1660c, this.f1661d, (C0459a) null);
            }
            this.f1659b = 0;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r4.f1660c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(int r5, int r6) {
        /*
            r4 = this;
            int r0 = r4.f1659b
            r1 = 3
            if (r0 != r1) goto L_0x0020
            int r0 = r4.f1660c
            int r2 = r4.f1661d
            int r2 = r2 + r0
            if (r5 > r2) goto L_0x0020
            int r3 = r5 + r6
            if (r3 < r0) goto L_0x0020
            int r5 = java.lang.Math.min(r5, r0)
            r4.f1660c = r5
            int r5 = java.lang.Math.max(r2, r3)
            int r6 = r4.f1660c
            int r5 = r5 - r6
            r4.f1661d = r5
            return
        L_0x0020:
            r4.a()
            r4.f1660c = r5
            r4.f1661d = r6
            r4.f1659b = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0009g.b(int, int):void");
    }

    public final void c(int i6, int i9) {
        a();
        ((H) this.f1658a.f3856b).f1582a.c(i6, i9);
    }
}
