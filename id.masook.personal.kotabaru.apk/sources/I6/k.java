package I6;

import B6.a;
import L8.d;
import L8.j;
import M5.b;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.material.tabs.TabLayout;
import g6.V;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import l1.C1393f;
import s0.C1689E;
import x5.C1843b;

public final class k extends C1843b {

    /* renamed from: W  reason: collision with root package name */
    public b f2730W;

    /* renamed from: X  reason: collision with root package name */
    public V f2731X;

    /* renamed from: Y  reason: collision with root package name */
    public B f2732Y;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_history, viewGroup, false);
        int i6 = R.id.cltitleHeadRiwayat;
        if (((ConstraintLayout) C0540e2.n(inflate, R.id.cltitleHeadRiwayat)) != null) {
            i6 = R.id.ivFilter;
            ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.ivFilter);
            if (imageView != null) {
                i6 = R.id.layout_vp;
                if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.layout_vp)) != null) {
                    i6 = R.id.tab_layout;
                    TabLayout tabLayout = (TabLayout) C0540e2.n(inflate, R.id.tab_layout);
                    if (tabLayout != null) {
                        i6 = R.id.titleHeadCuti;
                        if (((TextView) C0540e2.n(inflate, R.id.titleHeadCuti)) != null) {
                            i6 = R.id.vp_riwayat;
                            ViewPager viewPager = (ViewPager) C0540e2.n(inflate, R.id.vp_riwayat);
                            if (viewPager != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                this.f2731X = new V(constraintLayout, imageView, tabLayout, viewPager);
                                kotlin.jvm.internal.k.e(constraintLayout, "getRoot(...)");
                                return constraintLayout;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final void E() {
        this.f23074E = true;
        this.f2731X = null;
    }

    public final void K() {
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                Z().t(C1393f.m(P()));
                d.b().i(this);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void L() {
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                Z().t(C1393f.m(P()));
                d.b().k(this);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void M(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                Z().t(C1393f.m(P()));
                a0();
                V v9 = this.f2731X;
                kotlin.jvm.internal.k.c(v9);
                ((ImageView) v9.f16482b).setOnClickListener(new a(this, 5));
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final b Z() {
        b bVar = this.f2730W;
        if (bVar != null) {
            return bVar;
        }
        kotlin.jvm.internal.k.m("sessionManager");
        throw null;
    }

    public final void a0() {
        Konfigurasi konfigurasi;
        C1689E m4 = m();
        kotlin.jvm.internal.k.e(m4, "getChildFragmentManager(...)");
        this.f2732Y = new B(m4);
        User i6 = Z().i();
        if (i6 == null || (konfigurasi = i6.getKonfigurasi()) == null || !konfigurasi.isActivity()) {
            B b9 = this.f2732Y;
            if (b9 != null) {
                r rVar = new r();
                Bundle bundle = new Bundle();
                bundle.putString("isAktivitas", "0");
                bundle.putString("jenisTab", "historyPresensi");
                rVar.V(bundle);
                b9.e(rVar, "Riwayat Presensi");
            } else {
                kotlin.jvm.internal.k.m("viewPagerAdapter");
                throw null;
            }
        } else {
            B b10 = this.f2732Y;
            if (b10 != null) {
                r rVar2 = new r();
                Bundle bundle2 = new Bundle();
                bundle2.putString("isAktivitas", "1");
                bundle2.putString("jenisTab", "historyPresensi");
                rVar2.V(bundle2);
                b10.e(rVar2, "Riwayat Presensi");
            } else {
                kotlin.jvm.internal.k.m("viewPagerAdapter");
                throw null;
            }
        }
        B b11 = this.f2732Y;
        if (b11 != null) {
            r rVar3 = new r();
            Bundle bundle3 = new Bundle();
            bundle3.putString("isAktivitas", "0");
            bundle3.putString("jenisTab", "historyPresensiDitolak");
            rVar3.V(bundle3);
            b11.e(rVar3, "Presensi Ditolak");
            V v9 = this.f2731X;
            kotlin.jvm.internal.k.c(v9);
            B b12 = this.f2732Y;
            if (b12 != null) {
                ((ViewPager) v9.f16484d).setAdapter(b12);
                V v10 = this.f2731X;
                kotlin.jvm.internal.k.c(v10);
                V v11 = this.f2731X;
                kotlin.jvm.internal.k.c(v11);
                ((TabLayout) v10.f16483c).setupWithViewPager((ViewPager) v11.f16484d);
                V v12 = this.f2731X;
                kotlin.jvm.internal.k.c(v12);
                j jVar = new j(this, 0);
                ArrayList arrayList = ((TabLayout) v12.f16483c).f14149K;
                if (!arrayList.contains(jVar)) {
                    arrayList.add(jVar);
                    return;
                }
                return;
            }
            kotlin.jvm.internal.k.m("viewPagerAdapter");
            throw null;
        }
        kotlin.jvm.internal.k.m("viewPagerAdapter");
        throw null;
    }

    @j
    public final void onInternetEvent(Y6.a aVar) {
        try {
            if (C1393f.v(P())) {
                Z().t(C1393f.m(P()));
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
