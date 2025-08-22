package b3;

import java.util.Objects;

/* renamed from: b3.i1  reason: case insensitive filesystem */
public final class C0361i1 extends C0380p {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f8611e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0376n1 f8612f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0361i1(C0376n1 n1Var, C0389s0 s0Var, int i6) {
        super(s0Var);
        this.f8611e = i6;
        switch (i6) {
            case 1:
                Objects.requireNonNull(n1Var);
                this.f8612f = n1Var;
                super(s0Var);
                return;
            default:
                Objects.requireNonNull(n1Var);
                this.f8612f = n1Var;
                return;
        }
    }

    public final void a() {
        switch (this.f8611e) {
            case 0:
                C0376n1 n1Var = this.f8612f;
                n1Var.m();
                if (n1Var.D()) {
                    Y y8 = ((C0389s0) n1Var.f2148b).f8737f;
                    C0389s0.l(y8);
                    y8.f8428o.a("Inactivity, disconnecting from the service");
                    n1Var.u();
                    return;
                }
                return;
            default:
                Y y9 = ((C0389s0) this.f8612f.f2148b).f8737f;
                C0389s0.l(y9);
                y9.j.a("Tasks have been queued for a long time");
                return;
        }
    }
}
