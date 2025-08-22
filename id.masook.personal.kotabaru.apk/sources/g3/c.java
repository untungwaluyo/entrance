package G3;

import L.b;
import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1411a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1412b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1413c;

    public /* synthetic */ c(Object obj, int i6, int i9) {
        this.f1411a = i9;
        this.f1413c = obj;
        this.f1412b = i6;
    }

    public final void run() {
        switch (this.f1411a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f1413c;
                View view = (View) sideSheetBehavior.f14126p.get();
                if (view != null) {
                    sideSheetBehavior.y(view, this.f1412b, false);
                    return;
                }
                return;
            default:
                ((b) this.f1413c).h(this.f1412b);
                return;
        }
    }
}
