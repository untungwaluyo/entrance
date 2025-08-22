package com.google.android.material.sidesheet;

import A1.c;
import F3.g;
import F3.k;
import G.b;
import G3.f;
import G3.h;
import Q2.e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import c0.d;
import d.C0826a;
import g3.C0975a;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.j;

public class SideSheetBehavior<V extends View> extends b implements z3.b {

    /* renamed from: a  reason: collision with root package name */
    public e f14112a;

    /* renamed from: b  reason: collision with root package name */
    public final g f14113b;

    /* renamed from: c  reason: collision with root package name */
    public final ColorStateList f14114c;

    /* renamed from: d  reason: collision with root package name */
    public final k f14115d;

    /* renamed from: e  reason: collision with root package name */
    public final h f14116e = new h(this);

    /* renamed from: f  reason: collision with root package name */
    public final float f14117f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f14118g = true;

    /* renamed from: h  reason: collision with root package name */
    public int f14119h = 5;

    /* renamed from: i  reason: collision with root package name */
    public d f14120i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public final float f14121k = 0.1f;

    /* renamed from: l  reason: collision with root package name */
    public int f14122l;

    /* renamed from: m  reason: collision with root package name */
    public int f14123m;

    /* renamed from: n  reason: collision with root package name */
    public int f14124n;

    /* renamed from: o  reason: collision with root package name */
    public int f14125o;

    /* renamed from: p  reason: collision with root package name */
    public WeakReference f14126p;

    /* renamed from: q  reason: collision with root package name */
    public WeakReference f14127q;

    /* renamed from: r  reason: collision with root package name */
    public final int f14128r = -1;

    /* renamed from: s  reason: collision with root package name */
    public VelocityTracker f14129s;

    /* renamed from: t  reason: collision with root package name */
    public z3.h f14130t;

    /* renamed from: u  reason: collision with root package name */
    public int f14131u;

    /* renamed from: v  reason: collision with root package name */
    public final LinkedHashSet f14132v = new LinkedHashSet();

    /* renamed from: w  reason: collision with root package name */
    public final G3.e f14133w = new G3.e(this, 0);

    public SideSheetBehavior() {
    }

    public final void a(C0826a aVar) {
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z9;
        z3.h hVar = this.f14130t;
        if (hVar != null) {
            e eVar = this.f14112a;
            int i6 = 5;
            if (!(eVar == null || eVar.o() == 0)) {
                i6 = 3;
            }
            C0826a aVar2 = hVar.f24660f;
            hVar.f24660f = aVar;
            if (aVar2 != null) {
                if (aVar.f15471d == 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                hVar.c(aVar.f15470c, i6, z9);
            }
            WeakReference weakReference = this.f14126p;
            if (weakReference != null && weakReference.get() != null) {
                View view2 = (View) this.f14126p.get();
                WeakReference weakReference2 = this.f14127q;
                if (weakReference2 != null) {
                    view = (View) weakReference2.get();
                } else {
                    view = null;
                }
                if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
                    float scaleX = view2.getScaleX();
                    this.f14112a.D(marginLayoutParams, (int) ((scaleX * ((float) this.f14122l)) + ((float) this.f14125o)));
                    view.requestLayout();
                }
            }
        }
    }

    public final void b() {
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        z3.h hVar = this.f14130t;
        if (hVar != null) {
            C0826a aVar = hVar.f24660f;
            G3.d dVar = null;
            hVar.f24660f = null;
            int i6 = 5;
            if (aVar == null || Build.VERSION.SDK_INT < 34) {
                v(5);
                return;
            }
            e eVar = this.f14112a;
            if (!(eVar == null || eVar.o() == 0)) {
                i6 = 3;
            }
            f fVar = new f((Object) this, 0);
            WeakReference weakReference = this.f14127q;
            if (weakReference != null) {
                view = (View) weakReference.get();
            } else {
                view = null;
            }
            if (!(view == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) == null)) {
                dVar = new G3.d(this, marginLayoutParams, this.f14112a.h(marginLayoutParams), view);
            }
            hVar.b(aVar, i6, fVar, dVar);
        }
    }

    public final void c(C0826a aVar) {
        z3.h hVar = this.f14130t;
        if (hVar != null) {
            hVar.f24660f = aVar;
        }
    }

    public final void d() {
        z3.h hVar = this.f14130t;
        if (hVar != null) {
            hVar.a();
        }
    }

    public final void g(G.e eVar) {
        this.f14126p = null;
        this.f14120i = null;
        this.f14130t = null;
    }

    public final void i() {
        this.f14126p = null;
        this.f14120i = null;
        this.f14130t = null;
    }

    public final boolean j(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        d dVar;
        VelocityTracker velocityTracker;
        if ((view.isShown() || ViewCompat.i(view) != null) && this.f14118g) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0 && (velocityTracker = this.f14129s) != null) {
                velocityTracker.recycle();
                this.f14129s = null;
            }
            if (this.f14129s == null) {
                this.f14129s = VelocityTracker.obtain();
            }
            this.f14129s.addMovement(motionEvent);
            if (actionMasked == 0) {
                this.f14131u = (int) motionEvent.getX();
            } else if ((actionMasked == 1 || actionMasked == 3) && this.j) {
                this.j = false;
                return false;
            }
            if (this.j || (dVar = this.f14120i) == null || !dVar.q(motionEvent)) {
                return false;
            }
            return true;
        }
        this.j = true;
        return false;
    }

    /* JADX WARNING: type inference failed for: r0v18, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: type inference failed for: r0v26, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean k(androidx.coordinatorlayout.widget.CoordinatorLayout r10, android.view.View r11, int r12) {
        /*
            r9 = this;
            boolean r0 = androidx.core.view.ViewCompat.p(r10)
            r1 = 1
            if (r0 == 0) goto L_0x0010
            boolean r0 = androidx.core.view.ViewCompat.p(r11)
            if (r0 != 0) goto L_0x0010
            r11.setFitsSystemWindows(r1)
        L_0x0010:
            java.lang.ref.WeakReference r0 = r9.f14126p
            r2 = 0
            r3 = 5
            if (r0 != 0) goto L_0x0074
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r11)
            r9.f14126p = r0
            z3.h r0 = new z3.h
            r0.<init>(r11)
            r9.f14130t = r0
            F3.g r0 = r9.f14113b
            if (r0 == 0) goto L_0x003d
            androidx.core.view.ViewCompat.f0(r11, r0)
            F3.g r0 = r9.f14113b
            float r4 = r9.f14117f
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x0039
            float r4 = androidx.core.view.ViewCompat.n(r11)
        L_0x0039:
            r0.k(r4)
            goto L_0x0044
        L_0x003d:
            android.content.res.ColorStateList r0 = r9.f14114c
            if (r0 == 0) goto L_0x0044
            androidx.core.view.ViewCompat.g0(r11, r0)
        L_0x0044:
            int r0 = r9.f14119h
            if (r0 != r3) goto L_0x004a
            r0 = 4
            goto L_0x004b
        L_0x004a:
            r0 = 0
        L_0x004b:
            int r4 = r11.getVisibility()
            if (r4 == r0) goto L_0x0054
            r11.setVisibility(r0)
        L_0x0054:
            r9.z()
            int r0 = androidx.core.view.ViewCompat.q(r11)
            if (r0 != 0) goto L_0x0060
            androidx.core.view.ViewCompat.j0(r11, r1)
        L_0x0060:
            java.lang.CharSequence r0 = androidx.core.view.ViewCompat.i(r11)
            if (r0 != 0) goto L_0x0074
            android.content.res.Resources r0 = r11.getResources()
            r4 = 2131821245(0x7f1102bd, float:1.9275228E38)
            java.lang.String r0 = r0.getString(r4)
            androidx.core.view.ViewCompat.e0(r11, r0)
        L_0x0074:
            android.view.ViewGroup$LayoutParams r0 = r11.getLayoutParams()
            G.e r0 = (G.e) r0
            int r0 = r0.f1362c
            int r0 = android.view.Gravity.getAbsoluteGravity(r0, r12)
            r4 = 3
            if (r0 != r4) goto L_0x0085
            r0 = 1
            goto L_0x0086
        L_0x0085:
            r0 = 0
        L_0x0086:
            Q2.e r5 = r9.f14112a
            if (r5 == 0) goto L_0x0090
            int r5 = r5.o()
            if (r5 == r0) goto L_0x012b
        L_0x0090:
            F3.k r5 = r9.f14115d
            r6 = 0
            r7 = 0
            if (r0 != 0) goto L_0x00e0
            G3.a r0 = new G3.a
            r8 = 1
            r0.<init>(r9, r8)
            r9.f14112a = r0
            if (r5 == 0) goto L_0x012b
            java.lang.ref.WeakReference r0 = r9.f14126p
            if (r0 == 0) goto L_0x00bb
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L_0x00bb
            android.view.ViewGroup$LayoutParams r8 = r0.getLayoutParams()
            boolean r8 = r8 instanceof G.e
            if (r8 == 0) goto L_0x00bb
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            r6 = r0
            G.e r6 = (G.e) r6
        L_0x00bb:
            if (r6 == 0) goto L_0x00c2
            int r0 = r6.rightMargin
            if (r0 <= 0) goto L_0x00c2
            goto L_0x012b
        L_0x00c2:
            F3.j r0 = r5.f()
            F3.a r5 = new F3.a
            r5.<init>(r7)
            r0.f1236f = r5
            F3.a r5 = new F3.a
            r5.<init>(r7)
            r0.f1237g = r5
            F3.k r0 = r0.a()
            F3.g r5 = r9.f14113b
            if (r5 == 0) goto L_0x012b
            r5.setShapeAppearanceModel(r0)
            goto L_0x012b
        L_0x00e0:
            if (r0 != r1) goto L_0x01ce
            G3.a r0 = new G3.a
            r8 = 0
            r0.<init>(r9, r8)
            r9.f14112a = r0
            if (r5 == 0) goto L_0x012b
            java.lang.ref.WeakReference r0 = r9.f14126p
            if (r0 == 0) goto L_0x0107
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L_0x0107
            android.view.ViewGroup$LayoutParams r8 = r0.getLayoutParams()
            boolean r8 = r8 instanceof G.e
            if (r8 == 0) goto L_0x0107
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            r6 = r0
            G.e r6 = (G.e) r6
        L_0x0107:
            if (r6 == 0) goto L_0x010e
            int r0 = r6.leftMargin
            if (r0 <= 0) goto L_0x010e
            goto L_0x012b
        L_0x010e:
            F3.j r0 = r5.f()
            F3.a r5 = new F3.a
            r5.<init>(r7)
            r0.f1235e = r5
            F3.a r5 = new F3.a
            r5.<init>(r7)
            r0.f1238h = r5
            F3.k r0 = r0.a()
            F3.g r5 = r9.f14113b
            if (r5 == 0) goto L_0x012b
            r5.setShapeAppearanceModel(r0)
        L_0x012b:
            c0.d r0 = r9.f14120i
            if (r0 != 0) goto L_0x013c
            c0.d r0 = new c0.d
            android.content.Context r5 = r10.getContext()
            G3.e r6 = r9.f14133w
            r0.<init>(r5, r10, r6)
            r9.f14120i = r0
        L_0x013c:
            Q2.e r0 = r9.f14112a
            int r0 = r0.m(r11)
            r10.p(r11, r12)
            int r12 = r10.getWidth()
            r9.f14123m = r12
            Q2.e r12 = r9.f14112a
            int r12 = r12.n(r10)
            r9.f14124n = r12
            int r12 = r11.getWidth()
            r9.f14122l = r12
            android.view.ViewGroup$LayoutParams r12 = r11.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r12 = (android.view.ViewGroup.MarginLayoutParams) r12
            if (r12 == 0) goto L_0x0168
            Q2.e r5 = r9.f14112a
            int r12 = r5.b(r12)
            goto L_0x0169
        L_0x0168:
            r12 = 0
        L_0x0169:
            r9.f14125o = r12
            int r12 = r9.f14119h
            if (r12 == r1) goto L_0x0193
            r5 = 2
            if (r12 == r5) goto L_0x0193
            if (r12 == r4) goto L_0x019b
            if (r12 != r3) goto L_0x017d
            Q2.e r12 = r9.f14112a
            int r2 = r12.j()
            goto L_0x019b
        L_0x017d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Unexpected value: "
            r11.<init>(r12)
            int r12 = r9.f14119h
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L_0x0193:
            Q2.e r12 = r9.f14112a
            int r12 = r12.m(r11)
            int r2 = r0 - r12
        L_0x019b:
            androidx.core.view.ViewCompat.N(r11, r2)
            java.lang.ref.WeakReference r11 = r9.f14127q
            if (r11 != 0) goto L_0x01b4
            int r11 = r9.f14128r
            r12 = -1
            if (r11 == r12) goto L_0x01b4
            android.view.View r10 = r10.findViewById(r11)
            if (r10 == 0) goto L_0x01b4
            java.lang.ref.WeakReference r11 = new java.lang.ref.WeakReference
            r11.<init>(r10)
            r9.f14127q = r11
        L_0x01b4:
            java.util.LinkedHashSet r10 = r9.f14132v
            java.util.Iterator r10 = r10.iterator()
        L_0x01ba:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x01cd
            java.lang.Object r11 = r10.next()
            if (r11 != 0) goto L_0x01c7
            goto L_0x01ba
        L_0x01c7:
            java.lang.ClassCastException r10 = new java.lang.ClassCastException
            r10.<init>()
            throw r10
        L_0x01cd:
            return r1
        L_0x01ce:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Invalid sheet edge position value: "
            java.lang.String r12 = ". Must be 0 or 1."
            java.lang.String r11 = A1.c.g(r0, r11, r12)
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.k(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int):boolean");
    }

    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i6, int i9, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i6, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i10, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    public final void q(View view, Parcelable parcelable) {
        int i6 = ((G3.g) parcelable).f1422c;
        if (i6 == 1 || i6 == 2) {
            i6 = 5;
        }
        this.f14119h = i6;
    }

    public final Parcelable r(View view) {
        return new G3.g(View.BaseSavedState.EMPTY_STATE, this);
    }

    public final boolean u(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f14119h == 1 && actionMasked == 0) {
            return true;
        }
        if (x()) {
            this.f14120i.j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f14129s) != null) {
            velocityTracker.recycle();
            this.f14129s = null;
        }
        if (this.f14129s == null) {
            this.f14129s = VelocityTracker.obtain();
        }
        this.f14129s.addMovement(motionEvent);
        if (x() && actionMasked == 2 && !this.j && x()) {
            float abs = Math.abs(((float) this.f14131u) - motionEvent.getX());
            d dVar = this.f14120i;
            if (abs > ((float) dVar.f8929b)) {
                dVar.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.j;
    }

    public final void v(int i6) {
        String str;
        if (i6 == 1 || i6 == 2) {
            StringBuilder sb = new StringBuilder("STATE_");
            if (i6 == 1) {
                str = "DRAGGING";
            } else {
                str = "SETTLING";
            }
            throw new IllegalArgumentException(c.n(sb, str, " should not be set externally."));
        }
        WeakReference weakReference = this.f14126p;
        if (weakReference == null || weakReference.get() == null) {
            w(i6);
            return;
        }
        View view = (View) this.f14126p.get();
        G3.c cVar = new G3.c(this, i6, 0);
        ViewParent parent = view.getParent();
        if (parent == null || !parent.isLayoutRequested() || !ViewCompat.H(view)) {
            cVar.run();
        } else {
            view.post(cVar);
        }
    }

    public final void w(int i6) {
        View view;
        int i9;
        if (this.f14119h != i6) {
            this.f14119h = i6;
            WeakReference weakReference = this.f14126p;
            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                if (this.f14119h == 5) {
                    i9 = 4;
                } else {
                    i9 = 0;
                }
                if (view.getVisibility() != i9) {
                    view.setVisibility(i9);
                }
                Iterator it = this.f14132v.iterator();
                if (!it.hasNext()) {
                    z();
                    return;
                }
                throw c.f(it);
            }
        }
    }

    public final boolean x() {
        if (this.f14120i == null || (!this.f14118g && this.f14119h != 1)) {
            return false;
        }
        return true;
    }

    public final void y(View view, int i6, boolean z9) {
        int i9;
        if (i6 == 3) {
            i9 = this.f14112a.i();
        } else if (i6 == 5) {
            i9 = this.f14112a.j();
        } else {
            throw new IllegalArgumentException(j.e(i6, "Invalid state to get outer edge offset: "));
        }
        d dVar = this.f14120i;
        if (dVar == null || (!z9 ? !dVar.r(view, i9, view.getTop()) : !dVar.p(i9, view.getTop()))) {
            w(i6);
            return;
        }
        w(2);
        this.f14116e.b(i6);
    }

    public final void z() {
        View view;
        WeakReference weakReference = this.f14126p;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            ViewCompat.W(view, 262144);
            ViewCompat.W(view, 1048576);
            if (this.f14119h != 5) {
                ViewCompat.Y(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7300y, (CharSequence) null, new G3.b(this, 5));
            }
            if (this.f14119h != 3) {
                ViewCompat.Y(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7299w, (CharSequence) null, new G3.b(this, 3));
            }
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0975a.f16312H);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f14114c = com.bumptech.glide.d.j(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.f14115d = k.c(context, attributeSet, 0, 2131887081).a();
        }
        if (obtainStyledAttributes.hasValue(5)) {
            int resourceId = obtainStyledAttributes.getResourceId(5, -1);
            this.f14128r = resourceId;
            WeakReference weakReference = this.f14127q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f14127q = null;
            WeakReference weakReference2 = this.f14126p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1 && ViewCompat.I(view)) {
                    view.requestLayout();
                }
            }
        }
        k kVar = this.f14115d;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.f14113b = gVar;
            gVar.j(context);
            ColorStateList colorStateList = this.f14114c;
            if (colorStateList != null) {
                this.f14113b.l(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(16842801, typedValue, true);
                this.f14113b.setTint(typedValue.data);
            }
        }
        this.f14117f = obtainStyledAttributes.getDimension(2, -1.0f);
        this.f14118g = obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
