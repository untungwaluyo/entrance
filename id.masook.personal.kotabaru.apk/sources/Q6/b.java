package Q6;

import V7.a;
import androidx.lifecycle.Z;
import id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import n6.C1465r;
import p6.C1596h;
import q4.C1613b;

public final /* synthetic */ class b implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4869a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ManualAbsensiActivity f4870b;

    public /* synthetic */ b(ManualAbsensiActivity manualAbsensiActivity, int i6) {
        this.f4869a = i6;
        this.f4870b = manualAbsensiActivity;
    }

    public final Object invoke() {
        ManualAbsensiActivity manualAbsensiActivity = this.f4870b;
        switch (this.f4869a) {
            case 0:
                int i6 = ManualAbsensiActivity.f17898U;
                Z z9 = manualAbsensiActivity.f17901D;
                if (z9 != null) {
                    C1613b bVar = new C1613b(manualAbsensiActivity.f(), z9, manualAbsensiActivity.e());
                    d a3 = u.a(C1596h.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (C1596h) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            case 1:
                int i9 = ManualAbsensiActivity.f17898U;
                Z z10 = manualAbsensiActivity.f17901D;
                if (z10 != null) {
                    C1613b bVar2 = new C1613b(manualAbsensiActivity.f(), z10, manualAbsensiActivity.e());
                    d a7 = u.a(e.class);
                    String c10 = a7.c();
                    if (c10 != null) {
                        return (e) bVar2.m(a7, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c10));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            default:
                int i10 = ManualAbsensiActivity.f17898U;
                Z z11 = manualAbsensiActivity.f17901D;
                if (z11 != null) {
                    C1613b bVar3 = new C1613b(manualAbsensiActivity.f(), z11, manualAbsensiActivity.e());
                    d a9 = u.a(C1465r.class);
                    String c11 = a9.c();
                    if (c11 != null) {
                        return (C1465r) bVar3.m(a9, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c11));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
        }
    }
}
