package o;

import A3.w;
import K3.n;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import id.masook.personal.kotabaru.R;
import p.A0;
import p.C1536l0;
import p.C1555v0;

public final class B extends s implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: b  reason: collision with root package name */
    public final Context f20981b;

    /* renamed from: c  reason: collision with root package name */
    public final k f20982c;

    /* renamed from: d  reason: collision with root package name */
    public final h f20983d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f20984e;

    /* renamed from: f  reason: collision with root package name */
    public final int f20985f;

    /* renamed from: g  reason: collision with root package name */
    public final int f20986g;

    /* renamed from: h  reason: collision with root package name */
    public final A0 f20987h;

    /* renamed from: i  reason: collision with root package name */
    public final w f20988i = new w(this, 2);
    public final n j = new n(this, 3);

    /* renamed from: k  reason: collision with root package name */
    public t f20989k;

    /* renamed from: l  reason: collision with root package name */
    public View f20990l;

    /* renamed from: m  reason: collision with root package name */
    public View f20991m;

    /* renamed from: n  reason: collision with root package name */
    public v f20992n;

    /* renamed from: o  reason: collision with root package name */
    public ViewTreeObserver f20993o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f20994p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f20995q;

    /* renamed from: r  reason: collision with root package name */
    public int f20996r;

    /* renamed from: s  reason: collision with root package name */
    public int f20997s = 0;

    /* renamed from: t  reason: collision with root package name */
    public boolean f20998t;

    /* JADX WARNING: type inference failed for: r6v1, types: [p.v0, p.A0] */
    public B(int i6, Context context, View view, k kVar, boolean z9) {
        this.f20981b = context;
        this.f20982c = kVar;
        this.f20984e = z9;
        this.f20983d = new h(kVar, LayoutInflater.from(context), z9, R.layout.abc_popup_menu_item_layout);
        this.f20986g = i6;
        Resources resources = context.getResources();
        this.f20985f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f20990l = view;
        this.f20987h = new C1555v0(context, (AttributeSet) null, i6);
        kVar.b(this, context);
    }

    public final boolean a() {
        if (this.f20994p || !this.f20987h.f21934z.isShowing()) {
            return false;
        }
        return true;
    }

    public final void b(k kVar, boolean z9) {
        if (kVar == this.f20982c) {
            dismiss();
            v vVar = this.f20992n;
            if (vVar != null) {
                vVar.b(kVar, z9);
            }
        }
    }

    public final void c() {
        View view;
        boolean z9;
        Rect rect;
        if (!a()) {
            if (this.f20994p || (view = this.f20990l) == null) {
                throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
            }
            this.f20991m = view;
            A0 a02 = this.f20987h;
            a02.f21934z.setOnDismissListener(this);
            a02.f21925p = this;
            a02.f21933y = true;
            a02.f21934z.setFocusable(true);
            View view2 = this.f20991m;
            if (this.f20993o == null) {
                z9 = true;
            } else {
                z9 = false;
            }
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.f20993o = viewTreeObserver;
            if (z9) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f20988i);
            }
            view2.addOnAttachStateChangeListener(this.j);
            a02.f21924o = view2;
            a02.f21921l = this.f20997s;
            boolean z10 = this.f20995q;
            Context context = this.f20981b;
            h hVar = this.f20983d;
            if (!z10) {
                this.f20996r = s.o(hVar, context, this.f20985f);
                this.f20995q = true;
            }
            a02.r(this.f20996r);
            a02.f21934z.setInputMethodMode(2);
            Rect rect2 = this.f21120a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            a02.x = rect;
            a02.c();
            C1536l0 l0Var = a02.f21913c;
            l0Var.setOnKeyListener(this);
            if (this.f20998t) {
                k kVar = this.f20982c;
                if (kVar.f21069m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, l0Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(kVar.f21069m);
                    }
                    frameLayout.setEnabled(false);
                    l0Var.addHeaderView(frameLayout, (Object) null, false);
                }
            }
            a02.p(hVar);
            a02.c();
        }
    }

    public final void dismiss() {
        if (a()) {
            this.f20987h.dismiss();
        }
    }

    public final void e(boolean z9) {
        this.f20995q = false;
        h hVar = this.f20983d;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
    }

    public final C1536l0 f() {
        return this.f20987h.f21913c;
    }

    public final void h(v vVar) {
        this.f20992n = vVar;
    }

    public final boolean j() {
        return false;
    }

    public final Parcelable k() {
        return null;
    }

    public final boolean l(C c9) {
        if (c9.hasVisibleItems()) {
            View view = this.f20991m;
            u uVar = new u(this.f20986g, this.f20981b, view, c9, this.f20984e);
            v vVar = this.f20992n;
            uVar.f21129h = vVar;
            s sVar = uVar.f21130i;
            if (sVar != null) {
                sVar.h(vVar);
            }
            boolean w7 = s.w(c9);
            uVar.f21128g = w7;
            s sVar2 = uVar.f21130i;
            if (sVar2 != null) {
                sVar2.q(w7);
            }
            uVar.j = this.f20989k;
            this.f20989k = null;
            this.f20982c.c(false);
            A0 a02 = this.f20987h;
            int i6 = a02.f21916f;
            int m4 = a02.m();
            if ((Gravity.getAbsoluteGravity(this.f20997s, this.f20990l.getLayoutDirection()) & 7) == 5) {
                i6 += this.f20990l.getWidth();
            }
            if (!uVar.b()) {
                if (uVar.f21126e != null) {
                    uVar.d(i6, m4, true, true);
                }
            }
            v vVar2 = this.f20992n;
            if (vVar2 != null) {
                vVar2.i(c9);
            }
            return true;
        }
        return false;
    }

    public final void onDismiss() {
        this.f20994p = true;
        this.f20982c.c(true);
        ViewTreeObserver viewTreeObserver = this.f20993o;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f20993o = this.f20991m.getViewTreeObserver();
            }
            this.f20993o.removeGlobalOnLayoutListener(this.f20988i);
            this.f20993o = null;
        }
        this.f20991m.removeOnAttachStateChangeListener(this.j);
        t tVar = this.f20989k;
        if (tVar != null) {
            tVar.onDismiss();
        }
    }

    public final boolean onKey(View view, int i6, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i6 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    public final void p(View view) {
        this.f20990l = view;
    }

    public final void q(boolean z9) {
        this.f20983d.f21053c = z9;
    }

    public final void r(int i6) {
        this.f20997s = i6;
    }

    public final void s(int i6) {
        this.f20987h.f21916f = i6;
    }

    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f20989k = (t) onDismissListener;
    }

    public final void u(boolean z9) {
        this.f20998t = z9;
    }

    public final void v(int i6) {
        this.f20987h.i(i6);
    }

    public final void d(Parcelable parcelable) {
    }

    public final void n(k kVar) {
    }
}
