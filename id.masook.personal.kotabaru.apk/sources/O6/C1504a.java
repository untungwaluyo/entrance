package o6;

import B6.a;
import C.c;
import M5.b;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.internal.measurement.C0540e2;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

/* renamed from: o6.a  reason: case insensitive filesystem */
public final class C1504a extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f21309B0;

    /* renamed from: C0  reason: collision with root package name */
    public c f21310C0;

    /* renamed from: D0  reason: collision with root package name */
    public final boolean f21311D0 = true;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Boolean bool;
        Konfigurasi konfigurasi;
        Window window;
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_dialog_belum_enroll, viewGroup, false);
        int i6 = R.id.btnEnrollNow;
        Button button = (Button) C0540e2.n(inflate, R.id.btnEnrollNow);
        if (button != null) {
            i6 = R.id.coverLayout;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.coverLayout)) != null) {
                i6 = R.id.desc;
                TextView textView = (TextView) C0540e2.n(inflate, R.id.desc);
                if (textView != null) {
                    i6 = R.id.ivCover;
                    if (((ImageView) C0540e2.n(inflate, R.id.ivCover)) != null) {
                        i6 = R.id.maaf;
                        if (((TextView) C0540e2.n(inflate, R.id.maaf)) != null) {
                            i6 = R.id.thx;
                            if (((TextView) C0540e2.n(inflate, R.id.thx)) != null) {
                                i6 = R.id.title;
                                if (((TextView) C0540e2.n(inflate, R.id.title)) != null) {
                                    this.f21310C0 = new c((ConstraintLayout) inflate, button, textView, 28);
                                    try {
                                        if (C1393f.v(P())) {
                                            g0().t(C1393f.m(P()));
                                            Dialog dialog = this.v0;
                                            if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                                                window.requestFeature(1);
                                            }
                                            Dialog dialog2 = this.v0;
                                            if (dialog2 != null) {
                                                dialog2.setCanceledOnTouchOutside(false);
                                            }
                                            c cVar = this.f21310C0;
                                            k.c(cVar);
                                            ((Button) cVar.f464c).setOnClickListener(new a(this, 20));
                                            User i9 = g0().i();
                                            if (i9 == null || (konfigurasi = i9.getKonfigurasi()) == null) {
                                                bool = null;
                                            } else {
                                                bool = Boolean.valueOf(konfigurasi.getRemoteEnrolled());
                                            }
                                            if (bool != null && !bool.booleanValue()) {
                                                c cVar2 = this.f21310C0;
                                                k.c(cVar2);
                                                ((Button) cVar2.f464c).setVisibility(8);
                                                c cVar3 = this.f21310C0;
                                                k.c(cVar3);
                                                ((TextView) cVar3.f465d).setText(q().getString(R.string.belumEnrollDesc));
                                            }
                                        }
                                    } catch (Exception e9) {
                                        e9.printStackTrace();
                                    }
                                    c cVar4 = this.f21310C0;
                                    k.c(cVar4);
                                    ConstraintLayout constraintLayout = (ConstraintLayout) cVar4.f463b;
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

    public final void E() {
        super.E();
        this.f21310C0 = null;
    }

    public final void I() {
        Window window;
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                g0().t(C1393f.m(P()));
                Dialog dialog = this.v0;
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setLayout(-1, -2);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final b g0() {
        b bVar = this.f21309B0;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        k.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        try {
            if (this.f21311D0) {
                P().finish();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
