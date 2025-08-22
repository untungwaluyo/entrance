package G3;

import A3.u;
import F2.d;
import H2.k;
import I2.D;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import io.sentry.android.replay.capture.c;
import java.lang.ref.WeakReference;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1423a = 1;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1424b;

    /* renamed from: c  reason: collision with root package name */
    public int f1425c;

    /* renamed from: d  reason: collision with root package name */
    public Object f1426d;

    /* renamed from: e  reason: collision with root package name */
    public Object f1427e;

    public /* synthetic */ h() {
    }

    public h a() {
        boolean z9;
        if (((k) this.f1426d) != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        D.a("execute parameter required", z9);
        return new h(this, (d[]) this.f1427e, this.f1424b, this.f1425c);
    }

    public void b(int i6) {
        switch (this.f1423a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f1427e;
                WeakReference weakReference = sideSheetBehavior.f14126p;
                if (weakReference != null && weakReference.get() != null) {
                    this.f1425c = i6;
                    if (!this.f1424b) {
                        ViewCompat.U((View) sideSheetBehavior.f14126p.get(), (u) this.f1426d);
                        this.f1424b = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f1427e;
                WeakReference weakReference2 = bottomSheetBehavior.f13834U;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f1425c = i6;
                    if (!this.f1424b) {
                        ViewCompat.U((View) bottomSheetBehavior.f13834U.get(), (c) this.f1426d);
                        this.f1424b = true;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public h(h hVar, d[] dVarArr, boolean z9, int i6) {
        this.f1427e = hVar;
        this.f1426d = dVarArr;
        boolean z10 = false;
        if (dVarArr != null && z9) {
            z10 = true;
        }
        this.f1424b = z10;
        this.f1425c = i6;
    }

    public h(SideSheetBehavior sideSheetBehavior) {
        this.f1427e = sideSheetBehavior;
        this.f1426d = new u((Object) this, 1);
    }

    public h(BottomSheetBehavior bottomSheetBehavior) {
        this.f1427e = bottomSheetBehavior;
        this.f1426d = new c(this, 5);
    }
}
