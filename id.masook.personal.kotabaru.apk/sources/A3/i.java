package A3;

import D3.d;
import F3.e;
import V.C0207q;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import j3.C1288a;
import l1.C1393f;
import m3.C1411a;
import o.m;
import o.x;

public abstract class i extends FrameLayout implements x {

    /* renamed from: G  reason: collision with root package name */
    public static final int[] f41G = {16842912};

    /* renamed from: H  reason: collision with root package name */
    public static final e f42H = new e(1);

    /* renamed from: I  reason: collision with root package name */
    public static final h f43I = new e(1);

    /* renamed from: A  reason: collision with root package name */
    public boolean f44A = false;

    /* renamed from: B  reason: collision with root package name */
    public int f45B = 0;

    /* renamed from: C  reason: collision with root package name */
    public int f46C = 0;

    /* renamed from: D  reason: collision with root package name */
    public boolean f47D = false;

    /* renamed from: E  reason: collision with root package name */
    public int f48E = 0;

    /* renamed from: F  reason: collision with root package name */
    public C1288a f49F;

    /* renamed from: a  reason: collision with root package name */
    public boolean f50a = false;

    /* renamed from: b  reason: collision with root package name */
    public ColorStateList f51b;

    /* renamed from: c  reason: collision with root package name */
    public Drawable f52c;

    /* renamed from: d  reason: collision with root package name */
    public int f53d;

    /* renamed from: e  reason: collision with root package name */
    public int f54e;

    /* renamed from: f  reason: collision with root package name */
    public int f55f;

    /* renamed from: g  reason: collision with root package name */
    public float f56g;

    /* renamed from: h  reason: collision with root package name */
    public float f57h;

    /* renamed from: i  reason: collision with root package name */
    public float f58i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f59k;

    /* renamed from: l  reason: collision with root package name */
    public final FrameLayout f60l;

    /* renamed from: m  reason: collision with root package name */
    public final View f61m;

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f62n;

    /* renamed from: o  reason: collision with root package name */
    public final ViewGroup f63o;

    /* renamed from: p  reason: collision with root package name */
    public final TextView f64p;

    /* renamed from: q  reason: collision with root package name */
    public final TextView f65q;

    /* renamed from: r  reason: collision with root package name */
    public int f66r = -1;

    /* renamed from: s  reason: collision with root package name */
    public int f67s = 0;

    /* renamed from: t  reason: collision with root package name */
    public m f68t;

    /* renamed from: u  reason: collision with root package name */
    public ColorStateList f69u;

    /* renamed from: v  reason: collision with root package name */
    public Drawable f70v;

    /* renamed from: w  reason: collision with root package name */
    public Drawable f71w;
    public ValueAnimator x;

    /* renamed from: y  reason: collision with root package name */
    public e f72y = f42H;

    /* renamed from: z  reason: collision with root package name */
    public float f73z = 0.0f;

    public i(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(getItemLayoutResId(), this, true);
        this.f60l = (FrameLayout) findViewById(R.id.navigation_bar_item_icon_container);
        this.f61m = findViewById(R.id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(R.id.navigation_bar_item_icon_view);
        this.f62n = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.navigation_bar_item_labels_group);
        this.f63o = viewGroup;
        TextView textView = (TextView) findViewById(R.id.navigation_bar_item_small_label_view);
        this.f64p = textView;
        TextView textView2 = (TextView) findViewById(R.id.navigation_bar_item_large_label_view);
        this.f65q = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f53d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f54e = viewGroup.getPaddingBottom();
        this.f55f = getResources().getDimensionPixelSize(R.dimen.m3_navigation_item_active_indicator_label_padding);
        ViewCompat.j0(textView, 2);
        ViewCompat.j0(textView2, 2);
        setFocusable(true);
        b(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new e((C1411a) this, 0));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void f(android.widget.TextView r4, int r5) {
        /*
            Y.k.o(r4, r5)
            android.content.Context r0 = r4.getContext()
            r1 = 0
            if (r5 != 0) goto L_0x000c
        L_0x000a:
            r5 = 0
            goto L_0x0058
        L_0x000c:
            int[] r2 = g3.C0975a.f16315K
            android.content.res.TypedArray r5 = r0.obtainStyledAttributes(r5, r2)
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            boolean r3 = r5.getValue(r1, r2)
            r5.recycle()
            if (r3 != 0) goto L_0x0021
            goto L_0x000a
        L_0x0021:
            int r5 = android.os.Build.VERSION.SDK_INT
            r3 = 22
            if (r5 < r3) goto L_0x002c
            int r5 = r2.getComplexUnit()
            goto L_0x0030
        L_0x002c:
            int r5 = r2.data
            r5 = r5 & 15
        L_0x0030:
            r3 = 2
            if (r5 != r3) goto L_0x004a
            int r5 = r2.data
            float r5 = android.util.TypedValue.complexToFloat(r5)
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r5 = r5 * r0
            int r5 = java.lang.Math.round(r5)
            goto L_0x0058
        L_0x004a:
            int r5 = r2.data
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r5 = android.util.TypedValue.complexToDimensionPixelSize(r5, r0)
        L_0x0058:
            if (r5 == 0) goto L_0x005e
            float r5 = (float) r5
            r4.setTextSize(r1, r5)
        L_0x005e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A3.i.f(android.widget.TextView, int):void");
    }

    public static void g(View view, float f9, float f10, int i6) {
        view.setScaleX(f9);
        view.setScaleY(f10);
        view.setVisibility(i6);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f60l;
        if (frameLayout != null) {
            return frameLayout;
        }
        return this.f62n;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int indexOfChild = viewGroup.indexOfChild(this);
        int i6 = 0;
        for (int i9 = 0; i9 < indexOfChild; i9++) {
            View childAt = viewGroup.getChildAt(i9);
            if ((childAt instanceof i) && childAt.getVisibility() == 0) {
                i6++;
            }
        }
        return i6;
    }

    private int getSuggestedIconHeight() {
        return getIconOrContainer().getMeasuredHeight() + ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin;
    }

    private int getSuggestedIconWidth() {
        int i6;
        C1288a aVar = this.f49F;
        if (aVar == null) {
            i6 = 0;
        } else {
            i6 = aVar.getMinimumWidth() - this.f49F.f19620e.f19657b.f19653w.intValue();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        int max = Math.max(i6, layoutParams.leftMargin);
        return Math.max(i6, layoutParams.rightMargin) + this.f62n.getMeasuredWidth() + max;
    }

    public static void h(View view, int i6, int i9) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i6;
        layoutParams.bottomMargin = i6;
        layoutParams.gravity = i9;
        view.setLayoutParams(layoutParams);
    }

    public static void j(View view, int i6) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i6);
    }

    public final void a(m mVar) {
        CharSequence charSequence;
        int i6;
        this.f68t = mVar;
        setCheckable(mVar.isCheckable());
        setChecked(mVar.isChecked());
        setEnabled(mVar.isEnabled());
        setIcon(mVar.getIcon());
        setTitle(mVar.f21090e);
        setId(mVar.f21086a);
        if (!TextUtils.isEmpty(mVar.f21101q)) {
            setContentDescription(mVar.f21101q);
        }
        if (!TextUtils.isEmpty(mVar.f21102r)) {
            charSequence = mVar.f21102r;
        } else {
            charSequence = mVar.f21090e;
        }
        if (Build.VERSION.SDK_INT > 23) {
            K5.e.x(this, charSequence);
        }
        if (mVar.isVisible()) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        setVisibility(i6);
        this.f50a = true;
    }

    public final void b(float f9, float f10) {
        this.f56g = f9 - f10;
        this.f57h = (f10 * 1.0f) / f9;
        this.f58i = (f9 * 1.0f) / f10;
    }

    public final void c() {
        m mVar = this.f68t;
        if (mVar != null) {
            setChecked(mVar.isChecked());
        }
    }

    public final void d() {
        Drawable drawable = this.f52c;
        ColorStateList colorStateList = this.f51b;
        FrameLayout frameLayout = this.f60l;
        RippleDrawable rippleDrawable = null;
        boolean z9 = true;
        if (colorStateList != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f44A && getActiveIndicatorDrawable() != null && frameLayout != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(d.c(this.f51b), (Drawable) null, activeIndicatorDrawable);
                z9 = false;
            } else if (drawable == null) {
                drawable = new RippleDrawable(d.a(this.f51b), (Drawable) null, (Drawable) null);
            }
        }
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            frameLayout.setForeground(rippleDrawable);
        }
        ViewCompat.f0(this, drawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z9);
        }
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f60l;
        if (frameLayout != null && this.f44A) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(float f9, float f10) {
        float f11;
        float f12;
        View view = this.f61m;
        if (view != null) {
            e eVar = this.f72y;
            eVar.getClass();
            view.setScaleX(C1041a.a(0.4f, 1.0f, f9));
            view.setScaleY(eVar.n(f9, f10));
            int i6 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
            if (i6 == 0) {
                f11 = 0.8f;
            } else {
                f11 = 0.0f;
            }
            if (i6 == 0) {
                f12 = 1.0f;
            } else {
                f12 = 0.2f;
            }
            view.setAlpha(C1041a.b(0.0f, 1.0f, f11, f12, f9));
        }
        this.f73z = f9;
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f61m;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public C1288a getBadge() {
        return this.f49F;
    }

    public int getItemBackgroundResId() {
        return R.drawable.mtrl_navigation_bar_item_background;
    }

    public m getItemData() {
        return this.f68t;
    }

    public int getItemDefaultMarginResId() {
        return R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f66r;
    }

    public int getSuggestedMinimumHeight() {
        int i6;
        ViewGroup viewGroup = this.f63o;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        int suggestedIconHeight = getSuggestedIconHeight();
        if (viewGroup.getVisibility() == 0) {
            i6 = this.f55f;
        } else {
            i6 = 0;
        }
        return viewGroup.getMeasuredHeight() + suggestedIconHeight + i6 + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    public int getSuggestedMinimumWidth() {
        ViewGroup viewGroup = this.f63o;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), viewGroup.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    public final void i(int i6) {
        int i9;
        View view = this.f61m;
        if (view != null && i6 > 0) {
            int min = Math.min(this.f45B, i6 - (this.f48E * 2));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (!this.f47D || this.j != 2) {
                i9 = this.f46C;
            } else {
                i9 = min;
            }
            layoutParams.height = i9;
            layoutParams.width = min;
            view.setLayoutParams(layoutParams);
        }
    }

    public final int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 1);
        m mVar = this.f68t;
        if (mVar != null && mVar.isCheckable() && this.f68t.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f41G);
        }
        return onCreateDrawableState;
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1288a aVar = this.f49F;
        if (aVar != null && aVar.isVisible()) {
            m mVar = this.f68t;
            CharSequence charSequence = mVar.f21090e;
            if (!TextUtils.isEmpty(mVar.f21101q)) {
                charSequence = this.f68t.f21101q;
            }
            accessibilityNodeInfo.setContentDescription(charSequence + ", " + this.f49F.c());
        }
        AccessibilityNodeInfoCompat F02 = AccessibilityNodeInfoCompat.F0(accessibilityNodeInfo);
        F02.e0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            F02.c0(false);
            F02.U(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7286i);
        }
        F02.t0(getResources().getString(R.string.item_view_role_description));
    }

    public final void onSizeChanged(int i6, int i9, int i10, int i11) {
        super.onSizeChanged(i6, i9, i10, i11);
        post(new f((Object) this, i6, 0));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f61m;
        if (view != null) {
            view.setBackgroundDrawable(drawable);
            d();
        }
    }

    public void setActiveIndicatorEnabled(boolean z9) {
        int i6;
        this.f44A = z9;
        d();
        View view = this.f61m;
        if (view != null) {
            if (z9) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            view.setVisibility(i6);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i6) {
        this.f46C = i6;
        i(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i6) {
        if (this.f55f != i6) {
            this.f55f = i6;
            c();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i6) {
        this.f48E = i6;
        i(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z9) {
        this.f47D = z9;
    }

    public void setActiveIndicatorWidth(int i6) {
        this.f45B = i6;
        i(getWidth());
    }

    public void setBadge(C1288a aVar) {
        boolean z9;
        C1288a aVar2 = this.f49F;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                z9 = true;
            } else {
                z9 = false;
            }
            ImageView imageView = this.f62n;
            if (!(!z9 || imageView == null || aVar2 == null)) {
                setClipChildren(true);
                setClipToPadding(true);
                C1288a aVar3 = this.f49F;
                if (aVar3 != null) {
                    if (aVar3.d() != null) {
                        aVar3.d().setForeground((Drawable) null);
                    } else {
                        imageView.getOverlay().remove(aVar3);
                    }
                }
                this.f49F = null;
            }
            this.f49F = aVar;
            if (imageView != null && aVar != null) {
                setClipChildren(false);
                setClipToPadding(false);
                C1288a aVar4 = this.f49F;
                Rect rect = new Rect();
                imageView.getDrawingRect(rect);
                aVar4.setBounds(rect);
                aVar4.i(imageView, (FrameLayout) null);
                if (aVar4.d() != null) {
                    aVar4.d().setForeground(aVar4);
                } else {
                    imageView.getOverlay().add(aVar4);
                }
            }
        }
    }

    public void setCheckable(boolean z9) {
        refreshDrawableState();
    }

    public void setChecked(boolean z9) {
        float f9;
        TextView textView = this.f65q;
        textView.setPivotX((float) (textView.getWidth() / 2));
        textView.setPivotY((float) textView.getBaseline());
        TextView textView2 = this.f64p;
        textView2.setPivotX((float) (textView2.getWidth() / 2));
        textView2.setPivotY((float) textView2.getBaseline());
        if (z9) {
            f9 = 1.0f;
        } else {
            f9 = 0.0f;
        }
        if (!this.f44A || !this.f50a || !ViewCompat.H(this)) {
            e(f9, f9);
        } else {
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.x = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.f73z, f9});
            this.x = ofFloat;
            ofFloat.addUpdateListener(new g(this, f9));
            this.x.setInterpolator(C1393f.u(getContext(), R.attr.motionEasingEmphasizedInterpolator, C1041a.f16919b));
            this.x.setDuration((long) C1393f.t(getContext(), R.attr.motionDurationLong2, getResources().getInteger(R.integer.material_motion_duration_long_1)));
            this.x.start();
        }
        int i6 = this.j;
        ViewGroup viewGroup = this.f63o;
        if (i6 != -1) {
            if (i6 == 0) {
                if (z9) {
                    h(getIconOrContainer(), this.f53d, 49);
                    j(viewGroup, this.f54e);
                    textView.setVisibility(0);
                } else {
                    h(getIconOrContainer(), this.f53d, 17);
                    j(viewGroup, 0);
                    textView.setVisibility(4);
                }
                textView2.setVisibility(4);
            } else if (i6 == 1) {
                j(viewGroup, this.f54e);
                if (z9) {
                    h(getIconOrContainer(), (int) (((float) this.f53d) + this.f56g), 49);
                    g(textView, 1.0f, 1.0f, 0);
                    float f10 = this.f57h;
                    g(textView2, f10, f10, 4);
                } else {
                    h(getIconOrContainer(), this.f53d, 49);
                    float f11 = this.f58i;
                    g(textView, f11, f11, 4);
                    g(textView2, 1.0f, 1.0f, 0);
                }
            } else if (i6 == 2) {
                h(getIconOrContainer(), this.f53d, 17);
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
        } else if (this.f59k) {
            if (z9) {
                h(getIconOrContainer(), this.f53d, 49);
                j(viewGroup, this.f54e);
                textView.setVisibility(0);
            } else {
                h(getIconOrContainer(), this.f53d, 17);
                j(viewGroup, 0);
                textView.setVisibility(4);
            }
            textView2.setVisibility(4);
        } else {
            j(viewGroup, this.f54e);
            if (z9) {
                h(getIconOrContainer(), (int) (((float) this.f53d) + this.f56g), 49);
                g(textView, 1.0f, 1.0f, 0);
                float f12 = this.f57h;
                g(textView2, f12, f12, 4);
            } else {
                h(getIconOrContainer(), this.f53d, 49);
                float f13 = this.f58i;
                g(textView, f13, f13, 4);
                g(textView2, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z9);
    }

    public void setEnabled(boolean z9) {
        super.setEnabled(z9);
        this.f64p.setEnabled(z9);
        this.f65q.setEnabled(z9);
        this.f62n.setEnabled(z9);
        if (z9) {
            ViewCompat.o0(this, C0207q.b(getContext(), 1002));
        } else {
            ViewCompat.o0(this, (C0207q) null);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable != this.f70v) {
            this.f70v = drawable;
            if (drawable != null) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = com.bumptech.glide.d.H(drawable).mutate();
                this.f71w = drawable;
                ColorStateList colorStateList = this.f69u;
                if (colorStateList != null) {
                    drawable.setTintList(colorStateList);
                }
            }
            this.f62n.setImageDrawable(drawable);
        }
    }

    public void setIconSize(int i6) {
        ImageView imageView = this.f62n;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i6;
        layoutParams.height = i6;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f69u = colorStateList;
        if (this.f68t != null && (drawable = this.f71w) != null) {
            drawable.setTintList(colorStateList);
            this.f71w.invalidateSelf();
        }
    }

    public void setItemBackground(int i6) {
        setItemBackground(i6 == 0 ? null : K.e.e(getContext(), i6));
    }

    public void setItemPaddingBottom(int i6) {
        if (this.f54e != i6) {
            this.f54e = i6;
            c();
        }
    }

    public void setItemPaddingTop(int i6) {
        if (this.f53d != i6) {
            this.f53d = i6;
            c();
        }
    }

    public void setItemPosition(int i6) {
        this.f66r = i6;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f51b = colorStateList;
        d();
    }

    public void setLabelVisibilityMode(int i6) {
        if (this.j != i6) {
            this.j = i6;
            if (!this.f47D || i6 != 2) {
                this.f72y = f42H;
            } else {
                this.f72y = f43I;
            }
            i(getWidth());
            c();
        }
    }

    public void setShifting(boolean z9) {
        if (this.f59k != z9) {
            this.f59k = z9;
            c();
        }
    }

    public void setTextAppearanceActive(int i6) {
        this.f67s = i6;
        TextView textView = this.f65q;
        f(textView, i6);
        b(this.f64p.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z9) {
        setTextAppearanceActive(this.f67s);
        TextView textView = this.f65q;
        textView.setTypeface(textView.getTypeface(), z9 ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i6) {
        TextView textView = this.f64p;
        f(textView, i6);
        b(textView.getTextSize(), this.f65q.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f64p.setTextColor(colorStateList);
            this.f65q.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f64p.setText(charSequence);
        this.f65q.setText(charSequence);
        m mVar = this.f68t;
        if (mVar == null || TextUtils.isEmpty(mVar.f21101q)) {
            setContentDescription(charSequence);
        }
        m mVar2 = this.f68t;
        if (mVar2 != null && !TextUtils.isEmpty(mVar2.f21102r)) {
            charSequence = this.f68t.f21102r;
        }
        if (Build.VERSION.SDK_INT > 23) {
            K5.e.x(this, charSequence);
        }
    }

    public void setItemBackground(Drawable drawable) {
        if (!(drawable == null || drawable.getConstantState() == null)) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f52c = drawable;
        d();
    }
}
