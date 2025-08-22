package p;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import g6.V;
import h.C1014a;
import id.masook.personal.kotabaru.R;

public final class d1 implements C1516b0 {

    /* renamed from: a  reason: collision with root package name */
    public final Toolbar f21772a;

    /* renamed from: b  reason: collision with root package name */
    public int f21773b;

    /* renamed from: c  reason: collision with root package name */
    public final View f21774c;

    /* renamed from: d  reason: collision with root package name */
    public Drawable f21775d;

    /* renamed from: e  reason: collision with root package name */
    public Drawable f21776e;

    /* renamed from: f  reason: collision with root package name */
    public final Drawable f21777f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f21778g;

    /* renamed from: h  reason: collision with root package name */
    public CharSequence f21779h;

    /* renamed from: i  reason: collision with root package name */
    public final CharSequence f21780i;
    public CharSequence j;

    /* renamed from: k  reason: collision with root package name */
    public Window.Callback f21781k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f21782l;

    /* renamed from: m  reason: collision with root package name */
    public C1533k f21783m;

    /* renamed from: n  reason: collision with root package name */
    public final int f21784n = 0;

    /* renamed from: o  reason: collision with root package name */
    public final Drawable f21785o;

    public d1(Toolbar toolbar, boolean z9) {
        boolean z10;
        String str;
        Drawable drawable;
        this.f21772a = toolbar;
        this.f21779h = toolbar.getTitle();
        this.f21780i = toolbar.getSubtitle();
        if (this.f21779h != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f21778g = z10;
        this.f21777f = toolbar.getNavigationIcon();
        V X2 = V.X(toolbar.getContext(), (AttributeSet) null, C1014a.f16805a, R.attr.actionBarStyle);
        int i6 = 15;
        this.f21785o = X2.Q(15);
        if (z9) {
            TypedArray typedArray = (TypedArray) X2.f16483c;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                this.f21778g = true;
                this.f21779h = text;
                if ((this.f21773b & 8) != 0) {
                    Toolbar toolbar2 = this.f21772a;
                    toolbar2.setTitle(text);
                    if (this.f21778g) {
                        ViewCompat.e0(toolbar2.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.f21780i = text2;
                if ((this.f21773b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable Q = X2.Q(20);
            if (Q != null) {
                this.f21776e = Q;
                c();
            }
            Drawable Q3 = X2.Q(17);
            if (Q3 != null) {
                this.f21775d = Q3;
                c();
            }
            if (this.f21777f == null && (drawable = this.f21785o) != null) {
                this.f21777f = drawable;
                int i9 = this.f21773b & 4;
                Toolbar toolbar3 = this.f21772a;
                if (i9 != 0) {
                    toolbar3.setNavigationIcon(drawable);
                } else {
                    toolbar3.setNavigationIcon((Drawable) null);
                }
            }
            a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, toolbar, false);
                View view = this.f21774c;
                if (!(view == null || (this.f21773b & 16) == 0)) {
                    toolbar.removeView(view);
                }
                this.f21774c = inflate;
                if (!(inflate == null || (this.f21773b & 16) == 0)) {
                    toolbar.addView(inflate);
                }
                a(this.f21773b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int max = Math.max(dimensionPixelOffset, 0);
                int max2 = Math.max(dimensionPixelOffset2, 0);
                toolbar.d();
                toolbar.f7142t.a(max, max2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = toolbar.getContext();
                toolbar.f7134l = resourceId2;
                AppCompatTextView appCompatTextView = toolbar.f7125b;
                if (appCompatTextView != null) {
                    appCompatTextView.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f7135m = resourceId3;
                AppCompatTextView appCompatTextView2 = toolbar.f7126c;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f21785o = toolbar.getNavigationIcon();
            } else {
                i6 = 11;
            }
            this.f21773b = i6;
        }
        X2.Z();
        if (R.string.abc_action_bar_up_description != this.f21784n) {
            this.f21784n = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i10 = this.f21784n;
                if (i10 == 0) {
                    str = null;
                } else {
                    str = this.f21772a.getContext().getString(i10);
                }
                this.j = str;
                b();
            }
        }
        this.j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new c1(this));
    }

    public final void a(int i6) {
        View view;
        int i9 = this.f21773b ^ i6;
        this.f21773b = i6;
        if (i9 != 0) {
            if ((i9 & 4) != 0) {
                if ((i6 & 4) != 0) {
                    b();
                }
                int i10 = this.f21773b & 4;
                Toolbar toolbar = this.f21772a;
                if (i10 != 0) {
                    Drawable drawable = this.f21777f;
                    if (drawable == null) {
                        drawable = this.f21785o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i9 & 3) != 0) {
                c();
            }
            int i11 = i9 & 8;
            Toolbar toolbar2 = this.f21772a;
            if (i11 != 0) {
                if ((i6 & 8) != 0) {
                    toolbar2.setTitle(this.f21779h);
                    toolbar2.setSubtitle(this.f21780i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i9 & 16) != 0 && (view = this.f21774c) != null) {
                if ((i6 & 16) != 0) {
                    toolbar2.addView(view);
                } else {
                    toolbar2.removeView(view);
                }
            }
        }
    }

    public final void b() {
        if ((this.f21773b & 4) != 0) {
            boolean isEmpty = TextUtils.isEmpty(this.j);
            Toolbar toolbar = this.f21772a;
            if (isEmpty) {
                toolbar.setNavigationContentDescription(this.f21784n);
            } else {
                toolbar.setNavigationContentDescription(this.j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i6 = this.f21773b;
        if ((i6 & 2) == 0) {
            drawable = null;
        } else if ((i6 & 1) != 0) {
            drawable = this.f21776e;
            if (drawable == null) {
                drawable = this.f21775d;
            }
        } else {
            drawable = this.f21775d;
        }
        this.f21772a.setLogo(drawable);
    }
}
