package n6;

import H7.g;
import L8.d;
import M5.b;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import b3.C0403z;
import d0.C0829c;
import g6.k0;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

/* renamed from: n6.C  reason: case insensitive filesystem */
public final class C1447C extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f20844B0;

    /* renamed from: C0  reason: collision with root package name */
    public k0 f20845C0;

    /* renamed from: D0  reason: collision with root package name */
    public String f20846D0 = "0.0";

    /* renamed from: E0  reason: collision with root package name */
    public String f20847E0 = "0.0";

    public final void B(Bundle bundle) {
        super.B(bundle);
        Bundle bundle2 = this.f23095g;
        if (bundle2 != null) {
            this.f20846D0 = String.valueOf(bundle2.getString("latitude"));
            this.f20847E0 = String.valueOf(bundle2.getString("longitude"));
        }
    }

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        int i6 = k0.f16632A;
        k0 k0Var = (k0) C0829c.b(layoutInflater, R.layout.fragment_success_presensi_non_biometrik, viewGroup, false);
        k.e(k0Var, "inflate(...)");
        Dialog dialog = this.v0;
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.requestFeature(1);
        }
        Dialog dialog2 = this.v0;
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        this.f20845C0 = k0Var;
        View view = g0().f15545i;
        k.e(view, "getRoot(...)");
        return view;
    }

    public final void I() {
        Window window;
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                h0().t(C1393f.m(P()));
                Dialog dialog = this.v0;
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setLayout(-1, -2);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0060, code lost:
        if (r4 != false) goto L_0x0062;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void M(android.view.View r4, android.os.Bundle r5) {
        /*
            r3 = this;
            java.lang.String r5 = "view"
            kotlin.jvm.internal.k.f(r4, r5)
            M5.b r4 = r3.h0()
            java.lang.String r5 = "1"
            r4.n(r5)
            java.lang.String r4 = "kotabaruProduction"
            java.lang.String r5 = "simpatika"
            r0 = 1
            boolean r4 = d8.l.D(r4, r5, r0)
            r5 = 8
            r1 = 0
            if (r4 == 0) goto L_0x007e
            M5.b r4 = r3.h0()
            id.masook.masookpersonal.data.remote.models.User r4 = r4.i()
            if (r4 == 0) goto L_0x007e
            boolean r4 = r4.getPresensiBiometrik()
            if (r4 != 0) goto L_0x007e
            M5.b r4 = r3.h0()
            id.masook.masookpersonal.data.remote.models.User r4 = r4.i()
            if (r4 == 0) goto L_0x0041
            id.masook.masookpersonal.data.remote.models.Konfigurasi r4 = r4.getKonfigurasi()
            if (r4 == 0) goto L_0x0041
            java.lang.Boolean r4 = r4.isKuesioner()
            goto L_0x0042
        L_0x0041:
            r4 = 0
        L_0x0042:
            if (r4 == 0) goto L_0x0062
            M5.b r4 = r3.h0()
            id.masook.masookpersonal.data.remote.models.User r4 = r4.i()
            if (r4 == 0) goto L_0x005f
            id.masook.masookpersonal.data.remote.models.Konfigurasi r4 = r4.getKonfigurasi()
            if (r4 == 0) goto L_0x005f
            java.lang.Boolean r4 = r4.isKuesioner()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.k.a(r4, r2)
            goto L_0x0060
        L_0x005f:
            r4 = 0
        L_0x0060:
            if (r4 == 0) goto L_0x007e
        L_0x0062:
            g6.k0 r4 = r3.g0()
            androidx.appcompat.widget.AppCompatButton r4 = r4.f16634u
            r4.setVisibility(r5)
            g6.k0 r4 = r3.g0()
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.x
            r4.setVisibility(r1)
            g6.k0 r4 = r3.g0()
            androidx.appcompat.widget.LinearLayoutCompat r4 = r4.f16637y
            r4.setVisibility(r1)
            goto L_0x0099
        L_0x007e:
            g6.k0 r4 = r3.g0()
            androidx.appcompat.widget.AppCompatButton r4 = r4.f16634u
            r4.setVisibility(r1)
            g6.k0 r4 = r3.g0()
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.x
            r4.setVisibility(r5)
            g6.k0 r4 = r3.g0()
            androidx.appcompat.widget.LinearLayoutCompat r4 = r4.f16637y
            r4.setVisibility(r5)
        L_0x0099:
            java.lang.String r4 = r3.f20846D0
            if (r4 == 0) goto L_0x00a6
            boolean r4 = d8.l.N(r4)
            if (r4 == 0) goto L_0x00a4
            goto L_0x00a6
        L_0x00a4:
            r4 = 0
            goto L_0x00a7
        L_0x00a6:
            r4 = 1
        L_0x00a7:
            java.lang.String r5 = "0.0"
            if (r4 != 0) goto L_0x00b3
            java.lang.String r4 = r3.f20846D0
            boolean r4 = kotlin.jvm.internal.k.a(r4, r5)
            if (r4 == 0) goto L_0x00ca
        L_0x00b3:
            java.lang.String r4 = r3.f20847E0
            if (r4 == 0) goto L_0x00bf
            boolean r4 = d8.l.N(r4)
            if (r4 == 0) goto L_0x00be
            goto L_0x00bf
        L_0x00be:
            r0 = 0
        L_0x00bf:
            if (r0 != 0) goto L_0x00d5
            java.lang.String r4 = r3.f20847E0
            boolean r4 = kotlin.jvm.internal.k.a(r4, r5)
            if (r4 == 0) goto L_0x00ca
            goto L_0x00d5
        L_0x00ca:
            java.lang.String r4 = r3.f20846D0
            java.lang.String r5 = r3.f20847E0
            java.lang.String r0 = ", "
            java.lang.String r4 = kotlin.jvm.internal.j.g(r4, r0, r5)
            goto L_0x00d7
        L_0x00d5:
            java.lang.String r4 = "Lokasi Presensi Anda Tidak Ditemukan"
        L_0x00d7:
            g6.k0 r5 = r3.g0()
            android.widget.TextView r5 = r5.f16638z
            r5.setText(r4)
            g6.k0 r4 = r3.g0()
            n6.B r5 = new n6.B
            r0 = 0
            r5.<init>(r3, r0)
            androidx.appcompat.widget.AppCompatButton r4 = r4.f16633t
            r4.setOnClickListener(r5)
            g6.k0 r4 = r3.g0()
            n6.B r5 = new n6.B
            r0 = 1
            r5.<init>(r3, r0)
            androidx.appcompat.widget.AppCompatButton r4 = r4.f16635v
            r4.setOnClickListener(r5)
            g6.k0 r4 = r3.g0()
            n6.B r5 = new n6.B
            r0 = 2
            r5.<init>(r3, r0)
            androidx.appcompat.widget.AppCompatButton r4 = r4.f16634u
            r4.setOnClickListener(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n6.C1447C.M(android.view.View, android.os.Bundle):void");
    }

    public final k0 g0() {
        k0 k0Var = this.f20845C0;
        if (k0Var != null) {
            return k0Var;
        }
        k.m("binding");
        throw null;
    }

    public final b h0() {
        b bVar = this.f20844B0;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        k.f(dialogInterface, "dialog");
        d.b().e(new C0403z(26));
        Intent f9 = V3.b.f(P(), MainActivity.class, new g[0]);
        f9.addFlags(32768);
        f9.addFlags(268435456);
        Y(f9);
        super.onDismiss(dialogInterface);
    }
}
