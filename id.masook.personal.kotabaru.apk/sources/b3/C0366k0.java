package b3;

import V2.n;
import com.google.android.gms.internal.measurement.C0619u2;
import com.google.android.gms.internal.measurement.L1;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* renamed from: b3.k0  reason: case insensitive filesystem */
public final /* synthetic */ class C0366k0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8625a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0369l0 f8626b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f8627c;

    public /* synthetic */ C0366k0(C0369l0 l0Var, String str, int i6) {
        this.f8625a = i6;
        this.f8626b = l0Var;
        this.f8627c = str;
    }

    public final Object call() {
        switch (this.f8625a) {
            case 0:
                return new L1(new C0366k0(this.f8626b, this.f8627c, 1));
            case 1:
                C0369l0 l0Var = this.f8626b;
                C0377o oVar = l0Var.f8030c.f8238c;
                K1.S(oVar);
                String str = this.f8627c;
                C0345d0 q02 = oVar.q0(str);
                HashMap hashMap = new HashMap();
                hashMap.put("platform", "android");
                hashMap.put("package_name", str);
                ((C0389s0) l0Var.f2148b).f8735d.r();
                hashMap.put("gmp_version", 130000L);
                if (q02 != null) {
                    String N9 = q02.N();
                    if (N9 != null) {
                        hashMap.put("app_version", N9);
                    }
                    hashMap.put("app_version_int", Long.valueOf(q02.P()));
                    hashMap.put("dynamite_version", Long.valueOf(q02.b()));
                }
                return hashMap;
            default:
                n nVar = new n(this.f8626b, this.f8627c);
                C0619u2 u2Var = new C0619u2("internal.remoteConfig", 0);
                u2Var.f13547b.put("getValue", new L1(u2Var, nVar));
                return u2Var;
        }
    }
}
