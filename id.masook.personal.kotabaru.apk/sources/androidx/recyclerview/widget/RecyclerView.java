package androidx.recyclerview.widget;

import G0.a;
import H0.C0003a;
import H0.C0004b;
import H0.C0010h;
import H0.C0023v;
import H0.C0024w;
import H0.C0026y;
import H0.F;
import H0.M;
import H0.N;
import H0.O;
import H0.S;
import H0.T;
import H0.U;
import H0.V;
import H0.W;
import H0.Y;
import H0.Z;
import H0.a0;
import H0.b0;
import H0.c0;
import H0.d0;
import H0.e0;
import H0.f0;
import H0.g0;
import H0.h0;
import H0.k0;
import H0.l0;
import H0.m0;
import H0.n0;
import H0.o0;
import H0.q0;
import H0.z0;
import K4.c;
import K5.e;
import L8.h;
import R.j;
import V.C0201k;
import V.L;
import V3.b;
import a0.C0253a;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import b0.C0330b;
import id.masook.personal.kotabaru.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import u.g;
import u.i;
import y1.C1867d;
import y1.C1868e;

public class RecyclerView extends ViewGroup implements ScrollingView {

    /* renamed from: O0  reason: collision with root package name */
    public static boolean f7710O0 = false;

    /* renamed from: P0  reason: collision with root package name */
    public static boolean f7711P0 = false;

    /* renamed from: Q0  reason: collision with root package name */
    public static final int[] f7712Q0 = {16843830};

    /* renamed from: R0  reason: collision with root package name */
    public static final float f7713R0 = ((float) (Math.log(0.78d) / Math.log(0.9d)));

    /* renamed from: S0  reason: collision with root package name */
    public static final boolean f7714S0;

    /* renamed from: T0  reason: collision with root package name */
    public static final boolean f7715T0 = true;

    /* renamed from: U0  reason: collision with root package name */
    public static final boolean f7716U0 = true;

    /* renamed from: V0  reason: collision with root package name */
    public static final Class[] f7717V0;

    /* renamed from: W0  reason: collision with root package name */
    public static final N f7718W0 = new N(0);

    /* renamed from: X0  reason: collision with root package name */
    public static final l0 f7719X0 = new Object();

    /* renamed from: A  reason: collision with root package name */
    public boolean f7720A;

    /* renamed from: A0  reason: collision with root package name */
    public final C1868e f7721A0;

    /* renamed from: B  reason: collision with root package name */
    public final AccessibilityManager f7722B;

    /* renamed from: B0  reason: collision with root package name */
    public boolean f7723B0;

    /* renamed from: C  reason: collision with root package name */
    public boolean f7724C;

    /* renamed from: C0  reason: collision with root package name */
    public q0 f7725C0;

    /* renamed from: D  reason: collision with root package name */
    public boolean f7726D;

    /* renamed from: D0  reason: collision with root package name */
    public final int[] f7727D0;

    /* renamed from: E  reason: collision with root package name */
    public int f7728E;

    /* renamed from: E0  reason: collision with root package name */
    public C0201k f7729E0;

    /* renamed from: F  reason: collision with root package name */
    public int f7730F;

    /* renamed from: F0  reason: collision with root package name */
    public final int[] f7731F0;

    /* renamed from: G  reason: collision with root package name */
    public T f7732G;

    /* renamed from: G0  reason: collision with root package name */
    public final int[] f7733G0;

    /* renamed from: H  reason: collision with root package name */
    public EdgeEffect f7734H;

    /* renamed from: H0  reason: collision with root package name */
    public final int[] f7735H0;

    /* renamed from: I  reason: collision with root package name */
    public EdgeEffect f7736I;

    /* renamed from: I0  reason: collision with root package name */
    public final ArrayList f7737I0;

    /* renamed from: J  reason: collision with root package name */
    public EdgeEffect f7738J;

    /* renamed from: J0  reason: collision with root package name */
    public final M f7739J0;

    /* renamed from: K  reason: collision with root package name */
    public EdgeEffect f7740K;

    /* renamed from: K0  reason: collision with root package name */
    public boolean f7741K0;

    /* renamed from: L  reason: collision with root package name */
    public V f7742L;

    /* renamed from: L0  reason: collision with root package name */
    public int f7743L0;

    /* renamed from: M  reason: collision with root package name */
    public int f7744M;

    /* renamed from: M0  reason: collision with root package name */
    public int f7745M0;

    /* renamed from: N  reason: collision with root package name */
    public int f7746N;

    /* renamed from: N0  reason: collision with root package name */
    public final c f7747N0;

    /* renamed from: O  reason: collision with root package name */
    public VelocityTracker f7748O;

    /* renamed from: P  reason: collision with root package name */
    public int f7749P;
    public int Q;

    /* renamed from: R  reason: collision with root package name */
    public int f7750R;

    /* renamed from: S  reason: collision with root package name */
    public int f7751S;

    /* renamed from: T  reason: collision with root package name */
    public int f7752T;

    /* renamed from: U  reason: collision with root package name */
    public a0 f7753U;

    /* renamed from: V  reason: collision with root package name */
    public final int f7754V;

    /* renamed from: W  reason: collision with root package name */
    public final int f7755W;

    /* renamed from: a  reason: collision with root package name */
    public final float f7756a;

    /* renamed from: b  reason: collision with root package name */
    public final g0 f7757b;

    /* renamed from: c  reason: collision with root package name */
    public final e0 f7758c;

    /* renamed from: d  reason: collision with root package name */
    public h0 f7759d;

    /* renamed from: e  reason: collision with root package name */
    public final C0004b f7760e;

    /* renamed from: f  reason: collision with root package name */
    public final C.c f7761f;

    /* renamed from: g  reason: collision with root package name */
    public final io.sentry.internal.debugmeta.c f7762g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f7763h;

    /* renamed from: i  reason: collision with root package name */
    public final M f7764i;
    public final Rect j;

    /* renamed from: k  reason: collision with root package name */
    public final Rect f7765k;

    /* renamed from: l  reason: collision with root package name */
    public final RectF f7766l;

    /* renamed from: m  reason: collision with root package name */
    public O f7767m;

    /* renamed from: n  reason: collision with root package name */
    public Y f7768n;

    /* renamed from: o  reason: collision with root package name */
    public final ArrayList f7769o;

    /* renamed from: p  reason: collision with root package name */
    public final ArrayList f7770p;

    /* renamed from: p0  reason: collision with root package name */
    public final float f7771p0;

    /* renamed from: q  reason: collision with root package name */
    public final ArrayList f7772q;

    /* renamed from: q0  reason: collision with root package name */
    public final float f7773q0;

    /* renamed from: r  reason: collision with root package name */
    public C0023v f7774r;

    /* renamed from: r0  reason: collision with root package name */
    public boolean f7775r0;

    /* renamed from: s  reason: collision with root package name */
    public boolean f7776s;

    /* renamed from: s0  reason: collision with root package name */
    public final n0 f7777s0;

    /* renamed from: t  reason: collision with root package name */
    public boolean f7778t;

    /* renamed from: t0  reason: collision with root package name */
    public C0026y f7779t0;

    /* renamed from: u  reason: collision with root package name */
    public boolean f7780u;

    /* renamed from: u0  reason: collision with root package name */
    public final C0024w f7781u0;

    /* renamed from: v  reason: collision with root package name */
    public int f7782v;
    public final k0 v0;

    /* renamed from: w  reason: collision with root package name */
    public boolean f7783w;

    /* renamed from: w0  reason: collision with root package name */
    public b0 f7784w0;
    public boolean x;

    /* renamed from: x0  reason: collision with root package name */
    public ArrayList f7785x0;

    /* renamed from: y  reason: collision with root package name */
    public boolean f7786y;

    /* renamed from: y0  reason: collision with root package name */
    public boolean f7787y0;

    /* renamed from: z  reason: collision with root package name */
    public int f7788z;
    public boolean z0;

    /* JADX WARNING: type inference failed for: r0v3, types: [H0.l0, java.lang.Object] */
    static {
        boolean z9;
        if (Build.VERSION.SDK_INT >= 23) {
            z9 = true;
        } else {
            z9 = false;
        }
        f7714S0 = z9;
        Class cls = Integer.TYPE;
        f7717V0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.recyclerViewStyle);
    }

    public static RecyclerView G(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            RecyclerView G9 = G(viewGroup.getChildAt(i6));
            if (G9 != null) {
                return G9;
            }
        }
        return null;
    }

    public static o0 L(View view) {
        if (view == null) {
            return null;
        }
        return ((Z) view.getLayoutParams()).f1611a;
    }

    private C0201k getScrollingChildHelper() {
        if (this.f7729E0 == null) {
            this.f7729E0 = new C0201k(this);
        }
        return this.f7729E0;
    }

    public static void l(o0 o0Var) {
        WeakReference weakReference = o0Var.f1738b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view != o0Var.f1737a) {
                    ViewParent parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                    } else {
                        view = null;
                    }
                } else {
                    return;
                }
            }
            o0Var.f1738b = null;
        }
    }

    public static int o(int i6, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i9) {
        if (i6 > 0 && edgeEffect != null && com.bumptech.glide.c.g(edgeEffect) != 0.0f) {
            int round = Math.round(com.bumptech.glide.c.j(edgeEffect, (((float) (-i6)) * 4.0f) / ((float) i9), 0.5f) * (((float) (-i9)) / 4.0f));
            if (round != i6) {
                edgeEffect.finish();
            }
            return i6 - round;
        } else if (i6 >= 0 || edgeEffect2 == null || com.bumptech.glide.c.g(edgeEffect2) == 0.0f) {
            return i6;
        } else {
            float f9 = (float) i9;
            int round2 = Math.round(com.bumptech.glide.c.j(edgeEffect2, (((float) i6) * 4.0f) / f9, 0.5f) * (f9 / 4.0f));
            if (round2 != i6) {
                edgeEffect2.finish();
            }
            return i6 - round2;
        }
    }

    public static void setDebugAssertionsEnabled(boolean z9) {
        f7710O0 = z9;
    }

    public static void setVerboseLoggingEnabled(boolean z9) {
        f7711P0 = z9;
    }

    public final void A() {
        if (this.f7736I == null) {
            ((l0) this.f7732G).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.f7736I = edgeEffect;
            if (this.f7763h) {
                edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public final String B() {
        return " " + super.toString() + ", adapter:" + this.f7767m + ", layout:" + this.f7768n + ", context:" + getContext();
    }

    public final void C(k0 k0Var) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.f7777s0.f1719c;
            overScroller.getFinalX();
            overScroller.getCurrX();
            k0Var.getClass();
            overScroller.getFinalY();
            overScroller.getCurrY();
            return;
        }
        k0Var.getClass();
    }

    public final View D(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = (View) parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean E(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.f7772q;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            C0023v vVar = (C0023v) arrayList.get(i6);
            int i9 = vVar.f1822v;
            if (i9 == 1) {
                boolean d9 = vVar.d(motionEvent.getX(), motionEvent.getY());
                boolean c9 = vVar.c(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (d9 || c9)) {
                    if (c9) {
                        vVar.f1823w = 1;
                        vVar.f1816p = (float) ((int) motionEvent.getX());
                    } else if (d9) {
                        vVar.f1823w = 2;
                        vVar.f1813m = (float) ((int) motionEvent.getY());
                    }
                    vVar.f(2);
                }
            } else if (i9 != 2) {
                continue;
            }
            if (action != 3) {
                this.f7774r = vVar;
                return true;
            }
        }
        return false;
    }

    public final void F(int[] iArr) {
        int q5 = this.f7761f.q();
        if (q5 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i6 = Integer.MAX_VALUE;
        int i9 = Integer.MIN_VALUE;
        for (int i10 = 0; i10 < q5; i10++) {
            o0 L9 = L(this.f7761f.p(i10));
            if (!L9.p()) {
                int b9 = L9.b();
                if (b9 < i6) {
                    i6 = b9;
                }
                if (b9 > i9) {
                    i9 = b9;
                }
            }
        }
        iArr[0] = i6;
        iArr[1] = i9;
    }

    public final o0 H(int i6) {
        o0 o0Var = null;
        if (this.f7724C) {
            return null;
        }
        int v9 = this.f7761f.v();
        for (int i9 = 0; i9 < v9; i9++) {
            o0 L9 = L(this.f7761f.t(i9));
            if (L9 != null && !L9.i() && I(L9) == i6) {
                if (!((ArrayList) this.f7761f.f463b).contains(L9.f1737a)) {
                    return L9;
                }
                o0Var = L9;
            }
        }
        return o0Var;
    }

    public final int I(o0 o0Var) {
        if (o0Var.d(524) || !o0Var.f()) {
            return -1;
        }
        C0004b bVar = this.f7760e;
        int i6 = o0Var.f1739c;
        ArrayList arrayList = (ArrayList) bVar.f1621c;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C0003a aVar = (C0003a) arrayList.get(i9);
            int i10 = aVar.f1615a;
            if (i10 != 1) {
                if (i10 == 2) {
                    int i11 = aVar.f1616b;
                    if (i11 <= i6) {
                        int i12 = aVar.f1618d;
                        if (i11 + i12 > i6) {
                            return -1;
                        }
                        i6 -= i12;
                    } else {
                        continue;
                    }
                } else if (i10 == 8) {
                    int i13 = aVar.f1616b;
                    if (i13 == i6) {
                        i6 = aVar.f1618d;
                    } else {
                        if (i13 < i6) {
                            i6--;
                        }
                        if (aVar.f1618d <= i6) {
                            i6++;
                        }
                    }
                }
            } else if (aVar.f1616b <= i6) {
                i6 += aVar.f1618d;
            }
        }
        return i6;
    }

    public final long J(o0 o0Var) {
        if (this.f7767m.f1583b) {
            return o0Var.f1741e;
        }
        return (long) o0Var.f1739c;
    }

    public final o0 K(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return L(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect M(View view) {
        Z z9 = (Z) view.getLayoutParams();
        boolean z10 = z9.f1613c;
        Rect rect = z9.f1612b;
        if (!z10) {
            return rect;
        }
        if (this.v0.f1694g && (z9.f1611a.l() || z9.f1611a.g())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.f7770p;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            Rect rect2 = this.j;
            rect2.set(0, 0, 0, 0);
            ((W) arrayList.get(i6)).getClass();
            ((Z) view.getLayoutParams()).f1611a.getClass();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        z9.f1613c = false;
        return rect;
    }

    public final boolean N() {
        if (!this.f7780u || this.f7724C || this.f7760e.h()) {
            return true;
        }
        return false;
    }

    public final boolean O() {
        if (this.f7728E > 0) {
            return true;
        }
        return false;
    }

    public final void P(int i6) {
        if (this.f7768n != null) {
            setScrollState(2);
            this.f7768n.o0(i6);
            awakenScrollBars();
        }
    }

    public final void Q() {
        int v9 = this.f7761f.v();
        for (int i6 = 0; i6 < v9; i6++) {
            ((Z) this.f7761f.t(i6).getLayoutParams()).f1613c = true;
        }
        ArrayList arrayList = this.f7758c.f1644c;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            Z z9 = (Z) ((o0) arrayList.get(i9)).f1737a.getLayoutParams();
            if (z9 != null) {
                z9.f1613c = true;
            }
        }
    }

    public final void R(int i6, int i9, boolean z9) {
        int i10 = i6 + i9;
        int v9 = this.f7761f.v();
        for (int i11 = 0; i11 < v9; i11++) {
            o0 L9 = L(this.f7761f.t(i11));
            if (L9 != null && !L9.p()) {
                int i12 = L9.f1739c;
                k0 k0Var = this.v0;
                if (i12 >= i10) {
                    if (f7711P0) {
                        L9.toString();
                    }
                    L9.m(-i9, z9);
                    k0Var.f1693f = true;
                } else if (i12 >= i6) {
                    if (f7711P0) {
                        L9.toString();
                    }
                    L9.a(8);
                    L9.m(-i9, z9);
                    L9.f1739c = i6 - 1;
                    k0Var.f1693f = true;
                }
            }
        }
        e0 e0Var = this.f7758c;
        ArrayList arrayList = e0Var.f1644c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            o0 o0Var = (o0) arrayList.get(size);
            if (o0Var != null) {
                int i13 = o0Var.f1739c;
                if (i13 >= i10) {
                    if (f7711P0) {
                        o0Var.toString();
                    }
                    o0Var.m(-i9, z9);
                } else if (i13 >= i6) {
                    o0Var.a(8);
                    e0Var.g(size);
                }
            }
        }
        requestLayout();
    }

    public final void S() {
        this.f7728E++;
    }

    public final void T(boolean z9) {
        int i6;
        AccessibilityManager accessibilityManager;
        int i9 = this.f7728E - 1;
        this.f7728E = i9;
        if (i9 >= 1) {
            return;
        }
        if (!f7710O0 || i9 >= 0) {
            this.f7728E = 0;
            if (z9) {
                int i10 = this.f7788z;
                this.f7788z = 0;
                if (!(i10 == 0 || (accessibilityManager = this.f7722B) == null || !accessibilityManager.isEnabled())) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    obtain.setContentChangeTypes(i10);
                    sendAccessibilityEventUnchecked(obtain);
                }
                ArrayList arrayList = this.f7737I0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    o0 o0Var = (o0) arrayList.get(size);
                    if (o0Var.f1737a.getParent() == this && !o0Var.p() && (i6 = o0Var.f1752q) != -1) {
                        ViewCompat.j0(o0Var.f1737a, i6);
                        o0Var.f1752q = -1;
                    }
                }
                arrayList.clear();
                return;
            }
            return;
        }
        throw new IllegalStateException(A1.c.i(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
    }

    public final void U(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f7746N) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.f7746N = motionEvent.getPointerId(i6);
            int x9 = (int) (motionEvent.getX(i6) + 0.5f);
            this.f7750R = x9;
            this.f7749P = x9;
            int y8 = (int) (motionEvent.getY(i6) + 0.5f);
            this.f7751S = y8;
            this.Q = y8;
        }
    }

    public final void V() {
        if (!this.f7723B0 && this.f7776s) {
            ViewCompat.U(this, this.f7739J0);
            this.f7723B0 = true;
        }
    }

    public final void W() {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (this.f7724C) {
            C0004b bVar = this.f7760e;
            bVar.l((ArrayList) bVar.f1621c);
            bVar.l((ArrayList) bVar.f1622d);
            bVar.f1619a = 0;
            if (this.f7726D) {
                this.f7768n.Y();
            }
        }
        if (this.f7742L == null || !this.f7768n.A0()) {
            this.f7760e.c();
        } else {
            this.f7760e.k();
        }
        if (this.f7787y0 || this.z0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!this.f7780u || this.f7742L == null || ((!(z11 = this.f7724C) && !z9 && !this.f7768n.f1602f) || (z11 && !this.f7767m.f1583b))) {
            z10 = false;
        } else {
            z10 = true;
        }
        k0 k0Var = this.v0;
        k0Var.j = z10;
        if (z10 && z9 && !this.f7724C && this.f7742L != null && this.f7768n.A0()) {
            z12 = true;
        }
        k0Var.f1697k = z12;
    }

    public final void X(boolean z9) {
        this.f7726D = z9 | this.f7726D;
        this.f7724C = true;
        int v9 = this.f7761f.v();
        for (int i6 = 0; i6 < v9; i6++) {
            o0 L9 = L(this.f7761f.t(i6));
            if (L9 != null && !L9.p()) {
                L9.a(6);
            }
        }
        Q();
        e0 e0Var = this.f7758c;
        ArrayList arrayList = e0Var.f1644c;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            o0 o0Var = (o0) arrayList.get(i9);
            if (o0Var != null) {
                o0Var.a(6);
                o0Var.a(1024);
            }
        }
        O o5 = e0Var.f1649h.f7767m;
        if (o5 == null || !o5.f1583b) {
            e0Var.f();
        }
    }

    public final void Y(o0 o0Var, U u9) {
        o0Var.j &= -8193;
        boolean z9 = this.v0.f1695h;
        io.sentry.internal.debugmeta.c cVar = this.f7762g;
        if (z9 && o0Var.l() && !o0Var.i() && !o0Var.p()) {
            ((g) cVar.f18996c).h(J(o0Var), o0Var);
        }
        i iVar = (i) cVar.f18995b;
        z0 z0Var = (z0) iVar.get(o0Var);
        if (z0Var == null) {
            z0Var = z0.a();
            iVar.put(o0Var, z0Var);
        }
        z0Var.f1867b = u9;
        z0Var.f1866a |= 4;
    }

    public final int Z(int i6, float f9) {
        float height = f9 / ((float) getHeight());
        float width = ((float) i6) / ((float) getWidth());
        EdgeEffect edgeEffect = this.f7734H;
        float f10 = 0.0f;
        if (edgeEffect == null || com.bumptech.glide.c.g(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f7738J;
            if (!(edgeEffect2 == null || com.bumptech.glide.c.g(edgeEffect2) == 0.0f)) {
                if (canScrollHorizontally(1)) {
                    this.f7738J.onRelease();
                } else {
                    float j5 = com.bumptech.glide.c.j(this.f7738J, width, height);
                    if (com.bumptech.glide.c.g(this.f7738J) == 0.0f) {
                        this.f7738J.onRelease();
                    }
                    f10 = j5;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f7734H.onRelease();
            } else {
                float f11 = -com.bumptech.glide.c.j(this.f7734H, -width, 1.0f - height);
                if (com.bumptech.glide.c.g(this.f7734H) == 0.0f) {
                    this.f7734H.onRelease();
                }
                f10 = f11;
            }
            invalidate();
        }
        return Math.round(f10 * ((float) getWidth()));
    }

    public final int a0(int i6, float f9) {
        float width = f9 / ((float) getWidth());
        float height = ((float) i6) / ((float) getHeight());
        EdgeEffect edgeEffect = this.f7736I;
        float f10 = 0.0f;
        if (edgeEffect == null || com.bumptech.glide.c.g(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f7740K;
            if (!(edgeEffect2 == null || com.bumptech.glide.c.g(edgeEffect2) == 0.0f)) {
                if (canScrollVertically(1)) {
                    this.f7740K.onRelease();
                } else {
                    float j5 = com.bumptech.glide.c.j(this.f7740K, height, 1.0f - width);
                    if (com.bumptech.glide.c.g(this.f7740K) == 0.0f) {
                        this.f7740K.onRelease();
                    }
                    f10 = j5;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f7736I.onRelease();
            } else {
                float f11 = -com.bumptech.glide.c.j(this.f7736I, -height, width);
                if (com.bumptech.glide.c.g(this.f7736I) == 0.0f) {
                    this.f7736I.onRelease();
                }
                f10 = f11;
            }
            invalidate();
        }
        return Math.round(f10 * ((float) getHeight()));
    }

    public final void addFocusables(ArrayList arrayList, int i6, int i9) {
        Y y8 = this.f7768n;
        if (y8 != null) {
            y8.getClass();
        }
        super.addFocusables(arrayList, i6, i9);
    }

    public final void b0(View view, View view2) {
        View view3;
        boolean z9;
        if (view2 != null) {
            view3 = view2;
        } else {
            view3 = view;
        }
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.j;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof Z) {
            Z z10 = (Z) layoutParams;
            if (!z10.f1613c) {
                int i6 = rect.left;
                Rect rect2 = z10.f1612b;
                rect.left = i6 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        Y y8 = this.f7768n;
        boolean z11 = !this.f7780u;
        if (view2 == null) {
            z9 = true;
        } else {
            z9 = false;
        }
        y8.l0(this, view, this.j, z11, z9);
    }

    public final void c0() {
        VelocityTracker velocityTracker = this.f7748O;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z9 = false;
        k0(0);
        EdgeEffect edgeEffect = this.f7734H;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z9 = this.f7734H.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f7736I;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z9 |= this.f7736I.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f7738J;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z9 |= this.f7738J.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f7740K;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z9 |= this.f7740K.isFinished();
        }
        if (z9) {
            ViewCompat.T(this);
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof Z) || !this.f7768n.f((Z) layoutParams)) {
            return false;
        }
        return true;
    }

    public final int computeHorizontalScrollExtent() {
        Y y8 = this.f7768n;
        if (y8 != null && y8.d()) {
            return this.f7768n.j(this.v0);
        }
        return 0;
    }

    public final int computeHorizontalScrollOffset() {
        Y y8 = this.f7768n;
        if (y8 != null && y8.d()) {
            return this.f7768n.k(this.v0);
        }
        return 0;
    }

    public final int computeHorizontalScrollRange() {
        Y y8 = this.f7768n;
        if (y8 != null && y8.d()) {
            return this.f7768n.l(this.v0);
        }
        return 0;
    }

    public final int computeVerticalScrollExtent() {
        Y y8 = this.f7768n;
        if (y8 != null && y8.e()) {
            return this.f7768n.m(this.v0);
        }
        return 0;
    }

    public final int computeVerticalScrollOffset() {
        Y y8 = this.f7768n;
        if (y8 != null && y8.e()) {
            return this.f7768n.n(this.v0);
        }
        return 0;
    }

    public final int computeVerticalScrollRange() {
        Y y8 = this.f7768n;
        if (y8 != null && y8.e()) {
            return this.f7768n.o(this.v0);
        }
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00ec  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d0(int r19, int r20, android.view.MotionEvent r21, int r22) {
        /*
            r18 = this;
            r8 = r18
            r9 = r19
            r10 = r20
            r18.p()
            H0.O r0 = r8.f7767m
            int[] r11 = r8.f7735H0
            r12 = 1
            r13 = 0
            if (r0 == 0) goto L_0x0027
            r11[r13] = r13
            r11[r12] = r13
            r8.e0(r9, r10, r11)
            r0 = r11[r13]
            r1 = r11[r12]
            int r2 = r9 - r0
            int r3 = r10 - r1
            r14 = r0
            r15 = r1
            r16 = r2
            r17 = r3
            goto L_0x002d
        L_0x0027:
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
        L_0x002d:
            java.util.ArrayList r0 = r8.f7770p
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0038
            r18.invalidate()
        L_0x0038:
            r11[r13] = r13
            r11[r12] = r13
            int[] r5 = r8.f7731F0
            r0 = r18
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r17
            r6 = r22
            r7 = r11
            r0.v(r1, r2, r3, r4, r5, r6, r7)
            r0 = r11[r13]
            int r1 = r16 - r0
            r2 = r11[r12]
            int r3 = r17 - r2
            if (r0 != 0) goto L_0x005b
            if (r2 == 0) goto L_0x0059
            goto L_0x005b
        L_0x0059:
            r0 = 0
            goto L_0x005c
        L_0x005b:
            r0 = 1
        L_0x005c:
            int r2 = r8.f7750R
            int[] r4 = r8.f7731F0
            r5 = r4[r13]
            int r2 = r2 - r5
            r8.f7750R = r2
            int r2 = r8.f7751S
            r4 = r4[r12]
            int r2 = r2 - r4
            r8.f7751S = r2
            int[] r2 = r8.f7733G0
            r6 = r2[r13]
            int r6 = r6 + r5
            r2[r13] = r6
            r5 = r2[r12]
            int r5 = r5 + r4
            r2[r12] = r5
            int r2 = r18.getOverScrollMode()
            r4 = 2
            if (r2 == r4) goto L_0x0117
            if (r21 == 0) goto L_0x0114
            int r2 = r21.getSource()
            r4 = 8194(0x2002, float:1.1482E-41)
            r2 = r2 & r4
            if (r2 != r4) goto L_0x008c
            goto L_0x0114
        L_0x008c:
            float r2 = r21.getX()
            float r1 = (float) r1
            float r4 = r21.getY()
            float r3 = (float) r3
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            int r7 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r7 >= 0) goto L_0x00b6
            r18.y()
            android.widget.EdgeEffect r7 = r8.f7734H
            float r11 = -r1
            int r12 = r18.getWidth()
            float r12 = (float) r12
            float r11 = r11 / r12
            int r12 = r18.getHeight()
            float r12 = (float) r12
            float r4 = r4 / r12
            float r4 = r5 - r4
            com.bumptech.glide.c.j(r7, r11, r4)
        L_0x00b4:
            r4 = 1
            goto L_0x00d1
        L_0x00b6:
            int r7 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r7 <= 0) goto L_0x00d0
            r18.z()
            android.widget.EdgeEffect r7 = r8.f7738J
            int r11 = r18.getWidth()
            float r11 = (float) r11
            float r11 = r1 / r11
            int r12 = r18.getHeight()
            float r12 = (float) r12
            float r4 = r4 / r12
            com.bumptech.glide.c.j(r7, r11, r4)
            goto L_0x00b4
        L_0x00d0:
            r4 = 0
        L_0x00d1:
            int r7 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r7 >= 0) goto L_0x00ec
            r18.A()
            android.widget.EdgeEffect r4 = r8.f7736I
            float r5 = -r3
            int r7 = r18.getHeight()
            float r7 = (float) r7
            float r5 = r5 / r7
            int r7 = r18.getWidth()
            float r7 = (float) r7
            float r2 = r2 / r7
            com.bumptech.glide.c.j(r4, r5, r2)
        L_0x00ea:
            r4 = 1
            goto L_0x0107
        L_0x00ec:
            int r7 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r7 <= 0) goto L_0x0107
            r18.x()
            android.widget.EdgeEffect r4 = r8.f7740K
            int r7 = r18.getHeight()
            float r7 = (float) r7
            float r7 = r3 / r7
            int r11 = r18.getWidth()
            float r11 = (float) r11
            float r2 = r2 / r11
            float r5 = r5 - r2
            com.bumptech.glide.c.j(r4, r7, r5)
            goto L_0x00ea
        L_0x0107:
            if (r4 != 0) goto L_0x0111
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 != 0) goto L_0x0111
            int r1 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r1 == 0) goto L_0x0114
        L_0x0111:
            androidx.core.view.ViewCompat.T(r18)
        L_0x0114:
            r18.n(r19, r20)
        L_0x0117:
            if (r14 != 0) goto L_0x011b
            if (r15 == 0) goto L_0x011e
        L_0x011b:
            r8.w(r14, r15)
        L_0x011e:
            boolean r1 = r18.awakenScrollBars()
            if (r1 != 0) goto L_0x0127
            r18.invalidate()
        L_0x0127:
            if (r0 != 0) goto L_0x0130
            if (r14 != 0) goto L_0x0130
            if (r15 == 0) goto L_0x012e
            goto L_0x0130
        L_0x012e:
            r12 = 0
            goto L_0x0131
        L_0x0130:
            r12 = 1
        L_0x0131:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.d0(int, int, android.view.MotionEvent, int):boolean");
    }

    public final boolean dispatchNestedFling(float f9, float f10, boolean z9) {
        return getScrollingChildHelper().a(f9, f10, z9);
    }

    public final boolean dispatchNestedPreFling(float f9, float f10) {
        return getScrollingChildHelper().b(f9, f10);
    }

    public final boolean dispatchNestedPreScroll(int i6, int i9, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i6, i9, 0, iArr, iArr2);
    }

    public final boolean dispatchNestedScroll(int i6, int i9, int i10, int i11, int[] iArr) {
        return getScrollingChildHelper().d(i6, i9, i10, i11, iArr, 0, (int[]) null);
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    public final void draw(Canvas canvas) {
        boolean z9;
        int i6;
        boolean z10;
        boolean z11;
        int i9;
        super.draw(canvas);
        ArrayList arrayList = this.f7770p;
        int size = arrayList.size();
        boolean z12 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ((W) arrayList.get(i10)).b(canvas, this);
        }
        EdgeEffect edgeEffect = this.f7734H;
        boolean z13 = true;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z9 = false;
        } else {
            int save = canvas.save();
            if (this.f7763h) {
                i9 = getPaddingBottom();
            } else {
                i9 = 0;
            }
            canvas.rotate(270.0f);
            canvas.translate((float) ((-getHeight()) + i9), 0.0f);
            EdgeEffect edgeEffect2 = this.f7734H;
            if (edgeEffect2 == null || !edgeEffect2.draw(canvas)) {
                z9 = false;
            } else {
                z9 = true;
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f7736I;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f7763h) {
                canvas.translate((float) getPaddingLeft(), (float) getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f7736I;
            if (edgeEffect4 == null || !edgeEffect4.draw(canvas)) {
                z11 = false;
            } else {
                z11 = true;
            }
            z9 |= z11;
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f7738J;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            if (this.f7763h) {
                i6 = getPaddingTop();
            } else {
                i6 = 0;
            }
            canvas.rotate(90.0f);
            canvas.translate((float) i6, (float) (-width));
            EdgeEffect edgeEffect6 = this.f7738J;
            if (edgeEffect6 == null || !edgeEffect6.draw(canvas)) {
                z10 = false;
            } else {
                z10 = true;
            }
            z9 |= z10;
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f7740K;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f7763h) {
                canvas.translate((float) (getPaddingRight() + (-getWidth())), (float) (getPaddingBottom() + (-getHeight())));
            } else {
                canvas.translate((float) (-getWidth()), (float) (-getHeight()));
            }
            EdgeEffect edgeEffect8 = this.f7740K;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z12 = true;
            }
            z9 |= z12;
            canvas.restoreToCount(save4);
        }
        if (z9 || this.f7742L == null || arrayList.size() <= 0 || !this.f7742L.f()) {
            z13 = z9;
        }
        if (z13) {
            ViewCompat.T(this);
        }
    }

    public final boolean drawChild(Canvas canvas, View view, long j5) {
        return super.drawChild(canvas, view, j5);
    }

    public final void e0(int i6, int i9, int[] iArr) {
        int i10;
        int i11;
        o0 o0Var;
        C.c cVar = this.f7761f;
        i0();
        S();
        int i12 = j.f5017a;
        Trace.beginSection("RV Scroll");
        k0 k0Var = this.v0;
        C(k0Var);
        e0 e0Var = this.f7758c;
        if (i6 != 0) {
            i10 = this.f7768n.n0(i6, e0Var, k0Var);
        } else {
            i10 = 0;
        }
        if (i9 != 0) {
            i11 = this.f7768n.p0(i9, e0Var, k0Var);
        } else {
            i11 = 0;
        }
        Trace.endSection();
        int q5 = cVar.q();
        for (int i13 = 0; i13 < q5; i13++) {
            View p5 = cVar.p(i13);
            o0 K9 = K(p5);
            if (!(K9 == null || (o0Var = K9.f1745i) == null)) {
                int left = p5.getLeft();
                int top = p5.getTop();
                View view = o0Var.f1737a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        T(true);
        j0(false);
        if (iArr != null) {
            iArr[0] = i10;
            iArr[1] = i11;
        }
    }

    public final void f0(int i6) {
        F f9;
        if (!this.x) {
            setScrollState(0);
            n0 n0Var = this.f7777s0;
            n0Var.f1723g.removeCallbacks(n0Var);
            n0Var.f1719c.abortAnimation();
            Y y8 = this.f7768n;
            if (!(y8 == null || (f9 = y8.f1601e) == null)) {
                f9.i();
            }
            Y y9 = this.f7768n;
            if (y9 != null) {
                y9.o0(i6);
                awakenScrollBars();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0165, code lost:
        if (r7 > 0) goto L_0x0196;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x017c, code lost:
        if (r5 > 0) goto L_0x0196;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x017f, code lost:
        if (r7 < 0) goto L_0x0196;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0182, code lost:
        if (r5 < 0) goto L_0x0196;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x018b, code lost:
        if ((r5 * r6) <= 0) goto L_0x00db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x0194, code lost:
        if ((r5 * r6) >= 0) goto L_0x00db;
     */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0199  */
    /* JADX WARNING: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x007d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View focusSearch(android.view.View r17, int r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            H0.Y r3 = r0.f7768n
            r3.getClass()
            H0.O r3 = r0.f7767m
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L_0x0021
            H0.Y r3 = r0.f7768n
            if (r3 == 0) goto L_0x0021
            boolean r3 = r16.O()
            if (r3 != 0) goto L_0x0021
            boolean r3 = r0.x
            if (r3 != 0) goto L_0x0021
            r3 = 1
            goto L_0x0022
        L_0x0021:
            r3 = 0
        L_0x0022:
            android.view.FocusFinder r6 = android.view.FocusFinder.getInstance()
            H0.k0 r7 = r0.v0
            H0.e0 r8 = r0.f7758c
            r9 = 17
            r11 = 33
            r13 = 0
            r14 = 2
            if (r3 == 0) goto L_0x0097
            if (r2 == r14) goto L_0x0036
            if (r2 != r4) goto L_0x0097
        L_0x0036:
            H0.Y r3 = r0.f7768n
            boolean r3 = r3.e()
            if (r3 == 0) goto L_0x004d
            if (r2 != r14) goto L_0x0043
            r3 = 130(0x82, float:1.82E-43)
            goto L_0x0045
        L_0x0043:
            r3 = 33
        L_0x0045:
            android.view.View r3 = r6.findNextFocus(r0, r1, r3)
            if (r3 != 0) goto L_0x004d
            r3 = 1
            goto L_0x004e
        L_0x004d:
            r3 = 0
        L_0x004e:
            if (r3 != 0) goto L_0x007b
            H0.Y r15 = r0.f7768n
            boolean r15 = r15.d()
            if (r15 == 0) goto L_0x007b
            H0.Y r3 = r0.f7768n
            androidx.recyclerview.widget.RecyclerView r3 = r3.f1598b
            int r3 = androidx.core.view.ViewCompat.s(r3)
            if (r3 != r4) goto L_0x0064
            r3 = 1
            goto L_0x0065
        L_0x0064:
            r3 = 0
        L_0x0065:
            if (r2 != r14) goto L_0x0069
            r15 = 1
            goto L_0x006a
        L_0x0069:
            r15 = 0
        L_0x006a:
            r3 = r3 ^ r15
            if (r3 == 0) goto L_0x0070
            r3 = 66
            goto L_0x0072
        L_0x0070:
            r3 = 17
        L_0x0072:
            android.view.View r3 = r6.findNextFocus(r0, r1, r3)
            if (r3 != 0) goto L_0x007a
            r3 = 1
            goto L_0x007b
        L_0x007a:
            r3 = 0
        L_0x007b:
            if (r3 == 0) goto L_0x0092
            r16.p()
            android.view.View r3 = r16.D(r17)
            if (r3 != 0) goto L_0x0087
            return r13
        L_0x0087:
            r16.i0()
            H0.Y r3 = r0.f7768n
            r3.S(r1, r2, r8, r7)
            r0.j0(r5)
        L_0x0092:
            android.view.View r3 = r6.findNextFocus(r0, r1, r2)
            goto L_0x00b7
        L_0x0097:
            android.view.View r6 = r6.findNextFocus(r0, r1, r2)
            if (r6 != 0) goto L_0x00b6
            if (r3 == 0) goto L_0x00b6
            r16.p()
            android.view.View r3 = r16.D(r17)
            if (r3 != 0) goto L_0x00a9
            return r13
        L_0x00a9:
            r16.i0()
            H0.Y r3 = r0.f7768n
            android.view.View r3 = r3.S(r1, r2, r8, r7)
            r0.j0(r5)
            goto L_0x00b7
        L_0x00b6:
            r3 = r6
        L_0x00b7:
            if (r3 == 0) goto L_0x00ce
            boolean r6 = r3.hasFocusable()
            if (r6 != 0) goto L_0x00ce
            android.view.View r4 = r16.getFocusedChild()
            if (r4 != 0) goto L_0x00ca
            android.view.View r1 = super.focusSearch(r17, r18)
            return r1
        L_0x00ca:
            r0.b0(r3, r13)
            return r1
        L_0x00ce:
            if (r3 == 0) goto L_0x00db
            if (r3 == r0) goto L_0x00db
            if (r3 != r1) goto L_0x00d5
            goto L_0x00db
        L_0x00d5:
            android.view.View r6 = r0.D(r3)
            if (r6 != 0) goto L_0x00de
        L_0x00db:
            r4 = 0
            goto L_0x0196
        L_0x00de:
            if (r1 != 0) goto L_0x00e2
            goto L_0x0196
        L_0x00e2:
            android.view.View r6 = r16.D(r17)
            if (r6 != 0) goto L_0x00ea
            goto L_0x0196
        L_0x00ea:
            int r6 = r17.getWidth()
            int r7 = r17.getHeight()
            android.graphics.Rect r8 = r0.j
            r8.set(r5, r5, r6, r7)
            int r6 = r3.getWidth()
            int r7 = r3.getHeight()
            android.graphics.Rect r13 = r0.f7765k
            r13.set(r5, r5, r6, r7)
            r0.offsetDescendantRectToMyCoords(r1, r8)
            r0.offsetDescendantRectToMyCoords(r3, r13)
            H0.Y r6 = r0.f7768n
            androidx.recyclerview.widget.RecyclerView r6 = r6.f1598b
            int r6 = androidx.core.view.ViewCompat.s(r6)
            if (r6 != r4) goto L_0x0116
            r6 = -1
            goto L_0x0117
        L_0x0116:
            r6 = 1
        L_0x0117:
            int r15 = r8.left
            int r5 = r13.left
            if (r15 < r5) goto L_0x0121
            int r7 = r8.right
            if (r7 > r5) goto L_0x0129
        L_0x0121:
            int r7 = r8.right
            int r12 = r13.right
            if (r7 >= r12) goto L_0x0129
            r5 = 1
            goto L_0x0136
        L_0x0129:
            int r7 = r8.right
            int r12 = r13.right
            if (r7 > r12) goto L_0x0131
            if (r15 < r12) goto L_0x0135
        L_0x0131:
            if (r15 <= r5) goto L_0x0135
            r5 = -1
            goto L_0x0136
        L_0x0135:
            r5 = 0
        L_0x0136:
            int r7 = r8.top
            int r12 = r13.top
            if (r7 < r12) goto L_0x0140
            int r15 = r8.bottom
            if (r15 > r12) goto L_0x0148
        L_0x0140:
            int r15 = r8.bottom
            int r10 = r13.bottom
            if (r15 >= r10) goto L_0x0148
            r7 = 1
            goto L_0x0155
        L_0x0148:
            int r8 = r8.bottom
            int r10 = r13.bottom
            if (r8 > r10) goto L_0x0150
            if (r7 < r10) goto L_0x0154
        L_0x0150:
            if (r7 <= r12) goto L_0x0154
            r7 = -1
            goto L_0x0155
        L_0x0154:
            r7 = 0
        L_0x0155:
            if (r2 == r4) goto L_0x018e
            if (r2 == r14) goto L_0x0185
            if (r2 == r9) goto L_0x0182
            if (r2 == r11) goto L_0x017f
            r6 = 66
            if (r2 == r6) goto L_0x017c
            r6 = 130(0x82, float:1.82E-43)
            if (r2 != r6) goto L_0x0168
            if (r7 <= 0) goto L_0x00db
            goto L_0x0196
        L_0x0168:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Invalid direction: "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = A1.c.i(r0, r3)
            r1.<init>(r2)
            throw r1
        L_0x017c:
            if (r5 <= 0) goto L_0x00db
            goto L_0x0196
        L_0x017f:
            if (r7 >= 0) goto L_0x00db
            goto L_0x0196
        L_0x0182:
            if (r5 >= 0) goto L_0x00db
            goto L_0x0196
        L_0x0185:
            if (r7 > 0) goto L_0x0196
            if (r7 != 0) goto L_0x00db
            int r5 = r5 * r6
            if (r5 <= 0) goto L_0x00db
            goto L_0x0196
        L_0x018e:
            if (r7 < 0) goto L_0x0196
            if (r7 != 0) goto L_0x00db
            int r5 = r5 * r6
            if (r5 >= 0) goto L_0x00db
        L_0x0196:
            if (r4 == 0) goto L_0x0199
            goto L_0x019d
        L_0x0199:
            android.view.View r3 = super.focusSearch(r17, r18)
        L_0x019d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final boolean g0(EdgeEffect edgeEffect, int i6, int i9) {
        if (i6 > 0) {
            return true;
        }
        float g5 = com.bumptech.glide.c.g(edgeEffect) * ((float) i9);
        float f9 = this.f7756a * 0.015f;
        double log = Math.log((double) ((((float) Math.abs(-i6)) * 0.35f) / f9));
        double d9 = (double) f7713R0;
        if (((float) (Math.exp((d9 / (d9 - 1.0d)) * log) * ((double) f9))) < g5) {
            return true;
        }
        return false;
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        Y y8 = this.f7768n;
        if (y8 != null) {
            return y8.r();
        }
        throw new IllegalStateException(A1.c.i(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Y y8 = this.f7768n;
        if (y8 != null) {
            return y8.s(getContext(), attributeSet);
        }
        throw new IllegalStateException(A1.c.i(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public O getAdapter() {
        return this.f7767m;
    }

    public int getBaseline() {
        Y y8 = this.f7768n;
        if (y8 == null) {
            return super.getBaseline();
        }
        y8.getClass();
        return -1;
    }

    public final int getChildDrawingOrder(int i6, int i9) {
        return super.getChildDrawingOrder(i6, i9);
    }

    public boolean getClipToPadding() {
        return this.f7763h;
    }

    public q0 getCompatAccessibilityDelegate() {
        return this.f7725C0;
    }

    public T getEdgeEffectFactory() {
        return this.f7732G;
    }

    public V getItemAnimator() {
        return this.f7742L;
    }

    public int getItemDecorationCount() {
        return this.f7770p.size();
    }

    public Y getLayoutManager() {
        return this.f7768n;
    }

    public int getMaxFlingVelocity() {
        return this.f7755W;
    }

    public int getMinFlingVelocity() {
        return this.f7754V;
    }

    public long getNanoTime() {
        if (f7716U0) {
            return System.nanoTime();
        }
        return 0;
    }

    public a0 getOnFlingListener() {
        return this.f7753U;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f7775r0;
    }

    public d0 getRecycledViewPool() {
        return this.f7758c.c();
    }

    public int getScrollState() {
        return this.f7744M;
    }

    public final void h(o0 o0Var) {
        boolean z9;
        View view = o0Var.f1737a;
        if (view.getParent() == this) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f7758c.l(K(view));
        if (o0Var.k()) {
            this.f7761f.l(view, -1, view.getLayoutParams(), true);
        } else if (!z9) {
            this.f7761f.k(view, -1, true);
        } else {
            C.c cVar = this.f7761f;
            int indexOfChild = ((RecyclerView) ((h) cVar.f464c).f3856b).indexOfChild(view);
            if (indexOfChild >= 0) {
                ((C0010h) cVar.f465d).h(indexOfChild);
                cVar.x(view);
                return;
            }
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void h0(int i6, int i9, boolean z9) {
        Y y8 = this.f7768n;
        if (y8 != null && !this.x) {
            int i10 = 0;
            if (!y8.d()) {
                i6 = 0;
            }
            if (!this.f7768n.e()) {
                i9 = 0;
            }
            if (i6 != 0 || i9 != 0) {
                if (z9) {
                    if (i6 != 0) {
                        i10 = 1;
                    }
                    if (i9 != 0) {
                        i10 |= 2;
                    }
                    getScrollingChildHelper().g(i10, 1);
                }
                this.f7777s0.c(i6, i9, Integer.MIN_VALUE, (Interpolator) null);
            }
        }
    }

    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(W w7) {
        Y y8 = this.f7768n;
        if (y8 != null) {
            y8.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f7770p;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(w7);
        Q();
        requestLayout();
    }

    public final void i0() {
        int i6 = this.f7782v + 1;
        this.f7782v = i6;
        if (i6 == 1 && !this.x) {
            this.f7783w = false;
        }
    }

    public final boolean isAttachedToWindow() {
        return this.f7776s;
    }

    public final boolean isLayoutSuppressed() {
        return this.x;
    }

    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f5868d;
    }

    public final void j(b0 b0Var) {
        if (this.f7785x0 == null) {
            this.f7785x0 = new ArrayList();
        }
        this.f7785x0.add(b0Var);
    }

    public final void j0(boolean z9) {
        if (this.f7782v < 1) {
            if (!f7710O0) {
                this.f7782v = 1;
            } else {
                throw new IllegalStateException(A1.c.i(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
            }
        }
        if (!z9 && !this.x) {
            this.f7783w = false;
        }
        if (this.f7782v == 1) {
            if (z9 && this.f7783w && !this.x && this.f7768n != null && this.f7767m != null) {
                r();
            }
            if (!this.x) {
                this.f7783w = false;
            }
        }
        this.f7782v--;
    }

    public final void k(String str) {
        if (O()) {
            if (str == null) {
                throw new IllegalStateException(A1.c.i(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
            }
            throw new IllegalStateException(str);
        } else if (this.f7730F > 0) {
            new IllegalStateException(A1.c.i(this, new StringBuilder("")));
        }
    }

    public final void k0(int i6) {
        getScrollingChildHelper().h(i6);
    }

    public final void m() {
        int v9 = this.f7761f.v();
        for (int i6 = 0; i6 < v9; i6++) {
            o0 L9 = L(this.f7761f.t(i6));
            if (!L9.p()) {
                L9.f1740d = -1;
                L9.f1743g = -1;
            }
        }
        e0 e0Var = this.f7758c;
        ArrayList arrayList = e0Var.f1644c;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            o0 o0Var = (o0) arrayList.get(i9);
            o0Var.f1740d = -1;
            o0Var.f1743g = -1;
        }
        ArrayList arrayList2 = e0Var.f1642a;
        int size2 = arrayList2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            o0 o0Var2 = (o0) arrayList2.get(i10);
            o0Var2.f1740d = -1;
            o0Var2.f1743g = -1;
        }
        ArrayList arrayList3 = e0Var.f1643b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i11 = 0; i11 < size3; i11++) {
                o0 o0Var3 = (o0) e0Var.f1643b.get(i11);
                o0Var3.f1740d = -1;
                o0Var3.f1743g = -1;
            }
        }
    }

    public final void n(int i6, int i9) {
        boolean z9;
        EdgeEffect edgeEffect = this.f7734H;
        if (edgeEffect == null || edgeEffect.isFinished() || i6 <= 0) {
            z9 = false;
        } else {
            this.f7734H.onRelease();
            z9 = this.f7734H.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f7738J;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i6 < 0) {
            this.f7738J.onRelease();
            z9 |= this.f7738J.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f7736I;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i9 > 0) {
            this.f7736I.onRelease();
            z9 |= this.f7736I.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f7740K;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i9 < 0) {
            this.f7740K.onRelease();
            z9 |= this.f7740K.isFinished();
        }
        if (z9) {
            ViewCompat.T(this);
        }
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [H0.y, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0061, code lost:
        if (r1 >= 30.0f) goto L_0x0066;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f7728E = r0
            r1 = 1
            r5.f7776s = r1
            boolean r2 = r5.f7780u
            if (r2 == 0) goto L_0x0015
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L_0x0015
            r2 = 1
            goto L_0x0016
        L_0x0015:
            r2 = 0
        L_0x0016:
            r5.f7780u = r2
            H0.e0 r2 = r5.f7758c
            r2.d()
            H0.Y r2 = r5.f7768n
            if (r2 == 0) goto L_0x0026
            r2.f1603g = r1
            r2.Q(r5)
        L_0x0026:
            r5.f7723B0 = r0
            boolean r0 = f7716U0
            if (r0 == 0) goto L_0x008f
            java.lang.ThreadLocal r0 = H0.C0026y.f1857e
            java.lang.Object r1 = r0.get()
            H0.y r1 = (H0.C0026y) r1
            r5.f7779t0 = r1
            if (r1 != 0) goto L_0x0072
            H0.y r1 = new H0.y
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f1859a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f1862d = r2
            r5.f7779t0 = r1
            android.view.Display r1 = androidx.core.view.ViewCompat.m(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L_0x0064
            if (r1 == 0) goto L_0x0064
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x0064
            goto L_0x0066
        L_0x0064:
            r1 = 1114636288(0x42700000, float:60.0)
        L_0x0066:
            H0.y r2 = r5.f7779t0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f1861c = r3
            r0.set(r2)
        L_0x0072:
            H0.y r0 = r5.f7779t0
            r0.getClass()
            boolean r1 = f7710O0
            java.util.ArrayList r0 = r0.f1859a
            if (r1 == 0) goto L_0x008c
            boolean r1 = r0.contains(r5)
            if (r1 != 0) goto L_0x0084
            goto L_0x008c
        L_0x0084:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "RecyclerView already present in worker list!"
            r0.<init>(r1)
            throw r0
        L_0x008c:
            r0.add(r5)
        L_0x008f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    public void onDetachedFromWindow() {
        e0 e0Var;
        C0026y yVar;
        F f9;
        super.onDetachedFromWindow();
        V v9 = this.f7742L;
        if (v9 != null) {
            v9.e();
        }
        int i6 = 0;
        setScrollState(0);
        n0 n0Var = this.f7777s0;
        n0Var.f1723g.removeCallbacks(n0Var);
        n0Var.f1719c.abortAnimation();
        Y y8 = this.f7768n;
        if (!(y8 == null || (f9 = y8.f1601e) == null)) {
            f9.i();
        }
        this.f7776s = false;
        Y y9 = this.f7768n;
        if (y9 != null) {
            y9.f1603g = false;
            y9.R(this);
        }
        this.f7737I0.clear();
        removeCallbacks(this.f7739J0);
        this.f7762g.getClass();
        do {
        } while (z0.f1865d.a() != null);
        int i9 = 0;
        while (true) {
            e0Var = this.f7758c;
            ArrayList arrayList = e0Var.f1644c;
            if (i9 >= arrayList.size()) {
                break;
            }
            e.c(((o0) arrayList.get(i9)).f1737a);
            i9++;
        }
        e0Var.e(e0Var.f1649h.f7767m, false);
        while (i6 < getChildCount()) {
            int i10 = i6 + 1;
            View childAt = getChildAt(i6);
            if (childAt != null) {
                C0253a aVar = (C0253a) childAt.getTag(R.id.pooling_container_listener_holder_tag);
                if (aVar == null) {
                    aVar = new C0253a();
                    childAt.setTag(R.id.pooling_container_listener_holder_tag, aVar);
                }
                ArrayList arrayList2 = aVar.f6674a;
                int s3 = b.s(arrayList2);
                if (-1 >= s3) {
                    i6 = i10;
                } else {
                    arrayList2.get(s3).getClass();
                    throw new ClassCastException();
                }
            } else {
                throw new IndexOutOfBoundsException();
            }
        }
        if (f7716U0 && (yVar = this.f7779t0) != null) {
            boolean remove = yVar.f1859a.remove(this);
            if (!f7710O0 || remove) {
                this.f7779t0 = null;
                return;
            }
            throw new IllegalStateException("RecyclerView removal failed!");
        }
    }

    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f7770p;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((W) arrayList.get(i6)).a(canvas, this);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00df  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r17) {
        /*
            r16 = this;
            r6 = r16
            r7 = r17
            H0.Y r0 = r6.f7768n
            r8 = 0
            if (r0 != 0) goto L_0x000a
            return r8
        L_0x000a:
            boolean r0 = r6.x
            if (r0 == 0) goto L_0x000f
            return r8
        L_0x000f:
            int r0 = r17.getAction()
            r1 = 8
            if (r0 != r1) goto L_0x00f1
            int r0 = r17.getSource()
            r0 = r0 & 2
            r1 = 0
            if (r0 == 0) goto L_0x0042
            H0.Y r0 = r6.f7768n
            boolean r0 = r0.e()
            if (r0 == 0) goto L_0x0030
            r0 = 9
            float r0 = r7.getAxisValue(r0)
            float r0 = -r0
            goto L_0x0031
        L_0x0030:
            r0 = 0
        L_0x0031:
            H0.Y r2 = r6.f7768n
            boolean r2 = r2.d()
            if (r2 == 0) goto L_0x0040
            r2 = 10
            float r2 = r7.getAxisValue(r2)
            goto L_0x0068
        L_0x0040:
            r2 = 0
            goto L_0x0068
        L_0x0042:
            int r0 = r17.getSource()
            r2 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r2
            if (r0 == 0) goto L_0x0066
            r0 = 26
            float r0 = r7.getAxisValue(r0)
            H0.Y r2 = r6.f7768n
            boolean r2 = r2.e()
            if (r2 == 0) goto L_0x005b
            float r0 = -r0
            goto L_0x0040
        L_0x005b:
            H0.Y r2 = r6.f7768n
            boolean r2 = r2.d()
            if (r2 == 0) goto L_0x0066
            r2 = r0
            r0 = 0
            goto L_0x0068
        L_0x0066:
            r0 = 0
            goto L_0x0040
        L_0x0068:
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x0070
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 == 0) goto L_0x00f1
        L_0x0070:
            float r1 = r6.f7771p0
            float r2 = r2 * r1
            int r1 = (int) r2
            float r2 = r6.f7773q0
            float r0 = r0 * r2
            int r0 = (int) r0
            H0.Y r2 = r6.f7768n
            if (r2 != 0) goto L_0x0080
            goto L_0x00f1
        L_0x0080:
            boolean r3 = r6.x
            if (r3 == 0) goto L_0x0086
            goto L_0x00f1
        L_0x0086:
            int[] r9 = r6.f7735H0
            r9[r8] = r8
            r10 = 1
            r9[r10] = r8
            boolean r11 = r2.d()
            H0.Y r2 = r6.f7768n
            boolean r12 = r2.e()
            if (r12 == 0) goto L_0x009c
            r2 = r11 | 2
            goto L_0x009d
        L_0x009c:
            r2 = r11
        L_0x009d:
            float r3 = r17.getY()
            float r4 = r17.getX()
            int r3 = r6.Z(r1, r3)
            int r13 = r1 - r3
            int r1 = r6.a0(r0, r4)
            int r14 = r0 - r1
            V.k r0 = r16.getScrollingChildHelper()
            r15 = 1
            r0.g(r2, r15)
            if (r11 == 0) goto L_0x00bd
            r1 = r13
            goto L_0x00be
        L_0x00bd:
            r1 = 0
        L_0x00be:
            if (r12 == 0) goto L_0x00c2
            r2 = r14
            goto L_0x00c3
        L_0x00c2:
            r2 = 0
        L_0x00c3:
            int[] r4 = r6.f7735H0
            int[] r5 = r6.f7731F0
            r0 = r16
            r3 = r15
            boolean r0 = r0.u(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x00d6
            r0 = r9[r8]
            int r13 = r13 - r0
            r0 = r9[r10]
            int r14 = r14 - r0
        L_0x00d6:
            if (r11 == 0) goto L_0x00da
            r0 = r13
            goto L_0x00db
        L_0x00da:
            r0 = 0
        L_0x00db:
            if (r12 == 0) goto L_0x00df
            r1 = r14
            goto L_0x00e0
        L_0x00df:
            r1 = 0
        L_0x00e0:
            r6.d0(r0, r1, r7, r15)
            H0.y r0 = r6.f7779t0
            if (r0 == 0) goto L_0x00ee
            if (r13 != 0) goto L_0x00eb
            if (r14 == 0) goto L_0x00ee
        L_0x00eb:
            r0.a(r6, r13, r14)
        L_0x00ee:
            r6.k0(r15)
        L_0x00f1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z9;
        boolean z10;
        if (this.x) {
            return false;
        }
        this.f7774r = null;
        if (E(motionEvent)) {
            c0();
            setScrollState(0);
            return true;
        }
        Y y8 = this.f7768n;
        if (y8 == null) {
            return false;
        }
        boolean d9 = y8.d();
        boolean e9 = this.f7768n.e();
        if (this.f7748O == null) {
            this.f7748O = VelocityTracker.obtain();
        }
        this.f7748O.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f7786y) {
                this.f7786y = false;
            }
            this.f7746N = motionEvent.getPointerId(0);
            int x9 = (int) (motionEvent.getX() + 0.5f);
            this.f7750R = x9;
            this.f7749P = x9;
            int y9 = (int) (motionEvent.getY() + 0.5f);
            this.f7751S = y9;
            this.Q = y9;
            EdgeEffect edgeEffect = this.f7734H;
            if (edgeEffect == null || com.bumptech.glide.c.g(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                z9 = false;
            } else {
                com.bumptech.glide.c.j(this.f7734H, 0.0f, 1.0f - (motionEvent.getY() / ((float) getHeight())));
                z9 = true;
            }
            EdgeEffect edgeEffect2 = this.f7738J;
            if (!(edgeEffect2 == null || com.bumptech.glide.c.g(edgeEffect2) == 0.0f || canScrollHorizontally(1))) {
                com.bumptech.glide.c.j(this.f7738J, 0.0f, motionEvent.getY() / ((float) getHeight()));
                z9 = true;
            }
            EdgeEffect edgeEffect3 = this.f7736I;
            if (!(edgeEffect3 == null || com.bumptech.glide.c.g(edgeEffect3) == 0.0f || canScrollVertically(-1))) {
                com.bumptech.glide.c.j(this.f7736I, 0.0f, motionEvent.getX() / ((float) getWidth()));
                z9 = true;
            }
            EdgeEffect edgeEffect4 = this.f7740K;
            if (!(edgeEffect4 == null || com.bumptech.glide.c.g(edgeEffect4) == 0.0f || canScrollVertically(1))) {
                com.bumptech.glide.c.j(this.f7740K, 0.0f, 1.0f - (motionEvent.getX() / ((float) getWidth())));
                z9 = true;
            }
            if (z9 || this.f7744M == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                k0(1);
            }
            int[] iArr = this.f7733G0;
            iArr[1] = 0;
            iArr[0] = 0;
            if (e9) {
                d9 |= true;
            }
            getScrollingChildHelper().g(d9 ? 1 : 0, 0);
        } else if (actionMasked == 1) {
            this.f7748O.clear();
            k0(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f7746N);
            if (findPointerIndex < 0) {
                return false;
            }
            int x10 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y10 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.f7744M != 1) {
                int i6 = x10 - this.f7749P;
                int i9 = y10 - this.Q;
                if (!d9 || Math.abs(i6) <= this.f7752T) {
                    z10 = false;
                } else {
                    this.f7750R = x10;
                    z10 = true;
                }
                if (e9 && Math.abs(i9) > this.f7752T) {
                    this.f7751S = y10;
                    z10 = true;
                }
                if (z10) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            c0();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.f7746N = motionEvent.getPointerId(actionIndex);
            int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f7750R = x11;
            this.f7749P = x11;
            int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f7751S = y11;
            this.Q = y11;
        } else if (actionMasked == 6) {
            U(motionEvent);
        }
        if (this.f7744M == 1) {
            return true;
        }
        return false;
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        int i12 = j.f5017a;
        Trace.beginSection("RV OnLayout");
        r();
        Trace.endSection();
        this.f7780u = true;
    }

    public void onMeasure(int i6, int i9) {
        Y y8 = this.f7768n;
        if (y8 == null) {
            q(i6, i9);
            return;
        }
        boolean K9 = y8.K();
        boolean z9 = false;
        k0 k0Var = this.v0;
        if (K9) {
            int mode = View.MeasureSpec.getMode(i6);
            int mode2 = View.MeasureSpec.getMode(i9);
            this.f7768n.f1598b.q(i6, i9);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z9 = true;
            }
            this.f7741K0 = z9;
            if (!z9 && this.f7767m != null) {
                if (k0Var.f1691d == 1) {
                    s();
                }
                this.f7768n.r0(i6, i9);
                k0Var.f1696i = true;
                t();
                this.f7768n.t0(i6, i9);
                if (this.f7768n.w0()) {
                    this.f7768n.r0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    k0Var.f1696i = true;
                    t();
                    this.f7768n.t0(i6, i9);
                }
                this.f7743L0 = getMeasuredWidth();
                this.f7745M0 = getMeasuredHeight();
            }
        } else if (this.f7778t) {
            this.f7768n.f1598b.q(i6, i9);
        } else {
            if (this.f7720A) {
                i0();
                S();
                W();
                T(true);
                if (k0Var.f1697k) {
                    k0Var.f1694g = true;
                } else {
                    this.f7760e.c();
                    k0Var.f1694g = false;
                }
                this.f7720A = false;
                j0(false);
            } else if (k0Var.f1697k) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            O o5 = this.f7767m;
            if (o5 != null) {
                k0Var.f1692e = o5.a();
            } else {
                k0Var.f1692e = 0;
            }
            i0();
            this.f7768n.f1598b.q(i6, i9);
            j0(false);
            k0Var.f1694g = false;
        }
    }

    public final boolean onRequestFocusInDescendants(int i6, Rect rect) {
        if (O()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i6, rect);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h0 h0Var = (h0) parcelable;
        this.f7759d = h0Var;
        super.onRestoreInstanceState(h0Var.f7980a);
        requestLayout();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.os.Parcelable, H0.h0, b0.b] */
    public final Parcelable onSaveInstanceState() {
        ? bVar = new C0330b(super.onSaveInstanceState());
        h0 h0Var = this.f7759d;
        if (h0Var != null) {
            bVar.f1667c = h0Var.f1667c;
        } else {
            Y y8 = this.f7768n;
            if (y8 != null) {
                bVar.f1667c = y8.f0();
            } else {
                bVar.f1667c = null;
            }
        }
        return bVar;
    }

    public final void onSizeChanged(int i6, int i9, int i10, int i11) {
        super.onSizeChanged(i6, i9, i10, i11);
        if (i6 != i10 || i9 != i11) {
            this.f7740K = null;
            this.f7736I = null;
            this.f7738J = null;
            this.f7734H = null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:276:0x04b6, code lost:
        if (r2 < r4) goto L_0x0404;
     */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0339  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x0396 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x03a8  */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x04bd  */
    /* JADX WARNING: Removed duplicated region for block: B:281:0x04c9  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01e3  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x01f9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r25) {
        /*
            r24 = this;
            r6 = r24
            r7 = r25
            boolean r0 = r6.x
            r8 = 0
            if (r0 != 0) goto L_0x000d
            boolean r0 = r6.f7786y
            if (r0 == 0) goto L_0x0011
        L_0x000d:
            r0 = r6
            r2 = 0
            goto L_0x0530
        L_0x0011:
            H0.v r0 = r6.f7774r
            r9 = 1
            r1 = 2
            r2 = 0
            r3 = 3
            r4 = 0
            if (r0 != 0) goto L_0x0029
            int r0 = r25.getAction()
            if (r0 != 0) goto L_0x0023
            r0 = 0
            goto L_0x0130
        L_0x0023:
            boolean r0 = r24.E(r25)
            goto L_0x0130
        L_0x0029:
            int r5 = r0.f1822v
            if (r5 != 0) goto L_0x002f
            goto L_0x0125
        L_0x002f:
            int r5 = r25.getAction()
            if (r5 != 0) goto L_0x006f
            float r5 = r25.getX()
            float r10 = r25.getY()
            boolean r5 = r0.d(r5, r10)
            float r10 = r25.getX()
            float r11 = r25.getY()
            boolean r10 = r0.c(r10, r11)
            if (r5 != 0) goto L_0x0051
            if (r10 == 0) goto L_0x0125
        L_0x0051:
            if (r10 == 0) goto L_0x005e
            r0.f1823w = r9
            float r5 = r25.getX()
            int r5 = (int) r5
            float r5 = (float) r5
            r0.f1816p = r5
            goto L_0x006a
        L_0x005e:
            if (r5 == 0) goto L_0x006a
            r0.f1823w = r1
            float r5 = r25.getY()
            int r5 = (int) r5
            float r5 = (float) r5
            r0.f1813m = r5
        L_0x006a:
            r0.f(r1)
            goto L_0x0125
        L_0x006f:
            int r5 = r25.getAction()
            if (r5 != r9) goto L_0x0084
            int r5 = r0.f1822v
            if (r5 != r1) goto L_0x0084
            r0.f1813m = r4
            r0.f1816p = r4
            r0.f(r9)
            r0.f1823w = r8
            goto L_0x0125
        L_0x0084:
            int r5 = r25.getAction()
            if (r5 != r1) goto L_0x0125
            int r5 = r0.f1822v
            if (r5 != r1) goto L_0x0125
            r0.g()
            int r5 = r0.f1823w
            r10 = 1073741824(0x40000000, float:2.0)
            int r11 = r0.f1803b
            if (r5 != r9) goto L_0x00dd
            float r5 = r25.getX()
            int[] r14 = r0.f1824y
            r14[r8] = r11
            int r12 = r0.f1817q
            int r12 = r12 - r11
            r14[r9] = r12
            float r13 = (float) r11
            float r12 = (float) r12
            float r5 = java.lang.Math.min(r12, r5)
            float r5 = java.lang.Math.max(r13, r5)
            int r12 = r0.f1815o
            float r12 = (float) r12
            float r12 = r12 - r5
            float r12 = java.lang.Math.abs(r12)
            int r12 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r12 >= 0) goto L_0x00bd
            goto L_0x00dd
        L_0x00bd:
            float r12 = r0.f1816p
            androidx.recyclerview.widget.RecyclerView r13 = r0.f1819s
            int r15 = r13.computeHorizontalScrollRange()
            androidx.recyclerview.widget.RecyclerView r13 = r0.f1819s
            int r16 = r13.computeHorizontalScrollOffset()
            int r13 = r0.f1817q
            r17 = r13
            r13 = r5
            int r12 = H0.C0023v.e(r12, r13, r14, r15, r16, r17)
            if (r12 == 0) goto L_0x00db
            androidx.recyclerview.widget.RecyclerView r13 = r0.f1819s
            r13.scrollBy(r12, r8)
        L_0x00db:
            r0.f1816p = r5
        L_0x00dd:
            int r5 = r0.f1823w
            if (r5 != r1) goto L_0x0125
            float r5 = r25.getY()
            int[] r14 = r0.x
            r14[r8] = r11
            int r12 = r0.f1818r
            int r12 = r12 - r11
            r14[r9] = r12
            float r11 = (float) r11
            float r12 = (float) r12
            float r5 = java.lang.Math.min(r12, r5)
            float r5 = java.lang.Math.max(r11, r5)
            int r11 = r0.f1812l
            float r11 = (float) r11
            float r11 = r11 - r5
            float r11 = java.lang.Math.abs(r11)
            int r10 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r10 >= 0) goto L_0x0105
            goto L_0x0125
        L_0x0105:
            float r12 = r0.f1813m
            androidx.recyclerview.widget.RecyclerView r10 = r0.f1819s
            int r15 = r10.computeVerticalScrollRange()
            androidx.recyclerview.widget.RecyclerView r10 = r0.f1819s
            int r16 = r10.computeVerticalScrollOffset()
            int r10 = r0.f1818r
            r13 = r5
            r17 = r10
            int r10 = H0.C0023v.e(r12, r13, r14, r15, r16, r17)
            if (r10 == 0) goto L_0x0123
            androidx.recyclerview.widget.RecyclerView r11 = r0.f1819s
            r11.scrollBy(r8, r10)
        L_0x0123:
            r0.f1813m = r5
        L_0x0125:
            int r0 = r25.getAction()
            if (r0 == r3) goto L_0x012d
            if (r0 != r9) goto L_0x012f
        L_0x012d:
            r6.f7774r = r2
        L_0x012f:
            r0 = 1
        L_0x0130:
            if (r0 == 0) goto L_0x0139
            r24.c0()
            r6.setScrollState(r8)
            return r9
        L_0x0139:
            H0.Y r0 = r6.f7768n
            if (r0 != 0) goto L_0x013e
            return r8
        L_0x013e:
            boolean r10 = r0.d()
            H0.Y r0 = r6.f7768n
            boolean r11 = r0.e()
            android.view.VelocityTracker r0 = r6.f7748O
            if (r0 != 0) goto L_0x0152
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.f7748O = r0
        L_0x0152:
            int r0 = r25.getActionMasked()
            int r5 = r25.getActionIndex()
            int[] r12 = r6.f7733G0
            if (r0 != 0) goto L_0x0162
            r12[r9] = r8
            r12[r8] = r8
        L_0x0162:
            android.view.MotionEvent r13 = android.view.MotionEvent.obtain(r25)
            r14 = r12[r8]
            float r14 = (float) r14
            r15 = r12[r9]
            float r15 = (float) r15
            r13.offsetLocation(r14, r15)
            r14 = 1056964608(0x3f000000, float:0.5)
            if (r0 == 0) goto L_0x04fa
            if (r0 == r9) goto L_0x028a
            if (r0 == r1) goto L_0x01aa
            if (r0 == r3) goto L_0x01a3
            r1 = 5
            if (r0 == r1) goto L_0x0188
            r1 = 6
            if (r0 == r1) goto L_0x0184
        L_0x017f:
            r0 = r6
            r21 = r13
            goto L_0x0524
        L_0x0184:
            r24.U(r25)
            goto L_0x017f
        L_0x0188:
            int r0 = r7.getPointerId(r5)
            r6.f7746N = r0
            float r0 = r7.getX(r5)
            float r0 = r0 + r14
            int r0 = (int) r0
            r6.f7750R = r0
            r6.f7749P = r0
            float r0 = r7.getY(r5)
            float r0 = r0 + r14
            int r0 = (int) r0
            r6.f7751S = r0
            r6.Q = r0
            goto L_0x017f
        L_0x01a3:
            r24.c0()
            r6.setScrollState(r8)
            goto L_0x017f
        L_0x01aa:
            int r0 = r6.f7746N
            int r0 = r7.findPointerIndex(r0)
            if (r0 >= 0) goto L_0x01b3
            return r8
        L_0x01b3:
            float r1 = r7.getX(r0)
            float r1 = r1 + r14
            int r15 = (int) r1
            float r0 = r7.getY(r0)
            float r0 = r0 + r14
            int r14 = (int) r0
            int r0 = r6.f7750R
            int r0 = r0 - r15
            int r1 = r6.f7751S
            int r1 = r1 - r14
            int r2 = r6.f7744M
            if (r2 == r9) goto L_0x01fc
            if (r10 == 0) goto L_0x01e0
            if (r0 <= 0) goto L_0x01d5
            int r2 = r6.f7752T
            int r0 = r0 - r2
            int r0 = java.lang.Math.max(r8, r0)
            goto L_0x01dc
        L_0x01d5:
            int r2 = r6.f7752T
            int r0 = r0 + r2
            int r0 = java.lang.Math.min(r8, r0)
        L_0x01dc:
            if (r0 == 0) goto L_0x01e0
            r2 = 1
            goto L_0x01e1
        L_0x01e0:
            r2 = 0
        L_0x01e1:
            if (r11 == 0) goto L_0x01f7
            if (r1 <= 0) goto L_0x01ed
            int r3 = r6.f7752T
            int r1 = r1 - r3
            int r1 = java.lang.Math.max(r8, r1)
            goto L_0x01f4
        L_0x01ed:
            int r3 = r6.f7752T
            int r1 = r1 + r3
            int r1 = java.lang.Math.min(r8, r1)
        L_0x01f4:
            if (r1 == 0) goto L_0x01f7
            r2 = 1
        L_0x01f7:
            if (r2 == 0) goto L_0x01fc
            r6.setScrollState(r9)
        L_0x01fc:
            int r2 = r6.f7744M
            if (r2 != r9) goto L_0x017f
            int[] r5 = r6.f7735H0
            r5[r8] = r8
            r5[r9] = r8
            float r2 = r25.getY()
            int r2 = r6.Z(r0, r2)
            int r16 = r0 - r2
            float r0 = r25.getX()
            int r0 = r6.a0(r1, r0)
            int r17 = r1 - r0
            if (r10 == 0) goto L_0x021f
            r1 = r16
            goto L_0x0220
        L_0x021f:
            r1 = 0
        L_0x0220:
            if (r11 == 0) goto L_0x0225
            r2 = r17
            goto L_0x0226
        L_0x0225:
            r2 = 0
        L_0x0226:
            r3 = 0
            int[] r4 = r6.f7735H0
            int[] r0 = r6.f7731F0
            r18 = r0
            r0 = r24
            r19 = r5
            r5 = r18
            boolean r0 = r0.u(r1, r2, r3, r4, r5)
            int[] r1 = r6.f7731F0
            if (r0 == 0) goto L_0x0258
            r0 = r19[r8]
            int r16 = r16 - r0
            r0 = r19[r9]
            int r17 = r17 - r0
            r0 = r12[r8]
            r2 = r1[r8]
            int r0 = r0 + r2
            r12[r8] = r0
            r0 = r12[r9]
            r2 = r1[r9]
            int r0 = r0 + r2
            r12[r9] = r0
            android.view.ViewParent r0 = r24.getParent()
            r0.requestDisallowInterceptTouchEvent(r9)
        L_0x0258:
            r0 = r16
            r2 = r17
            r3 = r1[r8]
            int r15 = r15 - r3
            r6.f7750R = r15
            r1 = r1[r9]
            int r14 = r14 - r1
            r6.f7751S = r14
            if (r10 == 0) goto L_0x026a
            r1 = r0
            goto L_0x026b
        L_0x026a:
            r1 = 0
        L_0x026b:
            if (r11 == 0) goto L_0x026f
            r3 = r2
            goto L_0x0270
        L_0x026f:
            r3 = 0
        L_0x0270:
            boolean r1 = r6.d0(r1, r3, r7, r8)
            if (r1 == 0) goto L_0x027d
            android.view.ViewParent r1 = r24.getParent()
            r1.requestDisallowInterceptTouchEvent(r9)
        L_0x027d:
            H0.y r1 = r6.f7779t0
            if (r1 == 0) goto L_0x017f
            if (r0 != 0) goto L_0x0285
            if (r2 == 0) goto L_0x017f
        L_0x0285:
            r1.a(r6, r0, r2)
            goto L_0x017f
        L_0x028a:
            android.view.VelocityTracker r0 = r6.f7748O
            r0.addMovement(r13)
            android.view.VelocityTracker r0 = r6.f7748O
            int r1 = r6.f7755W
            float r3 = (float) r1
            r5 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r5, r3)
            if (r10 == 0) goto L_0x02a5
            android.view.VelocityTracker r0 = r6.f7748O
            int r3 = r6.f7746N
            float r0 = r0.getXVelocity(r3)
            float r0 = -r0
            goto L_0x02a6
        L_0x02a5:
            r0 = 0
        L_0x02a6:
            if (r11 == 0) goto L_0x02b2
            android.view.VelocityTracker r3 = r6.f7748O
            int r5 = r6.f7746N
            float r3 = r3.getYVelocity(r5)
            float r3 = -r3
            goto L_0x02b3
        L_0x02b2:
            r3 = 0
        L_0x02b3:
            int r5 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r5 != 0) goto L_0x02c2
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r5 == 0) goto L_0x02bc
            goto L_0x02c2
        L_0x02bc:
            r0 = r6
            r21 = r13
            r1 = 0
            goto L_0x04f1
        L_0x02c2:
            int r0 = (int) r0
            int r3 = (int) r3
            H0.Y r5 = r6.f7768n
            if (r5 != 0) goto L_0x02cc
        L_0x02c8:
            r21 = r13
            goto L_0x04ee
        L_0x02cc:
            boolean r7 = r6.x
            if (r7 == 0) goto L_0x02d1
            goto L_0x02c8
        L_0x02d1:
            boolean r5 = r5.d()
            H0.Y r7 = r6.f7768n
            boolean r7 = r7.e()
            int r10 = r6.f7754V
            if (r5 == 0) goto L_0x02e5
            int r11 = java.lang.Math.abs(r0)
            if (r11 >= r10) goto L_0x02e6
        L_0x02e5:
            r0 = 0
        L_0x02e6:
            if (r7 == 0) goto L_0x02ee
            int r11 = java.lang.Math.abs(r3)
            if (r11 >= r10) goto L_0x02ef
        L_0x02ee:
            r3 = 0
        L_0x02ef:
            if (r0 != 0) goto L_0x02f4
            if (r3 != 0) goto L_0x02f4
            goto L_0x02c8
        L_0x02f4:
            if (r0 == 0) goto L_0x0336
            android.widget.EdgeEffect r10 = r6.f7734H
            if (r10 == 0) goto L_0x0318
            float r10 = com.bumptech.glide.c.g(r10)
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L_0x0318
            android.widget.EdgeEffect r10 = r6.f7734H
            int r11 = -r0
            int r12 = r24.getWidth()
            boolean r10 = r6.g0(r10, r11, r12)
            if (r10 == 0) goto L_0x0315
            android.widget.EdgeEffect r0 = r6.f7734H
            r0.onAbsorb(r11)
        L_0x0314:
            r0 = 0
        L_0x0315:
            r10 = r0
            r0 = 0
            goto L_0x0337
        L_0x0318:
            android.widget.EdgeEffect r10 = r6.f7738J
            if (r10 == 0) goto L_0x0336
            float r10 = com.bumptech.glide.c.g(r10)
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L_0x0336
            android.widget.EdgeEffect r10 = r6.f7738J
            int r11 = r24.getWidth()
            boolean r10 = r6.g0(r10, r0, r11)
            if (r10 == 0) goto L_0x0315
            android.widget.EdgeEffect r10 = r6.f7738J
            r10.onAbsorb(r0)
            goto L_0x0314
        L_0x0336:
            r10 = 0
        L_0x0337:
            if (r3 == 0) goto L_0x0378
            android.widget.EdgeEffect r11 = r6.f7736I
            if (r11 == 0) goto L_0x035a
            float r11 = com.bumptech.glide.c.g(r11)
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L_0x035a
            android.widget.EdgeEffect r11 = r6.f7736I
            int r12 = -r3
            int r14 = r24.getHeight()
            boolean r11 = r6.g0(r11, r12, r14)
            if (r11 == 0) goto L_0x0358
            android.widget.EdgeEffect r3 = r6.f7736I
            r3.onAbsorb(r12)
        L_0x0357:
            r3 = 0
        L_0x0358:
            r11 = 0
            goto L_0x037a
        L_0x035a:
            android.widget.EdgeEffect r11 = r6.f7740K
            if (r11 == 0) goto L_0x0378
            float r11 = com.bumptech.glide.c.g(r11)
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L_0x0378
            android.widget.EdgeEffect r11 = r6.f7740K
            int r12 = r24.getHeight()
            boolean r11 = r6.g0(r11, r3, r12)
            if (r11 == 0) goto L_0x0358
            android.widget.EdgeEffect r11 = r6.f7740K
            r11.onAbsorb(r3)
            goto L_0x0357
        L_0x0378:
            r11 = r3
            r3 = 0
        L_0x037a:
            H0.n0 r12 = r6.f7777s0
            if (r10 != 0) goto L_0x0380
            if (r3 == 0) goto L_0x0394
        L_0x0380:
            int r14 = -r1
            int r10 = java.lang.Math.min(r10, r1)
            int r10 = java.lang.Math.max(r14, r10)
            int r3 = java.lang.Math.min(r3, r1)
            int r3 = java.lang.Math.max(r14, r3)
            r12.a(r10, r3)
        L_0x0394:
            if (r0 != 0) goto L_0x03a0
            if (r11 != 0) goto L_0x03a0
            if (r10 != 0) goto L_0x039c
            if (r3 == 0) goto L_0x02c8
        L_0x039c:
            r21 = r13
            goto L_0x04eb
        L_0x03a0:
            float r3 = (float) r0
            float r10 = (float) r11
            boolean r14 = r6.dispatchNestedPreFling(r3, r10)
            if (r14 != 0) goto L_0x02c8
            if (r5 != 0) goto L_0x03af
            if (r7 == 0) goto L_0x03ad
            goto L_0x03af
        L_0x03ad:
            r14 = 0
            goto L_0x03b0
        L_0x03af:
            r14 = 1
        L_0x03b0:
            r6.dispatchNestedFling(r3, r10, r14)
            H0.a0 r3 = r6.f7753U
            if (r3 == 0) goto L_0x04c3
            H0.L r3 = (H0.L) r3
            androidx.recyclerview.widget.RecyclerView r10 = r3.f1575a
            H0.Y r10 = r10.getLayoutManager()
            if (r10 != 0) goto L_0x03c3
            goto L_0x04c3
        L_0x03c3:
            androidx.recyclerview.widget.RecyclerView r15 = r3.f1575a
            H0.O r15 = r15.getAdapter()
            if (r15 != 0) goto L_0x03cd
            goto L_0x04c3
        L_0x03cd:
            androidx.recyclerview.widget.RecyclerView r15 = r3.f1575a
            int r15 = r15.getMinFlingVelocity()
            int r2 = java.lang.Math.abs(r11)
            if (r2 > r15) goto L_0x03df
            int r2 = java.lang.Math.abs(r0)
            if (r2 <= r15) goto L_0x04c3
        L_0x03df:
            boolean r2 = r10 instanceof H0.j0
            if (r2 != 0) goto L_0x03e5
            goto L_0x04c3
        L_0x03e5:
            if (r2 != 0) goto L_0x03e9
            r15 = 0
            goto L_0x03f5
        L_0x03e9:
            H0.K r15 = new H0.K
            androidx.recyclerview.widget.RecyclerView r8 = r3.f1575a
            android.content.Context r8 = r8.getContext()
            r4 = 0
            r15.<init>(r3, r8, r4)
        L_0x03f5:
            if (r15 != 0) goto L_0x03f9
            goto L_0x04c3
        L_0x03f9:
            int r4 = r10.B()
            if (r4 != 0) goto L_0x0407
        L_0x03ff:
            r23 = r12
            r21 = r13
        L_0x0403:
            r2 = -1
        L_0x0404:
            r3 = -1
            goto L_0x04ba
        L_0x0407:
            boolean r19 = r10.e()
            if (r19 == 0) goto L_0x0412
            H0.J r3 = r3.f(r10)
            goto L_0x041e
        L_0x0412:
            boolean r19 = r10.d()
            if (r19 == 0) goto L_0x041d
            H0.J r3 = r3.e(r10)
            goto L_0x041e
        L_0x041d:
            r3 = 0
        L_0x041e:
            if (r3 != 0) goto L_0x0421
            goto L_0x03ff
        L_0x0421:
            int r8 = r10.v()
            r19 = -2147483648(0xffffffff80000000, float:-0.0)
            r20 = 2147483647(0x7fffffff, float:NaN)
            r21 = r13
            r6 = 2147483647(0x7fffffff, float:NaN)
            r9 = 0
            r13 = -2147483648(0xffffffff80000000, float:-0.0)
            r16 = 0
            r19 = 0
        L_0x0436:
            if (r9 >= r8) goto L_0x045e
            r22 = r8
            android.view.View r8 = r10.u(r9)
            if (r8 != 0) goto L_0x0443
            r23 = r12
            goto L_0x0457
        L_0x0443:
            r23 = r12
            int r12 = H0.L.c(r8, r3)
            if (r12 > 0) goto L_0x0450
            if (r12 <= r13) goto L_0x0450
            r19 = r8
            r13 = r12
        L_0x0450:
            if (r12 < 0) goto L_0x0457
            if (r12 >= r6) goto L_0x0457
            r16 = r8
            r6 = r12
        L_0x0457:
            int r9 = r9 + 1
            r8 = r22
            r12 = r23
            goto L_0x0436
        L_0x045e:
            r23 = r12
            boolean r3 = r10.d()
            if (r3 == 0) goto L_0x046c
            if (r0 <= 0) goto L_0x046a
        L_0x0468:
            r3 = 1
            goto L_0x046f
        L_0x046a:
            r3 = 0
            goto L_0x046f
        L_0x046c:
            if (r11 <= 0) goto L_0x046a
            goto L_0x0468
        L_0x046f:
            if (r3 == 0) goto L_0x0478
            if (r16 == 0) goto L_0x0478
            int r2 = H0.Y.G(r16)
            goto L_0x0404
        L_0x0478:
            if (r3 != 0) goto L_0x0481
            if (r19 == 0) goto L_0x0481
            int r2 = H0.Y.G(r19)
            goto L_0x0404
        L_0x0481:
            if (r3 == 0) goto L_0x0485
            r16 = r19
        L_0x0485:
            if (r16 != 0) goto L_0x0489
            goto L_0x0403
        L_0x0489:
            int r6 = H0.Y.G(r16)
            int r8 = r10.B()
            if (r2 == 0) goto L_0x04ad
            r2 = r10
            H0.j0 r2 = (H0.j0) r2
            r9 = 1
            int r8 = r8 - r9
            android.graphics.PointF r2 = r2.a(r8)
            if (r2 == 0) goto L_0x04ad
            float r8 = r2.x
            r9 = 0
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 < 0) goto L_0x04ab
            float r2 = r2.y
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 >= 0) goto L_0x04ad
        L_0x04ab:
            r2 = 1
            goto L_0x04ae
        L_0x04ad:
            r2 = 0
        L_0x04ae:
            if (r2 != r3) goto L_0x04b2
            r2 = -1
            goto L_0x04b3
        L_0x04b2:
            r2 = 1
        L_0x04b3:
            int r2 = r2 + r6
            if (r2 < 0) goto L_0x0403
            if (r2 < r4) goto L_0x0404
            goto L_0x0403
        L_0x04ba:
            if (r2 != r3) goto L_0x04bd
            goto L_0x04c7
        L_0x04bd:
            r15.f1553a = r2
            r10.z0(r15)
            goto L_0x04eb
        L_0x04c3:
            r23 = r12
            r21 = r13
        L_0x04c7:
            if (r14 == 0) goto L_0x04ee
            if (r7 == 0) goto L_0x04cd
            r5 = r5 | 2
        L_0x04cd:
            V.k r2 = r24.getScrollingChildHelper()
            r3 = 1
            r2.g(r5, r3)
            int r2 = -r1
            int r0 = java.lang.Math.min(r0, r1)
            int r0 = java.lang.Math.max(r2, r0)
            int r1 = java.lang.Math.min(r11, r1)
            int r1 = java.lang.Math.max(r2, r1)
            r2 = r23
            r2.a(r0, r1)
        L_0x04eb:
            r0 = r24
            goto L_0x04f4
        L_0x04ee:
            r1 = 0
            r0 = r24
        L_0x04f1:
            r0.setScrollState(r1)
        L_0x04f4:
            r24.c0()
            r2 = r21
            goto L_0x052b
        L_0x04fa:
            r0 = r6
            r21 = r13
            r1 = 0
            int r2 = r7.getPointerId(r1)
            r0.f7746N = r2
            float r1 = r25.getX()
            float r1 = r1 + r14
            int r1 = (int) r1
            r0.f7750R = r1
            r0.f7749P = r1
            float r1 = r25.getY()
            float r1 = r1 + r14
            int r1 = (int) r1
            r0.f7751S = r1
            r0.Q = r1
            if (r11 == 0) goto L_0x051c
            r10 = r10 | 2
        L_0x051c:
            V.k r1 = r24.getScrollingChildHelper()
            r2 = 0
            r1.g(r10, r2)
        L_0x0524:
            android.view.VelocityTracker r1 = r0.f7748O
            r2 = r21
            r1.addMovement(r2)
        L_0x052b:
            r2.recycle()
            r1 = 1
            return r1
        L_0x0530:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        C.c cVar = this.f7761f;
        C0004b bVar = this.f7760e;
        if (!this.f7780u || this.f7724C) {
            int i6 = j.f5017a;
            Trace.beginSection("RV FullInvalidate");
            r();
            Trace.endSection();
        } else if (bVar.h()) {
            int i9 = bVar.f1619a;
            if ((i9 & 4) != 0 && (i9 & 11) == 0) {
                int i10 = j.f5017a;
                Trace.beginSection("RV PartialInvalidate");
                i0();
                S();
                bVar.k();
                if (!this.f7783w) {
                    int q5 = cVar.q();
                    int i11 = 0;
                    while (true) {
                        if (i11 < q5) {
                            o0 L9 = L(cVar.p(i11));
                            if (L9 != null && !L9.p() && L9.l()) {
                                r();
                                break;
                            }
                            i11++;
                        } else {
                            bVar.b();
                            break;
                        }
                    }
                }
                j0(true);
                T(true);
                Trace.endSection();
            } else if (bVar.h()) {
                int i12 = j.f5017a;
                Trace.beginSection("RV FullInvalidate");
                r();
                Trace.endSection();
            }
        }
    }

    public final void q(int i6, int i9) {
        setMeasuredDimension(Y.g(i6, getPaddingRight() + getPaddingLeft(), ViewCompat.u(this)), Y.g(i9, getPaddingBottom() + getPaddingTop(), ViewCompat.t(this)));
    }

    /* JADX WARNING: type inference failed for: r12v13, types: [java.lang.Object, H0.U] */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0313, code lost:
        if (((java.util.ArrayList) r0.f7761f.f463b).contains(getFocusedChild()) == false) goto L_0x03d4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x03bd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r() {
        /*
            r18 = this;
            r0 = r18
            H0.O r1 = r0.f7767m
            if (r1 != 0) goto L_0x0007
            return
        L_0x0007:
            H0.Y r1 = r0.f7768n
            if (r1 != 0) goto L_0x000c
            return
        L_0x000c:
            H0.k0 r1 = r0.v0
            r2 = 0
            r1.f1696i = r2
            boolean r3 = r0.f7741K0
            r4 = 1
            if (r3 == 0) goto L_0x0028
            int r3 = r0.f7743L0
            int r5 = r18.getWidth()
            if (r3 != r5) goto L_0x0026
            int r3 = r0.f7745M0
            int r5 = r18.getHeight()
            if (r3 == r5) goto L_0x0028
        L_0x0026:
            r3 = 1
            goto L_0x0029
        L_0x0028:
            r3 = 0
        L_0x0029:
            r0.f7743L0 = r2
            r0.f7745M0 = r2
            r0.f7741K0 = r2
            int r5 = r1.f1691d
            if (r5 != r4) goto L_0x003f
            r18.s()
            H0.Y r3 = r0.f7768n
            r3.q0(r0)
            r18.t()
            goto L_0x007b
        L_0x003f:
            H0.b r5 = r0.f7760e
            java.lang.Object r6 = r5.f1622d
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L_0x0056
            java.lang.Object r5 = r5.f1621c
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x0056
            goto L_0x0073
        L_0x0056:
            if (r3 != 0) goto L_0x0073
            H0.Y r3 = r0.f7768n
            int r3 = r3.f1609n
            int r5 = r18.getWidth()
            if (r3 != r5) goto L_0x0073
            H0.Y r3 = r0.f7768n
            int r3 = r3.f1610o
            int r5 = r18.getHeight()
            if (r3 == r5) goto L_0x006d
            goto L_0x0073
        L_0x006d:
            H0.Y r3 = r0.f7768n
            r3.q0(r0)
            goto L_0x007b
        L_0x0073:
            H0.Y r3 = r0.f7768n
            r3.q0(r0)
            r18.t()
        L_0x007b:
            r3 = 4
            r1.a(r3)
            r18.i0()
            r18.S()
            r1.f1691d = r4
            boolean r5 = r1.j
            H0.e0 r7 = r0.f7758c
            io.sentry.internal.debugmeta.c r8 = r0.f7762g
            if (r5 == 0) goto L_0x0276
            C.c r5 = r0.f7761f
            int r5 = r5.q()
            int r5 = r5 - r4
        L_0x0096:
            if (r5 < 0) goto L_0x01a1
            C.c r9 = r0.f7761f
            android.view.View r9 = r9.p(r5)
            H0.o0 r9 = L(r9)
            boolean r10 = r9.p()
            if (r10 == 0) goto L_0x00aa
            goto L_0x019d
        L_0x00aa:
            long r10 = r0.J(r9)
            H0.V r12 = r0.f7742L
            r12.getClass()
            H0.U r12 = new H0.U
            r12.<init>()
            r12.a(r9)
            java.lang.Object r13 = r8.f18996c
            u.g r13 = (u.g) r13
            java.lang.Object r13 = r13.d(r10)
            H0.o0 r13 = (H0.o0) r13
            if (r13 == 0) goto L_0x019a
            boolean r14 = r13.p()
            if (r14 != 0) goto L_0x019a
            java.lang.Object r14 = r8.f18995b
            u.i r14 = (u.i) r14
            java.lang.Object r15 = r14.get(r13)
            H0.z0 r15 = (H0.z0) r15
            if (r15 == 0) goto L_0x00e0
            int r15 = r15.f1866a
            r15 = r15 & r4
            if (r15 == 0) goto L_0x00e0
            r15 = 1
            goto L_0x00e1
        L_0x00e0:
            r15 = 0
        L_0x00e1:
            java.lang.Object r14 = r14.get(r9)
            H0.z0 r14 = (H0.z0) r14
            if (r14 == 0) goto L_0x00f0
            int r14 = r14.f1866a
            r14 = r14 & r4
            if (r14 == 0) goto L_0x00f0
            r14 = 1
            goto L_0x00f1
        L_0x00f0:
            r14 = 0
        L_0x00f1:
            if (r15 == 0) goto L_0x00fa
            if (r13 != r9) goto L_0x00fa
            r8.f(r9, r12)
            goto L_0x019d
        L_0x00fa:
            H0.U r6 = r8.E(r13, r3)
            r8.f(r9, r12)
            r12 = 8
            H0.U r12 = r8.E(r9, r12)
            if (r6 != 0) goto L_0x0172
            C.c r6 = r0.f7761f
            int r6 = r6.q()
            r12 = 0
        L_0x0110:
            if (r12 >= r6) goto L_0x0168
            C.c r14 = r0.f7761f
            android.view.View r14 = r14.p(r12)
            H0.o0 r14 = L(r14)
            if (r14 != r9) goto L_0x011f
            goto L_0x0165
        L_0x011f:
            long r16 = r0.J(r14)
            int r15 = (r16 > r10 ? 1 : (r16 == r10 ? 0 : -1))
            if (r15 != 0) goto L_0x0165
            H0.O r1 = r0.f7767m
            java.lang.String r2 = " \n View Holder 2:"
            if (r1 == 0) goto L_0x014b
            boolean r1 = r1.f1583b
            if (r1 == 0) goto L_0x014b
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:"
            r3.<init>(r4)
            r3.append(r14)
            r3.append(r2)
            r3.append(r9)
            java.lang.String r2 = A1.c.i(r0, r3)
            r1.<init>(r2)
            throw r1
        L_0x014b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:"
            r3.<init>(r4)
            r3.append(r14)
            r3.append(r2)
            r3.append(r9)
            java.lang.String r2 = A1.c.i(r0, r3)
            r1.<init>(r2)
            throw r1
        L_0x0165:
            int r12 = r12 + 1
            goto L_0x0110
        L_0x0168:
            java.util.Objects.toString(r13)
            java.util.Objects.toString(r9)
            r18.B()
            goto L_0x019d
        L_0x0172:
            r13.o(r2)
            if (r15 == 0) goto L_0x017a
            r0.h(r13)
        L_0x017a:
            if (r13 == r9) goto L_0x018e
            if (r14 == 0) goto L_0x0181
            r0.h(r9)
        L_0x0181:
            r13.f1744h = r9
            r0.h(r13)
            r7.l(r13)
            r9.o(r2)
            r9.f1745i = r13
        L_0x018e:
            H0.V r10 = r0.f7742L
            boolean r6 = r10.a(r13, r9, r6, r12)
            if (r6 == 0) goto L_0x019d
            r18.V()
            goto L_0x019d
        L_0x019a:
            r8.f(r9, r12)
        L_0x019d:
            int r5 = r5 + -1
            goto L_0x0096
        L_0x01a1:
            java.lang.Object r3 = r8.f18995b
            u.i r3 = (u.i) r3
            int r5 = r3.f23408c
            int r5 = r5 - r4
        L_0x01a8:
            if (r5 < 0) goto L_0x0276
            java.lang.Object r6 = r3.f(r5)
            r10 = r6
            H0.o0 r10 = (H0.o0) r10
            java.lang.Object r6 = r3.h(r5)
            H0.z0 r6 = (H0.z0) r6
            int r9 = r6.f1866a
            r11 = r9 & 3
            r12 = 3
            K4.c r13 = r0.f7747N0
            if (r11 != r12) goto L_0x01d0
            java.lang.Object r9 = r13.f3545b
            androidx.recyclerview.widget.RecyclerView r9 = (androidx.recyclerview.widget.RecyclerView) r9
            H0.Y r11 = r9.f7768n
            android.view.View r10 = r10.f1737a
            H0.e0 r9 = r9.f7758c
            r11.j0(r10, r9)
        L_0x01cd:
            r4 = 0
            goto L_0x0265
        L_0x01d0:
            r11 = r9 & 1
            if (r11 == 0) goto L_0x01ec
            H0.U r9 = r6.f1867b
            if (r9 != 0) goto L_0x01e6
            java.lang.Object r9 = r13.f3545b
            androidx.recyclerview.widget.RecyclerView r9 = (androidx.recyclerview.widget.RecyclerView) r9
            H0.Y r11 = r9.f7768n
            android.view.View r10 = r10.f1737a
            H0.e0 r9 = r9.f7758c
            r11.j0(r10, r9)
            goto L_0x01cd
        L_0x01e6:
            H0.U r11 = r6.f1868c
            r13.M(r10, r9, r11)
            goto L_0x01cd
        L_0x01ec:
            r11 = r9 & 14
            r12 = 14
            if (r11 != r12) goto L_0x01fa
            H0.U r9 = r6.f1867b
            H0.U r11 = r6.f1868c
            r13.L(r10, r9, r11)
            goto L_0x01cd
        L_0x01fa:
            r11 = r9 & 12
            r12 = 12
            if (r11 != r12) goto L_0x024c
            H0.U r9 = r6.f1867b
            H0.U r11 = r6.f1868c
            r13.getClass()
            r10.o(r2)
            java.lang.Object r12 = r13.f3545b
            r15 = r12
            androidx.recyclerview.widget.RecyclerView r15 = (androidx.recyclerview.widget.RecyclerView) r15
            boolean r12 = r15.f7724C
            if (r12 == 0) goto L_0x021f
            H0.V r12 = r15.f7742L
            boolean r9 = r12.a(r10, r10, r9, r11)
            if (r9 == 0) goto L_0x024a
            r15.V()
            goto L_0x024a
        L_0x021f:
            H0.V r12 = r15.f7742L
            H0.o r12 = (H0.C0017o) r12
            r12.getClass()
            int r13 = r9.f1585a
            int r14 = r11.f1585a
            if (r13 != r14) goto L_0x0238
            int r4 = r9.f1586b
            int r2 = r11.f1586b
            if (r4 == r2) goto L_0x0233
            goto L_0x0238
        L_0x0233:
            r12.c(r10)
            r2 = 0
            goto L_0x0245
        L_0x0238:
            int r2 = r9.f1586b
            int r4 = r11.f1586b
            r9 = r12
            r11 = r13
            r12 = r2
            r13 = r14
            r14 = r4
            boolean r2 = r9.g(r10, r11, r12, r13, r14)
        L_0x0245:
            if (r2 == 0) goto L_0x024a
            r15.V()
        L_0x024a:
            r2 = 0
            goto L_0x01cd
        L_0x024c:
            r2 = r9 & 4
            if (r2 == 0) goto L_0x0258
            H0.U r2 = r6.f1867b
            r4 = 0
            r13.M(r10, r2, r4)
        L_0x0256:
            r2 = 0
            goto L_0x0265
        L_0x0258:
            r4 = 0
            r2 = r9 & 8
            if (r2 == 0) goto L_0x0256
            H0.U r2 = r6.f1867b
            H0.U r9 = r6.f1868c
            r13.L(r10, r2, r9)
            goto L_0x0256
        L_0x0265:
            r6.f1866a = r2
            r6.f1867b = r4
            r6.f1868c = r4
            U.c r2 = H0.z0.f1865d
            r2.c(r6)
            int r5 = r5 + -1
            r2 = 0
            r4 = 1
            goto L_0x01a8
        L_0x0276:
            r4 = 0
            H0.Y r2 = r0.f7768n
            r2.i0(r7)
            int r2 = r1.f1692e
            r1.f1689b = r2
            r2 = 0
            r0.f7724C = r2
            r0.f7726D = r2
            r1.j = r2
            r1.f1697k = r2
            H0.Y r3 = r0.f7768n
            r3.f1602f = r2
            java.util.ArrayList r3 = r7.f1643b
            if (r3 == 0) goto L_0x0294
            r3.clear()
        L_0x0294:
            H0.Y r3 = r0.f7768n
            boolean r5 = r3.f1606k
            if (r5 == 0) goto L_0x02a1
            r3.j = r2
            r3.f1606k = r2
            r7.m()
        L_0x02a1:
            H0.Y r3 = r0.f7768n
            r3.d0(r1)
            r3 = 1
            r0.T(r3)
            r0.j0(r2)
            java.lang.Object r3 = r8.f18995b
            u.i r3 = (u.i) r3
            r3.clear()
            java.lang.Object r3 = r8.f18996c
            u.g r3 = (u.g) r3
            r3.b()
            int[] r3 = r0.f7727D0
            r5 = r3[r2]
            r6 = 1
            r7 = r3[r6]
            r0.F(r3)
            r8 = r3[r2]
            if (r8 != r5) goto L_0x02d0
            r3 = r3[r6]
            if (r3 == r7) goto L_0x02ce
            goto L_0x02d0
        L_0x02ce:
            r3 = 0
            goto L_0x02d1
        L_0x02d0:
            r3 = 1
        L_0x02d1:
            if (r3 == 0) goto L_0x02d6
            r0.w(r2, r2)
        L_0x02d6:
            boolean r3 = r0.f7775r0
            r5 = -1
            r7 = -1
            if (r3 == 0) goto L_0x03d4
            H0.O r3 = r0.f7767m
            if (r3 == 0) goto L_0x03d4
            boolean r3 = r18.hasFocus()
            if (r3 == 0) goto L_0x03d4
            int r3 = r18.getDescendantFocusability()
            r8 = 393216(0x60000, float:5.51013E-40)
            if (r3 == r8) goto L_0x03d4
            int r3 = r18.getDescendantFocusability()
            r8 = 131072(0x20000, float:1.83671E-40)
            if (r3 != r8) goto L_0x02ff
            boolean r3 = r18.isFocused()
            if (r3 == 0) goto L_0x02ff
            goto L_0x03d4
        L_0x02ff:
            boolean r3 = r18.isFocused()
            if (r3 != 0) goto L_0x0317
            android.view.View r3 = r18.getFocusedChild()
            C.c r8 = r0.f7761f
            java.lang.Object r8 = r8.f463b
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            boolean r3 = r8.contains(r3)
            if (r3 != 0) goto L_0x0317
            goto L_0x03d4
        L_0x0317:
            long r8 = r1.f1699m
            int r3 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x035d
            H0.O r3 = r0.f7767m
            boolean r3 = r3.f1583b
            if (r3 == 0) goto L_0x035d
            if (r3 != 0) goto L_0x0326
            goto L_0x035d
        L_0x0326:
            C.c r3 = r0.f7761f
            int r3 = r3.v()
            r11 = r4
            r10 = 0
        L_0x032e:
            if (r10 >= r3) goto L_0x035e
            C.c r12 = r0.f7761f
            android.view.View r12 = r12.t(r10)
            H0.o0 r12 = L(r12)
            if (r12 == 0) goto L_0x035a
            boolean r13 = r12.i()
            if (r13 != 0) goto L_0x035a
            long r13 = r12.f1741e
            int r15 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r15 != 0) goto L_0x035a
            C.c r11 = r0.f7761f
            java.lang.Object r11 = r11.f463b
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            android.view.View r13 = r12.f1737a
            boolean r11 = r11.contains(r13)
            if (r11 == 0) goto L_0x0358
            r11 = r12
            goto L_0x035a
        L_0x0358:
            r11 = r12
            goto L_0x035e
        L_0x035a:
            int r10 = r10 + 1
            goto L_0x032e
        L_0x035d:
            r11 = r4
        L_0x035e:
            if (r11 == 0) goto L_0x0377
            C.c r3 = r0.f7761f
            java.lang.Object r3 = r3.f463b
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            android.view.View r8 = r11.f1737a
            boolean r3 = r3.contains(r8)
            if (r3 != 0) goto L_0x0377
            boolean r3 = r8.hasFocusable()
            if (r3 != 0) goto L_0x0375
            goto L_0x0377
        L_0x0375:
            r4 = r8
            goto L_0x03bb
        L_0x0377:
            C.c r3 = r0.f7761f
            int r3 = r3.q()
            if (r3 <= 0) goto L_0x03bb
            int r3 = r1.f1698l
            if (r3 == r7) goto L_0x0384
            r2 = r3
        L_0x0384:
            int r3 = r1.b()
            r8 = r2
        L_0x0389:
            if (r8 >= r3) goto L_0x039f
            H0.o0 r9 = r0.H(r8)
            if (r9 != 0) goto L_0x0392
            goto L_0x039f
        L_0x0392:
            android.view.View r9 = r9.f1737a
            boolean r10 = r9.hasFocusable()
            if (r10 == 0) goto L_0x039c
            r4 = r9
            goto L_0x03bb
        L_0x039c:
            int r8 = r8 + 1
            goto L_0x0389
        L_0x039f:
            int r2 = java.lang.Math.min(r3, r2)
            r3 = 1
            int r2 = r2 - r3
        L_0x03a5:
            if (r2 < 0) goto L_0x03bb
            H0.o0 r3 = r0.H(r2)
            if (r3 != 0) goto L_0x03ae
            goto L_0x03bb
        L_0x03ae:
            android.view.View r3 = r3.f1737a
            boolean r8 = r3.hasFocusable()
            if (r8 == 0) goto L_0x03b8
            r4 = r3
            goto L_0x03bb
        L_0x03b8:
            int r2 = r2 + -1
            goto L_0x03a5
        L_0x03bb:
            if (r4 == 0) goto L_0x03d4
            int r2 = r1.f1700n
            long r8 = (long) r2
            int r3 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x03d1
            android.view.View r2 = r4.findViewById(r2)
            if (r2 == 0) goto L_0x03d1
            boolean r3 = r2.isFocusable()
            if (r3 == 0) goto L_0x03d1
            r4 = r2
        L_0x03d1:
            r4.requestFocus()
        L_0x03d4:
            r1.f1699m = r5
            r1.f1698l = r7
            r1.f1700n = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.r():void");
    }

    public final void removeDetachedView(View view, boolean z9) {
        o0 L9 = L(view);
        if (L9 != null) {
            if (L9.k()) {
                L9.j &= -257;
            } else if (!L9.p()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(L9);
                throw new IllegalArgumentException(A1.c.i(this, sb));
            }
        } else if (f7710O0) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            throw new IllegalArgumentException(A1.c.i(this, sb2));
        }
        view.clearAnimation();
        L(view);
        super.removeDetachedView(view, z9);
    }

    public final void requestChildFocus(View view, View view2) {
        F f9 = this.f7768n.f1601e;
        if ((f9 == null || !f9.f1557e) && !O() && view2 != null) {
            b0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z9) {
        return this.f7768n.l0(this, view, rect, z9, false);
    }

    public final void requestDisallowInterceptTouchEvent(boolean z9) {
        ArrayList arrayList = this.f7772q;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((C0023v) arrayList.get(i6)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z9);
    }

    public final void requestLayout() {
        if (this.f7782v != 0 || this.x) {
            this.f7783w = true;
        } else {
            super.requestLayout();
        }
    }

    /* JADX WARNING: type inference failed for: r8v1, types: [java.lang.Object, H0.U] */
    /* JADX WARNING: type inference failed for: r9v9, types: [java.lang.Object, H0.U] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s() {
        /*
            r11 = this;
            H0.k0 r0 = r11.v0
            r1 = 1
            r0.a(r1)
            r11.C(r0)
            r2 = 0
            r0.f1696i = r2
            r11.i0()
            io.sentry.internal.debugmeta.c r3 = r11.f7762g
            java.lang.Object r4 = r3.f18995b
            u.i r4 = (u.i) r4
            r4.clear()
            java.lang.Object r4 = r3.f18996c
            u.g r4 = (u.g) r4
            r4.b()
            r11.S()
            r11.W()
            boolean r5 = r11.f7775r0
            r6 = 0
            if (r5 == 0) goto L_0x0039
            boolean r5 = r11.hasFocus()
            if (r5 == 0) goto L_0x0039
            H0.O r5 = r11.f7767m
            if (r5 == 0) goto L_0x0039
            android.view.View r5 = r11.getFocusedChild()
            goto L_0x003a
        L_0x0039:
            r5 = r6
        L_0x003a:
            if (r5 != 0) goto L_0x003d
            goto L_0x0048
        L_0x003d:
            android.view.View r5 = r11.D(r5)
            if (r5 != 0) goto L_0x0044
            goto L_0x0048
        L_0x0044:
            H0.o0 r6 = r11.K(r5)
        L_0x0048:
            r7 = -1
            r5 = -1
            if (r6 != 0) goto L_0x0054
            r0.f1699m = r7
            r0.f1698l = r5
            r0.f1700n = r5
            goto L_0x00a1
        L_0x0054:
            H0.O r9 = r11.f7767m
            boolean r9 = r9.f1583b
            if (r9 == 0) goto L_0x005c
            long r7 = r6.f1741e
        L_0x005c:
            r0.f1699m = r7
            boolean r7 = r11.f7724C
            if (r7 == 0) goto L_0x0064
        L_0x0062:
            r7 = -1
            goto L_0x0076
        L_0x0064:
            boolean r7 = r6.i()
            if (r7 == 0) goto L_0x006d
            int r7 = r6.f1740d
            goto L_0x0076
        L_0x006d:
            androidx.recyclerview.widget.RecyclerView r7 = r6.f1753r
            if (r7 != 0) goto L_0x0072
            goto L_0x0062
        L_0x0072:
            int r7 = r7.I(r6)
        L_0x0076:
            r0.f1698l = r7
            android.view.View r6 = r6.f1737a
            int r7 = r6.getId()
        L_0x007e:
            boolean r8 = r6.isFocused()
            if (r8 != 0) goto L_0x009f
            boolean r8 = r6 instanceof android.view.ViewGroup
            if (r8 == 0) goto L_0x009f
            boolean r8 = r6.hasFocus()
            if (r8 == 0) goto L_0x009f
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            android.view.View r6 = r6.getFocusedChild()
            int r8 = r6.getId()
            if (r8 == r5) goto L_0x007e
            int r7 = r6.getId()
            goto L_0x007e
        L_0x009f:
            r0.f1700n = r7
        L_0x00a1:
            boolean r6 = r0.j
            if (r6 == 0) goto L_0x00ab
            boolean r6 = r11.z0
            if (r6 == 0) goto L_0x00ab
            r6 = 1
            goto L_0x00ac
        L_0x00ab:
            r6 = 0
        L_0x00ac:
            r0.f1695h = r6
            r11.z0 = r2
            r11.f7787y0 = r2
            boolean r6 = r0.f1697k
            r0.f1694g = r6
            H0.O r6 = r11.f7767m
            int r6 = r6.a()
            r0.f1692e = r6
            int[] r6 = r11.f7727D0
            r11.F(r6)
            boolean r6 = r0.j
            java.lang.Object r3 = r3.f18995b
            u.i r3 = (u.i) r3
            if (r6 == 0) goto L_0x0141
            C.c r6 = r11.f7761f
            int r6 = r6.q()
            r7 = 0
        L_0x00d2:
            if (r7 >= r6) goto L_0x0141
            C.c r8 = r11.f7761f
            android.view.View r8 = r8.p(r7)
            H0.o0 r8 = L(r8)
            boolean r9 = r8.p()
            if (r9 != 0) goto L_0x013e
            boolean r9 = r8.g()
            if (r9 == 0) goto L_0x00f1
            H0.O r9 = r11.f7767m
            boolean r9 = r9.f1583b
            if (r9 != 0) goto L_0x00f1
            goto L_0x013e
        L_0x00f1:
            H0.V r9 = r11.f7742L
            H0.V.b(r8)
            r8.c()
            r9.getClass()
            H0.U r9 = new H0.U
            r9.<init>()
            r9.a(r8)
            java.lang.Object r10 = r3.get(r8)
            H0.z0 r10 = (H0.z0) r10
            if (r10 != 0) goto L_0x0113
            H0.z0 r10 = H0.z0.a()
            r3.put(r8, r10)
        L_0x0113:
            r10.f1867b = r9
            int r9 = r10.f1866a
            r9 = r9 | 4
            r10.f1866a = r9
            boolean r9 = r0.f1695h
            if (r9 == 0) goto L_0x013e
            boolean r9 = r8.l()
            if (r9 == 0) goto L_0x013e
            boolean r9 = r8.i()
            if (r9 != 0) goto L_0x013e
            boolean r9 = r8.p()
            if (r9 != 0) goto L_0x013e
            boolean r9 = r8.g()
            if (r9 != 0) goto L_0x013e
            long r9 = r11.J(r8)
            r4.h(r9, r8)
        L_0x013e:
            int r7 = r7 + 1
            goto L_0x00d2
        L_0x0141:
            boolean r4 = r0.f1697k
            r6 = 2
            if (r4 == 0) goto L_0x01fc
            C.c r4 = r11.f7761f
            int r4 = r4.v()
            r7 = 0
        L_0x014d:
            if (r7 >= r4) goto L_0x018a
            C.c r8 = r11.f7761f
            android.view.View r8 = r8.t(r7)
            H0.o0 r8 = L(r8)
            boolean r9 = f7710O0
            if (r9 == 0) goto L_0x0179
            int r9 = r8.f1739c
            if (r9 != r5) goto L_0x0179
            boolean r9 = r8.i()
            if (r9 == 0) goto L_0x0168
            goto L_0x0179
        L_0x0168:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "view holder cannot have position -1 unless it is removed"
            r1.<init>(r2)
            java.lang.String r1 = A1.c.i(r11, r1)
            r0.<init>(r1)
            throw r0
        L_0x0179:
            boolean r9 = r8.p()
            if (r9 != 0) goto L_0x0187
            int r9 = r8.f1740d
            if (r9 != r5) goto L_0x0187
            int r9 = r8.f1739c
            r8.f1740d = r9
        L_0x0187:
            int r7 = r7 + 1
            goto L_0x014d
        L_0x018a:
            boolean r4 = r0.f1693f
            r0.f1693f = r2
            H0.Y r5 = r11.f7768n
            H0.e0 r7 = r11.f7758c
            r5.c0(r7, r0)
            r0.f1693f = r4
            r4 = 0
        L_0x0198:
            C.c r5 = r11.f7761f
            int r5 = r5.q()
            if (r4 >= r5) goto L_0x01f8
            C.c r5 = r11.f7761f
            android.view.View r5 = r5.p(r4)
            H0.o0 r5 = L(r5)
            boolean r7 = r5.p()
            if (r7 == 0) goto L_0x01b1
            goto L_0x01f5
        L_0x01b1:
            java.lang.Object r7 = r3.get(r5)
            H0.z0 r7 = (H0.z0) r7
            if (r7 == 0) goto L_0x01c0
            int r7 = r7.f1866a
            r7 = r7 & 4
            if (r7 == 0) goto L_0x01c0
            goto L_0x01f5
        L_0x01c0:
            H0.V.b(r5)
            r7 = 8192(0x2000, float:1.14794E-41)
            boolean r7 = r5.d(r7)
            H0.V r8 = r11.f7742L
            r5.c()
            r8.getClass()
            H0.U r8 = new H0.U
            r8.<init>()
            r8.a(r5)
            if (r7 == 0) goto L_0x01df
            r11.Y(r5, r8)
            goto L_0x01f5
        L_0x01df:
            java.lang.Object r7 = r3.get(r5)
            H0.z0 r7 = (H0.z0) r7
            if (r7 != 0) goto L_0x01ee
            H0.z0 r7 = H0.z0.a()
            r3.put(r5, r7)
        L_0x01ee:
            int r5 = r7.f1866a
            r5 = r5 | r6
            r7.f1866a = r5
            r7.f1867b = r8
        L_0x01f5:
            int r4 = r4 + 1
            goto L_0x0198
        L_0x01f8:
            r11.m()
            goto L_0x01ff
        L_0x01fc:
            r11.m()
        L_0x01ff:
            r11.T(r1)
            r11.j0(r2)
            r0.f1691d = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.s():void");
    }

    public final void scrollBy(int i6, int i9) {
        Y y8 = this.f7768n;
        if (y8 != null && !this.x) {
            boolean d9 = y8.d();
            boolean e9 = this.f7768n.e();
            if (d9 || e9) {
                if (!d9) {
                    i6 = 0;
                }
                if (!e9) {
                    i9 = 0;
                }
                d0(i6, i9, (MotionEvent) null, 0);
            }
        }
    }

    public final void scrollTo(int i6, int i9) {
    }

    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        int i6;
        if (O()) {
            int i9 = 0;
            if (accessibilityEvent != null) {
                i6 = accessibilityEvent.getContentChangeTypes();
            } else {
                i6 = 0;
            }
            if (i6 != 0) {
                i9 = i6;
            }
            this.f7788z |= i9;
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(q0 q0Var) {
        this.f7725C0 = q0Var;
        ViewCompat.b0(this, q0Var);
    }

    public void setAdapter(O o5) {
        setLayoutFrozen(false);
        O o9 = this.f7767m;
        g0 g0Var = this.f7757b;
        if (o9 != null) {
            o9.f1582a.unregisterObserver(g0Var);
            this.f7767m.getClass();
        }
        V v9 = this.f7742L;
        if (v9 != null) {
            v9.e();
        }
        Y y8 = this.f7768n;
        e0 e0Var = this.f7758c;
        if (y8 != null) {
            y8.h0(e0Var);
            this.f7768n.i0(e0Var);
        }
        e0Var.f1642a.clear();
        e0Var.f();
        C0004b bVar = this.f7760e;
        bVar.l((ArrayList) bVar.f1621c);
        bVar.l((ArrayList) bVar.f1622d);
        bVar.f1619a = 0;
        O o10 = this.f7767m;
        this.f7767m = o5;
        if (o5 != null) {
            o5.f1582a.registerObserver(g0Var);
            o5.d(this);
        }
        Y y9 = this.f7768n;
        if (y9 != null) {
            y9.P();
        }
        O o11 = this.f7767m;
        e0Var.f1642a.clear();
        e0Var.f();
        e0Var.e(o10, true);
        d0 c9 = e0Var.c();
        if (o10 != null) {
            c9.f1638b--;
        }
        if (c9.f1638b == 0) {
            int i6 = 0;
            while (true) {
                SparseArray sparseArray = c9.f1637a;
                if (i6 >= sparseArray.size()) {
                    break;
                }
                c0 c0Var = (c0) sparseArray.valueAt(i6);
                Iterator it = c0Var.f1628a.iterator();
                while (it.hasNext()) {
                    e.c(((o0) it.next()).f1737a);
                }
                c0Var.f1628a.clear();
                i6++;
            }
        }
        if (o11 != null) {
            c9.f1638b++;
        }
        e0Var.d();
        this.v0.f1693f = true;
        X(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(S s3) {
        if (s3 != null) {
            setChildrenDrawingOrderEnabled(false);
        }
    }

    public void setClipToPadding(boolean z9) {
        if (z9 != this.f7763h) {
            this.f7740K = null;
            this.f7736I = null;
            this.f7738J = null;
            this.f7734H = null;
        }
        this.f7763h = z9;
        super.setClipToPadding(z9);
        if (this.f7780u) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(T t2) {
        t2.getClass();
        this.f7732G = t2;
        this.f7740K = null;
        this.f7736I = null;
        this.f7738J = null;
        this.f7734H = null;
    }

    public void setHasFixedSize(boolean z9) {
        this.f7778t = z9;
    }

    public void setItemAnimator(V v9) {
        V v10 = this.f7742L;
        if (v10 != null) {
            v10.e();
            this.f7742L.f1587a = null;
        }
        this.f7742L = v9;
        if (v9 != null) {
            v9.f1587a = this.f7721A0;
        }
    }

    public void setItemViewCacheSize(int i6) {
        e0 e0Var = this.f7758c;
        e0Var.f1646e = i6;
        e0Var.m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z9) {
        suppressLayout(z9);
    }

    public void setLayoutManager(Y y8) {
        RecyclerView recyclerView;
        F f9;
        if (y8 != this.f7768n) {
            setScrollState(0);
            n0 n0Var = this.f7777s0;
            n0Var.f1723g.removeCallbacks(n0Var);
            n0Var.f1719c.abortAnimation();
            Y y9 = this.f7768n;
            if (!(y9 == null || (f9 = y9.f1601e) == null)) {
                f9.i();
            }
            Y y10 = this.f7768n;
            e0 e0Var = this.f7758c;
            if (y10 != null) {
                V v9 = this.f7742L;
                if (v9 != null) {
                    v9.e();
                }
                this.f7768n.h0(e0Var);
                this.f7768n.i0(e0Var);
                e0Var.f1642a.clear();
                e0Var.f();
                if (this.f7776s) {
                    Y y11 = this.f7768n;
                    y11.f1603g = false;
                    y11.R(this);
                }
                this.f7768n.u0((RecyclerView) null);
                this.f7768n = null;
            } else {
                e0Var.f1642a.clear();
                e0Var.f();
            }
            C.c cVar = this.f7761f;
            ((C0010h) cVar.f465d).g();
            ArrayList arrayList = (ArrayList) cVar.f463b;
            int size = arrayList.size() - 1;
            while (true) {
                recyclerView = (RecyclerView) ((h) cVar.f464c).f3856b;
                if (size < 0) {
                    break;
                }
                o0 L9 = L((View) arrayList.get(size));
                if (L9 != null) {
                    int i6 = L9.f1751p;
                    if (recyclerView.O()) {
                        L9.f1752q = i6;
                        recyclerView.f7737I0.add(L9);
                    } else {
                        ViewCompat.j0(L9.f1737a, i6);
                    }
                    L9.f1751p = 0;
                }
                arrayList.remove(size);
                size--;
            }
            int childCount = recyclerView.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = recyclerView.getChildAt(i9);
                L(childAt);
                childAt.clearAnimation();
            }
            recyclerView.removeAllViews();
            this.f7768n = y8;
            if (y8 != null) {
                if (y8.f1598b == null) {
                    y8.u0(this);
                    if (this.f7776s) {
                        Y y12 = this.f7768n;
                        y12.f1603g = true;
                        y12.Q(this);
                    }
                } else {
                    StringBuilder sb = new StringBuilder("LayoutManager ");
                    sb.append(y8);
                    sb.append(" is already attached to a RecyclerView:");
                    throw new IllegalArgumentException(A1.c.i(y8.f1598b, sb));
                }
            }
            e0Var.m();
            requestLayout();
        }
    }

    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition((LayoutTransition) null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    public void setNestedScrollingEnabled(boolean z9) {
        C0201k scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f5868d) {
            ViewCompat.t0(scrollingChildHelper.f5867c);
        }
        scrollingChildHelper.f5868d = z9;
    }

    public void setOnFlingListener(a0 a0Var) {
        this.f7753U = a0Var;
    }

    @Deprecated
    public void setOnScrollListener(b0 b0Var) {
        this.f7784w0 = b0Var;
    }

    public void setPreserveFocusAfterLayout(boolean z9) {
        this.f7775r0 = z9;
    }

    public void setRecycledViewPool(d0 d0Var) {
        e0 e0Var = this.f7758c;
        RecyclerView recyclerView = e0Var.f1649h;
        e0Var.e(recyclerView.f7767m, false);
        d0 d0Var2 = e0Var.f1648g;
        if (d0Var2 != null) {
            d0Var2.f1638b--;
        }
        e0Var.f1648g = d0Var;
        if (!(d0Var == null || recyclerView.getAdapter() == null)) {
            e0Var.f1648g.f1638b++;
        }
        e0Var.d();
    }

    public void setScrollState(int i6) {
        F f9;
        if (i6 != this.f7744M) {
            if (f7711P0) {
                new Exception();
            }
            this.f7744M = i6;
            if (i6 != 2) {
                n0 n0Var = this.f7777s0;
                n0Var.f1723g.removeCallbacks(n0Var);
                n0Var.f1719c.abortAnimation();
                Y y8 = this.f7768n;
                if (!(y8 == null || (f9 = y8.f1601e) == null)) {
                    f9.i();
                }
            }
            Y y9 = this.f7768n;
            if (y9 != null) {
                y9.g0(i6);
            }
            b0 b0Var = this.f7784w0;
            if (b0Var != null) {
                b0Var.a(this, i6);
            }
            ArrayList arrayList = this.f7785x0;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((b0) this.f7785x0.get(size)).a(this, i6);
                }
            }
        }
    }

    public void setScrollingTouchSlop(int i6) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i6 != 1) {
            this.f7752T = viewConfiguration.getScaledTouchSlop();
        } else {
            this.f7752T = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    public void setViewCacheExtension(m0 m0Var) {
        this.f7758c.getClass();
    }

    public final boolean startNestedScroll(int i6) {
        return getScrollingChildHelper().g(i6, 0);
    }

    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    public final void suppressLayout(boolean z9) {
        F f9;
        if (z9 != this.x) {
            k("Do not suppressLayout in layout or scroll");
            if (!z9) {
                this.x = false;
                if (!(!this.f7783w || this.f7768n == null || this.f7767m == null)) {
                    requestLayout();
                }
                this.f7783w = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.x = true;
            this.f7786y = true;
            setScrollState(0);
            n0 n0Var = this.f7777s0;
            n0Var.f1723g.removeCallbacks(n0Var);
            n0Var.f1719c.abortAnimation();
            Y y8 = this.f7768n;
            if (y8 != null && (f9 = y8.f1601e) != null) {
                f9.i();
            }
        }
    }

    public final void t() {
        boolean z9;
        i0();
        S();
        k0 k0Var = this.v0;
        k0Var.a(6);
        this.f7760e.c();
        k0Var.f1692e = this.f7767m.a();
        k0Var.f1690c = 0;
        if (this.f7759d != null) {
            O o5 = this.f7767m;
            int d9 = z.e.d(o5.f1584c);
            if (d9 == 1 ? o5.a() > 0 : d9 != 2) {
                Parcelable parcelable = this.f7759d.f1667c;
                if (parcelable != null) {
                    this.f7768n.e0(parcelable);
                }
                this.f7759d = null;
            }
        }
        k0Var.f1694g = false;
        this.f7768n.c0(this.f7758c, k0Var);
        k0Var.f1693f = false;
        if (!k0Var.j || this.f7742L == null) {
            z9 = false;
        } else {
            z9 = true;
        }
        k0Var.j = z9;
        k0Var.f1691d = 4;
        T(true);
        j0(false);
    }

    public final boolean u(int i6, int i9, int i10, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i6, i9, i10, iArr, iArr2);
    }

    public final void v(int i6, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        getScrollingChildHelper().d(i6, i9, i10, i11, iArr, i12, iArr2);
    }

    public final void w(int i6, int i9) {
        this.f7730F++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i6, scrollY - i9);
        b0 b0Var = this.f7784w0;
        if (b0Var != null) {
            b0Var.b(this, i6, i9);
        }
        ArrayList arrayList = this.f7785x0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((b0) this.f7785x0.get(size)).b(this, i6, i9);
            }
        }
        this.f7730F--;
    }

    public final void x() {
        if (this.f7740K == null) {
            ((l0) this.f7732G).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.f7740K = edgeEffect;
            if (this.f7763h) {
                edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public final void y() {
        if (this.f7734H == null) {
            ((l0) this.f7732G).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.f7734H = edgeEffect;
            if (this.f7763h) {
                edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    public final void z() {
        if (this.f7738J == null) {
            ((l0) this.f7732G).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.f7738J = edgeEffect;
            if (this.f7763h) {
                edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v11, types: [H0.V, H0.o, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v16, types: [H0.k0, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RecyclerView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        float f9;
        float f10;
        TypedArray typedArray;
        char c9;
        ClassLoader classLoader;
        Object[] objArr;
        Constructor<? extends U> constructor;
        NoSuchMethodException noSuchMethodException;
        Context context2 = context;
        AttributeSet attributeSet2 = attributeSet;
        int i9 = i6;
        this.f7757b = new g0(this, 0);
        this.f7758c = new e0(this);
        this.f7762g = new io.sentry.internal.debugmeta.c(15);
        this.f7764i = new M(this, 0);
        this.j = new Rect();
        this.f7765k = new Rect();
        this.f7766l = new RectF();
        this.f7769o = new ArrayList();
        this.f7770p = new ArrayList();
        this.f7772q = new ArrayList();
        this.f7782v = 0;
        this.f7724C = false;
        this.f7726D = false;
        this.f7728E = 0;
        this.f7730F = 0;
        this.f7732G = f7719X0;
        ? obj = new Object();
        obj.f1587a = null;
        obj.f1588b = new ArrayList();
        obj.f1589c = 120;
        obj.f1590d = 120;
        obj.f1591e = 250;
        obj.f1592f = 250;
        obj.f1725g = true;
        obj.f1726h = new ArrayList();
        obj.f1727i = new ArrayList();
        obj.j = new ArrayList();
        obj.f1728k = new ArrayList();
        obj.f1729l = new ArrayList();
        obj.f1730m = new ArrayList();
        obj.f1731n = new ArrayList();
        obj.f1732o = new ArrayList();
        obj.f1733p = new ArrayList();
        obj.f1734q = new ArrayList();
        obj.f1735r = new ArrayList();
        this.f7742L = obj;
        this.f7744M = 0;
        this.f7746N = -1;
        this.f7771p0 = Float.MIN_VALUE;
        this.f7773q0 = Float.MIN_VALUE;
        this.f7775r0 = true;
        this.f7777s0 = new n0(this);
        this.f7781u0 = f7716U0 ? new C0024w(0) : null;
        ? obj2 = new Object();
        obj2.f1688a = -1;
        obj2.f1689b = 0;
        obj2.f1690c = 0;
        obj2.f1691d = 1;
        obj2.f1692e = 0;
        obj2.f1693f = false;
        obj2.f1694g = false;
        obj2.f1695h = false;
        obj2.f1696i = false;
        obj2.j = false;
        obj2.f1697k = false;
        this.v0 = obj2;
        this.f7787y0 = false;
        this.z0 = false;
        C1868e eVar = new C1868e(this, 5);
        this.f7721A0 = eVar;
        this.f7723B0 = false;
        this.f7727D0 = new int[2];
        this.f7731F0 = new int[2];
        this.f7733G0 = new int[2];
        this.f7735H0 = new int[2];
        this.f7737I0 = new ArrayList();
        this.f7739J0 = new M(this, 1);
        this.f7743L0 = 0;
        this.f7745M0 = 0;
        this.f7747N0 = new c((Object) this, 4);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f7752T = viewConfiguration.getScaledTouchSlop();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            Method method = L.f5792a;
            f9 = K.c.c(viewConfiguration);
        } else {
            f9 = L.a(viewConfiguration, context2);
        }
        this.f7771p0 = f9;
        if (i10 >= 26) {
            f10 = K.c.d(viewConfiguration);
        } else {
            f10 = L.a(viewConfiguration, context2);
        }
        this.f7773q0 = f10;
        this.f7754V = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f7755W = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f7756a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f7742L.f1587a = eVar;
        this.f7760e = new C0004b(new C1867d(this, 5));
        this.f7761f = new C.c(new h((Object) this, 5));
        if (ViewCompat.r(this) == 0) {
            ViewCompat.k0(this, 8);
        }
        if (ViewCompat.q(this) == 0) {
            ViewCompat.j0(this, 1);
        }
        this.f7722B = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new q0(this));
        int[] iArr = a.f1382a;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet2, iArr, i9, 0);
        ViewCompat.a0(this, context, iArr, attributeSet, obtainStyledAttributes, i6, 0);
        TypedArray typedArray2 = obtainStyledAttributes;
        String string = typedArray2.getString(8);
        if (typedArray2.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f7763h = typedArray2.getBoolean(1, true);
        if (typedArray2.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArray2.getDrawable(6);
            Drawable drawable = typedArray2.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArray2.getDrawable(4);
            Drawable drawable2 = typedArray2.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException(A1.c.i(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
            }
            Resources resources = getContext().getResources();
            typedArray = typedArray2;
            c9 = 3;
            new C0023v(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(R.dimen.fastscroll_margin));
        } else {
            typedArray = typedArray2;
            c9 = 3;
        }
        typedArray.recycle();
        if (string != null) {
            String trim = string.trim();
            if (!trim.isEmpty()) {
                if (trim.charAt(0) == '.') {
                    trim = context.getPackageName() + trim;
                } else if (!trim.contains(".")) {
                    trim = RecyclerView.class.getPackage().getName() + '.' + trim;
                }
                String str = trim;
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class<? extends U> asSubclass = Class.forName(str, false, classLoader).asSubclass(Y.class);
                    try {
                        constructor = asSubclass.getConstructor(f7717V0);
                        objArr = new Object[4];
                        objArr[0] = context2;
                        objArr[1] = attributeSet2;
                        objArr[2] = Integer.valueOf(i6);
                        objArr[c9] = 0;
                    } catch (NoSuchMethodException e9) {
                        noSuchMethodException = e9;
                        constructor = asSubclass.getConstructor(new Class[0]);
                        objArr = null;
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((Y) constructor.newInstance(objArr));
                } catch (NoSuchMethodException e10) {
                    e10.initCause(noSuchMethodException);
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e10);
                } catch (ClassNotFoundException e11) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e11);
                } catch (InvocationTargetException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e12);
                } catch (InstantiationException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e13);
                } catch (IllegalAccessException e14) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e14);
                } catch (ClassCastException e15) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e15);
                }
            }
        }
        int[] iArr2 = f7712Q0;
        TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet2, iArr2, i9, 0);
        ViewCompat.a0(this, context, iArr2, attributeSet, obtainStyledAttributes2, i6, 0);
        boolean z9 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z9);
        setTag(R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Y y8 = this.f7768n;
        if (y8 != null) {
            return y8.t(layoutParams);
        }
        throw new IllegalStateException(A1.c.i(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Deprecated
    public void setRecyclerListener(f0 f0Var) {
    }
}
