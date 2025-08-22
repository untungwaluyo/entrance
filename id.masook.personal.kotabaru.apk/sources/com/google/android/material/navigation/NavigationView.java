package com.google.android.material.navigation;

import A3.a;
import A3.c;
import A3.w;
import A3.x;
import A3.y;
import F3.g;
import F3.j;
import F3.k;
import K.e;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.datastore.preferences.protobuf.i0;
import androidx.drawerlayout.widget.DrawerLayout;
import b0.C0330b;
import com.google.android.material.internal.NavigationMenuView;
import d.C0826a;
import g6.V;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import l0.C1385d;
import n.h;
import o.m;
import y3.C1881h;
import y3.s;
import y3.v;
import z3.b;

public class NavigationView extends v implements b {
    public static final int[] x = {16842912};

    /* renamed from: y  reason: collision with root package name */
    public static final int[] f14096y = {-16842910};

    /* renamed from: h  reason: collision with root package name */
    public final C1881h f14097h;

    /* renamed from: i  reason: collision with root package name */
    public final s f14098i;
    public x j;

    /* renamed from: k  reason: collision with root package name */
    public final int f14099k;

    /* renamed from: l  reason: collision with root package name */
    public final int[] f14100l = new int[2];

    /* renamed from: m  reason: collision with root package name */
    public h f14101m;

    /* renamed from: n  reason: collision with root package name */
    public final w f14102n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f14103o = true;

    /* renamed from: p  reason: collision with root package name */
    public boolean f14104p = true;

    /* renamed from: q  reason: collision with root package name */
    public int f14105q = 0;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f14106r;

    /* renamed from: s  reason: collision with root package name */
    public final int f14107s;

    /* renamed from: t  reason: collision with root package name */
    public final F3.v f14108t;

    /* renamed from: u  reason: collision with root package name */
    public final z3.h f14109u;

    /* renamed from: v  reason: collision with root package name */
    public final V f14110v;

    /* renamed from: w  reason: collision with root package name */
    public final A3.v f14111w;

    /* JADX WARNING: type inference failed for: r6v1, types: [y3.h, o.k] */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0316  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01e3  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0252  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0259  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x026e  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0273  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x027a  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0298  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x02ef  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x030d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public NavigationView(android.content.Context r19, android.util.AttributeSet r20) {
        /*
            r18 = this;
            r0 = r18
            r7 = r20
            r8 = 2130904015(0x7f0303cf, float:1.7414864E38)
            r9 = 2131886934(0x7f120356, float:1.940846E38)
            r1 = r19
            android.content.Context r10 = M3.a.a(r1, r7, r8, r9)
            r0.<init>(r10, r7, r8)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f24508c = r1
            r11 = 1
            r0.f24509d = r11
            r0.f24510e = r11
            r0.f24511f = r11
            r0.f24512g = r11
            int[] r12 = g3.C0975a.f16309E
            r13 = 0
            int[] r6 = new int[r13]
            r14 = 2131886935(0x7f120357, float:1.9408463E38)
            y3.D.a(r10, r7, r8, r14)
            r1 = r10
            r2 = r20
            r3 = r12
            r4 = r8
            r5 = r14
            y3.D.b(r1, r2, r3, r4, r5, r6)
            android.content.res.TypedArray r1 = r10.obtainStyledAttributes(r7, r12, r8, r14)
            android.graphics.drawable.Drawable r2 = r1.getDrawable(r13)
            r0.f24506a = r2
            r1.recycle()
            r0.setWillNotDraw(r11)
            i.w r1 = new i.w
            r2 = 14
            r1.<init>(r0, r2)
            androidx.core.view.ViewCompat.m0(r0, r1)
            y3.s r10 = new y3.s
            r10.<init>()
            r0.f14098i = r10
            r12 = 2
            int[] r1 = new int[r12]
            r0.f14100l = r1
            r0.f14103o = r11
            r0.f14104p = r11
            r0.f14105q = r13
            int r1 = android.os.Build.VERSION.SDK_INT
            r14 = 33
            if (r1 < r14) goto L_0x006f
            F3.z r1 = new F3.z
            r1.<init>(r0)
            goto L_0x007e
        L_0x006f:
            r2 = 22
            if (r1 < r2) goto L_0x0079
            F3.y r1 = new F3.y
            r1.<init>(r0)
            goto L_0x007e
        L_0x0079:
            F3.w r1 = new F3.w
            r1.<init>()
        L_0x007e:
            r0.f14108t = r1
            z3.h r1 = new z3.h
            r1.<init>(r0)
            r0.f14109u = r1
            g6.V r1 = new g6.V
            r1.<init>((z3.b) r0, (android.view.View) r0)
            r0.f14110v = r1
            A3.v r1 = new A3.v
            r1.<init>(r0)
            r0.f14111w = r1
            android.content.Context r15 = r18.getContext()
            y3.h r6 = new y3.h
            r6.<init>(r15)
            r0.f14097h = r6
            int[] r3 = g3.C0975a.f16307C
            r5 = 2131886934(0x7f120356, float:1.940846E38)
            int[] r4 = new int[r13]
            r1 = r15
            r2 = r20
            r16 = r4
            r4 = r8
            r17 = r6
            r6 = r16
            g6.V r1 = y3.D.i(r1, r2, r3, r4, r5, r6)
            java.lang.Object r2 = r1.f16483c
            android.content.res.TypedArray r2 = (android.content.res.TypedArray) r2
            boolean r3 = r2.hasValue(r11)
            if (r3 == 0) goto L_0x00c6
            android.graphics.drawable.Drawable r3 = r1.Q(r11)
            androidx.core.view.ViewCompat.f0(r0, r3)
        L_0x00c6:
            r3 = 7
            int r3 = r2.getDimensionPixelSize(r3, r13)
            r0.f14105q = r3
            if (r3 != 0) goto L_0x00d1
            r3 = 1
            goto L_0x00d2
        L_0x00d1:
            r3 = 0
        L_0x00d2:
            r0.f14106r = r3
            android.content.res.Resources r3 = r18.getResources()
            r4 = 2131100777(0x7f060469, float:1.7813945E38)
            int r3 = r3.getDimensionPixelSize(r4)
            r0.f14107s = r3
            android.graphics.drawable.Drawable r3 = r18.getBackground()
            android.content.res.ColorStateList r4 = androidx.datastore.preferences.protobuf.i0.j(r3)
            if (r3 == 0) goto L_0x00ed
            if (r4 == 0) goto L_0x0105
        L_0x00ed:
            F3.j r3 = F3.k.c(r15, r7, r8, r9)
            F3.k r3 = r3.a()
            F3.g r5 = new F3.g
            r5.<init>((F3.k) r3)
            if (r4 == 0) goto L_0x00ff
            r5.l(r4)
        L_0x00ff:
            r5.j(r15)
            androidx.core.view.ViewCompat.f0(r0, r5)
        L_0x0105:
            r3 = 8
            boolean r4 = r2.hasValue(r3)
            if (r4 == 0) goto L_0x0115
            int r3 = r2.getDimensionPixelSize(r3, r13)
            float r3 = (float) r3
            r0.setElevation(r3)
        L_0x0115:
            boolean r3 = r2.getBoolean(r12, r13)
            r0.setFitsSystemWindows(r3)
            r3 = 3
            int r3 = r2.getDimensionPixelSize(r3, r13)
            r0.f14099k = r3
            r3 = 31
            boolean r4 = r2.hasValue(r3)
            r5 = 0
            if (r4 == 0) goto L_0x0131
            android.content.res.ColorStateList r3 = r1.P(r3)
            goto L_0x0132
        L_0x0131:
            r3 = r5
        L_0x0132:
            r4 = 34
            boolean r6 = r2.hasValue(r4)
            if (r6 == 0) goto L_0x013f
            int r4 = r2.getResourceId(r4, r13)
            goto L_0x0140
        L_0x013f:
            r4 = 0
        L_0x0140:
            r6 = 16842808(0x1010038, float:2.3693715E-38)
            if (r4 != 0) goto L_0x014b
            if (r3 != 0) goto L_0x014b
            android.content.res.ColorStateList r3 = r0.e(r6)
        L_0x014b:
            r7 = 14
            boolean r8 = r2.hasValue(r7)
            if (r8 == 0) goto L_0x0158
            android.content.res.ColorStateList r6 = r1.P(r7)
            goto L_0x015c
        L_0x0158:
            android.content.res.ColorStateList r6 = r0.e(r6)
        L_0x015c:
            r7 = 24
            boolean r8 = r2.hasValue(r7)
            if (r8 == 0) goto L_0x0169
            int r7 = r2.getResourceId(r7, r13)
            goto L_0x016a
        L_0x0169:
            r7 = 0
        L_0x016a:
            r8 = 25
            boolean r8 = r2.getBoolean(r8, r11)
            r9 = 13
            boolean r16 = r2.hasValue(r9)
            if (r16 == 0) goto L_0x017f
            int r9 = r2.getDimensionPixelSize(r9, r13)
            r0.setItemIconSize(r9)
        L_0x017f:
            r9 = 26
            boolean r16 = r2.hasValue(r9)
            if (r16 == 0) goto L_0x018c
            android.content.res.ColorStateList r9 = r1.P(r9)
            goto L_0x018d
        L_0x018c:
            r9 = r5
        L_0x018d:
            if (r7 != 0) goto L_0x0198
            if (r9 != 0) goto L_0x0198
            r9 = 16842806(0x1010036, float:2.369371E-38)
            android.content.res.ColorStateList r9 = r0.e(r9)
        L_0x0198:
            r12 = 10
            android.graphics.drawable.Drawable r12 = r1.Q(r12)
            if (r12 != 0) goto L_0x01da
            r11 = 17
            boolean r11 = r2.hasValue(r11)
            if (r11 != 0) goto L_0x01b0
            r11 = 18
            boolean r11 = r2.hasValue(r11)
            if (r11 == 0) goto L_0x01da
        L_0x01b0:
            android.content.Context r11 = r18.getContext()
            r12 = 19
            android.content.res.ColorStateList r11 = com.bumptech.glide.d.k(r11, r1, r12)
            android.graphics.drawable.InsetDrawable r12 = r0.f(r1, r11)
            r11 = 16
            android.content.res.ColorStateList r11 = com.bumptech.glide.d.k(r15, r1, r11)
            if (r11 == 0) goto L_0x01da
            android.graphics.drawable.InsetDrawable r14 = r0.f(r1, r5)
            android.graphics.drawable.RippleDrawable r13 = new android.graphics.drawable.RippleDrawable
            android.content.res.ColorStateList r11 = D3.d.c(r11)
            r13.<init>(r11, r5, r14)
            r10.f24494n = r13
            r5 = 0
            r10.e(r5)
            goto L_0x01db
        L_0x01da:
            r5 = 0
        L_0x01db:
            r11 = 11
            boolean r13 = r2.hasValue(r11)
            if (r13 == 0) goto L_0x01ea
            int r11 = r2.getDimensionPixelSize(r11, r5)
            r0.setItemHorizontalPadding(r11)
        L_0x01ea:
            r11 = 27
            boolean r13 = r2.hasValue(r11)
            if (r13 == 0) goto L_0x01f9
            int r11 = r2.getDimensionPixelSize(r11, r5)
            r0.setItemVerticalPadding(r11)
        L_0x01f9:
            r11 = 6
            int r11 = r2.getDimensionPixelSize(r11, r5)
            r0.setDividerInsetStart(r11)
            r11 = 5
            int r11 = r2.getDimensionPixelSize(r11, r5)
            r0.setDividerInsetEnd(r11)
            r11 = 33
            int r11 = r2.getDimensionPixelSize(r11, r5)
            r0.setSubheaderInsetStart(r11)
            r11 = 32
            int r11 = r2.getDimensionPixelSize(r11, r5)
            r0.setSubheaderInsetEnd(r11)
            boolean r5 = r0.f14103o
            r11 = 35
            boolean r5 = r2.getBoolean(r11, r5)
            r0.setTopInsetScrimEnabled(r5)
            boolean r5 = r0.f14104p
            r11 = 4
            boolean r5 = r2.getBoolean(r11, r5)
            r0.setBottomInsetScrimEnabled(r5)
            r5 = 12
            r11 = 0
            int r5 = r2.getDimensionPixelSize(r5, r11)
            r11 = 15
            r13 = 1
            int r11 = r2.getInt(r11, r13)
            r0.setItemMaxLines(r11)
            L8.h r11 = new L8.h
            r14 = 1
            r11.<init>((java.lang.Object) r0, (int) r14)
            r14 = r17
            r14.f21062e = r11
            r10.f24485d = r13
            r10.i(r15, r14)
            if (r4 == 0) goto L_0x0259
            r10.f24488g = r4
            r4 = 0
            r10.e(r4)
            goto L_0x025a
        L_0x0259:
            r4 = 0
        L_0x025a:
            r10.f24489h = r3
            r10.e(r4)
            r10.f24492l = r6
            r10.e(r4)
            int r3 = r18.getOverScrollMode()
            r10.f24480B = r3
            com.google.android.material.internal.NavigationMenuView r4 = r10.f24482a
            if (r4 == 0) goto L_0x0271
            r4.setOverScrollMode(r3)
        L_0x0271:
            if (r7 == 0) goto L_0x027a
            r10.f24490i = r7
            r3 = 0
            r10.e(r3)
            goto L_0x027b
        L_0x027a:
            r3 = 0
        L_0x027b:
            r10.j = r8
            r10.e(r3)
            r10.f24491k = r9
            r10.e(r3)
            r10.f24493m = r12
            r10.e(r3)
            r10.f24497q = r5
            r10.e(r3)
            android.content.Context r4 = r14.f21058a
            r14.b(r10, r4)
            com.google.android.material.internal.NavigationMenuView r4 = r10.f24482a
            if (r4 != 0) goto L_0x02e2
            android.view.LayoutInflater r4 = r10.f24487f
            r5 = 2131427401(0x7f0b0049, float:1.8476417E38)
            android.view.View r4 = r4.inflate(r5, r0, r3)
            com.google.android.material.internal.NavigationMenuView r4 = (com.google.android.material.internal.NavigationMenuView) r4
            r10.f24482a = r4
            y3.p r3 = new y3.p
            com.google.android.material.internal.NavigationMenuView r5 = r10.f24482a
            r3.<init>(r10, r5)
            r4.setAccessibilityDelegateCompat(r3)
            y3.k r3 = r10.f24486e
            if (r3 != 0) goto L_0x02bd
            y3.k r3 = new y3.k
            r3.<init>(r10)
            r10.f24486e = r3
            r3.i()
        L_0x02bd:
            int r3 = r10.f24480B
            r4 = -1
            if (r3 == r4) goto L_0x02c7
            com.google.android.material.internal.NavigationMenuView r4 = r10.f24482a
            r4.setOverScrollMode(r3)
        L_0x02c7:
            android.view.LayoutInflater r3 = r10.f24487f
            r4 = 2131427398(0x7f0b0046, float:1.8476411E38)
            com.google.android.material.internal.NavigationMenuView r5 = r10.f24482a
            r6 = 0
            android.view.View r3 = r3.inflate(r4, r5, r6)
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r10.f24483b = r3
            r4 = 2
            androidx.core.view.ViewCompat.j0(r3, r4)
            com.google.android.material.internal.NavigationMenuView r3 = r10.f24482a
            y3.k r4 = r10.f24486e
            r3.setAdapter(r4)
        L_0x02e2:
            com.google.android.material.internal.NavigationMenuView r3 = r10.f24482a
            r0.addView(r3)
            r3 = 28
            boolean r4 = r2.hasValue(r3)
            if (r4 == 0) goto L_0x030d
            r4 = 0
            int r3 = r2.getResourceId(r3, r4)
            y3.k r4 = r10.f24486e
            if (r4 == 0) goto L_0x02fb
            r5 = 1
            r4.f24472f = r5
        L_0x02fb:
            android.view.MenuInflater r4 = r18.getMenuInflater()
            r4.inflate(r3, r14)
            y3.k r3 = r10.f24486e
            r4 = 0
            if (r3 == 0) goto L_0x0309
            r3.f24472f = r4
        L_0x0309:
            r10.e(r4)
            goto L_0x030e
        L_0x030d:
            r4 = 0
        L_0x030e:
            r3 = 9
            boolean r5 = r2.hasValue(r3)
            if (r5 == 0) goto L_0x0330
            int r2 = r2.getResourceId(r3, r4)
            android.view.LayoutInflater r3 = r10.f24487f
            android.widget.LinearLayout r5 = r10.f24483b
            android.view.View r2 = r3.inflate(r2, r5, r4)
            android.widget.LinearLayout r3 = r10.f24483b
            r3.addView(r2)
            com.google.android.material.internal.NavigationMenuView r2 = r10.f24482a
            int r3 = r2.getPaddingBottom()
            r2.setPadding(r4, r4, r4, r3)
        L_0x0330:
            r1.Z()
            A3.w r1 = new A3.w
            r2 = 0
            r1.<init>(r0, r2)
            r0.f14102n = r1
            android.view.ViewTreeObserver r1 = r18.getViewTreeObserver()
            A3.w r2 = r0.f14102n
            r1.addOnGlobalLayoutListener(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.NavigationView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private MenuInflater getMenuInflater() {
        if (this.f14101m == null) {
            this.f14101m = new h(getContext());
        }
        return this.f14101m;
    }

    public final void a(C0826a aVar) {
        boolean z9;
        int i6 = ((C1385d) h().second).f20337a;
        z3.h hVar = this.f14109u;
        C0826a aVar2 = hVar.f24660f;
        hVar.f24660f = aVar;
        float f9 = aVar.f15470c;
        if (aVar2 != null) {
            if (aVar.f15471d == 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            hVar.c(f9, i6, z9);
        }
        if (this.f14106r) {
            this.f14105q = C1041a.c(hVar.f24655a.getInterpolation(f9), 0, this.f14107s);
            g(getWidth(), getHeight());
        }
    }

    public final void b() {
        Pair h5 = h();
        DrawerLayout drawerLayout = (DrawerLayout) h5.first;
        z3.h hVar = this.f14109u;
        C0826a aVar = hVar.f24660f;
        hVar.f24660f = null;
        if (aVar == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.c(this, true);
            return;
        }
        int i6 = ((C1385d) h5.second).f20337a;
        int i9 = c.f33a;
        hVar.b(aVar, i6, new A3.b(drawerLayout, this, 0), new a((Object) drawerLayout, 0));
    }

    public final void c(C0826a aVar) {
        h();
        this.f14109u.f24660f = aVar;
    }

    public final void d() {
        h();
        this.f14109u.a();
        if (this.f14106r && this.f14105q != 0) {
            this.f14105q = 0;
            g(getWidth(), getHeight());
        }
    }

    public final void dispatchDraw(Canvas canvas) {
        F3.v vVar = this.f14108t;
        if (vVar.b()) {
            Path path = vVar.f1288e;
            if (!path.isEmpty()) {
                canvas.save();
                canvas.clipPath(path);
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
            }
        }
        super.dispatchDraw(canvas);
    }

    public final ColorStateList e(int i6) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i6, typedValue, true)) {
            return null;
        }
        ColorStateList d9 = e.d(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i9 = typedValue.data;
        int defaultColor = d9.getDefaultColor();
        int[] iArr = f14096y;
        return new ColorStateList(new int[][]{iArr, x, FrameLayout.EMPTY_STATE_SET}, new int[]{d9.getColorForState(iArr, defaultColor), i9, defaultColor});
    }

    public final InsetDrawable f(V v9, ColorStateList colorStateList) {
        TypedArray typedArray = (TypedArray) v9.f16483c;
        g gVar = new g(k.a(getContext(), typedArray.getResourceId(17, 0), typedArray.getResourceId(18, 0)).a());
        gVar.l(colorStateList);
        return new InsetDrawable(gVar, typedArray.getDimensionPixelSize(22, 0), typedArray.getDimensionPixelSize(23, 0), typedArray.getDimensionPixelSize(21, 0), typedArray.getDimensionPixelSize(20, 0));
    }

    public final void g(int i6, int i9) {
        boolean z9;
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof C1385d)) {
            if ((this.f14105q > 0 || this.f14106r) && (getBackground() instanceof g)) {
                if (Gravity.getAbsoluteGravity(((C1385d) getLayoutParams()).f20337a, ViewCompat.s(this)) == 3) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                g gVar = (g) getBackground();
                j f9 = gVar.f1209a.f1191a.f();
                float f10 = (float) this.f14105q;
                f9.f1235e = new F3.a(f10);
                f9.f1236f = new F3.a(f10);
                f9.f1237g = new F3.a(f10);
                f9.f1238h = new F3.a(f10);
                if (z9) {
                    f9.f1235e = new F3.a(0.0f);
                    f9.f1238h = new F3.a(0.0f);
                } else {
                    f9.f1236f = new F3.a(0.0f);
                    f9.f1237g = new F3.a(0.0f);
                }
                k a3 = f9.a();
                gVar.setShapeAppearanceModel(a3);
                F3.v vVar = this.f14108t;
                vVar.f1286c = a3;
                vVar.c();
                vVar.a(this);
                vVar.f1287d = new RectF(0.0f, 0.0f, (float) i6, (float) i9);
                vVar.c();
                vVar.a(this);
                vVar.f1285b = true;
                vVar.a(this);
            }
        }
    }

    public z3.h getBackHelper() {
        return this.f14109u;
    }

    public MenuItem getCheckedItem() {
        return this.f14098i.f24486e.f24471e;
    }

    public int getDividerInsetEnd() {
        return this.f14098i.f24500t;
    }

    public int getDividerInsetStart() {
        return this.f14098i.f24499s;
    }

    public int getHeaderCount() {
        return this.f14098i.f24483b.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.f14098i.f24493m;
    }

    public int getItemHorizontalPadding() {
        return this.f14098i.f24495o;
    }

    public int getItemIconPadding() {
        return this.f14098i.f24497q;
    }

    public ColorStateList getItemIconTintList() {
        return this.f14098i.f24492l;
    }

    public int getItemMaxLines() {
        return this.f14098i.f24504y;
    }

    public ColorStateList getItemTextColor() {
        return this.f14098i.f24491k;
    }

    public int getItemVerticalPadding() {
        return this.f14098i.f24496p;
    }

    public Menu getMenu() {
        return this.f14097h;
    }

    public int getSubheaderInsetEnd() {
        return this.f14098i.f24502v;
    }

    public int getSubheaderInsetStart() {
        return this.f14098i.f24501u;
    }

    public final Pair h() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof C1385d)) {
            return new Pair((DrawerLayout) parent, (C1385d) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    public final void onAttachedToWindow() {
        z3.c cVar;
        super.onAttachedToWindow();
        i0.w(this);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            V v9 = this.f14110v;
            if (((z3.c) v9.f16482b) != null) {
                DrawerLayout drawerLayout = (DrawerLayout) parent;
                A3.v vVar = this.f14111w;
                if (vVar == null) {
                    drawerLayout.getClass();
                } else {
                    ArrayList arrayList = drawerLayout.f7534t;
                    if (arrayList != null) {
                        arrayList.remove(vVar);
                    }
                }
                drawerLayout.a(vVar);
                if (DrawerLayout.n(this) && (cVar = (z3.c) v9.f16482b) != null) {
                    cVar.b((b) v9.f16483c, (View) v9.f16484d, true);
                }
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f14102n);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            A3.v vVar = this.f14111w;
            if (vVar == null) {
                drawerLayout.getClass();
                return;
            }
            ArrayList arrayList = drawerLayout.f7534t;
            if (arrayList != null) {
                arrayList.remove(vVar);
            }
        }
    }

    public final void onMeasure(int i6, int i9) {
        int mode = View.MeasureSpec.getMode(i6);
        int i10 = this.f14099k;
        if (mode == Integer.MIN_VALUE) {
            i6 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i6), i10), 1073741824);
        } else if (mode == 0) {
            i6 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        }
        super.onMeasure(i6, i9);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof y)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        y yVar = (y) parcelable;
        super.onRestoreInstanceState(yVar.f7980a);
        this.f14097h.t(yVar.f127c);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [A3.y, android.os.Parcelable, b0.b] */
    public final Parcelable onSaveInstanceState() {
        ? bVar = new C0330b(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        bVar.f127c = bundle;
        this.f14097h.v(bundle);
        return bVar;
    }

    public final void onSizeChanged(int i6, int i9, int i10, int i11) {
        super.onSizeChanged(i6, i9, i10, i11);
        g(i6, i9);
    }

    public void setBottomInsetScrimEnabled(boolean z9) {
        this.f14104p = z9;
    }

    public void setCheckedItem(int i6) {
        MenuItem findItem = this.f14097h.findItem(i6);
        if (findItem != null) {
            this.f14098i.f24486e.k((m) findItem);
        }
    }

    public void setDividerInsetEnd(int i6) {
        s sVar = this.f14098i;
        sVar.f24500t = i6;
        sVar.e(false);
    }

    public void setDividerInsetStart(int i6) {
        s sVar = this.f14098i;
        sVar.f24499s = i6;
        sVar.e(false);
    }

    public void setElevation(float f9) {
        super.setElevation(f9);
        i0.t(this, f9);
    }

    public void setForceCompatClippingEnabled(boolean z9) {
        F3.v vVar = this.f14108t;
        if (z9 != vVar.f1284a) {
            vVar.f1284a = z9;
            vVar.a(this);
        }
    }

    public void setItemBackground(Drawable drawable) {
        s sVar = this.f14098i;
        sVar.f24493m = drawable;
        sVar.e(false);
    }

    public void setItemBackgroundResource(int i6) {
        setItemBackground(e.e(getContext(), i6));
    }

    public void setItemHorizontalPadding(int i6) {
        s sVar = this.f14098i;
        sVar.f24495o = i6;
        sVar.e(false);
    }

    public void setItemHorizontalPaddingResource(int i6) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i6);
        s sVar = this.f14098i;
        sVar.f24495o = dimensionPixelSize;
        sVar.e(false);
    }

    public void setItemIconPadding(int i6) {
        s sVar = this.f14098i;
        sVar.f24497q = i6;
        sVar.e(false);
    }

    public void setItemIconPaddingResource(int i6) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i6);
        s sVar = this.f14098i;
        sVar.f24497q = dimensionPixelSize;
        sVar.e(false);
    }

    public void setItemIconSize(int i6) {
        s sVar = this.f14098i;
        if (sVar.f24498r != i6) {
            sVar.f24498r = i6;
            sVar.f24503w = true;
            sVar.e(false);
        }
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        s sVar = this.f14098i;
        sVar.f24492l = colorStateList;
        sVar.e(false);
    }

    public void setItemMaxLines(int i6) {
        s sVar = this.f14098i;
        sVar.f24504y = i6;
        sVar.e(false);
    }

    public void setItemTextAppearance(int i6) {
        s sVar = this.f14098i;
        sVar.f24490i = i6;
        sVar.e(false);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z9) {
        s sVar = this.f14098i;
        sVar.j = z9;
        sVar.e(false);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        s sVar = this.f14098i;
        sVar.f24491k = colorStateList;
        sVar.e(false);
    }

    public void setItemVerticalPadding(int i6) {
        s sVar = this.f14098i;
        sVar.f24496p = i6;
        sVar.e(false);
    }

    public void setItemVerticalPaddingResource(int i6) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i6);
        s sVar = this.f14098i;
        sVar.f24496p = dimensionPixelSize;
        sVar.e(false);
    }

    public void setNavigationItemSelectedListener(x xVar) {
        this.j = xVar;
    }

    public void setOverScrollMode(int i6) {
        super.setOverScrollMode(i6);
        s sVar = this.f14098i;
        if (sVar != null) {
            sVar.f24480B = i6;
            NavigationMenuView navigationMenuView = sVar.f24482a;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i6);
            }
        }
    }

    public void setSubheaderInsetEnd(int i6) {
        s sVar = this.f14098i;
        sVar.f24502v = i6;
        sVar.e(false);
    }

    public void setSubheaderInsetStart(int i6) {
        s sVar = this.f14098i;
        sVar.f24501u = i6;
        sVar.e(false);
    }

    public void setTopInsetScrimEnabled(boolean z9) {
        this.f14103o = z9;
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem findItem = this.f14097h.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.f14098i.f24486e.k((m) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
