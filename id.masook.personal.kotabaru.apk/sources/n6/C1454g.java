package n6;

import A6.i;
import H0.H;
import H0.L;
import H7.j;
import I6.y;
import I7.s;
import L5.f;
import M5.b;
import M5.c;
import S4.n;
import S6.d;
import S6.g;
import W6.a;
import W6.e;
import a.C0252a;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import d0.C0829c;
import d8.l;
import g6.W;
import id.masook.masookpersonal.data.remote.models.KonfigNotifikasi;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.webview.WebviewActivity;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import kotlin.jvm.internal.k;
import o6.C1504a;
import org.joda.time.DateTime;
import org.joda.time.Days;
import org.joda.time.LocalDate;
import org.joda.time.base.BaseDateTime;
import p6.C1596h;
import q6.C1615b;
import s0.C1690F;
import s0.C1693a;
import t6.C1741a;
import x5.C1843b;
import y1.C1868e;

/* renamed from: n6.g  reason: case insensitive filesystem */
public final class C1454g extends C1843b {

    /* renamed from: A0  reason: collision with root package name */
    public Timer f20862A0;

    /* renamed from: B0  reason: collision with root package name */
    public final Handler f20863B0 = new Handler(Looper.getMainLooper());

    /* renamed from: C0  reason: collision with root package name */
    public Timer f20864C0;

    /* renamed from: D0  reason: collision with root package name */
    public boolean f20865D0;

    /* renamed from: E0  reason: collision with root package name */
    public f f20866E0;

    /* renamed from: F0  reason: collision with root package name */
    public L f20867F0;

    /* renamed from: G0  reason: collision with root package name */
    public d f20868G0;

    /* renamed from: H0  reason: collision with root package name */
    public List f20869H0 = s.f2836a;

    /* renamed from: W  reason: collision with root package name */
    public b f20870W;

    /* renamed from: X  reason: collision with root package name */
    public c f20871X;

    /* renamed from: Y  reason: collision with root package name */
    public W6.d f20872Y;

    /* renamed from: Z  reason: collision with root package name */
    public W f20873Z;

    /* renamed from: p0  reason: collision with root package name */
    public u f20874p0;

    /* renamed from: q0  reason: collision with root package name */
    public LinearLayoutManager f20875q0;

    /* renamed from: r0  reason: collision with root package name */
    public int f20876r0;

    /* renamed from: s0  reason: collision with root package name */
    public Dialog f20877s0;

    /* renamed from: t0  reason: collision with root package name */
    public Z f20878t0;

    /* renamed from: u0  reason: collision with root package name */
    public final j f20879u0 = new j(new C1449b(this, 2));
    public final j v0 = new j(new C1449b(this, 3));

    /* renamed from: w0  reason: collision with root package name */
    public final j f20880w0 = new j(new C1449b(this, 0));

    /* renamed from: x0  reason: collision with root package name */
    public final j f20881x0 = new j(new C1449b(this, 1));

    /* renamed from: y0  reason: collision with root package name */
    public boolean f20882y0 = true;
    public final Handler z0 = new Handler(Looper.getMainLooper());

    public final void B(Bundle bundle) {
        super.B(bundle);
        this.f20882y0 = P().getIntent().getBooleanExtra("internetAvailability", true);
    }

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        k.f(layoutInflater, "inflater");
        int i6 = W.f16485M;
        W w7 = (W) C0829c.b(layoutInflater, R.layout.fragment_home, viewGroup, false);
        this.f20873Z = w7;
        k.c(w7);
        View view = w7.f15545i;
        k.e(view, "getRoot(...)");
        return view;
    }

    public final void D() {
        this.f23074E = true;
        try {
            Timer timer = this.f20862A0;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = this.f20864C0;
            if (timer2 != null) {
                timer2.cancel();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void E() {
        j jVar = this.v0;
        this.f23074E = true;
        try {
            Timer timer = this.f20862A0;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = this.f20864C0;
            if (timer2 != null) {
                timer2.cancel();
            }
            d0().f20940u.j(s());
            d0().f20928h.j(s());
            d0().f20929i.j(s());
            d0().j.j(s());
            d0().f20930k.j(s());
            d0().f20931l.j(s());
            d0().f20932m.j(s());
            d0().f20934o.j(s());
            d0().f20935p.j(s());
            d0().f20936q.j(s());
            d0().f20942w.j(s());
            d0().x.j(s());
            d0().f20943y.j(s());
            d0().f20944z.j(s());
            ((g) this.f20880w0.getValue()).f5371d.j(s());
            ((y) this.f20881x0.getValue()).f2788d.j(s());
            ((C1596h) jVar.getValue()).f22231i.j(s());
            ((C1596h) jVar.getValue()).f22230h.j(s());
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void H() {
        this.f23074E = true;
        try {
            Timer timer = this.f20862A0;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = this.f20864C0;
            if (timer2 != null) {
                timer2.cancel();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void I() {
        Integer num;
        this.f23074E = true;
        try {
            P().getWindow().clearFlags(16);
            n0();
            try {
                C1453f fVar = new C1453f(this, 1);
                Timer timer = new Timer(false);
                this.f20864C0 = timer;
                timer.schedule(fVar, 5000, 5000);
            } catch (Exception e9) {
                e9.printStackTrace();
            }
            if (this.f20882y0) {
                Organisasi h5 = g0().h();
                if (h5 != null) {
                    num = h5.getOrganisasiId();
                } else {
                    num = null;
                }
                if (num == null) {
                    FragmentActivity P9 = P();
                    boolean z9 = this.f20882y0;
                    K6.f fVar2 = new K6.f();
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putString("intentName", "homeFragment");
                        bundle.putBoolean("isInternetAvailable", z9);
                        fVar2.V(bundle);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    a.s(P9, fVar2);
                    return;
                }
                m0();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public final void K() {
        this.f23074E = true;
        try {
            L8.d.b().i(this);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void L() {
        this.f23074E = true;
        try {
            L8.d.b().k(this);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:83:0x0241 A[Catch:{ Exception -> 0x0065 }] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0242 A[Catch:{ Exception -> 0x0065 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void M(android.view.View r10, android.os.Bundle r11) {
        /*
            r9 = this;
            java.lang.String r11 = "kotabaruProduction"
            java.lang.String r0 = "view"
            kotlin.jvm.internal.k.f(r10, r0)
            androidx.fragment.app.FragmentActivity r10 = r9.P()     // Catch:{ Exception -> 0x0065 }
            boolean r10 = l1.C1393f.v(r10)     // Catch:{ Exception -> 0x0065 }
            if (r10 == 0) goto L_0x0363
            M5.b r10 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            androidx.fragment.app.FragmentActivity r0 = r9.P()     // Catch:{ Exception -> 0x0065 }
            boolean r0 = l1.C1393f.m(r0)     // Catch:{ Exception -> 0x0065 }
            r10.t(r0)     // Catch:{ Exception -> 0x0065 }
            r9.i0()     // Catch:{ Exception -> 0x0065 }
            org.joda.time.DateTime r10 = new org.joda.time.DateTime     // Catch:{ Exception -> 0x0065 }
            java.util.Date r0 = W6.e.d((java.lang.String) null, "Asia/Jakarta")     // Catch:{ Exception -> 0x0065 }
            r10.<init>((java.lang.Object) r0)     // Catch:{ Exception -> 0x0065 }
            M5.b r0 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            r0.a()     // Catch:{ Exception -> 0x0065 }
            M5.b r0 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            boolean r0 = r0.l()     // Catch:{ Exception -> 0x0065 }
            r1 = 0
            r2 = 0
            r3 = 8
            if (r0 != 0) goto L_0x008f
            M5.c r0 = r9.f20871X     // Catch:{ Exception -> 0x0065 }
            java.lang.String r4 = "tokenHolder"
            if (r0 == 0) goto L_0x008b
            java.lang.String r0 = r0.a()     // Catch:{ Exception -> 0x0065 }
            if (r0 == 0) goto L_0x0068
            boolean r0 = d8.l.N(r0)     // Catch:{ Exception -> 0x0065 }
            if (r0 == 0) goto L_0x0054
            goto L_0x0068
        L_0x0054:
            M5.c r0 = r9.f20871X     // Catch:{ Exception -> 0x0065 }
            if (r0 == 0) goto L_0x0061
            android.content.SharedPreferences$Editor r0 = r0.f4134b     // Catch:{ Exception -> 0x0065 }
            r0.clear()     // Catch:{ Exception -> 0x0065 }
            r0.commit()     // Catch:{ Exception -> 0x0065 }
            goto L_0x0068
        L_0x0061:
            kotlin.jvm.internal.k.m(r4)     // Catch:{ Exception -> 0x0065 }
            throw r2     // Catch:{ Exception -> 0x0065 }
        L_0x0065:
            r10 = move-exception
            goto L_0x0360
        L_0x0068:
            androidx.fragment.app.FragmentActivity r0 = r9.P()     // Catch:{ Exception -> 0x0065 }
            H7.g[] r2 = new H7.g[r1]     // Catch:{ Exception -> 0x0065 }
            java.lang.Class<id.masook.masookpersonal.ui.splashscreen.SplashScreenActivity> r4 = id.masook.masookpersonal.ui.splashscreen.SplashScreenActivity.class
            android.content.Intent r0 = V3.b.f(r0, r4, r2)     // Catch:{ Exception -> 0x0065 }
            r2 = 32768(0x8000, float:4.5918E-41)
            r0.addFlags(r2)     // Catch:{ Exception -> 0x0065 }
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            r0.addFlags(r2)     // Catch:{ Exception -> 0x0065 }
            r9.Y(r0)     // Catch:{ Exception -> 0x0065 }
            androidx.fragment.app.FragmentActivity r0 = r9.P()     // Catch:{ Exception -> 0x0065 }
            r0.finish()     // Catch:{ Exception -> 0x0065 }
            goto L_0x02e0
        L_0x008b:
            kotlin.jvm.internal.k.m(r4)     // Catch:{ Exception -> 0x0065 }
            throw r2     // Catch:{ Exception -> 0x0065 }
        L_0x008f:
            M5.b r0 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            id.masook.masookpersonal.data.remote.models.User r0 = r0.i()     // Catch:{ Exception -> 0x0065 }
            r4 = 1
            if (r0 == 0) goto L_0x00a9
            id.masook.masookpersonal.data.remote.models.Konfigurasi r0 = r0.getKonfigurasi()     // Catch:{ Exception -> 0x0065 }
            if (r0 == 0) goto L_0x00a9
            boolean r0 = r0.isRadius()     // Catch:{ Exception -> 0x0065 }
            if (r0 != r4) goto L_0x00a9
            r9.b0()     // Catch:{ Exception -> 0x0065 }
        L_0x00a9:
            W6.d r0 = r9.f20872Y     // Catch:{ Exception -> 0x0065 }
            if (r0 == 0) goto L_0x035a
            androidx.fragment.app.FragmentActivity r5 = r9.P()     // Catch:{ Exception -> 0x0065 }
            r0.b(r5)     // Catch:{ Exception -> 0x0065 }
            r9.l0()     // Catch:{ Exception -> 0x0065 }
            H7.j r0 = r9.v0     // Catch:{ Exception -> 0x0065 }
            java.lang.Object r0 = r0.getValue()     // Catch:{ Exception -> 0x0065 }
            p6.h r0 = (p6.C1596h) r0     // Catch:{ Exception -> 0x0065 }
            M5.b r5 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            id.masook.masookpersonal.data.remote.models.Organisasi r5 = r5.h()     // Catch:{ Exception -> 0x0065 }
            if (r5 == 0) goto L_0x00ce
            java.lang.String r5 = r5.getOrganisasiKode()     // Catch:{ Exception -> 0x0065 }
            goto L_0x00cf
        L_0x00ce:
            r5 = r2
        L_0x00cf:
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ Exception -> 0x0065 }
            r0.getClass()     // Catch:{ Exception -> 0x0065 }
            x0.a r6 = androidx.lifecycle.Q.g(r0)     // Catch:{ Exception -> 0x0065 }
            p6.e r7 = new p6.e     // Catch:{ Exception -> 0x0065 }
            r7.<init>(r0, r5, r2)     // Catch:{ Exception -> 0x0065 }
            r0 = 3
            f8.C0966w.q(r6, r2, r2, r7, r0)     // Catch:{ Exception -> 0x0065 }
            r9.Z()     // Catch:{ Exception -> 0x0065 }
            s0.M r5 = r9.s()     // Catch:{ Exception -> 0x0065 }
            androidx.lifecycle.q r5 = androidx.lifecycle.Q.e(r5)     // Catch:{ Exception -> 0x0065 }
            n6.e r6 = new n6.e     // Catch:{ Exception -> 0x0065 }
            r6.<init>(r9, r2)     // Catch:{ Exception -> 0x0065 }
            f8.C0966w.q(r5, r2, r2, r6, r0)     // Catch:{ Exception -> 0x0065 }
            r9.f0()     // Catch:{ Exception -> 0x0065 }
            M5.b r5 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            id.masook.masookpersonal.data.remote.models.User r5 = r5.i()     // Catch:{ Exception -> 0x0065 }
            if (r5 == 0) goto L_0x025b
            java.lang.Integer r6 = r5.isAktif()     // Catch:{ Exception -> 0x0065 }
            if (r6 != 0) goto L_0x010b
            goto L_0x0204
        L_0x010b:
            int r6 = r6.intValue()     // Catch:{ Exception -> 0x0065 }
            if (r6 != r4) goto L_0x0204
            r9.a0(r5)     // Catch:{ Exception -> 0x0065 }
            M5.b r6 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            id.masook.masookpersonal.data.remote.models.User r6 = r6.i()     // Catch:{ Exception -> 0x0065 }
            if (r6 == 0) goto L_0x0127
            boolean r6 = r6.getPresensiBiometrik()     // Catch:{ Exception -> 0x0065 }
            if (r6 != r4) goto L_0x0127
            r9.c0()     // Catch:{ Exception -> 0x0065 }
        L_0x0127:
            id.masook.masookpersonal.data.remote.models.Konfigurasi r5 = r5.getKonfigurasi()     // Catch:{ Exception -> 0x0065 }
            if (r5 == 0) goto L_0x0133
            boolean r5 = r5.getGawaiPribadi()     // Catch:{ Exception -> 0x0065 }
            r9.f20865D0 = r5     // Catch:{ Exception -> 0x0065 }
        L_0x0133:
            boolean r5 = r9.f20865D0     // Catch:{ Exception -> 0x0065 }
            if (r5 != 0) goto L_0x01b8
            g6.W r5 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ Exception -> 0x0065 }
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.f16501w     // Catch:{ Exception -> 0x0065 }
            r5.setEnabled(r1)     // Catch:{ Exception -> 0x0065 }
            g6.W r5 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ Exception -> 0x0065 }
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.f16501w     // Catch:{ Exception -> 0x0065 }
            androidx.fragment.app.FragmentActivity r6 = r9.P()     // Catch:{ Exception -> 0x0065 }
            android.content.Context r6 = r6.getApplicationContext()     // Catch:{ Exception -> 0x0065 }
            r7 = 2131165344(0x7f0700a0, float:1.7944902E38)
            android.graphics.drawable.Drawable r6 = K.e.e(r6, r7)     // Catch:{ Exception -> 0x0065 }
            r5.setBackground(r6)     // Catch:{ Exception -> 0x0065 }
            g6.W r5 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ Exception -> 0x0065 }
            android.widget.ImageView r5 = r5.f16491F     // Catch:{ Exception -> 0x0065 }
            androidx.fragment.app.FragmentActivity r6 = r9.P()     // Catch:{ Exception -> 0x0065 }
            android.content.Context r6 = r6.getApplicationContext()     // Catch:{ Exception -> 0x0065 }
            r8 = 2131623954(0x7f0e0012, float:1.8875074E38)
            android.graphics.drawable.Drawable r6 = K.e.e(r6, r8)     // Catch:{ Exception -> 0x0065 }
            r5.setBackground(r6)     // Catch:{ Exception -> 0x0065 }
            g6.W r5 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ Exception -> 0x0065 }
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.f16499u     // Catch:{ Exception -> 0x0065 }
            r5.setEnabled(r1)     // Catch:{ Exception -> 0x0065 }
            g6.W r5 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ Exception -> 0x0065 }
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.f16499u     // Catch:{ Exception -> 0x0065 }
            androidx.fragment.app.FragmentActivity r6 = r9.P()     // Catch:{ Exception -> 0x0065 }
            android.content.Context r6 = r6.getApplicationContext()     // Catch:{ Exception -> 0x0065 }
            android.graphics.drawable.Drawable r6 = K.e.e(r6, r7)     // Catch:{ Exception -> 0x0065 }
            r5.setBackground(r6)     // Catch:{ Exception -> 0x0065 }
            g6.W r5 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ Exception -> 0x0065 }
            android.widget.ImageView r5 = r5.f16498t     // Catch:{ Exception -> 0x0065 }
            androidx.fragment.app.FragmentActivity r6 = r9.P()     // Catch:{ Exception -> 0x0065 }
            android.content.Context r6 = r6.getApplicationContext()     // Catch:{ Exception -> 0x0065 }
            r7 = 2131623952(0x7f0e0010, float:1.887507E38)
            android.graphics.drawable.Drawable r6 = K.e.e(r6, r7)     // Catch:{ Exception -> 0x0065 }
            r5.setBackground(r6)     // Catch:{ Exception -> 0x0065 }
            androidx.fragment.app.FragmentActivity r5 = r9.P()     // Catch:{ Exception -> 0x0065 }
            o6.c r6 = new o6.c     // Catch:{ Exception -> 0x0065 }
            r6.<init>()     // Catch:{ Exception -> 0x0065 }
            W6.a.s(r5, r6)     // Catch:{ Exception -> 0x0065 }
        L_0x01b8:
            M5.b r5 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            id.masook.masookpersonal.data.remote.models.User r5 = r5.i()     // Catch:{ Exception -> 0x0065 }
            java.lang.String r6 = "popupInfoLayananStatus"
            if (r5 == 0) goto L_0x01f3
            boolean r5 = r5.getPresensiBiometrik()     // Catch:{ Exception -> 0x0065 }
            if (r5 != 0) goto L_0x01f3
            M5.b r5 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            android.content.SharedPreferences r5 = r5.f4130c     // Catch:{ Exception -> 0x0065 }
            boolean r5 = r5.getBoolean(r6, r1)     // Catch:{ Exception -> 0x0065 }
            if (r5 != 0) goto L_0x0207
            M5.b r5 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            android.content.SharedPreferences r5 = r5.f4130c     // Catch:{ Exception -> 0x0065 }
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch:{ Exception -> 0x0065 }
            r5.putBoolean(r6, r4)     // Catch:{ Exception -> 0x0065 }
            r5.apply()     // Catch:{ Exception -> 0x0065 }
            androidx.fragment.app.FragmentActivity r5 = r9.P()     // Catch:{ Exception -> 0x0065 }
            r6.b r6 = new r6.b     // Catch:{ Exception -> 0x0065 }
            r6.<init>()     // Catch:{ Exception -> 0x0065 }
            W6.a.s(r5, r6)     // Catch:{ Exception -> 0x0065 }
            goto L_0x0207
        L_0x01f3:
            M5.b r5 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            android.content.SharedPreferences r5 = r5.f4130c     // Catch:{ Exception -> 0x0065 }
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch:{ Exception -> 0x0065 }
            r5.putBoolean(r6, r4)     // Catch:{ Exception -> 0x0065 }
            r5.apply()     // Catch:{ Exception -> 0x0065 }
            goto L_0x0207
        L_0x0204:
            r9.j0()     // Catch:{ Exception -> 0x0065 }
        L_0x0207:
            boolean r5 = r9.f20882y0     // Catch:{ Exception -> 0x0065 }
            if (r5 == 0) goto L_0x025b
            M5.b r5 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            id.masook.masookpersonal.data.remote.models.User r5 = r5.i()     // Catch:{ Exception -> 0x0065 }
            if (r5 == 0) goto L_0x025b
            java.lang.Integer r5 = r5.getUserId()     // Catch:{ Exception -> 0x0065 }
            if (r5 == 0) goto L_0x025b
            M5.b r5 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            id.masook.masookpersonal.data.remote.models.User r5 = r5.i()     // Catch:{ Exception -> 0x0065 }
            if (r5 == 0) goto L_0x025b
            id.masook.masookpersonal.data.remote.models.Konfigurasi r5 = r5.getKonfigurasi()     // Catch:{ Exception -> 0x0065 }
            if (r5 == 0) goto L_0x025b
            boolean r5 = r5.getNotifikasiKetidakhadiran()     // Catch:{ Exception -> 0x0065 }
            if (r5 != r4) goto L_0x025b
            M5.b r5 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            id.masook.masookpersonal.data.remote.models.User r5 = r5.i()     // Catch:{ Exception -> 0x0065 }
            if (r5 == 0) goto L_0x025b
            java.lang.Integer r5 = r5.isOperator()     // Catch:{ Exception -> 0x0065 }
            if (r5 != 0) goto L_0x0242
            goto L_0x025b
        L_0x0242:
            int r5 = r5.intValue()     // Catch:{ Exception -> 0x0065 }
            if (r5 != r4) goto L_0x025b
            n6.r r5 = r9.d0()     // Catch:{ Exception -> 0x0065 }
            r5.getClass()     // Catch:{ Exception -> 0x0065 }
            x0.a r6 = androidx.lifecycle.Q.g(r5)     // Catch:{ Exception -> 0x0065 }
            n6.m r7 = new n6.m     // Catch:{ Exception -> 0x0065 }
            r7.<init>(r5, r2)     // Catch:{ Exception -> 0x0065 }
            f8.C0966w.q(r6, r2, r2, r7, r0)     // Catch:{ Exception -> 0x0065 }
        L_0x025b:
            n6.r r0 = r9.d0()     // Catch:{ Exception -> 0x0065 }
            androidx.lifecycle.E r0 = r0.f20940u     // Catch:{ Exception -> 0x0065 }
            s0.M r2 = r9.s()     // Catch:{ Exception -> 0x0065 }
            n6.a r5 = new n6.a     // Catch:{ Exception -> 0x0065 }
            r6 = 0
            r5.<init>(r9, r6)     // Catch:{ Exception -> 0x0065 }
            A6.i r6 = new A6.i     // Catch:{ Exception -> 0x0065 }
            r7 = 24
            r6.<init>(r5, r7)     // Catch:{ Exception -> 0x0065 }
            r0.d(r2, r6)     // Catch:{ Exception -> 0x0065 }
            g6.W r0 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r0)     // Catch:{ Exception -> 0x0065 }
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f16501w     // Catch:{ Exception -> 0x0065 }
            n6.c r2 = new n6.c     // Catch:{ Exception -> 0x0065 }
            r5 = 2
            r2.<init>(r9, r5)     // Catch:{ Exception -> 0x0065 }
            r0.setOnClickListener(r2)     // Catch:{ Exception -> 0x0065 }
            g6.W r0 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r0)     // Catch:{ Exception -> 0x0065 }
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f16499u     // Catch:{ Exception -> 0x0065 }
            n6.c r2 = new n6.c     // Catch:{ Exception -> 0x0065 }
            r5 = 3
            r2.<init>(r9, r5)     // Catch:{ Exception -> 0x0065 }
            r0.setOnClickListener(r2)     // Catch:{ Exception -> 0x0065 }
            g6.W r0 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r0)     // Catch:{ Exception -> 0x0065 }
            androidx.appcompat.widget.AppCompatImageButton r0 = r0.f16500v     // Catch:{ Exception -> 0x0065 }
            n6.c r2 = new n6.c     // Catch:{ Exception -> 0x0065 }
            r5 = 4
            r2.<init>(r9, r5)     // Catch:{ Exception -> 0x0065 }
            r0.setOnClickListener(r2)     // Catch:{ Exception -> 0x0065 }
            M5.b r0 = r9.g0()     // Catch:{ Exception -> 0x0065 }
            id.masook.masookpersonal.data.remote.models.User r0 = r0.i()     // Catch:{ Exception -> 0x0065 }
            if (r0 == 0) goto L_0x02c6
            id.masook.masookpersonal.data.remote.models.KonfigNotifikasi r0 = r0.getNotifikasi()     // Catch:{ Exception -> 0x0065 }
            if (r0 == 0) goto L_0x02c6
            boolean r0 = r0.isEnroll2d()     // Catch:{ Exception -> 0x0065 }
            if (r0 != r4) goto L_0x02c6
            g6.W r0 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r0)     // Catch:{ Exception -> 0x0065 }
            androidx.appcompat.widget.LinearLayoutCompat r0 = r0.f16488C     // Catch:{ Exception -> 0x0065 }
            r0.setVisibility(r1)     // Catch:{ Exception -> 0x0065 }
            goto L_0x02d0
        L_0x02c6:
            g6.W r0 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r0)     // Catch:{ Exception -> 0x0065 }
            androidx.appcompat.widget.LinearLayoutCompat r0 = r0.f16488C     // Catch:{ Exception -> 0x0065 }
            r0.setVisibility(r3)     // Catch:{ Exception -> 0x0065 }
        L_0x02d0:
            g6.W r0 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r0)     // Catch:{ Exception -> 0x0065 }
            androidx.appcompat.widget.LinearLayoutCompat r0 = r0.f16488C     // Catch:{ Exception -> 0x0065 }
            n6.c r2 = new n6.c     // Catch:{ Exception -> 0x0065 }
            r4 = 5
            r2.<init>(r9, r4)     // Catch:{ Exception -> 0x0065 }
            r0.setOnClickListener(r2)     // Catch:{ Exception -> 0x0065 }
        L_0x02e0:
            n6.r r0 = r9.d0()     // Catch:{ Exception -> 0x0065 }
            androidx.lifecycle.E r0 = r0.f20931l     // Catch:{ Exception -> 0x0065 }
            s0.M r2 = r9.s()     // Catch:{ Exception -> 0x0065 }
            n6.a r4 = new n6.a     // Catch:{ Exception -> 0x0065 }
            r5 = 12
            r4.<init>(r9, r5)     // Catch:{ Exception -> 0x0065 }
            A6.i r5 = new A6.i     // Catch:{ Exception -> 0x0065 }
            r6 = 24
            r5.<init>(r4, r6)     // Catch:{ Exception -> 0x0065 }
            r0.d(r2, r5)     // Catch:{ Exception -> 0x0065 }
            n6.r r0 = r9.d0()     // Catch:{ Exception -> 0x0065 }
            androidx.lifecycle.E r0 = r0.j     // Catch:{ Exception -> 0x0065 }
            s0.M r2 = r9.s()     // Catch:{ Exception -> 0x0065 }
            K5.d r4 = new K5.d     // Catch:{ Exception -> 0x0065 }
            r5 = 11
            r4.<init>(r9, r10, r5)     // Catch:{ Exception -> 0x0065 }
            A6.i r10 = new A6.i     // Catch:{ Exception -> 0x0065 }
            r5 = 24
            r10.<init>(r4, r5)     // Catch:{ Exception -> 0x0065 }
            r0.d(r2, r10)     // Catch:{ Exception -> 0x0065 }
            n6.r r10 = r9.d0()     // Catch:{ Exception -> 0x0065 }
            androidx.lifecycle.E r10 = r10.f20930k     // Catch:{ Exception -> 0x0065 }
            s0.M r0 = r9.s()     // Catch:{ Exception -> 0x0065 }
            n6.a r2 = new n6.a     // Catch:{ Exception -> 0x0065 }
            r4 = 13
            r2.<init>(r9, r4)     // Catch:{ Exception -> 0x0065 }
            A6.i r4 = new A6.i     // Catch:{ Exception -> 0x0065 }
            r5 = 24
            r4.<init>(r2, r5)     // Catch:{ Exception -> 0x0065 }
            r10.d(r0, r4)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r10 = "Production"
            boolean r10 = d8.l.D(r11, r10, r1)     // Catch:{ Exception -> 0x0065 }
            if (r10 != 0) goto L_0x034f
            java.lang.String r10 = "production"
            boolean r10 = d8.l.D(r11, r10, r1)     // Catch:{ Exception -> 0x0065 }
            if (r10 == 0) goto L_0x0342
            goto L_0x034f
        L_0x0342:
            g6.W r10 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r10)     // Catch:{ Exception -> 0x0065 }
            android.widget.TextView r10 = r10.f16495J     // Catch:{ Exception -> 0x0065 }
            java.lang.String r11 = "production 1.36.140"
            r10.setText(r11)     // Catch:{ Exception -> 0x0065 }
            goto L_0x0363
        L_0x034f:
            g6.W r10 = r9.f20873Z     // Catch:{ Exception -> 0x0065 }
            kotlin.jvm.internal.k.c(r10)     // Catch:{ Exception -> 0x0065 }
            android.widget.TextView r10 = r10.f16495J     // Catch:{ Exception -> 0x0065 }
            r10.setVisibility(r3)     // Catch:{ Exception -> 0x0065 }
            goto L_0x0363
        L_0x035a:
            java.lang.String r10 = "checkGPS"
            kotlin.jvm.internal.k.m(r10)     // Catch:{ Exception -> 0x0065 }
            throw r2     // Catch:{ Exception -> 0x0065 }
        L_0x0360:
            r10.printStackTrace()
        L_0x0363:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n6.C1454g.M(android.view.View, android.os.Bundle):void");
    }

    public final void Z() {
        User i6;
        try {
            if (!l.D("kotabaruProduction", "simpatika", true) || (i6 = g0().i()) == null || i6.getPresensiBiometrik()) {
                W w7 = this.f20873Z;
                k.c(w7);
                w7.f16492G.setVisibility(0);
                W w9 = this.f20873Z;
                k.c(w9);
                w9.x.setVisibility(8);
                if (this.f20882y0) {
                    W w10 = this.f20873Z;
                    k.c(w10);
                    w10.f16501w.setVisibility(0);
                    W w11 = this.f20873Z;
                    k.c(w11);
                    w11.f16499u.setVisibility(8);
                } else {
                    W w12 = this.f20873Z;
                    k.c(w12);
                    w12.f16501w.setVisibility(8);
                    W w13 = this.f20873Z;
                    k.c(w13);
                    w13.f16499u.setVisibility(0);
                }
            } else {
                W w14 = this.f20873Z;
                k.c(w14);
                w14.f16492G.setVisibility(8);
                W w15 = this.f20873Z;
                k.c(w15);
                w15.x.setVisibility(0);
            }
            W w16 = this.f20873Z;
            k.c(w16);
            w16.f16493H.animate().alpha(1.0f).setDuration(300);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void a0(User user) {
        User i6;
        KonfigNotifikasi notifikasi;
        Boolean bool;
        User i9 = g0().i();
        if (i9 == null || (notifikasi = i9.getNotifikasi()) == null || !notifikasi.isEnroll2d()) {
            Integer isFaceVerified = user.isFaceVerified();
            if (isFaceVerified != null && isFaceVerified.intValue() == 0 && (i6 = g0().i()) != null && i6.getPresensiBiometrik()) {
                a.s(P(), new C1504a());
                return;
            }
            return;
        }
        Class<N5.d> cls = N5.d.class;
        N5.d dVar = (N5.d) new n().b(cls, g0().f4130c.getString("popupNotifikasiEnroll2D", (String) null));
        if (dVar != null) {
            bool = Boolean.valueOf(dVar.a());
        } else {
            bool = null;
        }
        if (bool != null) {
            N5.d dVar2 = (N5.d) new n().b(cls, g0().f4130c.getString("popupNotifikasiEnroll2D", (String) null));
            if (dVar2 == null || dVar2.a()) {
                return;
            }
        }
        a.s(P(), new C1615b());
    }

    public final void b0() {
        Object obj;
        FragmentActivity l5 = l();
        if (l5 != null) {
            obj = l5.getSystemService("location");
        } else {
            obj = null;
        }
        k.d(obj, "null cannot be cast to non-null type android.location.LocationManager");
        if (!((LocationManager) obj).isProviderEnabled("gps")) {
            Dialog dialog = new Dialog(R());
            this.f20877s0 = dialog;
            dialog.requestWindowFeature(1);
            Dialog dialog2 = this.f20877s0;
            if (dialog2 != null) {
                dialog2.setCancelable(true);
                Dialog dialog3 = this.f20877s0;
                if (dialog3 != null) {
                    dialog3.setContentView(R.layout.dialog_gps_off);
                    Dialog dialog4 = this.f20877s0;
                    if (dialog4 != null) {
                        Window window = dialog4.getWindow();
                        if (window != null) {
                            window.setBackgroundDrawable(new ColorDrawable(0));
                        }
                        Dialog dialog5 = this.f20877s0;
                        if (dialog5 != null) {
                            dialog5.show();
                            Dialog dialog6 = this.f20877s0;
                            if (dialog6 != null) {
                                Button button = (Button) dialog6.findViewById(R.id.btnOnGps);
                                Dialog dialog7 = this.f20877s0;
                                if (dialog7 != null) {
                                    button.setOnClickListener(new C1450c(this, 0));
                                    ((ImageView) dialog7.findViewById(R.id.ivCloseGps)).setOnClickListener(new C1450c(this, 1));
                                    return;
                                }
                                k.m("dialogGps");
                                throw null;
                            }
                            k.m("dialogGps");
                            throw null;
                        }
                        k.m("dialogGps");
                        throw null;
                    }
                    k.m("dialogGps");
                    throw null;
                }
                k.m("dialogGps");
                throw null;
            }
            k.m("dialogGps");
            throw null;
        }
    }

    public final void c0() {
        String str;
        String str2;
        Organisasi h5 = g0().h();
        String str3 = null;
        if (h5 != null) {
            str = h5.getTgl_berlaku_akhir();
        } else {
            str = null;
        }
        if (str != null && !l.N(str)) {
            Organisasi h9 = g0().h();
            if (h9 != null) {
                str2 = h9.getTgl_berlaku_akhir();
            } else {
                str2 = null;
            }
            if (!k.a(str2, "null")) {
                C1868e eVar = U8.a.f5785a;
                Organisasi h10 = g0().h();
                if (h10 != null) {
                    h10.getTgl_berlaku_akhir();
                }
                eVar.getClass();
                C1868e.j(new Object[0]);
                Organisasi h11 = g0().h();
                if (h11 != null) {
                    str3 = h11.getTgl_berlaku_akhir();
                }
                k.c(str3);
                int c9 = Days.e(new LocalDate(e.d((String) null, "Asia/Jakarta")), org.joda.time.format.a.a("yyyy-MM-dd HH:mm:ss").a(str3).l()).c();
                C1868e.j(String.valueOf(c9));
                if (c9 < 0) {
                    C1868e.g(String.valueOf(c9));
                    if (!l.D("kotabaruProduction", "simpatika", true)) {
                        P().getWindow().clearFlags(16);
                        C1690F n5 = P().n();
                        n5.getClass();
                        new C1741a().e0(new C1693a(n5), C1741a.class.getSimpleName());
                    }
                    C0252a.w(R(), new C1448a(this, 4));
                    return;
                } else if (c9 <= 14) {
                    C1868e.g(String.valueOf(c9));
                    C0252a.w(R(), new C1448a(this, 5));
                    return;
                } else {
                    C0252a.w(R(), new C1448a(this, 6));
                    return;
                }
            }
        }
        C0252a.w(R(), new C1448a(this, 7));
    }

    public final C1465r d0() {
        return (C1465r) this.f20879u0.getValue();
    }

    public final LinearLayoutManager e0() {
        LinearLayoutManager linearLayoutManager = this.f20875q0;
        if (linearLayoutManager != null) {
            return linearLayoutManager;
        }
        k.m("layoutManager");
        throw null;
    }

    public final void f0() {
        Integer userId;
        String g5 = new BaseDateTime((Object) e.d((String) null, "Asia/Jakarta")).g("yyyy-MM-dd");
        User i6 = g0().i();
        j jVar = this.f20880w0;
        if (!(i6 == null || (userId = i6.getUserId()) == null)) {
            ((g) jVar.getValue()).e(g5, userId.intValue(), 1);
        }
        ((g) jVar.getValue()).f5371d.d(s(), new i(new C1448a(this, 8), 24));
    }

    public final b g0() {
        b bVar = this.f20870W;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final Z h0() {
        Z z9 = this.f20878t0;
        if (z9 != null) {
            return z9;
        }
        k.m("viewModelFactory");
        throw null;
    }

    public final void i0() {
        j jVar = this.v0;
        ((C1596h) jVar.getValue()).f22231i.d(s(), new i(new C1448a(this, 1), 24));
        ((C1596h) jVar.getValue()).f22230h.d(s(), new i(new C1448a(this, 2), 24));
    }

    public final void j0() {
        AlertDialog.Builder builder = new AlertDialog.Builder(P());
        builder.setTitle("Peringatan!");
        builder.setMessage("Akun Anda telah dinonaktifkan Admin. Silakan konfirmasi kepada Admin, jika Anda ingin presensi");
        builder.setPositiveButton(17039370, new B5.a(new C1448a(this, 10), 0));
        builder.setCancelable(false);
        k.e(builder.show(), "show(...)");
    }

    public final void k0(ArrayList arrayList) {
        g0().n("0");
        if (!arrayList.isEmpty()) {
            Dialog dialog = new Dialog(R());
            dialog.requestWindowFeature(1);
            dialog.setCancelable(false);
            dialog.setContentView(R.layout.layout_dialog_kuesioner);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
            View findViewById = dialog.findViewById(R.id.imgCloseKuesioner);
            k.e(findViewById, "findViewById(...)");
            ImageView imageView = (ImageView) findViewById;
            View findViewById2 = dialog.findViewById(R.id.btnIsiKuesioner);
            k.e(findViewById2, "findViewById(...)");
            Button button = (Button) findViewById2;
            View findViewById3 = dialog.findViewById(R.id.tvtitleJudulKuesioner);
            k.e(findViewById3, "findViewById(...)");
            TextView textView = (TextView) findViewById3;
            View findViewById4 = dialog.findViewById(R.id.tvBodyKuesioner);
            k.e(findViewById4, "findViewById(...)");
            TextView textView2 = (TextView) findViewById4;
            View findViewById5 = dialog.findViewById(R.id.tvSelanjutnyaKuesioner);
            k.e(findViewById5, "findViewById(...)");
            TextView textView3 = (TextView) findViewById5;
            View findViewById6 = dialog.findViewById(R.id.tvTutupKuesioner);
            k.e(findViewById6, "findViewById(...)");
            TextView textView4 = (TextView) findViewById6;
            if (arrayList.size() <= 1) {
                textView3.setVisibility(8);
                textView4.setText("Tutup");
            }
            int size = arrayList.size();
            int i6 = this.f20876r0;
            String str = "-";
            if (size > i6) {
                String str2 = ((L5.g) arrayList.get(i6)).f3769d;
                if (str2 == null) {
                    str2 = str;
                }
                textView.setText(str2);
                String str3 = ((L5.g) arrayList.get(this.f20876r0)).f3770e;
                if (str3 != null) {
                    str = str3;
                }
                textView2.setText(str);
            } else {
                this.f20876r0 = 0;
                String str4 = ((L5.g) arrayList.get(0)).f3769d;
                if (str4 == null) {
                    str4 = str;
                }
                textView.setText(str4);
                String str5 = ((L5.g) arrayList.get(this.f20876r0)).f3770e;
                if (str5 != null) {
                    str = str5;
                }
                textView2.setText(str);
            }
            textView3.setOnClickListener(new C1451d(this, dialog, arrayList));
            textView4.setOnClickListener(new V6.a(dialog, 2));
            imageView.setOnClickListener(new V6.a(dialog, 3));
            button.setOnClickListener(new C1451d(this, arrayList, dialog));
            dialog.show();
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [H0.H, n6.u] */
    public final void l0() {
        this.f20874p0 = new H(u.f20947e);
        R();
        this.f20875q0 = new LinearLayoutManager(0);
        W w7 = this.f20873Z;
        k.c(w7);
        w7.f16490E.setLayoutManager(e0());
        W w9 = this.f20873Z;
        k.c(w9);
        u uVar = this.f20874p0;
        if (uVar != null) {
            w9.f16490E.setAdapter(uVar);
            L l5 = new L();
            this.f20867F0 = l5;
            try {
                W w10 = this.f20873Z;
                k.c(w10);
                l5.a(w10.f16490E);
            } catch (Exception e9) {
                e9.printStackTrace();
            }
            new Timer().schedule(new C1453f(this, 0), 1000, 3500);
            return;
        }
        k.m("kuesionersAdapter");
        throw null;
    }

    public final void m0() {
        String str;
        try {
            BaseDateTime baseDateTime = new BaseDateTime((Object) e.d((String) null, "Asia/Jakarta"));
            C1465r d02 = d0();
            Organisasi h5 = g0().h();
            Integer num = null;
            if (h5 != null) {
                str = h5.getOrganisasiKode();
            } else {
                str = null;
            }
            String valueOf = String.valueOf(str);
            String g5 = baseDateTime.g("yyyy-MM-dd");
            k.e(g5, "toString(...)");
            User i6 = g0().i();
            if (i6 != null) {
                num = i6.getUserId();
            }
            d02.e(valueOf, g5, String.valueOf(num));
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [kotlin.jvm.internal.t, java.lang.Object, java.io.Serializable] */
    public final void n0() {
        try {
            ? obj = new Object();
            obj.f20330a = new BaseDateTime((Object) e.d((String) null, "Asia/Jakarta"));
            W w7 = this.f20873Z;
            k.c(w7);
            w7.f16496K.setText(e.j((DateTime) obj.f20330a));
            W w9 = this.f20873Z;
            k.c(w9);
            w9.f16486A.setText(e.g((DateTime) obj.f20330a));
            M6.g gVar = new M6.g(this, obj, 1);
            Timer timer = new Timer(false);
            this.f20862A0 = timer;
            timer.schedule(gVar, 1000, 1000);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    @L8.j
    public final void onClickedKuesioner(C1466s sVar) {
        if (sVar != null) {
            try {
                g0().u(sVar.f20945a);
                g0().v("listKuesionerComponent");
                Y(new Intent(P(), WebviewActivity.class));
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    @L8.j
    public final void onInternetEvent(Y6.a aVar) {
        if (aVar != null) {
            try {
                this.f20882y0 = aVar.f6559a;
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        }
    }
}
