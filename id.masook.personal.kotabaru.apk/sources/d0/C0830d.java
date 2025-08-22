package d0;

import android.view.View;
import androidx.core.view.ViewCompat;
import id.masook.personal.kotabaru.R;

/* renamed from: d0.d  reason: case insensitive filesystem */
public final class C0830d implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15535a;

    public /* synthetic */ C0830d(int i6) {
        this.f15535a = i6;
    }

    public final void onViewAttachedToWindow(View view) {
        g gVar;
        switch (this.f15535a) {
            case 0:
                if (view != null) {
                    gVar = (g) view.getTag(R.id.dataBinding);
                } else {
                    gVar = null;
                }
                gVar.f15542f.run();
                view.removeOnAttachStateChangeListener(this);
                return;
            default:
                view.removeOnAttachStateChangeListener(this);
                ViewCompat.Z(view);
                return;
        }
    }

    public final void onViewDetachedFromWindow(View view) {
        int i6 = this.f15535a;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
