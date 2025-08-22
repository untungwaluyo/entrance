package I6;

import S6.g;
import V7.a;
import androidx.lifecycle.Z;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import q4.C1613b;

public final /* synthetic */ class o implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2740a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f2741b;

    public /* synthetic */ o(r rVar, int i6) {
        this.f2740a = i6;
        this.f2741b = rVar;
    }

    public final Object invoke() {
        switch (this.f2740a) {
            case 0:
                r rVar = this.f2741b;
                Z z9 = rVar.f2748Y;
                if (z9 != null) {
                    C1613b bVar = new C1613b(rVar.f(), z9, rVar.e());
                    d a3 = u.a(y.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (y) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            default:
                r rVar2 = this.f2741b;
                Z z10 = rVar2.f2748Y;
                if (z10 != null) {
                    C1613b bVar2 = new C1613b(rVar2.f(), z10, rVar2.e());
                    d a7 = u.a(g.class);
                    String c10 = a7.c();
                    if (c10 != null) {
                        return (g) bVar2.m(a7, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c10));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
        }
    }
}
