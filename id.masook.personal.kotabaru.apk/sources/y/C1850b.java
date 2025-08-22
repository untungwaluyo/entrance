package y;

/* renamed from: y.b  reason: case insensitive filesystem */
public final class C1850b extends Throwable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24337a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1850b(String str, int i6) {
        super(str);
        this.f24337a = i6;
    }

    private final synchronized Throwable a() {
        return this;
    }

    private final synchronized Throwable b() {
        return this;
    }

    public final synchronized Throwable fillInStackTrace() {
        switch (this.f24337a) {
            case 0:
                a();
                return this;
            default:
                b();
                return this;
        }
    }
}
