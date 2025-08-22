package Q1;

import H1.g;

public final class p {

    /* renamed from: b  reason: collision with root package name */
    public static final p f4711b = new p(2);

    /* renamed from: c  reason: collision with root package name */
    public static final p f4712c = new p(0);

    /* renamed from: d  reason: collision with root package name */
    public static final p f4713d;

    /* renamed from: e  reason: collision with root package name */
    public static final p f4714e = new p(3);

    /* renamed from: f  reason: collision with root package name */
    public static final p f4715f;

    /* renamed from: g  reason: collision with root package name */
    public static final g f4716g;

    /* renamed from: h  reason: collision with root package name */
    public static final boolean f4717h = true;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4718a;

    static {
        p pVar = new p(1);
        f4713d = pVar;
        f4715f = pVar;
        f4716g = g.a(pVar, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
    }

    public /* synthetic */ p(int i6) {
        this.f4718a = i6;
    }

    public final int a(int i6, int i9, int i10, int i11) {
        switch (this.f4718a) {
            case 0:
                if (b(i6, i9, i10, i11) == 1.0f) {
                    return 2;
                }
                return f4711b.a(i6, i9, i10, i11);
            case 1:
                return 2;
            case 2:
                if (f4717h) {
                    return 2;
                }
                return 1;
            default:
                return 2;
        }
    }

    public final float b(int i6, int i9, int i10, int i11) {
        switch (this.f4718a) {
            case 0:
                return Math.min(1.0f, f4711b.b(i6, i9, i10, i11));
            case 1:
                return Math.max(((float) i10) / ((float) i6), ((float) i11) / ((float) i9));
            case 2:
                if (f4717h) {
                    return Math.min(((float) i10) / ((float) i6), ((float) i11) / ((float) i9));
                }
                int max = Math.max(i9 / i11, i6 / i10);
                if (max == 0) {
                    return 1.0f;
                }
                return 1.0f / ((float) Integer.highestOneBit(max));
            default:
                return 1.0f;
        }
    }
}
