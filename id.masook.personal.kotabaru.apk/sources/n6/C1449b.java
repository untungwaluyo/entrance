package n6;

import I6.y;
import S6.g;
import V7.a;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.u;
import p6.C1596h;
import q4.C1613b;

/* renamed from: n6.b  reason: case insensitive filesystem */
public final /* synthetic */ class C1449b implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20850a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1454g f20851b;

    public /* synthetic */ C1449b(C1454g gVar, int i6) {
        this.f20850a = i6;
        this.f20851b = gVar;
    }

    public final Object invoke() {
        switch (this.f20850a) {
            case 0:
                C1454g gVar = this.f20851b;
                C1613b bVar = new C1613b(gVar.f(), gVar.h0(), gVar.e());
                d a3 = u.a(g.class);
                String c9 = a3.c();
                if (c9 != null) {
                    return (g) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            case 1:
                C1454g gVar2 = this.f20851b;
                C1613b bVar2 = new C1613b(gVar2.f(), gVar2.h0(), gVar2.e());
                d a7 = u.a(y.class);
                String c10 = a7.c();
                if (c10 != null) {
                    return (y) bVar2.m(a7, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c10));
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            case 2:
                C1454g gVar3 = this.f20851b;
                C1613b bVar3 = new C1613b(gVar3.f(), gVar3.h0(), gVar3.e());
                d a9 = u.a(C1465r.class);
                String c11 = a9.c();
                if (c11 != null) {
                    return (C1465r) bVar3.m(a9, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c11));
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            default:
                C1454g gVar4 = this.f20851b;
                C1613b bVar4 = new C1613b(gVar4.f(), gVar4.h0(), gVar4.e());
                d a10 = u.a(C1596h.class);
                String c12 = a10.c();
                if (c12 != null) {
                    return (C1596h) bVar4.m(a10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c12));
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
    }
}
