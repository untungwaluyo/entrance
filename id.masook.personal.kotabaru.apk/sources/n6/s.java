package N6;

import A6.f;
import D8.a;
import H7.j;
import L8.d;
import M5.b;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Z;
import com.google.android.gms.internal.measurement.C0540e2;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

public final class s extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f4357B0;

    /* renamed from: C0  reason: collision with root package name */
    public a f4358C0;

    /* renamed from: D0  reason: collision with root package name */
    public Z f4359D0;

    /* renamed from: E0  reason: collision with root package name */
    public final j f4360E0 = new j(new f(this, 11));

    /* renamed from: F0  reason: collision with root package name */
    public boolean f4361F0 = true;

    /* renamed from: G0  reason: collision with root package name */
    public L5.a f4362G0;

    /* renamed from: H0  reason: collision with root package name */
    public String f4363H0 = "";

    /* renamed from: I0  reason: collision with root package name */
    public String f4364I0 = "";

    /* renamed from: J0  reason: collision with root package name */
    public String f4365J0 = "";

    /* renamed from: K0  reason: collision with root package name */
    public String f4366K0 = "";

    /* renamed from: L0  reason: collision with root package name */
    public String f4367L0 = "";

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_dialog_tambah_aktivitas, viewGroup, false);
        int i6 = R.id.btn_simpan_aktivitas;
        Button button = (Button) C0540e2.n(inflate, R.id.btn_simpan_aktivitas);
        if (button != null) {
            i6 = R.id.cl_title;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.cl_title)) != null) {
                i6 = R.id.close_aktivitas;
                ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.close_aktivitas);
                if (imageView != null) {
                    i6 = R.id.et_aktivitas;
                    EditText editText = (EditText) C0540e2.n(inflate, R.id.et_aktivitas);
                    if (editText != null) {
                        i6 = R.id.pb_tambah_aktivitas;
                        ProgressBar progressBar = (ProgressBar) C0540e2.n(inflate, R.id.pb_tambah_aktivitas);
                        if (progressBar != null) {
                            i6 = R.id.textView2;
                            if (((TextView) C0540e2.n(inflate, R.id.textView2)) != null) {
                                i6 = R.id.view2;
                                if (C0540e2.n(inflate, R.id.view2) != null) {
                                    this.f4358C0 = new a((ConstraintLayout) inflate, button, imageView, editText, progressBar, 7);
                                    try {
                                        if (C1393f.v(P())) {
                                            h0().t(C1393f.m(P()));
                                            Dialog dialog = this.v0;
                                            if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                                                window.requestFeature(1);
                                            }
                                            Dialog dialog2 = this.v0;
                                            if (dialog2 != null) {
                                                dialog2.setCanceledOnTouchOutside(false);
                                            }
                                        }
                                    } catch (Exception e9) {
                                        e9.printStackTrace();
                                    }
                                    a aVar = this.f4358C0;
                                    k.c(aVar);
                                    ConstraintLayout constraintLayout = (ConstraintLayout) aVar.f671c;
                                    k.e(constraintLayout, "getRoot(...)");
                                    return constraintLayout;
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
        g0().f4324l.j(this);
        g0().f4325m.j(this);
        g0().f4323k.j(this);
        this.f4358C0 = null;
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

    public final void K() {
        super.K();
        try {
            if (C1393f.v(P())) {
                h0().t(C1393f.m(P()));
                d.b().i(this);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void L() {
        super.L();
        try {
            if (C1393f.v(P())) {
                h0().t(C1393f.m(P()));
                d.b().k(this);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0083 A[Catch:{ Exception -> 0x0046 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0090 A[Catch:{ Exception -> 0x0046 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void M(android.view.View r5, android.os.Bundle r6) {
        /*
            r4 = this;
            java.lang.String r6 = "waktuScan"
            java.lang.String r0 = "view"
            kotlin.jvm.internal.k.f(r5, r0)
            androidx.fragment.app.FragmentActivity r5 = r4.P()     // Catch:{ Exception -> 0x0046 }
            boolean r5 = l1.C1393f.v(r5)     // Catch:{ Exception -> 0x0046 }
            if (r5 == 0) goto L_0x012b
            M5.b r5 = r4.h0()     // Catch:{ Exception -> 0x0046 }
            androidx.fragment.app.FragmentActivity r0 = r4.P()     // Catch:{ Exception -> 0x0046 }
            boolean r0 = l1.C1393f.m(r0)     // Catch:{ Exception -> 0x0046 }
            r5.t(r0)     // Catch:{ Exception -> 0x0046 }
            android.os.Bundle r5 = r4.Q()     // Catch:{ Exception -> 0x0046 }
            java.lang.String r5 = r5.getString(r6)     // Catch:{ Exception -> 0x0046 }
            r0 = 8
            r1 = 0
            if (r5 != 0) goto L_0x0049
            D8.a r5 = r4.f4358C0     // Catch:{ Exception -> 0x0046 }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ Exception -> 0x0046 }
            java.lang.Object r5 = r5.f670b     // Catch:{ Exception -> 0x0046 }
            android.widget.ProgressBar r5 = (android.widget.ProgressBar) r5     // Catch:{ Exception -> 0x0046 }
            r5.setVisibility(r1)     // Catch:{ Exception -> 0x0046 }
            D8.a r5 = r4.f4358C0     // Catch:{ Exception -> 0x0046 }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ Exception -> 0x0046 }
            java.lang.Object r5 = r5.f672d     // Catch:{ Exception -> 0x0046 }
            android.widget.Button r5 = (android.widget.Button) r5     // Catch:{ Exception -> 0x0046 }
            r5.setVisibility(r0)     // Catch:{ Exception -> 0x0046 }
            goto L_0x0057
        L_0x0046:
            r5 = move-exception
            goto L_0x0128
        L_0x0049:
            android.os.Bundle r5 = r4.Q()     // Catch:{ Exception -> 0x0046 }
            java.lang.String r5 = r5.getString(r6)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ Exception -> 0x0046 }
            r4.f4367L0 = r5     // Catch:{ Exception -> 0x0046 }
        L_0x0057:
            org.joda.time.DateTime r5 = new org.joda.time.DateTime     // Catch:{ Exception -> 0x0046 }
            java.util.Date r6 = W6.e.d((java.lang.String) null, "Asia/Jakarta")     // Catch:{ Exception -> 0x0046 }
            r5.<init>((java.lang.Object) r6)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r6 = "yyyy-MM-dd HH:mm:ss"
            java.lang.String r5 = r5.g(r6)     // Catch:{ Exception -> 0x0046 }
            r4.f4367L0 = r5     // Catch:{ Exception -> 0x0046 }
            M5.b r5 = r4.h0()     // Catch:{ Exception -> 0x0046 }
            id.masook.masookpersonal.data.remote.models.User r5 = r5.i()     // Catch:{ Exception -> 0x0046 }
            if (r5 == 0) goto L_0x0080
            id.masook.masookpersonal.data.remote.models.Konfigurasi r5 = r5.getKonfigurasi()     // Catch:{ Exception -> 0x0046 }
            if (r5 == 0) goto L_0x0080
            boolean r5 = r5.isSequentialActivity()     // Catch:{ Exception -> 0x0046 }
            r6 = 1
            if (r5 != r6) goto L_0x0080
            goto L_0x0081
        L_0x0080:
            r6 = 0
        L_0x0081:
            if (r6 == 0) goto L_0x0090
            D8.a r5 = r4.f4358C0     // Catch:{ Exception -> 0x0046 }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ Exception -> 0x0046 }
            java.lang.Object r5 = r5.f673e     // Catch:{ Exception -> 0x0046 }
            android.widget.ImageView r5 = (android.widget.ImageView) r5     // Catch:{ Exception -> 0x0046 }
            r5.setVisibility(r0)     // Catch:{ Exception -> 0x0046 }
            goto L_0x009c
        L_0x0090:
            D8.a r5 = r4.f4358C0     // Catch:{ Exception -> 0x0046 }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ Exception -> 0x0046 }
            java.lang.Object r5 = r5.f673e     // Catch:{ Exception -> 0x0046 }
            android.widget.ImageView r5 = (android.widget.ImageView) r5     // Catch:{ Exception -> 0x0046 }
            r5.setVisibility(r1)     // Catch:{ Exception -> 0x0046 }
        L_0x009c:
            D8.a r5 = r4.f4358C0     // Catch:{ Exception -> 0x0046 }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ Exception -> 0x0046 }
            java.lang.Object r5 = r5.f673e     // Catch:{ Exception -> 0x0046 }
            android.widget.ImageView r5 = (android.widget.ImageView) r5     // Catch:{ Exception -> 0x0046 }
            N6.p r0 = new N6.p     // Catch:{ Exception -> 0x0046 }
            r1 = 0
            r0.<init>(r4, r1)     // Catch:{ Exception -> 0x0046 }
            r5.setOnClickListener(r0)     // Catch:{ Exception -> 0x0046 }
            D8.a r5 = r4.f4358C0     // Catch:{ Exception -> 0x0046 }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ Exception -> 0x0046 }
            java.lang.Object r5 = r5.f672d     // Catch:{ Exception -> 0x0046 }
            android.widget.Button r5 = (android.widget.Button) r5     // Catch:{ Exception -> 0x0046 }
            N6.p r0 = new N6.p     // Catch:{ Exception -> 0x0046 }
            r1 = 1
            r0.<init>(r4, r1)     // Catch:{ Exception -> 0x0046 }
            r5.setOnClickListener(r0)     // Catch:{ Exception -> 0x0046 }
            N6.h r5 = r4.g0()     // Catch:{ Exception -> 0x0046 }
            androidx.lifecycle.E r5 = r5.f4324l     // Catch:{ Exception -> 0x0046 }
            s0.M r0 = r4.s()     // Catch:{ Exception -> 0x0046 }
            N6.q r1 = new N6.q     // Catch:{ Exception -> 0x0046 }
            r2 = 0
            r1.<init>(r4, r2)     // Catch:{ Exception -> 0x0046 }
            A6.i r2 = new A6.i     // Catch:{ Exception -> 0x0046 }
            r3 = 9
            r2.<init>(r1, r3)     // Catch:{ Exception -> 0x0046 }
            r5.d(r0, r2)     // Catch:{ Exception -> 0x0046 }
            N6.h r5 = r4.g0()     // Catch:{ Exception -> 0x0046 }
            androidx.lifecycle.E r5 = r5.f4325m     // Catch:{ Exception -> 0x0046 }
            s0.M r0 = r4.s()     // Catch:{ Exception -> 0x0046 }
            N6.r r1 = new N6.r     // Catch:{ Exception -> 0x0046 }
            r1.<init>(r4, r6)     // Catch:{ Exception -> 0x0046 }
            A6.i r6 = new A6.i     // Catch:{ Exception -> 0x0046 }
            r2 = 9
            r6.<init>(r1, r2)     // Catch:{ Exception -> 0x0046 }
            r5.d(r0, r6)     // Catch:{ Exception -> 0x0046 }
            N6.h r5 = r4.g0()     // Catch:{ Exception -> 0x0046 }
            androidx.lifecycle.E r5 = r5.f4321h     // Catch:{ Exception -> 0x0046 }
            s0.M r6 = r4.s()     // Catch:{ Exception -> 0x0046 }
            N6.q r0 = new N6.q     // Catch:{ Exception -> 0x0046 }
            r1 = 1
            r0.<init>(r4, r1)     // Catch:{ Exception -> 0x0046 }
            A6.i r1 = new A6.i     // Catch:{ Exception -> 0x0046 }
            r2 = 9
            r1.<init>(r0, r2)     // Catch:{ Exception -> 0x0046 }
            r5.d(r6, r1)     // Catch:{ Exception -> 0x0046 }
            N6.h r5 = r4.g0()     // Catch:{ Exception -> 0x0046 }
            androidx.lifecycle.E r5 = r5.f4323k     // Catch:{ Exception -> 0x0046 }
            s0.M r6 = r4.s()     // Catch:{ Exception -> 0x0046 }
            N6.q r0 = new N6.q     // Catch:{ Exception -> 0x0046 }
            r1 = 2
            r0.<init>(r4, r1)     // Catch:{ Exception -> 0x0046 }
            A6.i r1 = new A6.i     // Catch:{ Exception -> 0x0046 }
            r2 = 9
            r1.<init>(r0, r2)     // Catch:{ Exception -> 0x0046 }
            r5.d(r6, r1)     // Catch:{ Exception -> 0x0046 }
            goto L_0x012b
        L_0x0128:
            r5.printStackTrace()
        L_0x012b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N6.s.M(android.view.View, android.os.Bundle):void");
    }

    public final h g0() {
        return (h) this.f4360E0.getValue();
    }

    public final b h0() {
        b bVar = this.f4357B0;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    @L8.j
    public final void onInternetEvent(Y6.a aVar) {
        try {
            if (C1393f.v(P())) {
                h0().t(C1393f.m(P()));
                if (aVar != null) {
                    this.f4361F0 = aVar.f6559a;
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
