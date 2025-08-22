package z;

import java.util.Arrays;

public final class f implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public boolean f24583a;

    /* renamed from: b  reason: collision with root package name */
    public int f24584b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f24585c = -1;

    /* renamed from: d  reason: collision with root package name */
    public int f24586d = 0;

    /* renamed from: e  reason: collision with root package name */
    public float f24587e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f24588f = false;

    /* renamed from: g  reason: collision with root package name */
    public final float[] f24589g = new float[9];

    /* renamed from: h  reason: collision with root package name */
    public final float[] f24590h = new float[9];

    /* renamed from: i  reason: collision with root package name */
    public C1893b[] f24591i = new C1893b[16];
    public int j = 0;

    /* renamed from: k  reason: collision with root package name */
    public int f24592k = 0;

    /* renamed from: l  reason: collision with root package name */
    public int f24593l;

    public f(int i6) {
        this.f24593l = i6;
    }

    public final void a(C1893b bVar) {
        int i6 = 0;
        while (true) {
            int i9 = this.j;
            if (i6 >= i9) {
                C1893b[] bVarArr = this.f24591i;
                if (i9 >= bVarArr.length) {
                    this.f24591i = (C1893b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                C1893b[] bVarArr2 = this.f24591i;
                int i10 = this.j;
                bVarArr2[i10] = bVar;
                this.j = i10 + 1;
                return;
            } else if (this.f24591i[i6] != bVar) {
                i6++;
            } else {
                return;
            }
        }
    }

    public final void b(C1893b bVar) {
        int i6 = this.j;
        int i9 = 0;
        while (i9 < i6) {
            if (this.f24591i[i9] == bVar) {
                while (i9 < i6 - 1) {
                    C1893b[] bVarArr = this.f24591i;
                    int i10 = i9 + 1;
                    bVarArr[i9] = bVarArr[i10];
                    i9 = i10;
                }
                this.j--;
                return;
            }
            i9++;
        }
    }

    public final void c() {
        this.f24593l = 5;
        this.f24586d = 0;
        this.f24584b = -1;
        this.f24585c = -1;
        this.f24587e = 0.0f;
        this.f24588f = false;
        int i6 = this.j;
        for (int i9 = 0; i9 < i6; i9++) {
            this.f24591i[i9] = null;
        }
        this.j = 0;
        this.f24592k = 0;
        this.f24583a = false;
        Arrays.fill(this.f24590h, 0.0f);
    }

    public final int compareTo(Object obj) {
        return this.f24584b - ((f) obj).f24584b;
    }

    public final void d(C1894c cVar, float f9) {
        this.f24587e = f9;
        this.f24588f = true;
        int i6 = this.j;
        this.f24585c = -1;
        for (int i9 = 0; i9 < i6; i9++) {
            this.f24591i[i9].h(cVar, this, false);
        }
        this.j = 0;
    }

    public final void e(C1894c cVar, C1893b bVar) {
        int i6 = this.j;
        for (int i9 = 0; i9 < i6; i9++) {
            this.f24591i[i9].i(cVar, bVar, false);
        }
        this.j = 0;
    }

    public final String toString() {
        return "" + this.f24584b;
    }
}
