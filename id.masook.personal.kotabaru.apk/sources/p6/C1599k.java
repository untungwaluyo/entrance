package p6;

import A6.b;
import H0.H;
import H0.o0;
import I6.l;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import d0.C0829c;
import d0.g;
import g6.u0;
import g6.v0;
import id.masook.masookpersonal.data.remote.models.KuesionerItems;
import id.masook.masookpersonal.data.remote.models.PilihanJawaban;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

/* renamed from: p6.k  reason: case insensitive filesystem */
public final class C1599k extends H {

    /* renamed from: h  reason: collision with root package name */
    public static final b f22235h = new b(12);

    /* renamed from: e  reason: collision with root package name */
    public KuesionerItems f22236e;

    /* renamed from: f  reason: collision with root package name */
    public Context f22237f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f22238g;

    public final void e(o0 o0Var, int i6) {
        C1598j jVar = (C1598j) o0Var;
        PilihanJawaban pilihanJawaban = (PilihanJawaban) j(i6);
        v0 v0Var = (v0) jVar.f22234u;
        v0Var.f16751w = pilihanJawaban;
        synchronized (v0Var) {
            v0Var.x |= 1;
        }
        v0Var.o();
        v0Var.D();
        jVar.f22234u.f16749u.setOnClickListener(new l(this, jVar, pilihanJawaban, 1));
    }

    /* JADX WARNING: type inference failed for: r4v6, types: [p6.j, H0.o0] */
    public final o0 g(ViewGroup viewGroup, int i6) {
        k.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        k.f(context, "<set-?>");
        this.f22237f = context;
        g b9 = C0829c.b(LayoutInflater.from(viewGroup.getContext()), R.layout.item_pilihan_kuesioner, viewGroup, false);
        k.e(b9, "inflate(...)");
        u0 u0Var = (u0) b9;
        ? o0Var = new o0(u0Var.f15545i);
        o0Var.f22234u = u0Var;
        return o0Var;
    }
}
