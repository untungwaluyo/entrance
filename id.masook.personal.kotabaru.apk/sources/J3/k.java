package J3;

import K5.e;
import V.C0207q;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.tabs.TabLayout;
import id.masook.personal.kotabaru.R;
import j3.C1288a;
import j3.C1289b;
import y3.D;

public final class k extends LinearLayout {

    /* renamed from: l  reason: collision with root package name */
    public static final /* synthetic */ int f3128l = 0;

    /* renamed from: a  reason: collision with root package name */
    public h f3129a;

    /* renamed from: b  reason: collision with root package name */
    public TextView f3130b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f3131c;

    /* renamed from: d  reason: collision with root package name */
    public View f3132d;

    /* renamed from: e  reason: collision with root package name */
    public C1288a f3133e;

    /* renamed from: f  reason: collision with root package name */
    public View f3134f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f3135g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f3136h;

    /* renamed from: i  reason: collision with root package name */
    public Drawable f3137i;
    public int j = 2;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ TabLayout f3138k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(TabLayout tabLayout, Context context) {
        super(context);
        this.f3138k = tabLayout;
        e(context);
        ViewCompat.n0(this, tabLayout.f14163e, tabLayout.f14164f, tabLayout.f14165g, tabLayout.f14166h);
        setGravity(17);
        setOrientation(tabLayout.f14141C ^ true ? 1 : 0);
        setClickable(true);
        ViewCompat.o0(this, C0207q.b(getContext(), 1002));
    }

    private C1288a getBadge() {
        return this.f3133e;
    }

    private C1288a getOrCreateBadge() {
        if (this.f3133e == null) {
            this.f3133e = new C1288a(getContext(), (C1289b) null);
        }
        b();
        C1288a aVar = this.f3133e;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("Unable to create badge");
    }

    public final void a() {
        if (this.f3133e != null) {
            setClipChildren(true);
            setClipToPadding(true);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                viewGroup.setClipToPadding(true);
            }
            View view = this.f3132d;
            if (view != null) {
                C1288a aVar = this.f3133e;
                if (aVar != null) {
                    if (aVar.d() != null) {
                        aVar.d().setForeground((Drawable) null);
                    } else {
                        view.getOverlay().remove(aVar);
                    }
                }
                this.f3132d = null;
            }
        }
    }

    public final void b() {
        if (this.f3133e == null) {
            return;
        }
        if (this.f3134f != null) {
            a();
            return;
        }
        TextView textView = this.f3130b;
        if (textView == null || this.f3129a == null) {
            a();
        } else if (this.f3132d != textView) {
            a();
            TextView textView2 = this.f3130b;
            if (this.f3133e != null && textView2 != null) {
                setClipChildren(false);
                setClipToPadding(false);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(false);
                    viewGroup.setClipToPadding(false);
                }
                C1288a aVar = this.f3133e;
                Rect rect = new Rect();
                textView2.getDrawingRect(rect);
                aVar.setBounds(rect);
                aVar.i(textView2, (FrameLayout) null);
                if (aVar.d() != null) {
                    aVar.d().setForeground(aVar);
                } else {
                    textView2.getOverlay().add(aVar);
                }
                this.f3132d = textView2;
            }
        } else {
            c(textView);
        }
    }

    public final void c(View view) {
        C1288a aVar = this.f3133e;
        if (aVar != null && view == this.f3132d) {
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            aVar.setBounds(rect);
            aVar.i(view, (FrameLayout) null);
        }
    }

    public final void d() {
        boolean z9;
        f();
        h hVar = this.f3129a;
        if (hVar != null) {
            TabLayout tabLayout = hVar.f3121d;
            if (tabLayout != null) {
                int selectedTabPosition = tabLayout.getSelectedTabPosition();
                if (selectedTabPosition != -1 && selectedTabPosition == hVar.f3119b) {
                    z9 = true;
                    setSelected(z9);
                }
            } else {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
        }
        z9 = false;
        setSelected(z9);
    }

    public final void drawableStateChanged() {
        boolean z9;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3137i;
        if (drawable == null || !drawable.isStateful()) {
            z9 = false;
        } else {
            z9 = this.f3137i.setState(drawableState);
        }
        if (z9) {
            invalidate();
            this.f3138k.invalidate();
        }
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [android.graphics.drawable.RippleDrawable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(android.content.Context r7) {
        /*
            r6 = this;
            com.google.android.material.tabs.TabLayout r0 = r6.f3138k
            int r1 = r0.f14176s
            r2 = 0
            if (r1 == 0) goto L_0x001f
            android.graphics.drawable.Drawable r7 = w.C1807a.n(r7, r1)
            r6.f3137i = r7
            if (r7 == 0) goto L_0x0021
            boolean r7 = r7.isStateful()
            if (r7 == 0) goto L_0x0021
            android.graphics.drawable.Drawable r7 = r6.f3137i
            int[] r1 = r6.getDrawableState()
            r7.setState(r1)
            goto L_0x0021
        L_0x001f:
            r6.f3137i = r2
        L_0x0021:
            android.graphics.drawable.GradientDrawable r7 = new android.graphics.drawable.GradientDrawable
            r7.<init>()
            r1 = 0
            r7.setColor(r1)
            android.content.res.ColorStateList r1 = r0.f14171n
            if (r1 == 0) goto L_0x0052
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
            r1.<init>()
            r3 = 925353388(0x3727c5ac, float:1.0E-5)
            r1.setCornerRadius(r3)
            r3 = -1
            r1.setColor(r3)
            android.content.res.ColorStateList r3 = r0.f14171n
            android.content.res.ColorStateList r3 = D3.d.a(r3)
            android.graphics.drawable.RippleDrawable r4 = new android.graphics.drawable.RippleDrawable
            boolean r5 = r0.f14145G
            if (r5 == 0) goto L_0x004a
            r7 = r2
        L_0x004a:
            if (r5 == 0) goto L_0x004d
            goto L_0x004e
        L_0x004d:
            r2 = r1
        L_0x004e:
            r4.<init>(r3, r7, r2)
            r7 = r4
        L_0x0052:
            androidx.core.view.ViewCompat.f0(r6, r7)
            r0.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: J3.k.e(android.content.Context):void");
    }

    public final void f() {
        View view;
        int i6;
        ViewParent parent;
        h hVar = this.f3129a;
        if (hVar != null) {
            view = hVar.f3120c;
        } else {
            view = null;
        }
        if (view != null) {
            ViewParent parent2 = view.getParent();
            if (parent2 != this) {
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeView(view);
                }
                View view2 = this.f3134f;
                if (!(view2 == null || (parent = view2.getParent()) == null)) {
                    ((ViewGroup) parent).removeView(this.f3134f);
                }
                addView(view);
            }
            this.f3134f = view;
            TextView textView = this.f3130b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.f3131c;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.f3131c.setImageDrawable((Drawable) null);
            }
            TextView textView2 = (TextView) view.findViewById(16908308);
            this.f3135g = textView2;
            if (textView2 != null) {
                this.j = Y.k.d(textView2);
            }
            this.f3136h = (ImageView) view.findViewById(16908294);
        } else {
            View view3 = this.f3134f;
            if (view3 != null) {
                removeView(view3);
                this.f3134f = null;
            }
            this.f3135g = null;
            this.f3136h = null;
        }
        if (this.f3134f == null) {
            if (this.f3131c == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_icon, this, false);
                this.f3131c = imageView2;
                addView(imageView2, 0);
            }
            if (this.f3130b == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_text, this, false);
                this.f3130b = textView3;
                addView(textView3);
                this.j = Y.k.d(this.f3130b);
            }
            TextView textView4 = this.f3130b;
            TabLayout tabLayout = this.f3138k;
            Y.k.o(textView4, tabLayout.f14167i);
            if (!isSelected() || (i6 = tabLayout.f14168k) == -1) {
                Y.k.o(this.f3130b, tabLayout.j);
            } else {
                Y.k.o(this.f3130b, i6);
            }
            ColorStateList colorStateList = tabLayout.f14169l;
            if (colorStateList != null) {
                this.f3130b.setTextColor(colorStateList);
            }
            g(this.f3130b, this.f3131c, true);
            b();
            ImageView imageView3 = this.f3131c;
            if (imageView3 != null) {
                imageView3.addOnLayoutChangeListener(new j(this, imageView3));
            }
            TextView textView5 = this.f3130b;
            if (textView5 != null) {
                textView5.addOnLayoutChangeListener(new j(this, textView5));
            }
        } else {
            TextView textView6 = this.f3135g;
            if (!(textView6 == null && this.f3136h == null)) {
                g(textView6, this.f3136h, false);
            }
        }
        if (hVar != null && !TextUtils.isEmpty((CharSequence) null)) {
            setContentDescription((CharSequence) null);
        }
    }

    public final void g(TextView textView, ImageView imageView, boolean z9) {
        CharSequence charSequence;
        boolean z10;
        int i6;
        CharSequence charSequence2;
        int i9;
        h hVar = this.f3129a;
        CharSequence charSequence3 = null;
        if (hVar != null) {
            charSequence = hVar.f3118a;
        } else {
            charSequence = null;
        }
        if (imageView != null) {
            imageView.setVisibility(8);
            imageView.setImageDrawable((Drawable) null);
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        if (textView != null) {
            if (!isEmpty) {
                this.f3129a.getClass();
                z10 = true;
            } else {
                z10 = false;
            }
            if (!isEmpty) {
                charSequence2 = charSequence;
            } else {
                charSequence2 = null;
            }
            textView.setText(charSequence2);
            if (z10) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            textView.setVisibility(i9);
            if (!isEmpty) {
                setVisibility(0);
            }
        } else {
            z10 = false;
        }
        if (z9 && imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            if (!z10 || imageView.getVisibility() != 0) {
                i6 = 0;
            } else {
                i6 = (int) D.e(getContext(), 8);
            }
            if (this.f3138k.f14141C) {
                if (i6 != marginLayoutParams.getMarginEnd()) {
                    marginLayoutParams.setMarginEnd(i6);
                    marginLayoutParams.bottomMargin = 0;
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            } else if (i6 != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = i6;
                marginLayoutParams.setMarginEnd(0);
                imageView.setLayoutParams(marginLayoutParams);
                imageView.requestLayout();
            }
        }
        if (Build.VERSION.SDK_INT > 23) {
            if (!isEmpty) {
                charSequence3 = charSequence;
            }
            e.x(this, charSequence3);
        }
    }

    public int getContentHeight() {
        View[] viewArr = {this.f3130b, this.f3131c, this.f3134f};
        int i6 = 0;
        int i9 = 0;
        boolean z9 = false;
        for (int i10 = 0; i10 < 3; i10++) {
            View view = viewArr[i10];
            if (view != null && view.getVisibility() == 0) {
                if (z9) {
                    i9 = Math.min(i9, view.getTop());
                } else {
                    i9 = view.getTop();
                }
                if (z9) {
                    i6 = Math.max(i6, view.getBottom());
                } else {
                    i6 = view.getBottom();
                }
                z9 = true;
            }
        }
        return i6 - i9;
    }

    public int getContentWidth() {
        View[] viewArr = {this.f3130b, this.f3131c, this.f3134f};
        int i6 = 0;
        int i9 = 0;
        boolean z9 = false;
        for (int i10 = 0; i10 < 3; i10++) {
            View view = viewArr[i10];
            if (view != null && view.getVisibility() == 0) {
                if (z9) {
                    i9 = Math.min(i9, view.getLeft());
                } else {
                    i9 = view.getLeft();
                }
                if (z9) {
                    i6 = Math.max(i6, view.getRight());
                } else {
                    i6 = view.getRight();
                }
                z9 = true;
            }
        }
        return i6 - i9;
    }

    public h getTab() {
        return this.f3129a;
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat F02 = AccessibilityNodeInfoCompat.F0(accessibilityNodeInfo);
        C1288a aVar = this.f3133e;
        if (aVar != null && aVar.isVisible()) {
            F02.f0(this.f3133e.c());
        }
        F02.e0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(0, 1, this.f3129a.f3119b, 1, false, isSelected()));
        if (isSelected()) {
            F02.c0(false);
            F02.U(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7286i);
        }
        F02.t0(getResources().getString(R.string.item_view_role_description));
    }

    public final void onMeasure(int i6, int i9) {
        int size = View.MeasureSpec.getSize(i6);
        int mode = View.MeasureSpec.getMode(i6);
        TabLayout tabLayout = this.f3138k;
        int tabMaxWidth = tabLayout.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i6 = View.MeasureSpec.makeMeasureSpec(tabLayout.f14177t, Integer.MIN_VALUE);
        }
        super.onMeasure(i6, i9);
        if (this.f3130b != null) {
            float f9 = tabLayout.f14174q;
            int i10 = this.j;
            ImageView imageView = this.f3131c;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView = this.f3130b;
                if (textView != null && textView.getLineCount() > 1) {
                    f9 = tabLayout.f14175r;
                }
            } else {
                i10 = 1;
            }
            float textSize = this.f3130b.getTextSize();
            int lineCount = this.f3130b.getLineCount();
            int d9 = Y.k.d(this.f3130b);
            int i11 = (f9 > textSize ? 1 : (f9 == textSize ? 0 : -1));
            if (i11 != 0 || (d9 >= 0 && i10 != d9)) {
                if (tabLayout.f14140B == 1 && i11 > 0 && lineCount == 1) {
                    Layout layout = this.f3130b.getLayout();
                    if (layout != null) {
                        if ((f9 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > ((float) ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()))) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.f3130b.setTextSize(0, f9);
                this.f3130b.setMaxLines(i10);
                super.onMeasure(i6, i9);
            }
        }
    }

    public final boolean performClick() {
        boolean performClick = super.performClick();
        if (this.f3129a == null) {
            return performClick;
        }
        if (!performClick) {
            playSoundEffect(0);
        }
        h hVar = this.f3129a;
        TabLayout tabLayout = hVar.f3121d;
        if (tabLayout != null) {
            tabLayout.f(hVar, true);
            return true;
        }
        throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }

    public void setSelected(boolean z9) {
        isSelected();
        super.setSelected(z9);
        TextView textView = this.f3130b;
        if (textView != null) {
            textView.setSelected(z9);
        }
        ImageView imageView = this.f3131c;
        if (imageView != null) {
            imageView.setSelected(z9);
        }
        View view = this.f3134f;
        if (view != null) {
            view.setSelected(z9);
        }
    }

    public void setTab(h hVar) {
        if (hVar != this.f3129a) {
            this.f3129a = hVar;
            d();
        }
    }
}
