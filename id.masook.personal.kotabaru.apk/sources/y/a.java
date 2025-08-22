package Y;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public int f6403a;

    /* renamed from: b  reason: collision with root package name */
    public int f6404b;

    /* renamed from: c  reason: collision with root package name */
    public float f6405c;

    /* renamed from: d  reason: collision with root package name */
    public float f6406d;

    /* renamed from: e  reason: collision with root package name */
    public long f6407e;

    /* renamed from: f  reason: collision with root package name */
    public long f6408f;

    /* renamed from: g  reason: collision with root package name */
    public long f6409g;

    /* renamed from: h  reason: collision with root package name */
    public float f6410h;

    /* renamed from: i  reason: collision with root package name */
    public int f6411i;

    public final float a(long j) {
        long j5 = this.f6407e;
        if (j < j5) {
            return 0.0f;
        }
        long j9 = this.f6409g;
        if (j9 < 0 || j < j9) {
            return e.b(((float) (j - j5)) / ((float) this.f6403a), 0.0f, 1.0f) * 0.5f;
        }
        float f9 = this.f6410h;
        return (e.b(((float) (j - j9)) / ((float) this.f6411i), 0.0f, 1.0f) * f9) + (1.0f - f9);
    }
}
