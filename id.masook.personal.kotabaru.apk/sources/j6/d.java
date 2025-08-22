package J6;

import M5.b;
import V2.n;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.gms.internal.measurement.C0540e2;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import x5.C1843b;

public final class d extends C1843b {

    /* renamed from: W  reason: collision with root package name */
    public b f3179W;

    /* renamed from: X  reason: collision with root package name */
    public n f3180X;

    /* renamed from: Y  reason: collision with root package name */
    public boolean f3181Y;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_onboarding_step3, viewGroup, false);
        int i6 = R.id.btnSelengkapnya;
        Button button = (Button) C0540e2.n(inflate, R.id.btnSelengkapnya);
        if (button != null) {
            i6 = R.id.ivImageGuid;
            if (((ImageView) C0540e2.n(inflate, R.id.ivImageGuid)) != null) {
                i6 = R.id.tvGuidanceContent;
                if (((TextView) C0540e2.n(inflate, R.id.tvGuidanceContent)) != null) {
                    i6 = R.id.tvGuidanceTitle;
                    if (((TextView) C0540e2.n(inflate, R.id.tvGuidanceTitle)) != null) {
                        i6 = R.id.tvSelengkapnyaOnboarding;
                        TextView textView = (TextView) C0540e2.n(inflate, R.id.tvSelengkapnyaOnboarding);
                        if (textView != null) {
                            ScrollView scrollView = (ScrollView) inflate;
                            this.f3180X = new n((ViewGroup) scrollView, (View) button, (View) textView, 20);
                            k.e(scrollView, "getRoot(...)");
                            return scrollView;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final void E() {
        this.f23074E = true;
        this.f3180X = null;
    }

    public final void M(View view, Bundle bundle) {
        k.f(view, "view");
        n nVar = this.f3180X;
        k.c(nVar);
        ((Button) nVar.f5930b).setOnClickListener(new c(this, 0));
        n nVar2 = this.f3180X;
        k.c(nVar2);
        ((TextView) nVar2.f5931c).setOnClickListener(new c(this, 1));
    }
}
