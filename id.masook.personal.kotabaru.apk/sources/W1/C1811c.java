package w1;

import O3.b;
import java.util.Arrays;

/* renamed from: w1.c  reason: case insensitive filesystem */
public final class C1811c {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f23809a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f23810b;

    public C1811c(float[] fArr, int[] iArr) {
        this.f23809a = fArr;
        this.f23810b = iArr;
    }

    public final void a(C1811c cVar) {
        int i6 = 0;
        while (true) {
            int[] iArr = cVar.f23810b;
            if (i6 < iArr.length) {
                this.f23809a[i6] = cVar.f23809a[i6];
                this.f23810b[i6] = iArr[i6];
                i6++;
            } else {
                return;
            }
        }
    }

    public final C1811c b(float[] fArr) {
        int i6;
        int[] iArr = new int[fArr.length];
        for (int i9 = 0; i9 < fArr.length; i9++) {
            float f9 = fArr[i9];
            float[] fArr2 = this.f23809a;
            int binarySearch = Arrays.binarySearch(fArr2, f9);
            int[] iArr2 = this.f23810b;
            if (binarySearch >= 0) {
                i6 = iArr2[binarySearch];
            } else {
                int i10 = -(binarySearch + 1);
                if (i10 == 0) {
                    i6 = iArr2[0];
                } else if (i10 == iArr2.length - 1) {
                    i6 = iArr2[iArr2.length - 1];
                } else {
                    int i11 = i10 - 1;
                    float f10 = fArr2[i11];
                    i6 = b.k((f9 - f10) / (fArr2[i10] - f10), iArr2[i11], iArr2[i10]);
                }
            }
            iArr[i9] = i6;
        }
        return new C1811c(fArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1811c.class != obj.getClass()) {
            return false;
        }
        C1811c cVar = (C1811c) obj;
        if (!Arrays.equals(this.f23809a, cVar.f23809a) || !Arrays.equals(this.f23810b, cVar.f23810b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f23810b) + (Arrays.hashCode(this.f23809a) * 31);
    }
}
