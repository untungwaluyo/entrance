package m0;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public double f20498a = Math.sqrt(1500.0d);

    /* renamed from: b  reason: collision with root package name */
    public double f20499b = 0.5d;

    /* renamed from: c  reason: collision with root package name */
    public boolean f20500c = false;

    /* renamed from: d  reason: collision with root package name */
    public double f20501d;

    /* renamed from: e  reason: collision with root package name */
    public double f20502e;

    /* renamed from: f  reason: collision with root package name */
    public double f20503f;

    /* renamed from: g  reason: collision with root package name */
    public double f20504g;

    /* renamed from: h  reason: collision with root package name */
    public double f20505h;

    /* renamed from: i  reason: collision with root package name */
    public double f20506i;
    public final c j = new Object();

    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Object, m0.c] */
    public e(float f9) {
        this.f20506i = (double) f9;
    }

    public final c a(double d9, double d10, long j5) {
        double d11;
        double d12;
        if (!this.f20500c) {
            if (this.f20506i != Double.MAX_VALUE) {
                double d13 = this.f20499b;
                if (d13 > 1.0d) {
                    double d14 = this.f20498a;
                    this.f20503f = (Math.sqrt((d13 * d13) - 1.0d) * d14) + ((-d13) * d14);
                    double d15 = this.f20499b;
                    double d16 = this.f20498a;
                    this.f20504g = ((-d15) * d16) - (Math.sqrt((d15 * d15) - 1.0d) * d16);
                } else if (d13 >= 0.0d && d13 < 1.0d) {
                    this.f20505h = Math.sqrt(1.0d - (d13 * d13)) * this.f20498a;
                }
                this.f20500c = true;
            } else {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
        }
        double d17 = ((double) j5) / 1000.0d;
        double d18 = d9 - this.f20506i;
        double d19 = this.f20499b;
        int i6 = (d19 > 1.0d ? 1 : (d19 == 1.0d ? 0 : -1));
        if (i6 > 0) {
            double d20 = this.f20504g;
            double d21 = ((d20 * d18) - d10) / (d20 - this.f20503f);
            double d22 = d18 - d21;
            d11 = (Math.pow(2.718281828459045d, this.f20503f * d17) * d21) + (Math.pow(2.718281828459045d, d20 * d17) * d22);
            double d23 = this.f20504g;
            double pow = Math.pow(2.718281828459045d, d23 * d17) * d22 * d23;
            double d24 = this.f20503f;
            d12 = (Math.pow(2.718281828459045d, d24 * d17) * d21 * d24) + pow;
        } else if (i6 == 0) {
            double d25 = this.f20498a;
            double d26 = (d25 * d18) + d10;
            double d27 = (d26 * d17) + d18;
            double pow2 = Math.pow(2.718281828459045d, (-d25) * d17) * d27;
            double pow3 = Math.pow(2.718281828459045d, (-this.f20498a) * d17) * d27;
            double d28 = -this.f20498a;
            d12 = (Math.pow(2.718281828459045d, d28 * d17) * d26) + (pow3 * d28);
            d11 = pow2;
        } else {
            double d29 = 1.0d / this.f20505h;
            double d30 = this.f20498a;
            double d31 = ((d19 * d30 * d18) + d10) * d29;
            double sin = ((Math.sin(this.f20505h * d17) * d31) + (Math.cos(this.f20505h * d17) * d18)) * Math.pow(2.718281828459045d, (-d19) * d30 * d17);
            double d32 = this.f20498a;
            double d33 = this.f20499b;
            double d34 = (-d32) * sin * d33;
            double pow4 = Math.pow(2.718281828459045d, (-d33) * d32 * d17);
            double d35 = this.f20505h;
            double d36 = sin;
            double d37 = (-d35) * d18;
            double d38 = this.f20505h;
            d12 = (((Math.cos(d38 * d17) * d31 * d38) + (Math.sin(d35 * d17) * d37)) * pow4) + d34;
            d11 = d36;
        }
        c cVar = this.j;
        cVar.f20479a = (float) (d11 + this.f20506i);
        cVar.f20480b = (float) d12;
        return cVar;
    }
}
