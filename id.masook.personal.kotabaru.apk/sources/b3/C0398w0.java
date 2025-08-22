package b3;

import java.util.Objects;
import java.util.concurrent.Callable;

/* renamed from: b3.w0  reason: case insensitive filesystem */
public final class C0398w0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8798a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f8799b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f8800c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f8801d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0402y0 f8802e;

    public C0398w0(C0402y0 y0Var, String str, String str2, String str3, int i6) {
        this.f8798a = i6;
        switch (i6) {
            case 1:
                this.f8799b = str;
                this.f8800c = str2;
                this.f8801d = str3;
                Objects.requireNonNull(y0Var);
                this.f8802e = y0Var;
                return;
            case 2:
                this.f8799b = str;
                this.f8800c = str2;
                this.f8801d = str3;
                Objects.requireNonNull(y0Var);
                this.f8802e = y0Var;
                return;
            case 3:
                this.f8799b = str;
                this.f8800c = str2;
                this.f8801d = str3;
                Objects.requireNonNull(y0Var);
                this.f8802e = y0Var;
                return;
            default:
                this.f8799b = str;
                this.f8800c = str2;
                this.f8801d = str3;
                Objects.requireNonNull(y0Var);
                this.f8802e = y0Var;
                return;
        }
    }

    public final Object call() {
        switch (this.f8798a) {
            case 0:
                C0402y0 y0Var = this.f8802e;
                y0Var.f8814g.A();
                C0377o oVar = y0Var.f8814g.f8238c;
                K1.S(oVar);
                return oVar.k0(this.f8799b, this.f8800c, this.f8801d);
            case 1:
                C0402y0 y0Var2 = this.f8802e;
                y0Var2.f8814g.A();
                C0377o oVar2 = y0Var2.f8814g.f8238c;
                K1.S(oVar2);
                return oVar2.k0(this.f8799b, this.f8800c, this.f8801d);
            case 2:
                C0402y0 y0Var3 = this.f8802e;
                y0Var3.f8814g.A();
                C0377o oVar3 = y0Var3.f8814g.f8238c;
                K1.S(oVar3);
                return oVar3.o0(this.f8799b, this.f8800c, this.f8801d);
            default:
                C0402y0 y0Var4 = this.f8802e;
                y0Var4.f8814g.A();
                C0377o oVar4 = y0Var4.f8814g.f8238c;
                K1.S(oVar4);
                return oVar4.o0(this.f8799b, this.f8800c, this.f8801d);
        }
    }
}
