package M;

import V3.b;
import android.graphics.Path;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public char f3882a;

    /* renamed from: b  reason: collision with root package name */
    public final float[] f3883b;

    public e(char c9, float[] fArr) {
        this.f3882a = c9;
        this.f3883b = fArr;
    }

    public static void a(Path path, float f9, float f10, float f11, float f12, float f13, float f14, float f15, boolean z9, boolean z10) {
        double d9;
        double d10;
        boolean z11;
        float f16 = f9;
        float f17 = f11;
        float f18 = f13;
        boolean z12 = z10;
        double radians = Math.toRadians((double) f15);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d11 = (double) f16;
        double d12 = (double) f10;
        double d13 = (d12 * sin) + (d11 * cos);
        double d14 = d11;
        double d15 = (double) f18;
        double d16 = d13 / d15;
        double d17 = radians;
        double d18 = (double) f14;
        double d19 = ((d12 * cos) + (((double) (-f16)) * sin)) / d18;
        double d20 = d12;
        double d21 = (double) f12;
        double d22 = ((d21 * sin) + (((double) f17) * cos)) / d15;
        double d23 = ((d21 * cos) + (((double) (-f17)) * sin)) / d18;
        double d24 = d16 - d22;
        double d25 = d19 - d23;
        double d26 = (d16 + d22) / 2.0d;
        double d27 = (d19 + d23) / 2.0d;
        double d28 = (d25 * d25) + (d24 * d24);
        if (d28 != 0.0d) {
            double d29 = (1.0d / d28) - 0.25d;
            if (d29 < 0.0d) {
                float sqrt = (float) (Math.sqrt(d28) / 1.99999d);
                a(path, f9, f10, f11, f12, f18 * sqrt, f14 * sqrt, f15, z9, z10);
                return;
            }
            double sqrt2 = Math.sqrt(d29);
            double d30 = d24 * sqrt2;
            double d31 = sqrt2 * d25;
            if (z9 == z12) {
                d10 = d26 - d31;
                d9 = d27 + d30;
            } else {
                d10 = d26 + d31;
                d9 = d27 - d30;
            }
            double d32 = d19 - d9;
            double d33 = sin;
            double atan2 = Math.atan2(d32, d16 - d10);
            double atan22 = Math.atan2(d23 - d9, d22 - d10) - atan2;
            int i6 = 0;
            int i9 = (atan22 > 0.0d ? 1 : (atan22 == 0.0d ? 0 : -1));
            if (i9 >= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z12 != z11) {
                if (i9 > 0) {
                    atan22 -= 6.283185307179586d;
                } else {
                    atan22 += 6.283185307179586d;
                }
            }
            double d34 = d10 * d15;
            double d35 = d9 * d18;
            double d36 = (d34 * cos) - (d35 * d33);
            double d37 = (d35 * cos) + (d34 * d33);
            int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
            double cos2 = Math.cos(d17);
            double sin2 = Math.sin(d17);
            double cos3 = Math.cos(atan2);
            double sin3 = Math.sin(atan2);
            double d38 = -d15;
            double d39 = d38 * cos2;
            double d40 = d18 * sin2;
            double d41 = (d39 * sin3) - (d40 * cos3);
            double d42 = d38 * sin2;
            double d43 = d18 * cos2;
            double d44 = (cos3 * d43) + (sin3 * d42);
            double d45 = atan22 / ((double) ceil);
            double d46 = atan2;
            while (i6 < ceil) {
                double d47 = d46 + d45;
                double sin4 = Math.sin(d47);
                double cos4 = Math.cos(d47);
                double d48 = d45;
                double d49 = (((d15 * cos2) * cos4) + d36) - (d40 * sin4);
                double d50 = d36;
                double d51 = (d43 * sin4) + (d15 * sin2 * cos4) + d37;
                double d52 = (d39 * sin4) - (d40 * cos4);
                double d53 = (cos4 * d43) + (sin4 * d42);
                double d54 = d47 - d46;
                double tan = Math.tan(d54 / 2.0d);
                double sqrt3 = ((Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d) * Math.sin(d54)) / 3.0d;
                double d55 = (d41 * sqrt3) + d14;
                int i10 = ceil;
                double d56 = d43;
                double d57 = (d44 * sqrt3) + d20;
                double d58 = d42;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d55, (float) d57, (float) (d49 - (sqrt3 * d52)), (float) (d51 - (sqrt3 * d53)), (float) d49, (float) d51);
                i6++;
                d43 = d56;
                d42 = d58;
                ceil = i10;
                cos2 = cos2;
                d46 = d47;
                d15 = d15;
                d44 = d53;
                d41 = d52;
                d14 = d49;
                d20 = d51;
                d45 = d48;
                d36 = d50;
            }
        }
    }

    public static void b(e[] eVarArr, Path path) {
        int i6;
        int i9;
        int i10;
        char c9;
        int i11;
        e eVar;
        int i12;
        char c10;
        int i13;
        int i14;
        e eVar2;
        boolean z9;
        boolean z10;
        float f9;
        float f10;
        int i15;
        char c11;
        int i16;
        int i17;
        float f11;
        float f12;
        boolean z11;
        boolean z12;
        int i18;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        e[] eVarArr2 = eVarArr;
        Path path2 = path;
        float[] fArr = new float[6];
        int length = eVarArr2.length;
        char c12 = 'm';
        int i19 = 0;
        while (i19 < length) {
            e eVar3 = eVarArr2[i19];
            char c13 = eVar3.f3882a;
            float f23 = fArr[0];
            float f24 = fArr[1];
            float f25 = fArr[2];
            float f26 = fArr[3];
            float f27 = fArr[4];
            float f28 = fArr[5];
            switch (c13) {
                case 'A':
                case 'a':
                    i6 = 7;
                    break;
                case 'C':
                case 'c':
                    i6 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i6 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i6 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path2.moveTo(f27, f28);
                    f23 = f27;
                    f25 = f23;
                    f24 = f28;
                    f26 = f24;
                    break;
            }
            i6 = 2;
            float f29 = f27;
            float f30 = f28;
            float f31 = f23;
            float f32 = f24;
            int i20 = 0;
            while (true) {
                float[] fArr2 = eVar3.f3883b;
                if (i20 < fArr2.length) {
                    if (c13 != 'A') {
                        if (c13 != 'C') {
                            if (c13 == 'H') {
                                float[] fArr3 = fArr2;
                                i9 = i20;
                                c9 = c13;
                                i10 = i19;
                                i11 = length;
                                eVar = eVar3;
                                path2.lineTo(fArr3[i9], f32);
                                f31 = fArr3[i9];
                            } else if (c13 == 'Q') {
                                float[] fArr4 = fArr2;
                                i15 = i20;
                                c11 = c13;
                                i16 = i19;
                                i17 = length;
                                eVar = eVar3;
                                int i21 = i15 + 1;
                                int i22 = i15 + 2;
                                int i23 = i15 + 3;
                                path2.quadTo(fArr4[i15], fArr4[i21], fArr4[i22], fArr4[i23]);
                                f11 = fArr4[i15];
                                f12 = fArr4[i21];
                                f31 = fArr4[i22];
                                f32 = fArr4[i23];
                            } else if (c13 == 'V') {
                                float[] fArr5 = fArr2;
                                i9 = i20;
                                c9 = c13;
                                i10 = i19;
                                i11 = length;
                                eVar = eVar3;
                                path2.lineTo(f31, fArr5[i9]);
                                f32 = fArr5[i9];
                            } else if (c13 != 'a') {
                                if (c13 != 'c') {
                                    if (c13 == 'h') {
                                        float[] fArr6 = fArr2;
                                        i9 = i20;
                                        float f33 = f32;
                                        path2.rLineTo(fArr6[i9], 0.0f);
                                        f31 += fArr6[i9];
                                    } else if (c13 == 'q') {
                                        float[] fArr7 = fArr2;
                                        i9 = i20;
                                        float f34 = f32;
                                        float f35 = f31;
                                        int i24 = i9 + 1;
                                        int i25 = i9 + 2;
                                        int i26 = i9 + 3;
                                        path2.rQuadTo(fArr7[i9], fArr7[i24], fArr7[i25], fArr7[i26]);
                                        float f36 = f35 + fArr7[i9];
                                        float f37 = f35 + fArr7[i25];
                                        f32 = f34 + fArr7[i26];
                                        f26 = fArr7[i24] + f34;
                                        f25 = f36;
                                        c9 = c13;
                                        i10 = i19;
                                        i11 = length;
                                        f31 = f37;
                                    } else if (c13 == 'v') {
                                        float[] fArr8 = fArr2;
                                        i9 = i20;
                                        float f38 = f31;
                                        path2.rLineTo(0.0f, fArr8[i9]);
                                        f32 += fArr8[i9];
                                    } else if (c13 != 'L') {
                                        if (c13 == 'M') {
                                            float[] fArr9 = fArr2;
                                            i9 = i20;
                                            f31 = fArr9[i9];
                                            f32 = fArr9[i9 + 1];
                                            if (i9 > 0) {
                                                path2.lineTo(f31, f32);
                                            } else {
                                                path2.moveTo(f31, f32);
                                            }
                                        } else if (c13 != 'S') {
                                            if (c13 == 'T') {
                                                float[] fArr10 = fArr2;
                                                i18 = i20;
                                                float f39 = f32;
                                                float f40 = f31;
                                                if (c12 == 'q' || c12 == 't' || c12 == 'Q' || c12 == 'T') {
                                                    f13 = (f40 * 2.0f) - f25;
                                                    f14 = (f39 * 2.0f) - f26;
                                                } else {
                                                    f13 = f40;
                                                    f14 = f39;
                                                }
                                                int i27 = i18 + 1;
                                                path2.quadTo(f13, f14, fArr10[i18], fArr10[i27]);
                                                f15 = fArr10[i18];
                                                f16 = fArr10[i27];
                                            } else if (c13 == 'l') {
                                                float[] fArr11 = fArr2;
                                                i9 = i20;
                                                int i28 = i9 + 1;
                                                path2.rLineTo(fArr11[i9], fArr11[i28]);
                                                f31 += fArr11[i9];
                                                f32 += fArr11[i28];
                                            } else if (c13 == 'm') {
                                                float[] fArr12 = fArr2;
                                                i9 = i20;
                                                float f41 = fArr12[i9];
                                                f31 += f41;
                                                float f42 = fArr12[i9 + 1];
                                                f32 += f42;
                                                if (i9 > 0) {
                                                    path2.rLineTo(f41, f42);
                                                } else {
                                                    path2.rMoveTo(f41, f42);
                                                }
                                            } else if (c13 == 's') {
                                                if (c12 == 'c' || c12 == 's' || c12 == 'C' || c12 == 'S') {
                                                    float f43 = f31 - f25;
                                                    f20 = f32 - f26;
                                                    f19 = f43;
                                                } else {
                                                    f20 = 0.0f;
                                                    f19 = 0.0f;
                                                }
                                                float f44 = fArr2[i20];
                                                int i29 = i20 + 1;
                                                float f45 = fArr2[i29];
                                                int i30 = i20 + 2;
                                                int i31 = i20 + 3;
                                                float[] fArr13 = fArr2;
                                                i18 = i20;
                                                float f46 = f20;
                                                float f47 = f44;
                                                float f48 = f45;
                                                float f49 = f32;
                                                float f50 = f31;
                                                path.rCubicTo(f19, f46, f47, f48, fArr2[i30], fArr2[i31]);
                                                f13 = f50 + fArr13[i18];
                                                f14 = f49 + fArr13[i29];
                                                f15 = f50 + fArr13[i30];
                                                f16 = fArr13[i31] + f49;
                                            } else if (c13 != 't') {
                                                i9 = i20;
                                            } else {
                                                if (c12 == 'q' || c12 == 't' || c12 == 'Q' || c12 == 'T') {
                                                    f21 = f31 - f25;
                                                    f22 = f32 - f26;
                                                } else {
                                                    f22 = 0;
                                                    f21 = 0;
                                                }
                                                int i32 = i20 + 1;
                                                path2.rQuadTo(f21, f22, fArr2[i20], fArr2[i32]);
                                                float f51 = f21 + f31;
                                                float f52 = f22 + f32;
                                                f31 += fArr2[i20];
                                                f32 += fArr2[i32];
                                                f26 = f52;
                                                i9 = i20;
                                                c9 = c13;
                                                i10 = i19;
                                                i11 = length;
                                                f25 = f51;
                                            }
                                            f26 = f14;
                                            f25 = f13;
                                            c9 = c13;
                                            i10 = i19;
                                            i11 = length;
                                            f31 = f15;
                                            f32 = f16;
                                        } else {
                                            float[] fArr14 = fArr2;
                                            i9 = i20;
                                            float f53 = f32;
                                            float f54 = f31;
                                            if (c12 == 'c' || c12 == 's' || c12 == 'C' || c12 == 'S') {
                                                f17 = (f53 * 2.0f) - f26;
                                                f18 = (f54 * 2.0f) - f25;
                                            } else {
                                                f18 = f54;
                                                f17 = f53;
                                            }
                                            int i33 = i9 + 1;
                                            int i34 = i9 + 2;
                                            int i35 = i9 + 3;
                                            path.cubicTo(f18, f17, fArr14[i9], fArr14[i33], fArr14[i34], fArr14[i35]);
                                            float f55 = fArr14[i9];
                                            float f56 = fArr14[i33];
                                            f31 = fArr14[i34];
                                            f32 = fArr14[i35];
                                            f26 = f56;
                                            f25 = f55;
                                        }
                                        f30 = f32;
                                        f29 = f31;
                                    } else {
                                        float[] fArr15 = fArr2;
                                        i9 = i20;
                                        int i36 = i9 + 1;
                                        path2.lineTo(fArr15[i9], fArr15[i36]);
                                        f31 = fArr15[i9];
                                        f32 = fArr15[i36];
                                    }
                                    c9 = c13;
                                    i10 = i19;
                                    i11 = length;
                                } else {
                                    float[] fArr16 = fArr2;
                                    i18 = i20;
                                    float f57 = f32;
                                    float f58 = f31;
                                    int i37 = i18 + 2;
                                    int i38 = i18 + 3;
                                    int i39 = i18 + 4;
                                    int i40 = i18 + 5;
                                    path.rCubicTo(fArr16[i18], fArr16[i18 + 1], fArr16[i37], fArr16[i38], fArr16[i39], fArr16[i40]);
                                    f13 = f58 + fArr16[i37];
                                    f14 = f57 + fArr16[i38];
                                    f15 = f58 + fArr16[i39];
                                    f16 = fArr16[i40] + f57;
                                    f26 = f14;
                                    f25 = f13;
                                    c9 = c13;
                                    i10 = i19;
                                    i11 = length;
                                    f31 = f15;
                                    f32 = f16;
                                }
                                eVar = eVar3;
                            } else {
                                float[] fArr17 = fArr2;
                                i12 = i20;
                                float f59 = f32;
                                float f60 = f31;
                                int i41 = i12 + 5;
                                float f61 = fArr17[i41] + f60;
                                int i42 = i12 + 6;
                                float f62 = fArr17[i42] + f59;
                                float f63 = fArr17[i12];
                                float f64 = fArr17[i12 + 1];
                                float f65 = fArr17[i12 + 2];
                                if (fArr17[i12 + 3] != 0.0f) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (fArr17[i12 + 4] != 0.0f) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                c10 = c13;
                                float f66 = f65;
                                i14 = length;
                                eVar2 = eVar3;
                                i13 = i19;
                                a(path, f60, f59, f61, f62, f63, f64, f66, z11, z12);
                                f9 = f60 + fArr17[i41];
                                f10 = f59 + fArr17[i42];
                            }
                            i20 = i9 + i6;
                            e[] eVarArr3 = eVarArr;
                            eVar3 = eVar;
                            length = i11;
                            c12 = c9;
                            c13 = c12;
                            i19 = i10;
                        } else {
                            float[] fArr18 = fArr2;
                            i15 = i20;
                            c11 = c13;
                            i16 = i19;
                            i17 = length;
                            eVar = eVar3;
                            int i43 = i15 + 2;
                            int i44 = i15 + 3;
                            int i45 = i15 + 4;
                            int i46 = i15 + 5;
                            path.cubicTo(fArr18[i15], fArr18[i15 + 1], fArr18[i43], fArr18[i44], fArr18[i45], fArr18[i46]);
                            f31 = fArr18[i45];
                            f32 = fArr18[i46];
                            f11 = fArr18[i43];
                            f12 = fArr18[i44];
                        }
                        f25 = f11;
                        f26 = f12;
                        i20 = i9 + i6;
                        e[] eVarArr32 = eVarArr;
                        eVar3 = eVar;
                        length = i11;
                        c12 = c9;
                        c13 = c12;
                        i19 = i10;
                    } else {
                        float[] fArr19 = fArr2;
                        i12 = i20;
                        float f67 = f32;
                        float f68 = f31;
                        c10 = c13;
                        i13 = i19;
                        i14 = length;
                        eVar2 = eVar3;
                        int i47 = i12 + 5;
                        float f69 = fArr19[i47];
                        int i48 = i12 + 6;
                        float f70 = fArr19[i48];
                        float f71 = fArr19[i12];
                        float f72 = fArr19[i12 + 1];
                        float f73 = fArr19[i12 + 2];
                        if (fArr19[i12 + 3] != 0.0f) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (fArr19[i12 + 4] != 0.0f) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        a(path, f68, f67, f69, f70, f71, f72, f73, z9, z10);
                        f9 = fArr19[i47];
                        f10 = fArr19[i48];
                    }
                    f26 = f32;
                    f25 = f31;
                    i20 = i9 + i6;
                    e[] eVarArr322 = eVarArr;
                    eVar3 = eVar;
                    length = i11;
                    c12 = c9;
                    c13 = c12;
                    i19 = i10;
                } else {
                    fArr[0] = f31;
                    fArr[1] = f32;
                    fArr[2] = f25;
                    fArr[3] = f26;
                    fArr[4] = f29;
                    fArr[5] = f30;
                    c12 = eVar3.f3882a;
                    i19++;
                    eVarArr2 = eVarArr;
                    length = length;
                }
            }
        }
    }

    public e(e eVar) {
        this.f3882a = eVar.f3882a;
        float[] fArr = eVar.f3883b;
        this.f3883b = b.e(fArr, fArr.length);
    }
}
