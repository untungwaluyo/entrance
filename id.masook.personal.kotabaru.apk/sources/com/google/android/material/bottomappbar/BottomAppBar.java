package com.google.android.material.bottomappbar;

import F3.g;
import G.a;
import G.e;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.datastore.preferences.protobuf.i0;
import b0.C0330b;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import h3.C1041a;
import i.C1096w;
import id.masook.personal.kotabaru.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l1.C1393f;
import l3.C1397a;
import l3.b;
import l3.d;
import l3.f;
import l3.h;
import p.Z0;
import u.i;
import y3.D;

public class BottomAppBar extends Toolbar implements a {

    /* renamed from: J0  reason: collision with root package name */
    public static final /* synthetic */ int f13789J0 = 0;

    /* renamed from: A0  reason: collision with root package name */
    public final boolean f13790A0;

    /* renamed from: B0  reason: collision with root package name */
    public boolean f13791B0 = false;

    /* renamed from: C0  reason: collision with root package name */
    public boolean f13792C0 = true;

    /* renamed from: D0  reason: collision with root package name */
    public Behavior f13793D0;

    /* renamed from: E0  reason: collision with root package name */
    public int f13794E0;

    /* renamed from: F0  reason: collision with root package name */
    public int f13795F0;

    /* renamed from: G0  reason: collision with root package name */
    public int f13796G0;

    /* renamed from: H0  reason: collision with root package name */
    public final b f13797H0 = new b(this, 0);

    /* renamed from: I0  reason: collision with root package name */
    public final C1096w f13798I0 = new C1096w(this, 4);

    /* renamed from: U  reason: collision with root package name */
    public Integer f13799U;

    /* renamed from: V  reason: collision with root package name */
    public final g f13800V;

    /* renamed from: W  reason: collision with root package name */
    public AnimatorSet f13801W;

    /* renamed from: p0  reason: collision with root package name */
    public AnimatorSet f13802p0;

    /* renamed from: q0  reason: collision with root package name */
    public int f13803q0;

    /* renamed from: r0  reason: collision with root package name */
    public int f13804r0;

    /* renamed from: s0  reason: collision with root package name */
    public int f13805s0;

    /* renamed from: t0  reason: collision with root package name */
    public final int f13806t0;

    /* renamed from: u0  reason: collision with root package name */
    public int f13807u0;
    public int v0;

    /* renamed from: w0  reason: collision with root package name */
    public final boolean f13808w0;

    /* renamed from: x0  reason: collision with root package name */
    public boolean f13809x0;

    /* renamed from: y0  reason: collision with root package name */
    public final boolean f13810y0;
    public final boolean z0;

    /* JADX WARNING: type inference failed for: r1v8, types: [l3.h, F3.e] */
    /* JADX WARNING: type inference failed for: r9v8, types: [B8.g, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r14v3, types: [B8.g, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r15v3, types: [B8.g, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r8v16, types: [B8.g, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v4, types: [java.lang.Object, F3.k] */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public BottomAppBar(android.content.Context r19, android.util.AttributeSet r20) {
        /*
            r18 = this;
            r0 = r18
            r7 = r20
            r8 = 2130903166(0x7f03007e, float:1.7413142E38)
            r9 = 2131887124(0x7f120414, float:1.9408846E38)
            r1 = r19
            android.content.Context r1 = M3.a.a(r1, r7, r8, r9)
            r0.<init>(r1, r7, r8)
            F3.g r10 = new F3.g
            r10.<init>()
            r0.f13800V = r10
            r11 = 0
            r0.f13791B0 = r11
            r12 = 1
            r0.f13792C0 = r12
            l3.b r1 = new l3.b
            r2 = 0
            r1.<init>(r0, r2)
            r0.f13797H0 = r1
            i.w r1 = new i.w
            r2 = 4
            r1.<init>(r0, r2)
            r0.f13798I0 = r1
            android.content.Context r13 = r18.getContext()
            int[] r3 = g3.C0975a.f16320b
            r5 = 2131887124(0x7f120414, float:1.9408846E38)
            int[] r6 = new int[r11]
            r1 = r13
            r2 = r20
            r4 = r8
            android.content.res.TypedArray r1 = y3.D.h(r1, r2, r3, r4, r5, r6)
            android.content.res.ColorStateList r2 = com.bumptech.glide.d.j(r13, r1, r12)
            r3 = 12
            boolean r4 = r1.hasValue(r3)
            r5 = -1
            if (r4 == 0) goto L_0x0057
            int r3 = r1.getColor(r3, r5)
            r0.setNavigationIconTint(r3)
        L_0x0057:
            r3 = 2
            int r4 = r1.getDimensionPixelSize(r3, r11)
            r6 = 7
            int r6 = r1.getDimensionPixelOffset(r6, r11)
            float r6 = (float) r6
            r14 = 8
            int r14 = r1.getDimensionPixelOffset(r14, r11)
            float r14 = (float) r14
            r15 = 9
            int r15 = r1.getDimensionPixelOffset(r15, r11)
            float r15 = (float) r15
            r8 = 3
            int r9 = r1.getInt(r8, r11)
            r0.f13803q0 = r9
            r9 = 6
            int r9 = r1.getInt(r9, r11)
            r0.f13804r0 = r9
            r9 = 5
            int r8 = r1.getInt(r9, r12)
            r0.f13805s0 = r8
            r8 = 16
            boolean r8 = r1.getBoolean(r8, r12)
            r0.f13808w0 = r8
            r8 = 11
            int r8 = r1.getInt(r8, r11)
            r0.v0 = r8
            r8 = 10
            boolean r8 = r1.getBoolean(r8, r11)
            r0.f13809x0 = r8
            r8 = 13
            boolean r8 = r1.getBoolean(r8, r11)
            r0.f13810y0 = r8
            r8 = 14
            boolean r8 = r1.getBoolean(r8, r11)
            r0.z0 = r8
            r8 = 15
            boolean r8 = r1.getBoolean(r8, r11)
            r0.f13790A0 = r8
            r8 = 4
            int r5 = r1.getDimensionPixelOffset(r8, r5)
            r0.f13807u0 = r5
            boolean r5 = r1.getBoolean(r11, r12)
            r1.recycle()
            android.content.res.Resources r1 = r18.getResources()
            r9 = 2131100932(0x7f060504, float:1.781426E38)
            int r1 = r1.getDimensionPixelOffset(r9)
            r0.f13806t0 = r1
            l3.h r1 = new l3.h
            r9 = 0
            r1.<init>((int) r9)
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1.f20438p = r9
            r1.f20434l = r6
            r1.f20433k = r14
            r1.t(r15)
            r6 = 0
            r1.f20437o = r6
            F3.i r9 = new F3.i
            r9.<init>()
            F3.i r14 = new F3.i
            r14.<init>()
            F3.i r15 = new F3.i
            r15.<init>()
            F3.i r8 = new F3.i
            r8.<init>()
            F3.a r11 = new F3.a
            r11.<init>(r6)
            F3.a r12 = new F3.a
            r12.<init>(r6)
            F3.a r3 = new F3.a
            r3.<init>(r6)
            F3.a r7 = new F3.a
            r7.<init>(r6)
            F3.e r6 = new F3.e
            r16 = r2
            r2 = 0
            r6.<init>((int) r2)
            F3.e r2 = new F3.e
            r0 = 0
            r2.<init>((int) r0)
            F3.e r0 = new F3.e
            r17 = r4
            r4 = 0
            r0.<init>((int) r4)
            F3.k r4 = new F3.k
            r4.<init>()
            r4.f1243a = r9
            r4.f1244b = r14
            r4.f1245c = r15
            r4.f1246d = r8
            r4.f1247e = r11
            r4.f1248f = r12
            r4.f1249g = r3
            r4.f1250h = r7
            r4.f1251i = r1
            r4.j = r6
            r4.f1252k = r2
            r4.f1253l = r0
            r10.setShapeAppearanceModel(r4)
            if (r5 == 0) goto L_0x0149
            r0 = 2
            r10.o(r0)
            goto L_0x0159
        L_0x0149:
            r0 = 1
            r10.o(r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L_0x0159
            r18.setOutlineAmbientShadowColor(0)
            r18.setOutlineSpotShadowColor(0)
        L_0x0159:
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.FILL
            r10.n(r0)
            r10.j(r13)
            r0 = r17
            float r0 = (float) r0
            r1 = r18
            r1.setElevation(r0)
            r0 = r16
            r10.setTintList(r0)
            androidx.core.view.ViewCompat.f0(r1, r10)
            io.sentry.v1 r0 = new io.sentry.v1
            r0.<init>((java.lang.Object) r1)
            android.content.Context r2 = r18.getContext()
            int[] r3 = g3.C0975a.f16332o
            r4 = r20
            r5 = 2130903166(0x7f03007e, float:1.7413142E38)
            r6 = 2131887124(0x7f120414, float:1.9408846E38)
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r4, r3, r5, r6)
            r3 = 0
            r4 = 3
            boolean r4 = r2.getBoolean(r4, r3)
            r5 = 4
            boolean r5 = r2.getBoolean(r5, r3)
            r6 = 5
            boolean r3 = r2.getBoolean(r6, r3)
            r2.recycle()
            y3.E r2 = new y3.E
            r2.<init>(r4, r5, r3, r0)
            y3.D.d(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomappbar.BottomAppBar.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public static void M(BottomAppBar bottomAppBar, View view) {
        e eVar = (e) view.getLayoutParams();
        eVar.f1363d = 17;
        int i6 = bottomAppBar.f13805s0;
        if (i6 == 1) {
            eVar.f1363d = 49;
        }
        if (i6 == 0) {
            eVar.f1363d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public int getBottomInset() {
        return this.f13794E0;
    }

    private int getFabAlignmentAnimationDuration() {
        return C1393f.t(getContext(), R.attr.motionDurationLong2, 300);
    }

    /* access modifiers changed from: private */
    public float getFabTranslationX() {
        return F(this.f13803q0);
    }

    private float getFabTranslationY() {
        int i6;
        if (this.f13805s0 == 1) {
            return -getTopEdgeTreatment().f20436n;
        }
        View D9 = D();
        if (D9 != null) {
            i6 = (-((getMeasuredHeight() + getBottomInset()) - D9.getMeasuredHeight())) / 2;
        } else {
            i6 = 0;
        }
        return (float) i6;
    }

    /* access modifiers changed from: private */
    public int getLeftInset() {
        return this.f13796G0;
    }

    /* access modifiers changed from: private */
    public int getRightInset() {
        return this.f13795F0;
    }

    /* access modifiers changed from: private */
    public h getTopEdgeTreatment() {
        return (h) this.f13800V.f1209a.f1191a.f1251i;
    }

    public final FloatingActionButton C() {
        View D9 = D();
        if (D9 instanceof FloatingActionButton) {
            return (FloatingActionButton) D9;
        }
        return null;
    }

    public final View D() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) getParent();
        List list = (List) ((i) coordinatorLayout.f7182b.f2684c).get(this);
        ArrayList arrayList = coordinatorLayout.f7184d;
        arrayList.clear();
        if (list != null) {
            arrayList.addAll(list);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view instanceof FloatingActionButton) {
                return view;
            }
        }
        return null;
    }

    public final int E(ActionMenuView actionMenuView, int i6, boolean z9) {
        int i9;
        int i10;
        int i11;
        int i12 = 0;
        if (this.v0 != 1 && (i6 != 1 || !z9)) {
            return 0;
        }
        boolean g5 = D.g(this);
        if (g5) {
            i9 = getMeasuredWidth();
        } else {
            i9 = 0;
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if ((childAt.getLayoutParams() instanceof Z0) && (((Z0) childAt.getLayoutParams()).f21754a & 8388615) == 8388611) {
                if (g5) {
                    i9 = Math.min(i9, childAt.getLeft());
                } else {
                    i9 = Math.max(i9, childAt.getRight());
                }
            }
        }
        if (g5) {
            i10 = actionMenuView.getRight();
        } else {
            i10 = actionMenuView.getLeft();
        }
        if (g5) {
            i11 = this.f13795F0;
        } else {
            i11 = -this.f13796G0;
        }
        if (getNavigationIcon() == null) {
            i12 = getResources().getDimensionPixelOffset(R.dimen.m3_bottomappbar_horizontal_padding);
            if (!g5) {
                i12 = -i12;
            }
        }
        return i9 - ((i10 + i11) + i12);
    }

    public final float F(int i6) {
        int i9;
        int i10;
        boolean g5 = D.g(this);
        int i11 = 1;
        if (i6 != 1) {
            return 0.0f;
        }
        View D9 = D();
        if (g5) {
            i9 = this.f13796G0;
        } else {
            i9 = this.f13795F0;
        }
        if (this.f13807u0 == -1 || D9 == null) {
            i10 = this.f13806t0 + i9;
        } else {
            i10 = (D9.getMeasuredWidth() / 2) + this.f13807u0 + i9;
        }
        int measuredWidth = (getMeasuredWidth() / 2) - i10;
        if (g5) {
            i11 = -1;
        }
        return (float) (measuredWidth * i11);
    }

    public final boolean G() {
        FloatingActionButton C2 = C();
        if (C2 == null || !C2.i()) {
            return false;
        }
        return true;
    }

    public final void H(int i6, boolean z9) {
        if (!ViewCompat.I(this)) {
            this.f13791B0 = false;
            return;
        }
        AnimatorSet animatorSet = this.f13802p0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!G()) {
            i6 = 0;
            z9 = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            float fabAlignmentAnimationDuration = (float) getFabAlignmentAnimationDuration();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", new float[]{1.0f});
            ofFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
            if (Math.abs(actionMenuView.getTranslationX() - ((float) E(actionMenuView, i6, z9))) > 1.0f) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", new float[]{0.0f});
                ofFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
                ofFloat2.addListener(new l3.e(this, actionMenuView, i6, z9));
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playSequentially(new Animator[]{ofFloat2, ofFloat});
                arrayList.add(animatorSet2);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                arrayList.add(ofFloat);
            }
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(arrayList);
        this.f13802p0 = animatorSet3;
        animatorSet3.addListener(new b(this, 2));
        this.f13802p0.start();
    }

    public final void I() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null && this.f13802p0 == null) {
            actionMenuView.setAlpha(1.0f);
            if (!G()) {
                L(actionMenuView, 0, false, false);
            } else {
                L(actionMenuView, this.f13803q0, this.f13792C0, false);
            }
        }
    }

    public final void J() {
        float f9;
        getTopEdgeTreatment().f20437o = getFabTranslationX();
        g gVar = this.f13800V;
        if (!this.f13792C0 || !G() || this.f13805s0 != 1) {
            f9 = 0.0f;
        } else {
            f9 = 1.0f;
        }
        gVar.m(f9);
        View D9 = D();
        if (D9 != null) {
            D9.setTranslationY(getFabTranslationY());
            D9.setTranslationX(getFabTranslationX());
        }
    }

    public final void K(int i6) {
        float f9 = (float) i6;
        if (f9 != getTopEdgeTreatment().f20435m) {
            getTopEdgeTreatment().f20435m = f9;
            this.f13800V.invalidateSelf();
        }
    }

    public final void L(ActionMenuView actionMenuView, int i6, boolean z9, boolean z10) {
        f fVar = new f(this, actionMenuView, i6, z9);
        if (z10) {
            actionMenuView.post(fVar);
        } else {
            fVar.run();
        }
    }

    public ColorStateList getBackgroundTint() {
        return this.f13800V.f1209a.f1195e;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f20436n;
    }

    public int getFabAlignmentMode() {
        return this.f13803q0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f13807u0;
    }

    public int getFabAnchorMode() {
        return this.f13805s0;
    }

    public int getFabAnimationMode() {
        return this.f13804r0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f20434l;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f20433k;
    }

    public boolean getHideOnScroll() {
        return this.f13809x0;
    }

    public int getMenuAlignmentMode() {
        return this.v0;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i0.v(this, this.f13800V);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        super.onLayout(z9, i6, i9, i10, i11);
        if (z9) {
            AnimatorSet animatorSet = this.f13802p0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.f13801W;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            J();
            View D9 = D();
            if (D9 != null && ViewCompat.I(D9)) {
                D9.post(new C1397a(D9, 0));
            }
        }
        I();
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof l3.g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        l3.g gVar = (l3.g) parcelable;
        super.onRestoreInstanceState(gVar.f7980a);
        this.f13803q0 = gVar.f20431c;
        this.f13792C0 = gVar.f20432d;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [l3.g, android.os.Parcelable, b0.b] */
    public final Parcelable onSaveInstanceState() {
        ? bVar = new C0330b(super.onSaveInstanceState());
        bVar.f20431c = this.f13803q0;
        bVar.f20432d = this.f13792C0;
        return bVar;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        this.f13800V.setTintList(colorStateList);
    }

    public void setCradleVerticalOffset(float f9) {
        if (f9 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().t(f9);
            this.f13800V.invalidateSelf();
            J();
        }
    }

    public void setElevation(float f9) {
        g gVar = this.f13800V;
        gVar.k(f9);
        int h5 = gVar.f1209a.f1204o - gVar.h();
        Behavior behavior = getBehavior();
        behavior.f13780h = h5;
        if (behavior.f13779g == 1) {
            setTranslationY((float) (behavior.f13778f + h5));
        }
    }

    public void setFabAlignmentMode(int i6) {
        this.f13791B0 = true;
        H(i6, this.f13792C0);
        if (this.f13803q0 != i6 && ViewCompat.I(this)) {
            AnimatorSet animatorSet = this.f13801W;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (this.f13804r0 == 1) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(C(), "translationX", new float[]{F(i6)});
                ofFloat.setDuration((long) getFabAlignmentAnimationDuration());
                arrayList.add(ofFloat);
            } else {
                FloatingActionButton C2 = C();
                if (C2 != null && !C2.h()) {
                    C2.g(new d(this, i6), true);
                }
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayList);
            animatorSet2.setInterpolator(C1393f.u(getContext(), R.attr.motionEasingEmphasizedInterpolator, C1041a.f16918a));
            this.f13801W = animatorSet2;
            animatorSet2.addListener(new b(this, 1));
            this.f13801W.start();
        }
        this.f13803q0 = i6;
    }

    public void setFabAlignmentModeEndMargin(int i6) {
        if (this.f13807u0 != i6) {
            this.f13807u0 = i6;
            J();
        }
    }

    public void setFabAnchorMode(int i6) {
        this.f13805s0 = i6;
        J();
        View D9 = D();
        if (D9 != null) {
            M(this, D9);
            D9.requestLayout();
            this.f13800V.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i6) {
        this.f13804r0 = i6;
    }

    public void setFabCornerSize(float f9) {
        if (f9 != getTopEdgeTreatment().f20438p) {
            getTopEdgeTreatment().f20438p = f9;
            this.f13800V.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f9) {
        if (f9 != getFabCradleMargin()) {
            getTopEdgeTreatment().f20434l = f9;
            this.f13800V.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f9) {
        if (f9 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().f20433k = f9;
            this.f13800V.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z9) {
        this.f13809x0 = z9;
    }

    public void setMenuAlignmentMode(int i6) {
        if (this.v0 != i6) {
            this.v0 = i6;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                L(actionMenuView, this.f13803q0, G(), false);
            }
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (!(drawable == null || this.f13799U == null)) {
            drawable = com.bumptech.glide.d.H(drawable.mutate());
            drawable.setTint(this.f13799U.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i6) {
        this.f13799U = Integer.valueOf(i6);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
    }

    public void setTitle(CharSequence charSequence) {
    }

    public Behavior getBehavior() {
        if (this.f13793D0 == null) {
            this.f13793D0 = new Behavior();
        }
        return this.f13793D0;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {
        public final Rect j = new Rect();

        /* renamed from: k  reason: collision with root package name */
        public WeakReference f13811k;

        /* renamed from: l  reason: collision with root package name */
        public int f13812l;

        /* renamed from: m  reason: collision with root package name */
        public final a f13813m = new a(this);

        public Behavior() {
        }

        public final boolean k(CoordinatorLayout coordinatorLayout, View view, int i6) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f13811k = new WeakReference(bottomAppBar);
            int i9 = BottomAppBar.f13789J0;
            View D9 = bottomAppBar.D();
            if (D9 != null && !ViewCompat.I(D9)) {
                BottomAppBar.M(bottomAppBar, D9);
                this.f13812l = ((e) D9.getLayoutParams()).bottomMargin;
                FloatingActionButton floatingActionButton = (FloatingActionButton) D9;
                if (bottomAppBar.f13805s0 == 0 && bottomAppBar.f13808w0) {
                    ViewCompat.i0(floatingActionButton, 0.0f);
                    floatingActionButton.setCompatElevation(0.0f);
                }
                if (floatingActionButton.getShowMotionSpec() == null) {
                    floatingActionButton.setShowMotionSpecResource(R.animator.mtrl_fab_show_motion_spec);
                }
                if (floatingActionButton.getHideMotionSpec() == null) {
                    floatingActionButton.setHideMotionSpecResource(R.animator.mtrl_fab_hide_motion_spec);
                }
                floatingActionButton.c(bottomAppBar.f13797H0);
                floatingActionButton.d(new b(bottomAppBar, 3));
                floatingActionButton.e(bottomAppBar.f13798I0);
                D9.addOnLayoutChangeListener(this.f13813m);
                bottomAppBar.J();
            }
            coordinatorLayout.p(bottomAppBar, i6);
            super.k(coordinatorLayout, bottomAppBar, i6);
            return false;
        }

        public final boolean s(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6, int i9) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            if (!bottomAppBar.getHideOnScroll() || !super.s(coordinatorLayout, bottomAppBar, view2, view3, i6, i9)) {
                return false;
            }
            return true;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }
}
