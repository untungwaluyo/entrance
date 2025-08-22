package androidx.appcompat.widget;

import A3.k;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import h.C1014a;
import id.masook.personal.kotabaru.R;
import n.C1424a;
import o.y;
import p.C1513a;
import p.C1523f;
import p.C1533k;
import p.l1;
import w.C1807a;

public class ActionBarContextView extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    public final C1513a f6882a = new C1513a(this);

    /* renamed from: b  reason: collision with root package name */
    public final Context f6883b;

    /* renamed from: c  reason: collision with root package name */
    public ActionMenuView f6884c;

    /* renamed from: d  reason: collision with root package name */
    public C1533k f6885d;

    /* renamed from: e  reason: collision with root package name */
    public int f6886e;

    /* renamed from: f  reason: collision with root package name */
    public ViewPropertyAnimatorCompat f6887f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6888g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f6889h;

    /* renamed from: i  reason: collision with root package name */
    public CharSequence f6890i;
    public CharSequence j;

    /* renamed from: k  reason: collision with root package name */
    public View f6891k;

    /* renamed from: l  reason: collision with root package name */
    public View f6892l;

    /* renamed from: m  reason: collision with root package name */
    public View f6893m;

    /* renamed from: n  reason: collision with root package name */
    public LinearLayout f6894n;

    /* renamed from: o  reason: collision with root package name */
    public TextView f6895o;

    /* renamed from: p  reason: collision with root package name */
    public TextView f6896p;

    /* renamed from: q  reason: collision with root package name */
    public final int f6897q;

    /* renamed from: r  reason: collision with root package name */
    public final int f6898r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f6899s;

    /* renamed from: t  reason: collision with root package name */
    public final int f6900t;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.actionModeStyle);
        Drawable drawable;
        int resourceId;
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f6883b = context;
        } else {
            this.f6883b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1014a.f16808d, R.attr.actionModeStyle, 0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = obtainStyledAttributes.getDrawable(0);
        } else {
            drawable = C1807a.n(context, resourceId);
        }
        setBackground(drawable);
        this.f6897q = obtainStyledAttributes.getResourceId(5, 0);
        this.f6898r = obtainStyledAttributes.getResourceId(4, 0);
        this.f6886e = obtainStyledAttributes.getLayoutDimension(3, 0);
        this.f6900t = obtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        obtainStyledAttributes.recycle();
    }

    public static int f(View view, int i6, int i9) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), i9);
        return Math.max(0, i6 - view.getMeasuredWidth());
    }

    public static int g(int i6, int i9, int i10, View view, boolean z9) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = ((i10 - measuredHeight) / 2) + i9;
        if (z9) {
            view.layout(i6 - measuredWidth, i11, i6, measuredHeight + i11);
        } else {
            view.layout(i6, i11, i6 + measuredWidth, measuredHeight + i11);
        }
        if (z9) {
            return -measuredWidth;
        }
        return measuredWidth;
    }

    public final void c(C1424a aVar) {
        View view = this.f6891k;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f6900t, this, false);
            this.f6891k = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f6891k);
        }
        View findViewById = this.f6891k.findViewById(R.id.action_mode_close_button);
        this.f6892l = findViewById;
        findViewById.setOnClickListener(new k(aVar, 6));
        o.k c9 = aVar.c();
        C1533k kVar = this.f6885d;
        if (kVar != null) {
            kVar.c();
            C1523f fVar = kVar.f21842u;
            if (fVar != null && fVar.b()) {
                fVar.f21130i.dismiss();
            }
        }
        C1533k kVar2 = new C1533k(getContext());
        this.f6885d = kVar2;
        kVar2.f21834m = true;
        kVar2.f21835n = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        c9.b(this.f6885d, this.f6883b);
        C1533k kVar3 = this.f6885d;
        y yVar = kVar3.f21830h;
        if (yVar == null) {
            y yVar2 = (y) kVar3.f21826d.inflate(kVar3.f21828f, this, false);
            kVar3.f21830h = yVar2;
            yVar2.c(kVar3.f21825c);
            kVar3.e(true);
        }
        y yVar3 = kVar3.f21830h;
        if (yVar != yVar3) {
            ((ActionMenuView) yVar3).setPresenter(kVar3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) yVar3;
        this.f6884c = actionMenuView;
        actionMenuView.setBackground((Drawable) null);
        addView(this.f6884c, layoutParams);
    }

    public final void d() {
        int i6;
        if (this.f6894n == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f6894n = linearLayout;
            this.f6895o = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f6896p = (TextView) this.f6894n.findViewById(R.id.action_bar_subtitle);
            int i9 = this.f6897q;
            if (i9 != 0) {
                this.f6895o.setTextAppearance(getContext(), i9);
            }
            int i10 = this.f6898r;
            if (i10 != 0) {
                this.f6896p.setTextAppearance(getContext(), i10);
            }
        }
        this.f6895o.setText(this.f6890i);
        this.f6896p.setText(this.j);
        boolean isEmpty = TextUtils.isEmpty(this.f6890i);
        boolean isEmpty2 = TextUtils.isEmpty(this.j);
        TextView textView = this.f6896p;
        int i11 = 8;
        if (!isEmpty2) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        textView.setVisibility(i6);
        LinearLayout linearLayout2 = this.f6894n;
        if (!isEmpty || !isEmpty2) {
            i11 = 0;
        }
        linearLayout2.setVisibility(i11);
        if (this.f6894n.getParent() == null) {
            addView(this.f6894n);
        }
    }

    public final void e() {
        removeAllViews();
        this.f6893m = null;
        this.f6884c = null;
        this.f6885d = null;
        View view = this.f6892l;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) null);
        }
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        if (this.f6887f != null) {
            return this.f6882a.f21757b;
        }
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f6886e;
    }

    public CharSequence getSubtitle() {
        return this.j;
    }

    public CharSequence getTitle() {
        return this.f6890i;
    }

    /* renamed from: h */
    public final void setVisibility(int i6) {
        if (i6 != getVisibility()) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f6887f;
            if (viewPropertyAnimatorCompat != null) {
                viewPropertyAnimatorCompat.b();
            }
            super.setVisibility(i6);
        }
    }

    public final ViewPropertyAnimatorCompat i(int i6, long j5) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f6887f;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.b();
        }
        C1513a aVar = this.f6882a;
        if (i6 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            ViewPropertyAnimatorCompat a3 = ViewCompat.b(this).a(1.0f);
            a3.d(j5);
            ((ActionBarContextView) aVar.f21758c).f6887f = a3;
            aVar.f21757b = i6;
            a3.f(aVar);
            return a3;
        }
        ViewPropertyAnimatorCompat a7 = ViewCompat.b(this).a(0.0f);
        a7.d(j5);
        ((ActionBarContextView) aVar.f21758c).f6887f = a7;
        aVar.f21757b = i6;
        a7.f(aVar);
        return a7;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        int i6;
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes((AttributeSet) null, C1014a.f16805a, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        C1533k kVar = this.f6885d;
        if (kVar != null) {
            Configuration configuration2 = kVar.f21824b.getResources().getConfiguration();
            int i9 = configuration2.screenWidthDp;
            int i10 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i9 > 600 || ((i9 > 960 && i10 > 720) || (i9 > 720 && i10 > 960))) {
                i6 = 5;
            } else if (i9 >= 500 || ((i9 > 640 && i10 > 480) || (i9 > 480 && i10 > 640))) {
                i6 = 4;
            } else if (i9 >= 360) {
                i6 = 3;
            } else {
                i6 = 2;
            }
            kVar.f21838q = i6;
            o.k kVar2 = kVar.f21825c;
            if (kVar2 != null) {
                kVar2.p(true);
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1533k kVar = this.f6885d;
        if (kVar != null) {
            kVar.c();
            C1523f fVar = this.f6885d.f21842u;
            if (fVar != null && fVar.b()) {
                fVar.f21130i.dismiss();
            }
        }
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f6889h = false;
        }
        if (!this.f6889h) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f6889h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f6889h = false;
        }
        return true;
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        boolean z10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z11 = l1.f21858a;
        if (getLayoutDirection() == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i12 = (i10 - i6) - getPaddingRight();
        } else {
            i12 = getPaddingLeft();
        }
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i11 - i9) - getPaddingTop()) - getPaddingBottom();
        View view = this.f6891k;
        if (!(view == null || view.getVisibility() == 8)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f6891k.getLayoutParams();
            if (z10) {
                i14 = marginLayoutParams.rightMargin;
            } else {
                i14 = marginLayoutParams.leftMargin;
            }
            if (z10) {
                i15 = marginLayoutParams.leftMargin;
            } else {
                i15 = marginLayoutParams.rightMargin;
            }
            if (z10) {
                i16 = i12 - i14;
            } else {
                i16 = i12 + i14;
            }
            int g5 = g(i16, paddingTop, paddingTop2, this.f6891k, z10) + i16;
            if (z10) {
                i17 = g5 - i15;
            } else {
                i17 = g5 + i15;
            }
            i12 = i17;
        }
        LinearLayout linearLayout = this.f6894n;
        if (!(linearLayout == null || this.f6893m != null || linearLayout.getVisibility() == 8)) {
            i12 += g(i12, paddingTop, paddingTop2, this.f6894n, z10);
        }
        View view2 = this.f6893m;
        if (view2 != null) {
            g(i12, paddingTop, paddingTop2, view2, z10);
        }
        if (z10) {
            i13 = getPaddingLeft();
        } else {
            i13 = (i10 - i6) - getPaddingRight();
        }
        ActionMenuView actionMenuView = this.f6884c;
        if (actionMenuView != null) {
            g(i13, paddingTop, paddingTop2, actionMenuView, !z10);
        }
    }

    public final void onMeasure(int i6, int i9) {
        int i10;
        boolean z9;
        int i11;
        int i12 = 1073741824;
        if (View.MeasureSpec.getMode(i6) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        } else if (View.MeasureSpec.getMode(i9) != 0) {
            int size = View.MeasureSpec.getSize(i6);
            int i13 = this.f6886e;
            if (i13 <= 0) {
                i13 = View.MeasureSpec.getSize(i9);
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i14 = i13 - paddingBottom;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE);
            View view = this.f6891k;
            if (view != null) {
                int f9 = f(view, paddingLeft, makeMeasureSpec);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f6891k.getLayoutParams();
                paddingLeft = f9 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            ActionMenuView actionMenuView = this.f6884c;
            if (actionMenuView != null && actionMenuView.getParent() == this) {
                paddingLeft = f(this.f6884c, paddingLeft, makeMeasureSpec);
            }
            LinearLayout linearLayout = this.f6894n;
            if (linearLayout != null && this.f6893m == null) {
                if (this.f6899s) {
                    this.f6894n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f6894n.getMeasuredWidth();
                    if (measuredWidth <= paddingLeft) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        paddingLeft -= measuredWidth;
                    }
                    LinearLayout linearLayout2 = this.f6894n;
                    if (z9) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                    linearLayout2.setVisibility(i11);
                } else {
                    paddingLeft = f(linearLayout, paddingLeft, makeMeasureSpec);
                }
            }
            View view2 = this.f6893m;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i15 = layoutParams.width;
                if (i15 != -2) {
                    i10 = 1073741824;
                } else {
                    i10 = Integer.MIN_VALUE;
                }
                if (i15 >= 0) {
                    paddingLeft = Math.min(i15, paddingLeft);
                }
                int i16 = layoutParams.height;
                if (i16 == -2) {
                    i12 = Integer.MIN_VALUE;
                }
                if (i16 >= 0) {
                    i14 = Math.min(i16, i14);
                }
                this.f6893m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i10), View.MeasureSpec.makeMeasureSpec(i14, i12));
            }
            if (this.f6886e <= 0) {
                int childCount = getChildCount();
                int i17 = 0;
                for (int i18 = 0; i18 < childCount; i18++) {
                    int measuredHeight = getChildAt(i18).getMeasuredHeight() + paddingBottom;
                    if (measuredHeight > i17) {
                        i17 = measuredHeight;
                    }
                }
                setMeasuredDimension(size, i17);
                return;
            }
            setMeasuredDimension(size, i13);
        } else {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f6888g = false;
        }
        if (!this.f6888g) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f6888g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f6888g = false;
        }
        return true;
    }

    public void setContentHeight(int i6) {
        this.f6886e = i6;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f6893m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f6893m = view;
        if (!(view == null || (linearLayout = this.f6894n) == null)) {
            removeView(linearLayout);
            this.f6894n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.j = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f6890i = charSequence;
        d();
        ViewCompat.e0(this, charSequence);
    }

    public void setTitleOptional(boolean z9) {
        if (z9 != this.f6899s) {
            requestLayout();
        }
        this.f6899s = z9;
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
