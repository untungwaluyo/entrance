package b3;

import java.util.Objects;

/* renamed from: b3.y  reason: case insensitive filesystem */
public final class C0401y implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8811a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f8812b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ E f8813c;

    public C0401y(D d9, long j) {
        this.f8812b = j;
        Objects.requireNonNull(d9);
        this.f8813c = d9;
    }

    public final void run() {
        switch (this.f8811a) {
            case 0:
                ((D) this.f8813c).s(this.f8812b);
                return;
            default:
                C0343c1 c1Var = (C0343c1) this.f8813c;
                D d9 = ((C0389s0) c1Var.f2148b).f8744n;
                C0389s0.i(d9);
                d9.p(this.f8812b);
                c1Var.f8479f = null;
                return;
        }
    }

    public C0401y(C0343c1 c1Var, long j) {
        this.f8812b = j;
        Objects.requireNonNull(c1Var);
        this.f8813c = c1Var;
    }
}
