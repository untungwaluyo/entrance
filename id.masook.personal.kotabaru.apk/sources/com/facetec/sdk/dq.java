package com.facetec.sdk;

public class dq {

    /* renamed from: a  reason: collision with root package name */
    public long f10884a;

    /* renamed from: b  reason: collision with root package name */
    public float f10885b;

    /* renamed from: c  reason: collision with root package name */
    public int f10886c;

    /* renamed from: d  reason: collision with root package name */
    public long f10887d;

    /* renamed from: e  reason: collision with root package name */
    public int f10888e;

    /* renamed from: f  reason: collision with root package name */
    public double f10889f;

    /* renamed from: g  reason: collision with root package name */
    public Object f10890g;

    /* renamed from: h  reason: collision with root package name */
    public Object f10891h;

    /* renamed from: i  reason: collision with root package name */
    public float f10892i;
    public double j;

    /* renamed from: k  reason: collision with root package name */
    private int f10893k;

    /* renamed from: l  reason: collision with root package name */
    private final float[] f10894l = new float[5];

    /* renamed from: m  reason: collision with root package name */
    private int f10895m;

    /* renamed from: n  reason: collision with root package name */
    private final int[] f10896n = new int[5];

    /* renamed from: o  reason: collision with root package name */
    private final long[] f10897o = new long[5];

    /* renamed from: p  reason: collision with root package name */
    private final Object[] f10898p;

    /* renamed from: q  reason: collision with root package name */
    private final double[] f10899q = new double[5];

    public dq(Object obj) {
        Object[] objArr = new Object[5];
        this.f10898p = objArr;
        objArr[4] = obj;
        this.f10895m = 0;
        this.f10893k = -1;
    }

    public int a(int i6) {
        int i9 = 1;
        switch (i6) {
            case 1:
                Object[] objArr = this.f10898p;
                int i10 = this.f10895m;
                this.f10895m = i10 + 1;
                objArr[i10] = this.f10890g;
                return 0;
            case 2:
                int i11 = this.f10895m - 1;
                this.f10895m = i11;
                Object[] objArr2 = this.f10898p;
                Object obj = objArr2[i11];
                objArr2[i11] = null;
                if (obj == null) {
                    i9 = 0;
                }
                this.f10886c = i9;
                return 0;
            case 3:
                int i12 = this.f10895m - this.f10888e;
                this.f10895m = i12;
                this.f10893k = i12;
                return 0;
            case 4:
                Object[] objArr3 = this.f10898p;
                int i13 = this.f10893k;
                this.f10893k = i13 + 1;
                Object obj2 = objArr3[i13];
                objArr3[i13] = null;
                this.f10891h = obj2;
                return 0;
            case 5:
                int[] iArr = this.f10896n;
                int i14 = this.f10895m;
                this.f10895m = i14 + 1;
                iArr[i14] = this.f10888e;
                return 0;
            case 6:
                Object[] objArr4 = this.f10898p;
                int i15 = this.f10895m;
                this.f10895m = i15 + 1;
                objArr4[i15] = objArr4[i15 - 1];
                return 0;
            case 7:
                this.f10886c = this.f10896n[this.f10895m - 1];
                return 0;
            case 8:
                int[] iArr2 = this.f10896n;
                int i16 = this.f10895m;
                int i17 = i16 + 1;
                this.f10895m = i17;
                iArr2[i16] = 2;
                this.f10895m = i16 + 2;
                iArr2[i17] = 2;
                int i18 = i16 + 1;
                this.f10895m = i18;
                iArr2[i16] = iArr2[i16] % iArr2[i18];
                return 0;
            case 9:
                int i19 = this.f10895m - 1;
                this.f10895m = i19;
                this.f10898p[i19] = null;
                return 0;
            case 10:
                break;
            case 11:
                int[] iArr3 = this.f10896n;
                int i20 = this.f10895m;
                this.f10895m = i20 + 1;
                iArr3[i20] = 19;
                break;
            case 12:
                int i21 = this.f10895m;
                int i22 = i21 - 1;
                this.f10895m = i22;
                int[] iArr4 = this.f10896n;
                iArr4[i21 - 2] = iArr4[i21 - 2] + iArr4[i22];
                this.f10895m = i21;
                iArr4[i22] = iArr4[i21 - 2];
                this.f10895m = i21 + 1;
                iArr4[i21] = 128;
                return 0;
            case 13:
                int i23 = this.f10895m;
                int i24 = i23 - 1;
                this.f10895m = i24;
                int[] iArr5 = this.f10896n;
                iArr5[i23 - 2] = iArr5[i23 - 2] % iArr5[i24];
                return 0;
            case 14:
                int[] iArr6 = this.f10896n;
                int i25 = this.f10893k;
                this.f10893k = i25 + 1;
                this.f10886c = iArr6[i25];
                return 0;
            case 15:
                int[] iArr7 = this.f10896n;
                int i26 = this.f10895m;
                this.f10895m = i26 + 1;
                iArr7[i26] = 2;
                this.f10895m = i26;
                iArr7[i26 - 1] = iArr7[i26 - 1] % iArr7[i26];
                return 0;
            case 16:
                int i27 = this.f10895m - 1;
                this.f10895m = i27;
                if (this.f10896n[i27] != 0) {
                    i9 = 0;
                }
                this.f10886c = i9;
                return 0;
            case 17:
                int[] iArr8 = this.f10896n;
                int i28 = this.f10895m;
                this.f10895m = i28 + 1;
                iArr8[i28] = 55;
                this.f10895m = i28;
                iArr8[i28 - 1] = iArr8[i28 - 1] + iArr8[i28];
                this.f10895m = i28 + 1;
                iArr8[i28] = iArr8[i28 - 1];
                return 0;
            case 18:
                int[] iArr9 = this.f10896n;
                int i29 = this.f10895m;
                this.f10895m = i29 + 1;
                iArr9[i29] = 128;
                return 0;
            case 19:
                int[] iArr10 = this.f10896n;
                int i30 = this.f10895m;
                this.f10895m = i30 + 1;
                iArr10[i30] = 2;
                return 0;
            case 20:
                int i31 = this.f10895m - 1;
                this.f10895m = i31;
                if (this.f10896n[i31] == 0) {
                    i9 = 0;
                }
                this.f10886c = i9;
                return 0;
            case 21:
                int[] iArr11 = this.f10896n;
                int i32 = this.f10895m - 1;
                this.f10895m = i32;
                this.f10886c = iArr11[i32];
                return 0;
            case 22:
                int[] iArr12 = this.f10896n;
                int i33 = this.f10895m;
                this.f10895m = i33 + 1;
                iArr12[i33] = 0;
                return 0;
            case 23:
                int[] iArr13 = this.f10896n;
                int i34 = this.f10895m;
                this.f10895m = i34 + 1;
                iArr13[i34] = 1;
                return 0;
            default:
                return i6;
        }
        return 0;
    }
}
