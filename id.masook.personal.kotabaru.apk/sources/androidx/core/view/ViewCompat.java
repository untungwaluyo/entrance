package androidx.core.view;

import A8.c;
import V.A;
import V.B;
import V.C;
import V.C0191a;
import V.C0192b;
import V.C0196f;
import V.C0204n;
import V.C0205o;
import V.C0207q;
import V.C0215z;
import V.E;
import V.F;
import V.G;
import V.H;
import V.I;
import V.J;
import V.K;
import Y.l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import id.masook.personal.kotabaru.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;

public class ViewCompat {

    /* renamed from: a  reason: collision with root package name */
    public static WeakHashMap f7245a = null;

    /* renamed from: b  reason: collision with root package name */
    public static Field f7246b = null;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f7247c = false;

    /* renamed from: d  reason: collision with root package name */
    public static ThreadLocal f7248d;

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f7249e = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* renamed from: f  reason: collision with root package name */
    public static final C0215z f7250f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public static final B f7251g = new B();

    public interface OnUnhandledKeyEventListenerCompat {
        boolean a(View view, KeyEvent keyEvent);
    }

    public static CharSequence A(View view) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 30) {
            obj = J.b(view);
        } else {
            obj = view.getTag(R.id.tag_state_description);
            if (!CharSequence.class.isInstance(obj)) {
                obj = null;
            }
        }
        return (CharSequence) obj;
    }

    public static String B(View view) {
        return E.g(view);
    }

    @Deprecated
    public static int C(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static float D(View view) {
        return E.h(view);
    }

    @Deprecated
    public static boolean E(View view) {
        return view.hasOnClickListeners();
    }

    @Deprecated
    public static boolean F(View view) {
        return view.hasTransientState();
    }

    public static boolean G(View view) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            obj = Boolean.valueOf(a.b(view));
        } else {
            obj = view.getTag(R.id.tag_accessibility_heading);
            if (!Boolean.class.isInstance(obj)) {
                obj = null;
            }
        }
        Boolean bool = (Boolean) obj;
        if (bool == null || !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    @Deprecated
    public static boolean H(View view) {
        return view.isAttachedToWindow();
    }

    @Deprecated
    public static boolean I(View view) {
        return view.isLaidOut();
    }

    public static boolean J(View view) {
        return E.i(view);
    }

    @Deprecated
    public static boolean K(View view) {
        return view.isPaddingRelative();
    }

    public static boolean L(View view) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            obj = Boolean.valueOf(a.c(view));
        } else {
            obj = view.getTag(R.id.tag_screen_reader_focusable);
            if (!Boolean.class.isInstance(obj)) {
                obj = null;
            }
        }
        Boolean bool = (Boolean) obj;
        if (bool == null || !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public static void M(View view, int i6) {
        boolean z9;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            if (i(view) == null || !view.isShown() || view.getWindowVisibility() != 0) {
                z9 = false;
            } else {
                z9 = true;
            }
            int i9 = 32;
            if (view.getAccessibilityLiveRegion() != 0 || z9) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                if (!z9) {
                    i9 = 2048;
                }
                obtain.setEventType(i9);
                obtain.setContentChangeTypes(i6);
                if (z9) {
                    obtain.getText().add(i(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
            } else if (i6 == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                obtain2.setContentChangeTypes(i6);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(i(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
            } else if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i6);
                } catch (AbstractMethodError unused) {
                    view.getParent().getClass();
                }
            }
        }
    }

    public static void N(View view, int i6) {
        boolean z9;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i6);
            return;
        }
        Rect o5 = o();
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            o5.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z9 = !o5.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z9 = false;
        }
        view.offsetLeftAndRight(i6);
        if (view.getVisibility() == 0) {
            u0(view);
            ViewParent parent2 = view.getParent();
            if (parent2 instanceof View) {
                u0((View) parent2);
            }
        }
        if (z9 && o5.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(o5);
        }
    }

    public static void O(View view, int i6) {
        boolean z9;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i6);
            return;
        }
        Rect o5 = o();
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            o5.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z9 = !o5.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z9 = false;
        }
        view.offsetTopAndBottom(i6);
        if (view.getVisibility() == 0) {
            u0(view);
            ViewParent parent2 = view.getParent();
            if (parent2 instanceof View) {
                u0((View) parent2);
            }
        }
        if (z9 && o5.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(o5);
        }
    }

    public static WindowInsetsCompat P(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets q5 = windowInsetsCompat.q();
        if (q5 != null) {
            WindowInsets b9 = C.b(view, q5);
            if (!b9.equals(q5)) {
                return WindowInsetsCompat.s(b9, view);
            }
        }
        return windowInsetsCompat;
    }

    @Deprecated
    public static void Q(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat.E0());
    }

    @Deprecated
    public static boolean R(View view, int i6, Bundle bundle) {
        return view.performAccessibilityAction(i6, bundle);
    }

    public static C0196f S(View view, C0196f fVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(fVar);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return K.b(view, fVar);
        }
        l lVar = (l) view.getTag(R.id.tag_on_receive_content_listener);
        C0205o oVar = f7250f;
        if (lVar != null) {
            C0196f a3 = l.a(view, fVar);
            if (a3 == null) {
                return null;
            }
            if (view instanceof C0205o) {
                oVar = (C0205o) view;
            }
            return oVar.a(a3);
        }
        if (view instanceof C0205o) {
            oVar = (C0205o) view;
        }
        return oVar.a(fVar);
    }

    @Deprecated
    public static void T(View view) {
        view.postInvalidateOnAnimation();
    }

    @Deprecated
    public static void U(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    @Deprecated
    public static void V(View view, Runnable runnable, long j) {
        view.postOnAnimationDelayed(runnable, j);
    }

    public static void W(View view, int i6) {
        X(view, i6);
        M(view, 0);
    }

    public static void X(View view, int i6) {
        ArrayList j = j(view);
        for (int i9 = 0; i9 < j.size(); i9++) {
            if (((AccessibilityNodeInfoCompat.AccessibilityActionCompat) j.get(i9)).b() == i6) {
                j.remove(i9);
                return;
            }
        }
    }

    public static void Y(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
        if (accessibilityViewCommand == null && charSequence == null) {
            W(view, accessibilityActionCompat.b());
            return;
        }
        AccessibilityNodeInfoCompat.AccessibilityActionCompat a3 = accessibilityActionCompat.a(charSequence, accessibilityViewCommand);
        C0192b g5 = g(view);
        if (g5 == null) {
            g5 = new C0192b();
        }
        b0(view, g5);
        X(view, a3.b());
        j(view).add(a3);
        M(view, 0);
    }

    public static void Z(View view) {
        C.c(view);
    }

    public static int a(View view, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
        int i6;
        boolean z9;
        ArrayList j = j(view);
        int i9 = 0;
        while (true) {
            if (i9 >= j.size()) {
                int i10 = -1;
                for (int i11 = 0; i11 < 32 && i10 == -1; i11++) {
                    int i12 = f7249e[i11];
                    boolean z10 = true;
                    for (int i13 = 0; i13 < j.size(); i13++) {
                        if (((AccessibilityNodeInfoCompat.AccessibilityActionCompat) j.get(i13)).b() != i12) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 &= z9;
                    }
                    if (z10) {
                        i10 = i12;
                    }
                }
                i6 = i10;
            } else if (TextUtils.equals(charSequence, ((AccessibilityNodeInfoCompat.AccessibilityActionCompat) j.get(i9)).c())) {
                i6 = ((AccessibilityNodeInfoCompat.AccessibilityActionCompat) j.get(i9)).b();
                break;
            } else {
                i9++;
            }
        }
        if (i6 != -1) {
            AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i6, charSequence, accessibilityViewCommand);
            C0192b g5 = g(view);
            if (g5 == null) {
                g5 = new C0192b();
            }
            b0(view, g5);
            X(view, accessibilityActionCompat.b());
            j(view).add(accessibilityActionCompat);
            M(view, 0);
        }
        return i6;
    }

    public static void a0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i6, int i9) {
        if (Build.VERSION.SDK_INT >= 29) {
            I.b(view, context, iArr, attributeSet, typedArray, i6, i9);
        }
    }

    @Deprecated
    public static ViewPropertyAnimatorCompat b(View view) {
        if (f7245a == null) {
            f7245a = new WeakHashMap();
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = (ViewPropertyAnimatorCompat) f7245a.get(view);
        if (viewPropertyAnimatorCompat != null) {
            return viewPropertyAnimatorCompat;
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 = new ViewPropertyAnimatorCompat(view);
        f7245a.put(view, viewPropertyAnimatorCompat2);
        return viewPropertyAnimatorCompat2;
    }

    public static void b0(View view, C0192b bVar) {
        View.AccessibilityDelegate accessibilityDelegate;
        if (bVar == null && (h(view) instanceof C0191a)) {
            bVar = new C0192b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        if (bVar == null) {
            accessibilityDelegate = null;
        } else {
            accessibilityDelegate = bVar.getBridge();
        }
        view.setAccessibilityDelegate(accessibilityDelegate);
    }

    public static WindowInsetsCompat c(View view, WindowInsetsCompat windowInsetsCompat, Rect rect) {
        return E.b(view, windowInsetsCompat, rect);
    }

    public static void c0(View view, boolean z9) {
        new A(R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).f(view, Boolean.valueOf(z9));
    }

    public static WindowInsetsCompat d(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets windowInsets;
        int i6 = Build.VERSION.SDK_INT;
        WindowInsets q5 = windowInsetsCompat.q();
        if (q5 != null) {
            if (i6 >= 30) {
                windowInsets = J.a(view, q5);
            } else {
                windowInsets = C.a(view, q5);
            }
            if (!windowInsets.equals(q5)) {
                return WindowInsetsCompat.s(windowInsets, view);
            }
        }
        return windowInsetsCompat;
    }

    @Deprecated
    public static void d0(View view, int i6) {
        view.setAccessibilityLiveRegion(i6);
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [androidx.core.view.b, java.lang.Object] */
    public static boolean e(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = b.f7310d;
        b bVar = (b) view.getTag(R.id.tag_unhandled_key_event_manager);
        b bVar2 = bVar;
        if (bVar == null) {
            ? obj = new Object();
            obj.f7311a = null;
            obj.f7312b = null;
            obj.f7313c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, obj);
            bVar2 = obj;
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = bVar2.f7311a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = b.f7310d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (bVar2.f7311a == null) {
                            bVar2.f7311a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = b.f7310d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                bVar2.f7311a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    bVar2.f7311a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
        View a3 = bVar2.a(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (a3 != null && !KeyEvent.isModifierKey(keyCode)) {
                if (bVar2.f7312b == null) {
                    bVar2.f7312b = new SparseArray();
                }
                bVar2.f7312b.put(keyCode, new WeakReference(a3));
            }
        }
        if (a3 != null) {
            return true;
        }
        return false;
    }

    public static void e0(View view, CharSequence charSequence) {
        boolean z9;
        new A(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).f(view, charSequence);
        B b9 = f7251g;
        if (charSequence != null) {
            WeakHashMap weakHashMap = b9.f5788a;
            if (!view.isShown() || view.getWindowVisibility() != 0) {
                z9 = false;
            } else {
                z9 = true;
            }
            weakHashMap.put(view, Boolean.valueOf(z9));
            view.addOnAttachStateChangeListener(b9);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(b9);
                return;
            }
            return;
        }
        b9.f5788a.remove(view);
        view.removeOnAttachStateChangeListener(b9);
        view.getViewTreeObserver().removeOnGlobalLayoutListener(b9);
    }

    @Deprecated
    public static int f() {
        return View.generateViewId();
    }

    @Deprecated
    public static void f0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static C0192b g(View view) {
        View.AccessibilityDelegate h5 = h(view);
        if (h5 == null) {
            return null;
        }
        if (h5 instanceof C0191a) {
            return ((C0191a) h5).f5821a;
        }
        return new C0192b(h5);
    }

    public static void g0(View view, ColorStateList colorStateList) {
        boolean z9;
        int i6 = Build.VERSION.SDK_INT;
        E.j(view, colorStateList);
        if (i6 == 21) {
            Drawable background = view.getBackground();
            if (E.c(view) == null && E.d(view) == null) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (background != null && z9) {
                if (background.isStateful()) {
                    background.setState(view.getDrawableState());
                }
                view.setBackground(background);
            }
        }
    }

    public static View.AccessibilityDelegate h(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return I.a(view);
        }
        if (f7247c) {
            return null;
        }
        if (f7246b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f7246b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f7247c = true;
                return null;
            }
        }
        try {
            Object obj = f7246b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f7247c = true;
            return null;
        }
    }

    public static void h0(View view, PorterDuff.Mode mode) {
        boolean z9;
        int i6 = Build.VERSION.SDK_INT;
        E.k(view, mode);
        if (i6 == 21) {
            Drawable background = view.getBackground();
            if (E.c(view) == null && E.d(view) == null) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (background != null && z9) {
                if (background.isStateful()) {
                    background.setState(view.getDrawableState());
                }
                view.setBackground(background);
            }
        }
    }

    public static CharSequence i(View view) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            obj = a.a(view);
        } else {
            obj = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(obj)) {
                obj = null;
            }
        }
        return (CharSequence) obj;
    }

    public static void i0(View view, float f9) {
        E.l(view, f9);
    }

    public static ArrayList j(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    @Deprecated
    public static void j0(View view, int i6) {
        view.setImportantForAccessibility(i6);
    }

    public static ColorStateList k(View view) {
        return E.c(view);
    }

    public static void k0(View view, int i6) {
        if (Build.VERSION.SDK_INT >= 26) {
            H.b(view, i6);
        }
    }

    public static PorterDuff.Mode l(View view) {
        return E.d(view);
    }

    @Deprecated
    public static void l0(View view, int i6) {
        view.setLabelFor(i6);
    }

    @Deprecated
    public static Display m(View view) {
        return view.getDisplay();
    }

    public static void m0(View view, C0204n nVar) {
        E.m(view, nVar);
    }

    public static float n(View view) {
        return E.e(view);
    }

    @Deprecated
    public static void n0(View view, int i6, int i9, int i10, int i11) {
        view.setPaddingRelative(i6, i9, i10, i11);
    }

    public static Rect o() {
        if (f7248d == null) {
            f7248d = new ThreadLocal();
        }
        Rect rect = (Rect) f7248d.get();
        if (rect == null) {
            rect = new Rect();
            f7248d.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static void o0(View view, C0207q qVar) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 24) {
            if (qVar != null) {
                obj = qVar.a();
            } else {
                obj = null;
            }
            G.a(view, c.i(obj));
        }
    }

    @Deprecated
    public static boolean p(View view) {
        return view.getFitsSystemWindows();
    }

    public static void p0(View view, boolean z9) {
        new A(R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, 0).f(view, Boolean.valueOf(z9));
    }

    @Deprecated
    public static int q(View view) {
        return view.getImportantForAccessibility();
    }

    public static void q0(View view, int i6, int i9) {
        if (Build.VERSION.SDK_INT >= 23) {
            F.b(view, i6, i9);
        }
    }

    public static int r(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return H.a(view);
        }
        return 0;
    }

    public static void r0(View view, CharSequence charSequence) {
        new A(R.id.tag_state_description, CharSequence.class, 64, 30, 2).f(view, charSequence);
    }

    @Deprecated
    public static int s(View view) {
        return view.getLayoutDirection();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: V.W} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, android.view.View$OnApplyWindowInsetsListener] */
    /* JADX WARNING: type inference failed for: r2v5 */
    /* JADX WARNING: type inference failed for: r2v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void s0(android.view.View r3, androidx.core.view.WindowInsetsAnimationCompat$Callback r4) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            r2 = 0
            if (r0 < r1) goto L_0x0012
            if (r4 == 0) goto L_0x000e
            V.W r2 = new V.W
            r2.<init>(r4)
        L_0x000e:
            r3.setWindowInsetsAnimationCallback(r2)
            goto L_0x0036
        L_0x0012:
            android.view.animation.PathInterpolator r0 = V.V.f5807e
            if (r4 == 0) goto L_0x001b
            V.U r2 = new V.U
            r2.<init>(r3, r4)
        L_0x001b:
            r4 = 2131231958(0x7f0804d6, float:1.8080012E38)
            r3.setTag(r4, r2)
            r4 = 2131231948(0x7f0804cc, float:1.8079991E38)
            java.lang.Object r4 = r3.getTag(r4)
            if (r4 != 0) goto L_0x0036
            r4 = 2131231949(0x7f0804cd, float:1.8079993E38)
            java.lang.Object r4 = r3.getTag(r4)
            if (r4 != 0) goto L_0x0036
            r3.setOnApplyWindowInsetsListener(r2)
        L_0x0036:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewCompat.s0(android.view.View, androidx.core.view.WindowInsetsAnimationCompat$Callback):void");
    }

    @Deprecated
    public static int t(View view) {
        return view.getMinimumHeight();
    }

    public static void t0(View view) {
        E.n(view);
    }

    @Deprecated
    public static int u(View view) {
        return view.getMinimumWidth();
    }

    public static void u0(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static String[] v(View view) {
        if (Build.VERSION.SDK_INT >= 31) {
            return K.a(view);
        }
        return (String[]) view.getTag(R.id.tag_on_receive_content_mime_types);
    }

    @Deprecated
    public static int w(View view) {
        return view.getPaddingEnd();
    }

    @Deprecated
    public static int x(View view) {
        return view.getPaddingStart();
    }

    @Deprecated
    public static ViewParent y(View view) {
        return view.getParentForAccessibility();
    }

    public static WindowInsetsCompat z(View view) {
        if (Build.VERSION.SDK_INT >= 23) {
            return F.a(view);
        }
        return E.f(view);
    }
}
