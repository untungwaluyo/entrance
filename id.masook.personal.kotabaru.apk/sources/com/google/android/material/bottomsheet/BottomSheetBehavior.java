package com.google.android.material.bottomsheet;

import A1.c;
import D5.a;
import F3.g;
import F3.k;
import G.b;
import G3.e;
import G3.h;
import I.C0032a;
import J1.C;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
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
import com.facebook.stetho.server.http.HttpStatus;
import d.C0826a;
import g3.C0975a;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.j;
import n3.C1441a;
import n3.C1442b;
import u0.C1750a;
import y3.D;
import z3.f;

public class BottomSheetBehavior<V extends View> extends b implements z3.b {

    /* renamed from: A  reason: collision with root package name */
    public final h f13815A = new h(this);

    /* renamed from: B  reason: collision with root package name */
    public final ValueAnimator f13816B;

    /* renamed from: C  reason: collision with root package name */
    public final int f13817C;

    /* renamed from: D  reason: collision with root package name */
    public int f13818D;

    /* renamed from: E  reason: collision with root package name */
    public int f13819E;

    /* renamed from: F  reason: collision with root package name */
    public final float f13820F = 0.5f;

    /* renamed from: G  reason: collision with root package name */
    public int f13821G;

    /* renamed from: H  reason: collision with root package name */
    public final float f13822H = -1.0f;

    /* renamed from: I  reason: collision with root package name */
    public boolean f13823I;

    /* renamed from: J  reason: collision with root package name */
    public boolean f13824J;

    /* renamed from: K  reason: collision with root package name */
    public final boolean f13825K = true;

    /* renamed from: L  reason: collision with root package name */
    public int f13826L = 4;

    /* renamed from: M  reason: collision with root package name */
    public d f13827M;

    /* renamed from: N  reason: collision with root package name */
    public boolean f13828N;

    /* renamed from: O  reason: collision with root package name */
    public int f13829O;

    /* renamed from: P  reason: collision with root package name */
    public boolean f13830P;
    public final float Q = 0.1f;

    /* renamed from: R  reason: collision with root package name */
    public int f13831R;

    /* renamed from: S  reason: collision with root package name */
    public int f13832S;

    /* renamed from: T  reason: collision with root package name */
    public int f13833T;

    /* renamed from: U  reason: collision with root package name */
    public WeakReference f13834U;

    /* renamed from: V  reason: collision with root package name */
    public WeakReference f13835V;

    /* renamed from: W  reason: collision with root package name */
    public final ArrayList f13836W = new ArrayList();

    /* renamed from: X  reason: collision with root package name */
    public VelocityTracker f13837X;

    /* renamed from: Y  reason: collision with root package name */
    public f f13838Y;

    /* renamed from: Z  reason: collision with root package name */
    public int f13839Z;

    /* renamed from: a  reason: collision with root package name */
    public final int f13840a = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f13841b = true;

    /* renamed from: c  reason: collision with root package name */
    public final float f13842c;

    /* renamed from: d  reason: collision with root package name */
    public final int f13843d;

    /* renamed from: e  reason: collision with root package name */
    public int f13844e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f13845f;

    /* renamed from: g  reason: collision with root package name */
    public int f13846g;

    /* renamed from: h  reason: collision with root package name */
    public final int f13847h;

    /* renamed from: i  reason: collision with root package name */
    public final g f13848i;
    public final ColorStateList j;

    /* renamed from: k  reason: collision with root package name */
    public final int f13849k = -1;

    /* renamed from: l  reason: collision with root package name */
    public final int f13850l = -1;

    /* renamed from: m  reason: collision with root package name */
    public int f13851m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f13852n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f13853o;

    /* renamed from: p  reason: collision with root package name */
    public final boolean f13854p;

    /* renamed from: p0  reason: collision with root package name */
    public int f13855p0 = -1;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f13856q;

    /* renamed from: q0  reason: collision with root package name */
    public boolean f13857q0;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f13858r;

    /* renamed from: r0  reason: collision with root package name */
    public HashMap f13859r0;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f13860s;

    /* renamed from: s0  reason: collision with root package name */
    public final SparseIntArray f13861s0 = new SparseIntArray();

    /* renamed from: t  reason: collision with root package name */
    public final boolean f13862t;

    /* renamed from: t0  reason: collision with root package name */
    public final e f13863t0 = new e(this, 1);

    /* renamed from: u  reason: collision with root package name */
    public final boolean f13864u;

    /* renamed from: v  reason: collision with root package name */
    public int f13865v;

    /* renamed from: w  reason: collision with root package name */
    public int f13866w;
    public final boolean x;

    /* renamed from: y  reason: collision with root package name */
    public final k f13867y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f13868z;

    public BottomSheetBehavior() {
    }

    public static BottomSheetBehavior A(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof G.e) {
            b bVar = ((G.e) layoutParams).f1360a;
            if (bVar instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) bVar;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    public static int B(int i6, int i9, int i10, int i11) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, i9, i11);
        if (i10 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i10), 1073741824);
        }
        if (size != 0) {
            i10 = Math.min(size, i10);
        }
        return View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE);
    }

    public static View z(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (ViewCompat.J(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View z9 = z(viewGroup.getChildAt(i6));
                if (z9 != null) {
                    return z9;
                }
            }
        }
        return null;
    }

    public final int C() {
        int i6;
        if (this.f13841b) {
            return this.f13818D;
        }
        int i9 = this.f13817C;
        if (this.f13858r) {
            i6 = 0;
        } else {
            i6 = this.f13866w;
        }
        return Math.max(i9, i6);
    }

    public final int D(int i6) {
        if (i6 == 3) {
            return C();
        }
        if (i6 == 4) {
            return this.f13821G;
        }
        if (i6 == 5) {
            return this.f13833T;
        }
        if (i6 == 6) {
            return this.f13819E;
        }
        throw new IllegalArgumentException(j.e(i6, "Invalid state to get top offset: "));
    }

    public final boolean E() {
        WeakReference weakReference = this.f13834U;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        int[] iArr = new int[2];
        ((View) this.f13834U.get()).getLocationOnScreen(iArr);
        if (iArr[1] == 0) {
            return true;
        }
        return false;
    }

    public final void F(boolean z9) {
        if (this.f13823I != z9) {
            this.f13823I = z9;
            if (!z9 && this.f13826L == 5) {
                H(4);
            }
            L();
        }
    }

    public final void G(int i6) {
        if (i6 == -1) {
            if (!this.f13845f) {
                this.f13845f = true;
            } else {
                return;
            }
        } else if (this.f13845f || this.f13844e != i6) {
            this.f13845f = false;
            this.f13844e = Math.max(0, i6);
        } else {
            return;
        }
        O();
    }

    public final void H(int i6) {
        String str;
        int i9;
        if (i6 == 1 || i6 == 2) {
            StringBuilder sb = new StringBuilder("STATE_");
            if (i6 == 1) {
                str = "DRAGGING";
            } else {
                str = "SETTLING";
            }
            throw new IllegalArgumentException(c.n(sb, str, " should not be set externally."));
        } else if (this.f13823I || i6 != 5) {
            if (i6 != 6 || !this.f13841b || D(i6) > this.f13818D) {
                i9 = i6;
            } else {
                i9 = 3;
            }
            WeakReference weakReference = this.f13834U;
            if (weakReference == null || weakReference.get() == null) {
                I(i6);
                return;
            }
            View view = (View) this.f13834U.get();
            C0032a aVar = new C0032a(this, view, i9);
            ViewParent parent = view.getParent();
            if (parent == null || !parent.isLayoutRequested() || !ViewCompat.H(view)) {
                aVar.run();
            } else {
                view.post(aVar);
            }
        }
    }

    public final void I(int i6) {
        View view;
        if (this.f13826L != i6) {
            this.f13826L = i6;
            if (!(i6 == 4 || i6 == 3 || i6 == 6)) {
                boolean z9 = this.f13823I;
            }
            WeakReference weakReference = this.f13834U;
            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                int i9 = 0;
                if (i6 == 3) {
                    N(true);
                } else if (i6 == 6 || i6 == 5 || i6 == 4) {
                    N(false);
                }
                M(i6, true);
                while (true) {
                    ArrayList arrayList = this.f13836W;
                    if (i9 < arrayList.size()) {
                        ((C1441a) arrayList.get(i9)).c(view, i6);
                        i9++;
                    } else {
                        L();
                        return;
                    }
                }
            }
        }
    }

    public final boolean J(View view, float f9) {
        if (this.f13824J) {
            return true;
        }
        if (view.getTop() < this.f13821G) {
            return false;
        }
        int x9 = x();
        if (Math.abs(((f9 * this.Q) + ((float) view.getTop())) - ((float) this.f13821G)) / ((float) x9) > 0.5f) {
            return true;
        }
        return false;
    }

    public final void K(View view, int i6, boolean z9) {
        int D9 = D(i6);
        d dVar = this.f13827M;
        if (dVar == null || (!z9 ? !dVar.r(view, view.getLeft(), D9) : !dVar.p(view.getLeft(), D9))) {
            I(i6);
            return;
        }
        I(2);
        M(i6, true);
        this.f13815A.b(i6);
    }

    public final void L() {
        View view;
        WeakReference weakReference = this.f13834U;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            ViewCompat.W(view, 524288);
            ViewCompat.W(view, 262144);
            ViewCompat.W(view, 1048576);
            SparseIntArray sparseIntArray = this.f13861s0;
            int i6 = sparseIntArray.get(0, -1);
            if (i6 != -1) {
                ViewCompat.W(view, i6);
                sparseIntArray.delete(0);
            }
            int i9 = 6;
            if (!this.f13841b && this.f13826L != 6) {
                sparseIntArray.put(0, ViewCompat.a(view, view.getResources().getString(R.string.bottomsheet_action_expand_halfway), new B1.j((Object) this, 6)));
            }
            if (this.f13823I && this.f13826L != 5) {
                ViewCompat.Y(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7300y, (CharSequence) null, new B1.j((Object) this, 5));
            }
            int i10 = this.f13826L;
            if (i10 == 3) {
                if (this.f13841b) {
                    i9 = 4;
                }
                ViewCompat.Y(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.x, (CharSequence) null, new B1.j((Object) this, i9));
            } else if (i10 == 4) {
                if (this.f13841b) {
                    i9 = 3;
                }
                ViewCompat.Y(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7299w, (CharSequence) null, new B1.j((Object) this, i9));
            } else if (i10 == 6) {
                ViewCompat.Y(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.x, (CharSequence) null, new B1.j((Object) this, 4));
                ViewCompat.Y(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7299w, (CharSequence) null, new B1.j((Object) this, 3));
            }
        }
    }

    public final void M(int i6, boolean z9) {
        boolean z10;
        g gVar = this.f13848i;
        ValueAnimator valueAnimator = this.f13816B;
        if (i6 != 2) {
            if (this.f13826L != 3 || (!this.x && !E())) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (this.f13868z != z10 && gVar != null) {
                this.f13868z = z10;
                float f9 = 1.0f;
                if (!z9 || valueAnimator == null) {
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        valueAnimator.cancel();
                    }
                    if (this.f13868z) {
                        f9 = w();
                    }
                    gVar.m(f9);
                } else if (valueAnimator.isRunning()) {
                    valueAnimator.reverse();
                } else {
                    float f10 = gVar.f1209a.f1199i;
                    if (z10) {
                        f9 = w();
                    }
                    valueAnimator.setFloatValues(new float[]{f10, f9});
                    valueAnimator.start();
                }
            }
        }
    }

    public final void N(boolean z9) {
        WeakReference weakReference = this.f13834U;
        if (weakReference != null) {
            ViewParent parent = ((View) weakReference.get()).getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (z9) {
                    if (this.f13859r0 == null) {
                        this.f13859r0 = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = coordinatorLayout.getChildAt(i6);
                    if (childAt != this.f13834U.get() && z9) {
                        this.f13859r0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    }
                }
                if (!z9) {
                    this.f13859r0 = null;
                }
            }
        }
    }

    public final void O() {
        View view;
        if (this.f13834U != null) {
            v();
            if (this.f13826L == 4 && (view = (View) this.f13834U.get()) != null) {
                view.requestLayout();
            }
        }
    }

    public final void a(C0826a aVar) {
        f fVar = this.f13838Y;
        if (fVar != null) {
            C0826a aVar2 = fVar.f24660f;
            fVar.f24660f = aVar;
            if (aVar2 != null) {
                fVar.b(aVar.f15470c);
            }
        }
    }

    public final void b() {
        f fVar = this.f13838Y;
        if (fVar != null) {
            C0826a aVar = fVar.f24660f;
            fVar.f24660f = null;
            int i6 = 4;
            if (aVar == null || Build.VERSION.SDK_INT < 34) {
                if (this.f13823I) {
                    i6 = 5;
                }
                H(i6);
                return;
            }
            boolean z9 = this.f13823I;
            int i9 = fVar.f24658d;
            int i10 = fVar.f24657c;
            float f9 = aVar.f15470c;
            if (z9) {
                G3.f fVar2 = new G3.f((Object) this, 10);
                View view = fVar.f24656b;
                float scaleY = view.getScaleY() * ((float) view.getHeight());
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, new float[]{scaleY});
                ofFloat.setInterpolator(new C1750a(1));
                ofFloat.setDuration((long) C1041a.c(f9, i10, i9));
                ofFloat.addListener(new G3.f((Object) fVar, 13));
                ofFloat.addListener(fVar2);
                ofFloat.start();
                return;
            }
            AnimatorSet a3 = fVar.a();
            a3.setDuration((long) C1041a.c(f9, i10, i9));
            a3.start();
            H(4);
        }
    }

    public final void c(C0826a aVar) {
        f fVar = this.f13838Y;
        if (fVar != null) {
            fVar.f24660f = aVar;
        }
    }

    public final void d() {
        f fVar = this.f13838Y;
        if (fVar != null) {
            C0826a aVar = fVar.f24660f;
            fVar.f24660f = null;
            if (aVar != null) {
                AnimatorSet a3 = fVar.a();
                a3.setDuration((long) fVar.f24659e);
                a3.start();
            }
        }
    }

    public final void g(G.e eVar) {
        this.f13834U = null;
        this.f13827M = null;
        this.f13838Y = null;
    }

    public final void i() {
        this.f13834U = null;
        this.f13827M = null;
        this.f13838Y = null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: android.view.View} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean j(androidx.coordinatorlayout.widget.CoordinatorLayout r10, android.view.View r11, android.view.MotionEvent r12) {
        /*
            r9 = this;
            boolean r0 = r11.isShown()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x00dc
            boolean r0 = r9.f13825K
            if (r0 != 0) goto L_0x000e
            goto L_0x00dc
        L_0x000e:
            int r0 = r12.getActionMasked()
            r3 = 0
            r4 = -1
            if (r0 != 0) goto L_0x0023
            r9.f13839Z = r4
            r9.f13855p0 = r4
            android.view.VelocityTracker r5 = r9.f13837X
            if (r5 == 0) goto L_0x0023
            r5.recycle()
            r9.f13837X = r3
        L_0x0023:
            android.view.VelocityTracker r5 = r9.f13837X
            if (r5 != 0) goto L_0x002d
            android.view.VelocityTracker r5 = android.view.VelocityTracker.obtain()
            r9.f13837X = r5
        L_0x002d:
            android.view.VelocityTracker r5 = r9.f13837X
            r5.addMovement(r12)
            r5 = 2
            if (r0 == 0) goto L_0x0046
            if (r0 == r2) goto L_0x003b
            r11 = 3
            if (r0 == r11) goto L_0x003b
            goto L_0x0089
        L_0x003b:
            r9.f13857q0 = r1
            r9.f13839Z = r4
            boolean r11 = r9.f13828N
            if (r11 == 0) goto L_0x0089
            r9.f13828N = r1
            return r1
        L_0x0046:
            float r6 = r12.getX()
            int r6 = (int) r6
            float r7 = r12.getY()
            int r7 = (int) r7
            r9.f13855p0 = r7
            int r7 = r9.f13826L
            if (r7 == r5) goto L_0x0078
            java.lang.ref.WeakReference r7 = r9.f13835V
            if (r7 == 0) goto L_0x0061
            java.lang.Object r7 = r7.get()
            android.view.View r7 = (android.view.View) r7
            goto L_0x0062
        L_0x0061:
            r7 = r3
        L_0x0062:
            if (r7 == 0) goto L_0x0078
            int r8 = r9.f13855p0
            boolean r7 = r10.n(r7, r6, r8)
            if (r7 == 0) goto L_0x0078
            int r7 = r12.getActionIndex()
            int r7 = r12.getPointerId(r7)
            r9.f13839Z = r7
            r9.f13857q0 = r2
        L_0x0078:
            int r7 = r9.f13839Z
            if (r7 != r4) goto L_0x0086
            int r7 = r9.f13855p0
            boolean r11 = r10.n(r11, r6, r7)
            if (r11 != 0) goto L_0x0086
            r11 = 1
            goto L_0x0087
        L_0x0086:
            r11 = 0
        L_0x0087:
            r9.f13828N = r11
        L_0x0089:
            boolean r11 = r9.f13828N
            if (r11 != 0) goto L_0x0098
            c0.d r11 = r9.f13827M
            if (r11 == 0) goto L_0x0098
            boolean r11 = r11.q(r12)
            if (r11 == 0) goto L_0x0098
            return r2
        L_0x0098:
            java.lang.ref.WeakReference r11 = r9.f13835V
            if (r11 == 0) goto L_0x00a3
            java.lang.Object r11 = r11.get()
            r3 = r11
            android.view.View r3 = (android.view.View) r3
        L_0x00a3:
            if (r0 != r5) goto L_0x00db
            if (r3 == 0) goto L_0x00db
            boolean r11 = r9.f13828N
            if (r11 != 0) goto L_0x00db
            int r11 = r9.f13826L
            if (r11 == r2) goto L_0x00db
            float r11 = r12.getX()
            int r11 = (int) r11
            float r0 = r12.getY()
            int r0 = (int) r0
            boolean r10 = r10.n(r3, r11, r0)
            if (r10 != 0) goto L_0x00db
            c0.d r10 = r9.f13827M
            if (r10 == 0) goto L_0x00db
            int r10 = r9.f13855p0
            if (r10 == r4) goto L_0x00db
            float r10 = (float) r10
            float r11 = r12.getY()
            float r10 = r10 - r11
            float r10 = java.lang.Math.abs(r10)
            c0.d r11 = r9.f13827M
            int r11 = r11.f8929b
            float r11 = (float) r11
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 <= 0) goto L_0x00db
            r1 = 1
        L_0x00db:
            return r1
        L_0x00dc:
            r9.f13828N = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.j(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    public final boolean k(CoordinatorLayout coordinatorLayout, View view, int i6) {
        boolean z9;
        if (ViewCompat.p(coordinatorLayout) && !ViewCompat.p(view)) {
            view.setFitsSystemWindows(true);
        }
        int i9 = 0;
        if (this.f13834U == null) {
            this.f13846g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            if (Build.VERSION.SDK_INT < 29 || this.f13852n || this.f13845f) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (this.f13853o || this.f13854p || this.f13856q || this.f13860s || this.f13862t || this.f13864u || z9) {
                D.d(view, new C(this, z9));
            }
            ViewCompat.s0(view, new n3.g(view));
            this.f13834U = new WeakReference(view);
            this.f13838Y = new f(view);
            g gVar = this.f13848i;
            if (gVar != null) {
                ViewCompat.f0(view, gVar);
                g gVar2 = this.f13848i;
                float f9 = this.f13822H;
                if (f9 == -1.0f) {
                    f9 = ViewCompat.n(view);
                }
                gVar2.k(f9);
            } else {
                ColorStateList colorStateList = this.j;
                if (colorStateList != null) {
                    ViewCompat.g0(view, colorStateList);
                }
            }
            L();
            if (ViewCompat.q(view) == 0) {
                ViewCompat.j0(view, 1);
            }
        }
        if (this.f13827M == null) {
            this.f13827M = new d(coordinatorLayout.getContext(), coordinatorLayout, this.f13863t0);
        }
        int top = view.getTop();
        coordinatorLayout.p(view, i6);
        this.f13832S = coordinatorLayout.getWidth();
        this.f13833T = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f13831R = height;
        int i10 = this.f13833T;
        int i11 = i10 - height;
        int i12 = this.f13866w;
        if (i11 < i12) {
            if (this.f13858r) {
                int i13 = this.f13850l;
                if (i13 != -1) {
                    i10 = Math.min(i10, i13);
                }
                this.f13831R = i10;
            } else {
                int i14 = i10 - i12;
                int i15 = this.f13850l;
                if (i15 != -1) {
                    i14 = Math.min(i14, i15);
                }
                this.f13831R = i14;
            }
        }
        this.f13818D = Math.max(0, this.f13833T - this.f13831R);
        this.f13819E = (int) ((1.0f - this.f13820F) * ((float) this.f13833T));
        v();
        int i16 = this.f13826L;
        if (i16 == 3) {
            ViewCompat.O(view, C());
        } else if (i16 == 6) {
            ViewCompat.O(view, this.f13819E);
        } else if (this.f13823I && i16 == 5) {
            ViewCompat.O(view, this.f13833T);
        } else if (i16 == 4) {
            ViewCompat.O(view, this.f13821G);
        } else if (i16 == 1 || i16 == 2) {
            ViewCompat.O(view, top - view.getTop());
        }
        M(this.f13826L, false);
        this.f13835V = new WeakReference(z(view));
        while (true) {
            ArrayList arrayList = this.f13836W;
            if (i9 >= arrayList.size()) {
                return true;
            }
            ((C1441a) arrayList.get(i9)).a(view);
            i9++;
        }
    }

    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i6, int i9, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(B(i6, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, this.f13849k, marginLayoutParams.width), B(i10, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f13850l, marginLayoutParams.height));
        return true;
    }

    public final boolean m(View view) {
        WeakReference weakReference = this.f13835V;
        if (weakReference == null || view != weakReference.get() || this.f13826L == 3) {
            return false;
        }
        return true;
    }

    public final void n(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i9, int[] iArr, int i10) {
        View view3;
        if (i10 != 1) {
            WeakReference weakReference = this.f13835V;
            if (weakReference != null) {
                view3 = (View) weakReference.get();
            } else {
                view3 = null;
            }
            if (view2 == view3) {
                int top = view.getTop();
                int i11 = top - i9;
                if (i9 > 0) {
                    if (i11 < C()) {
                        int C2 = top - C();
                        iArr[1] = C2;
                        ViewCompat.O(view, -C2);
                        I(3);
                    } else if (this.f13825K) {
                        iArr[1] = i9;
                        ViewCompat.O(view, -i9);
                        I(1);
                    } else {
                        return;
                    }
                } else if (i9 < 0 && !view2.canScrollVertically(-1)) {
                    int i12 = this.f13821G;
                    if (i11 > i12 && !this.f13823I) {
                        int i13 = top - i12;
                        iArr[1] = i13;
                        ViewCompat.O(view, -i13);
                        I(4);
                    } else if (this.f13825K) {
                        iArr[1] = i9;
                        ViewCompat.O(view, -i9);
                        I(1);
                    } else {
                        return;
                    }
                }
                y(view.getTop());
                this.f13829O = i9;
                this.f13830P = true;
            }
        }
    }

    public final void q(View view, Parcelable parcelable) {
        C1442b bVar = (C1442b) parcelable;
        int i6 = this.f13840a;
        if (i6 != 0) {
            if (i6 == -1 || (i6 & 1) == 1) {
                this.f13844e = bVar.f20803d;
            }
            if (i6 == -1 || (i6 & 2) == 2) {
                this.f13841b = bVar.f20804e;
            }
            if (i6 == -1 || (i6 & 4) == 4) {
                this.f13823I = bVar.f20805f;
            }
            if (i6 == -1 || (i6 & 8) == 8) {
                this.f13824J = bVar.f20806g;
            }
        }
        int i9 = bVar.f20802c;
        if (i9 == 1 || i9 == 2) {
            this.f13826L = 4;
        } else {
            this.f13826L = i9;
        }
    }

    public final Parcelable r(View view) {
        return new C1442b(View.BaseSavedState.EMPTY_STATE, this);
    }

    public final boolean s(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6, int i9) {
        this.f13829O = 0;
        this.f13830P = false;
        if ((i6 & 2) != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0030, code lost:
        if (r4.getTop() <= r3.f13819E) goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0071, code lost:
        if (java.lang.Math.abs(r5 - r3.f13818D) < java.lang.Math.abs(r5 - r3.f13821G)) goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0080, code lost:
        if (r5 < java.lang.Math.abs(r5 - r3.f13821G)) goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0090, code lost:
        if (java.lang.Math.abs(r5 - r2) < java.lang.Math.abs(r5 - r3.f13821G)) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00ac, code lost:
        if (java.lang.Math.abs(r5 - r3.f13819E) < java.lang.Math.abs(r5 - r3.f13821G)) goto L_0x00ae;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void t(android.view.View r4, android.view.View r5, int r6) {
        /*
            r3 = this;
            int r6 = r4.getTop()
            int r0 = r3.C()
            r1 = 3
            if (r6 != r0) goto L_0x000f
            r3.I(r1)
            return
        L_0x000f:
            java.lang.ref.WeakReference r6 = r3.f13835V
            if (r6 == 0) goto L_0x00b5
            java.lang.Object r6 = r6.get()
            if (r5 != r6) goto L_0x00b5
            boolean r5 = r3.f13830P
            if (r5 != 0) goto L_0x001f
            goto L_0x00b5
        L_0x001f:
            int r5 = r3.f13829O
            r6 = 6
            if (r5 <= 0) goto L_0x0034
            boolean r5 = r3.f13841b
            if (r5 == 0) goto L_0x002a
            goto L_0x00af
        L_0x002a:
            int r5 = r4.getTop()
            int r0 = r3.f13819E
            if (r5 <= r0) goto L_0x00af
            goto L_0x00ae
        L_0x0034:
            boolean r5 = r3.f13823I
            if (r5 == 0) goto L_0x0055
            android.view.VelocityTracker r5 = r3.f13837X
            if (r5 != 0) goto L_0x003e
            r5 = 0
            goto L_0x004d
        L_0x003e:
            r0 = 1000(0x3e8, float:1.401E-42)
            float r2 = r3.f13842c
            r5.computeCurrentVelocity(r0, r2)
            android.view.VelocityTracker r5 = r3.f13837X
            int r0 = r3.f13839Z
            float r5 = r5.getYVelocity(r0)
        L_0x004d:
            boolean r5 = r3.J(r4, r5)
            if (r5 == 0) goto L_0x0055
            r1 = 5
            goto L_0x00af
        L_0x0055:
            int r5 = r3.f13829O
            r0 = 4
            if (r5 != 0) goto L_0x0093
            int r5 = r4.getTop()
            boolean r2 = r3.f13841b
            if (r2 == 0) goto L_0x0074
            int r6 = r3.f13818D
            int r6 = r5 - r6
            int r6 = java.lang.Math.abs(r6)
            int r2 = r3.f13821G
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r6 >= r5) goto L_0x0097
            goto L_0x00af
        L_0x0074:
            int r2 = r3.f13819E
            if (r5 >= r2) goto L_0x0083
            int r0 = r3.f13821G
            int r0 = r5 - r0
            int r0 = java.lang.Math.abs(r0)
            if (r5 >= r0) goto L_0x00ae
            goto L_0x00af
        L_0x0083:
            int r1 = r5 - r2
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.f13821G
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r1 >= r5) goto L_0x0097
            goto L_0x00ae
        L_0x0093:
            boolean r5 = r3.f13841b
            if (r5 == 0) goto L_0x0099
        L_0x0097:
            r1 = 4
            goto L_0x00af
        L_0x0099:
            int r5 = r4.getTop()
            int r1 = r3.f13819E
            int r1 = r5 - r1
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.f13821G
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r1 >= r5) goto L_0x0097
        L_0x00ae:
            r1 = 6
        L_0x00af:
            r5 = 0
            r3.K(r4, r1, r5)
            r3.f13830P = r5
        L_0x00b5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.t(android.view.View, android.view.View, int):void");
    }

    public final boolean u(View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i6 = this.f13826L;
        if (i6 == 1 && actionMasked == 0) {
            return true;
        }
        d dVar = this.f13827M;
        if (dVar != null && (this.f13825K || i6 == 1)) {
            dVar.j(motionEvent);
        }
        if (actionMasked == 0) {
            this.f13839Z = -1;
            this.f13855p0 = -1;
            VelocityTracker velocityTracker = this.f13837X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f13837X = null;
            }
        }
        if (this.f13837X == null) {
            this.f13837X = VelocityTracker.obtain();
        }
        this.f13837X.addMovement(motionEvent);
        if (this.f13827M != null && ((this.f13825K || this.f13826L == 1) && actionMasked == 2 && !this.f13828N)) {
            float abs = Math.abs(((float) this.f13855p0) - motionEvent.getY());
            d dVar2 = this.f13827M;
            if (abs > ((float) dVar2.f8929b)) {
                dVar2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f13828N;
    }

    public final void v() {
        int x9 = x();
        if (this.f13841b) {
            this.f13821G = Math.max(this.f13833T - x9, this.f13818D);
        } else {
            this.f13821G = this.f13833T - x9;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float w() {
        /*
            r5 = this;
            F3.g r0 = r5.f13848i
            r1 = 0
            if (r0 == 0) goto L_0x0079
            java.lang.ref.WeakReference r0 = r5.f13834U
            if (r0 == 0) goto L_0x0079
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L_0x0079
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L_0x0079
            java.lang.ref.WeakReference r0 = r5.f13834U
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r2 = r5.E()
            if (r2 == 0) goto L_0x0079
            android.view.WindowInsets r0 = r0.getRootWindowInsets()
            if (r0 == 0) goto L_0x0079
            F3.g r2 = r5.f13848i
            F3.f r3 = r2.f1209a
            F3.k r3 = r3.f1191a
            F3.c r3 = r3.f1247e
            android.graphics.RectF r2 = r2.g()
            float r2 = r3.a(r2)
            android.view.RoundedCorner r3 = r0.getRoundedCorner(0)
            if (r3 == 0) goto L_0x004e
            int r3 = r3.getRadius()
            float r3 = (float) r3
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x004e
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x004e
            float r3 = r3 / r2
            goto L_0x004f
        L_0x004e:
            r3 = 0
        L_0x004f:
            F3.g r2 = r5.f13848i
            F3.f r4 = r2.f1209a
            F3.k r4 = r4.f1191a
            F3.c r4 = r4.f1248f
            android.graphics.RectF r2 = r2.g()
            float r2 = r4.a(r2)
            android.view.RoundedCorner r0 = r0.getRoundedCorner(1)
            if (r0 == 0) goto L_0x0074
            int r0 = r0.getRadius()
            float r0 = (float) r0
            int r4 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x0074
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x0074
            float r1 = r0 / r2
        L_0x0074:
            float r0 = java.lang.Math.max(r3, r1)
            return r0
        L_0x0079:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.w():float");
    }

    public final int x() {
        int i6;
        if (this.f13845f) {
            return Math.min(Math.max(this.f13846g, this.f13833T - ((this.f13832S * 9) / 16)), this.f13831R) + this.f13865v;
        }
        if (this.f13852n || this.f13853o || (i6 = this.f13851m) <= 0) {
            return this.f13844e + this.f13865v;
        }
        return Math.max(this.f13844e, i6 + this.f13847h);
    }

    public final void y(int i6) {
        View view = (View) this.f13834U.get();
        if (view != null) {
            ArrayList arrayList = this.f13836W;
            if (!arrayList.isEmpty()) {
                int i9 = this.f13821G;
                if (i6 <= i9 && i9 != C()) {
                    C();
                }
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    ((C1441a) arrayList.get(i10)).b(view);
                }
            }
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i6;
        this.f13847h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0975a.f16322d);
        int i9 = 3;
        if (obtainStyledAttributes.hasValue(3)) {
            this.j = com.bumptech.glide.d.j(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(21)) {
            this.f13867y = k.c(context, attributeSet, R.attr.bottomSheetStyle, 2131886931).a();
        }
        k kVar = this.f13867y;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.f13848i = gVar;
            gVar.j(context);
            ColorStateList colorStateList = this.j;
            if (colorStateList != null) {
                this.f13848i.l(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(16842801, typedValue, true);
                this.f13848i.setTint(typedValue.data);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{w(), 1.0f});
        this.f13816B = ofFloat;
        ofFloat.setDuration(500);
        this.f13816B.addUpdateListener(new a(this, 4));
        this.f13822H = obtainStyledAttributes.getDimension(2, -1.0f);
        if (obtainStyledAttributes.hasValue(0)) {
            this.f13849k = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            this.f13850l = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(9);
        if (peekValue == null || (i6 = peekValue.data) != -1) {
            G(obtainStyledAttributes.getDimensionPixelSize(9, -1));
        } else {
            G(i6);
        }
        F(obtainStyledAttributes.getBoolean(8, false));
        this.f13852n = obtainStyledAttributes.getBoolean(13, false);
        boolean z9 = obtainStyledAttributes.getBoolean(6, true);
        if (this.f13841b != z9) {
            this.f13841b = z9;
            if (this.f13834U != null) {
                v();
            }
            I((!this.f13841b || this.f13826L != 6) ? this.f13826L : i9);
            M(this.f13826L, true);
            L();
        }
        this.f13824J = obtainStyledAttributes.getBoolean(12, false);
        this.f13825K = obtainStyledAttributes.getBoolean(4, true);
        this.f13840a = obtainStyledAttributes.getInt(10, 0);
        float f9 = obtainStyledAttributes.getFloat(7, 0.5f);
        if (f9 <= 0.0f || f9 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f13820F = f9;
        if (this.f13834U != null) {
            this.f13819E = (int) ((1.0f - f9) * ((float) this.f13833T));
        }
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(5);
        if (peekValue2 == null || peekValue2.type != 16) {
            int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(5, 0);
            if (dimensionPixelOffset >= 0) {
                this.f13817C = dimensionPixelOffset;
                M(this.f13826L, true);
            } else {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        } else {
            int i10 = peekValue2.data;
            if (i10 >= 0) {
                this.f13817C = i10;
                M(this.f13826L, true);
            } else {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        }
        this.f13843d = obtainStyledAttributes.getInt(11, HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
        this.f13853o = obtainStyledAttributes.getBoolean(17, false);
        this.f13854p = obtainStyledAttributes.getBoolean(18, false);
        this.f13856q = obtainStyledAttributes.getBoolean(19, false);
        this.f13858r = obtainStyledAttributes.getBoolean(20, true);
        this.f13860s = obtainStyledAttributes.getBoolean(14, false);
        this.f13862t = obtainStyledAttributes.getBoolean(15, false);
        this.f13864u = obtainStyledAttributes.getBoolean(16, false);
        this.x = obtainStyledAttributes.getBoolean(23, true);
        obtainStyledAttributes.recycle();
        this.f13842c = (float) ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void o(CoordinatorLayout coordinatorLayout, View view, int i6, int i9, int i10, int[] iArr) {
    }
}
