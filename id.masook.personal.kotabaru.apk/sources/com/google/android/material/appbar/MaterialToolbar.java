package com.google.android.material.appbar;

import F3.g;
import G.h;
import M3.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.datastore.preferences.protobuf.i0;
import com.bumptech.glide.d;
import g3.C0975a;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Collections;
import o.k;
import y3.D;

public class MaterialToolbar extends Toolbar {

    /* renamed from: r0  reason: collision with root package name */
    public static final ImageView.ScaleType[] f13767r0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: U  reason: collision with root package name */
    public Integer f13768U;

    /* renamed from: V  reason: collision with root package name */
    public boolean f13769V;

    /* renamed from: W  reason: collision with root package name */
    public boolean f13770W;

    /* renamed from: p0  reason: collision with root package name */
    public ImageView.ScaleType f13771p0;

    /* renamed from: q0  reason: collision with root package name */
    public Boolean f13772q0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.toolbarStyle, 2131887232), attributeSet, R.attr.toolbarStyle);
        ColorStateList colorStateList;
        Context context2 = getContext();
        TypedArray h5 = D.h(context2, attributeSet, C0975a.f16342z, R.attr.toolbarStyle, 2131887232, new int[0]);
        if (h5.hasValue(2)) {
            setNavigationIconTint(h5.getColor(2, -1));
        }
        this.f13769V = h5.getBoolean(4, false);
        this.f13770W = h5.getBoolean(3, false);
        int i6 = h5.getInt(1, -1);
        if (i6 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f13767r0;
            if (i6 < scaleTypeArr.length) {
                this.f13771p0 = scaleTypeArr[i6];
            }
        }
        if (h5.hasValue(0)) {
            this.f13772q0 = Boolean.valueOf(h5.getBoolean(0, false));
        }
        h5.recycle();
        Drawable background = getBackground();
        if (background == null) {
            colorStateList = ColorStateList.valueOf(0);
        } else {
            colorStateList = i0.j(background);
        }
        if (colorStateList != null) {
            g gVar = new g();
            gVar.l(colorStateList);
            gVar.j(context2);
            gVar.k(ViewCompat.n(this));
            ViewCompat.f0(this, gVar);
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f13771p0;
    }

    public Integer getNavigationIconTint() {
        return this.f13768U;
    }

    public final void m(int i6) {
        Menu menu = getMenu();
        boolean z9 = menu instanceof k;
        if (z9) {
            ((k) menu).y();
        }
        super.m(i6);
        if (z9) {
            ((k) menu).x();
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i0.w(this);
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        ImageView imageView;
        Drawable drawable;
        TextView textView;
        TextView textView2;
        super.onLayout(z9, i6, i9, i10, i11);
        int i12 = 0;
        ImageView imageView2 = null;
        if (this.f13769V || this.f13770W) {
            ArrayList f9 = D.f(this, getTitle());
            boolean isEmpty = f9.isEmpty();
            h hVar = D.f24389c;
            if (isEmpty) {
                textView = null;
            } else {
                textView = (TextView) Collections.min(f9, hVar);
            }
            ArrayList f10 = D.f(this, getSubtitle());
            if (f10.isEmpty()) {
                textView2 = null;
            } else {
                textView2 = (TextView) Collections.max(f10, hVar);
            }
            if (!(textView == null && textView2 == null)) {
                int measuredWidth = getMeasuredWidth();
                int i13 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i14 = 0; i14 < getChildCount(); i14++) {
                    View childAt = getChildAt(i14);
                    if (!(childAt.getVisibility() == 8 || childAt == textView || childAt == textView2)) {
                        if (childAt.getRight() < i13 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i13 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.f13769V && textView != null) {
                    x(textView, pair);
                }
                if (this.f13770W && textView2 != null) {
                    x(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            while (true) {
                if (i12 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i12);
                if ((childAt2 instanceof ImageView) && (drawable = imageView.getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = (ImageView) childAt2;
                    break;
                }
                i12++;
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.f13772q0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f13771p0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    public void setElevation(float f9) {
        super.setElevation(f9);
        i0.t(this, f9);
    }

    public void setLogoAdjustViewBounds(boolean z9) {
        Boolean bool = this.f13772q0;
        if (bool == null || bool.booleanValue() != z9) {
            this.f13772q0 = Boolean.valueOf(z9);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f13771p0 != scaleType) {
            this.f13771p0 = scaleType;
            requestLayout();
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (!(drawable == null || this.f13768U == null)) {
            drawable = d.H(drawable.mutate());
            drawable.setTint(this.f13768U.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i6) {
        this.f13768U = Integer.valueOf(i6);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z9) {
        if (this.f13770W != z9) {
            this.f13770W = z9;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z9) {
        if (this.f13769V != z9) {
            this.f13769V = z9;
            requestLayout();
        }
    }

    public final void x(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i6 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i9 = measuredWidth2 + i6;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i6, 0), Math.max(i9 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i6 += max;
            i9 -= max;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i9 - i6, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i6, textView.getTop(), i9, textView.getBottom());
    }
}
