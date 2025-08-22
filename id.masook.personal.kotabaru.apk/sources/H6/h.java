package H6;

import V7.a;
import androidx.lifecycle.Z;
import id.masook.masookpersonal.ui.enrollUser.Enroll2DActivity;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import n6.C1465r;
import q4.C1613b;

public final /* synthetic */ class h implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2020a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Enroll2DActivity f2021b;

    public /* synthetic */ h(Enroll2DActivity enroll2DActivity, int i6) {
        this.f2020a = i6;
        this.f2021b = enroll2DActivity;
    }

    public final Object invoke() {
        Enroll2DActivity enroll2DActivity = this.f2021b;
        switch (this.f2020a) {
            case 0:
                int i6 = Enroll2DActivity.f17796L;
                Z z9 = enroll2DActivity.f17799D;
                if (z9 != null) {
                    C1613b bVar = new C1613b(enroll2DActivity.f(), z9, enroll2DActivity.e());
                    d a3 = u.a(m.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (m) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            default:
                int i9 = Enroll2DActivity.f17796L;
                Z z10 = enroll2DActivity.f17799D;
                if (z10 != null) {
                    C1613b bVar2 = new C1613b(enroll2DActivity.f(), z10, enroll2DActivity.e());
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
