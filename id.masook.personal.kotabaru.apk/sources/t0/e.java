package T0;

public final class e extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    public final f f5424a;

    /* renamed from: b  reason: collision with root package name */
    public final Throwable f5425b;

    public e(f fVar, Throwable th) {
        super(th);
        this.f5424a = fVar;
        this.f5425b = th;
    }

    public final Throwable getCause() {
        return this.f5425b;
    }
}
