package com.facetec.sdk;

public final class gy {
    private static int b(int i6, int[][] iArr) {
        return ((iArr[0][i6 >>> 24] + iArr[1][(i6 >>> 16) & 255]) ^ iArr[2][(i6 >>> 8) & 255]) + iArr[3][i6 & 255];
    }

    public static void d(int i6, int i9, boolean z9, int i10, int[] iArr, int[][] iArr2, int[] iArr3) {
        if (!z9) {
            d(iArr);
        }
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i6 ^ iArr[i11];
            i11++;
            int b9 = i9 ^ b(i12, iArr2);
            i9 = i12;
            i6 = b9;
        }
        int i13 = i6 ^ iArr[iArr.length - 2];
        int i14 = i9 ^ iArr[iArr.length - 1];
        if (!z9) {
            d(iArr);
        }
        iArr3[0] = i14;
        iArr3[1] = i13;
    }

    private static void d(int[] iArr) {
        for (int i6 = 0; i6 < iArr.length / 2; i6++) {
            int i9 = iArr[i6];
            iArr[i6] = iArr[(iArr.length - i6) - 1];
            iArr[(iArr.length - i6) - 1] = i9;
        }
    }
}
