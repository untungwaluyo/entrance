package u6;

import A6.b;
import H0.H;
import H0.o0;
import I6.l;
import M5.c;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import d0.C0829c;
import d0.g;
import g6.w0;
import id.masook.masookpersonal.data.remote.models.TipePresensi;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

/* renamed from: u6.b  reason: case insensitive filesystem */
public final class C1776b extends H {

    /* renamed from: h  reason: collision with root package name */
    public static final b f23485h = new b(13);

    /* renamed from: e  reason: collision with root package name */
    public LayoutInflater f23486e;

    /* renamed from: f  reason: collision with root package name */
    public M5.b f23487f;

    /* renamed from: g  reason: collision with root package name */
    public ConstraintLayout f23488g;

    public final void e(o0 o0Var, int i6) {
        String str;
        C1775a aVar = (C1775a) o0Var;
        TipePresensi tipePresensi = (TipePresensi) j(i6);
        w0 w0Var = aVar.f23484u;
        w0Var.x = tipePresensi;
        synchronized (w0Var) {
            w0Var.f16769y |= 1;
        }
        w0Var.o();
        w0Var.D();
        M5.b bVar = this.f23487f;
        String str2 = null;
        if (bVar != null) {
            N5.b c9 = bVar.c();
            if (c9 != null) {
                str = c9.b();
            } else {
                str = null;
            }
            if (str != null) {
                M5.b bVar2 = this.f23487f;
                if (bVar2 != null) {
                    N5.b c10 = bVar2.c();
                    if (c10 != null) {
                        str2 = c10.b();
                    }
                    if (k.a(str2, tipePresensi.getKey())) {
                        ConstraintLayout constraintLayout = aVar.f23484u.f16765t;
                        this.f23488g = constraintLayout;
                        if (constraintLayout != null) {
                            constraintLayout.setSelected(true);
                        }
                        tipePresensi.getKey();
                    }
                } else {
                    k.m("sessionManager");
                    throw null;
                }
            } else if (i6 == 0) {
                ConstraintLayout constraintLayout2 = aVar.f23484u.f16765t;
                this.f23488g = constraintLayout2;
                if (constraintLayout2 != null) {
                    constraintLayout2.setSelected(true);
                }
                tipePresensi.getKey();
            }
            aVar.f23484u.f16765t.setOnClickListener(new l(this, aVar, tipePresensi, 2));
            return;
        }
        k.m("sessionManager");
        throw null;
    }

    /* JADX WARNING: type inference failed for: r6v8, types: [u6.a, H0.o0] */
    public final o0 g(ViewGroup viewGroup, int i6) {
        k.f(viewGroup, "parent");
        viewGroup.getContext();
        this.f23486e = LayoutInflater.from(viewGroup.getContext());
        Context context = viewGroup.getContext();
        k.e(context, "getContext(...)");
        Context context2 = viewGroup.getContext();
        k.e(context2, "getContext(...)");
        this.f23487f = new M5.b(context, new c(context2));
        LayoutInflater layoutInflater = this.f23486e;
        if (layoutInflater != null) {
            int i9 = w0.f16764z;
            DataBinderMapperImpl dataBinderMapperImpl = C0829c.f15534a;
            w0 w0Var = (w0) g.z(layoutInflater, R.layout.item_pilihan_tipe_presensi, viewGroup, false, (Object) null);
            k.e(w0Var, "inflate(...)");
            w0Var.f16767v.getTextColors();
            ? o0Var = new o0(w0Var.f15545i);
            o0Var.f23484u = w0Var;
            return o0Var;
        }
        k.m("layoutInflater");
        throw null;
    }
}
