package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import h.C1014a;
import java.lang.ref.WeakReference;
import p.j1;

public final class ViewStubCompat extends View {

    /* renamed from: a  reason: collision with root package name */
    public int f7148a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f7149b;

    /* renamed from: c  reason: collision with root package name */
    public WeakReference f7150c;

    /* renamed from: d  reason: collision with root package name */
    public LayoutInflater f7151d;

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1014a.f16804C, 0, 0);
        this.f7149b = obtainStyledAttributes.getResourceId(2, -1);
        this.f7148a = obtainStyledAttributes.getResourceId(1, 0);
        setId(obtainStyledAttributes.getResourceId(0, -1));
        obtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    public final View a() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        } else if (this.f7148a != 0) {
            ViewGroup viewGroup = (ViewGroup) parent;
            LayoutInflater layoutInflater = this.f7151d;
            if (layoutInflater == null) {
                layoutInflater = LayoutInflater.from(getContext());
            }
            View inflate = layoutInflater.inflate(this.f7148a, viewGroup, false);
            int i6 = this.f7149b;
            if (i6 != -1) {
                inflate.setId(i6);
            }
            int indexOfChild = viewGroup.indexOfChild(this);
            viewGroup.removeViewInLayout(this);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                viewGroup.addView(inflate, indexOfChild, layoutParams);
            } else {
                viewGroup.addView(inflate, indexOfChild);
            }
            this.f7150c = new WeakReference(inflate);
            return inflate;
        } else {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
    }

    public final void dispatchDraw(Canvas canvas) {
    }

    public final void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f7149b;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f7151d;
    }

    public int getLayoutResource() {
        return this.f7148a;
    }

    public final void onMeasure(int i6, int i9) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i6) {
        this.f7149b = i6;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f7151d = layoutInflater;
    }

    public void setLayoutResource(int i6) {
        this.f7148a = i6;
    }

    public void setVisibility(int i6) {
        WeakReference weakReference = this.f7150c;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (view != null) {
                view.setVisibility(i6);
                return;
            }
            throw new IllegalStateException("setVisibility called on un-referenced view");
        }
        super.setVisibility(i6);
        if (i6 == 0 || i6 == 4) {
            a();
        }
    }

    public void setOnInflateListener(j1 j1Var) {
    }
}
