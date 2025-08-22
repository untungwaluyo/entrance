package i;

import I4.w;
import V2.n;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.bumptech.glide.d;
import com.google.android.gms.internal.measurement.A1;
import g6.C1006w;
import id.masook.personal.kotabaru.R;
import java.util.List;
import n.C1424a;
import n.C1426c;
import n.C1428e;
import n.l;
import n.m;
import o.k;

/* renamed from: i.r  reason: case insensitive filesystem */
public final class C1091r implements Window.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final Window.Callback f17331a;

    /* renamed from: b  reason: collision with root package name */
    public C1006w f17332b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f17333c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f17334d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f17335e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C1097x f17336f;

    public C1091r(C1097x xVar, Window.Callback callback) {
        this.f17336f = xVar;
        if (callback != null) {
            this.f17331a = callback;
            return;
        }
        throw new IllegalArgumentException("Window callback may not be null");
    }

    /* JADX INFO: finally extract failed */
    public final void a(Window.Callback callback) {
        try {
            this.f17333c = true;
            callback.onContentChanged();
            this.f17333c = false;
        } catch (Throwable th) {
            this.f17333c = false;
            throw th;
        }
    }

    public final boolean b(int i6, Menu menu) {
        return this.f17331a.onMenuOpened(i6, menu);
    }

    public final void c(int i6, Menu menu) {
        this.f17331a.onPanelClosed(i6, menu);
    }

    public final void d(List list, Menu menu, int i6) {
        l.a(this.f17331a, list, menu, i6);
    }

    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f17331a.dispatchGenericMotionEvent(motionEvent);
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z9 = this.f17334d;
        Window.Callback callback = this.f17331a;
        if (z9) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        if (this.f17336f.s(keyEvent) || callback.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (this.f17331a.dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        C1097x xVar = this.f17336f;
        xVar.B();
        A1 a12 = xVar.f17392o;
        if (a12 != null && a12.y(keyCode, keyEvent)) {
            return true;
        }
        C1095v vVar = xVar.f17375M;
        if (vVar == null || !xVar.F(vVar, keyEvent.getKeyCode(), keyEvent)) {
            if (xVar.f17375M == null) {
                C1095v A9 = xVar.A(0);
                xVar.G(A9, keyEvent);
                boolean F4 = xVar.F(A9, keyEvent.getKeyCode(), keyEvent);
                A9.f17352k = false;
                if (F4) {
                    return true;
                }
            }
            return false;
        }
        C1095v vVar2 = xVar.f17375M;
        if (vVar2 == null) {
            return true;
        }
        vVar2.f17353l = true;
        return true;
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f17331a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f17331a.dispatchTouchEvent(motionEvent);
    }

    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f17331a.dispatchTrackballEvent(motionEvent);
    }

    /* JADX WARNING: type inference failed for: r2v10, types: [n.a, n.d, java.lang.Object, o.i] */
    public final C1428e e(ActionMode.Callback callback) {
        ViewGroup viewGroup;
        C1097x xVar = this.f17336f;
        w wVar = new w(xVar.f17388k, callback);
        C1424a aVar = xVar.f17403u;
        if (aVar != null) {
            aVar.a();
        }
        n nVar = new n(25, (Object) xVar, (Object) wVar, false);
        xVar.B();
        A1 a12 = xVar.f17392o;
        if (a12 != null) {
            xVar.f17403u = a12.F(nVar);
        }
        if (xVar.f17403u == null) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = xVar.f17407y;
            if (viewPropertyAnimatorCompat != null) {
                viewPropertyAnimatorCompat.b();
            }
            C1424a aVar2 = xVar.f17403u;
            if (aVar2 != null) {
                aVar2.a();
            }
            boolean z9 = true;
            if (xVar.f17405v == null) {
                if (xVar.f17371I) {
                    TypedValue typedValue = new TypedValue();
                    Context context = xVar.f17388k;
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        C1426c cVar = new C1426c(context, 0);
                        cVar.getTheme().setTo(newTheme);
                        context = cVar;
                    }
                    xVar.f17405v = new ActionBarContextView(context, (AttributeSet) null);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    xVar.f17406w = popupWindow;
                    d.C(popupWindow, 2);
                    xVar.f17406w.setContentView(xVar.f17405v);
                    xVar.f17406w.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    xVar.f17405v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    xVar.f17406w.setHeight(-2);
                    xVar.x = new C1086m(xVar, 1);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) xVar.f17363A.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(xVar.x()));
                        xVar.f17405v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (xVar.f17405v != null) {
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 = xVar.f17407y;
                if (viewPropertyAnimatorCompat2 != null) {
                    viewPropertyAnimatorCompat2.b();
                }
                xVar.f17405v.e();
                Context context2 = xVar.f17405v.getContext();
                ActionBarContextView actionBarContextView = xVar.f17405v;
                ? obj = new Object();
                obj.f20681c = context2;
                obj.f20682d = actionBarContextView;
                obj.f20683e = nVar;
                k kVar = new k(actionBarContextView.getContext());
                kVar.f21068l = 1;
                obj.f20686h = kVar;
                kVar.f21062e = obj;
                if (((w) nVar.f5930b).r(obj, kVar)) {
                    obj.g();
                    xVar.f17405v.c(obj);
                    xVar.f17403u = obj;
                    if (!xVar.f17408z || (viewGroup = xVar.f17363A) == null || !viewGroup.isLaidOut()) {
                        z9 = false;
                    }
                    if (z9) {
                        xVar.f17405v.setAlpha(0.0f);
                        ViewPropertyAnimatorCompat a3 = ViewCompat.b(xVar.f17405v).a(1.0f);
                        xVar.f17407y = a3;
                        a3.f(new C1087n(xVar, 1));
                    } else {
                        xVar.f17405v.setAlpha(1.0f);
                        xVar.f17405v.setVisibility(0);
                        if (xVar.f17405v.getParent() instanceof View) {
                            ViewCompat.Z((View) xVar.f17405v.getParent());
                        }
                    }
                    if (xVar.f17406w != null) {
                        xVar.f17389l.getDecorView().post(xVar.x);
                    }
                } else {
                    xVar.f17403u = null;
                }
            }
            xVar.I();
            xVar.f17403u = xVar.f17403u;
        }
        xVar.I();
        C1424a aVar3 = xVar.f17403u;
        if (aVar3 != null) {
            return wVar.j(aVar3);
        }
        return null;
    }

    public final void onActionModeFinished(ActionMode actionMode) {
        this.f17331a.onActionModeFinished(actionMode);
    }

    public final void onActionModeStarted(ActionMode actionMode) {
        this.f17331a.onActionModeStarted(actionMode);
    }

    public final void onAttachedToWindow() {
        this.f17331a.onAttachedToWindow();
    }

    public final void onContentChanged() {
        if (this.f17333c) {
            this.f17331a.onContentChanged();
        }
    }

    public final boolean onCreatePanelMenu(int i6, Menu menu) {
        if (i6 != 0 || (menu instanceof k)) {
            return this.f17331a.onCreatePanelMenu(i6, menu);
        }
        return false;
    }

    public final View onCreatePanelView(int i6) {
        View view;
        C1006w wVar = this.f17332b;
        if (wVar != null) {
            if (i6 == 0) {
                view = new View(((C1068E) wVar.f16763a).f17229b.f21772a.getContext());
            } else {
                view = null;
            }
            if (view != null) {
                return view;
            }
        }
        return this.f17331a.onCreatePanelView(i6);
    }

    public final void onDetachedFromWindow() {
        this.f17331a.onDetachedFromWindow();
    }

    public final boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        return this.f17331a.onMenuItemSelected(i6, menuItem);
    }

    public final boolean onMenuOpened(int i6, Menu menu) {
        b(i6, menu);
        C1097x xVar = this.f17336f;
        if (i6 == 108) {
            xVar.B();
            A1 a12 = xVar.f17392o;
            if (a12 != null) {
                a12.f(true);
            }
        } else {
            xVar.getClass();
        }
        return true;
    }

    public final void onPanelClosed(int i6, Menu menu) {
        if (this.f17335e) {
            this.f17331a.onPanelClosed(i6, menu);
            return;
        }
        c(i6, menu);
        C1097x xVar = this.f17336f;
        if (i6 == 108) {
            xVar.B();
            A1 a12 = xVar.f17392o;
            if (a12 != null) {
                a12.f(false);
            }
        } else if (i6 == 0) {
            C1095v A9 = xVar.A(i6);
            if (A9.f17354m) {
                xVar.q(A9, false);
            }
        } else {
            xVar.getClass();
        }
    }

    public final void onPointerCaptureChanged(boolean z9) {
        m.a(this.f17331a, z9);
    }

    public final boolean onPreparePanel(int i6, View view, Menu menu) {
        k kVar;
        if (menu instanceof k) {
            kVar = (k) menu;
        } else {
            kVar = null;
        }
        if (i6 == 0 && kVar == null) {
            return false;
        }
        if (kVar != null) {
            kVar.x = true;
        }
        C1006w wVar = this.f17332b;
        if (wVar != null && i6 == 0) {
            C1068E e9 = (C1068E) wVar.f16763a;
            if (!e9.f17232e) {
                e9.f17229b.f21782l = true;
                e9.f17232e = true;
            }
        }
        boolean onPreparePanel = this.f17331a.onPreparePanel(i6, view, menu);
        if (kVar != null) {
            kVar.x = false;
        }
        return onPreparePanel;
    }

    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i6) {
        k kVar = this.f17336f.A(0).f17350h;
        if (kVar != null) {
            d(list, kVar, i6);
        } else {
            d(list, menu, i6);
        }
    }

    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return n.k.a(this.f17331a, searchEvent);
    }

    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f17331a.onWindowAttributesChanged(layoutParams);
    }

    public final void onWindowFocusChanged(boolean z9) {
        this.f17331a.onWindowFocusChanged(z9);
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i6) {
        this.f17336f.getClass();
        if (i6 != 0) {
            return n.k.b(this.f17331a, callback, i6);
        }
        return e(callback);
    }

    public final boolean onSearchRequested() {
        return this.f17331a.onSearchRequested();
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        if (Build.VERSION.SDK_INT >= 23) {
            return null;
        }
        this.f17336f.getClass();
        return e(callback);
    }
}
