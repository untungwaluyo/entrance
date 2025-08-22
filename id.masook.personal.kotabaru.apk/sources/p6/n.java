package P6;

import V7.a;
import androidx.lifecycle.Z;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import n6.C1465r;
import p6.C1596h;
import q4.C1613b;

public final /* synthetic */ class n implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4633a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o f4634b;

    public /* synthetic */ n(o oVar, int i6) {
        this.f4633a = i6;
        this.f4634b = oVar;
    }

    public final Object invoke() {
        switch (this.f4633a) {
            case 0:
                o oVar = this.f4634b;
                Z z9 = oVar.f4637D0;
                if (z9 != null) {
                    C1613b bVar = new C1613b(oVar.f(), z9, oVar.e());
                    d a3 = u.a(C1465r.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (C1465r) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            default:
                o oVar2 = this.f4634b;
                Z z10 = oVar2.f4637D0;
                if (z10 != null) {
                    C1613b bVar2 = new C1613b(oVar2.f(), z10, oVar2.e());
                    d a7 = u.a(C1596h.class);
                    String c10 = a7.c();
                    if (c10 != null) {
                        return (C1596h) bVar2.m(a7, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c10));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
        }
    }
}
