package U6;

import N6.h;
import V7.a;
import androidx.lifecycle.Z;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import n6.C1465r;
import q4.C1613b;

public final /* synthetic */ class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5727a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f5728b;

    public /* synthetic */ d(g gVar, int i6) {
        this.f5727a = i6;
        this.f5728b = gVar;
    }

    public final Object invoke() {
        switch (this.f5727a) {
            case 0:
                g gVar = this.f5728b;
                Z z9 = gVar.f5740Y;
                if (z9 != null) {
                    C1613b bVar = new C1613b(gVar.f(), z9, gVar.e());
                    kotlin.jvm.internal.d a3 = u.a(o.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (o) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            case 1:
                g gVar2 = this.f5728b;
                Z z10 = gVar2.f5742p0;
                if (z10 != null) {
                    C1613b bVar2 = new C1613b(gVar2.f(), z10, gVar2.e());
                    kotlin.jvm.internal.d a7 = u.a(C1465r.class);
                    String c10 = a7.c();
                    if (c10 != null) {
                        return (C1465r) bVar2.m(a7, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c10));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactoryHome");
                throw null;
            default:
                g gVar3 = this.f5728b;
                Z z11 = gVar3.f5740Y;
                if (z11 != null) {
                    C1613b bVar3 = new C1613b(gVar3.f(), z11, gVar3.e());
                    kotlin.jvm.internal.d a9 = u.a(h.class);
                    String c11 = a9.c();
                    if (c11 != null) {
                        return (h) bVar3.m(a9, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c11));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
        }
    }
}
