package S6;

import A6.b;
import H0.H;
import H0.o0;
import O3.f;
import W6.e;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import d0.C0829c;
import d0.g;
import g6.x0;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.PresensiDitolak;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import org.joda.time.base.BaseDateTime;

public final class d extends H {

    /* renamed from: h  reason: collision with root package name */
    public static final b f5359h = new b(8);

    /* renamed from: e  reason: collision with root package name */
    public M5.b f5360e;

    /* renamed from: f  reason: collision with root package name */
    public LayoutInflater f5361f;

    /* renamed from: g  reason: collision with root package name */
    public f f5362g;

    public final void e(o0 o0Var, int i6) {
        String str;
        Konfigurasi konfigurasi;
        c cVar = (c) o0Var;
        PresensiDitolak presensiDitolak = (PresensiDitolak) j(i6);
        x0 x0Var = cVar.f5358u;
        x0Var.f16782v = presensiDitolak;
        synchronized (x0Var) {
            x0Var.f16779B |= 4;
        }
        x0Var.o();
        x0Var.D();
        x0 x0Var2 = cVar.f5358u;
        String waktuScan = presensiDitolak.getWaktuScan();
        M5.b bVar = this.f5360e;
        if (bVar != null) {
            User i9 = bVar.i();
            if (i9 == null || (konfigurasi = i9.getKonfigurasi()) == null) {
                str = null;
            } else {
                str = konfigurasi.getTimezone();
            }
            x0Var2.H(new BaseDateTime((Object) e.d(waktuScan, str)).g("yyyy-MM-dd HH:mm:ss"));
            x0 x0Var3 = cVar.f5358u;
            f fVar = this.f5362g;
            if (fVar != null) {
                x0Var3.G(fVar);
            } else {
                k.m("clickHandlers");
                throw null;
            }
        } else {
            k.m("sessionManager");
            throw null;
        }
    }

    /* JADX WARNING: type inference failed for: r4v7, types: [H0.o0, S6.c] */
    public final o0 g(ViewGroup viewGroup, int i6) {
        k.f(viewGroup, "parent");
        this.f5361f = LayoutInflater.from(viewGroup.getContext());
        Context context = viewGroup.getContext();
        k.e(context, "getContext(...)");
        this.f5362g = new f(context, false);
        LayoutInflater layoutInflater = this.f5361f;
        if (layoutInflater != null) {
            g b9 = C0829c.b(layoutInflater, R.layout.item_presensi_ditolak, viewGroup, false);
            k.e(b9, "inflate(...)");
            x0 x0Var = (x0) b9;
            ? o0Var = new o0(x0Var.f15545i);
            o0Var.f5358u = x0Var;
            return o0Var;
        }
        k.m("layoutInflater");
        throw null;
    }

    public final void k(List list) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        super.k(arrayList);
    }
}
