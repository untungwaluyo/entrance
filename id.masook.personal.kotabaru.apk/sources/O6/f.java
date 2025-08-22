package o6;

import I4.w;
import M5.b;
import N1.h;
import N1.j;
import N1.l;
import Z1.a;
import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.m;
import com.google.android.gms.internal.measurement.C0540e2;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

public final class f extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f21323B0;

    /* renamed from: C0  reason: collision with root package name */
    public w f21324C0;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_dialog_user_has_enroll, viewGroup, false);
        int i6 = R.id.btnOkeHasEnroll;
        Button button = (Button) C0540e2.n(inflate, R.id.btnOkeHasEnroll);
        if (button != null) {
            i6 = R.id.namaUser;
            TextView textView = (TextView) C0540e2.n(inflate, R.id.namaUser);
            if (textView != null) {
                i6 = R.id.profpictUser;
                ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.profpictUser);
                if (imageView != null) {
                    this.f21324C0 = new w((ConstraintLayout) inflate, button, textView, imageView, 21);
                    try {
                        if (C1393f.v(P())) {
                            b bVar = this.f21323B0;
                            if (bVar != null) {
                                bVar.t(C1393f.m(P()));
                                Dialog dialog = this.v0;
                                if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                                    window.requestFeature(1);
                                }
                                Dialog dialog2 = this.v0;
                                if (dialog2 != null) {
                                    dialog2.setCanceledOnTouchOutside(false);
                                }
                                b bVar2 = this.f21323B0;
                                if (bVar2 != null) {
                                    User i9 = bVar2.i();
                                    k.c(i9);
                                    h hVar = new h(i9.getFileFoto(), new l(new j().f4224a));
                                    m d9 = com.bumptech.glide.b.d(R());
                                    d9.getClass();
                                    com.bumptech.glide.k z9 = new com.bumptech.glide.k(d9.f9299a, d9, Drawable.class, d9.f9300b).E(hVar).a(Z1.f.y());
                                    if (Z1.f.f6607r == null) {
                                        Z1.f fVar = (Z1.f) new a().q(true);
                                        fVar.b();
                                        Z1.f.f6607r = fVar;
                                    }
                                    com.bumptech.glide.k z10 = z9.a(Z1.f.f6607r);
                                    J1.m mVar = J1.m.f3035b;
                                    w wVar = this.f21324C0;
                                    k.c(wVar);
                                    ((com.bumptech.glide.k) ((com.bumptech.glide.k) z10.a((Z1.f) new a().e(mVar)).f()).l(R.drawable.ic_avatar_default)).D((ImageView) wVar.f2686e);
                                    w wVar2 = this.f21324C0;
                                    k.c(wVar2);
                                    TextView textView2 = (TextView) wVar2.f2685d;
                                    b bVar3 = this.f21323B0;
                                    if (bVar3 != null) {
                                        User i10 = bVar3.i();
                                        k.c(i10);
                                        textView2.setText(i10.getNama());
                                        w wVar3 = this.f21324C0;
                                        k.c(wVar3);
                                        ((Button) wVar3.f2684c).setOnClickListener(new B6.a(this, 23));
                                    } else {
                                        k.m("sessionManager");
                                        throw null;
                                    }
                                } else {
                                    k.m("sessionManager");
                                    throw null;
                                }
                            } else {
                                k.m("sessionManager");
                                throw null;
                            }
                        }
                    } catch (Exception e9) {
                        e9.printStackTrace();
                    }
                    w wVar4 = this.f21324C0;
                    k.c(wVar4);
                    ConstraintLayout constraintLayout = (ConstraintLayout) wVar4.f2683b;
                    k.e(constraintLayout, "getRoot(...)");
                    return constraintLayout;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final void E() {
        super.E();
        this.f21324C0 = null;
    }

    public final void I() {
        Window window;
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                b bVar = this.f21323B0;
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
}
