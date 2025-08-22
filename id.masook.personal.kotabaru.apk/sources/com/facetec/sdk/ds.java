package com.facetec.sdk;

import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommand;

public class ds {

    /* renamed from: a  reason: collision with root package name */
    public float f10916a;

    /* renamed from: b  reason: collision with root package name */
    public long f10917b;

    /* renamed from: c  reason: collision with root package name */
    public long f10918c;

    /* renamed from: d  reason: collision with root package name */
    public int f10919d;

    /* renamed from: e  reason: collision with root package name */
    public int f10920e;

    /* renamed from: f  reason: collision with root package name */
    public float f10921f;

    /* renamed from: g  reason: collision with root package name */
    public Object f10922g;

    /* renamed from: h  reason: collision with root package name */
    public double f10923h;

    /* renamed from: i  reason: collision with root package name */
    public Object f10924i;
    public double j;

    /* renamed from: k  reason: collision with root package name */
    private final float[] f10925k;

    /* renamed from: l  reason: collision with root package name */
    private final int[] f10926l;

    /* renamed from: m  reason: collision with root package name */
    private final long[] f10927m;

    /* renamed from: n  reason: collision with root package name */
    private int f10928n;

    /* renamed from: o  reason: collision with root package name */
    private int f10929o;

    /* renamed from: p  reason: collision with root package name */
    private final Object[] f10930p;

    /* renamed from: s  reason: collision with root package name */
    private final double[] f10931s;

    public ds(Object obj) {
        this.f10926l = new int[10];
        this.f10927m = new long[10];
        this.f10925k = new float[10];
        this.f10931s = new double[10];
        Object[] objArr = new Object[10];
        this.f10930p = objArr;
        objArr[4] = obj;
        this.f10928n = 0;
        this.f10929o = -1;
    }

    public int a(int i6) {
        int i9 = 1;
        switch (i6) {
            case 1:
                long[] jArr = this.f10927m;
                int i10 = this.f10928n;
                this.f10928n = i10 + 1;
                jArr[i10] = jArr[4];
                return 0;
            case 2:
                Object[] objArr = this.f10930p;
                int i11 = this.f10928n;
                int i12 = i11 + 1;
                this.f10928n = i12;
                objArr[i11] = objArr[6];
                this.f10928n = i11 + 2;
                objArr[i12] = objArr[7];
                return 0;
            case 3:
                int i13 = this.f10928n - this.f10919d;
                this.f10928n = i13;
                this.f10929o = i13;
                return 0;
            case 4:
                long[] jArr2 = this.f10927m;
                int i14 = this.f10929o;
                this.f10929o = i14 + 1;
                this.f10917b = jArr2[i14];
                return 0;
            case 5:
                Object[] objArr2 = this.f10930p;
                int i15 = this.f10929o;
                this.f10929o = i15 + 1;
                Object obj = objArr2[i15];
                objArr2[i15] = null;
                this.f10922g = obj;
                return 0;
            case 6:
                int[] iArr = this.f10926l;
                int i16 = this.f10928n;
                int i17 = i16 + 1;
                this.f10928n = i17;
                iArr[i16] = 2;
                this.f10928n = i16 + 2;
                iArr[i17] = 2;
                int i18 = i16 + 1;
                this.f10928n = i18;
                iArr[i16] = iArr[i16] % iArr[i18];
                return 0;
            case 7:
                int i19 = this.f10928n - 1;
                this.f10928n = i19;
                this.f10930p[i19] = null;
                return 0;
            case 8:
                break;
            case 9:
                int[] iArr2 = this.f10926l;
                int i20 = this.f10928n;
                this.f10928n = i20 + 1;
                iArr2[i20] = this.f10919d;
                break;
            case 10:
                int[] iArr3 = this.f10926l;
                int i21 = this.f10928n;
                this.f10928n = i21 + 1;
                iArr3[i21] = 27;
                this.f10928n = i21;
                iArr3[i21 - 1] = iArr3[i21 - 1] + iArr3[i21];
                return 0;
            case 11:
                int[] iArr4 = this.f10926l;
                int i22 = this.f10928n;
                this.f10928n = i22 + 1;
                iArr4[i22] = iArr4[i22 - 1];
                return 0;
            case 12:
                int[] iArr5 = this.f10926l;
                int i23 = this.f10928n;
                this.f10928n = i23 + 1;
                iArr5[i23] = 128;
                this.f10928n = i23;
                iArr5[i23 - 1] = iArr5[i23 - 1] % iArr5[i23];
                return 0;
            case 13:
                int[] iArr6 = this.f10926l;
                int i24 = this.f10929o;
                this.f10929o = i24 + 1;
                this.f10920e = iArr6[i24];
                return 0;
            case 14:
                int[] iArr7 = this.f10926l;
                int i25 = this.f10928n;
                this.f10928n = i25 + 1;
                iArr7[i25] = 2;
                return 0;
            case 15:
                int i26 = this.f10928n;
                int i27 = i26 - 1;
                this.f10928n = i27;
                int[] iArr8 = this.f10926l;
                iArr8[i26 - 2] = iArr8[i26 - 2] % iArr8[i27];
                return 0;
            case 16:
                int i28 = this.f10928n - 1;
                this.f10928n = i28;
                if (this.f10926l[i28] == 0) {
                    i9 = 0;
                }
                this.f10920e = i9;
                return 0;
            case 17:
                int[] iArr9 = this.f10926l;
                int i29 = this.f10928n;
                this.f10928n = i29 + 1;
                iArr9[i29] = 45;
                this.f10928n = i29;
                iArr9[i29 - 1] = iArr9[i29 - 1] + iArr9[i29];
                this.f10928n = i29 + 1;
                iArr9[i29] = iArr9[i29 - 1];
                return 0;
            case 18:
                int[] iArr10 = this.f10926l;
                int i30 = this.f10928n;
                this.f10928n = i30 + 1;
                iArr10[i30] = 2;
                this.f10928n = i30;
                iArr10[i30 - 1] = iArr10[i30 - 1] % iArr10[i30];
                return 0;
            case 19:
                Object[] objArr3 = this.f10930p;
                int i31 = this.f10928n;
                Object obj2 = objArr3[i31 - 1];
                objArr3[i31 - 1] = null;
                this.f10922g = obj2;
                return 0;
            case 20:
                Object[] objArr4 = this.f10930p;
                int i32 = this.f10928n;
                this.f10928n = i32 + 1;
                objArr4[i32] = null;
                int[] iArr11 = this.f10926l;
                Object obj3 = objArr4[i32];
                objArr4[i32] = null;
                iArr11[i32] = ((int[]) obj3).length;
                this.f10928n = i32;
                objArr4[i32] = null;
                return 0;
            case 21:
                int[] iArr12 = this.f10926l;
                int i33 = this.f10928n - 1;
                this.f10928n = i33;
                this.f10920e = iArr12[i33];
                return 0;
            case 22:
                int[] iArr13 = this.f10926l;
                int i34 = this.f10928n;
                this.f10928n = i34 + 1;
                iArr13[i34] = 50;
                return 0;
            case 23:
                int[] iArr14 = this.f10926l;
                int i35 = this.f10928n;
                this.f10928n = i35 + 1;
                iArr14[i35] = 35;
                return 0;
            case 24:
                for (int i36 = this.f10928n - 1; i36 >= 0; i36--) {
                    this.f10930p[i36] = null;
                }
                Object[] objArr5 = this.f10930p;
                this.f10928n = 1;
                objArr5[0] = this.f10924i;
                return 0;
            case 25:
                Object[] objArr6 = this.f10930p;
                int i37 = this.f10928n;
                int i38 = i37 + 1;
                this.f10928n = i38;
                objArr6[i37] = objArr6[4];
                this.f10928n = i37 + 2;
                objArr6[i38] = objArr6[5];
                return 0;
            case 26:
                int i39 = this.f10928n;
                int i40 = i39 - 1;
                this.f10928n = i40;
                int[] iArr15 = this.f10926l;
                iArr15[i39 - 2] = iArr15[i39 - 2] % iArr15[i40];
                int i41 = i39 - 2;
                this.f10928n = i41;
                this.f10930p[i41] = null;
                return 0;
            case 27:
                int[] iArr16 = this.f10926l;
                int i42 = this.f10928n;
                this.f10928n = i42 + 1;
                iArr16[i42] = 99;
                this.f10928n = i42;
                iArr16[i42 - 1] = iArr16[i42 - 1] + iArr16[i42];
                return 0;
            case 28:
                int[] iArr17 = this.f10926l;
                int i43 = this.f10928n;
                int i44 = i43 + 1;
                this.f10928n = i44;
                iArr17[i43] = iArr17[i43 - 1];
                this.f10928n = i43 + 2;
                iArr17[i44] = 128;
                int i45 = i43 + 1;
                this.f10928n = i45;
                iArr17[i43] = iArr17[i43] % iArr17[i45];
                return 0;
            case 29:
                int i46 = this.f10928n - 1;
                this.f10928n = i46;
                if (this.f10926l[i46] != 0) {
                    i9 = 0;
                }
                this.f10920e = i9;
                return 0;
            case 30:
                int[] iArr18 = this.f10926l;
                int i47 = this.f10928n;
                this.f10928n = i47 + 1;
                iArr18[i47] = 4;
                return 0;
            case 31:
                int[] iArr19 = this.f10926l;
                int i48 = this.f10928n;
                this.f10928n = i48 + 1;
                iArr19[i48] = 0;
                return 0;
            case 32:
                int i49 = this.f10928n;
                int i50 = i49 - 1;
                this.f10928n = i50;
                int[] iArr20 = this.f10926l;
                iArr20[i49 - 2] = iArr20[i49 - 2] / iArr20[i50];
                return 0;
            case 33:
                int[] iArr21 = this.f10926l;
                int i51 = this.f10928n;
                this.f10928n = i51 + 1;
                iArr21[i51] = 71;
                return 0;
            case 34:
                int i52 = this.f10928n;
                int i53 = i52 - 1;
                this.f10928n = i53;
                int[] iArr22 = this.f10926l;
                iArr22[i52 - 2] = iArr22[i52 - 2] + iArr22[i53];
                this.f10928n = i52;
                iArr22[i53] = iArr22[i52 - 2];
                return 0;
            case MutationPayload$DisplayCommand.FLAGS_FIELD_NUMBER /*35*/:
                int[] iArr23 = this.f10926l;
                int i54 = this.f10928n;
                this.f10928n = i54 + 1;
                iArr23[i54] = 33;
                return 0;
            case MutationPayload$DisplayCommand.SUBSET_FIELD_NUMBER /*36*/:
                int[] iArr24 = this.f10926l;
                int i55 = this.f10928n;
                this.f10928n = i55 + 1;
                iArr24[i55] = 0;
                this.f10928n = i55;
                iArr24[i55 - 1] = iArr24[i55 - 1] / iArr24[i55];
                return 0;
            case MutationPayload$DisplayCommand.BOUNDS_FIELD_NUMBER /*37*/:
                int[] iArr25 = this.f10926l;
                int i56 = this.f10928n;
                this.f10928n = i56 + 1;
                iArr25[i56] = 1;
                return 0;
            case MutationPayload$DisplayCommand.IMAGE_FILTER_PAINT_FIELD_NUMBER /*38*/:
                int[] iArr26 = this.f10926l;
                int i57 = this.f10928n;
                this.f10928n = i57 + 1;
                iArr26[i57] = 0;
                return 0;
            case MutationPayload$DisplayCommand.SX_FIELD_NUMBER /*39*/:
                int[] iArr27 = this.f10926l;
                int i58 = this.f10928n;
                this.f10928n = i58 + 1;
                iArr27[i58] = 24;
                return 0;
            case MutationPayload$DisplayCommand.SY_FIELD_NUMBER /*40*/:
                Object[] objArr7 = this.f10930p;
                int i59 = this.f10928n;
                this.f10928n = i59 + 1;
                objArr7[i59] = this.f10924i;
                return 0;
            case MutationPayload$DisplayCommand.LEFT_FIELD_NUMBER /*41*/:
                Object[] objArr8 = this.f10930p;
                int i60 = this.f10928n;
                this.f10928n = i60 + 1;
                objArr8[i60] = objArr8[6];
                return 0;
            case MutationPayload$DisplayCommand.TOP_FIELD_NUMBER /*42*/:
                int i61 = this.f10928n;
                int i62 = i61 - 1;
                this.f10928n = i62;
                Object[] objArr9 = this.f10930p;
                Object obj4 = objArr9[i62];
                objArr9[i62] = null;
                objArr9[7] = obj4;
                long[] jArr3 = this.f10927m;
                this.f10928n = i61;
                jArr3[i62] = jArr3[4];
                return 0;
            case MutationPayload$DisplayCommand.TYPEENUM_FIELD_NUMBER /*43*/:
                Object[] objArr10 = this.f10930p;
                int i63 = this.f10928n;
                this.f10928n = i63 + 1;
                objArr10[i63] = objArr10[7];
                return 0;
            case 44:
                int[] iArr28 = this.f10926l;
                int i64 = this.f10928n;
                this.f10928n = i64 + 1;
                iArr28[i64] = 83;
                this.f10928n = i64;
                iArr28[i64 - 1] = iArr28[i64 - 1] + iArr28[i64];
                this.f10928n = i64 + 1;
                iArr28[i64] = iArr28[i64 - 1];
                return 0;
            case 45:
                int[] iArr29 = this.f10926l;
                int i65 = this.f10928n;
                this.f10928n = i65 + 1;
                iArr29[i65] = 128;
                return 0;
            case 46:
                int[] iArr30 = this.f10926l;
                int i66 = this.f10928n;
                this.f10928n = i66 + 1;
                iArr30[i66] = 49;
                this.f10928n = i66;
                iArr30[i66 - 1] = iArr30[i66 - 1] + iArr30[i66];
                this.f10928n = i66 + 1;
                iArr30[i66] = iArr30[i66 - 1];
                return 0;
            case 47:
                Object[] objArr11 = this.f10930p;
                int i67 = this.f10928n;
                this.f10928n = i67 + 1;
                objArr11[i67] = null;
                return 0;
            case 48:
                int[] iArr31 = this.f10926l;
                int i68 = this.f10928n;
                Object[] objArr12 = this.f10930p;
                Object obj5 = objArr12[i68 - 1];
                objArr12[i68 - 1] = null;
                iArr31[i68 - 1] = ((int[]) obj5).length;
                int i69 = i68 - 1;
                this.f10928n = i69;
                objArr12[i69] = null;
                return 0;
            case 49:
                int i70 = this.f10928n - 1;
                this.f10928n = i70;
                Object[] objArr13 = this.f10930p;
                Object obj6 = objArr13[i70];
                objArr13[i70] = null;
                objArr13[5] = obj6;
                return 0;
            case 50:
                Object[] objArr14 = this.f10930p;
                int i71 = this.f10928n;
                this.f10928n = i71 + 1;
                objArr14[i71] = objArr14[4];
                return 0;
            case 51:
                Object[] objArr15 = this.f10930p;
                int i72 = this.f10928n;
                this.f10928n = i72 + 1;
                objArr15[i72] = objArr15[i72 - 1];
                return 0;
            case 52:
                int i73 = this.f10928n;
                int i74 = i73 - 1;
                this.f10928n = i74;
                Object[] objArr16 = this.f10930p;
                Object obj7 = objArr16[i74];
                objArr16[i74] = null;
                objArr16[6] = obj7;
                Object obj8 = objArr16[i73 - 2];
                objArr16[i73 - 2] = null;
                this.f10926l[i73 - 2] = ((Object[]) obj8).length;
                return 0;
            case 53:
                int i75 = this.f10928n - 1;
                this.f10928n = i75;
                int[] iArr32 = this.f10926l;
                iArr32[7] = iArr32[i75];
                return 0;
            case 54:
                int[] iArr33 = this.f10926l;
                int i76 = this.f10928n;
                this.f10928n = i76 + 1;
                iArr33[i76] = 0;
                this.f10928n = i76;
                iArr33[8] = iArr33[i76];
                return 0;
            case 55:
                int i77 = this.f10928n;
                int i78 = i77 - 2;
                this.f10928n = i78;
                int[] iArr34 = this.f10926l;
                if (iArr34[i78] >= iArr34[i77 - 1]) {
                    i9 = 0;
                }
                this.f10920e = i9;
                return 0;
            case 56:
                int[] iArr35 = this.f10926l;
                int i79 = this.f10928n;
                int i80 = i79 + 1;
                this.f10928n = i80;
                iArr35[i79] = iArr35[8];
                this.f10928n = i79 + 2;
                iArr35[i80] = iArr35[7];
                return 0;
            case 57:
                int[] iArr36 = this.f10926l;
                int i81 = this.f10928n;
                this.f10928n = i81 + 1;
                iArr36[i81] = iArr36[8];
                return 0;
            case 58:
                int i82 = this.f10928n;
                int i83 = i82 - 1;
                this.f10928n = i83;
                Object[] objArr17 = this.f10930p;
                Object[] objArr18 = objArr17[i82 - 2];
                objArr17[i82 - 2] = null;
                objArr17[i82 - 2] = objArr18[this.f10926l[i83]];
                int i84 = i82 - 2;
                this.f10928n = i84;
                Object obj9 = objArr17[i84];
                objArr17[i84] = null;
                objArr17[9] = obj9;
                this.f10928n = i82 - 1;
                objArr17[i84] = objArr17[5];
                return 0;
            case 59:
                Object[] objArr19 = this.f10930p;
                int i85 = this.f10928n;
                this.f10928n = i85 + 1;
                objArr19[i85] = objArr19[9];
                return 0;
            case 60:
                int[] iArr37 = this.f10926l;
                iArr37[8] = iArr37[8] + 1;
                return 0;
            case 61:
                Object[] objArr20 = this.f10930p;
                int i86 = this.f10928n;
                int i87 = i86 + 1;
                this.f10928n = i87;
                objArr20[i86] = objArr20[5];
                int[] iArr38 = this.f10926l;
                this.f10928n = i86 + 2;
                iArr38[i87] = 41;
                return 0;
            case 62:
                Object[] objArr21 = this.f10930p;
                int i88 = this.f10928n;
                this.f10928n = i88 + 1;
                objArr21[i88] = objArr21[5];
                return 0;
            case 63:
                int[] iArr39 = this.f10926l;
                int i89 = this.f10928n;
                int i90 = i89 + 1;
                this.f10928n = i90;
                iArr39[i89] = 2;
                this.f10928n = i89 + 2;
                iArr39[i90] = 2;
                return 0;
            case 64:
                int[] iArr40 = this.f10926l;
                int i91 = this.f10928n;
                this.f10928n = i91 + 1;
                iArr40[i91] = 27;
                this.f10928n = i91;
                iArr40[i91 - 1] = iArr40[i91 - 1] + iArr40[i91];
                this.f10928n = i91 + 1;
                iArr40[i91] = iArr40[i91 - 1];
                return 0;
            case 65:
                int[] iArr41 = this.f10926l;
                int i92 = this.f10928n;
                this.f10928n = i92 + 1;
                iArr41[i92] = 39;
                this.f10928n = i92;
                iArr41[i92 - 1] = iArr41[i92 - 1] + iArr41[i92];
                return 0;
            case 66:
                int[] iArr42 = this.f10926l;
                int i93 = this.f10928n;
                int i94 = i93 + 1;
                this.f10928n = i94;
                iArr42[i93] = iArr42[i93 - 1];
                this.f10928n = i93 + 2;
                iArr42[i94] = 128;
                return 0;
            case 67:
                int i95 = this.f10928n - 1;
                this.f10928n = i95;
                Object[] objArr22 = this.f10930p;
                Object obj10 = objArr22[i95];
                objArr22[i95] = null;
                objArr22[4] = obj10;
                return 0;
            case 68:
                int[] iArr43 = this.f10926l;
                int i96 = this.f10928n;
                int i97 = i96 + 1;
                this.f10928n = i97;
                iArr43[i96] = 46;
                this.f10928n = i96 + 2;
                iArr43[i97] = 47;
                return 0;
            case 69:
                int[] iArr44 = this.f10926l;
                int i98 = this.f10928n;
                this.f10928n = i98 + 1;
                iArr44[i98] = 59;
                return 0;
            case 70:
                int[] iArr45 = this.f10926l;
                int i99 = this.f10928n;
                this.f10928n = i99 + 1;
                iArr45[i99] = 65;
                return 0;
            case 71:
                int i100 = this.f10928n;
                int i101 = i100 - 1;
                this.f10928n = i101;
                int[] iArr46 = this.f10926l;
                iArr46[i100 - 2] = iArr46[i100 - 2] + iArr46[i101];
                return 0;
            case 72:
                int[] iArr47 = this.f10926l;
                int i102 = this.f10928n;
                this.f10928n = i102 + 1;
                iArr47[i102] = 107;
                this.f10928n = i102;
                iArr47[i102 - 1] = iArr47[i102 - 1] + iArr47[i102];
                this.f10928n = i102 + 1;
                iArr47[i102] = iArr47[i102 - 1];
                return 0;
            case 73:
                int[] iArr48 = this.f10926l;
                int i103 = this.f10928n;
                this.f10928n = i103 + 1;
                iArr48[i103] = 87;
                return 0;
            case 74:
                int[] iArr49 = this.f10926l;
                int i104 = this.f10928n;
                this.f10928n = i104 + 1;
                iArr49[i104] = 81;
                return 0;
            default:
                return i6;
        }
        return 0;
    }

    public ds(long j5, Object obj) {
        this.f10926l = new int[10];
        long[] jArr = new long[10];
        this.f10927m = jArr;
        this.f10925k = new float[10];
        this.f10931s = new double[10];
        Object[] objArr = new Object[10];
        this.f10930p = objArr;
        jArr[4] = j5;
        objArr[6] = obj;
        this.f10928n = 0;
        this.f10929o = -1;
    }

    public ds(Object obj, Object obj2) {
        this.f10926l = new int[10];
        this.f10927m = new long[10];
        this.f10925k = new float[10];
        this.f10931s = new double[10];
        Object[] objArr = new Object[10];
        this.f10930p = objArr;
        objArr[4] = obj;
        objArr[5] = obj2;
        this.f10928n = 0;
        this.f10929o = -1;
    }

    public ds(long j5, Object obj, Object obj2) {
        this.f10926l = new int[10];
        long[] jArr = new long[10];
        this.f10927m = jArr;
        this.f10925k = new float[10];
        this.f10931s = new double[10];
        Object[] objArr = new Object[10];
        this.f10930p = objArr;
        jArr[4] = j5;
        objArr[6] = obj;
        objArr[7] = obj2;
        this.f10928n = 0;
        this.f10929o = -1;
    }
}
