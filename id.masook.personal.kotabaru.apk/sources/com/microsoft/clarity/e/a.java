package com.microsoft.clarity.e;

import A1.c;
import java.io.IOException;

public final class a extends c {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f14711a;

    /* renamed from: b  reason: collision with root package name */
    public int f14712b = 0;

    public a(byte[] bArr) {
        this.f14711a = bArr;
    }

    public final int a() {
        int i6 = this.f14712b;
        byte[] bArr = this.f14711a;
        if (i6 >= bArr.length) {
            return -1;
        }
        byte b9 = bArr[i6];
        this.f14712b = i6 + 1;
        return (b9 + 256) % 256;
    }

    public final int a(byte[] bArr, int i6, int i9) {
        int i10 = this.f14712b;
        byte[] bArr2 = this.f14711a;
        if (i10 >= bArr2.length) {
            return -1;
        }
        int min = Math.min(i9, bArr2.length - i10);
        System.arraycopy(this.f14711a, this.f14712b, bArr, i6, min);
        this.f14712b += min;
        return min;
    }

    public final void a(long j) {
        if (j < 0 || j >= ((long) this.f14711a.length)) {
            throw new IOException(c.h(j, "Illegal seek position: "));
        }
        this.f14712b = (int) j;
    }
}
