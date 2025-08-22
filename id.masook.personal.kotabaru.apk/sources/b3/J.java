package b3;

public abstract class J extends E {

    /* renamed from: c  reason: collision with root package name */
    public boolean f8216c;

    public J(C0389s0 s0Var) {
        super(s0Var);
        ((C0389s0) this.f2148b).f8728A++;
    }

    public final void n() {
        if (!this.f8216c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void o() {
        if (this.f8216c) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!p()) {
            ((C0389s0) this.f2148b).f8730C.incrementAndGet();
            this.f8216c = true;
        }
    }

    public abstract boolean p();
}
