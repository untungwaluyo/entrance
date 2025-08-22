package b3;

import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.Callable;

/* renamed from: b3.x0  reason: case insensitive filesystem */
public final class C0400x0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8804a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ R1 f8805b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Bundle f8806c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0402y0 f8807d;

    public C0400x0(C0402y0 y0Var, R1 r12, Bundle bundle, int i6) {
        this.f8804a = i6;
        switch (i6) {
            case 1:
                this.f8805b = r12;
                this.f8806c = bundle;
                Objects.requireNonNull(y0Var);
                this.f8807d = y0Var;
                return;
            default:
                this.f8805b = r12;
                this.f8806c = bundle;
                Objects.requireNonNull(y0Var);
                this.f8807d = y0Var;
                return;
        }
    }

    public final /* synthetic */ Object call() {
        switch (this.f8804a) {
            case 0:
                C0402y0 y0Var = this.f8807d;
                y0Var.f8814g.A();
                R1 r12 = this.f8805b;
                return y0Var.f8814g.b0(this.f8806c, r12);
            default:
                C0402y0 y0Var2 = this.f8807d;
                y0Var2.f8814g.A();
                R1 r13 = this.f8805b;
                return y0Var2.f8814g.b0(this.f8806c, r13);
        }
    }
}
