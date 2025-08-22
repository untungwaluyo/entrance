package com.facetec.sdk;

public final class gz {

    /* renamed from: a  reason: collision with root package name */
    public int f11765a;

    /* renamed from: d  reason: collision with root package name */
    public int f11766d;

    /* renamed from: e  reason: collision with root package name */
    public int f11767e;

    public static int b(int i6) {
        int[][] iArr = gv.f11760b.f11763e;
        return ((iArr[0][(i6 >>> 24) & 255] + iArr[1][(i6 >>> 16) & 255]) ^ iArr[2][(i6 >>> 8) & 255]) + iArr[3][i6 & 255];
    }

    public static void c(int[] iArr) {
        for (int i6 = 0; i6 < iArr.length / 2; i6++) {
            int i9 = iArr[i6];
            iArr[i6] = iArr[(iArr.length - i6) - 1];
            iArr[(iArr.length - i6) - 1] = i9;
        }
    }
}
