package G;

import Z1.g;
import a2.C0260b;
import a2.d;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import x3.i;

public final class f implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1375a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1376b;

    public /* synthetic */ f(Object obj, int i6) {
        this.f1375a = i6;
        this.f1376b = obj;
    }

    public final boolean onPreDraw() {
        int i6;
        switch (this.f1375a) {
            case 0:
                ((CoordinatorLayout) this.f1376b).o(0);
                return true;
            case 1:
                Log.isLoggable("ViewTarget", 2);
                d dVar = (d) ((WeakReference) this.f1376b).get();
                if (dVar == null) {
                    return true;
                }
                ArrayList arrayList = dVar.f6695b;
                if (arrayList.isEmpty()) {
                    return true;
                }
                ImageView imageView = dVar.f6694a;
                int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                int i9 = 0;
                if (layoutParams != null) {
                    i6 = layoutParams.width;
                } else {
                    i6 = 0;
                }
                int a3 = dVar.a(imageView.getWidth(), i6, paddingRight);
                int paddingBottom = imageView.getPaddingBottom() + imageView.getPaddingTop();
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if (layoutParams2 != null) {
                    i9 = layoutParams2.height;
                }
                int a7 = dVar.a(imageView.getHeight(), i9, paddingBottom);
                if (a3 <= 0 && a3 != Integer.MIN_VALUE) {
                    return true;
                }
                if (a7 <= 0 && a7 != Integer.MIN_VALUE) {
                    return true;
                }
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    ((g) ((C0260b) it.next())).m(a3, a7);
                }
                ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(dVar.f6696c);
                }
                dVar.f6696c = null;
                arrayList.clear();
                return true;
            default:
                i iVar = (i) this.f1376b;
                float rotation = iVar.f24140v.getRotation();
                if (iVar.f24133o == rotation) {
                    return true;
                }
                iVar.f24133o = rotation;
                iVar.q();
                return true;
        }
    }

    public f(d dVar) {
        this.f1375a = 1;
        this.f1376b = new WeakReference(dVar);
    }
}
