package L;

public final class m {

    /* renamed from: k  reason: collision with root package name */
    public static final m f3658k;

    /* renamed from: a  reason: collision with root package name */
    public final float f3659a;

    /* renamed from: b  reason: collision with root package name */
    public final float f3660b;

    /* renamed from: c  reason: collision with root package name */
    public final float f3661c;

    /* renamed from: d  reason: collision with root package name */
    public final float f3662d;

    /* renamed from: e  reason: collision with root package name */
    public final float f3663e;

    /* renamed from: f  reason: collision with root package name */
    public final float f3664f;

    /* renamed from: g  reason: collision with root package name */
    public final float[] f3665g;

    /* renamed from: h  reason: collision with root package name */
    public final float f3666h;

    /* renamed from: i  reason: collision with root package name */
    public final float f3667i;
    public final float j;

    static {
        float f9;
        float[] fArr = b.f3632c;
        float n5 = (float) ((((double) b.n()) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = b.f3630a;
        float f10 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f11 = fArr[1];
        float f12 = (fArr3[1] * f11) + (fArr3[0] * f10);
        float f13 = fArr[2];
        float f14 = (fArr3[2] * f13) + f12;
        float[] fArr4 = fArr2[1];
        float f15 = fArr4[1] * f11;
        float f16 = (fArr4[2] * f13) + f15 + (fArr4[0] * f10);
        float[] fArr5 = fArr2[2];
        float f17 = f10 * fArr5[0];
        float f18 = (f13 * fArr5[2]) + (f11 * fArr5[1]) + f17;
        if (((double) 1.0f) >= 0.9d) {
            f9 = 0.69f;
        } else {
            f9 = 0.655f;
        }
        float exp = (1.0f - (((float) Math.exp((double) (((-n5) - 42.0f) / 92.0f))) * 0.2777778f)) * 1.0f;
        double d9 = (double) exp;
        if (d9 > 1.0d) {
            exp = 1.0f;
        } else if (d9 < 0.0d) {
            exp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f14) * exp) + 1.0f) - exp, (((100.0f / f16) * exp) + 1.0f) - exp, (((100.0f / f18) * exp) + 1.0f) - exp};
        float f19 = 1.0f / ((5.0f * n5) + 1.0f);
        float f20 = f19 * f19 * f19 * f19;
        float f21 = 1.0f - f20;
        float cbrt = (0.1f * f21 * f21 * ((float) Math.cbrt(((double) n5) * 5.0d))) + (f20 * n5);
        float n9 = b.n() / fArr[1];
        double d10 = (double) n9;
        float f22 = f16;
        float sqrt = ((float) Math.sqrt(d10)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d10, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * cbrt) * f14)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * cbrt) * f22)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * cbrt) * f18)) / 100.0d, 0.42d)};
        float f23 = fArr7[0];
        float f24 = (f23 * 400.0f) / (f23 + 27.13f);
        float f25 = fArr7[1];
        float f26 = (f25 * 400.0f) / (f25 + 27.13f);
        float f27 = fArr7[2];
        float[] fArr8 = {f24, f26, (400.0f * f27) / (f27 + 27.13f)};
        float f28 = n9;
        f3658k = new m(f28, ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * pow, pow, pow, f9, 1.0f, fArr6, cbrt, (float) Math.pow((double) cbrt, 0.25d), sqrt);
    }

    public m(float f9, float f10, float f11, float f12, float f13, float f14, float[] fArr, float f15, float f16, float f17) {
        this.f3664f = f9;
        this.f3659a = f10;
        this.f3660b = f11;
        this.f3661c = f12;
        this.f3662d = f13;
        this.f3663e = f14;
        this.f3665g = fArr;
        this.f3666h = f15;
        this.f3667i = f16;
        this.j = f17;
    }
}
