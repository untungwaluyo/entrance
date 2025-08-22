package u8;

public final class j implements u {

    /* renamed from: a  reason: collision with root package name */
    public final t f23539a;

    public j(Throwable th) {
        this.f23539a = new t(this, (e) null, th, 2);
    }

    public final t b() {
        return this.f23539a;
    }

    public final p c() {
        throw new IllegalStateException("unexpected call");
    }

    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    public final boolean d() {
        return false;
    }

    public final t f() {
        return this.f23539a;
    }

    public final u retry() {
        throw new IllegalStateException("unexpected retry");
    }
}
