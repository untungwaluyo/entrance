package i;

import V.P;
import V2.n;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.view.ViewCompat;
import com.google.android.gms.internal.measurement.C0540e2;

/* renamed from: i.n  reason: case insensitive filesystem */
public final class C1087n extends C0540e2 {
    public final /* synthetic */ int j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ Object f17330k;

    public /* synthetic */ C1087n(Object obj, int i6) {
        this.j = i6;
        this.f17330k = obj;
    }

    public final void a() {
        switch (this.j) {
            case 0:
                C1097x xVar = ((C1086m) this.f17330k).f17329b;
                xVar.f17405v.setAlpha(1.0f);
                xVar.f17407y.f((P) null);
                xVar.f17407y = null;
                return;
            case 1:
                C1097x xVar2 = (C1097x) this.f17330k;
                xVar2.f17405v.setAlpha(1.0f);
                xVar2.f17407y.f((P) null);
                xVar2.f17407y = null;
                return;
            default:
                n nVar = (n) this.f17330k;
                ((C1097x) nVar.f5931c).f17405v.setVisibility(8);
                C1097x xVar3 = (C1097x) nVar.f5931c;
                PopupWindow popupWindow = xVar3.f17406w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (xVar3.f17405v.getParent() instanceof View) {
                    ViewCompat.Z((View) xVar3.f17405v.getParent());
                }
                xVar3.f17405v.e();
                xVar3.f17407y.f((P) null);
                xVar3.f17407y = null;
                ViewCompat.Z(xVar3.f17363A);
                return;
        }
    }

    public void c() {
        switch (this.j) {
            case 0:
                ((C1086m) this.f17330k).f17329b.f17405v.setVisibility(0);
                return;
            case 1:
                C1097x xVar = (C1097x) this.f17330k;
                xVar.f17405v.setVisibility(0);
                if (xVar.f17405v.getParent() instanceof View) {
                    ViewCompat.Z((View) xVar.f17405v.getParent());
                    return;
                }
                return;
            default:
                return;
        }
    }
}
