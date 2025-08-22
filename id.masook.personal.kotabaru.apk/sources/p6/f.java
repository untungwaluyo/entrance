package P6;

import V7.a;
import androidx.lifecycle.Z;
import id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import p6.C1596h;
import q4.C1613b;

public final /* synthetic */ class f implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4604a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ScanAbsenUserActivity f4605b;

    public /* synthetic */ f(ScanAbsenUserActivity scanAbsenUserActivity, int i6) {
        this.f4604a = i6;
        this.f4605b = scanAbsenUserActivity;
    }

    public final Object invoke() {
        ScanAbsenUserActivity scanAbsenUserActivity = this.f4605b;
        switch (this.f4604a) {
            case 0:
                int i6 = ScanAbsenUserActivity.f17875Y;
                Z z9 = scanAbsenUserActivity.f17877C;
                if (z9 != null) {
                    C1613b bVar = new C1613b(scanAbsenUserActivity.f(), z9, scanAbsenUserActivity.e());
                    d a3 = u.a(l.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (l) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            default:
                int i9 = ScanAbsenUserActivity.f17875Y;
                Z z10 = scanAbsenUserActivity.f17877C;
                if (z10 != null) {
                    C1613b bVar2 = new C1613b(scanAbsenUserActivity.f(), z10, scanAbsenUserActivity.e());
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
