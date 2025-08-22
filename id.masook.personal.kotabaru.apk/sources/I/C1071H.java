package i;

import V2.n;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.core.view.ViewCompat;
import com.google.android.gms.internal.measurement.C0540e2;

/* renamed from: i.H  reason: case insensitive filesystem */
public final class C1071H extends C0540e2 {
    public final /* synthetic */ int j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ C1073J f17244k;

    public /* synthetic */ C1071H(C1073J j5, int i6) {
        this.j = i6;
        this.f17244k = j5;
    }

    public final void a() {
        View view;
        switch (this.j) {
            case 0:
                C1073J j5 = this.f17244k;
                if (j5.f17265p && (view = j5.f17258h) != null) {
                    view.setTranslationY(0.0f);
                    j5.f17255e.setTranslationY(0.0f);
                }
                j5.f17255e.setVisibility(8);
                j5.f17255e.setTransitioning(false);
                j5.f17269t = null;
                n nVar = j5.f17261l;
                if (nVar != null) {
                    nVar.r(j5.f17260k);
                    j5.f17260k = null;
                    j5.f17261l = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = j5.f17254d;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.Z(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                C1073J j9 = this.f17244k;
                j9.f17269t = null;
                j9.f17255e.requestLayout();
                return;
        }
    }
}
