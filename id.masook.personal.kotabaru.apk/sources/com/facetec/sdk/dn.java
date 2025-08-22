package com.facetec.sdk;

import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommand;

public class dn {

    /* renamed from: a  reason: collision with root package name */
    public long f10847a;

    /* renamed from: b  reason: collision with root package name */
    public int f10848b;

    /* renamed from: c  reason: collision with root package name */
    public int f10849c;

    /* renamed from: d  reason: collision with root package name */
    public long f10850d;

    /* renamed from: e  reason: collision with root package name */
    public float f10851e;

    /* renamed from: f  reason: collision with root package name */
    public double f10852f;

    /* renamed from: g  reason: collision with root package name */
    public double f10853g;

    /* renamed from: h  reason: collision with root package name */
    public float f10854h;

    /* renamed from: i  reason: collision with root package name */
    public Object f10855i;
    public Object j;

    /* renamed from: k  reason: collision with root package name */
    private int f10856k;

    /* renamed from: l  reason: collision with root package name */
    private final long[] f10857l;

    /* renamed from: m  reason: collision with root package name */
    private final int[] f10858m;

    /* renamed from: n  reason: collision with root package name */
    private final float[] f10859n;

    /* renamed from: o  reason: collision with root package name */
    private int f10860o;

    /* renamed from: q  reason: collision with root package name */
    private final Object[] f10861q;

    /* renamed from: s  reason: collision with root package name */
    private final double[] f10862s;

    public dn() {
        this.f10858m = new int[10];
        this.f10857l = new long[10];
        this.f10859n = new float[10];
        this.f10862s = new double[10];
        this.f10861q = new Object[10];
        this.f10860o = 0;
        this.f10856k = -1;
    }

    public int d(int i6) {
        int i9 = 1;
        switch (i6) {
            case 1:
                int i10 = this.f10860o - this.f10849c;
                this.f10860o = i10;
                this.f10856k = i10;
                return 0;
            case 2:
                int[] iArr = this.f10858m;
                int i11 = this.f10856k;
                this.f10856k = i11 + 1;
                this.f10848b = iArr[i11];
                return 0;
            case 3:
                int[] iArr2 = this.f10858m;
                int i12 = this.f10860o;
                this.f10860o = i12 + 1;
                iArr2[i12] = 1;
                return 0;
            case 4:
                Object[] objArr = this.f10861q;
                int i13 = this.f10860o;
                this.f10860o = i13 + 1;
                objArr[i13] = this.f10855i;
                return 0;
            case 5:
                Object[] objArr2 = this.f10861q;
                int i14 = this.f10856k;
                this.f10856k = i14 + 1;
                Object obj = objArr2[i14];
                objArr2[i14] = null;
                this.j = obj;
                return 0;
            case 6:
                int[] iArr3 = this.f10858m;
                int i15 = this.f10860o;
                this.f10860o = i15 + 1;
                iArr3[i15] = this.f10849c;
                return 0;
            case 7:
                int i16 = this.f10860o - 1;
                this.f10860o = i16;
                if (this.f10858m[i16] == 0) {
                    i9 = 0;
                }
                this.f10848b = i9;
                return 0;
            case 8:
                Object[] objArr3 = this.f10861q;
                int i17 = this.f10860o;
                int i18 = i17 + 1;
                this.f10860o = i18;
                objArr3[i17] = objArr3[5];
                int[] iArr4 = this.f10858m;
                this.f10860o = i17 + 2;
                iArr4[i18] = 1;
                return 0;
            case 9:
                Object[] objArr4 = this.f10861q;
                int i19 = this.f10860o;
                this.f10860o = i19 + 1;
                objArr4[i19] = objArr4[5];
                return 0;
            case 10:
                Object[] objArr5 = this.f10861q;
                int i20 = this.f10860o;
                int i21 = i20 + 1;
                this.f10860o = i21;
                objArr5[i20] = null;
                this.f10860o = i20 + 2;
                objArr5[i21] = null;
                return 0;
            case 11:
                int i22 = this.f10860o;
                int i23 = i22 - 2;
                this.f10860o = i23;
                Object[] objArr6 = this.f10861q;
                Object obj2 = objArr6[i23];
                objArr6[i23] = null;
                Object obj3 = objArr6[i22 - 1];
                objArr6[i22 - 1] = null;
                if (obj2 != obj3) {
                    i9 = 0;
                }
                this.f10848b = i9;
                return 0;
            case 12:
                Object[] objArr7 = this.f10861q;
                int i24 = this.f10860o;
                int i25 = i24 + 1;
                this.f10860o = i25;
                objArr7[i24] = objArr7[5];
                int i26 = i24 + 2;
                this.f10860o = i26;
                objArr7[i25] = objArr7[9];
                int[] iArr5 = this.f10858m;
                this.f10860o = i24 + 3;
                iArr5[i26] = 1;
                return 0;
            case 13:
                Object[] objArr8 = this.f10861q;
                int i27 = this.f10860o;
                this.f10860o = i27 + 1;
                objArr8[i27] = objArr8[6];
                return 0;
            case 14:
                int i28 = this.f10860o - 1;
                this.f10860o = i28;
                Object[] objArr9 = this.f10861q;
                Object obj4 = objArr9[i28];
                objArr9[i28] = null;
                if (obj4 != null) {
                    i9 = 0;
                }
                this.f10848b = i9;
                return 0;
            case 15:
                Object[] objArr10 = this.f10861q;
                int i29 = this.f10860o;
                this.f10860o = i29 + 1;
                objArr10[i29] = objArr10[9];
                return 0;
            case 16:
                int[] iArr6 = this.f10858m;
                int i30 = this.f10860o;
                this.f10860o = i30 + 1;
                iArr6[i30] = 0;
                return 0;
            case 17:
                Object[] objArr11 = this.f10861q;
                int i31 = this.f10860o;
                this.f10860o = i31 + 1;
                objArr11[i31] = objArr11[7];
                return 0;
            case 18:
                Object[] objArr12 = this.f10861q;
                int i32 = this.f10860o;
                int i33 = i32 + 1;
                this.f10860o = i33;
                objArr12[i32] = objArr12[5];
                this.f10860o = i32 + 2;
                objArr12[i33] = objArr12[9];
                return 0;
            case 19:
                int i34 = this.f10860o - 1;
                this.f10860o = i34;
                this.f10861q[i34] = null;
                return 0;
            case 20:
                Object[] objArr13 = this.f10861q;
                int i35 = this.f10860o;
                int i36 = i35 + 1;
                this.f10860o = i36;
                objArr13[i35] = objArr13[9];
                int[] iArr7 = this.f10858m;
                this.f10860o = i35 + 2;
                iArr7[i36] = 0;
                return 0;
            case 21:
                int[] iArr8 = this.f10858m;
                int i37 = this.f10860o;
                this.f10860o = i37 + 1;
                iArr8[i37] = 2;
                return 0;
            case 22:
                int i38 = this.f10860o;
                int i39 = i38 - 1;
                this.f10860o = i39;
                int[] iArr9 = this.f10858m;
                iArr9[i38 - 2] = iArr9[i38 - 2] % iArr9[i39];
                return 0;
            case 23:
                break;
            case 24:
                int i40 = this.f10860o;
                int i41 = i40 - 1;
                this.f10860o = i41;
                int[] iArr10 = this.f10858m;
                iArr10[i40 - 2] = iArr10[i40 - 2] % iArr10[i41];
                int i42 = i40 - 2;
                this.f10860o = i42;
                this.f10861q[i42] = null;
                break;
            case 25:
                int[] iArr11 = this.f10858m;
                int i43 = this.f10860o;
                int i44 = i43 + 1;
                this.f10860o = i44;
                iArr11[i43] = 2;
                this.f10860o = i43 + 2;
                iArr11[i44] = 2;
                int i45 = i43 + 1;
                this.f10860o = i45;
                iArr11[i43] = iArr11[i43] % iArr11[i45];
                return 0;
            case 26:
                int[] iArr12 = this.f10858m;
                int i46 = this.f10860o;
                this.f10860o = i46 + 1;
                iArr12[i46] = 87;
                this.f10860o = i46;
                iArr12[i46 - 1] = iArr12[i46 - 1] + iArr12[i46];
                this.f10860o = i46 + 1;
                iArr12[i46] = iArr12[i46 - 1];
                return 0;
            case 27:
                int[] iArr13 = this.f10858m;
                int i47 = this.f10860o;
                this.f10860o = i47 + 1;
                iArr13[i47] = 128;
                return 0;
            case 28:
                Object[] objArr14 = this.f10861q;
                int i48 = this.f10860o;
                Object obj5 = objArr14[i48 - 1];
                objArr14[i48 - 1] = null;
                this.j = obj5;
                return 0;
            case 29:
                Object[] objArr15 = this.f10861q;
                int i49 = this.f10860o;
                this.f10860o = i49 + 1;
                objArr15[i49] = null;
                return 0;
            case 30:
                int[] iArr14 = this.f10858m;
                int i50 = this.f10860o;
                this.f10860o = i50 + 1;
                iArr14[i50] = 43;
                this.f10860o = i50;
                iArr14[i50 - 1] = iArr14[i50 - 1] + iArr14[i50];
                return 0;
            case 31:
                int[] iArr15 = this.f10858m;
                int i51 = this.f10860o;
                int i52 = i51 + 1;
                this.f10860o = i52;
                iArr15[i51] = iArr15[i51 - 1];
                this.f10860o = i51 + 2;
                iArr15[i52] = 128;
                return 0;
            case 32:
                int[] iArr16 = this.f10858m;
                int i53 = this.f10860o;
                this.f10860o = i53 + 1;
                iArr16[i53] = 2;
                this.f10860o = i53;
                iArr16[i53 - 1] = iArr16[i53 - 1] % iArr16[i53];
                return 0;
            case 33:
                Object[] objArr16 = this.f10861q;
                int i54 = this.f10860o;
                int i55 = i54 + 1;
                this.f10860o = i55;
                objArr16[i54] = objArr16[9];
                int[] iArr17 = this.f10858m;
                this.f10860o = i54 + 2;
                iArr17[i55] = 1;
                return 0;
            case 34:
                int[] iArr18 = this.f10858m;
                int i56 = this.f10860o;
                this.f10860o = i56 + 1;
                iArr18[i56] = 97;
                return 0;
            case MutationPayload$DisplayCommand.FLAGS_FIELD_NUMBER /*35*/:
                int i57 = this.f10860o;
                int i58 = i57 - 1;
                this.f10860o = i58;
                int[] iArr19 = this.f10858m;
                iArr19[i57 - 2] = iArr19[i57 - 2] + iArr19[i58];
                return 0;
            case MutationPayload$DisplayCommand.SUBSET_FIELD_NUMBER /*36*/:
                int[] iArr20 = this.f10858m;
                int i59 = this.f10860o - 1;
                this.f10860o = i59;
                this.f10848b = iArr20[i59];
                return 0;
            case MutationPayload$DisplayCommand.BOUNDS_FIELD_NUMBER /*37*/:
                int[] iArr21 = this.f10858m;
                int i60 = this.f10860o;
                this.f10860o = i60 + 1;
                iArr21[i60] = 62;
                return 0;
            case MutationPayload$DisplayCommand.IMAGE_FILTER_PAINT_FIELD_NUMBER /*38*/:
                int[] iArr22 = this.f10858m;
                int i61 = this.f10860o;
                this.f10860o = i61 + 1;
                iArr22[i61] = 21;
                return 0;
            case MutationPayload$DisplayCommand.SX_FIELD_NUMBER /*39*/:
                for (int i62 = this.f10860o - 1; i62 >= 0; i62--) {
                    this.f10861q[i62] = null;
                }
                Object[] objArr17 = this.f10861q;
                this.f10860o = 1;
                objArr17[0] = this.f10855i;
                return 0;
            case MutationPayload$DisplayCommand.SY_FIELD_NUMBER /*40*/:
                Object[] objArr18 = this.f10861q;
                int i63 = this.f10860o;
                this.f10860o = i63 + 1;
                objArr18[i63] = objArr18[8];
                return 0;
            case MutationPayload$DisplayCommand.LEFT_FIELD_NUMBER /*41*/:
                int[] iArr23 = this.f10858m;
                int i64 = this.f10860o;
                this.f10860o = i64 + 1;
                iArr23[i64] = 11;
                this.f10860o = i64;
                iArr23[i64 - 1] = iArr23[i64 - 1] + iArr23[i64];
                this.f10860o = i64 + 1;
                iArr23[i64] = iArr23[i64 - 1];
                return 0;
            case MutationPayload$DisplayCommand.TOP_FIELD_NUMBER /*42*/:
                int[] iArr24 = this.f10858m;
                int i65 = this.f10860o;
                this.f10860o = i65 + 1;
                iArr24[i65] = 128;
                this.f10860o = i65;
                iArr24[i65 - 1] = iArr24[i65 - 1] % iArr24[i65];
                return 0;
            case MutationPayload$DisplayCommand.TYPEENUM_FIELD_NUMBER /*43*/:
                int[] iArr25 = this.f10858m;
                int i66 = this.f10860o;
                this.f10860o = i66 + 1;
                iArr25[i66] = 121;
                this.f10860o = i66;
                iArr25[i66 - 1] = iArr25[i66 - 1] + iArr25[i66];
                this.f10860o = i66 + 1;
                iArr25[i66] = iArr25[i66 - 1];
                return 0;
            case 44:
                int i67 = this.f10860o - 1;
                this.f10860o = i67;
                if (this.f10858m[i67] != 0) {
                    i9 = 0;
                }
                this.f10848b = i9;
                return 0;
            case 45:
                Object[] objArr19 = this.f10861q;
                int i68 = this.f10860o;
                int i69 = i68 + 1;
                this.f10860o = i69;
                objArr19[i68] = objArr19[8];
                this.f10860o = i68 + 2;
                objArr19[i69] = objArr19[5];
                return 0;
            case 46:
                Object[] objArr20 = this.f10861q;
                int i70 = this.f10860o;
                int i71 = i70 + 1;
                this.f10860o = i71;
                objArr20[i70] = objArr20[9];
                this.f10860o = i70 + 2;
                objArr20[i71] = objArr20[6];
                return 0;
            case 47:
                Object[] objArr21 = this.f10861q;
                int i72 = this.f10860o;
                this.f10860o = i72 + 1;
                objArr21[i72] = null;
                int[] iArr26 = this.f10858m;
                Object obj6 = objArr21[i72];
                objArr21[i72] = null;
                iArr26[i72] = ((int[]) obj6).length;
                return 0;
            case 48:
                int[] iArr27 = this.f10858m;
                int i73 = this.f10860o;
                this.f10860o = i73 + 1;
                iArr27[i73] = 91;
                return 0;
            case 49:
                int[] iArr28 = this.f10858m;
                int i74 = this.f10860o;
                this.f10860o = i74 + 1;
                iArr28[i74] = 12;
                return 0;
            case 50:
                Object[] objArr22 = this.f10861q;
                int i75 = this.f10860o;
                int i76 = i75 + 1;
                this.f10860o = i76;
                objArr22[i75] = objArr22[5];
                this.f10860o = i75 + 2;
                objArr22[i76] = objArr22[i75];
                return 0;
            case 51:
                int[] iArr29 = this.f10858m;
                int i77 = this.f10860o;
                this.f10860o = i77 + 1;
                iArr29[i77] = 81;
                return 0;
            case 52:
                int i78 = this.f10860o;
                int i79 = i78 - 1;
                this.f10860o = i79;
                int[] iArr30 = this.f10858m;
                iArr30[i78 - 2] = iArr30[i78 - 2] + iArr30[i79];
                this.f10860o = i78;
                iArr30[i79] = iArr30[i78 - 2];
                this.f10860o = i78 + 1;
                iArr30[i78] = 128;
                return 0;
            case 53:
                int[] iArr31 = this.f10858m;
                int i80 = this.f10860o;
                this.f10860o = i80 + 1;
                iArr31[i80] = 9;
                return 0;
            case 54:
                Object[] objArr23 = this.f10861q;
                int i81 = this.f10860o;
                this.f10860o = i81 + 1;
                objArr23[i81] = objArr23[i81 - 1];
                this.f10860o = i81;
                Object obj7 = objArr23[i81];
                objArr23[i81] = null;
                objArr23[6] = obj7;
                return 0;
            case 55:
                Object[] objArr24 = this.f10861q;
                int i82 = this.f10860o;
                int i83 = i82 + 1;
                this.f10860o = i83;
                objArr24[i82] = objArr24[5];
                this.f10860o = i82 + 2;
                objArr24[i83] = objArr24[6];
                return 0;
            case 56:
                Object[] objArr25 = this.f10861q;
                int i84 = this.f10860o;
                int i85 = i84 + 1;
                this.f10860o = i85;
                objArr25[i84] = objArr25[5];
                int i86 = i84 + 2;
                this.f10860o = i86;
                objArr25[i85] = objArr25[8];
                int[] iArr32 = this.f10858m;
                this.f10860o = i84 + 3;
                iArr32[i86] = 1;
                return 0;
            case 57:
                Object[] objArr26 = this.f10861q;
                int i87 = this.f10860o;
                int i88 = i87 + 1;
                this.f10860o = i88;
                objArr26[i87] = objArr26[5];
                int i89 = i87 + 2;
                this.f10860o = i89;
                objArr26[i88] = objArr26[8];
                int[] iArr33 = this.f10858m;
                this.f10860o = i87 + 3;
                iArr33[i89] = 0;
                return 0;
            case 58:
                int[] iArr34 = this.f10858m;
                int i90 = this.f10860o;
                int i91 = i90 + 1;
                this.f10860o = i91;
                iArr34[i90] = 2;
                this.f10860o = i90 + 2;
                iArr34[i91] = 2;
                return 0;
            case 59:
                int[] iArr35 = this.f10858m;
                int i92 = this.f10860o;
                this.f10860o = i92 + 1;
                iArr35[i92] = 107;
                this.f10860o = i92;
                iArr35[i92 - 1] = iArr35[i92 - 1] + iArr35[i92];
                this.f10860o = i92 + 1;
                iArr35[i92] = iArr35[i92 - 1];
                return 0;
            case 60:
                int[] iArr36 = this.f10858m;
                int i93 = this.f10860o;
                this.f10860o = i93 + 1;
                iArr36[i93] = 29;
                return 0;
            case 61:
                int[] iArr37 = this.f10858m;
                int i94 = this.f10860o;
                int i95 = i94 + 1;
                this.f10860o = i95;
                iArr37[i94] = iArr37[i94 - 1];
                this.f10860o = i94 + 2;
                iArr37[i95] = 128;
                int i96 = i94 + 1;
                this.f10860o = i96;
                iArr37[i94] = iArr37[i94] % iArr37[i96];
                return 0;
            case 62:
                Object[] objArr27 = this.f10861q;
                int i97 = this.f10860o;
                int i98 = i97 + 1;
                this.f10860o = i98;
                objArr27[i97] = objArr27[5];
                int[] iArr38 = this.f10858m;
                this.f10860o = i97 + 2;
                iArr38[i98] = 0;
                return 0;
            case 63:
                int i99 = this.f10860o;
                int i100 = i99 - 1;
                this.f10860o = i100;
                Object[] objArr28 = this.f10861q;
                objArr28[i100] = null;
                this.f10860o = i99;
                objArr28[i100] = objArr28[5];
                return 0;
            case 64:
                int[] iArr39 = this.f10858m;
                int i101 = this.f10860o;
                this.f10860o = i101 + 1;
                iArr39[i101] = 87;
                return 0;
            case 65:
                int[] iArr40 = this.f10858m;
                int i102 = this.f10860o;
                this.f10860o = i102 + 1;
                iArr40[i102] = iArr40[i102 - 1];
                return 0;
            case 66:
                int[] iArr41 = this.f10858m;
                int i103 = this.f10860o;
                this.f10860o = i103 + 1;
                iArr41[i103] = 111;
                return 0;
            case 67:
                int i104 = this.f10860o;
                int i105 = i104 - 1;
                this.f10860o = i105;
                int[] iArr42 = this.f10858m;
                iArr42[i104 - 2] = iArr42[i104 - 2] + iArr42[i105];
                this.f10860o = i104;
                iArr42[i105] = iArr42[i104 - 2];
                return 0;
            case 68:
                int[] iArr43 = this.f10858m;
                int i106 = this.f10860o;
                int i107 = i106 + 1;
                this.f10860o = i107;
                iArr43[i106] = 18;
                this.f10860o = i106 + 2;
                iArr43[i107] = 0;
                int i108 = i106 + 1;
                this.f10860o = i108;
                iArr43[i106] = iArr43[i106] / iArr43[i108];
                return 0;
            case 69:
                int[] iArr44 = this.f10858m;
                int i109 = this.f10860o;
                this.f10860o = i109 + 1;
                iArr44[i109] = 93;
                return 0;
            case 70:
                int[] iArr45 = this.f10858m;
                int i110 = this.f10860o;
                this.f10860o = i110 + 1;
                iArr45[i110] = 75;
                return 0;
            case 71:
                int[] iArr46 = this.f10858m;
                int i111 = this.f10860o;
                this.f10860o = i111 + 1;
                iArr46[i111] = 2;
                this.f10860o = i111;
                iArr46[i111 - 1] = iArr46[i111 - 1] % iArr46[i111];
                int i112 = i111 - 1;
                this.f10860o = i112;
                this.f10861q[i112] = null;
                return 0;
            case 72:
                int[] iArr47 = this.f10858m;
                int i113 = this.f10860o;
                this.f10860o = i113 + 1;
                iArr47[i113] = 29;
                this.f10860o = i113;
                iArr47[i113 - 1] = iArr47[i113 - 1] + iArr47[i113];
                this.f10860o = i113 + 1;
                iArr47[i113] = iArr47[i113 - 1];
                return 0;
            case 73:
                Object[] objArr29 = this.f10861q;
                int i114 = this.f10860o;
                this.f10860o = i114 + 1;
                objArr29[i114] = null;
                int[] iArr48 = this.f10858m;
                Object obj8 = objArr29[i114];
                objArr29[i114] = null;
                iArr48[i114] = ((int[]) obj8).length;
                this.f10860o = i114;
                objArr29[i114] = null;
                return 0;
            case 74:
                int[] iArr49 = this.f10858m;
                int i115 = this.f10860o;
                this.f10860o = i115 + 1;
                iArr49[i115] = 51;
                this.f10860o = i115;
                iArr49[i115 - 1] = iArr49[i115 - 1] + iArr49[i115];
                this.f10860o = i115 + 1;
                iArr49[i115] = iArr49[i115 - 1];
                return 0;
            case 75:
                int[] iArr50 = this.f10858m;
                int i116 = this.f10860o;
                this.f10860o = i116 + 1;
                iArr50[i116] = 14;
                return 0;
            case 76:
                int[] iArr51 = this.f10858m;
                int i117 = this.f10860o;
                this.f10860o = i117 + 1;
                iArr51[i117] = 22;
                return 0;
            case 77:
                int[] iArr52 = this.f10858m;
                int i118 = this.f10860o;
                this.f10860o = i118 + 1;
                iArr52[i118] = 19;
                return 0;
            default:
                return i6;
        }
        return 0;
    }

    public dn(Object obj) {
        this.f10858m = new int[10];
        this.f10857l = new long[10];
        this.f10859n = new float[10];
        this.f10862s = new double[10];
        Object[] objArr = new Object[10];
        this.f10861q = objArr;
        objArr[5] = obj;
        this.f10860o = 0;
        this.f10856k = -1;
    }

    public dn(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f10858m = new int[10];
        this.f10857l = new long[10];
        this.f10859n = new float[10];
        this.f10862s = new double[10];
        Object[] objArr = new Object[10];
        this.f10861q = objArr;
        objArr[5] = obj;
        objArr[6] = obj2;
        objArr[7] = obj3;
        objArr[8] = obj4;
        this.f10860o = 0;
        this.f10856k = -1;
    }

    public dn(Object obj, Object obj2) {
        this.f10858m = new int[10];
        this.f10857l = new long[10];
        this.f10859n = new float[10];
        this.f10862s = new double[10];
        Object[] objArr = new Object[10];
        this.f10861q = objArr;
        objArr[5] = obj;
        objArr[6] = obj2;
        this.f10860o = 0;
        this.f10856k = -1;
    }

    public dn(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f10858m = new int[10];
        this.f10857l = new long[10];
        this.f10859n = new float[10];
        this.f10862s = new double[10];
        Object[] objArr = new Object[10];
        this.f10861q = objArr;
        objArr[5] = obj;
        objArr[6] = obj2;
        objArr[7] = obj3;
        objArr[8] = obj4;
        objArr[9] = obj5;
        this.f10860o = 0;
        this.f10856k = -1;
    }
}
