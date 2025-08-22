package u8;

public final class s implements u {

    /* renamed from: a  reason: collision with root package name */
    public final p f23599a;

    public s(p pVar) {
        this.f23599a = pVar;
    }

    public final t b() {
        throw new IllegalStateException("already connected");
    }

    public final p c() {
        return this.f23599a;
    }

    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    public final boolean d() {
        return true;
    }

    public final t f() {
        throw new IllegalStateException("already connected");
    }

    public final u retry() {
        throw new IllegalStateException("unexpected retry");
    }
}
