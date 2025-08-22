package K6;

import androidx.lifecycle.Z;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import n6.C1465r;
import q4.C1613b;

public final /* synthetic */ class a implements V7.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3580a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f3581b;

    public /* synthetic */ a(f fVar, int i6) {
        this.f3580a = i6;
        this.f3581b = fVar;
    }

    public final Object invoke() {
        switch (this.f3580a) {
            case 0:
                f fVar = this.f3581b;
                Z z9 = fVar.f3593E0;
                if (z9 != null) {
                    C1613b bVar = new C1613b(fVar.f(), z9, fVar.e());
                    d a3 = u.a(h.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (h) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            default:
                f fVar2 = this.f3581b;
                Z z10 = fVar2.f3593E0;
                if (z10 != null) {
                    C1613b bVar2 = new C1613b(fVar2.f(), z10, fVar2.e());
                    d a7 = u.a(C1465r.class);
                    String c10 = a7.c();
                    if (c10 != null) {
                        return (C1465r) bVar2.m(a7, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c10));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
        }
    }
}
