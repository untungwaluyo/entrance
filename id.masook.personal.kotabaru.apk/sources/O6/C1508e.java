package o6;

import A6.f;
import H7.j;
import M5.b;
import M5.c;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Z;
import com.google.android.gms.internal.measurement.C0540e2;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

/* renamed from: o6.e  reason: case insensitive filesystem */
public final class C1508e extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f21318B0;

    /* renamed from: C0  reason: collision with root package name */
    public c f21319C0;

    /* renamed from: D0  reason: collision with root package name */
    public C.c f21320D0;

    /* renamed from: E0  reason: collision with root package name */
    public Z f21321E0;

    /* renamed from: F0  reason: collision with root package name */
    public final j f21322F0 = new j(new f(this, 20));

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_dialog_logout, viewGroup, false);
        int i6 = R.id.coverLayout;
        if (((ConstraintLayout) C0540e2.n(inflate, R.id.coverLayout)) != null) {
            i6 = R.id.desc;
            if (((TextView) C0540e2.n(inflate, R.id.desc)) != null) {
                i6 = R.id.ivCover;
                if (((ImageView) C0540e2.n(inflate, R.id.ivCover)) != null) {
                    i6 = R.id.tidak;
                    TextView textView = (TextView) C0540e2.n(inflate, R.id.tidak);
                    if (textView != null) {
                        i6 = R.id.title;
                        if (((TextView) C0540e2.n(inflate, R.id.title)) != null) {
                            i6 = R.id.ya;
                            TextView textView2 = (TextView) C0540e2.n(inflate, R.id.ya);
                            if (textView2 != null) {
                                this.f21320D0 = new C.c((ConstraintLayout) inflate, textView, textView2, 29);
                                Dialog dialog = this.v0;
                                if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                                    window.requestFeature(1);
                                }
                                Dialog dialog2 = this.v0;
                                if (dialog2 != null) {
                                    dialog2.setCanceledOnTouchOutside(true);
                                }
                                C.c cVar = this.f21320D0;
                                k.c(cVar);
                                ConstraintLayout constraintLayout = (ConstraintLayout) cVar.f463b;
                                k.e(constraintLayout, "getRoot(...)");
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
        super.E();
        this.f21320D0 = null;
    }

    public final void I() {
        Window window;
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                b bVar = this.f21318B0;
                if (bVar != null) {
                    bVar.t(C1393f.m(P()));
                    Dialog dialog = this.v0;
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setLayout(-1, -2);
                        return;
                    }
                    return;
                }
                k.m("sessionManager");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void M(View view, Bundle bundle) {
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                b bVar = this.f21318B0;
                if (bVar != null) {
                    bVar.t(C1393f.m(P()));
                    C.c cVar = this.f21320D0;
                    k.c(cVar);
                    ((TextView) cVar.f464c).setOnClickListener(new C1507d(this, 0));
                    C.c cVar2 = this.f21320D0;
                    k.c(cVar2);
                    ((TextView) cVar2.f465d).setOnClickListener(new C1507d(this, 1));
                    return;
                }
                k.m("sessionManager");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
