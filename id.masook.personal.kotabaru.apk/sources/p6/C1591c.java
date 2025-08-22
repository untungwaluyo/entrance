package p6;

import A6.f;
import A6.i;
import B6.a;
import H7.j;
import L8.d;
import M5.b;
import S4.n;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Z;
import d0.C0829c;
import g6.Q;
import g6.S;
import h6.C1058m;
import id.masook.masookpersonal.data.remote.models.Kuesioner;
import id.masook.masookpersonal.data.remote.models.KuesionerItems;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.k;
import l1.C1393f;
import n3.e;
import y1.C1868e;

/* renamed from: p6.c  reason: case insensitive filesystem */
public final class C1591c extends C1058m {

    /* renamed from: B0  reason: collision with root package name */
    public b f22207B0;

    /* renamed from: C0  reason: collision with root package name */
    public Q f22208C0;

    /* renamed from: D0  reason: collision with root package name */
    public Z f22209D0;

    /* renamed from: E0  reason: collision with root package name */
    public final j f22210E0 = new j(new f(this, 21));

    /* renamed from: F0  reason: collision with root package name */
    public final HashMap f22211F0 = new HashMap();

    public final void B(Bundle bundle) {
        super.B(bundle);
        c0(R.style.RoundedBottomSheetDialogTheme);
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Object, android.content.DialogInterface$OnShowListener] */
    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        k.f(layoutInflater, "inflater");
        int i6 = Q.f16462z;
        Q q5 = (Q) C0829c.b(layoutInflater, R.layout.fragment_dialog_kuesioner, viewGroup, false);
        k.e(q5, "inflate(...)");
        new e(R(), R.style.RoundedBottomSheetDialogTheme).setOnShowListener(new Object());
        this.f22208C0 = q5;
        View view = g0().f15545i;
        k.e(view, "getRoot(...)");
        return view;
    }

    public final void E() {
        h0().f22227e.j(s());
        h0().f22226d.j(s());
        h0().f22228f.j(s());
        super.E();
    }

    public final void K() {
        super.K();
        d.b().i(this);
    }

    public final void L() {
        d.b().k(this);
        super.L();
    }

    public final void M(View view, Bundle bundle) {
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                i0().t(C1393f.m(P()));
                j0();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final Q g0() {
        Q q5 = this.f22208C0;
        if (q5 != null) {
            return q5;
        }
        k.m("binding");
        throw null;
    }

    public final C1596h h0() {
        return (C1596h) this.f22210E0.getValue();
    }

    public final b i0() {
        b bVar = this.f22207B0;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void j0() {
        Kuesioner kuesioner;
        Q g0 = g0();
        User i6 = i0().i();
        if (i6 != null) {
            kuesioner = i6.getKuesioner();
        } else {
            kuesioner = null;
        }
        S s3 = (S) g0;
        s3.f16467y = kuesioner;
        synchronized (s3) {
            s3.f16469A |= 1;
        }
        s3.o();
        s3.D();
        h0().f22227e.d(s(), new i(new C1589a(this, 0), 26));
        h0().f22226d.d(s(), new i(new C1589a(this, 1), 26));
        h0().f22228f.d(s(), new i(new C1589a(this, 2), 26));
        g0().f16463t.setOnClickListener(new a(this, 24));
    }

    @L8.j
    public final void pilihanJawabanDipilihEventHandler(C1597i iVar) {
        Kuesioner kuesioner;
        List<KuesionerItems> items;
        k.f(iVar, "event");
        HashMap hashMap = this.f22211F0;
        Integer nomor = iVar.f22232a.getNomor();
        hashMap.put("jawabans[" + nomor + "]", String.valueOf(iVar.f22233b.getLabel()));
        C1868e eVar = U8.a.f5785a;
        new n().f(hashMap);
        boolean z9 = false;
        eVar.getClass();
        C1868e.g(new Object[0]);
        Q g0 = g0();
        User i6 = i0().i();
        if (!(i6 == null || (kuesioner = i6.getKuesioner()) == null || (items = kuesioner.getItems()) == null || hashMap.size() != items.size())) {
            z9 = true;
        }
        g0.f16463t.setEnabled(z9);
    }
}
