package j6;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import androidx.drawerlayout.widget.DrawerLayout;
import com.bumptech.glide.c;
import f8.C0964u;
import g6.C0997m;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import s0.C1690F;
import s0.C1693a;
import x5.C1843b;

public final class f extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ MainActivity f19711e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C1843b f19712f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(MainActivity mainActivity, C1843b bVar, d dVar) {
        super(2, dVar);
        this.f19711e = mainActivity;
        this.f19712f = bVar;
    }

    public final d d(d dVar, Object obj) {
        return new f(this.f19711e, this.f19712f, dVar);
    }

    public final Object g(Object obj) {
        MainActivity mainActivity = this.f19711e;
        c.p(obj);
        try {
            C1690F n5 = mainActivity.n();
            n5.getClass();
            C1693a aVar = new C1693a(n5);
            aVar.f22990b = 17432576;
            aVar.f22991c = 17432577;
            aVar.f22992d = 0;
            aVar.f22993e = 0;
            C1843b bVar = this.f19712f;
            aVar.e(R.id.fl_container, bVar, bVar.getClass().getSimpleName(), 2);
            aVar.d(true);
            C0997m mVar = mainActivity.f17633C;
            if (mVar != null) {
                ((DrawerLayout) mVar.f16646d).d(false);
                mainActivity.invalidateOptionsMenu();
                return r.f2055a;
            }
            k.m("binding");
            throw null;
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) obj2;
        r rVar = r.f2055a;
        ((f) d(dVar, (C0964u) obj)).g(rVar);
        return rVar;
    }
}
