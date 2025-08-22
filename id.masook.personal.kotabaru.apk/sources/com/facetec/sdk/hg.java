package com.facetec.sdk;

public final class hg {

    /* renamed from: d  reason: collision with root package name */
    public int f11804d;

    /* renamed from: e  reason: collision with root package name */
    public int f11805e;

    public static char[] b(long j, char[] cArr, int i6) {
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int i9 = 0;
        int i10 = 4;
        for (int i11 = 0; i11 < cArr.length; i11++) {
            if (((j >>> i11) & 1) == ((long) i6) && i9 < 4) {
                cArr2[i9] = cArr[i11];
            } else if (i10 < length) {
                cArr2[i10] = cArr[i11];
                i10++;
            } else {
                cArr2[i9] = cArr[i11];
            }
            i9++;
        }
        return cArr2;
    }
}
