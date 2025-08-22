package b3;

import I.y;

/* renamed from: b3.z0  reason: case insensitive filesystem */
public abstract class C0404z0 extends y {

    /* renamed from: c  reason: collision with root package name */
    public boolean f8838c;

    public C0404z0(C0389s0 s0Var) {
        super(s0Var);
        ((C0389s0) this.f2148b).f8728A++;
    }

    public abstract boolean n();

    public final void o() {
        if (!this.f8838c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void p() {
        if (this.f8838c) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!n()) {
            ((C0389s0) this.f2148b).f8730C.incrementAndGet();
            this.f8838c = true;
        }
    }
}
