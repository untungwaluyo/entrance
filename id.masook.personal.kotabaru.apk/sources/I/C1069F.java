package i;

/* renamed from: i.F  reason: case insensitive filesystem */
public final class C1069F {

    /* renamed from: e  reason: collision with root package name */
    public static C1069F f17237e;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17238a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f17239b;

    /* renamed from: c  reason: collision with root package name */
    public long f17240c;

    /* renamed from: d  reason: collision with root package name */
    public long f17241d;

    public /* synthetic */ C1069F() {
    }

    public static void c(C1069F f9, long j, long j5, int i6) {
        if ((i6 & 1) != 0) {
            j = 0;
        }
        if ((i6 & 2) != 0) {
            j5 = 0;
        }
        synchronized (f9) {
            if (j < 0) {
                throw new IllegalStateException("Check failed.");
            } else if (j5 >= 0) {
                try {
                    long j9 = f9.f17240c + j;
                    f9.f17240c = j9;
                    long j10 = f9.f17241d + j5;
                    f9.f17241d = j10;
                    if (j10 > j9) {
                        throw new IllegalStateException("Check failed.");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }
    }

    public void a(double d9, double d10, long j) {
        float f9 = ((float) (j - 946728000000L)) / 8.64E7f;
        float f10 = (0.01720197f * f9) + 6.24006f;
        double d11 = (double) f10;
        double sin = (Math.sin((double) (f10 * 3.0f)) * 5.236000106378924E-6d) + (Math.sin((double) (2.0f * f10)) * 3.4906598739326E-4d) + (Math.sin(d11) * 0.03341960161924362d) + d11 + 1.796593063d + 3.141592653589793d;
        double d12 = (-d10) / 360.0d;
        double sin2 = (Math.sin(2.0d * sin) * -0.0069d) + (Math.sin(d11) * 0.0053d) + ((double) (((float) Math.round(((double) (f9 - 9.0E-4f)) - d12)) + 9.0E-4f)) + d12;
        double asin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(sin));
        double d13 = 0.01745329238474369d * d9;
        double sin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(asin) * Math.sin(d13))) / (Math.cos(asin) * Math.cos(d13));
        if (sin3 >= 1.0d) {
            this.f17239b = 1;
            this.f17240c = -1;
            this.f17241d = -1;
        } else if (sin3 <= -1.0d) {
            this.f17239b = 0;
            this.f17240c = -1;
            this.f17241d = -1;
        } else {
            double acos = (double) ((float) (Math.acos(sin3) / 6.283185307179586d));
            this.f17240c = Math.round((sin2 + acos) * 8.64E7d) + 946728000000L;
            long round = Math.round((sin2 - acos) * 8.64E7d) + 946728000000L;
            this.f17241d = round;
            if (round >= j || this.f17240c <= j) {
                this.f17239b = 1;
            } else {
                this.f17239b = 0;
            }
        }
    }

    public synchronized long b() {
        return this.f17240c - this.f17241d;
    }

    public String toString() {
        switch (this.f17238a) {
            case 1:
                return "WindowCounter(streamId=" + this.f17239b + ", total=" + this.f17240c + ", acknowledged=" + this.f17241d + ", unacknowledged=" + b() + ')';
            default:
                return super.toString();
        }
    }

    public C1069F(int i6) {
        this.f17239b = i6;
    }
}
