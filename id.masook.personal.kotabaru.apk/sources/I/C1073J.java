package i;

import I4.w;
import V2.n;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.google.android.gms.internal.measurement.A1;
import h.C1014a;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import n.C1424a;
import n.i;
import n.j;
import o.k;
import o.m;
import p.C1516b0;
import p.C1519d;
import p.G0;
import p.Y0;
import p.d1;

/* renamed from: i.J  reason: case insensitive filesystem */
public final class C1073J extends A1 implements C1519d {

    /* renamed from: A  reason: collision with root package name */
    public static final DecelerateInterpolator f17250A = new DecelerateInterpolator();

    /* renamed from: z  reason: collision with root package name */
    public static final AccelerateInterpolator f17251z = new AccelerateInterpolator();

    /* renamed from: b  reason: collision with root package name */
    public Context f17252b;

    /* renamed from: c  reason: collision with root package name */
    public Context f17253c;

    /* renamed from: d  reason: collision with root package name */
    public ActionBarOverlayLayout f17254d;

    /* renamed from: e  reason: collision with root package name */
    public ActionBarContainer f17255e;

    /* renamed from: f  reason: collision with root package name */
    public C1516b0 f17256f;

    /* renamed from: g  reason: collision with root package name */
    public ActionBarContextView f17257g;

    /* renamed from: h  reason: collision with root package name */
    public final View f17258h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f17259i;
    public C1072I j;

    /* renamed from: k  reason: collision with root package name */
    public C1072I f17260k;

    /* renamed from: l  reason: collision with root package name */
    public n f17261l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f17262m;

    /* renamed from: n  reason: collision with root package name */
    public final ArrayList f17263n = new ArrayList();

    /* renamed from: o  reason: collision with root package name */
    public int f17264o = 0;

    /* renamed from: p  reason: collision with root package name */
    public boolean f17265p = true;

    /* renamed from: q  reason: collision with root package name */
    public boolean f17266q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f17267r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f17268s = true;

    /* renamed from: t  reason: collision with root package name */
    public j f17269t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f17270u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f17271v;

    /* renamed from: w  reason: collision with root package name */
    public final C1071H f17272w = new C1071H(this, 0);
    public final C1071H x = new C1071H(this, 1);

    /* renamed from: y  reason: collision with root package name */
    public final C1096w f17273y = new C1096w(this, 1);

    public C1073J(Activity activity, boolean z9) {
        new ArrayList();
        View decorView = activity.getWindow().getDecorView();
        K(decorView);
        if (!z9) {
            this.f17258h = decorView.findViewById(16908290);
        }
    }

    public final void B(boolean z9) {
        int i6;
        if (!this.f17259i) {
            if (z9) {
                i6 = 4;
            } else {
                i6 = 0;
            }
            d1 d1Var = (d1) this.f17256f;
            int i9 = d1Var.f21773b;
            this.f17259i = true;
            d1Var.a((i6 & 4) | (i9 & -5));
        }
    }

    public final void C(boolean z9) {
        j jVar;
        this.f17270u = z9;
        if (!z9 && (jVar = this.f17269t) != null) {
            jVar.a();
        }
    }

    public final void D(CharSequence charSequence) {
        d1 d1Var = (d1) this.f17256f;
        if (!d1Var.f21778g) {
            d1Var.f21779h = charSequence;
            if ((d1Var.f21773b & 8) != 0) {
                Toolbar toolbar = d1Var.f21772a;
                toolbar.setTitle(charSequence);
                if (d1Var.f21778g) {
                    ViewCompat.e0(toolbar.getRootView(), charSequence);
                }
            }
        }
    }

    public final C1424a F(n nVar) {
        C1072I i6 = this.j;
        if (i6 != null) {
            i6.a();
        }
        this.f17254d.setHideOnContentScrollEnabled(false);
        this.f17257g.e();
        C1072I i9 = new C1072I(this, this.f17257g.getContext(), nVar);
        k kVar = i9.f17246d;
        kVar.y();
        try {
            if (!((w) i9.f17247e.f5930b).r(i9, kVar)) {
                return null;
            }
            this.j = i9;
            i9.g();
            this.f17257g.c(i9);
            J(true);
            return i9;
        } finally {
            kVar.x();
        }
    }

    public final void J(boolean z9) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat;
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2;
        if (z9) {
            if (!this.f17267r) {
                this.f17267r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f17254d;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                M(false);
            }
        } else if (this.f17267r) {
            this.f17267r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f17254d;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            M(false);
        }
        if (this.f17255e.isLaidOut()) {
            if (z9) {
                d1 d1Var = (d1) this.f17256f;
                viewPropertyAnimatorCompat = ViewCompat.b(d1Var.f21772a).a(0.0f).d(100).f(new i(d1Var, 4));
                viewPropertyAnimatorCompat2 = this.f17257g.i(0, 200);
            } else {
                d1 d1Var2 = (d1) this.f17256f;
                viewPropertyAnimatorCompat2 = ViewCompat.b(d1Var2.f21772a).a(1.0f).d(200).f(new i(d1Var2, 0));
                viewPropertyAnimatorCompat = this.f17257g.i(8, 100);
            }
            j jVar = new j();
            ArrayList arrayList = jVar.f20730a;
            arrayList.add(viewPropertyAnimatorCompat);
            viewPropertyAnimatorCompat2.g(viewPropertyAnimatorCompat.c());
            arrayList.add(viewPropertyAnimatorCompat2);
            jVar.b();
        } else if (z9) {
            ((d1) this.f17256f).f21772a.setVisibility(4);
            this.f17257g.setVisibility(0);
        } else {
            ((d1) this.f17256f).f21772a.setVisibility(0);
            this.f17257g.setVisibility(8);
        }
    }

    public final void K(View view) {
        C1516b0 b0Var;
        boolean z9;
        String str;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R.id.decor_content_parent);
        this.f17254d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(R.id.action_bar);
        if (findViewById instanceof C1516b0) {
            b0Var = (C1516b0) findViewById;
        } else if (findViewById instanceof Toolbar) {
            b0Var = ((Toolbar) findViewById).getWrapper();
        } else {
            if (findViewById != null) {
                str = findViewById.getClass().getSimpleName();
            } else {
                str = "null";
            }
            throw new IllegalStateException("Can't make a decor toolbar out of ".concat(str));
        }
        this.f17256f = b0Var;
        this.f17257g = (ActionBarContextView) view.findViewById(R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R.id.action_bar_container);
        this.f17255e = actionBarContainer;
        C1516b0 b0Var2 = this.f17256f;
        if (b0Var2 == null || this.f17257g == null || actionBarContainer == null) {
            throw new IllegalStateException(C1073J.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((d1) b0Var2).f21772a.getContext();
        this.f17252b = context;
        if ((((d1) this.f17256f).f21773b & 4) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            this.f17259i = true;
        }
        int i6 = context.getApplicationInfo().targetSdkVersion;
        this.f17256f.getClass();
        L(context.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs));
        TypedArray obtainStyledAttributes = this.f17252b.obtainStyledAttributes((AttributeSet) null, C1014a.f16805a, R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f17254d;
            if (actionBarOverlayLayout2.f6912g) {
                this.f17271v = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            } else {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ViewCompat.i0(this.f17255e, (float) dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void L(boolean z9) {
        if (!z9) {
            ((d1) this.f17256f).getClass();
            this.f17255e.setTabContainer((G0) null);
        } else {
            this.f17255e.setTabContainer((G0) null);
            ((d1) this.f17256f).getClass();
        }
        d1 d1Var = (d1) this.f17256f;
        d1Var.getClass();
        d1Var.f21772a.setCollapsible(false);
        this.f17254d.setHasNonEmbeddedTabs(false);
    }

    public final void M(boolean z9) {
        boolean z10;
        boolean z11 = this.f17266q;
        if (!this.f17267r && z11) {
            z10 = false;
        } else {
            z10 = true;
        }
        View view = this.f17258h;
        C1096w wVar = this.f17273y;
        if (z10) {
            if (!this.f17268s) {
                this.f17268s = true;
                j jVar = this.f17269t;
                if (jVar != null) {
                    jVar.a();
                }
                this.f17255e.setVisibility(0);
                int i6 = this.f17264o;
                C1071H h5 = this.x;
                if (i6 != 0 || (!this.f17270u && !z9)) {
                    this.f17255e.setAlpha(1.0f);
                    this.f17255e.setTranslationY(0.0f);
                    if (this.f17265p && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    h5.a();
                } else {
                    this.f17255e.setTranslationY(0.0f);
                    float f9 = (float) (-this.f17255e.getHeight());
                    if (z9) {
                        int[] iArr = {0, 0};
                        this.f17255e.getLocationInWindow(iArr);
                        f9 -= (float) iArr[1];
                    }
                    this.f17255e.setTranslationY(f9);
                    j jVar2 = new j();
                    ViewPropertyAnimatorCompat j5 = ViewCompat.b(this.f17255e).j(0.0f);
                    j5.h(wVar);
                    boolean z12 = jVar2.f20734e;
                    ArrayList arrayList = jVar2.f20730a;
                    if (!z12) {
                        arrayList.add(j5);
                    }
                    if (this.f17265p && view != null) {
                        view.setTranslationY(f9);
                        ViewPropertyAnimatorCompat j9 = ViewCompat.b(view).j(0.0f);
                        if (!jVar2.f20734e) {
                            arrayList.add(j9);
                        }
                    }
                    DecelerateInterpolator decelerateInterpolator = f17250A;
                    boolean z13 = jVar2.f20734e;
                    if (!z13) {
                        jVar2.f20732c = decelerateInterpolator;
                    }
                    if (!z13) {
                        jVar2.f20731b = 250;
                    }
                    if (!z13) {
                        jVar2.f20733d = h5;
                    }
                    this.f17269t = jVar2;
                    jVar2.b();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.f17254d;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.Z(actionBarOverlayLayout);
                }
            }
        } else if (this.f17268s) {
            this.f17268s = false;
            j jVar3 = this.f17269t;
            if (jVar3 != null) {
                jVar3.a();
            }
            int i9 = this.f17264o;
            C1071H h9 = this.f17272w;
            if (i9 != 0 || (!this.f17270u && !z9)) {
                h9.a();
                return;
            }
            this.f17255e.setAlpha(1.0f);
            this.f17255e.setTransitioning(true);
            j jVar4 = new j();
            float f10 = (float) (-this.f17255e.getHeight());
            if (z9) {
                int[] iArr2 = {0, 0};
                this.f17255e.getLocationInWindow(iArr2);
                f10 -= (float) iArr2[1];
            }
            ViewPropertyAnimatorCompat j10 = ViewCompat.b(this.f17255e).j(f10);
            j10.h(wVar);
            boolean z14 = jVar4.f20734e;
            ArrayList arrayList2 = jVar4.f20730a;
            if (!z14) {
                arrayList2.add(j10);
            }
            if (this.f17265p && view != null) {
                ViewPropertyAnimatorCompat j11 = ViewCompat.b(view).j(f10);
                if (!jVar4.f20734e) {
                    arrayList2.add(j11);
                }
            }
            AccelerateInterpolator accelerateInterpolator = f17251z;
            boolean z15 = jVar4.f20734e;
            if (!z15) {
                jVar4.f20732c = accelerateInterpolator;
            }
            if (!z15) {
                jVar4.f20731b = 250;
            }
            if (!z15) {
                jVar4.f20733d = h9;
            }
            this.f17269t = jVar4;
            jVar4.b();
        }
    }

    public final boolean d() {
        Y0 y02;
        m mVar;
        C1516b0 b0Var = this.f17256f;
        if (b0Var == null || (y02 = ((d1) b0Var).f21772a.f7117M) == null || y02.f21752b == null) {
            return false;
        }
        Y0 y03 = ((d1) b0Var).f21772a.f7117M;
        if (y03 == null) {
            mVar = null;
        } else {
            mVar = y03.f21752b;
        }
        if (mVar == null) {
            return true;
        }
        mVar.collapseActionView();
        return true;
    }

    public final void f(boolean z9) {
        if (z9 != this.f17262m) {
            this.f17262m = z9;
            ArrayList arrayList = this.f17263n;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
    }

    public final int i() {
        return ((d1) this.f17256f).f21773b;
    }

    public final Context n() {
        if (this.f17253c == null) {
            TypedValue typedValue = new TypedValue();
            this.f17252b.getTheme().resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                this.f17253c = new ContextThemeWrapper(this.f17252b, i6);
            } else {
                this.f17253c = this.f17252b;
            }
        }
        return this.f17253c;
    }

    public final void u() {
        L(this.f17252b.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs));
    }

    public final boolean y(int i6, KeyEvent keyEvent) {
        k kVar;
        C1072I i9 = this.j;
        if (i9 == null || (kVar = i9.f17246d) == null) {
            return false;
        }
        boolean z9 = true;
        if (KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() == 1) {
            z9 = false;
        }
        kVar.setQwertyMode(z9);
        return kVar.performShortcut(i6, keyEvent, 0);
    }

    public C1073J(Dialog dialog) {
        new ArrayList();
        K(dialog.getWindow().getDecorView());
    }
}
