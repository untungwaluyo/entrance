package O6;

import P6.l;
import androidx.lifecycle.Z;
import id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import p6.C1596h;
import q4.C1613b;

public final /* synthetic */ class a implements V7.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4513a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Presensi2DActivity f4514b;

    public /* synthetic */ a(Presensi2DActivity presensi2DActivity, int i6) {
        this.f4513a = i6;
        this.f4514b = presensi2DActivity;
    }

    public final Object invoke() {
        Presensi2DActivity presensi2DActivity = this.f4514b;
        switch (this.f4513a) {
            case 0:
                int i6 = Presensi2DActivity.f17850p0;
                Z z9 = presensi2DActivity.f17853D;
                if (z9 != null) {
                    C1613b bVar = new C1613b(presensi2DActivity.f(), z9, presensi2DActivity.e());
                    d a3 = u.a(e.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (e) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            case 1:
                int i9 = Presensi2DActivity.f17850p0;
                Z z10 = presensi2DActivity.f17853D;
                if (z10 != null) {
                    C1613b bVar2 = new C1613b(presensi2DActivity.f(), z10, presensi2DActivity.e());
                    d a7 = u.a(l.class);
                    String c10 = a7.c();
                    if (c10 != null) {
                        return (l) bVar2.m(a7, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c10));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            default:
                int i10 = Presensi2DActivity.f17850p0;
                Z z11 = presensi2DActivity.f17853D;
                if (z11 != null) {
                    C1613b bVar3 = new C1613b(presensi2DActivity.f(), z11, presensi2DActivity.e());
                    d a9 = u.a(C1596h.class);
                    String c11 = a9.c();
                    if (c11 != null) {
                        return (C1596h) bVar3.m(a9, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c11));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
        }
    }
}
