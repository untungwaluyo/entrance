package x8;

import kotlin.jvm.internal.k;

public final class C {

    /* renamed from: a  reason: collision with root package name */
    public int f24200a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f24201b = new int[10];

    public final int a() {
        if ((this.f24200a & 16) != 0) {
            return this.f24201b[4];
        }
        return 65535;
    }

    public final void b(C c9) {
        k.f(c9, "other");
        for (int i6 = 0; i6 < 10; i6++) {
            boolean z9 = true;
            if (((1 << i6) & c9.f24200a) == 0) {
                z9 = false;
            }
            if (z9) {
                c(i6, c9.f24201b[i6]);
            }
        }
    }

    public final void c(int i6, int i9) {
        if (i6 >= 0) {
            int[] iArr = this.f24201b;
            if (i6 < iArr.length) {
                this.f24200a = (1 << i6) | this.f24200a;
                iArr[i6] = i9;
            }
        }
    }
}
