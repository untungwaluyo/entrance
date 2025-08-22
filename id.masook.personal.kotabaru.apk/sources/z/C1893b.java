package z;

import g6.V;
import java.util.ArrayList;

/* renamed from: z.b  reason: case insensitive filesystem */
public class C1893b {

    /* renamed from: a  reason: collision with root package name */
    public f f24557a = null;

    /* renamed from: b  reason: collision with root package name */
    public float f24558b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f24559c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final C1892a f24560d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f24561e = false;

    public C1893b(V v9) {
        this.f24560d = new C1892a(this, v9);
    }

    public final void a(C1894c cVar, int i6) {
        this.f24560d.g(cVar.j(i6), 1.0f);
        this.f24560d.g(cVar.j(i6), -1.0f);
    }

    public final void b(f fVar, f fVar2, f fVar3, int i6) {
        boolean z9 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z9 = true;
            }
            this.f24558b = (float) i6;
        }
        if (!z9) {
            this.f24560d.g(fVar, -1.0f);
            this.f24560d.g(fVar2, 1.0f);
            this.f24560d.g(fVar3, 1.0f);
            return;
        }
        this.f24560d.g(fVar, 1.0f);
        this.f24560d.g(fVar2, -1.0f);
        this.f24560d.g(fVar3, -1.0f);
    }

    public final void c(f fVar, f fVar2, f fVar3, int i6) {
        boolean z9 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z9 = true;
            }
            this.f24558b = (float) i6;
        }
        if (!z9) {
            this.f24560d.g(fVar, -1.0f);
            this.f24560d.g(fVar2, 1.0f);
            this.f24560d.g(fVar3, -1.0f);
            return;
        }
        this.f24560d.g(fVar, 1.0f);
        this.f24560d.g(fVar2, -1.0f);
        this.f24560d.g(fVar3, 1.0f);
    }

    public f d(boolean[] zArr) {
        return f(zArr, (f) null);
    }

    public boolean e() {
        if (this.f24557a == null && this.f24558b == 0.0f && this.f24560d.d() == 0) {
            return true;
        }
        return false;
    }

    public final f f(boolean[] zArr, f fVar) {
        int i6;
        int d9 = this.f24560d.d();
        f fVar2 = null;
        float f9 = 0.0f;
        for (int i9 = 0; i9 < d9; i9++) {
            float f10 = this.f24560d.f(i9);
            if (f10 < 0.0f) {
                f e9 = this.f24560d.e(i9);
                if ((zArr == null || !zArr[e9.f24584b]) && e9 != fVar && (((i6 = e9.f24593l) == 3 || i6 == 4) && f10 < f9)) {
                    f9 = f10;
                    fVar2 = e9;
                }
            }
        }
        return fVar2;
    }

    public final void g(f fVar) {
        f fVar2 = this.f24557a;
        if (fVar2 != null) {
            this.f24560d.g(fVar2, -1.0f);
            this.f24557a.f24585c = -1;
            this.f24557a = null;
        }
        float h5 = this.f24560d.h(fVar, true) * -1.0f;
        this.f24557a = fVar;
        if (h5 != 1.0f) {
            this.f24558b /= h5;
            C1892a aVar = this.f24560d;
            int i6 = aVar.f24555h;
            int i9 = 0;
            while (i6 != -1 && i9 < aVar.f24548a) {
                float[] fArr = aVar.f24554g;
                fArr[i6] = fArr[i6] / h5;
                i6 = aVar.f24553f[i6];
                i9++;
            }
        }
    }

    public final void h(C1894c cVar, f fVar, boolean z9) {
        if (fVar != null && fVar.f24588f) {
            float c9 = this.f24560d.c(fVar);
            this.f24558b = (fVar.f24587e * c9) + this.f24558b;
            this.f24560d.h(fVar, z9);
            if (z9) {
                fVar.b(this);
            }
            if (this.f24560d.d() == 0) {
                this.f24561e = true;
                cVar.f24564b = true;
            }
        }
    }

    public void i(C1894c cVar, C1893b bVar, boolean z9) {
        C1892a aVar = this.f24560d;
        aVar.getClass();
        float c9 = aVar.c(bVar.f24557a);
        aVar.h(bVar.f24557a, z9);
        C1892a aVar2 = bVar.f24560d;
        int d9 = aVar2.d();
        for (int i6 = 0; i6 < d9; i6++) {
            f e9 = aVar2.e(i6);
            aVar.a(e9, aVar2.c(e9) * c9, z9);
        }
        this.f24558b = (bVar.f24558b * c9) + this.f24558b;
        if (z9) {
            bVar.f24557a.b(this);
        }
        if (this.f24557a != null && this.f24560d.d() == 0) {
            this.f24561e = true;
            cVar.f24564b = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0047, code lost:
        r7 = r10.f24560d.f(r3);
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0082  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r10 = this;
            z.f r0 = r10.f24557a
            if (r0 != 0) goto L_0x0007
            java.lang.String r0 = "0"
            goto L_0x0017
        L_0x0007:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            z.f r1 = r10.f24557a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L_0x0017:
            java.lang.String r1 = " = "
            java.lang.String r0 = kotlin.jvm.internal.j.f(r0, r1)
            float r1 = r10.f24558b
            r2 = 1
            r3 = 0
            r4 = 0
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x0035
            java.lang.StringBuilder r0 = z.e.b(r0)
            float r1 = r10.f24558b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 1
            goto L_0x0036
        L_0x0035:
            r1 = 0
        L_0x0036:
            z.a r5 = r10.f24560d
            int r5 = r5.d()
        L_0x003c:
            if (r3 >= r5) goto L_0x009d
            z.a r6 = r10.f24560d
            z.f r6 = r6.e(r3)
            if (r6 != 0) goto L_0x0047
            goto L_0x009a
        L_0x0047:
            z.a r7 = r10.f24560d
            float r7 = r7.f(r3)
            int r8 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r8 != 0) goto L_0x0052
            goto L_0x009a
        L_0x0052:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L_0x0067
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 >= 0) goto L_0x0077
            java.lang.String r1 = "- "
            java.lang.String r0 = kotlin.jvm.internal.j.f(r0, r1)
        L_0x0064:
            float r7 = r7 * r9
            goto L_0x0077
        L_0x0067:
            if (r8 <= 0) goto L_0x0070
            java.lang.String r1 = " + "
            java.lang.String r0 = kotlin.jvm.internal.j.f(r0, r1)
            goto L_0x0077
        L_0x0070:
            java.lang.String r1 = " - "
            java.lang.String r0 = kotlin.jvm.internal.j.f(r0, r1)
            goto L_0x0064
        L_0x0077:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x0082
            java.lang.String r0 = kotlin.jvm.internal.j.f(r0, r6)
            goto L_0x0099
        L_0x0082:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L_0x0099:
            r1 = 1
        L_0x009a:
            int r3 = r3 + 1
            goto L_0x003c
        L_0x009d:
            if (r1 != 0) goto L_0x00a5
            java.lang.String r1 = "0.0"
            java.lang.String r0 = kotlin.jvm.internal.j.f(r0, r1)
        L_0x00a5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z.C1893b.toString():java.lang.String");
    }
}
