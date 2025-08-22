package b3;

import android.os.Bundle;
import java.util.List;
import java.util.Objects;

/* renamed from: b3.v0  reason: case insensitive filesystem */
public final class C0396v0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8783a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f8784b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f8785c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f8786d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f8787e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f8788f;

    public C0396v0(C0402y0 y0Var, String str, String str2, String str3, long j) {
        this.f8784b = str;
        this.f8785c = str2;
        this.f8787e = str3;
        this.f8786d = j;
        Objects.requireNonNull(y0Var);
        this.f8788f = y0Var;
    }

    public final void run() {
        switch (this.f8783a) {
            case 0:
                String str = (String) this.f8785c;
                C0402y0 y0Var = (C0402y0) this.f8788f;
                String str2 = (String) this.f8784b;
                if (str2 == null) {
                    K1 k12 = y0Var.f8814g;
                    k12.c().m();
                    String str3 = k12.f8232G;
                    if (str3 == null || str3.equals(str)) {
                        k12.f8232G = str;
                        k12.f8231F = null;
                        return;
                    }
                    return;
                }
                Y0 y02 = new Y0(this.f8786d, (String) this.f8787e, str2);
                K1 k13 = y0Var.f8814g;
                k13.c().m();
                String str4 = k13.f8232G;
                if (str4 != null) {
                    str4.equals(str);
                }
                k13.f8232G = str;
                k13.f8231F = y02;
                return;
            case 1:
                Object obj = this.f8787e;
                ((R0) this.f8788f).x(this.f8786d, obj, (String) this.f8784b, (String) this.f8785c);
                return;
            default:
                C0343c1 c1Var = (C0343c1) this.f8788f;
                c1Var.getClass();
                Bundle bundle = (Bundle) this.f8784b;
                bundle.remove("screen_name");
                bundle.remove("screen_class");
                P1 p12 = ((C0389s0) c1Var.f2148b).f8740i;
                C0389s0.j(p12);
                c1Var.w((Y0) this.f8785c, (Y0) this.f8787e, this.f8786d, true, p12.u("screen_view", bundle, (List) null, false));
                return;
        }
    }

    public C0396v0(R0 r02, String str, String str2, Object obj, long j) {
        this.f8784b = str;
        this.f8785c = str2;
        this.f8787e = obj;
        this.f8786d = j;
        Objects.requireNonNull(r02);
        this.f8788f = r02;
    }

    public C0396v0(C0343c1 c1Var, Bundle bundle, Y0 y02, Y0 y03, long j) {
        this.f8784b = bundle;
        this.f8785c = y02;
        this.f8787e = y03;
        this.f8786d = j;
        Objects.requireNonNull(c1Var);
        this.f8788f = c1Var;
    }
}
