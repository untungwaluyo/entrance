package I7;

public final class z extends C0100b {

    /* renamed from: c  reason: collision with root package name */
    public int f2844c;

    /* renamed from: d  reason: collision with root package name */
    public int f2845d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ A f2846e;

    public z(A a3) {
        this.f2846e = a3;
        this.f2844c = a3.f2805d;
        this.f2845d = a3.f2804c;
    }

    public final void a() {
        int i6 = this.f2844c;
        if (i6 == 0) {
            this.f2815a = 2;
            return;
        }
        A a3 = this.f2846e;
        int i9 = this.f2845d;
        this.f2816b = a3.f2802a[i9];
        this.f2815a = 1;
        this.f2845d = (i9 + 1) % a3.f2803b;
        this.f2844c = i6 - 1;
    }
}
