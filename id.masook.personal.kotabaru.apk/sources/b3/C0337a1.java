package b3;

import java.util.Objects;

/* renamed from: b3.a1  reason: case insensitive filesystem */
public final class C0337a1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8449a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0343c1 f8450b;

    public C0337a1(C0343c1 c1Var, int i6) {
        this.f8449a = i6;
        switch (i6) {
            case 1:
                Objects.requireNonNull(c1Var);
                this.f8450b = c1Var;
                return;
            default:
                Objects.requireNonNull(c1Var);
                this.f8450b = c1Var;
                return;
        }
    }

    public final void run() {
        switch (this.f8449a) {
            case 0:
                C0343c1 c1Var = this.f8450b;
                c1Var.f8479f = c1Var.f8483k;
                return;
            default:
                this.f8450b.f8483k = null;
                return;
        }
    }
}
