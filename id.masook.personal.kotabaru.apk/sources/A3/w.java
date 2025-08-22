package A3;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatSpinner;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import java.util.ArrayList;
import java.util.Iterator;
import o.B;
import o.d;
import o.e;
import p.A0;
import p.G;
import y3.D;
import y3.s;

public final class w implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f125a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f126b;

    public /* synthetic */ w(Object obj, int i6) {
        this.f125a = i6;
        this.f126b = obj;
    }

    public final void onGlobalLayout() {
        boolean z9;
        boolean z10;
        boolean z11;
        Activity activity;
        Rect rect;
        boolean z12;
        boolean z13;
        boolean z14;
        int i6;
        boolean z15 = false;
        Object obj = this.f126b;
        switch (this.f125a) {
            case 0:
                NavigationView navigationView = (NavigationView) obj;
                int[] iArr = navigationView.f14100l;
                navigationView.getLocationOnScreen(iArr);
                if (iArr[1] == 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                s sVar = navigationView.f14098i;
                if (sVar.x != z9) {
                    sVar.x = z9;
                    if (sVar.f24483b.getChildCount() <= 0 && sVar.x) {
                        i6 = sVar.f24505z;
                    } else {
                        i6 = 0;
                    }
                    NavigationMenuView navigationMenuView = sVar.f24482a;
                    navigationMenuView.setPadding(0, i6, 0, navigationMenuView.getPaddingBottom());
                }
                if (!z9 || !navigationView.f14103o) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                navigationView.setDrawTopInsetForeground(z10);
                int i9 = iArr[0];
                if (i9 == 0 || navigationView.getWidth() + i9 == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                navigationView.setDrawLeftInsetForeground(z11);
                Context context = navigationView.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                if (activity != null) {
                    int i10 = Build.VERSION.SDK_INT;
                    int i11 = D.f24390d;
                    WindowManager windowManager = (WindowManager) activity.getSystemService("window");
                    if (i10 >= 30) {
                        rect = windowManager.getCurrentWindowMetrics().getBounds();
                    } else {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        rect = new Rect();
                        rect.right = point.x;
                        rect.bottom = point.y;
                    }
                    if (rect.height() - navigationView.getHeight() == iArr[1]) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (Color.alpha(activity.getWindow().getNavigationBarColor()) != 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!z12 || !z13 || !navigationView.f14104p) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    navigationView.setDrawBottomInsetForeground(z14);
                    if (rect.width() == iArr[0] || rect.width() - navigationView.getWidth() == iArr[0]) {
                        z15 = true;
                    }
                    navigationView.setDrawRightInsetForeground(z15);
                    return;
                }
                return;
            case 1:
                e eVar = (e) obj;
                if (eVar.a()) {
                    ArrayList arrayList = eVar.f21026h;
                    if (arrayList.size() > 0 && !((d) arrayList.get(0)).f21017a.f21933y) {
                        View view = eVar.f21032o;
                        if (view == null || !view.isShown()) {
                            eVar.dismiss();
                            return;
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((d) it.next()).f21017a.c();
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                B b9 = (B) obj;
                if (b9.a()) {
                    A0 a02 = b9.f20987h;
                    if (!a02.f21933y) {
                        View view2 = b9.f20991m;
                        if (view2 == null || !view2.isShown()) {
                            b9.dismiss();
                            return;
                        } else {
                            a02.c();
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 3:
                AppCompatSpinner appCompatSpinner = (AppCompatSpinner) obj;
                if (!appCompatSpinner.getInternalPopup().a()) {
                    appCompatSpinner.f6972f.l(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = appCompatSpinner.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    return;
                }
                return;
            default:
                G g5 = (G) obj;
                AppCompatSpinner appCompatSpinner2 = g5.f21682H;
                g5.getClass();
                if (!appCompatSpinner2.isAttachedToWindow() || !appCompatSpinner2.getGlobalVisibleRect(g5.f21680F)) {
                    g5.dismiss();
                    return;
                }
                g5.s();
                g5.c();
                return;
        }
    }
}
