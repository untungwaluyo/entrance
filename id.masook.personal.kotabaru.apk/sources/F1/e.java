package f1;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16121a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f16122b;

    public /* synthetic */ e(f fVar, int i6) {
        this.f16121a = i6;
        this.f16122b = fVar;
    }

    public final void run() {
        switch (this.f16121a) {
            case 0:
                f.a(this.f16122b);
                return;
            default:
                f.b(this.f16122b);
                return;
        }
    }
}
