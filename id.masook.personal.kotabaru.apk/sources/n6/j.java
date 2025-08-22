package N6;

import I6.y;
import V7.a;
import androidx.lifecycle.Z;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import q4.C1613b;

public final /* synthetic */ class j implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4332a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m f4333b;

    public /* synthetic */ j(m mVar, int i6) {
        this.f4332a = i6;
        this.f4333b = mVar;
    }

    public final Object invoke() {
        switch (this.f4332a) {
            case 0:
                m mVar = this.f4333b;
                Z z9 = mVar.f4342Z;
                if (z9 != null) {
                    C1613b bVar = new C1613b(mVar.f(), z9, mVar.e());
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
                m mVar2 = this.f4333b;
                Z z10 = mVar2.f4342Z;
                if (z10 != null) {
                    C1613b bVar2 = new C1613b(mVar2.f(), z10, mVar2.e());
                    d a7 = u.a(y.class);
                    String c10 = a7.c();
                    if (c10 != null) {
                        return (y) bVar2.m(a7, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c10));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
        }
    }
}
