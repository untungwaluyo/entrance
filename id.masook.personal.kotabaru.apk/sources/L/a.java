package L;

import M.b;
import android.graphics.Color;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final float f3624a;

    /* renamed from: b  reason: collision with root package name */
    public final float f3625b;

    /* renamed from: c  reason: collision with root package name */
    public final float f3626c;

    /* renamed from: d  reason: collision with root package name */
    public final float f3627d;

    /* renamed from: e  reason: collision with root package name */
    public final float f3628e;

    /* renamed from: f  reason: collision with root package name */
    public final float f3629f;

    public a(float f9, float f10, float f11, float f12, float f13, float f14) {
        this.f3624a = f9;
        this.f3625b = f10;
        this.f3626c = f11;
        this.f3627d = f12;
        this.f3628e = f13;
        this.f3629f = f14;
    }

    public static a a(int i6) {
        float f9;
        m mVar = m.f3658k;
        float f10 = b.f(Color.red(i6));
        float f11 = b.f(Color.green(i6));
        float f12 = b.f(Color.blue(i6));
        float[][] fArr = b.f3633d;
        float[] fArr2 = fArr[0];
        float f13 = fArr2[1] * f11;
        float f14 = (fArr2[2] * f12) + f13 + (fArr2[0] * f10);
        float[] fArr3 = fArr[1];
        float f15 = fArr3[1] * f11;
        float f16 = (fArr3[2] * f12) + f15 + (fArr3[0] * f10);
        float[] fArr4 = fArr[2];
        float f17 = (f12 * fArr4[2]) + (f11 * fArr4[1]) + (f10 * fArr4[0]);
        float[][] fArr5 = b.f3630a;
        float[] fArr6 = fArr5[0];
        float f18 = fArr6[1] * f16;
        float f19 = (fArr6[2] * f17) + f18 + (fArr6[0] * f14);
        float[] fArr7 = fArr5[1];
        float f20 = fArr7[1] * f16;
        float f21 = fArr7[2] * f17;
        float[] fArr8 = fArr5[2];
        float f22 = f14 * fArr8[0];
        float f23 = f17 * fArr8[2];
        float[] fArr9 = mVar.f3665g;
        float f24 = fArr9[0] * f19;
        float f25 = fArr9[1] * (f21 + f20 + (fArr7[0] * f14));
        float f26 = fArr9[2] * (f23 + (f16 * fArr8[1]) + f22);
        float abs = Math.abs(f24);
        float f27 = mVar.f3666h;
        float pow = (float) Math.pow(((double) (abs * f27)) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow(((double) (Math.abs(f25) * f27)) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow(((double) (Math.abs(f26) * f27)) / 100.0d, 0.42d);
        float signum = ((Math.signum(f24) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f25) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f26) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d9 = (double) signum3;
        float f28 = ((float) (((((double) signum2) * -12.0d) + (((double) signum) * 11.0d)) + d9)) / 11.0f;
        float f29 = ((float) (((double) (signum + signum2)) - (d9 * 2.0d))) / 9.0f;
        float f30 = signum2 * 20.0f;
        float f31 = ((21.0f * signum3) + ((signum * 20.0f) + f30)) / 20.0f;
        float f32 = (((signum * 40.0f) + f30) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2((double) f29, (double) f28)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f33 = atan2;
        float f34 = (3.1415927f * f33) / 180.0f;
        float f35 = f32 * mVar.f3660b;
        float f36 = mVar.f3659a;
        float f37 = mVar.f3662d;
        float pow4 = ((float) Math.pow((double) (f35 / f36), (double) (mVar.j * f37))) * 100.0f;
        Math.sqrt((double) (pow4 / 100.0f));
        float f38 = f36 + 4.0f;
        if (((double) f33) < 20.14d) {
            f9 = 360.0f + f33;
        } else {
            f9 = f33;
        }
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, (double) mVar.f3664f), 0.73d)) * ((float) Math.pow((double) ((((((((float) (Math.cos(((((double) f9) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * mVar.f3663e) * mVar.f3661c) * ((float) Math.sqrt((double) ((f29 * f29) + (f28 * f28))))) / (f31 + 0.305f)), 0.9d));
        float sqrt = pow5 * ((float) Math.sqrt(((double) pow4) / 100.0d));
        Math.sqrt((double) ((pow5 * f37) / f38));
        float f39 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((double) ((mVar.f3667i * sqrt * 0.0228f) + 1.0f))) * 43.85965f;
        double d10 = (double) f34;
        return new a(f33, sqrt, pow4, f39, log * ((float) Math.cos(d10)), log * ((float) Math.sin(d10)));
    }

    public static a b(float f9, float f10, float f11) {
        m mVar = m.f3658k;
        float f12 = mVar.f3662d;
        double d9 = ((double) f9) / 100.0d;
        Math.sqrt(d9);
        Math.sqrt((double) (((f10 / ((float) Math.sqrt(d9))) * mVar.f3662d) / (mVar.f3659a + 4.0f)));
        float f13 = (1.7f * f9) / ((0.007f * f9) + 1.0f);
        float log = ((float) Math.log((((double) (mVar.f3667i * f10)) * 0.0228d) + 1.0d)) * 43.85965f;
        double d10 = (double) ((3.1415927f * f11) / 180.0f);
        return new a(f11, f10, f9, f13, log * ((float) Math.cos(d10)), log * ((float) Math.sin(d10)));
    }

    public final int c(m mVar) {
        float f9;
        m mVar2 = mVar;
        float f10 = this.f3625b;
        float f11 = this.f3626c;
        if (((double) f10) != 0.0d) {
            double d9 = (double) f11;
            if (d9 != 0.0d) {
                f9 = f10 / ((float) Math.sqrt(d9 / 100.0d));
                float pow = (float) Math.pow(((double) f9) / Math.pow(1.64d - Math.pow(0.29d, (double) mVar2.f3664f), 0.73d), 1.1111111111111112d);
                double d10 = (double) ((this.f3624a * 3.1415927f) / 180.0f);
                float pow2 = mVar2.f3659a * ((float) Math.pow(((double) f11) / 100.0d, (1.0d / ((double) mVar2.f3662d)) / ((double) mVar2.j)));
                float cos = ((float) (Math.cos(2.0d + d10) + 3.8d)) * 0.25f * 3846.1538f * mVar2.f3663e * mVar2.f3661c;
                float f12 = pow2 / mVar2.f3660b;
                float sin = (float) Math.sin(d10);
                float cos2 = (float) Math.cos(d10);
                float f13 = 11.0f * pow * cos2;
                float f14 = (((0.305f + f12) * 23.0f) * pow) / (((pow * 108.0f) * sin) + (f13 + (cos * 23.0f)));
                float f15 = cos2 * f14;
                float f16 = f14 * sin;
                float f17 = f12 * 460.0f;
                float f18 = ((288.0f * f16) + ((451.0f * f15) + f17)) / 1403.0f;
                float f19 = ((f17 - (891.0f * f15)) - (261.0f * f16)) / 1403.0f;
                float f20 = ((f17 - (f15 * 220.0f)) - (f16 * 6300.0f)) / 1403.0f;
                float signum = Math.signum(f18);
                float f21 = 100.0f / mVar2.f3666h;
                float pow3 = signum * f21 * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f18)) * 27.13d) / (400.0d - ((double) Math.abs(f18))))), 2.380952380952381d));
                float signum2 = Math.signum(f19) * f21 * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f19)) * 27.13d) / (400.0d - ((double) Math.abs(f19))))), 2.380952380952381d));
                float[] fArr = mVar2.f3665g;
                float f22 = pow3 / fArr[0];
                float f23 = signum2 / fArr[1];
                float signum3 = ((Math.signum(f20) * f21) * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f20)) * 27.13d) / (400.0d - ((double) Math.abs(f20))))), 2.380952380952381d))) / fArr[2];
                float[][] fArr2 = b.f3631b;
                float[] fArr3 = fArr2[0];
                float f24 = fArr3[1] * f23;
                float f25 = (fArr3[2] * signum3) + f24 + (fArr3[0] * f22);
                float[] fArr4 = fArr2[1];
                float f26 = fArr4[1] * f23;
                float f27 = fArr4[2] * signum3;
                float[] fArr5 = fArr2[2];
                float f28 = f22 * fArr5[0];
                return b.a((double) f25, (double) (f27 + f26 + (fArr4[0] * f22)), (double) ((signum3 * fArr5[2]) + (f23 * fArr5[1]) + f28));
            }
        }
        f9 = 0.0f;
        float pow4 = (float) Math.pow(((double) f9) / Math.pow(1.64d - Math.pow(0.29d, (double) mVar2.f3664f), 0.73d), 1.1111111111111112d);
        double d102 = (double) ((this.f3624a * 3.1415927f) / 180.0f);
        float pow22 = mVar2.f3659a * ((float) Math.pow(((double) f11) / 100.0d, (1.0d / ((double) mVar2.f3662d)) / ((double) mVar2.j)));
        float cos3 = ((float) (Math.cos(2.0d + d102) + 3.8d)) * 0.25f * 3846.1538f * mVar2.f3663e * mVar2.f3661c;
        float f122 = pow22 / mVar2.f3660b;
        float sin2 = (float) Math.sin(d102);
        float cos22 = (float) Math.cos(d102);
        float f132 = 11.0f * pow4 * cos22;
        float f142 = (((0.305f + f122) * 23.0f) * pow4) / (((pow4 * 108.0f) * sin2) + (f132 + (cos3 * 23.0f)));
        float f152 = cos22 * f142;
        float f162 = f142 * sin2;
        float f172 = f122 * 460.0f;
        float f182 = ((288.0f * f162) + ((451.0f * f152) + f172)) / 1403.0f;
        float f192 = ((f172 - (891.0f * f152)) - (261.0f * f162)) / 1403.0f;
        float f202 = ((f172 - (f152 * 220.0f)) - (f162 * 6300.0f)) / 1403.0f;
        float signum4 = Math.signum(f182);
        float f212 = 100.0f / mVar2.f3666h;
        float pow32 = signum4 * f212 * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f182)) * 27.13d) / (400.0d - ((double) Math.abs(f182))))), 2.380952380952381d));
        float signum22 = Math.signum(f192) * f212 * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f192)) * 27.13d) / (400.0d - ((double) Math.abs(f192))))), 2.380952380952381d));
        float[] fArr6 = mVar2.f3665g;
        float f222 = pow32 / fArr6[0];
        float f232 = signum22 / fArr6[1];
        float signum32 = ((Math.signum(f202) * f212) * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f202)) * 27.13d) / (400.0d - ((double) Math.abs(f202))))), 2.380952380952381d))) / fArr6[2];
        float[][] fArr22 = b.f3631b;
        float[] fArr32 = fArr22[0];
        float f242 = fArr32[1] * f232;
        float f252 = (fArr32[2] * signum32) + f242 + (fArr32[0] * f222);
        float[] fArr42 = fArr22[1];
        float f262 = fArr42[1] * f232;
        float f272 = fArr42[2] * signum32;
        float[] fArr52 = fArr22[2];
        float f282 = f222 * fArr52[0];
        return b.a((double) f252, (double) (f272 + f262 + (fArr42[0] * f222)), (double) ((signum32 * fArr52[2]) + (f232 * fArr52[1]) + f282));
    }
}
