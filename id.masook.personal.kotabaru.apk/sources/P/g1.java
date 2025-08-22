package p;

import N.a;
import V.L;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import id.masook.personal.kotabaru.R;
import java.lang.reflect.Method;

public final class g1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: k  reason: collision with root package name */
    public static g1 f21794k;

    /* renamed from: l  reason: collision with root package name */
    public static g1 f21795l;

    /* renamed from: a  reason: collision with root package name */
    public final View f21796a;

    /* renamed from: b  reason: collision with root package name */
    public final CharSequence f21797b;

    /* renamed from: c  reason: collision with root package name */
    public final int f21798c;

    /* renamed from: d  reason: collision with root package name */
    public final f1 f21799d = new f1(this, 0);

    /* renamed from: e  reason: collision with root package name */
    public final f1 f21800e = new f1(this, 1);

    /* renamed from: f  reason: collision with root package name */
    public int f21801f;

    /* renamed from: g  reason: collision with root package name */
    public int f21802g;

    /* renamed from: h  reason: collision with root package name */
    public h1 f21803h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f21804i;
    public boolean j;

    public g1(View view, CharSequence charSequence) {
        int i6;
        this.f21796a = view;
        this.f21797b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = L.f5792a;
        if (Build.VERSION.SDK_INT >= 28) {
            i6 = a.k(viewConfiguration);
        } else {
            i6 = viewConfiguration.getScaledTouchSlop() / 2;
        }
        this.f21798c = i6;
        this.j = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(g1 g1Var) {
        g1 g1Var2 = f21794k;
        if (g1Var2 != null) {
            g1Var2.f21796a.removeCallbacks(g1Var2.f21799d);
        }
        f21794k = g1Var;
        if (g1Var != null) {
            g1Var.f21796a.postDelayed(g1Var.f21799d, (long) ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        g1 g1Var = f21795l;
        View view = this.f21796a;
        if (g1Var == this) {
            f21795l = null;
            h1 h1Var = this.f21803h;
            if (h1Var != null) {
                View view2 = (View) h1Var.f21812b;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) h1Var.f21811a).getSystemService("window")).removeView(view2);
                }
                this.f21803h = null;
                this.j = true;
                view.removeOnAttachStateChangeListener(this);
            }
        }
        if (f21794k == this) {
            b((g1) null);
        }
        view.removeCallbacks(this.f21800e);
    }

    public final void c(boolean z9) {
        int i6;
        int i9;
        int i10;
        String str;
        long j5;
        long longPressTimeout;
        long j9;
        String str2;
        int i11;
        int i12;
        View view = this.f21796a;
        if (view.isAttachedToWindow()) {
            b((g1) null);
            g1 g1Var = f21795l;
            if (g1Var != null) {
                g1Var.a();
            }
            f21795l = this;
            this.f21804i = z9;
            h1 h1Var = new h1(view.getContext());
            this.f21803h = h1Var;
            int i13 = this.f21801f;
            int i14 = this.f21802g;
            boolean z10 = this.f21804i;
            View view2 = (View) h1Var.f21812b;
            ViewParent parent = view2.getParent();
            Context context = (Context) h1Var.f21811a;
            if (!(parent == null || view2.getParent() == null)) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            ((TextView) h1Var.f21813c).setText(this.f21797b);
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) h1Var.f21814d;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                i13 = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                i6 = i14 + dimensionPixelOffset2;
                i9 = i14 - dimensionPixelOffset2;
            } else {
                i6 = view.getHeight();
                i9 = 0;
            }
            layoutParams.gravity = 49;
            Resources resources = context.getResources();
            if (z10) {
                i10 = R.dimen.tooltip_y_offset_touch;
            } else {
                i10 = R.dimen.tooltip_y_offset_non_touch;
            }
            int dimensionPixelOffset3 = resources.getDimensionPixelOffset(i10);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                Context context2 = view.getContext();
                while (true) {
                    if (!(context2 instanceof ContextWrapper)) {
                        break;
                    } else if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    } else {
                        context2 = ((ContextWrapper) context2).getBaseContext();
                    }
                }
            }
            if (rootView == null) {
                str = "window";
            } else {
                Rect rect = (Rect) h1Var.f21815e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    str2 = "window";
                    i11 = 0;
                } else {
                    Resources resources2 = context.getResources();
                    str2 = "window";
                    int identifier = resources2.getIdentifier("status_bar_height", "dimen", "android");
                    if (identifier != 0) {
                        i12 = resources2.getDimensionPixelSize(identifier);
                    } else {
                        i12 = 0;
                    }
                    DisplayMetrics displayMetrics = resources2.getDisplayMetrics();
                    i11 = 0;
                    rect.set(0, i12, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = (int[]) h1Var.f21817g;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = (int[]) h1Var.f21816f;
                view.getLocationOnScreen(iArr2);
                int i15 = iArr2[i11] - iArr[i11];
                iArr2[i11] = i15;
                iArr2[1] = iArr2[1] - iArr[1];
                layoutParams.x = (i15 + i13) - (rootView.getWidth() / 2);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, i11);
                view2.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i16 = iArr2[1];
                int i17 = ((i9 + i16) - dimensionPixelOffset3) - measuredHeight;
                int i18 = i16 + i6 + dimensionPixelOffset3;
                if (z10) {
                    if (i17 >= 0) {
                        layoutParams.y = i17;
                    } else {
                        layoutParams.y = i18;
                    }
                } else if (measuredHeight + i18 <= rect.height()) {
                    layoutParams.y = i18;
                } else {
                    layoutParams.y = i17;
                }
                str = str2;
            }
            ((WindowManager) context.getSystemService(str)).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f21804i) {
                j5 = 2500;
            } else {
                if ((ViewCompat.C(view) & 1) == 1) {
                    longPressTimeout = (long) ViewConfiguration.getLongPressTimeout();
                    j9 = 3000;
                } else {
                    longPressTimeout = (long) ViewConfiguration.getLongPressTimeout();
                    j9 = 15000;
                }
                j5 = j9 - longPressTimeout;
            }
            f1 f1Var = this.f21800e;
            view.removeCallbacks(f1Var);
            view.postDelayed(f1Var, j5);
        }
    }

    public final boolean onHover(View view, MotionEvent motionEvent) {
        int i6;
        if (this.f21803h != null && this.f21804i) {
            return false;
        }
        View view2 = this.f21796a;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.j = true;
                a();
            }
        } else if (view2.isEnabled() && this.f21803h == null) {
            int x = (int) motionEvent.getX();
            int y8 = (int) motionEvent.getY();
            if (this.j || Math.abs(x - this.f21801f) > (i6 = this.f21798c) || Math.abs(y8 - this.f21802g) > i6) {
                this.f21801f = x;
                this.f21802g = y8;
                this.j = false;
                b(this);
            }
        }
        return false;
    }

    public final boolean onLongClick(View view) {
        this.f21801f = view.getWidth() / 2;
        this.f21802g = view.getHeight() / 2;
        c(true);
        return true;
    }

    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    public final void onViewAttachedToWindow(View view) {
    }
}
