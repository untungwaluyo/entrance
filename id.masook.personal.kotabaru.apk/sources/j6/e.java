package j6;

import I6.y;
import P6.l;
import V7.a;
import androidx.lifecycle.Z;
import id.masook.masookpersonal.ui.MainActivity;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import n6.C1465r;
import q4.C1613b;

public final /* synthetic */ class e implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19709a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MainActivity f19710b;

    public /* synthetic */ e(MainActivity mainActivity, int i6) {
        this.f19709a = i6;
        this.f19710b = mainActivity;
    }

    public final Object invoke() {
        MainActivity mainActivity = this.f19710b;
        switch (this.f19709a) {
            case 0:
                int i6 = MainActivity.f17631U;
                Z z9 = mainActivity.f17634D;
                if (z9 != null) {
                    C1613b bVar = new C1613b(mainActivity.f(), z9, mainActivity.e());
                    d a3 = u.a(C1465r.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (C1465r) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            case 1:
                int i9 = MainActivity.f17631U;
                Z z10 = mainActivity.f17634D;
                if (z10 != null) {
                    C1613b bVar2 = new C1613b(mainActivity.f(), z10, mainActivity.e());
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
                int i10 = MainActivity.f17631U;
                Z z11 = mainActivity.f17634D;
                if (z11 != null) {
                    C1613b bVar3 = new C1613b(mainActivity.f(), z11, mainActivity.e());
                    d a9 = u.a(y.class);
                    String c11 = a9.c();
                    if (c11 != null) {
                        return (y) bVar3.m(a9, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c11));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
        }
    }
}
