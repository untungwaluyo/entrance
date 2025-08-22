package androidx.fragment.app;

import A1.c;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import r0.C1667a;
import s0.C1689E;
import s0.C1693a;
import s0.C1709q;
import s0.K;
import s0.s;
import s0.z;

public final class FragmentContainerView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f7545a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f7546b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f7547c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f7548d = true;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        String str;
        k.f(context, "context");
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1667a.f22656b, 0, 0);
            if (classAttribute == null) {
                classAttribute = obtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            obtainStyledAttributes.recycle();
            if (classAttribute != null && !isInEditMode()) {
                throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
            }
        }
    }

    public final void a(View view) {
        if (this.f7546b.contains(view)) {
            this.f7545a.add(view);
        }
    }

    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        C1709q qVar;
        k.f(view, "child");
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if (tag instanceof C1709q) {
            qVar = (C1709q) tag;
        } else {
            qVar = null;
        }
        if (qVar != null) {
            super.addView(view, i6, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsetsCompat windowInsetsCompat;
        k.f(windowInsets, "insets");
        WindowInsetsCompat r7 = WindowInsetsCompat.r(windowInsets);
        k.e(r7, "toWindowInsetsCompat(insets)");
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f7547c;
        if (onApplyWindowInsetsListener != null) {
            k.c(onApplyWindowInsetsListener);
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            k.e(onApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            windowInsetsCompat = WindowInsetsCompat.r(onApplyWindowInsets);
        } else {
            windowInsetsCompat = ViewCompat.P(this, r7);
        }
        k.e(windowInsetsCompat, "if (applyWindowInsetsLis…, insetsCompat)\n        }");
        if (!windowInsetsCompat.o()) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                ViewCompat.d(getChildAt(i6), windowInsetsCompat);
            }
        }
        return windowInsets;
    }

    public final void dispatchDraw(Canvas canvas) {
        k.f(canvas, "canvas");
        if (this.f7548d) {
            Iterator it = this.f7545a.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    public final boolean drawChild(Canvas canvas, View view, long j) {
        k.f(canvas, "canvas");
        k.f(view, "child");
        if (this.f7548d) {
            ArrayList arrayList = this.f7545a;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void endViewTransition(View view) {
        k.f(view, "view");
        this.f7546b.remove(view);
        if (this.f7545a.remove(view)) {
            this.f7548d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends C1709q> F getFragment() {
        FragmentActivity fragmentActivity;
        C1709q qVar;
        C1689E e9;
        View view = this;
        while (true) {
            fragmentActivity = null;
            if (view == null) {
                qVar = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            if (tag instanceof C1709q) {
                qVar = (C1709q) tag;
            } else {
                qVar = null;
            }
            if (qVar != null) {
                break;
            }
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        if (qVar == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                } else if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (fragmentActivity != null) {
                e9 = fragmentActivity.n();
            } else {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
        } else if (qVar.v()) {
            e9 = qVar.m();
        } else {
            throw new IllegalStateException("The Fragment " + qVar + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        return e9.B(getId());
    }

    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k.f(windowInsets, "insets");
        return windowInsets;
    }

    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 < childCount) {
                View childAt = getChildAt(childCount);
                k.e(childAt, "view");
                a(childAt);
            } else {
                super.removeAllViewsInLayout();
                return;
            }
        }
    }

    public final void removeView(View view) {
        k.f(view, "view");
        a(view);
        super.removeView(view);
    }

    public final void removeViewAt(int i6) {
        View childAt = getChildAt(i6);
        k.e(childAt, "view");
        a(childAt);
        super.removeViewAt(i6);
    }

    public final void removeViewInLayout(View view) {
        k.f(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    public final void removeViews(int i6, int i9) {
        int i10 = i6 + i9;
        for (int i11 = i6; i11 < i10; i11++) {
            View childAt = getChildAt(i11);
            k.e(childAt, "view");
            a(childAt);
        }
        super.removeViews(i6, i9);
    }

    public final void removeViewsInLayout(int i6, int i9) {
        int i10 = i6 + i9;
        for (int i11 = i6; i11 < i10; i11++) {
            View childAt = getChildAt(i11);
            k.e(childAt, "view");
            a(childAt);
        }
        super.removeViewsInLayout(i6, i9);
    }

    public final void setDrawDisappearingViewsLast(boolean z9) {
        this.f7548d = z9;
    }

    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        k.f(onApplyWindowInsetsListener, "listener");
        this.f7547c = onApplyWindowInsetsListener;
    }

    public final void startViewTransition(View view) {
        k.f(view, "view");
        if (view.getParent() == this) {
            this.f7546b.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, C1689E e9) {
        super(context, attributeSet);
        View view;
        k.f(context, "context");
        k.f(attributeSet, "attrs");
        k.f(e9, "fm");
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1667a.f22656b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id2 = getId();
        C1709q B9 = e9.B(id2);
        if (classAttribute != null && B9 == null) {
            if (id2 == -1) {
                throw new IllegalStateException(c.k("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            z E9 = e9.E();
            context.getClassLoader();
            C1709q a3 = E9.a(classAttribute);
            k.e(a3, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            a3.f23074E = true;
            s sVar = a3.f23107t;
            if ((sVar == null ? null : sVar.f23115a) != null) {
                a3.f23074E = true;
            }
            C1693a aVar = new C1693a(e9);
            aVar.f23002o = true;
            a3.f23075F = this;
            aVar.e(getId(), a3, string, 1);
            if (!aVar.f22995g) {
                aVar.f23003p.z(aVar, true);
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        Iterator it = e9.f22910c.j().iterator();
        while (it.hasNext()) {
            K k2 = (K) it.next();
            C1709q qVar = k2.f22961c;
            if (qVar.x == getId() && (view = qVar.f23076G) != null && view.getParent() == null) {
                qVar.f23075F = this;
                k2.b();
            }
        }
    }
}
