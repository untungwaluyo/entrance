package b3;

public abstract class F1 extends B1 {

    /* renamed from: d  reason: collision with root package name */
    public boolean f8087d;

    public F1(K1 k12) {
        super(k12);
        this.f8030c.f8252r++;
    }

    public final void n() {
        if (!this.f8087d) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void o() {
        if (!this.f8087d) {
            p();
            this.f8030c.f8253s++;
            this.f8087d = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    public abstract void p();
}
