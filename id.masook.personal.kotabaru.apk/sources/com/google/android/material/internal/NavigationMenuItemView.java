package com.google.android.material.internal;

import K5.e;
import L.l;
import Y.k;
import a1.C0258e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.d;
import id.masook.personal.kotabaru.R;
import o.m;
import o.x;
import p.C1544p0;
import y3.C1878e;

public class NavigationMenuItemView extends C1878e implements x {

    /* renamed from: G  reason: collision with root package name */
    public static final int[] f14084G = {16842912};

    /* renamed from: A  reason: collision with root package name */
    public FrameLayout f14085A;

    /* renamed from: B  reason: collision with root package name */
    public m f14086B;

    /* renamed from: C  reason: collision with root package name */
    public ColorStateList f14087C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f14088D;

    /* renamed from: E  reason: collision with root package name */
    public Drawable f14089E;

    /* renamed from: F  reason: collision with root package name */
    public final C0258e f14090F;

    /* renamed from: v  reason: collision with root package name */
    public int f14091v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f14092w;
    public boolean x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f14093y = true;

    /* renamed from: z  reason: collision with root package name */
    public final CheckedTextView f14094z;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0258e eVar = new C0258e(this, 4);
        this.f14090F = eVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(R.layout.design_navigation_menu_item, this, true);
        setIconSize(context.getResources().getDimensionPixelSize(R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(R.id.design_menu_item_text);
        this.f14094z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        ViewCompat.b0(checkedTextView, eVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f14085A == null) {
                this.f14085A = (FrameLayout) ((ViewStub) findViewById(R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f14085A.removeAllViews();
            this.f14085A.addView(view);
        }
    }

    public final void a(m mVar) {
        int i6;
        StateListDrawable stateListDrawable;
        this.f14086B = mVar;
        int i9 = mVar.f21086a;
        if (i9 > 0) {
            setId(i9);
        }
        if (mVar.isVisible()) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        setVisibility(i6);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f14084G, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            ViewCompat.f0(this, stateListDrawable);
        }
        setCheckable(mVar.isCheckable());
        setChecked(mVar.isChecked());
        setEnabled(mVar.isEnabled());
        setTitle(mVar.f21090e);
        setIcon(mVar.getIcon());
        setActionView(mVar.getActionView());
        setContentDescription(mVar.f21101q);
        e.x(this, mVar.f21102r);
        m mVar2 = this.f14086B;
        CharSequence charSequence = mVar2.f21090e;
        CheckedTextView checkedTextView = this.f14094z;
        if (charSequence == null && mVar2.getIcon() == null && this.f14086B.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f14085A;
            if (frameLayout != null) {
                C1544p0 p0Var = (C1544p0) frameLayout.getLayoutParams();
                p0Var.width = -1;
                this.f14085A.setLayoutParams(p0Var);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f14085A;
        if (frameLayout2 != null) {
            C1544p0 p0Var2 = (C1544p0) frameLayout2.getLayoutParams();
            p0Var2.width = -2;
            this.f14085A.setLayoutParams(p0Var2);
        }
    }

    public m getItemData() {
        return this.f14086B;
    }

    public final int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 1);
        m mVar = this.f14086B;
        if (mVar != null && mVar.isCheckable() && this.f14086B.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f14084G);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z9) {
        refreshDrawableState();
        if (this.x != z9) {
            this.x = z9;
            this.f14090F.sendAccessibilityEvent(this.f14094z, 2048);
        }
    }

    public void setChecked(boolean z9) {
        int i6;
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f14094z;
        checkedTextView.setChecked(z9);
        Typeface typeface = checkedTextView.getTypeface();
        if (!z9 || !this.f14093y) {
            i6 = 0;
        } else {
            i6 = 1;
        }
        checkedTextView.setTypeface(typeface, i6);
    }

    public void setHorizontalPadding(int i6) {
        setPadding(i6, getPaddingTop(), i6, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f14088D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = d.H(drawable).mutate();
                drawable.setTintList(this.f14087C);
            }
            int i6 = this.f14091v;
            drawable.setBounds(0, 0, i6, i6);
        } else if (this.f14092w) {
            if (this.f14089E == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = l.f3655a;
                Drawable drawable2 = resources.getDrawable(R.drawable.navigation_empty_icon, theme);
                this.f14089E = drawable2;
                if (drawable2 != null) {
                    int i9 = this.f14091v;
                    drawable2.setBounds(0, 0, i9, i9);
                }
            }
            drawable = this.f14089E;
        }
        k.j(this.f14094z, drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setIconPadding(int i6) {
        this.f14094z.setCompoundDrawablePadding(i6);
    }

    public void setIconSize(int i6) {
        this.f14091v = i6;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        boolean z9;
        this.f14087C = colorStateList;
        if (colorStateList != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f14088D = z9;
        m mVar = this.f14086B;
        if (mVar != null) {
            setIcon(mVar.getIcon());
        }
    }

    public void setMaxLines(int i6) {
        this.f14094z.setMaxLines(i6);
    }

    public void setNeedsEmptyIcon(boolean z9) {
        this.f14092w = z9;
    }

    public void setTextAppearance(int i6) {
        k.o(this.f14094z, i6);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f14094z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f14094z.setText(charSequence);
    }
}
