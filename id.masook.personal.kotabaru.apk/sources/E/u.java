package E;

import B.g;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;

public abstract class u extends c {

    /* renamed from: h  reason: collision with root package name */
    public boolean f897h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f898i;

    public final void e(ConstraintLayout constraintLayout) {
        d(constraintLayout);
    }

    public void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, s.f889b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == 6) {
                    this.f897h = true;
                } else if (index == 22) {
                    this.f898i = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public abstract void j(g gVar, int i6, int i9);

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f897h || this.f898i) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i6 = 0; i6 < this.f689b; i6++) {
                    View view = (View) constraintLayout.f7163a.get(this.f688a[i6]);
                    if (view != null) {
                        if (this.f897h) {
                            view.setVisibility(visibility);
                        }
                        if (this.f898i && elevation > 0.0f) {
                            view.setTranslationZ(view.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    public void setElevation(float f9) {
        super.setElevation(f9);
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            d((ConstraintLayout) parent);
        }
    }

    public void setVisibility(int i6) {
        super.setVisibility(i6);
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            d((ConstraintLayout) parent);
        }
    }
}
