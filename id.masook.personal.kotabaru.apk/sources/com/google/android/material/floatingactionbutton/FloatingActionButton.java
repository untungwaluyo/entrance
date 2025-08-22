package com.google.android.material.floatingactionbutton;

import E2.q;
import F3.g;
import F3.u;
import G.a;
import G.e;
import G.f;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.datastore.preferences.protobuf.i0;
import c1.K;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import g3.C0975a;
import h3.C1044d;
import i.C1096w;
import id.masook.personal.kotabaru.R;
import io.sentry.C1219j1;
import io.sentry.C1261v1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l3.b;
import l3.d;
import p.C1513a;
import p.r;
import w3.C1826a;
import x3.C1837a;
import x3.C1838b;
import x3.c;
import x3.i;
import x3.k;
import y3.H;

public class FloatingActionButton extends H implements C1826a, u, a {

    /* renamed from: b  reason: collision with root package name */
    public ColorStateList f14064b;

    /* renamed from: c  reason: collision with root package name */
    public PorterDuff.Mode f14065c;

    /* renamed from: d  reason: collision with root package name */
    public ColorStateList f14066d;

    /* renamed from: e  reason: collision with root package name */
    public PorterDuff.Mode f14067e;

    /* renamed from: f  reason: collision with root package name */
    public ColorStateList f14068f;

    /* renamed from: g  reason: collision with root package name */
    public int f14069g;

    /* renamed from: h  reason: collision with root package name */
    public int f14070h;

    /* renamed from: i  reason: collision with root package name */
    public int f14071i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f14072k;

    /* renamed from: l  reason: collision with root package name */
    public final Rect f14073l = new Rect();

    /* renamed from: m  reason: collision with root package name */
    public final Rect f14074m = new Rect();

    /* renamed from: n  reason: collision with root package name */
    public final q f14075n;

    /* renamed from: o  reason: collision with root package name */
    public final C1513a f14076o;

    /* renamed from: p  reason: collision with root package name */
    public k f14077p;

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public FloatingActionButton(android.content.Context r17, android.util.AttributeSet r18) {
        /*
            r16 = this;
            r0 = r16
            r7 = r18
            r8 = 2130903598(0x7f03022e, float:1.7414019E38)
            r9 = 2131886933(0x7f120355, float:1.9408459E38)
            r1 = r17
            android.content.Context r1 = M3.a.a(r1, r7, r8, r9)
            r0.<init>(r1, r7, r8)
            int r1 = r16.getVisibility()
            r0.f24399a = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f14073l = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f14074m = r1
            android.content.Context r10 = r16.getContext()
            int[] r3 = g3.C0975a.f16328k
            r11 = 0
            int[] r6 = new int[r11]
            r5 = 2131886933(0x7f120355, float:1.9408459E38)
            r1 = r10
            r2 = r18
            r4 = r8
            android.content.res.TypedArray r1 = y3.D.h(r1, r2, r3, r4, r5, r6)
            r2 = 1
            android.content.res.ColorStateList r3 = com.bumptech.glide.d.j(r10, r1, r2)
            r0.f14064b = r3
            r3 = 2
            r4 = -1
            int r3 = r1.getInt(r3, r4)
            r5 = 0
            android.graphics.PorterDuff$Mode r3 = y3.D.j(r3, r5)
            r0.f14065c = r3
            r3 = 12
            android.content.res.ColorStateList r3 = com.bumptech.glide.d.j(r10, r1, r3)
            r0.f14068f = r3
            r3 = 7
            int r3 = r1.getInt(r3, r4)
            r0.f14069g = r3
            r3 = 6
            int r3 = r1.getDimensionPixelSize(r3, r11)
            r0.f14070h = r3
            r3 = 3
            int r3 = r1.getDimensionPixelSize(r3, r11)
            r4 = 4
            r5 = 0
            float r4 = r1.getDimension(r4, r5)
            r6 = 9
            float r6 = r1.getDimension(r6, r5)
            r12 = 11
            float r5 = r1.getDimension(r12, r5)
            r12 = 16
            boolean r12 = r1.getBoolean(r12, r11)
            r0.f14072k = r12
            android.content.res.Resources r12 = r16.getResources()
            r13 = 2131101032(0x7f060568, float:1.7814462E38)
            int r12 = r12.getDimensionPixelSize(r13)
            r13 = 10
            int r13 = r1.getDimensionPixelSize(r13, r11)
            r0.setMaxImageSize(r13)
            r13 = 15
            h3.d r13 = h3.C1044d.a(r10, r1, r13)
            r14 = 8
            h3.d r14 = h3.C1044d.a(r10, r1, r14)
            F3.h r15 = F3.k.f1242m
            int[] r2 = g3.C0975a.f16340w
            android.content.res.TypedArray r2 = r10.obtainStyledAttributes(r7, r2, r8, r9)
            int r9 = r2.getResourceId(r11, r11)
            r17 = r14
            r8 = 1
            int r14 = r2.getResourceId(r8, r11)
            r2.recycle()
            F3.j r2 = F3.k.b(r10, r9, r14, r15)
            F3.k r2 = r2.a()
            r9 = 5
            boolean r9 = r1.getBoolean(r9, r11)
            boolean r8 = r1.getBoolean(r11, r8)
            r0.setEnabled(r8)
            r1.recycle()
            E2.q r1 = new E2.q
            r1.<init>(r0)
            r0.f14075n = r1
            r8 = 2130903598(0x7f03022e, float:1.7414019E38)
            r1.b(r7, r8)
            p.a r1 = new p.a
            r1.<init>((com.google.android.material.floatingactionbutton.FloatingActionButton) r0)
            r0.f14076o = r1
            x3.i r1 = r16.getImpl()
            r1.o(r2)
            x3.i r1 = r16.getImpl()
            android.content.res.ColorStateList r2 = r0.f14064b
            android.graphics.PorterDuff$Mode r7 = r0.f14065c
            android.content.res.ColorStateList r8 = r0.f14068f
            r1.g(r2, r7, r8, r3)
            x3.i r1 = r16.getImpl()
            r1.f24129k = r12
            x3.i r1 = r16.getImpl()
            float r2 = r1.f24127h
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0112
            r1.f24127h = r4
            float r2 = r1.f24128i
            float r3 = r1.j
            r1.k(r4, r2, r3)
        L_0x0112:
            x3.i r1 = r16.getImpl()
            float r2 = r1.f24128i
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 == 0) goto L_0x0125
            r1.f24128i = r6
            float r2 = r1.f24127h
            float r3 = r1.j
            r1.k(r2, r6, r3)
        L_0x0125:
            x3.i r1 = r16.getImpl()
            float r2 = r1.j
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x0138
            r1.j = r5
            float r2 = r1.f24127h
            float r3 = r1.f24128i
            r1.k(r2, r3, r5)
        L_0x0138:
            x3.i r1 = r16.getImpl()
            r1.f24131m = r13
            x3.i r1 = r16.getImpl()
            r2 = r17
            r1.f24132n = r2
            x3.i r1 = r16.getImpl()
            r1.f24125f = r9
            android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.MATRIX
            r0.setScaleType(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.FloatingActionButton.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [x3.i, x3.k] */
    private i getImpl() {
        if (this.f14077p == null) {
            this.f14077p = new i(this, new C1261v1((Object) this));
        }
        return this.f14077p;
    }

    public final void c(AnimatorListenerAdapter animatorListenerAdapter) {
        i impl = getImpl();
        if (impl.f24138t == null) {
            impl.f24138t = new ArrayList();
        }
        impl.f24138t.add(animatorListenerAdapter);
    }

    public final void d(b bVar) {
        i impl = getImpl();
        if (impl.f24137s == null) {
            impl.f24137s = new ArrayList();
        }
        impl.f24137s.add(bVar);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().j(getDrawableState());
    }

    public final void e(C1096w wVar) {
        i impl = getImpl();
        C1838b bVar = new C1838b(this, wVar);
        if (impl.f24139u == null) {
            impl.f24139u = new ArrayList();
        }
        impl.f24139u.add(bVar);
    }

    public final int f(int i6) {
        int i9 = this.f14070h;
        if (i9 != 0) {
            return i9;
        }
        Resources resources = getResources();
        if (i6 != -1) {
            if (i6 != 1) {
                return resources.getDimensionPixelSize(R.dimen.design_fab_size_normal);
            }
            return resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        } else if (Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470) {
            return f(1);
        } else {
            return f(0);
        }
    }

    public final void g(d dVar, boolean z9) {
        C1219j1 j1Var;
        int i6;
        AnimatorSet animatorSet;
        i impl = getImpl();
        if (dVar == null) {
            j1Var = null;
        } else {
            j1Var = new C1219j1((Object) this, (Object) dVar, 25);
        }
        if (impl.f24140v.getVisibility() == 0) {
            if (impl.f24136r == 1) {
                return;
            }
        } else if (impl.f24136r != 2) {
            return;
        }
        Animator animator = impl.f24130l;
        if (animator != null) {
            animator.cancel();
        }
        FloatingActionButton floatingActionButton = impl.f24140v;
        if (!ViewCompat.I(floatingActionButton) || floatingActionButton.isInEditMode()) {
            if (z9) {
                i6 = 8;
            } else {
                i6 = 4;
            }
            floatingActionButton.a(i6, z9);
            if (j1Var != null) {
                ((K) j1Var.f19015b).v((FloatingActionButton) j1Var.f19016c);
                return;
            }
            return;
        }
        C1044d dVar2 = impl.f24132n;
        if (dVar2 != null) {
            animatorSet = impl.b(dVar2, 0.0f, 0.0f, 0.0f);
        } else {
            animatorSet = impl.c(0.0f, 0.4f, 0.4f, i.f24110F, i.f24111G);
        }
        animatorSet.addListener(new c(impl, z9, j1Var));
        ArrayList arrayList = impl.f24138t;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSet.addListener((Animator.AnimatorListener) it.next());
            }
        }
        animatorSet.start();
    }

    public ColorStateList getBackgroundTintList() {
        return this.f14064b;
    }

    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f14065c;
    }

    public G.b getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().e();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f24128i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().j;
    }

    public Drawable getContentBackground() {
        return getImpl().f24124e;
    }

    public int getCustomSize() {
        return this.f14070h;
    }

    public int getExpandedComponentIdHint() {
        return this.f14076o.f21757b;
    }

    public C1044d getHideMotionSpec() {
        return getImpl().f24132n;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f14068f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f14068f;
    }

    public F3.k getShapeAppearanceModel() {
        F3.k kVar = getImpl().f24120a;
        kVar.getClass();
        return kVar;
    }

    public C1044d getShowMotionSpec() {
        return getImpl().f24131m;
    }

    public int getSize() {
        return this.f14069g;
    }

    public int getSizeDimension() {
        return f(this.f14069g);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f14066d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f14067e;
    }

    public boolean getUseCompatPadding() {
        return this.f14072k;
    }

    /* JADX WARNING: Removed duplicated region for block: B:4:0x0012 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h() {
        /*
            r4 = this;
            x3.i r0 = r4.getImpl()
            com.google.android.material.floatingactionbutton.FloatingActionButton r1 = r0.f24140v
            int r1 = r1.getVisibility()
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L_0x0014
            int r0 = r0.f24136r
            if (r0 != r3) goto L_0x001a
        L_0x0012:
            r2 = 1
            goto L_0x001a
        L_0x0014:
            int r0 = r0.f24136r
            r1 = 2
            if (r0 == r1) goto L_0x001a
            goto L_0x0012
        L_0x001a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.FloatingActionButton.h():boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:4:0x0013 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean i() {
        /*
            r4 = this;
            x3.i r0 = r4.getImpl()
            com.google.android.material.floatingactionbutton.FloatingActionButton r1 = r0.f24140v
            int r1 = r1.getVisibility()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0015
            int r0 = r0.f24136r
            r1 = 2
            if (r0 != r1) goto L_0x001a
        L_0x0013:
            r2 = 1
            goto L_0x001a
        L_0x0015:
            int r0 = r0.f24136r
            if (r0 == r3) goto L_0x001a
            goto L_0x0013
        L_0x001a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.FloatingActionButton.i():boolean");
    }

    public final void j() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            ColorStateList colorStateList = this.f14066d;
            if (colorStateList == null) {
                com.bumptech.glide.d.g(drawable);
                return;
            }
            int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
            PorterDuff.Mode mode = this.f14067e;
            if (mode == null) {
                mode = PorterDuff.Mode.SRC_IN;
            }
            drawable.mutate().setColorFilter(r.c(colorForState, mode));
        }
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().h();
    }

    public final void k(l3.c cVar, boolean z9) {
        C1219j1 j1Var;
        boolean z10;
        AnimatorSet animatorSet;
        float f9;
        float f10;
        i impl = getImpl();
        if (cVar == null) {
            j1Var = null;
        } else {
            j1Var = new C1219j1((Object) this, (Object) cVar, 25);
        }
        boolean z11 = true;
        if (impl.f24140v.getVisibility() != 0) {
            if (impl.f24136r == 2) {
                return;
            }
        } else if (impl.f24136r != 1) {
            return;
        }
        Animator animator = impl.f24130l;
        if (animator != null) {
            animator.cancel();
        }
        if (impl.f24131m == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        FloatingActionButton floatingActionButton = impl.f24140v;
        if (!ViewCompat.I(floatingActionButton) || floatingActionButton.isInEditMode()) {
            z11 = false;
        }
        Matrix matrix = impl.f24118A;
        if (z11) {
            if (floatingActionButton.getVisibility() != 0) {
                float f11 = 0.0f;
                floatingActionButton.setAlpha(0.0f);
                if (z10) {
                    f9 = 0.4f;
                } else {
                    f9 = 0.0f;
                }
                floatingActionButton.setScaleY(f9);
                if (z10) {
                    f10 = 0.4f;
                } else {
                    f10 = 0.0f;
                }
                floatingActionButton.setScaleX(f10);
                if (z10) {
                    f11 = 0.4f;
                }
                impl.f24134p = f11;
                impl.a(f11, matrix);
                floatingActionButton.setImageMatrix(matrix);
            }
            C1044d dVar = impl.f24131m;
            if (dVar != null) {
                animatorSet = impl.b(dVar, 1.0f, 1.0f, 1.0f);
            } else {
                animatorSet = impl.c(1.0f, 1.0f, 1.0f, i.f24108D, i.f24109E);
            }
            animatorSet.addListener(new N3.b(impl, z9, j1Var));
            ArrayList arrayList = impl.f24137s;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    animatorSet.addListener((Animator.AnimatorListener) it.next());
                }
            }
            animatorSet.start();
            return;
        }
        floatingActionButton.a(0, z9);
        floatingActionButton.setAlpha(1.0f);
        floatingActionButton.setScaleY(1.0f);
        floatingActionButton.setScaleX(1.0f);
        impl.f24134p = 1.0f;
        impl.a(1.0f, matrix);
        floatingActionButton.setImageMatrix(matrix);
        if (j1Var != null) {
            ((K) j1Var.f19015b).w();
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i impl = getImpl();
        g gVar = impl.f24121b;
        FloatingActionButton floatingActionButton = impl.f24140v;
        if (gVar != null) {
            i0.v(floatingActionButton, gVar);
        }
        if (!(impl instanceof k)) {
            ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
            if (impl.f24119B == null) {
                impl.f24119B = new f(impl, 2);
            }
            viewTreeObserver.addOnPreDrawListener(impl.f24119B);
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f24140v.getViewTreeObserver();
        f fVar = impl.f24119B;
        if (fVar != null) {
            viewTreeObserver.removeOnPreDrawListener(fVar);
            impl.f24119B = null;
        }
    }

    public final void onMeasure(int i6, int i9) {
        int sizeDimension = getSizeDimension();
        this.f14071i = (sizeDimension - this.j) / 2;
        getImpl().r();
        int min = Math.min(View.resolveSize(sizeDimension, i6), View.resolveSize(sizeDimension, i9));
        Rect rect = this.f14073l;
        setMeasuredDimension(rect.left + min + rect.right, min + rect.top + rect.bottom);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof I3.a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        I3.a aVar = (I3.a) parcelable;
        super.onRestoreInstanceState(aVar.f7980a);
        Bundle bundle = (Bundle) aVar.f2573c.get("expandableWidgetHelper");
        bundle.getClass();
        C1513a aVar2 = this.f14076o;
        aVar2.getClass();
        aVar2.f21756a = bundle.getBoolean("expanded", false);
        aVar2.f21757b = bundle.getInt("expandedComponentIdHint", 0);
        if (aVar2.f21756a) {
            View view = aVar2.f21758c;
            ViewParent parent = view.getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                List list = (List) ((u.i) coordinatorLayout.f7182b.f2684c).get(view);
                if (list != null && !list.isEmpty()) {
                    for (int i6 = 0; i6 < list.size(); i6++) {
                        View view2 = (View) list.get(i6);
                        G.b bVar = ((e) view2.getLayoutParams()).f1360a;
                        if (bVar != null) {
                            bVar.h(coordinatorLayout, view2, view);
                        }
                    }
                }
            }
        }
    }

    public final Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        I3.a aVar = new I3.a(onSaveInstanceState);
        u.i iVar = aVar.f2573c;
        C1513a aVar2 = this.f14076o;
        aVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", aVar2.f21756a);
        bundle.putInt("expandedComponentIdHint", aVar2.f21757b);
        iVar.put("expandableWidgetHelper", bundle);
        return aVar;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i6;
        if (motionEvent.getAction() == 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.f14074m;
            rect.set(0, 0, measuredWidth, measuredHeight);
            int i9 = rect.left;
            Rect rect2 = this.f14073l;
            rect.left = i9 + rect2.left;
            rect.top += rect2.top;
            rect.right -= rect2.right;
            rect.bottom -= rect2.bottom;
            k kVar = this.f14077p;
            if (kVar.f24125f) {
                i6 = Math.max((kVar.f24129k - kVar.f24140v.getSizeDimension()) / 2, 0);
            } else {
                i6 = 0;
            }
            int i10 = -i6;
            rect.inset(i10, i10);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBackgroundColor(int i6) {
    }

    public void setBackgroundDrawable(Drawable drawable) {
    }

    public void setBackgroundResource(int i6) {
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f14064b != colorStateList) {
            this.f14064b = colorStateList;
            i impl = getImpl();
            g gVar = impl.f24121b;
            if (gVar != null) {
                gVar.setTintList(colorStateList);
            }
            C1837a aVar = impl.f24123d;
            if (aVar != null) {
                if (colorStateList != null) {
                    aVar.f24078m = colorStateList.getColorForState(aVar.getState(), aVar.f24078m);
                }
                aVar.f24081p = colorStateList;
                aVar.f24079n = true;
                aVar.invalidateSelf();
            }
        }
    }

    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f14065c != mode) {
            this.f14065c = mode;
            g gVar = getImpl().f24121b;
            if (gVar != null) {
                gVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f9) {
        i impl = getImpl();
        if (impl.f24127h != f9) {
            impl.f24127h = f9;
            impl.k(f9, impl.f24128i, impl.j);
        }
    }

    public void setCompatElevationResource(int i6) {
        setCompatElevation(getResources().getDimension(i6));
    }

    public void setCompatHoveredFocusedTranslationZ(float f9) {
        i impl = getImpl();
        if (impl.f24128i != f9) {
            impl.f24128i = f9;
            impl.k(impl.f24127h, f9, impl.j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i6) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i6));
    }

    public void setCompatPressedTranslationZ(float f9) {
        i impl = getImpl();
        if (impl.j != f9) {
            impl.j = f9;
            impl.k(impl.f24127h, impl.f24128i, f9);
        }
    }

    public void setCompatPressedTranslationZResource(int i6) {
        setCompatPressedTranslationZ(getResources().getDimension(i6));
    }

    public void setCustomSize(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        } else if (i6 != this.f14070h) {
            this.f14070h = i6;
            requestLayout();
        }
    }

    public void setElevation(float f9) {
        super.setElevation(f9);
        g gVar = getImpl().f24121b;
        if (gVar != null) {
            gVar.k(f9);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z9) {
        if (z9 != getImpl().f24125f) {
            getImpl().f24125f = z9;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i6) {
        this.f14076o.f21757b = i6;
    }

    public void setHideMotionSpec(C1044d dVar) {
        getImpl().f24132n = dVar;
    }

    public void setHideMotionSpecResource(int i6) {
        setHideMotionSpec(C1044d.b(getContext(), i6));
    }

    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            i impl = getImpl();
            float f9 = impl.f24134p;
            impl.f24134p = f9;
            Matrix matrix = impl.f24118A;
            impl.a(f9, matrix);
            impl.f24140v.setImageMatrix(matrix);
            if (this.f14066d != null) {
                j();
            }
        }
    }

    public void setImageResource(int i6) {
        this.f14075n.c(i6);
        j();
    }

    public void setMaxImageSize(int i6) {
        this.j = i6;
        i impl = getImpl();
        if (impl.f24135q != i6) {
            impl.f24135q = i6;
            float f9 = impl.f24134p;
            impl.f24134p = f9;
            Matrix matrix = impl.f24118A;
            impl.a(f9, matrix);
            impl.f24140v.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(int i6) {
        setRippleColor(ColorStateList.valueOf(i6));
    }

    public void setScaleX(float f9) {
        super.setScaleX(f9);
        getImpl().l();
    }

    public void setScaleY(float f9) {
        super.setScaleY(f9);
        getImpl().l();
    }

    public void setShadowPaddingEnabled(boolean z9) {
        i impl = getImpl();
        impl.f24126g = z9;
        impl.r();
    }

    public void setShapeAppearanceModel(F3.k kVar) {
        getImpl().o(kVar);
    }

    public void setShowMotionSpec(C1044d dVar) {
        getImpl().f24131m = dVar;
    }

    public void setShowMotionSpecResource(int i6) {
        setShowMotionSpec(C1044d.b(getContext(), i6));
    }

    public void setSize(int i6) {
        this.f14070h = 0;
        if (i6 != this.f14069g) {
            this.f14069g = i6;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f14066d != colorStateList) {
            this.f14066d = colorStateList;
            j();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f14067e != mode) {
            this.f14067e = mode;
            j();
        }
    }

    public void setTranslationX(float f9) {
        super.setTranslationX(f9);
        getImpl().m();
    }

    public void setTranslationY(float f9) {
        super.setTranslationY(f9);
        getImpl().m();
    }

    public void setTranslationZ(float f9) {
        super.setTranslationZ(f9);
        getImpl().m();
    }

    public void setUseCompatPadding(boolean z9) {
        if (this.f14072k != z9) {
            this.f14072k = z9;
            getImpl().i();
        }
    }

    public void setVisibility(int i6) {
        super.setVisibility(i6);
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends G.b {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f14078a;

        public BaseBehavior() {
            this.f14078a = true;
        }

        public final boolean e(View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            int left = floatingActionButton.getLeft();
            Rect rect2 = floatingActionButton.f14073l;
            rect.set(left + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        public final void g(e eVar) {
            if (eVar.f1367h == 0) {
                eVar.f1367h = 80;
            }
        }

        public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            boolean z9;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams instanceof e) {
                z9 = ((e) layoutParams).f1360a instanceof BottomSheetBehavior;
            } else {
                z9 = false;
            }
            if (z9) {
                v(view2, floatingActionButton);
            }
            return false;
        }

        public final boolean k(CoordinatorLayout coordinatorLayout, View view, int i6) {
            int i9;
            boolean z9;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList j = coordinatorLayout.j(floatingActionButton);
            int size = j.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                View view2 = (View) j.get(i11);
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof e) {
                    z9 = ((e) layoutParams).f1360a instanceof BottomSheetBehavior;
                } else {
                    z9 = false;
                }
                if (z9 && v(view2, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.p(floatingActionButton, i6);
            Rect rect = floatingActionButton.f14073l;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return true;
            }
            e eVar = (e) floatingActionButton.getLayoutParams();
            if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - eVar.rightMargin) {
                i9 = rect.right;
            } else if (floatingActionButton.getLeft() <= eVar.leftMargin) {
                i9 = -rect.left;
            } else {
                i9 = 0;
            }
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - eVar.bottomMargin) {
                i10 = rect.bottom;
            } else if (floatingActionButton.getTop() <= eVar.topMargin) {
                i10 = -rect.top;
            }
            if (i10 != 0) {
                ViewCompat.O(floatingActionButton, i10);
            }
            if (i9 == 0) {
                return true;
            }
            ViewCompat.N(floatingActionButton, i9);
            return true;
        }

        public final boolean v(View view, FloatingActionButton floatingActionButton) {
            boolean z9;
            e eVar = (e) floatingActionButton.getLayoutParams();
            if (this.f14078a && eVar.f1365f == view.getId() && floatingActionButton.getUserSetVisibility() == 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (!z9) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((e) floatingActionButton.getLayoutParams()).topMargin) {
                floatingActionButton.g((d) null, false);
            } else {
                floatingActionButton.k((l3.c) null, false);
            }
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0975a.f16329l);
            this.f14078a = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f14068f != colorStateList) {
            this.f14068f = colorStateList;
            getImpl().n(this.f14068f);
        }
    }
}
