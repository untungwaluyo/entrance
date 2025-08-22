package N6;

import H0.H;
import H0.o0;
import W6.e;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import d0.C0829c;
import d0.g;
import g6.m0;
import g6.n0;
import id.masook.masookpersonal.data.remote.models.Aktivitas;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import org.joda.time.base.BaseDateTime;

public final class b extends H {

    /* renamed from: f  reason: collision with root package name */
    public static final A6.b f4290f = new A6.b(7);

    /* renamed from: e  reason: collision with root package name */
    public M5.b f4291e;

    public final void e(o0 o0Var, int i6) {
        Konfigurasi konfigurasi;
        a aVar = (a) o0Var;
        Aktivitas aktivitas = (Aktivitas) j(i6);
        n0 n0Var = (n0) aVar.f4289u;
        n0Var.f16658w = aktivitas;
        synchronized (n0Var) {
            n0Var.f16673y |= 1;
        }
        n0Var.o();
        n0Var.D();
        m0 m0Var = aVar.f4289u;
        String waktu = aktivitas.getWaktu();
        M5.b bVar = this.f4291e;
        String str = null;
        if (bVar != null) {
            User i9 = bVar.i();
            if (!(i9 == null || (konfigurasi = i9.getKonfigurasi()) == null)) {
                str = konfigurasi.getTimezone();
            }
            m0Var.G(new BaseDateTime((Object) e.d(waktu, str)).g("yyyy-MM-dd HH:mm:ss"));
            return;
        }
        k.m("sessionManager");
        throw null;
    }

    /* JADX WARNING: type inference failed for: r4v5, types: [H0.o0, N6.a] */
    public final o0 g(ViewGroup viewGroup, int i6) {
        k.f(viewGroup, "parent");
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        if (from != null) {
            g b9 = C0829c.b(from, R.layout.item_aktivitas, viewGroup, false);
            k.e(b9, "inflate(...)");
            m0 m0Var = (m0) b9;
            ? o0Var = new o0(m0Var.f15545i);
            o0Var.f4289u = m0Var;
            return o0Var;
        }
        k.m("layoutInflater");
        throw null;
    }
}
