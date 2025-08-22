package p;

public final class F0 {

    /* renamed from: a  reason: collision with root package name */
    public int f21670a;

    /* renamed from: b  reason: collision with root package name */
    public int f21671b;

    /* renamed from: c  reason: collision with root package name */
    public int f21672c;

    /* renamed from: d  reason: collision with root package name */
    public int f21673d;

    /* renamed from: e  reason: collision with root package name */
    public int f21674e;

    /* renamed from: f  reason: collision with root package name */
    public int f21675f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f21676g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f21677h;

    public final void a(int i6, int i9) {
        this.f21672c = i6;
        this.f21673d = i9;
        this.f21677h = true;
        if (this.f21676g) {
            if (i9 != Integer.MIN_VALUE) {
                this.f21670a = i9;
            }
            if (i6 != Integer.MIN_VALUE) {
                this.f21671b = i6;
                return;
            }
            return;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f21670a = i6;
        }
        if (i9 != Integer.MIN_VALUE) {
            this.f21671b = i9;
        }
    }
}
