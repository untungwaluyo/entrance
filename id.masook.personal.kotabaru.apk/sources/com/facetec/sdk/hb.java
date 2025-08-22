package com.facetec.sdk;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;

public final class hb extends FilterInputStream {

    /* renamed from: c  reason: collision with root package name */
    private static final short f11777c = ((short) ((int) (Math.pow(2.0d, 15.0d) * (Math.sqrt(5.0d) - 1.0d))));

    /* renamed from: a  reason: collision with root package name */
    private byte[] f11778a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f11779b;

    /* renamed from: d  reason: collision with root package name */
    private int f11780d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f11781e;

    /* renamed from: f  reason: collision with root package name */
    private int f11782f;

    /* renamed from: g  reason: collision with root package name */
    private int f11783g;

    /* renamed from: h  reason: collision with root package name */
    private int f11784h;

    /* renamed from: i  reason: collision with root package name */
    private int f11785i;
    private int j;

    /* renamed from: k  reason: collision with root package name */
    private int f11786k;

    /* renamed from: l  reason: collision with root package name */
    private int f11787l;

    /* renamed from: m  reason: collision with root package name */
    private final int f11788m;

    /* renamed from: n  reason: collision with root package name */
    private int f11789n;

    /* renamed from: o  reason: collision with root package name */
    private final int f11790o;

    /* renamed from: q  reason: collision with root package name */
    private int f11791q;

    public hb(InputStream inputStream, int[] iArr, int i6, byte[] bArr, int i9, int i10) {
        this(inputStream, iArr, i6, bArr, i9, i10, (byte) 0);
    }

    private void b() {
        if (this.f11784h == 3) {
            byte[] bArr = this.f11781e;
            System.arraycopy(bArr, 0, this.f11779b, 0, bArr.length);
        }
        byte[] bArr2 = this.f11781e;
        int i6 = ((bArr2[0] << 24) & -16777216) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i9 = (-16777216 & (bArr2[4] << 24)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i10 = 0;
        while (true) {
            int i11 = this.f11783g;
            if (i10 >= i11) {
                break;
            }
            short s3 = f11777c;
            i9 -= ((((i11 - i10) * s3) + i6) ^ ((i6 << 4) + this.f11789n)) ^ ((i6 >>> 5) + this.f11787l);
            i6 -= (((i9 << 4) + this.f11785i) ^ (((i11 - i10) * s3) + i9)) ^ ((i9 >>> 5) + this.f11786k);
            i10++;
        }
        byte[] bArr3 = this.f11781e;
        bArr3[0] = (byte) (i6 >> 24);
        bArr3[1] = (byte) (i6 >> 16);
        bArr3[2] = (byte) (i6 >> 8);
        bArr3[3] = (byte) i6;
        bArr3[4] = (byte) (i9 >> 24);
        bArr3[5] = (byte) (i9 >> 16);
        bArr3[6] = (byte) (i9 >> 8);
        bArr3[7] = (byte) i9;
        if (this.f11784h == 3) {
            for (int i12 = 0; i12 < 8; i12++) {
                byte[] bArr4 = this.f11781e;
                bArr4[i12] = (byte) (bArr4[i12] ^ this.f11778a[i12]);
            }
            byte[] bArr5 = this.f11779b;
            System.arraycopy(bArr5, 0, this.f11778a, 0, bArr5.length);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x005e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int d() {
        /*
            r7 = this;
            int r0 = r7.f11782f
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r1) goto L_0x000f
            java.io.InputStream r0 = r7.in
            int r0 = r0.read()
            r7.f11782f = r0
        L_0x000f:
            int r0 = r7.f11780d
            r1 = 8
            if (r0 != r1) goto L_0x006a
            byte[] r0 = r7.f11781e
            int r2 = r7.f11782f
            byte r3 = (byte) r2
            r4 = 0
            r0[r4] = r3
            java.lang.String r0 = "unexpected block size"
            if (r2 < 0) goto L_0x0064
            r2 = 1
        L_0x0022:
            java.io.InputStream r3 = r7.in
            byte[] r5 = r7.f11781e
            int r6 = 8 - r2
            int r3 = r3.read(r5, r2, r6)
            if (r3 <= 0) goto L_0x0031
            int r2 = r2 + r3
            if (r2 < r1) goto L_0x0022
        L_0x0031:
            if (r2 < r1) goto L_0x005e
            int r0 = r7.f11790o
            int r2 = r7.f11788m
            if (r0 != r2) goto L_0x003d
            r7.b()
            goto L_0x0047
        L_0x003d:
            int r2 = r7.f11791q
            if (r2 > r0) goto L_0x0044
            r7.b()
        L_0x0044:
            r7.e()
        L_0x0047:
            java.io.InputStream r0 = r7.in
            int r0 = r0.read()
            r7.f11782f = r0
            r7.f11780d = r4
            if (r0 >= 0) goto L_0x005b
            byte[] r0 = r7.f11781e
            r2 = 7
            byte r0 = r0[r2]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r1 = r1 - r0
        L_0x005b:
            r7.j = r1
            goto L_0x006a
        L_0x005e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L_0x0064:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L_0x006a:
            int r0 = r7.j
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.hb.d():int");
    }

    private void e() {
        int i6 = this.f11791q;
        if (i6 < this.f11788m) {
            this.f11791q = i6 + 1;
        } else {
            this.f11791q = 1;
        }
    }

    public final int available() {
        d();
        return this.j - this.f11780d;
    }

    public final boolean markSupported() {
        return false;
    }

    public final int read() {
        d();
        int i6 = this.f11780d;
        if (i6 >= this.j) {
            return -1;
        }
        byte[] bArr = this.f11781e;
        this.f11780d = i6 + 1;
        return bArr[i6] & 255;
    }

    public final long skip(long j5) {
        long j9 = 0;
        while (j9 < j5 && read() != -1) {
            j9++;
        }
        return j9;
    }

    private hb(InputStream inputStream, int[] iArr, int i6, byte[] bArr, int i9, int i10, byte b9) {
        super(new BufferedInputStream(inputStream, 4096));
        this.f11782f = Integer.MAX_VALUE;
        this.f11791q = 1;
        this.f11781e = new byte[8];
        this.f11778a = new byte[8];
        this.f11779b = new byte[8];
        this.f11780d = 8;
        this.j = 8;
        this.f11783g = Math.min(Math.max(i9, 5), 16);
        this.f11784h = i10;
        if (i10 == 3) {
            System.arraycopy(bArr, 0, this.f11778a, 0, 8);
        }
        long j5 = (((long) iArr[1]) & 4294967295L) | ((((long) iArr[0]) & 4294967295L) << 32);
        if (i6 == 0) {
            this.f11785i = (int) j5;
            long j9 = j5 >> 3;
            short s3 = f11777c;
            this.f11786k = (int) ((((long) s3) * j9) >> 32);
            this.f11789n = (int) (j5 >> 32);
            this.f11787l = (int) (j9 + ((long) s3));
        } else {
            int i11 = (int) j5;
            this.f11785i = i11;
            this.f11786k = i11 * i6;
            this.f11789n = i6 ^ i11;
            this.f11787l = (int) (j5 >> 32);
        }
        this.f11790o = 100;
        this.f11788m = 100;
    }

    public final int read(byte[] bArr, int i6, int i9) {
        int i10 = i6 + i9;
        int i11 = i6;
        while (i11 < i10) {
            d();
            int i12 = this.f11780d;
            if (i12 < this.j) {
                byte[] bArr2 = this.f11781e;
                this.f11780d = i12 + 1;
                bArr[i11] = bArr2[i12];
                i11++;
            } else if (i11 == i6) {
                return -1;
            } else {
                return i9 - (i10 - i11);
            }
        }
        return i9;
    }
}
