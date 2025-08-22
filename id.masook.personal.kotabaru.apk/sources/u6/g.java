package U6;

import A6.i;
import H6.e;
import H7.j;
import I7.s;
import L8.d;
import M5.b;
import M6.h;
import N6.c;
import N6.o;
import Y6.a;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Q;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.C0540e2;
import d8.l;
import f8.C0965v;
import f8.C0966w;
import g6.C0981a;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import kotlin.jvm.internal.k;
import l1.C1393f;
import n6.C1465r;
import x5.C1843b;

public final class g extends C1843b {

    /* renamed from: A0  reason: collision with root package name */
    public final Handler f5733A0;

    /* renamed from: B0  reason: collision with root package name */
    public boolean f5734B0;

    /* renamed from: C0  reason: collision with root package name */
    public boolean f5735C0;

    /* renamed from: D0  reason: collision with root package name */
    public int f5736D0;

    /* renamed from: E0  reason: collision with root package name */
    public Dialog f5737E0;

    /* renamed from: W  reason: collision with root package name */
    public b f5738W;

    /* renamed from: X  reason: collision with root package name */
    public C0981a f5739X;

    /* renamed from: Y  reason: collision with root package name */
    public Z f5740Y;

    /* renamed from: Z  reason: collision with root package name */
    public final j f5741Z = new j(new d(this, 0));

    /* renamed from: p0  reason: collision with root package name */
    public Z f5742p0;

    /* renamed from: q0  reason: collision with root package name */
    public final j f5743q0 = new j(new d(this, 1));

    /* renamed from: r0  reason: collision with root package name */
    public final j f5744r0 = new j(new d(this, 2));

    /* renamed from: s0  reason: collision with root package name */
    public c f5745s0;

    /* renamed from: t0  reason: collision with root package name */
    public List f5746t0;

    /* renamed from: u0  reason: collision with root package name */
    public List f5747u0;
    public List v0;

    /* renamed from: w0  reason: collision with root package name */
    public c f5748w0;

    /* renamed from: x0  reason: collision with root package name */
    public List f5749x0;

    /* renamed from: y0  reason: collision with root package name */
    public boolean f5750y0;
    public Timer z0;

    public g() {
        s sVar = s.f2836a;
        this.f5746t0 = sVar;
        this.v0 = new ArrayList();
        this.f5749x0 = sVar;
        this.f5733A0 = new Handler(Looper.getMainLooper());
    }

    /* JADX WARNING: type inference failed for: r12v20, types: [java.lang.Object, g6.a] */
    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_upload, viewGroup, false);
        int i6 = R.id.btnUpload;
        TextView textView = (TextView) C0540e2.n(inflate, R.id.btnUpload);
        if (textView != null) {
            i6 = R.id.btnUploadWrapper;
            ConstraintLayout constraintLayout = (ConstraintLayout) C0540e2.n(inflate, R.id.btnUploadWrapper);
            if (constraintLayout != null) {
                i6 = R.id.clInfoUnggahPresensi;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) C0540e2.n(inflate, R.id.clInfoUnggahPresensi);
                if (constraintLayout2 != null) {
                    i6 = R.id.cltitleHeadUpload;
                    if (((ConstraintLayout) C0540e2.n(inflate, R.id.cltitleHeadUpload)) != null) {
                        i6 = R.id.icUpload;
                        ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.icUpload);
                        if (imageView != null) {
                            i6 = R.id.imgAlert;
                            if (((ImageView) C0540e2.n(inflate, R.id.imgAlert)) != null) {
                                i6 = R.id.imgAlertInfoUpload;
                                ImageView imageView2 = (ImageView) C0540e2.n(inflate, R.id.imgAlertInfoUpload);
                                if (imageView2 != null) {
                                    i6 = R.id.imgBgnotData;
                                    if (((ImageView) C0540e2.n(inflate, R.id.imgBgnotData)) != null) {
                                        i6 = R.id.llcNotData;
                                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) C0540e2.n(inflate, R.id.llcNotData);
                                        if (linearLayoutCompat != null) {
                                            i6 = R.id.progressBarUploadManual;
                                            ProgressBar progressBar = (ProgressBar) C0540e2.n(inflate, R.id.progressBarUploadManual);
                                            if (progressBar != null) {
                                                i6 = R.id.rvlistPresensiManual;
                                                RecyclerView recyclerView = (RecyclerView) C0540e2.n(inflate, R.id.rvlistPresensiManual);
                                                if (recyclerView != null) {
                                                    i6 = R.id.rvlistPresensiNonBiometrik;
                                                    RecyclerView recyclerView2 = (RecyclerView) C0540e2.n(inflate, R.id.rvlistPresensiNonBiometrik);
                                                    if (recyclerView2 != null) {
                                                        i6 = R.id.titleHeadCuti;
                                                        if (((TextView) C0540e2.n(inflate, R.id.titleHeadCuti)) != null) {
                                                            i6 = R.id.tvDescNoData;
                                                            if (((TextView) C0540e2.n(inflate, R.id.tvDescNoData)) != null) {
                                                                i6 = R.id.tvInfoUnggapPresensi;
                                                                if (((TextView) C0540e2.n(inflate, R.id.tvInfoUnggapPresensi)) != null) {
                                                                    i6 = R.id.tvtitleNoData;
                                                                    if (((TextView) C0540e2.n(inflate, R.id.tvtitleNoData)) != null) {
                                                                        i6 = R.id.tvtitlePresensi;
                                                                        TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvtitlePresensi);
                                                                        if (textView2 != null) {
                                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) inflate;
                                                                            ? obj = new Object();
                                                                            obj.f16513a = textView;
                                                                            obj.f16514b = constraintLayout;
                                                                            obj.f16519g = constraintLayout2;
                                                                            obj.f16517e = imageView;
                                                                            obj.f16518f = imageView2;
                                                                            obj.f16520h = linearLayoutCompat;
                                                                            obj.f16521i = progressBar;
                                                                            obj.j = recyclerView;
                                                                            obj.f16516d = recyclerView2;
                                                                            obj.f16515c = textView2;
                                                                            this.f5739X = obj;
                                                                            k.e(constraintLayout3, "getRoot(...)");
                                                                            return constraintLayout3;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final void D() {
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                Z().t(C1393f.m(P()));
                Timer timer = this.z0;
                if (timer != null) {
                    timer.cancel();
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void E() {
        j jVar = this.f5743q0;
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                Z().t(C1393f.m(P()));
                Timer timer = this.z0;
                if (timer != null) {
                    timer.cancel();
                }
                a0().f5778g.j(s());
                a0().f5780i.j(s());
                a0().j.j(s());
                a0().f5781k.j(s());
                a0().f5782l.j(s());
                a0().f5783m.j(s());
                a0().f5784n.j(s());
                a0().f5779h.j(s());
                ((C1465r) jVar.getValue()).f20935p.j(s());
                ((C1465r) jVar.getValue()).j.j(s());
                ((C1465r) jVar.getValue()).f20930k.j(s());
                ((C1465r) jVar.getValue()).f20931l.j(s());
                b0().f4322i.j(s());
                b0().f4320g.j(s());
                this.f5739X = null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void H() {
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                Z().t(C1393f.m(P()));
                Timer timer = this.z0;
                if (timer != null) {
                    timer.cancel();
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void I() {
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                Z().t(C1393f.m(P()));
                try {
                    if (C1393f.v(P())) {
                        Z().t(C1393f.m(P()));
                        h hVar = new h(this, 3);
                        Timer timer = new Timer(false);
                        this.z0 = timer;
                        timer.schedule(hVar, 5000, 5000);
                    }
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
                a0().e();
                b0().e();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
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
        User i6;
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                Z().t(C1393f.m(P()));
                this.f5750y0 = P().getIntent().getBooleanExtra("internetAvailability", false);
                if (!l.D("kotabaruProduction", "simpatika", true) || (i6 = Z().i()) == null || i6.getPresensiBiometrik()) {
                    e0();
                } else {
                    d0();
                }
                c0();
                C0981a aVar = this.f5739X;
                k.c(aVar);
                ((ConstraintLayout) aVar.f16514b).setOnClickListener(new e(this, 1));
                C0981a aVar2 = this.f5739X;
                k.c(aVar2);
                ((ImageView) aVar2.f16518f).setOnClickListener(new e(this, 2));
                a0().f5782l.d(s(), new i(new f(this, 3), 15));
                a0().f5780i.d(s(), new i(new f(this, 4), 15));
                a0().j.d(s(), new e(this, 2));
                a0().f5783m.d(s(), new i(new f(this, 5), 15));
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final b Z() {
        b bVar = this.f5738W;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final o a0() {
        return (o) this.f5741Z.getValue();
    }

    public final N6.h b0() {
        return (N6.h) this.f5744r0.getValue();
    }

    public final void c0() {
        Dialog dialog = new Dialog(R());
        this.f5737E0 = dialog;
        dialog.requestWindowFeature(1);
        Dialog dialog2 = this.f5737E0;
        if (dialog2 != null) {
            dialog2.setCancelable(true);
            Dialog dialog3 = this.f5737E0;
            if (dialog3 != null) {
                dialog3.setContentView(R.layout.dialog_info_unggah_presensi);
                Dialog dialog4 = this.f5737E0;
                if (dialog4 != null) {
                    Window window = dialog4.getWindow();
                    if (window != null) {
                        window.setBackgroundDrawable(new ColorDrawable(0));
                        return;
                    }
                    return;
                }
                k.m("dialogQuestion");
                throw null;
            }
            k.m("dialogQuestion");
            throw null;
        }
        k.m("dialogQuestion");
        throw null;
    }

    public final void d0() {
        C0981a aVar = this.f5739X;
        k.c(aVar);
        ((RecyclerView) aVar.j).setVisibility(8);
        C0981a aVar2 = this.f5739X;
        k.c(aVar2);
        ((RecyclerView) aVar2.f16516d).setVisibility(0);
        C0981a aVar3 = this.f5739X;
        k.c(aVar3);
        R();
        ((RecyclerView) aVar3.f16516d).setLayoutManager(new LinearLayoutManager(1));
        C0981a aVar4 = this.f5739X;
        k.c(aVar4);
        c cVar = this.f5748w0;
        if (cVar != null) {
            ((RecyclerView) aVar4.f16516d).setAdapter(cVar);
            o a02 = a0();
            a02.getClass();
            C0966w.q(Q.g(a02), (L7.i) null, (C0965v) null, new l(a02, (L7.d) null), 3);
            a0().f5779h.d(s(), new i(new f(this, 6), 15));
            return;
        }
        k.m("uploadPresensiNonBiometrikAdapter");
        throw null;
    }

    public final void e0() {
        C0981a aVar = this.f5739X;
        k.c(aVar);
        ((RecyclerView) aVar.j).setVisibility(0);
        C0981a aVar2 = this.f5739X;
        k.c(aVar2);
        ((RecyclerView) aVar2.f16516d).setVisibility(8);
        C0981a aVar3 = this.f5739X;
        k.c(aVar3);
        R();
        ((RecyclerView) aVar3.j).setLayoutManager(new LinearLayoutManager(1));
        C0981a aVar4 = this.f5739X;
        k.c(aVar4);
        c cVar = this.f5745s0;
        if (cVar != null) {
            ((RecyclerView) aVar4.j).setAdapter(cVar);
            C0981a aVar5 = this.f5739X;
            k.c(aVar5);
            ViewGroup.LayoutParams layoutParams = ((ConstraintLayout) aVar5.f16514b).getLayoutParams();
            k.d(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            E.e eVar = (E.e) layoutParams;
            C0981a aVar6 = this.f5739X;
            k.c(aVar6);
            eVar.j = ((RecyclerView) aVar6.j).getId();
            C0981a aVar7 = this.f5739X;
            k.c(aVar7);
            ((ConstraintLayout) aVar7.f16514b).setLayoutParams(eVar);
            a0().f5778g.d(s(), new i(new f(this, 0), 15));
            N6.h b02 = b0();
            b02.getClass();
            try {
                C0966w.q(Q.g(b02), (L7.i) null, (C0965v) null, new c(b02, (L7.d) null), 3);
            } catch (Exception e9) {
                e9.printStackTrace();
            }
            b0().f4322i.d(s(), new i(new f(this, 1), 15));
            b0().e();
            b0().f4320g.d(s(), new i(new f(this, 2), 15));
            return;
        }
        k.m("uploadAdapter");
        throw null;
    }

    public final void f0() {
        C0981a aVar = this.f5739X;
        k.c(aVar);
        ((RecyclerView) aVar.f16516d).setVisibility(8);
        C0981a aVar2 = this.f5739X;
        k.c(aVar2);
        ((RecyclerView) aVar2.j).setVisibility(8);
        C0981a aVar3 = this.f5739X;
        k.c(aVar3);
        ((ConstraintLayout) aVar3.f16514b).setVisibility(8);
        C0981a aVar4 = this.f5739X;
        k.c(aVar4);
        ((ConstraintLayout) aVar4.f16519g).setVisibility(8);
        C0981a aVar5 = this.f5739X;
        k.c(aVar5);
        ((TextView) aVar5.f16515c).setVisibility(8);
        C0981a aVar6 = this.f5739X;
        k.c(aVar6);
        ((LinearLayoutCompat) aVar6.f16520h).setVisibility(0);
    }

    @L8.j
    public final void onInternetEvent(a aVar) {
        try {
            if (C1393f.v(P())) {
                Z().t(C1393f.m(P()));
                if (aVar != null) {
                    this.f5750y0 = aVar.f6559a;
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    @L8.j
    public final void tambahAktivitasBtnClicked(o oVar) {
        k.f(oVar, "event");
        throw null;
    }
}
