package c0;

import V.C0192b;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import b3.B;
import b3.C0334A;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import r3.b;

/* renamed from: c0.b  reason: case insensitive filesystem */
public abstract class C0428b extends C0192b {

    /* renamed from: k  reason: collision with root package name */
    public static final Rect f8912k = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: l  reason: collision with root package name */
    public static final C0334A f8913l = new C0334A(19);

    /* renamed from: m  reason: collision with root package name */
    public static final B f8914m = new B(19);

    /* renamed from: a  reason: collision with root package name */
    public final Rect f8915a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    public final Rect f8916b = new Rect();

    /* renamed from: c  reason: collision with root package name */
    public final Rect f8917c = new Rect();

    /* renamed from: d  reason: collision with root package name */
    public final int[] f8918d = new int[2];

    /* renamed from: e  reason: collision with root package name */
    public final AccessibilityManager f8919e;

    /* renamed from: f  reason: collision with root package name */
    public final Chip f8920f;

    /* renamed from: g  reason: collision with root package name */
    public C0427a f8921g;

    /* renamed from: h  reason: collision with root package name */
    public int f8922h = Integer.MIN_VALUE;

    /* renamed from: i  reason: collision with root package name */
    public int f8923i = Integer.MIN_VALUE;
    public int j = Integer.MIN_VALUE;

    public C0428b(Chip chip) {
        this.f8920f = chip;
        this.f8919e = (AccessibilityManager) chip.getContext().getSystemService("accessibility");
        chip.setFocusable(true);
        if (ViewCompat.q(chip) == 0) {
            ViewCompat.j0(chip, 1);
        }
    }

    public final boolean a(int i6) {
        if (this.f8923i != i6) {
            return false;
        }
        this.f8923i = Integer.MIN_VALUE;
        b bVar = (b) this;
        if (i6 == 1) {
            Chip chip = bVar.f22800n;
            chip.f13907n = false;
            chip.refreshDrawableState();
        }
        h(i6, 8);
        return true;
    }

    public final AccessibilityNodeInfoCompat b(int i6) {
        boolean z9;
        AccessibilityNodeInfoCompat P9 = AccessibilityNodeInfoCompat.P();
        P9.h0(true);
        P9.j0(true);
        P9.b0("android.view.View");
        Rect rect = f8912k;
        P9.X(rect);
        P9.Y(rect);
        Chip chip = this.f8920f;
        P9.r0(chip);
        f(i6, P9);
        if (P9.v() == null && P9.p() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f8916b;
        P9.k(rect2);
        if (!rect2.equals(rect)) {
            int i9 = P9.i();
            if ((i9 & 64) != 0) {
                throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            } else if ((i9 & 128) == 0) {
                P9.p0(chip.getContext().getPackageName());
                P9.z0(chip, i6);
                if (this.f8922h == i6) {
                    P9.V(true);
                    P9.a(128);
                } else {
                    P9.V(false);
                    P9.a(64);
                }
                if (this.f8923i == i6) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z9) {
                    P9.a(2);
                } else if (P9.F()) {
                    P9.a(1);
                }
                P9.k0(z9);
                int[] iArr = this.f8918d;
                chip.getLocationOnScreen(iArr);
                Rect rect3 = this.f8915a;
                P9.l(rect3);
                if (rect3.equals(rect)) {
                    P9.k(rect3);
                    if (P9.f7260b != -1) {
                        AccessibilityNodeInfoCompat P10 = AccessibilityNodeInfoCompat.P();
                        for (int i10 = P9.f7260b; i10 != -1; i10 = P10.f7260b) {
                            P10.s0(chip, -1);
                            P10.X(rect);
                            f(i10, P10);
                            P10.k(rect2);
                            rect3.offset(rect2.left, rect2.top);
                        }
                        P10.T();
                    }
                    rect3.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
                }
                Rect rect4 = this.f8917c;
                if (chip.getLocalVisibleRect(rect4)) {
                    rect4.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
                    if (rect3.intersect(rect4)) {
                        P9.Y(rect3);
                        if (!rect3.isEmpty() && chip.getWindowVisibility() == 0) {
                            ViewParent parent = chip.getParent();
                            while (true) {
                                if (parent instanceof View) {
                                    View view = (View) parent;
                                    if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                                        break;
                                    }
                                    parent = view.getParent();
                                } else if (parent != null) {
                                    P9.D0(true);
                                }
                            }
                        }
                    }
                }
                return P9;
            } else {
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
        } else {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
    }

    public abstract void c(ArrayList arrayList);

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: androidx.core.view.accessibility.AccessibilityNodeInfoCompat} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: androidx.core.view.accessibility.AccessibilityNodeInfoCompat} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v14, resolved type: androidx.core.view.accessibility.AccessibilityNodeInfoCompat} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v15, resolved type: androidx.core.view.accessibility.AccessibilityNodeInfoCompat} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0104  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(int r20, android.graphics.Rect r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r0.c(r3)
            u.j r4 = new u.j
            r4.<init>()
            r6 = 0
        L_0x0014:
            int r7 = r3.size()
            if (r6 >= r7) goto L_0x0038
            java.lang.Object r7 = r3.get(r6)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat r7 = r0.b(r7)
            java.lang.Object r8 = r3.get(r6)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            r4.d(r8, r7)
            int r6 = r6 + 1
            goto L_0x0014
        L_0x0038:
            int r3 = r0.f8923i
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 != r7) goto L_0x0040
            r3 = 0
            goto L_0x0046
        L_0x0040:
            java.lang.Object r3 = r4.c(r3)
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat r3 = (androidx.core.view.accessibility.AccessibilityNodeInfoCompat) r3
        L_0x0046:
            r8 = 1
            b3.A r9 = f8913l
            b3.B r10 = f8914m
            com.google.android.material.chip.Chip r11 = r0.f8920f
            r12 = 2
            if (r1 == r8) goto L_0x015c
            if (r1 == r12) goto L_0x015c
            r12 = 130(0x82, float:1.82E-43)
            r14 = 66
            r15 = 33
            r6 = 17
            if (r1 == r6) goto L_0x006b
            if (r1 == r15) goto L_0x006b
            if (r1 == r14) goto L_0x006b
            if (r1 != r12) goto L_0x0063
            goto L_0x006b
        L_0x0063:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1.<init>(r2)
            throw r1
        L_0x006b:
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            int r5 = r0.f8923i
            java.lang.String r13 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            if (r5 == r7) goto L_0x0080
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat r2 = r0.e(r5)
            r2.k(r8)
        L_0x007d:
            r18 = -1
            goto L_0x00b5
        L_0x0080:
            if (r2 == 0) goto L_0x0086
            r8.set(r2)
            goto L_0x007d
        L_0x0086:
            int r2 = r11.getWidth()
            int r5 = r11.getHeight()
            if (r1 == r6) goto L_0x00af
            if (r1 == r15) goto L_0x00a8
            if (r1 == r14) goto L_0x00a2
            if (r1 != r12) goto L_0x009c
            r5 = -1
            r11 = 0
            r8.set(r11, r5, r2, r5)
            goto L_0x007d
        L_0x009c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r13)
            throw r1
        L_0x00a2:
            r2 = -1
            r11 = 0
            r8.set(r2, r11, r2, r5)
            goto L_0x007d
        L_0x00a8:
            r11 = 0
            r18 = -1
            r8.set(r11, r5, r2, r5)
            goto L_0x00b5
        L_0x00af:
            r11 = 0
            r18 = -1
            r8.set(r2, r11, r2, r5)
        L_0x00b5:
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>(r8)
            if (r1 == r6) goto L_0x00eb
            if (r1 == r15) goto L_0x00e0
            if (r1 == r14) goto L_0x00d4
            if (r1 != r12) goto L_0x00ce
            int r5 = r8.height()
            r6 = 1
            int r5 = r5 + r6
            int r5 = -r5
            r14 = 0
            r2.offset(r14, r5)
            goto L_0x00f5
        L_0x00ce:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r13)
            throw r1
        L_0x00d4:
            r6 = 1
            r14 = 0
            int r5 = r8.width()
            int r5 = r5 + r6
            int r5 = -r5
            r2.offset(r5, r14)
            goto L_0x00f5
        L_0x00e0:
            r6 = 1
            r14 = 0
            int r5 = r8.height()
            int r5 = r5 + r6
            r2.offset(r14, r5)
            goto L_0x00f5
        L_0x00eb:
            r6 = 1
            r14 = 0
            int r5 = r8.width()
            int r5 = r5 + r6
            r2.offset(r5, r14)
        L_0x00f5:
            r10.getClass()
            int r5 = r4.f23411c
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>()
            r11 = 0
            r16 = 0
        L_0x0102:
            if (r11 >= r5) goto L_0x0158
            java.lang.Object[] r10 = r4.f23410b
            r10 = r10[r11]
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat r10 = (androidx.core.view.accessibility.AccessibilityNodeInfoCompat) r10
            if (r10 != r3) goto L_0x010d
            goto L_0x0155
        L_0x010d:
            r9.getClass()
            r10.k(r6)
            boolean r12 = android.support.v4.media.session.i.r(r1, r8, r6)
            if (r12 != 0) goto L_0x011a
            goto L_0x0155
        L_0x011a:
            boolean r12 = android.support.v4.media.session.i.r(r1, r8, r2)
            if (r12 != 0) goto L_0x0121
            goto L_0x0150
        L_0x0121:
            boolean r12 = android.support.v4.media.session.i.c(r1, r8, r6, r2)
            if (r12 == 0) goto L_0x0128
            goto L_0x0150
        L_0x0128:
            boolean r12 = android.support.v4.media.session.i.c(r1, r8, r2, r6)
            if (r12 == 0) goto L_0x012f
            goto L_0x0155
        L_0x012f:
            int r12 = android.support.v4.media.session.i.s(r1, r8, r6)
            int r13 = android.support.v4.media.session.i.t(r1, r8, r6)
            int r15 = r12 * 13
            int r15 = r15 * r12
            int r13 = r13 * r13
            int r13 = r13 + r15
            int r12 = android.support.v4.media.session.i.s(r1, r8, r2)
            int r15 = android.support.v4.media.session.i.t(r1, r8, r2)
            int r17 = r12 * 13
            int r17 = r17 * r12
            int r15 = r15 * r15
            int r15 = r15 + r17
            if (r13 >= r15) goto L_0x0155
        L_0x0150:
            r2.set(r6)
            r16 = r10
        L_0x0155:
            int r11 = r11 + 1
            goto L_0x0102
        L_0x0158:
            r1 = r16
            goto L_0x01c6
        L_0x015c:
            r14 = 0
            r18 = -1
            int r2 = androidx.core.view.ViewCompat.s(r11)
            r5 = 1
            if (r2 != r5) goto L_0x0168
            r2 = 1
            goto L_0x0169
        L_0x0168:
            r2 = 0
        L_0x0169:
            r10.getClass()
            int r5 = r4.f23411c
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r5)
            r11 = 0
        L_0x0174:
            if (r11 >= r5) goto L_0x0182
            java.lang.Object[] r8 = r4.f23410b
            r8 = r8[r11]
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat r8 = (androidx.core.view.accessibility.AccessibilityNodeInfoCompat) r8
            r6.add(r8)
            int r11 = r11 + 1
            goto L_0x0174
        L_0x0182:
            c0.c r5 = new c0.c
            r5.<init>(r2, r9)
            java.util.Collections.sort(r6, r5)
            r2 = 1
            if (r1 == r2) goto L_0x01ad
            if (r1 != r12) goto L_0x01a5
            int r1 = r6.size()
            if (r3 != 0) goto L_0x0197
            r5 = -1
            goto L_0x019b
        L_0x0197:
            int r5 = r6.lastIndexOf(r3)
        L_0x019b:
            int r5 = r5 + r2
            if (r5 >= r1) goto L_0x01a3
            java.lang.Object r6 = r6.get(r5)
            goto L_0x01c1
        L_0x01a3:
            r6 = 0
            goto L_0x01c1
        L_0x01a5:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}."
            r1.<init>(r2)
            throw r1
        L_0x01ad:
            int r1 = r6.size()
            if (r3 != 0) goto L_0x01b5
        L_0x01b3:
            r2 = 1
            goto L_0x01ba
        L_0x01b5:
            int r1 = r6.indexOf(r3)
            goto L_0x01b3
        L_0x01ba:
            int r1 = r1 - r2
            if (r1 < 0) goto L_0x01a3
            java.lang.Object r6 = r6.get(r1)
        L_0x01c1:
            r16 = r6
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat r16 = (androidx.core.view.accessibility.AccessibilityNodeInfoCompat) r16
            goto L_0x0158
        L_0x01c6:
            if (r1 != 0) goto L_0x01c9
            goto L_0x01de
        L_0x01c9:
            int r2 = r4.f23411c
            r5 = 0
        L_0x01cc:
            if (r5 >= r2) goto L_0x01d9
            java.lang.Object[] r3 = r4.f23410b
            r3 = r3[r5]
            if (r3 != r1) goto L_0x01d6
            r13 = r5
            goto L_0x01da
        L_0x01d6:
            int r5 = r5 + 1
            goto L_0x01cc
        L_0x01d9:
            r13 = -1
        L_0x01da:
            int[] r1 = r4.f23409a
            r7 = r1[r13]
        L_0x01de:
            boolean r1 = r0.g(r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c0.C0428b.d(int, android.graphics.Rect):boolean");
    }

    public final AccessibilityNodeInfoCompat e(int i6) {
        if (i6 != -1) {
            return b(i6);
        }
        Chip chip = this.f8920f;
        AccessibilityNodeInfoCompat Q = AccessibilityNodeInfoCompat.Q(chip);
        ViewCompat.Q(chip, Q);
        ArrayList arrayList = new ArrayList();
        c(arrayList);
        if (Q.m() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                Q.d(chip, ((Integer) arrayList.get(i9)).intValue());
            }
            return Q;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    public abstract void f(int i6, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat);

    public final boolean g(int i6) {
        int i9;
        Chip chip = this.f8920f;
        if ((!chip.isFocused() && !chip.requestFocus()) || (i9 = this.f8923i) == i6) {
            return false;
        }
        if (i9 != Integer.MIN_VALUE) {
            a(i9);
        }
        if (i6 == Integer.MIN_VALUE) {
            return false;
        }
        this.f8923i = i6;
        b bVar = (b) this;
        if (i6 == 1) {
            Chip chip2 = bVar.f22800n;
            chip2.f13907n = true;
            chip2.refreshDrawableState();
        }
        h(i6, 8);
        return true;
    }

    public final AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View view) {
        if (this.f8921g == null) {
            this.f8921g = new C0427a(this);
        }
        return this.f8921g;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000e, code lost:
        r0 = r5.f8920f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(int r6, int r7) {
        /*
            r5 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r6 == r0) goto L_0x0089
            android.view.accessibility.AccessibilityManager r0 = r5.f8919e
            boolean r0 = r0.isEnabled()
            if (r0 != 0) goto L_0x000e
            goto L_0x0089
        L_0x000e:
            com.google.android.material.chip.Chip r0 = r5.f8920f
            android.view.ViewParent r1 = r0.getParent()
            if (r1 != 0) goto L_0x0017
            return
        L_0x0017:
            r2 = -1
            if (r6 == r2) goto L_0x007f
            android.view.accessibility.AccessibilityEvent r7 = android.view.accessibility.AccessibilityEvent.obtain(r7)
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat r2 = r5.e(r6)
            java.util.List r3 = r7.getText()
            java.lang.CharSequence r4 = r2.v()
            r3.add(r4)
            java.lang.CharSequence r3 = r2.p()
            r7.setContentDescription(r3)
            boolean r3 = r2.K()
            r7.setScrollable(r3)
            boolean r3 = r2.J()
            r7.setPassword(r3)
            boolean r3 = r2.E()
            r7.setEnabled(r3)
            boolean r3 = r2.B()
            r7.setChecked(r3)
            java.util.List r3 = r7.getText()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x0069
            java.lang.CharSequence r3 = r7.getContentDescription()
            if (r3 == 0) goto L_0x0061
            goto L_0x0069
        L_0x0061:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r7 = "Callbacks must add text or a content description in populateEventForVirtualViewId()"
            r6.<init>(r7)
            throw r6
        L_0x0069:
            java.lang.CharSequence r2 = r2.n()
            r7.setClassName(r2)
            r7.setSource(r0, r6)
            android.content.Context r6 = r0.getContext()
            java.lang.String r6 = r6.getPackageName()
            r7.setPackageName(r6)
            goto L_0x0086
        L_0x007f:
            android.view.accessibility.AccessibilityEvent r7 = android.view.accessibility.AccessibilityEvent.obtain(r7)
            r0.onInitializeAccessibilityEvent(r7)
        L_0x0086:
            r1.requestSendAccessibilityEvent(r0, r7)
        L_0x0089:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c0.C0428b.h(int, int):void");
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        Chip chip = ((b) this).f22800n;
        accessibilityNodeInfoCompat.Z(chip.d());
        accessibilityNodeInfoCompat.c0(chip.isClickable());
        accessibilityNodeInfoCompat.b0(chip.getAccessibilityClassName());
        CharSequence text = chip.getText();
        if (Build.VERSION.SDK_INT >= 23) {
            accessibilityNodeInfoCompat.B0(text);
        } else {
            accessibilityNodeInfoCompat.f0(text);
        }
    }
}
