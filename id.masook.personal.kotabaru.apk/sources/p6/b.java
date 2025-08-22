package P6;

import I4.w;
import M6.h;
import android.app.Dialog;
import android.content.DialogInterface;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.internal.measurement.C0540e2;
import id.masook.personal.kotabaru.R;
import java.util.Timer;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

public final class b extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public M5.b f4598B0;

    /* renamed from: C0  reason: collision with root package name */
    public w f4599C0;

    /* renamed from: D0  reason: collision with root package name */
    public final Handler f4600D0 = new Handler(Looper.getMainLooper());

    /* renamed from: E0  reason: collision with root package name */
    public Timer f4601E0;

    /* renamed from: F0  reason: collision with root package name */
    public int f4602F0 = 10;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_failed_scan_presensi, viewGroup, false);
        int i6 = R.id.btnPresensiLagi;
        Button button = (Button) C0540e2.n(inflate, R.id.btnPresensiLagi);
        if (button != null) {
            i6 = R.id.ivFailedScanImage;
            if (((ImageView) C0540e2.n(inflate, R.id.ivFailedScanImage)) != null) {
                i6 = R.id.ivIconCrosss;
                if (((ImageView) C0540e2.n(inflate, R.id.ivIconCrosss)) != null) {
                    i6 = R.id.tvErrorMessage;
                    TextView textView = (TextView) C0540e2.n(inflate, R.id.tvErrorMessage);
                    if (textView != null) {
                        i6 = R.id.tvErrorSubtitle;
                        if (((TextView) C0540e2.n(inflate, R.id.tvErrorSubtitle)) != null) {
                            i6 = R.id.tvErrorTitle;
                            if (((TextView) C0540e2.n(inflate, R.id.tvErrorTitle)) != null) {
                                i6 = R.id.tvPresensiSwafoto;
                                TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvPresensiSwafoto);
                                if (textView2 != null) {
                                    this.f4599C0 = new w((ConstraintLayout) inflate, button, textView, textView2, 22);
                                    Dialog dialog = this.v0;
                                    if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                                        window.requestFeature(1);
                                    }
                                    Dialog dialog2 = this.v0;
                                    if (dialog2 != null) {
                                        dialog2.setCanceledOnTouchOutside(false);
                                    }
                                    w wVar = this.f4599C0;
                                    if (wVar != null) {
                                        return (ConstraintLayout) wVar.f2683b;
                                    }
                                    return null;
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
        Timer timer = this.f4601E0;
        if (timer != null) {
            timer.cancel();
        }
        g0().k();
    }

    public final void E() {
        super.E();
        Timer timer = this.f4601E0;
        if (timer != null) {
            timer.cancel();
        }
        this.f4599C0 = null;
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

    public final void M(View view, Bundle bundle) {
        String str;
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                g0().t(C1393f.m(P()));
                w wVar = this.f4599C0;
                if (wVar != null) {
                    TextView textView = (TextView) wVar.f2685d;
                    Bundle bundle2 = this.f23095g;
                    if (bundle2 != null) {
                        str = bundle2.getString("errorMessage");
                    } else {
                        str = null;
                    }
                    textView.setText(String.valueOf(str));
                }
                w wVar2 = this.f4599C0;
                if (wVar2 != null) {
                    ((TextView) wVar2.f2686e).setOnClickListener(new a(this, 0));
                }
                w wVar3 = this.f4599C0;
                if (wVar3 != null) {
                    int i6 = this.f4602F0;
                    int p5 = g0().p();
                    ((Button) wVar3.f2684c).setText("(" + i6 + ") COBA PRESENSI ULANG (" + p5 + "/3)");
                }
                w wVar4 = this.f4599C0;
                if (wVar4 != null) {
                    ((Button) wVar4.f2684c).setOnClickListener(new a(this, 1));
                }
                h hVar = new h(this, 1);
                Timer timer = new Timer(false);
                this.f4601E0 = timer;
                timer.schedule(hVar, 1000, 1000);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final M5.b g0() {
        M5.b bVar = this.f4598B0;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        k.f(dialogInterface, "dialog");
        P().finish();
    }
}
