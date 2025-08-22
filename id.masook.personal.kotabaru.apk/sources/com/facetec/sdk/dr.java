package com.facetec.sdk;

import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommand;

public class dr {

    /* renamed from: a  reason: collision with root package name */
    public int f10900a;

    /* renamed from: b  reason: collision with root package name */
    public float f10901b;

    /* renamed from: c  reason: collision with root package name */
    public long f10902c;

    /* renamed from: d  reason: collision with root package name */
    public int f10903d;

    /* renamed from: e  reason: collision with root package name */
    public long f10904e;

    /* renamed from: f  reason: collision with root package name */
    public Object f10905f;

    /* renamed from: g  reason: collision with root package name */
    public Object f10906g;

    /* renamed from: h  reason: collision with root package name */
    public double f10907h;

    /* renamed from: i  reason: collision with root package name */
    public double f10908i;
    public float j;

    /* renamed from: k  reason: collision with root package name */
    private final float[] f10909k;

    /* renamed from: l  reason: collision with root package name */
    private int f10910l;

    /* renamed from: m  reason: collision with root package name */
    private int f10911m;

    /* renamed from: n  reason: collision with root package name */
    private final long[] f10912n;

    /* renamed from: o  reason: collision with root package name */
    private final int[] f10913o;

    /* renamed from: r  reason: collision with root package name */
    private final double[] f10914r;

    /* renamed from: t  reason: collision with root package name */
    private final Object[] f10915t;

    public dr(Object obj, Object obj2, int i6) {
        int[] iArr = new int[11];
        this.f10913o = iArr;
        this.f10912n = new long[11];
        this.f10909k = new float[11];
        this.f10914r = new double[11];
        Object[] objArr = new Object[11];
        this.f10915t = objArr;
        objArr[6] = obj;
        objArr[7] = obj2;
        iArr[8] = i6;
        this.f10910l = 0;
        this.f10911m = -1;
    }

    public int b(int i6) {
        int i9 = 1;
        switch (i6) {
            case 1:
                Object[] objArr = this.f10915t;
                int i10 = this.f10910l;
                this.f10910l = i10 + 1;
                objArr[i10] = this.f10906g;
                return 0;
            case 2:
                int[] iArr = this.f10913o;
                int i11 = this.f10910l;
                int i12 = i11 + 1;
                this.f10910l = i12;
                iArr[i11] = 0;
                Object[] objArr2 = this.f10915t;
                this.f10910l = i11 + 2;
                objArr2[i12] = objArr2[6];
                return 0;
            case 3:
                int i13 = this.f10910l - this.f10903d;
                this.f10910l = i13;
                this.f10911m = i13;
                return 0;
            case 4:
                Object[] objArr3 = this.f10915t;
                int i14 = this.f10911m;
                this.f10911m = i14 + 1;
                Object obj = objArr3[i14];
                objArr3[i14] = null;
                this.f10905f = obj;
                return 0;
            case 5:
                int[] iArr2 = this.f10913o;
                int i15 = this.f10910l;
                Object[] objArr4 = this.f10915t;
                Object obj2 = objArr4[i15 - 1];
                objArr4[i15 - 1] = null;
                iArr2[i15 - 1] = ((Object[]) obj2).length;
                return 0;
            case 6:
                int[] iArr3 = this.f10913o;
                int i16 = this.f10911m;
                this.f10911m = i16 + 1;
                this.f10900a = iArr3[i16];
                return 0;
            case 7:
                int[] iArr4 = this.f10913o;
                int i17 = this.f10910l;
                this.f10910l = i17 + 1;
                iArr4[i17] = this.f10903d;
                return 0;
            case 8:
                int i18 = this.f10910l;
                int i19 = i18 - 1;
                this.f10910l = i19;
                int[] iArr5 = this.f10913o;
                iArr5[7] = iArr5[i19];
                Object[] objArr5 = this.f10915t;
                this.f10910l = i18;
                objArr5[i19] = objArr5[6];
                return 0;
            case 9:
                int[] iArr6 = this.f10913o;
                int i20 = this.f10910l;
                this.f10910l = i20 + 1;
                iArr6[i20] = iArr6[7];
                return 0;
            case 10:
                int i21 = this.f10910l;
                int i22 = i21 - 1;
                this.f10910l = i22;
                Object[] objArr6 = this.f10915t;
                Object[] objArr7 = objArr6[i21 - 2];
                objArr6[i21 - 2] = null;
                objArr6[i21 - 2] = objArr7[this.f10913o[i22]];
                return 0;
            case 11:
                int[] iArr7 = this.f10913o;
                int i23 = this.f10910l;
                int i24 = i23 + 1;
                this.f10910l = i24;
                iArr7[i23] = 2;
                this.f10910l = i23 + 2;
                iArr7[i24] = 2;
                return 0;
            case 12:
                int i25 = this.f10910l;
                int i26 = i25 - 1;
                this.f10910l = i26;
                int[] iArr8 = this.f10913o;
                iArr8[i25 - 2] = iArr8[i25 - 2] % iArr8[i26];
                int i27 = i25 - 2;
                this.f10910l = i27;
                this.f10915t[i27] = null;
                return 0;
            case 13:
                Object[] objArr8 = this.f10915t;
                int i28 = this.f10910l;
                Object obj3 = objArr8[i28 - 1];
                objArr8[i28 - 1] = null;
                this.f10905f = obj3;
                return 0;
            case 14:
                break;
            case 15:
                int[] iArr9 = this.f10913o;
                int i29 = this.f10910l;
                this.f10910l = i29 + 1;
                iArr9[i29] = 45;
                this.f10910l = i29;
                iArr9[i29 - 1] = iArr9[i29 - 1] + iArr9[i29];
                break;
            case 16:
                int[] iArr10 = this.f10913o;
                int i30 = this.f10910l;
                int i31 = i30 + 1;
                this.f10910l = i31;
                iArr10[i30] = iArr10[i30 - 1];
                this.f10910l = i30 + 2;
                iArr10[i31] = 128;
                int i32 = i30 + 1;
                this.f10910l = i32;
                iArr10[i30] = iArr10[i30] % iArr10[i32];
                return 0;
            case 17:
                int[] iArr11 = this.f10913o;
                int i33 = this.f10910l;
                this.f10910l = i33 + 1;
                iArr11[i33] = 2;
                return 0;
            case 18:
                int i34 = this.f10910l - 1;
                this.f10910l = i34;
                if (this.f10913o[i34] != 0) {
                    i9 = 0;
                }
                this.f10900a = i9;
                return 0;
            case 19:
                int i35 = this.f10910l;
                int i36 = i35 - 1;
                this.f10910l = i36;
                int[] iArr12 = this.f10913o;
                iArr12[i35 - 2] = iArr12[i35 - 2] % iArr12[i36];
                return 0;
            case 20:
                int[] iArr13 = this.f10913o;
                int i37 = this.f10910l;
                this.f10910l = i37 + 1;
                iArr13[i37] = 123;
                this.f10910l = i37;
                iArr13[i37 - 1] = iArr13[i37 - 1] + iArr13[i37];
                return 0;
            case 21:
                int[] iArr14 = this.f10913o;
                int i38 = this.f10910l;
                this.f10910l = i38 + 1;
                iArr14[i38] = iArr14[i38 - 1];
                return 0;
            case 22:
                int[] iArr15 = this.f10913o;
                int i39 = this.f10910l;
                this.f10910l = i39 + 1;
                iArr15[i39] = 128;
                return 0;
            case 23:
                int[] iArr16 = this.f10913o;
                int i40 = this.f10910l;
                this.f10910l = i40 + 1;
                iArr16[i40] = 2;
                this.f10910l = i40;
                iArr16[i40 - 1] = iArr16[i40 - 1] % iArr16[i40];
                return 0;
            case 24:
                int[] iArr17 = this.f10913o;
                int i41 = this.f10910l;
                this.f10910l = i41 + 1;
                iArr17[i41] = 1;
                return 0;
            case 25:
                Object[] objArr9 = this.f10915t;
                int i42 = this.f10910l;
                this.f10910l = i42 + 1;
                objArr9[i42] = objArr9[6];
                return 0;
            case 26:
                int i43 = this.f10910l - 1;
                this.f10910l = i43;
                int[] iArr18 = this.f10913o;
                iArr18[7] = iArr18[i43];
                return 0;
            case 27:
                int[] iArr19 = this.f10913o;
                int i44 = this.f10910l;
                this.f10910l = i44 + 1;
                iArr19[i44] = iArr19[7];
                this.f10910l = i44;
                Object[] objArr10 = this.f10915t;
                Object[] objArr11 = objArr10[i44 - 1];
                objArr10[i44 - 1] = null;
                objArr10[i44 - 1] = objArr11[iArr19[i44]];
                return 0;
            case 28:
                int[] iArr20 = this.f10913o;
                int i45 = this.f10910l - 1;
                this.f10910l = i45;
                this.f10900a = iArr20[i45];
                return 0;
            case 29:
                int[] iArr21 = this.f10913o;
                int i46 = this.f10910l;
                this.f10910l = i46 + 1;
                iArr21[i46] = 44;
                return 0;
            case 30:
                int[] iArr22 = this.f10913o;
                int i47 = this.f10910l;
                this.f10910l = i47 + 1;
                iArr22[i47] = 6;
                return 0;
            case 31:
                int i48 = this.f10910l;
                int i49 = i48 - 2;
                this.f10910l = i49;
                Object[] objArr12 = this.f10915t;
                Object obj4 = objArr12[i49];
                objArr12[i49] = null;
                Object obj5 = objArr12[i48 - 1];
                objArr12[i48 - 1] = null;
                if (obj4 != obj5) {
                    i9 = 0;
                }
                this.f10900a = i9;
                return 0;
            case 32:
                int i50 = this.f10910l - 1;
                this.f10910l = i50;
                Object[] objArr13 = this.f10915t;
                Object obj6 = objArr13[i50];
                objArr13[i50] = null;
                if (obj6 == null) {
                    i9 = 0;
                }
                this.f10900a = i9;
                return 0;
            case 33:
                Object[] objArr14 = this.f10915t;
                int i51 = this.f10910l;
                this.f10910l = i51 + 1;
                objArr14[i51] = objArr14[i51 - 1];
                return 0;
            case 34:
                this.f10900a = this.f10913o[this.f10910l - 1];
                return 0;
            case MutationPayload$DisplayCommand.FLAGS_FIELD_NUMBER /*35*/:
                int[] iArr23 = this.f10913o;
                int i52 = this.f10910l;
                this.f10910l = i52 + 1;
                iArr23[i52] = 0;
                return 0;
            case MutationPayload$DisplayCommand.SUBSET_FIELD_NUMBER /*36*/:
                int i53 = this.f10910l - 1;
                this.f10910l = i53;
                int[] iArr24 = this.f10913o;
                iArr24[9] = iArr24[i53];
                return 0;
            case MutationPayload$DisplayCommand.BOUNDS_FIELD_NUMBER /*37*/:
                int i54 = this.f10910l;
                int i55 = i54 - 1;
                this.f10910l = i55;
                int[] iArr25 = this.f10913o;
                iArr25[10] = iArr25[i55];
                this.f10910l = i54;
                iArr25[i55] = iArr25[9];
                return 0;
            case MutationPayload$DisplayCommand.IMAGE_FILTER_PAINT_FIELD_NUMBER /*38*/:
                int[] iArr26 = this.f10913o;
                int i56 = this.f10910l;
                this.f10910l = i56 + 1;
                iArr26[i56] = iArr26[10];
                return 0;
            case MutationPayload$DisplayCommand.SX_FIELD_NUMBER /*39*/:
                int[] iArr27 = this.f10913o;
                int i57 = this.f10910l;
                this.f10910l = i57 + 1;
                iArr27[i57] = iArr27[9];
                return 0;
            case MutationPayload$DisplayCommand.SY_FIELD_NUMBER /*40*/:
                int i58 = this.f10910l - 1;
                this.f10910l = i58;
                if (this.f10913o[i58] == 0) {
                    i9 = 0;
                }
                this.f10900a = i9;
                return 0;
            case MutationPayload$DisplayCommand.LEFT_FIELD_NUMBER /*41*/:
                int i59 = this.f10910l;
                int i60 = i59 - 1;
                this.f10910l = i60;
                int[] iArr28 = this.f10913o;
                iArr28[i59 - 2] = iArr28[i59 - 2] + iArr28[i60];
                return 0;
            case MutationPayload$DisplayCommand.TOP_FIELD_NUMBER /*42*/:
                Object[] objArr15 = this.f10915t;
                int i61 = this.f10910l;
                int i62 = i61 + 1;
                this.f10910l = i62;
                objArr15[i61] = objArr15[6];
                int[] iArr29 = this.f10913o;
                this.f10910l = i61 + 2;
                iArr29[i62] = 0;
                return 0;
            case MutationPayload$DisplayCommand.TYPEENUM_FIELD_NUMBER /*43*/:
                int i63 = this.f10910l - 1;
                this.f10910l = i63;
                Object[] objArr16 = this.f10915t;
                Object obj7 = objArr16[i63];
                objArr16[i63] = null;
                objArr16[9] = obj7;
                return 0;
            case 44:
                int i64 = this.f10910l;
                int i65 = i64 - 1;
                this.f10910l = i65;
                Object[] objArr17 = this.f10915t;
                Object obj8 = objArr17[i65];
                objArr17[i65] = null;
                objArr17[10] = obj8;
                this.f10910l = i64;
                objArr17[i65] = objArr17[6];
                return 0;
            case 45:
                int i66 = this.f10910l - 1;
                this.f10910l = i66;
                this.f10915t[i66] = null;
                return 0;
            case 46:
                int i67 = this.f10910l;
                int i68 = i67 - 1;
                this.f10910l = i68;
                int[] iArr30 = this.f10913o;
                Object[] objArr18 = this.f10915t;
                Object obj9 = objArr18[i67 - 2];
                objArr18[i67 - 2] = null;
                iArr30[i67 - 2] = ((int[]) obj9)[iArr30[i68]];
                return 0;
            case 47:
                int[] iArr31 = this.f10913o;
                int i69 = this.f10910l;
                this.f10910l = i69 + 1;
                iArr31[i69] = iArr31[8];
                return 0;
            case 48:
                Object[] objArr19 = this.f10915t;
                int i70 = this.f10910l;
                this.f10910l = i70 + 1;
                objArr19[i70] = objArr19[7];
                return 0;
            case 49:
                Object[] objArr20 = this.f10915t;
                int i71 = this.f10910l;
                this.f10910l = i71 + 1;
                objArr20[i71] = objArr20[10];
                return 0;
            case 50:
                Object[] objArr21 = this.f10915t;
                int i72 = this.f10910l;
                this.f10910l = i72 + 1;
                objArr21[i72] = null;
                return 0;
            case 51:
                Object[] objArr22 = this.f10915t;
                int i73 = this.f10910l;
                int i74 = i73 + 1;
                this.f10910l = i74;
                objArr22[i73] = objArr22[6];
                this.f10910l = i73 + 2;
                objArr22[i74] = objArr22[7];
                return 0;
            case 52:
                Object[] objArr23 = this.f10915t;
                int i75 = this.f10910l;
                this.f10910l = i75 + 1;
                objArr23[i75] = objArr23[9];
                return 0;
            case 53:
                int[] iArr32 = this.f10913o;
                int i76 = this.f10910l;
                this.f10910l = i76 + 1;
                iArr32[i76] = 2;
                this.f10910l = i76;
                iArr32[i76 - 1] = iArr32[i76 - 1] % iArr32[i76];
                int i77 = i76 - 1;
                this.f10910l = i77;
                this.f10915t[i77] = null;
                return 0;
            case 54:
                int[] iArr33 = this.f10913o;
                int i78 = this.f10910l;
                this.f10910l = i78 + 1;
                iArr33[i78] = 67;
                return 0;
            case 55:
                int[] iArr34 = this.f10913o;
                int i79 = this.f10910l;
                int i80 = i79 + 1;
                this.f10910l = i80;
                iArr34[i79] = iArr34[i79 - 1];
                this.f10910l = i79 + 2;
                iArr34[i80] = 128;
                return 0;
            case 56:
                int[] iArr35 = this.f10913o;
                int i81 = this.f10910l;
                Object[] objArr24 = this.f10915t;
                Object obj10 = objArr24[i81 - 1];
                objArr24[i81 - 1] = null;
                iArr35[i81 - 1] = ((int[]) obj10).length;
                return 0;
            case 57:
                int[] iArr36 = this.f10913o;
                int i82 = this.f10910l;
                this.f10910l = i82 + 1;
                iArr36[i82] = 121;
                return 0;
            case 58:
                int[] iArr37 = this.f10913o;
                int i83 = this.f10910l;
                this.f10910l = i83 + 1;
                iArr37[i83] = 49;
                return 0;
            case 59:
                int[] iArr38 = this.f10913o;
                int i84 = this.f10910l;
                this.f10910l = i84 + 1;
                iArr38[i84] = 128;
                this.f10910l = i84;
                iArr38[i84 - 1] = iArr38[i84 - 1] % iArr38[i84];
                return 0;
            case 60:
                int[] iArr39 = this.f10913o;
                int i85 = this.f10910l;
                int i86 = i85 + 1;
                this.f10910l = i86;
                iArr39[i85] = 32;
                this.f10910l = i85 + 2;
                iArr39[i86] = 0;
                return 0;
            case 61:
                int i87 = this.f10910l;
                int i88 = i87 - 1;
                this.f10910l = i88;
                int[] iArr40 = this.f10913o;
                iArr40[i87 - 2] = iArr40[i87 - 2] / iArr40[i88];
                int i89 = i87 - 2;
                this.f10910l = i89;
                this.f10915t[i89] = null;
                return 0;
            case 62:
                int[] iArr41 = this.f10913o;
                int i90 = this.f10910l;
                this.f10910l = i90 + 1;
                iArr41[i90] = 69;
                return 0;
            case 63:
                int[] iArr42 = this.f10913o;
                int i91 = this.f10910l;
                this.f10910l = i91 + 1;
                iArr42[i91] = 125;
                return 0;
            case 64:
                int[] iArr43 = this.f10913o;
                int i92 = this.f10910l;
                int i93 = i92 + 1;
                this.f10910l = i93;
                iArr43[i92] = 4;
                this.f10910l = i92 + 2;
                iArr43[i93] = 3;
                int i94 = i92 + 1;
                this.f10910l = i94;
                iArr43[i92] = iArr43[i92] >>> iArr43[i94];
                return 0;
            case 65:
                int[] iArr44 = this.f10913o;
                int i95 = this.f10910l;
                this.f10910l = i95 + 1;
                iArr44[i95] = 115;
                return 0;
            case 66:
                int[] iArr45 = this.f10913o;
                int i96 = this.f10910l;
                this.f10910l = i96 + 1;
                iArr45[i96] = 91;
                return 0;
            case 67:
                int[] iArr46 = this.f10913o;
                int i97 = this.f10910l;
                this.f10910l = i97 + 1;
                iArr46[i97] = 43;
                return 0;
            case 68:
                int[] iArr47 = this.f10913o;
                int i98 = this.f10910l;
                this.f10910l = i98 + 1;
                iArr47[i98] = 82;
                return 0;
            case 69:
                int[] iArr48 = this.f10913o;
                int i99 = this.f10910l;
                this.f10910l = i99 + 1;
                iArr48[i99] = 47;
                return 0;
            case 70:
                for (int i100 = this.f10910l - 1; i100 >= 0; i100--) {
                    this.f10915t[i100] = null;
                }
                Object[] objArr25 = this.f10915t;
                this.f10910l = 1;
                objArr25[0] = this.f10906g;
                return 0;
            default:
                return i6;
        }
        return 0;
    }

    public dr(Object obj) {
        this.f10913o = new int[11];
        this.f10912n = new long[11];
        this.f10909k = new float[11];
        this.f10914r = new double[11];
        Object[] objArr = new Object[11];
        this.f10915t = objArr;
        objArr[6] = obj;
        this.f10910l = 0;
        this.f10911m = -1;
    }
}
