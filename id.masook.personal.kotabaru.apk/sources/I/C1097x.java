package i;

import I.C0038g;
import R.f;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.google.android.gms.internal.measurement.A1;
import g6.C1006w;
import g6.V;
import h.C1014a;
import h0.C1015a;
import id.masook.personal.kotabaru.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import n.C1424a;
import n.C1426c;
import n.h;
import o.g;
import o.i;
import o.k;
import p.C1514a0;
import p.C1523f;
import p.C1533k;
import p.d1;
import p.l1;
import p.r;
import y1.C1868e;

/* renamed from: i.x  reason: case insensitive filesystem */
public final class C1097x extends C1085l implements i, LayoutInflater.Factory2 {

    /* renamed from: w0  reason: collision with root package name */
    public static final u.i f17360w0 = new u.i(0);

    /* renamed from: x0  reason: collision with root package name */
    public static final int[] f17361x0 = {16842836};

    /* renamed from: y0  reason: collision with root package name */
    public static final boolean f17362y0 = (!"robolectric".equals(Build.FINGERPRINT));

    /* renamed from: A  reason: collision with root package name */
    public ViewGroup f17363A;

    /* renamed from: B  reason: collision with root package name */
    public TextView f17364B;

    /* renamed from: C  reason: collision with root package name */
    public View f17365C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f17366D;

    /* renamed from: E  reason: collision with root package name */
    public boolean f17367E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f17368F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f17369G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f17370H;

    /* renamed from: I  reason: collision with root package name */
    public boolean f17371I;

    /* renamed from: J  reason: collision with root package name */
    public boolean f17372J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f17373K;

    /* renamed from: L  reason: collision with root package name */
    public C1095v[] f17374L;

    /* renamed from: M  reason: collision with root package name */
    public C1095v f17375M;

    /* renamed from: N  reason: collision with root package name */
    public boolean f17376N;

    /* renamed from: O  reason: collision with root package name */
    public boolean f17377O;

    /* renamed from: P  reason: collision with root package name */
    public boolean f17378P;
    public boolean Q;

    /* renamed from: R  reason: collision with root package name */
    public Configuration f17379R;

    /* renamed from: S  reason: collision with root package name */
    public final int f17380S = -100;

    /* renamed from: T  reason: collision with root package name */
    public int f17381T;

    /* renamed from: U  reason: collision with root package name */
    public int f17382U;

    /* renamed from: V  reason: collision with root package name */
    public boolean f17383V;

    /* renamed from: W  reason: collision with root package name */
    public C1092s f17384W;

    /* renamed from: X  reason: collision with root package name */
    public C1092s f17385X;

    /* renamed from: Y  reason: collision with root package name */
    public boolean f17386Y;

    /* renamed from: Z  reason: collision with root package name */
    public int f17387Z;
    public final Object j;

    /* renamed from: k  reason: collision with root package name */
    public final Context f17388k;

    /* renamed from: l  reason: collision with root package name */
    public Window f17389l;

    /* renamed from: m  reason: collision with root package name */
    public C1091r f17390m;

    /* renamed from: n  reason: collision with root package name */
    public final Object f17391n;

    /* renamed from: o  reason: collision with root package name */
    public A1 f17392o;

    /* renamed from: p  reason: collision with root package name */
    public h f17393p;

    /* renamed from: p0  reason: collision with root package name */
    public final C1086m f17394p0 = new C1086m(this, 0);

    /* renamed from: q  reason: collision with root package name */
    public CharSequence f17395q;

    /* renamed from: q0  reason: collision with root package name */
    public boolean f17396q0;

    /* renamed from: r  reason: collision with root package name */
    public C1514a0 f17397r;

    /* renamed from: r0  reason: collision with root package name */
    public Rect f17398r0;

    /* renamed from: s  reason: collision with root package name */
    public C1006w f17399s;

    /* renamed from: s0  reason: collision with root package name */
    public Rect f17400s0;

    /* renamed from: t  reason: collision with root package name */
    public C1096w f17401t;

    /* renamed from: t0  reason: collision with root package name */
    public C1066C f17402t0;

    /* renamed from: u  reason: collision with root package name */
    public C1424a f17403u;

    /* renamed from: u0  reason: collision with root package name */
    public OnBackInvokedDispatcher f17404u0;

    /* renamed from: v  reason: collision with root package name */
    public ActionBarContextView f17405v;
    public OnBackInvokedCallback v0;

    /* renamed from: w  reason: collision with root package name */
    public PopupWindow f17406w;
    public C1086m x;

    /* renamed from: y  reason: collision with root package name */
    public ViewPropertyAnimatorCompat f17407y = null;

    /* renamed from: z  reason: collision with root package name */
    public boolean f17408z;

    public C1097x(Context context, Window window, C1082i iVar, Object obj) {
        AppCompatActivity appCompatActivity = null;
        this.f17388k = context;
        this.j = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof AppCompatActivity)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        }
                        context = ((ContextWrapper) context).getBaseContext();
                    } else {
                        appCompatActivity = (AppCompatActivity) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (appCompatActivity != null) {
                this.f17380S = ((C1097x) appCompatActivity.p()).f17380S;
            }
        }
        if (this.f17380S == -100) {
            u.i iVar2 = f17360w0;
            Integer num = (Integer) iVar2.get(this.j.getClass().getName());
            if (num != null) {
                this.f17380S = num.intValue();
                iVar2.remove(this.j.getClass().getName());
            }
        }
        if (window != null) {
            l(window);
        }
        r.d();
    }

    public static f m(Context context) {
        f fVar;
        f fVar2;
        Locale locale;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33 || (fVar = C1085l.f17321c) == null) {
            return null;
        }
        f z9 = z(context.getApplicationContext().getResources().getConfiguration());
        R.h hVar = fVar.f5012a;
        int i9 = 0;
        if (i6 >= 24) {
            if (hVar.isEmpty()) {
                fVar2 = f.f5011b;
            } else {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                while (true) {
                    if (i9 >= z9.f5012a.size() + hVar.size()) {
                        break;
                    }
                    if (i9 < hVar.size()) {
                        locale = hVar.get(i9);
                    } else {
                        locale = z9.f5012a.get(i9 - hVar.size());
                    }
                    if (locale != null) {
                        linkedHashSet.add(locale);
                    }
                    i9++;
                }
                fVar2 = f.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
            }
        } else if (hVar.isEmpty()) {
            fVar2 = f.f5011b;
        } else {
            fVar2 = f.b(C1088o.b(hVar.get(0)));
        }
        if (fVar2.f5012a.isEmpty()) {
            return z9;
        }
        return fVar2;
    }

    public static Configuration r(Context context, int i6, f fVar, Configuration configuration, boolean z9) {
        int i9;
        if (i6 == 1) {
            i9 = 16;
        } else if (i6 == 2) {
            i9 = 32;
        } else if (z9) {
            i9 = 0;
        } else {
            i9 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i9 | (configuration2.uiMode & -49);
        if (fVar != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                C1089p.d(configuration2, fVar);
            } else {
                R.h hVar = fVar.f5012a;
                configuration2.setLocale(hVar.get(0));
                configuration2.setLayoutDirection(hVar.get(0));
            }
        }
        return configuration2;
    }

    public static f z(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return C1089p.b(configuration);
        }
        return f.b(C1088o.b(configuration.locale));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: i.v[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: i.v} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: i.v[]} */
    /* JADX WARNING: type inference failed for: r2v1, types: [i.v, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final i.C1095v A(int r5) {
        /*
            r4 = this;
            i.v[] r0 = r4.f17374L
            r1 = 0
            if (r0 == 0) goto L_0x0008
            int r2 = r0.length
            if (r2 > r5) goto L_0x0015
        L_0x0008:
            int r2 = r5 + 1
            i.v[] r2 = new i.C1095v[r2]
            if (r0 == 0) goto L_0x0012
            int r3 = r0.length
            java.lang.System.arraycopy(r0, r1, r2, r1, r3)
        L_0x0012:
            r4.f17374L = r2
            r0 = r2
        L_0x0015:
            r2 = r0[r5]
            if (r2 != 0) goto L_0x0024
            i.v r2 = new i.v
            r2.<init>()
            r2.f17343a = r5
            r2.f17355n = r1
            r0[r5] = r2
        L_0x0024:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: i.C1097x.A(int):i.v");
    }

    public final void B() {
        u();
        if (this.f17368F && this.f17392o == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                this.f17392o = new C1073J((Activity) obj, this.f17369G);
            } else if (obj instanceof Dialog) {
                this.f17392o = new C1073J((Dialog) obj);
            }
            A1 a12 = this.f17392o;
            if (a12 != null) {
                a12.B(this.f17396q0);
            }
        }
    }

    public final int C(Context context, int i6) {
        if (i6 == -100) {
            return -1;
        }
        if (i6 != -1) {
            if (i6 != 0) {
                if (!(i6 == 1 || i6 == 2)) {
                    if (i6 == 3) {
                        if (this.f17385X == null) {
                            this.f17385X = new C1092s(this, context);
                        }
                        return this.f17385X.f();
                    }
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
            } else if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                return y(context).f();
            } else {
                return -1;
            }
        }
        return i6;
    }

    public final boolean D() {
        boolean z9 = this.f17376N;
        this.f17376N = false;
        C1095v A9 = A(0);
        if (A9.f17354m) {
            if (!z9) {
                q(A9, true);
            }
            return true;
        }
        C1424a aVar = this.f17403u;
        if (aVar != null) {
            aVar.a();
            return true;
        }
        B();
        A1 a12 = this.f17392o;
        if (a12 == null || !a12.d()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0142, code lost:
        if (r15 != null) goto L_0x0144;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0162, code lost:
        if (r15.f21050f.getCount() > 0) goto L_0x0164;
     */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E(i.C1095v r14, android.view.KeyEvent r15) {
        /*
            r13 = this;
            boolean r0 = r14.f17354m
            if (r0 != 0) goto L_0x01c5
            boolean r0 = r13.Q
            if (r0 == 0) goto L_0x000a
            goto L_0x01c5
        L_0x000a:
            int r0 = r14.f17343a
            android.content.Context r1 = r13.f17388k
            if (r0 != 0) goto L_0x0020
            android.content.res.Resources r2 = r1.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            int r2 = r2.screenLayout
            r2 = r2 & 15
            r3 = 4
            if (r2 != r3) goto L_0x0020
            return
        L_0x0020:
            android.view.Window r2 = r13.f17389l
            android.view.Window$Callback r2 = r2.getCallback()
            r3 = 1
            if (r2 == 0) goto L_0x0035
            o.k r4 = r14.f17350h
            boolean r2 = r2.onMenuOpened(r0, r4)
            if (r2 != 0) goto L_0x0035
            r13.q(r14, r3)
            return
        L_0x0035:
            java.lang.String r2 = "window"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.WindowManager r1 = (android.view.WindowManager) r1
            if (r1 != 0) goto L_0x0040
            return
        L_0x0040:
            boolean r15 = r13.G(r14, r15)
            if (r15 != 0) goto L_0x0047
            return
        L_0x0047:
            i.u r15 = r14.f17347e
            r2 = 0
            r4 = -2
            if (r15 == 0) goto L_0x0064
            boolean r5 = r14.f17355n
            if (r5 == 0) goto L_0x0052
            goto L_0x0064
        L_0x0052:
            android.view.View r15 = r14.f17349g
            if (r15 == 0) goto L_0x019d
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            if (r15 == 0) goto L_0x019d
            int r15 = r15.width
            r5 = -1
            if (r15 != r5) goto L_0x019d
            r6 = -1
            goto L_0x019e
        L_0x0064:
            if (r15 != 0) goto L_0x00d2
            android.content.Context r15 = r13.x()
            android.util.TypedValue r5 = new android.util.TypedValue
            r5.<init>()
            android.content.res.Resources r6 = r15.getResources()
            android.content.res.Resources$Theme r6 = r6.newTheme()
            android.content.res.Resources$Theme r7 = r15.getTheme()
            r6.setTo(r7)
            r7 = 2130903048(0x7f030008, float:1.7412903E38)
            r6.resolveAttribute(r7, r5, r3)
            int r7 = r5.resourceId
            if (r7 == 0) goto L_0x008b
            r6.applyStyle(r7, r3)
        L_0x008b:
            r7 = 2130904044(0x7f0303ec, float:1.7414923E38)
            r6.resolveAttribute(r7, r5, r3)
            int r5 = r5.resourceId
            if (r5 == 0) goto L_0x0099
            r6.applyStyle(r5, r3)
            goto L_0x009f
        L_0x0099:
            r5 = 2131886632(0x7f120228, float:1.9407848E38)
            r6.applyStyle(r5, r3)
        L_0x009f:
            n.c r5 = new n.c
            r5.<init>(r15, r2)
            android.content.res.Resources$Theme r15 = r5.getTheme()
            r15.setTo(r6)
            r14.j = r5
            int[] r15 = h.C1014a.j
            android.content.res.TypedArray r15 = r5.obtainStyledAttributes(r15)
            r5 = 86
            int r5 = r15.getResourceId(r5, r2)
            r14.f17344b = r5
            int r5 = r15.getResourceId(r3, r2)
            r14.f17346d = r5
            r15.recycle()
            i.u r15 = new i.u
            n.c r5 = r14.j
            r15.<init>(r13, r5)
            r14.f17347e = r15
            r15 = 81
            r14.f17345c = r15
            goto L_0x00e1
        L_0x00d2:
            boolean r5 = r14.f17355n
            if (r5 == 0) goto L_0x00e1
            int r15 = r15.getChildCount()
            if (r15 <= 0) goto L_0x00e1
            i.u r15 = r14.f17347e
            r15.removeAllViews()
        L_0x00e1:
            android.view.View r15 = r14.f17349g
            if (r15 == 0) goto L_0x00e8
            r14.f17348f = r15
            goto L_0x0144
        L_0x00e8:
            o.k r15 = r14.f17350h
            if (r15 != 0) goto L_0x00ee
            goto L_0x01c3
        L_0x00ee:
            i.w r15 = r13.f17401t
            if (r15 != 0) goto L_0x00fa
            i.w r15 = new i.w
            r5 = 0
            r15.<init>(r13, r5)
            r13.f17401t = r15
        L_0x00fa:
            i.w r15 = r13.f17401t
            o.g r5 = r14.f17351i
            if (r5 != 0) goto L_0x0112
            o.g r5 = new o.g
            n.c r6 = r14.j
            r5.<init>(r6)
            r14.f17351i = r5
            r5.f21049e = r15
            o.k r15 = r14.f17350h
            android.content.Context r6 = r15.f21058a
            r15.b(r5, r6)
        L_0x0112:
            o.g r15 = r14.f17351i
            i.u r5 = r14.f17347e
            androidx.appcompat.view.menu.ExpandedMenuView r6 = r15.f21048d
            if (r6 != 0) goto L_0x013e
            android.view.LayoutInflater r6 = r15.f21046b
            r7 = 2131427341(0x7f0b000d, float:1.8476296E38)
            android.view.View r5 = r6.inflate(r7, r5, r2)
            androidx.appcompat.view.menu.ExpandedMenuView r5 = (androidx.appcompat.view.menu.ExpandedMenuView) r5
            r15.f21048d = r5
            o.f r5 = r15.f21050f
            if (r5 != 0) goto L_0x0132
            o.f r5 = new o.f
            r5.<init>(r15)
            r15.f21050f = r5
        L_0x0132:
            androidx.appcompat.view.menu.ExpandedMenuView r5 = r15.f21048d
            o.f r6 = r15.f21050f
            r5.setAdapter(r6)
            androidx.appcompat.view.menu.ExpandedMenuView r5 = r15.f21048d
            r5.setOnItemClickListener(r15)
        L_0x013e:
            androidx.appcompat.view.menu.ExpandedMenuView r15 = r15.f21048d
            r14.f17348f = r15
            if (r15 == 0) goto L_0x01c3
        L_0x0144:
            android.view.View r15 = r14.f17348f
            if (r15 != 0) goto L_0x014a
            goto L_0x01c3
        L_0x014a:
            android.view.View r15 = r14.f17349g
            if (r15 == 0) goto L_0x014f
            goto L_0x0164
        L_0x014f:
            o.g r15 = r14.f17351i
            o.f r5 = r15.f21050f
            if (r5 != 0) goto L_0x015c
            o.f r5 = new o.f
            r5.<init>(r15)
            r15.f21050f = r5
        L_0x015c:
            o.f r15 = r15.f21050f
            int r15 = r15.getCount()
            if (r15 <= 0) goto L_0x01c3
        L_0x0164:
            android.view.View r15 = r14.f17348f
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            if (r15 != 0) goto L_0x0171
            android.view.ViewGroup$LayoutParams r15 = new android.view.ViewGroup$LayoutParams
            r15.<init>(r4, r4)
        L_0x0171:
            int r5 = r14.f17344b
            i.u r6 = r14.f17347e
            r6.setBackgroundResource(r5)
            android.view.View r5 = r14.f17348f
            android.view.ViewParent r5 = r5.getParent()
            boolean r6 = r5 instanceof android.view.ViewGroup
            if (r6 == 0) goto L_0x0189
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            android.view.View r6 = r14.f17348f
            r5.removeView(r6)
        L_0x0189:
            i.u r5 = r14.f17347e
            android.view.View r6 = r14.f17348f
            r5.addView(r6, r15)
            android.view.View r15 = r14.f17348f
            boolean r15 = r15.hasFocus()
            if (r15 != 0) goto L_0x019d
            android.view.View r15 = r14.f17348f
            r15.requestFocus()
        L_0x019d:
            r6 = -2
        L_0x019e:
            r14.f17353l = r2
            android.view.WindowManager$LayoutParams r15 = new android.view.WindowManager$LayoutParams
            r9 = 0
            r10 = 1002(0x3ea, float:1.404E-42)
            r7 = -2
            r8 = 0
            r11 = 8519680(0x820000, float:1.1938615E-38)
            r12 = -3
            r5 = r15
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            int r2 = r14.f17345c
            r15.gravity = r2
            int r2 = r14.f17346d
            r15.windowAnimations = r2
            i.u r2 = r14.f17347e
            r1.addView(r2, r15)
            r14.f17354m = r3
            if (r0 != 0) goto L_0x01c2
            r13.I()
        L_0x01c2:
            return
        L_0x01c3:
            r14.f17355n = r3
        L_0x01c5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i.C1097x.E(i.v, android.view.KeyEvent):void");
    }

    public final boolean F(C1095v vVar, int i6, KeyEvent keyEvent) {
        k kVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((vVar.f17352k || G(vVar, keyEvent)) && (kVar = vVar.f17350h) != null) {
            return kVar.performShortcut(i6, keyEvent, 1);
        }
        return false;
    }

    public final boolean G(C1095v vVar, KeyEvent keyEvent) {
        boolean z9;
        int i6;
        boolean z10;
        C1514a0 a0Var;
        C1514a0 a0Var2;
        C1514a0 a0Var3;
        Resources.Theme theme;
        C1514a0 a0Var4;
        if (this.Q) {
            return false;
        }
        if (vVar.f17352k) {
            return true;
        }
        C1095v vVar2 = this.f17375M;
        if (!(vVar2 == null || vVar2 == vVar)) {
            q(vVar2, false);
        }
        Window.Callback callback = this.f17389l.getCallback();
        int i9 = vVar.f17343a;
        if (callback != null) {
            vVar.f17349g = callback.onCreatePanelView(i9);
        }
        if (i9 == 0 || i9 == 108) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9 && (a0Var4 = this.f17397r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) a0Var4;
            actionBarOverlayLayout.k();
            ((d1) actionBarOverlayLayout.f6910e).f21782l = true;
        }
        if (vVar.f17349g == null && (!z9 || !(this.f17392o instanceof C1068E))) {
            k kVar = vVar.f17350h;
            if (kVar == null || vVar.f17356o) {
                if (kVar == null) {
                    Context context = this.f17388k;
                    if ((i9 == 0 || i9 == 108) && this.f17397r != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme2 = context.getTheme();
                        theme2.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            theme = context.getResources().newTheme();
                            theme.setTo(theme2);
                            theme.applyStyle(typedValue.resourceId, true);
                            theme.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme2.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
                            theme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (theme == null) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                            }
                            theme.applyStyle(typedValue.resourceId, true);
                        }
                        if (theme != null) {
                            C1426c cVar = new C1426c(context, 0);
                            cVar.getTheme().setTo(theme);
                            context = cVar;
                        }
                    }
                    k kVar2 = new k(context);
                    kVar2.f21062e = this;
                    k kVar3 = vVar.f17350h;
                    if (kVar2 != kVar3) {
                        if (kVar3 != null) {
                            kVar3.r(vVar.f17351i);
                        }
                        vVar.f17350h = kVar2;
                        g gVar = vVar.f17351i;
                        if (gVar != null) {
                            kVar2.b(gVar, kVar2.f21058a);
                        }
                    }
                    if (vVar.f17350h == null) {
                        return false;
                    }
                }
                if (z9 && (a0Var3 = this.f17397r) != null) {
                    if (this.f17399s == null) {
                        this.f17399s = new C1006w((Object) this);
                    }
                    ((ActionBarOverlayLayout) a0Var3).l(vVar.f17350h, this.f17399s);
                }
                vVar.f17350h.y();
                if (!callback.onCreatePanelMenu(i9, vVar.f17350h)) {
                    k kVar4 = vVar.f17350h;
                    if (kVar4 != null) {
                        if (kVar4 != null) {
                            kVar4.r(vVar.f17351i);
                        }
                        vVar.f17350h = null;
                    }
                    if (z9 && (a0Var2 = this.f17397r) != null) {
                        ((ActionBarOverlayLayout) a0Var2).l((k) null, this.f17399s);
                    }
                    return false;
                }
                vVar.f17356o = false;
            }
            vVar.f17350h.y();
            Bundle bundle = vVar.f17357p;
            if (bundle != null) {
                vVar.f17350h.s(bundle);
                vVar.f17357p = null;
            }
            if (!callback.onPreparePanel(0, vVar.f17349g, vVar.f17350h)) {
                if (z9 && (a0Var = this.f17397r) != null) {
                    ((ActionBarOverlayLayout) a0Var).l((k) null, this.f17399s);
                }
                vVar.f17350h.x();
                return false;
            }
            if (keyEvent != null) {
                i6 = keyEvent.getDeviceId();
            } else {
                i6 = -1;
            }
            if (KeyCharacterMap.load(i6).getKeyboardType() != 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            vVar.f17350h.setQwertyMode(z10);
            vVar.f17350h.x();
        }
        vVar.f17352k = true;
        vVar.f17353l = false;
        this.f17375M = vVar;
        return true;
    }

    public final void H() {
        if (this.f17408z) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void I() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z9 = false;
            if (this.f17404u0 != null && (A(0).f17354m || this.f17403u != null)) {
                z9 = true;
            }
            if (z9 && this.v0 == null) {
                this.v0 = C1090q.b(this.f17404u0, this);
            } else if (!z9 && (onBackInvokedCallback = this.v0) != null) {
                C1090q.c(this.f17404u0, onBackInvokedCallback);
                this.v0 = null;
            }
        }
    }

    public final void a() {
        if (this.f17392o != null) {
            B();
            if (!this.f17392o.p()) {
                this.f17387Z |= 1;
                if (!this.f17386Y) {
                    ViewCompat.U(this.f17389l.getDecorView(), this.f17394p0);
                    this.f17386Y = true;
                }
            }
        }
    }

    public final void c() {
        String str;
        this.f17377O = true;
        k(false, true);
        w();
        Object obj = this.j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                str = C0038g.c(activity, activity.getComponentName());
            } catch (PackageManager.NameNotFoundException e9) {
                throw new IllegalArgumentException(e9);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                A1 a12 = this.f17392o;
                if (a12 == null) {
                    this.f17396q0 = true;
                } else {
                    a12.B(true);
                }
            }
            synchronized (C1085l.f17326h) {
                C1085l.e(this);
                C1085l.f17325g.add(new WeakReference(this));
            }
        }
        this.f17379R = new Configuration(this.f17388k.getResources().getConfiguration());
        this.f17378P = true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L_0x0011
            java.lang.Object r0 = i.C1085l.f17326h
            monitor-enter(r0)
            i.C1085l.e(r3)     // Catch:{ all -> 0x000e }
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            goto L_0x0011
        L_0x000e:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            throw r1
        L_0x0011:
            boolean r0 = r3.f17386Y
            if (r0 == 0) goto L_0x0020
            android.view.Window r0 = r3.f17389l
            android.view.View r0 = r0.getDecorView()
            i.m r1 = r3.f17394p0
            r0.removeCallbacks(r1)
        L_0x0020:
            r0 = 1
            r3.Q = r0
            int r0 = r3.f17380S
            r1 = -100
            if (r0 == r1) goto L_0x004d
            java.lang.Object r0 = r3.j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L_0x004d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L_0x004d
            u.i r0 = f17360w0
            java.lang.Object r1 = r3.j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f17380S
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L_0x005c
        L_0x004d:
            u.i r0 = f17360w0
            java.lang.Object r1 = r3.j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L_0x005c:
            com.google.android.gms.internal.measurement.A1 r0 = r3.f17392o
            if (r0 == 0) goto L_0x0063
            r0.v()
        L_0x0063:
            i.s r0 = r3.f17384W
            if (r0 == 0) goto L_0x006a
            r0.c()
        L_0x006a:
            i.s r0 = r3.f17385X
            if (r0 == 0) goto L_0x0071
            r0.c()
        L_0x0071:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i.C1097x.d():void");
    }

    public final boolean f(int i6) {
        if (i6 == 8) {
            i6 = 108;
        } else if (i6 == 9) {
            i6 = 109;
        }
        if (this.f17372J && i6 == 108) {
            return false;
        }
        if (this.f17368F && i6 == 1) {
            this.f17368F = false;
        }
        if (i6 == 1) {
            H();
            this.f17372J = true;
            return true;
        } else if (i6 == 2) {
            H();
            this.f17366D = true;
            return true;
        } else if (i6 == 5) {
            H();
            this.f17367E = true;
            return true;
        } else if (i6 == 10) {
            H();
            this.f17370H = true;
            return true;
        } else if (i6 == 108) {
            H();
            this.f17368F = true;
            return true;
        } else if (i6 != 109) {
            return this.f17389l.requestFeature(i6);
        } else {
            H();
            this.f17369G = true;
            return true;
        }
    }

    public final void g(int i6) {
        u();
        ViewGroup viewGroup = (ViewGroup) this.f17363A.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f17388k).inflate(i6, viewGroup);
        this.f17390m.a(this.f17389l.getCallback());
    }

    public final void h(View view) {
        u();
        ViewGroup viewGroup = (ViewGroup) this.f17363A.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f17390m.a(this.f17389l.getCallback());
    }

    public final void i(View view, ViewGroup.LayoutParams layoutParams) {
        u();
        ViewGroup viewGroup = (ViewGroup) this.f17363A.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f17390m.a(this.f17389l.getCallback());
    }

    public final void j(CharSequence charSequence) {
        this.f17395q = charSequence;
        C1514a0 a0Var = this.f17397r;
        if (a0Var != null) {
            a0Var.setWindowTitle(charSequence);
            return;
        }
        A1 a12 = this.f17392o;
        if (a12 != null) {
            a12.D(charSequence);
            return;
        }
        TextView textView = this.f17364B;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:112:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x019b  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x020e  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0215  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0219  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0238  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x0240  */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x024a  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x025b  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00e4 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean k(boolean r17, boolean r18) {
        /*
            r16 = this;
            r0 = r16
            boolean r1 = r0.Q
            r2 = 0
            if (r1 == 0) goto L_0x0008
            return r2
        L_0x0008:
            int r1 = r0.f17380S
            r3 = -100
            if (r1 == r3) goto L_0x000f
            goto L_0x0011
        L_0x000f:
            int r1 = i.C1085l.f17320b
        L_0x0011:
            android.content.Context r3 = r0.f17388k
            int r4 = r0.C(r3, r1)
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 33
            r7 = 0
            if (r5 >= r6) goto L_0x0023
            R.f r6 = m(r3)
            goto L_0x0024
        L_0x0023:
            r6 = r7
        L_0x0024:
            if (r18 != 0) goto L_0x0034
            if (r6 == 0) goto L_0x0034
            android.content.res.Resources r6 = r3.getResources()
            android.content.res.Configuration r6 = r6.getConfiguration()
            R.f r6 = z(r6)
        L_0x0034:
            android.content.res.Configuration r4 = r(r3, r4, r6, r7, r2)
            boolean r8 = r0.f17383V
            java.lang.Object r9 = r0.j
            r10 = 24
            r11 = 1
            if (r8 != 0) goto L_0x0070
            boolean r8 = r9 instanceof android.app.Activity
            if (r8 == 0) goto L_0x0070
            android.content.pm.PackageManager r8 = r3.getPackageManager()
            if (r8 != 0) goto L_0x004d
            r5 = 0
            goto L_0x0074
        L_0x004d:
            r12 = 29
            if (r5 < r12) goto L_0x0054
            r5 = 269221888(0x100c0000, float:2.7610132E-29)
            goto L_0x005a
        L_0x0054:
            if (r5 < r10) goto L_0x0059
            r5 = 786432(0xc0000, float:1.102026E-39)
            goto L_0x005a
        L_0x0059:
            r5 = 0
        L_0x005a:
            android.content.ComponentName r12 = new android.content.ComponentName     // Catch:{ NameNotFoundException -> 0x006e }
            java.lang.Class r13 = r9.getClass()     // Catch:{ NameNotFoundException -> 0x006e }
            r12.<init>(r3, r13)     // Catch:{ NameNotFoundException -> 0x006e }
            android.content.pm.ActivityInfo r5 = r8.getActivityInfo(r12, r5)     // Catch:{ NameNotFoundException -> 0x006e }
            if (r5 == 0) goto L_0x0070
            int r5 = r5.configChanges     // Catch:{ NameNotFoundException -> 0x006e }
            r0.f17382U = r5     // Catch:{ NameNotFoundException -> 0x006e }
            goto L_0x0070
        L_0x006e:
            r0.f17382U = r2
        L_0x0070:
            r0.f17383V = r11
            int r5 = r0.f17382U
        L_0x0074:
            android.content.res.Configuration r8 = r0.f17379R
            if (r8 != 0) goto L_0x0080
            android.content.res.Resources r8 = r3.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
        L_0x0080:
            int r12 = r8.uiMode
            r12 = r12 & 48
            int r13 = r4.uiMode
            r13 = r13 & 48
            R.f r8 = z(r8)
            if (r6 != 0) goto L_0x0090
            r6 = r7
            goto L_0x0094
        L_0x0090:
            R.f r6 = z(r4)
        L_0x0094:
            if (r12 == r13) goto L_0x0099
            r12 = 512(0x200, float:7.175E-43)
            goto L_0x009a
        L_0x0099:
            r12 = 0
        L_0x009a:
            if (r6 == 0) goto L_0x00a4
            boolean r8 = r8.equals(r6)
            if (r8 != 0) goto L_0x00a4
            r12 = r12 | 8196(0x2004, float:1.1485E-41)
        L_0x00a4:
            int r8 = ~r5
            r8 = r8 & r12
            if (r8 == 0) goto L_0x00e1
            if (r17 == 0) goto L_0x00e1
            boolean r8 = r0.f17377O
            if (r8 == 0) goto L_0x00e1
            boolean r8 = f17362y0
            if (r8 != 0) goto L_0x00b6
            boolean r8 = r0.f17378P
            if (r8 == 0) goto L_0x00e1
        L_0x00b6:
            boolean r8 = r9 instanceof android.app.Activity
            if (r8 == 0) goto L_0x00e1
            r8 = r9
            android.app.Activity r8 = (android.app.Activity) r8
            boolean r14 = r8.isChild()
            if (r14 != 0) goto L_0x00e1
            int r14 = android.os.Build.VERSION.SDK_INT
            r15 = 31
            if (r14 < r15) goto L_0x00dc
            r14 = r12 & 8192(0x2000, float:1.14794E-41)
            if (r14 == 0) goto L_0x00dc
            android.view.Window r14 = r8.getWindow()
            android.view.View r14 = r14.getDecorView()
            int r4 = r4.getLayoutDirection()
            r14.setLayoutDirection(r4)
        L_0x00dc:
            androidx.core.app.ActivityCompat.r(r8)
            r4 = 1
            goto L_0x00e2
        L_0x00e1:
            r4 = 0
        L_0x00e2:
            if (r4 != 0) goto L_0x0203
            if (r12 == 0) goto L_0x0203
            r4 = r12 & r5
            if (r4 != r12) goto L_0x00ec
            r4 = 1
            goto L_0x00ed
        L_0x00ec:
            r4 = 0
        L_0x00ed:
            android.content.res.Resources r5 = r3.getResources()
            android.content.res.Configuration r8 = new android.content.res.Configuration
            android.content.res.Configuration r14 = r5.getConfiguration()
            r8.<init>(r14)
            android.content.res.Configuration r14 = r5.getConfiguration()
            int r14 = r14.uiMode
            r14 = r14 & -49
            r13 = r13 | r14
            r8.uiMode = r13
            if (r6 == 0) goto L_0x011f
            int r13 = android.os.Build.VERSION.SDK_INT
            if (r13 < r10) goto L_0x010f
            i.C1089p.d(r8, r6)
            goto L_0x011f
        L_0x010f:
            R.h r13 = r6.f5012a
            java.util.Locale r14 = r13.get(r2)
            r8.setLocale(r14)
            java.util.Locale r13 = r13.get(r2)
            r8.setLayoutDirection(r13)
        L_0x011f:
            r5.updateConfiguration(r8, r7)
            int r13 = android.os.Build.VERSION.SDK_INT
            r14 = 26
            r15 = 23
            if (r13 >= r14) goto L_0x01c1
            r14 = 28
            if (r13 < r14) goto L_0x0130
            goto L_0x01c1
        L_0x0130:
            java.lang.String r14 = "mDrawableCache"
            java.lang.Class<android.content.res.Resources> r7 = android.content.res.Resources.class
            if (r13 < r10) goto L_0x017c
            boolean r13 = com.google.android.gms.internal.measurement.C0540e2.f13525i
            if (r13 != 0) goto L_0x0147
            java.lang.String r13 = "mResourcesImpl"
            java.lang.reflect.Field r7 = r7.getDeclaredField(r13)     // Catch:{ NoSuchFieldException -> 0x0145 }
            com.google.android.gms.internal.measurement.C0540e2.f13524h = r7     // Catch:{ NoSuchFieldException -> 0x0145 }
            r7.setAccessible(r11)     // Catch:{ NoSuchFieldException -> 0x0145 }
        L_0x0145:
            com.google.android.gms.internal.measurement.C0540e2.f13525i = r11
        L_0x0147:
            java.lang.reflect.Field r7 = com.google.android.gms.internal.measurement.C0540e2.f13524h
            if (r7 != 0) goto L_0x014d
            goto L_0x01c1
        L_0x014d:
            java.lang.Object r5 = r7.get(r5)     // Catch:{ IllegalAccessException -> 0x0152 }
            goto L_0x0154
        L_0x0152:
            r5 = 0
        L_0x0154:
            if (r5 != 0) goto L_0x0158
            goto L_0x01c1
        L_0x0158:
            boolean r7 = com.google.android.gms.internal.measurement.C0540e2.f13519c
            if (r7 != 0) goto L_0x016b
            java.lang.Class r7 = r5.getClass()     // Catch:{ NoSuchFieldException -> 0x0169 }
            java.lang.reflect.Field r7 = r7.getDeclaredField(r14)     // Catch:{ NoSuchFieldException -> 0x0169 }
            com.google.android.gms.internal.measurement.C0540e2.f13518b = r7     // Catch:{ NoSuchFieldException -> 0x0169 }
            r7.setAccessible(r11)     // Catch:{ NoSuchFieldException -> 0x0169 }
        L_0x0169:
            com.google.android.gms.internal.measurement.C0540e2.f13519c = r11
        L_0x016b:
            java.lang.reflect.Field r7 = com.google.android.gms.internal.measurement.C0540e2.f13518b
            if (r7 == 0) goto L_0x0175
            java.lang.Object r7 = r7.get(r5)     // Catch:{ IllegalAccessException -> 0x0174 }
            goto L_0x0176
        L_0x0174:
        L_0x0175:
            r7 = 0
        L_0x0176:
            if (r7 == 0) goto L_0x01c1
            com.google.android.gms.internal.measurement.C0540e2.o(r7)
            goto L_0x01c1
        L_0x017c:
            if (r13 < r15) goto L_0x019f
            boolean r13 = com.google.android.gms.internal.measurement.C0540e2.f13519c
            if (r13 != 0) goto L_0x018d
            java.lang.reflect.Field r7 = r7.getDeclaredField(r14)     // Catch:{ NoSuchFieldException -> 0x018b }
            com.google.android.gms.internal.measurement.C0540e2.f13518b = r7     // Catch:{ NoSuchFieldException -> 0x018b }
            r7.setAccessible(r11)     // Catch:{ NoSuchFieldException -> 0x018b }
        L_0x018b:
            com.google.android.gms.internal.measurement.C0540e2.f13519c = r11
        L_0x018d:
            java.lang.reflect.Field r7 = com.google.android.gms.internal.measurement.C0540e2.f13518b
            if (r7 == 0) goto L_0x0197
            java.lang.Object r7 = r7.get(r5)     // Catch:{ IllegalAccessException -> 0x0196 }
            goto L_0x0198
        L_0x0196:
        L_0x0197:
            r7 = 0
        L_0x0198:
            if (r7 != 0) goto L_0x019b
            goto L_0x01c1
        L_0x019b:
            com.google.android.gms.internal.measurement.C0540e2.o(r7)
            goto L_0x01c1
        L_0x019f:
            boolean r13 = com.google.android.gms.internal.measurement.C0540e2.f13519c
            if (r13 != 0) goto L_0x01ae
            java.lang.reflect.Field r7 = r7.getDeclaredField(r14)     // Catch:{ NoSuchFieldException -> 0x01ac }
            com.google.android.gms.internal.measurement.C0540e2.f13518b = r7     // Catch:{ NoSuchFieldException -> 0x01ac }
            r7.setAccessible(r11)     // Catch:{ NoSuchFieldException -> 0x01ac }
        L_0x01ac:
            com.google.android.gms.internal.measurement.C0540e2.f13519c = r11
        L_0x01ae:
            java.lang.reflect.Field r7 = com.google.android.gms.internal.measurement.C0540e2.f13518b
            if (r7 == 0) goto L_0x01c1
            java.lang.Object r5 = r7.get(r5)     // Catch:{ IllegalAccessException -> 0x01ba }
            java.util.Map r5 = (java.util.Map) r5     // Catch:{ IllegalAccessException -> 0x01ba }
            r7 = r5
            goto L_0x01bc
        L_0x01ba:
            r7 = 0
        L_0x01bc:
            if (r7 == 0) goto L_0x01c1
            r7.clear()
        L_0x01c1:
            int r5 = r0.f17381T
            if (r5 == 0) goto L_0x01d5
            r3.setTheme(r5)
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 < r15) goto L_0x01d5
            android.content.res.Resources$Theme r5 = r3.getTheme()
            int r7 = r0.f17381T
            r5.applyStyle(r7, r11)
        L_0x01d5:
            if (r4 == 0) goto L_0x0204
            boolean r4 = r9 instanceof android.app.Activity
            if (r4 == 0) goto L_0x0204
            r4 = r9
            android.app.Activity r4 = (android.app.Activity) r4
            boolean r5 = r4 instanceof androidx.lifecycle.C0322v
            if (r5 == 0) goto L_0x01f7
            r5 = r4
            androidx.lifecycle.v r5 = (androidx.lifecycle.C0322v) r5
            androidx.lifecycle.x r5 = r5.h()
            androidx.lifecycle.o r5 = r5.f7642d
            androidx.lifecycle.o r7 = androidx.lifecycle.C0316o.f7628c
            int r5 = r5.compareTo(r7)
            if (r5 < 0) goto L_0x0204
            r4.onConfigurationChanged(r8)
            goto L_0x0204
        L_0x01f7:
            boolean r5 = r0.f17378P
            if (r5 == 0) goto L_0x0204
            boolean r5 = r0.Q
            if (r5 != 0) goto L_0x0204
            r4.onConfigurationChanged(r8)
            goto L_0x0204
        L_0x0203:
            r11 = r4
        L_0x0204:
            if (r11 == 0) goto L_0x0217
            boolean r4 = r9 instanceof androidx.appcompat.app.AppCompatActivity
            if (r4 == 0) goto L_0x0217
            r4 = r12 & 512(0x200, float:7.175E-43)
            if (r4 == 0) goto L_0x0211
            r4 = r9
            androidx.appcompat.app.AppCompatActivity r4 = (androidx.appcompat.app.AppCompatActivity) r4
        L_0x0211:
            r4 = r12 & 4
            if (r4 == 0) goto L_0x0217
            androidx.appcompat.app.AppCompatActivity r9 = (androidx.appcompat.app.AppCompatActivity) r9
        L_0x0217:
            if (r6 == 0) goto L_0x0236
            android.content.res.Resources r4 = r3.getResources()
            android.content.res.Configuration r4 = r4.getConfiguration()
            R.f r4 = z(r4)
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 < r10) goto L_0x022d
            i.C1089p.c(r4)
            goto L_0x0236
        L_0x022d:
            R.h r4 = r4.f5012a
            java.util.Locale r2 = r4.get(r2)
            java.util.Locale.setDefault(r2)
        L_0x0236:
            if (r1 != 0) goto L_0x0240
            i.t r2 = r0.y(r3)
            r2.i()
            goto L_0x0247
        L_0x0240:
            i.s r2 = r0.f17384W
            if (r2 == 0) goto L_0x0247
            r2.c()
        L_0x0247:
            r2 = 3
            if (r1 != r2) goto L_0x025b
            i.s r1 = r0.f17385X
            if (r1 != 0) goto L_0x0255
            i.s r1 = new i.s
            r1.<init>((i.C1097x) r0, (android.content.Context) r3)
            r0.f17385X = r1
        L_0x0255:
            i.s r1 = r0.f17385X
            r1.i()
            goto L_0x0262
        L_0x025b:
            i.s r1 = r0.f17385X
            if (r1 == 0) goto L_0x0262
            r1.c()
        L_0x0262:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: i.C1097x.k(boolean, boolean):boolean");
    }

    public final void l(Window window) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        if (this.f17389l == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof C1091r)) {
                C1091r rVar = new C1091r(this, callback);
                this.f17390m = rVar;
                window.setCallback(rVar);
                V W8 = V.W(this.f17388k, (AttributeSet) null, f17361x0);
                Drawable R4 = W8.R(0);
                if (R4 != null) {
                    window.setBackgroundDrawable(R4);
                }
                W8.Z();
                this.f17389l = window;
                if (Build.VERSION.SDK_INT >= 33 && (onBackInvokedDispatcher = this.f17404u0) == null) {
                    if (!(onBackInvokedDispatcher == null || (onBackInvokedCallback = this.v0) == null)) {
                        C1090q.c(onBackInvokedDispatcher, onBackInvokedCallback);
                        this.v0 = null;
                    }
                    Object obj = this.j;
                    if (obj instanceof Activity) {
                        Activity activity = (Activity) obj;
                        if (activity.getWindow() != null) {
                            this.f17404u0 = C1090q.a(activity);
                            I();
                            return;
                        }
                    }
                    this.f17404u0 = null;
                    I();
                    return;
                }
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    public final boolean n(k kVar, MenuItem menuItem) {
        int i6;
        C1095v vVar;
        Window.Callback callback = this.f17389l.getCallback();
        if (callback != null && !this.Q) {
            k k2 = kVar.k();
            C1095v[] vVarArr = this.f17374L;
            if (vVarArr != null) {
                i6 = vVarArr.length;
            } else {
                i6 = 0;
            }
            int i9 = 0;
            while (true) {
                if (i9 < i6) {
                    vVar = vVarArr[i9];
                    if (vVar != null && vVar.f17350h == k2) {
                        break;
                    }
                    i9++;
                } else {
                    vVar = null;
                    break;
                }
            }
            if (vVar != null) {
                return callback.onMenuItemSelected(vVar.f17343a, menuItem);
            }
        }
        return false;
    }

    /* JADX INFO: finally extract failed */
    public final void o(int i6, C1095v vVar, k kVar) {
        if (kVar == null) {
            if (vVar == null && i6 >= 0) {
                C1095v[] vVarArr = this.f17374L;
                if (i6 < vVarArr.length) {
                    vVar = vVarArr[i6];
                }
            }
            if (vVar != null) {
                kVar = vVar.f17350h;
            }
        }
        if ((vVar == null || vVar.f17354m) && !this.Q) {
            C1091r rVar = this.f17390m;
            Window.Callback callback = this.f17389l.getCallback();
            rVar.getClass();
            try {
                rVar.f17335e = true;
                callback.onPanelClosed(i6, kVar);
                rVar.f17335e = false;
            } catch (Throwable th) {
                rVar.f17335e = false;
                throw th;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v67, resolved type: p.x} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v68, resolved type: p.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v69, resolved type: p.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v70, resolved type: androidx.appcompat.widget.AppCompatTextView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v71, resolved type: androidx.appcompat.widget.AppCompatImageButton} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v72, resolved type: p.z} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v73, resolved type: androidx.appcompat.widget.AppCompatSpinner} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v74, resolved type: p.w} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v75, resolved type: p.Y} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v76, resolved type: androidx.appcompat.widget.AppCompatImageView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v77, resolved type: p.o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v78, resolved type: androidx.appcompat.widget.AppCompatCheckBox} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v79, resolved type: androidx.appcompat.widget.AppCompatEditText} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v80, resolved type: androidx.appcompat.widget.AppCompatButton} */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r9v12, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r1v11, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r1v26 */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00ee, code lost:
        if (r10.equals("ImageButton") == false) goto L_0x0077;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        /*
            r8 = this;
            r9 = 3
            r0 = -1
            r1 = 4
            r2 = 0
            r3 = 1
            i.C r4 = r8.f17402t0
            if (r4 != 0) goto L_0x0044
            int[] r4 = h.C1014a.j
            android.content.Context r5 = r8.f17388k
            android.content.res.TypedArray r4 = r5.obtainStyledAttributes(r4)
            r6 = 116(0x74, float:1.63E-43)
            java.lang.String r6 = r4.getString(r6)
            r4.recycle()
            if (r6 != 0) goto L_0x0024
            i.C r4 = new i.C
            r4.<init>()
            r8.f17402t0 = r4
            goto L_0x0044
        L_0x0024:
            java.lang.ClassLoader r4 = r5.getClassLoader()     // Catch:{ all -> 0x003d }
            java.lang.Class r4 = r4.loadClass(r6)     // Catch:{ all -> 0x003d }
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch:{ all -> 0x003d }
            java.lang.reflect.Constructor r4 = r4.getDeclaredConstructor(r5)     // Catch:{ all -> 0x003d }
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x003d }
            java.lang.Object r4 = r4.newInstance(r5)     // Catch:{ all -> 0x003d }
            i.C r4 = (i.C1066C) r4     // Catch:{ all -> 0x003d }
            r8.f17402t0 = r4     // Catch:{ all -> 0x003d }
            goto L_0x0044
        L_0x003d:
            i.C r4 = new i.C
            r4.<init>()
            r8.f17402t0 = r4
        L_0x0044:
            i.C r4 = r8.f17402t0
            int r5 = p.i1.f21819a
            r4.getClass()
            int[] r5 = h.C1014a.f16802A
            android.content.res.TypedArray r5 = r11.obtainStyledAttributes(r12, r5, r2, r2)
            int r6 = r5.getResourceId(r1, r2)
            r5.recycle()
            if (r6 == 0) goto L_0x006b
            boolean r5 = r11 instanceof n.C1426c
            if (r5 == 0) goto L_0x0065
            r5 = r11
            n.c r5 = (n.C1426c) r5
            int r5 = r5.f20676a
            if (r5 == r6) goto L_0x006b
        L_0x0065:
            n.c r5 = new n.c
            r5.<init>(r11, r6)
            goto L_0x006c
        L_0x006b:
            r5 = r11
        L_0x006c:
            r10.getClass()
            r6 = 0
            int r7 = r10.hashCode()
            switch(r7) {
                case -1946472170: goto L_0x0115;
                case -1455429095: goto L_0x0109;
                case -1346021293: goto L_0x00fd;
                case -938935918: goto L_0x00f1;
                case -937446323: goto L_0x00e8;
                case -658531749: goto L_0x00dd;
                case -339785223: goto L_0x00d2;
                case 776382189: goto L_0x00c7;
                case 799298502: goto L_0x00bb;
                case 1125864064: goto L_0x00ae;
                case 1413872058: goto L_0x00a1;
                case 1601505219: goto L_0x0094;
                case 1666676343: goto L_0x0087;
                case 2001146706: goto L_0x007a;
                default: goto L_0x0077;
            }
        L_0x0077:
            r1 = -1
            goto L_0x0120
        L_0x007a:
            java.lang.String r1 = "Button"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x0083
            goto L_0x0077
        L_0x0083:
            r1 = 13
            goto L_0x0120
        L_0x0087:
            java.lang.String r1 = "EditText"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x0090
            goto L_0x0077
        L_0x0090:
            r1 = 12
            goto L_0x0120
        L_0x0094:
            java.lang.String r1 = "CheckBox"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x009d
            goto L_0x0077
        L_0x009d:
            r1 = 11
            goto L_0x0120
        L_0x00a1:
            java.lang.String r1 = "AutoCompleteTextView"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x00aa
            goto L_0x0077
        L_0x00aa:
            r1 = 10
            goto L_0x0120
        L_0x00ae:
            java.lang.String r1 = "ImageView"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x00b7
            goto L_0x0077
        L_0x00b7:
            r1 = 9
            goto L_0x0120
        L_0x00bb:
            java.lang.String r1 = "ToggleButton"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x00c4
            goto L_0x0077
        L_0x00c4:
            r1 = 8
            goto L_0x0120
        L_0x00c7:
            java.lang.String r1 = "RadioButton"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x00d0
            goto L_0x0077
        L_0x00d0:
            r1 = 7
            goto L_0x0120
        L_0x00d2:
            java.lang.String r1 = "Spinner"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x00db
            goto L_0x0077
        L_0x00db:
            r1 = 6
            goto L_0x0120
        L_0x00dd:
            java.lang.String r1 = "SeekBar"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x00e6
            goto L_0x0077
        L_0x00e6:
            r1 = 5
            goto L_0x0120
        L_0x00e8:
            java.lang.String r7 = "ImageButton"
            boolean r7 = r10.equals(r7)
            if (r7 != 0) goto L_0x0120
            goto L_0x0077
        L_0x00f1:
            java.lang.String r1 = "TextView"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x00fb
            goto L_0x0077
        L_0x00fb:
            r1 = 3
            goto L_0x0120
        L_0x00fd:
            java.lang.String r1 = "MultiAutoCompleteTextView"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x0107
            goto L_0x0077
        L_0x0107:
            r1 = 2
            goto L_0x0120
        L_0x0109:
            java.lang.String r1 = "CheckedTextView"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x0113
            goto L_0x0077
        L_0x0113:
            r1 = 1
            goto L_0x0120
        L_0x0115:
            java.lang.String r1 = "RatingBar"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x011f
            goto L_0x0077
        L_0x011f:
            r1 = 0
        L_0x0120:
            switch(r1) {
                case 0: goto L_0x016e;
                case 1: goto L_0x0168;
                case 2: goto L_0x0162;
                case 3: goto L_0x015d;
                case 4: goto L_0x0157;
                case 5: goto L_0x0151;
                case 6: goto L_0x014b;
                case 7: goto L_0x0146;
                case 8: goto L_0x0140;
                case 9: goto L_0x013a;
                case 10: goto L_0x0135;
                case 11: goto L_0x0130;
                case 12: goto L_0x012a;
                case 13: goto L_0x0125;
                default: goto L_0x0123;
            }
        L_0x0123:
            r1 = r6
            goto L_0x0173
        L_0x0125:
            androidx.appcompat.widget.AppCompatButton r1 = r4.b(r5, r12)
            goto L_0x0173
        L_0x012a:
            androidx.appcompat.widget.AppCompatEditText r1 = new androidx.appcompat.widget.AppCompatEditText
            r1.<init>(r5, r12)
            goto L_0x0173
        L_0x0130:
            androidx.appcompat.widget.AppCompatCheckBox r1 = r4.c(r5, r12)
            goto L_0x0173
        L_0x0135:
            p.o r1 = r4.a(r5, r12)
            goto L_0x0173
        L_0x013a:
            androidx.appcompat.widget.AppCompatImageView r1 = new androidx.appcompat.widget.AppCompatImageView
            r1.<init>(r5, r12)
            goto L_0x0173
        L_0x0140:
            p.Y r1 = new p.Y
            r1.<init>(r5, r12)
            goto L_0x0173
        L_0x0146:
            p.w r1 = r4.d(r5, r12)
            goto L_0x0173
        L_0x014b:
            androidx.appcompat.widget.AppCompatSpinner r1 = new androidx.appcompat.widget.AppCompatSpinner
            r1.<init>(r5, r12)
            goto L_0x0173
        L_0x0151:
            p.z r1 = new p.z
            r1.<init>(r5, r12)
            goto L_0x0173
        L_0x0157:
            androidx.appcompat.widget.AppCompatImageButton r1 = new androidx.appcompat.widget.AppCompatImageButton
            r1.<init>(r5, r12)
            goto L_0x0173
        L_0x015d:
            androidx.appcompat.widget.AppCompatTextView r1 = r4.e(r5, r12)
            goto L_0x0173
        L_0x0162:
            p.t r1 = new p.t
            r1.<init>(r5, r12)
            goto L_0x0173
        L_0x0168:
            p.p r1 = new p.p
            r1.<init>(r5, r12)
            goto L_0x0173
        L_0x016e:
            p.x r1 = new p.x
            r1.<init>(r5, r12)
        L_0x0173:
            if (r1 != 0) goto L_0x01c3
            if (r11 == r5) goto L_0x01c3
            java.lang.Object[] r11 = r4.f17228a
            java.lang.String r1 = "view"
            boolean r1 = r10.equals(r1)
            if (r1 == 0) goto L_0x0187
            java.lang.String r10 = "class"
            java.lang.String r10 = r12.getAttributeValue(r6, r10)
        L_0x0187:
            r11[r2] = r5     // Catch:{ Exception -> 0x01be, all -> 0x01a8 }
            r11[r3] = r12     // Catch:{ Exception -> 0x01be, all -> 0x01a8 }
            r1 = 46
            int r1 = r10.indexOf(r1)     // Catch:{ Exception -> 0x01be, all -> 0x01a8 }
            if (r0 != r1) goto L_0x01af
            r0 = 0
        L_0x0194:
            java.lang.String[] r1 = i.C1066C.f17226g     // Catch:{ Exception -> 0x01be, all -> 0x01a8 }
            if (r0 >= r9) goto L_0x01aa
            r1 = r1[r0]     // Catch:{ Exception -> 0x01be, all -> 0x01a8 }
            android.view.View r1 = r4.f(r5, r10, r1)     // Catch:{ Exception -> 0x01be, all -> 0x01a8 }
            if (r1 == 0) goto L_0x01a6
            r11[r2] = r6
            r11[r3] = r6
            r6 = r1
            goto L_0x01c2
        L_0x01a6:
            int r0 = r0 + r3
            goto L_0x0194
        L_0x01a8:
            r9 = move-exception
            goto L_0x01b9
        L_0x01aa:
            r11[r2] = r6
            r11[r3] = r6
            goto L_0x01c2
        L_0x01af:
            android.view.View r9 = r4.f(r5, r10, r6)     // Catch:{ Exception -> 0x01be, all -> 0x01a8 }
            r11[r2] = r6
            r11[r3] = r6
            r6 = r9
            goto L_0x01c2
        L_0x01b9:
            r11[r2] = r6
            r11[r3] = r6
            throw r9
        L_0x01be:
            r11[r2] = r6
            r11[r3] = r6
        L_0x01c2:
            r1 = r6
        L_0x01c3:
            if (r1 == 0) goto L_0x0234
            android.content.Context r9 = r1.getContext()
            boolean r10 = r9 instanceof android.content.ContextWrapper
            if (r10 == 0) goto L_0x01eb
            boolean r10 = r1.hasOnClickListeners()
            if (r10 != 0) goto L_0x01d4
            goto L_0x01eb
        L_0x01d4:
            int[] r10 = i.C1066C.f17222c
            android.content.res.TypedArray r9 = r9.obtainStyledAttributes(r12, r10)
            java.lang.String r10 = r9.getString(r2)
            if (r10 == 0) goto L_0x01e8
            i.B r11 = new i.B
            r11.<init>(r1, r10)
            r1.setOnClickListener(r11)
        L_0x01e8:
            r9.recycle()
        L_0x01eb:
            int r9 = android.os.Build.VERSION.SDK_INT
            r10 = 28
            if (r9 <= r10) goto L_0x01f2
            goto L_0x0234
        L_0x01f2:
            int[] r9 = i.C1066C.f17223d
            android.content.res.TypedArray r9 = r5.obtainStyledAttributes(r12, r9)
            boolean r10 = r9.hasValue(r2)
            if (r10 == 0) goto L_0x0205
            boolean r10 = r9.getBoolean(r2, r2)
            androidx.core.view.ViewCompat.c0(r1, r10)
        L_0x0205:
            r9.recycle()
            int[] r9 = i.C1066C.f17224e
            android.content.res.TypedArray r9 = r5.obtainStyledAttributes(r12, r9)
            boolean r10 = r9.hasValue(r2)
            if (r10 == 0) goto L_0x021b
            java.lang.String r10 = r9.getString(r2)
            androidx.core.view.ViewCompat.e0(r1, r10)
        L_0x021b:
            r9.recycle()
            int[] r9 = i.C1066C.f17225f
            android.content.res.TypedArray r9 = r5.obtainStyledAttributes(r12, r9)
            boolean r10 = r9.hasValue(r2)
            if (r10 == 0) goto L_0x0231
            boolean r10 = r9.getBoolean(r2, r2)
            androidx.core.view.ViewCompat.p0(r1, r10)
        L_0x0231:
            r9.recycle()
        L_0x0234:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i.C1097x.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    public final void p(k kVar) {
        C1533k kVar2;
        if (!this.f17373K) {
            this.f17373K = true;
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f17397r;
            actionBarOverlayLayout.k();
            ActionMenuView actionMenuView = ((d1) actionBarOverlayLayout.f6910e).f21772a.f7124a;
            if (!(actionMenuView == null || (kVar2 = actionMenuView.f6935t) == null)) {
                kVar2.c();
                C1523f fVar = kVar2.f21842u;
                if (fVar != null && fVar.b()) {
                    fVar.f21130i.dismiss();
                }
            }
            Window.Callback callback = this.f17389l.getCallback();
            if (callback != null && !this.Q) {
                callback.onPanelClosed(108, kVar);
            }
            this.f17373K = false;
        }
    }

    public final void q(C1095v vVar, boolean z9) {
        C1094u uVar;
        C1514a0 a0Var;
        if (z9 && vVar.f17343a == 0 && (a0Var = this.f17397r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) a0Var;
            actionBarOverlayLayout.k();
            if (((d1) actionBarOverlayLayout.f6910e).f21772a.p()) {
                p(vVar.f17350h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f17388k.getSystemService("window");
        if (!(windowManager == null || !vVar.f17354m || (uVar = vVar.f17347e) == null)) {
            windowManager.removeView(uVar);
            if (z9) {
                o(vVar.f17343a, vVar, (k) null);
            }
        }
        vVar.f17352k = false;
        vVar.f17353l = false;
        vVar.f17354m = false;
        vVar.f17348f = null;
        vVar.f17355n = true;
        if (this.f17375M == vVar) {
            this.f17375M = null;
        }
        if (vVar.f17343a == 0) {
            I();
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00ef, code lost:
        if (r7.c() != false) goto L_0x0110;
     */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean s(android.view.KeyEvent r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.j
            boolean r1 = r0 instanceof V.C0199i
            r2 = 1
            if (r1 != 0) goto L_0x000b
            boolean r0 = r0 instanceof i.C1099z
            if (r0 == 0) goto L_0x001a
        L_0x000b:
            android.view.Window r0 = r6.f17389l
            android.view.View r0 = r0.getDecorView()
            if (r0 == 0) goto L_0x001a
            boolean r0 = com.google.android.gms.internal.measurement.J1.e(r0, r7)
            if (r0 == 0) goto L_0x001a
            return r2
        L_0x001a:
            int r0 = r7.getKeyCode()
            r1 = 0
            r3 = 82
            if (r0 != r3) goto L_0x003d
            i.r r0 = r6.f17390m
            android.view.Window r4 = r6.f17389l
            android.view.Window$Callback r4 = r4.getCallback()
            r0.getClass()
            r0.f17334d = r2     // Catch:{ all -> 0x0039 }
            boolean r4 = r4.dispatchKeyEvent(r7)     // Catch:{ all -> 0x0039 }
            r0.f17334d = r1
            if (r4 == 0) goto L_0x003d
            return r2
        L_0x0039:
            r7 = move-exception
            r0.f17334d = r1
            throw r7
        L_0x003d:
            int r0 = r7.getKeyCode()
            int r4 = r7.getAction()
            r5 = 4
            if (r4 != 0) goto L_0x006f
            if (r0 == r5) goto L_0x0060
            if (r0 == r3) goto L_0x004d
            goto L_0x006c
        L_0x004d:
            int r0 = r7.getRepeatCount()
            if (r0 != 0) goto L_0x0132
            i.v r0 = r6.A(r1)
            boolean r1 = r0.f17354m
            if (r1 != 0) goto L_0x0132
            r6.G(r0, r7)
            goto L_0x0132
        L_0x0060:
            int r7 = r7.getFlags()
            r7 = r7 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L_0x0069
            goto L_0x006a
        L_0x0069:
            r2 = 0
        L_0x006a:
            r6.f17376N = r2
        L_0x006c:
            r2 = 0
            goto L_0x0132
        L_0x006f:
            if (r0 == r5) goto L_0x012c
            if (r0 == r3) goto L_0x0074
            goto L_0x006c
        L_0x0074:
            n.a r0 = r6.f17403u
            if (r0 == 0) goto L_0x007a
            goto L_0x0132
        L_0x007a:
            i.v r0 = r6.A(r1)
            p.a0 r3 = r6.f17397r
            android.content.Context r4 = r6.f17388k
            if (r3 == 0) goto L_0x00f2
            androidx.appcompat.widget.ActionBarOverlayLayout r3 = (androidx.appcompat.widget.ActionBarOverlayLayout) r3
            r3.k()
            p.b0 r3 = r3.f6910e
            p.d1 r3 = (p.d1) r3
            androidx.appcompat.widget.Toolbar r3 = r3.f21772a
            int r5 = r3.getVisibility()
            if (r5 != 0) goto L_0x00f2
            androidx.appcompat.widget.ActionMenuView r3 = r3.f7124a
            if (r3 == 0) goto L_0x00f2
            boolean r3 = r3.f6934s
            if (r3 == 0) goto L_0x00f2
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r4)
            boolean r3 = r3.hasPermanentMenuKey()
            if (r3 != 0) goto L_0x00f2
            p.a0 r3 = r6.f17397r
            androidx.appcompat.widget.ActionBarOverlayLayout r3 = (androidx.appcompat.widget.ActionBarOverlayLayout) r3
            r3.k()
            p.b0 r3 = r3.f6910e
            p.d1 r3 = (p.d1) r3
            androidx.appcompat.widget.Toolbar r3 = r3.f21772a
            boolean r3 = r3.p()
            if (r3 != 0) goto L_0x00d6
            boolean r3 = r6.Q
            if (r3 != 0) goto L_0x0112
            boolean r7 = r6.G(r0, r7)
            if (r7 == 0) goto L_0x0112
            p.a0 r7 = r6.f17397r
            androidx.appcompat.widget.ActionBarOverlayLayout r7 = (androidx.appcompat.widget.ActionBarOverlayLayout) r7
            r7.k()
            p.b0 r7 = r7.f6910e
            p.d1 r7 = (p.d1) r7
            androidx.appcompat.widget.Toolbar r7 = r7.f21772a
            boolean r7 = r7.v()
            goto L_0x0118
        L_0x00d6:
            p.a0 r7 = r6.f17397r
            androidx.appcompat.widget.ActionBarOverlayLayout r7 = (androidx.appcompat.widget.ActionBarOverlayLayout) r7
            r7.k()
            p.b0 r7 = r7.f6910e
            p.d1 r7 = (p.d1) r7
            androidx.appcompat.widget.Toolbar r7 = r7.f21772a
            androidx.appcompat.widget.ActionMenuView r7 = r7.f7124a
            if (r7 == 0) goto L_0x0112
            p.k r7 = r7.f6935t
            if (r7 == 0) goto L_0x0112
            boolean r7 = r7.c()
            if (r7 == 0) goto L_0x0112
            goto L_0x0110
        L_0x00f2:
            boolean r3 = r0.f17354m
            if (r3 != 0) goto L_0x0114
            boolean r5 = r0.f17353l
            if (r5 == 0) goto L_0x00fb
            goto L_0x0114
        L_0x00fb:
            boolean r3 = r0.f17352k
            if (r3 == 0) goto L_0x0112
            boolean r3 = r0.f17356o
            if (r3 == 0) goto L_0x010a
            r0.f17352k = r1
            boolean r3 = r6.G(r0, r7)
            goto L_0x010b
        L_0x010a:
            r3 = 1
        L_0x010b:
            if (r3 == 0) goto L_0x0112
            r6.E(r0, r7)
        L_0x0110:
            r7 = 1
            goto L_0x0118
        L_0x0112:
            r7 = 0
            goto L_0x0118
        L_0x0114:
            r6.q(r0, r2)
            r7 = r3
        L_0x0118:
            if (r7 == 0) goto L_0x0132
            android.content.Context r7 = r4.getApplicationContext()
            java.lang.String r0 = "audio"
            java.lang.Object r7 = r7.getSystemService(r0)
            android.media.AudioManager r7 = (android.media.AudioManager) r7
            if (r7 == 0) goto L_0x0132
            r7.playSoundEffect(r1)
            goto L_0x0132
        L_0x012c:
            boolean r7 = r6.D()
            if (r7 == 0) goto L_0x006c
        L_0x0132:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: i.C1097x.s(android.view.KeyEvent):boolean");
    }

    public final void t(int i6) {
        C1095v A9 = A(i6);
        if (A9.f17350h != null) {
            Bundle bundle = new Bundle();
            A9.f17350h.u(bundle);
            if (bundle.size() > 0) {
                A9.f17357p = bundle;
            }
            A9.f17350h.y();
            A9.f17350h.clear();
        }
        A9.f17356o = true;
        A9.f17355n = true;
        if ((i6 == 108 || i6 == 0) && this.f17397r != null) {
            C1095v A10 = A(0);
            A10.f17352k = false;
            G(A10, (KeyEvent) null);
        }
    }

    public final void u() {
        ViewGroup viewGroup;
        CharSequence charSequence;
        Context context;
        if (!this.f17408z) {
            int[] iArr = C1014a.j;
            Context context2 = this.f17388k;
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            if (obtainStyledAttributes.hasValue(117)) {
                if (obtainStyledAttributes.getBoolean(126, false)) {
                    f(1);
                } else if (obtainStyledAttributes.getBoolean(117, false)) {
                    f(108);
                }
                if (obtainStyledAttributes.getBoolean(118, false)) {
                    f(109);
                }
                if (obtainStyledAttributes.getBoolean(119, false)) {
                    f(10);
                }
                this.f17371I = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
                w();
                this.f17389l.getDecorView();
                LayoutInflater from = LayoutInflater.from(context2);
                if (this.f17372J) {
                    viewGroup = this.f17370H ? (ViewGroup) from.inflate(R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(R.layout.abc_screen_simple, (ViewGroup) null);
                } else if (this.f17371I) {
                    viewGroup = (ViewGroup) from.inflate(R.layout.abc_dialog_title_material, (ViewGroup) null);
                    this.f17369G = false;
                    this.f17368F = false;
                } else if (this.f17368F) {
                    TypedValue typedValue = new TypedValue();
                    context2.getTheme().resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        context = new C1426c(context2, typedValue.resourceId);
                    } else {
                        context = context2;
                    }
                    viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.abc_screen_toolbar, (ViewGroup) null);
                    C1514a0 a0Var = (C1514a0) viewGroup.findViewById(R.id.decor_content_parent);
                    this.f17397r = a0Var;
                    a0Var.setWindowCallback(this.f17389l.getCallback());
                    if (this.f17369G) {
                        ((ActionBarOverlayLayout) this.f17397r).j(109);
                    }
                    if (this.f17366D) {
                        ((ActionBarOverlayLayout) this.f17397r).j(2);
                    }
                    if (this.f17367E) {
                        ((ActionBarOverlayLayout) this.f17397r).j(5);
                    }
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    ViewCompat.m0(viewGroup, new C1868e(this, 27));
                    if (this.f17397r == null) {
                        this.f17364B = (TextView) viewGroup.findViewById(R.id.title);
                    }
                    boolean z9 = l1.f21858a;
                    try {
                        Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
                        if (!method.isAccessible()) {
                            method.setAccessible(true);
                        }
                        method.invoke(viewGroup, new Object[0]);
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    }
                    ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R.id.action_bar_activity_content);
                    ViewGroup viewGroup2 = (ViewGroup) this.f17389l.findViewById(16908290);
                    if (viewGroup2 != null) {
                        while (viewGroup2.getChildCount() > 0) {
                            View childAt = viewGroup2.getChildAt(0);
                            viewGroup2.removeViewAt(0);
                            contentFrameLayout.addView(childAt);
                        }
                        viewGroup2.setId(-1);
                        contentFrameLayout.setId(16908290);
                        if (viewGroup2 instanceof FrameLayout) {
                            ((FrameLayout) viewGroup2).setForeground((Drawable) null);
                        }
                    }
                    this.f17389l.setContentView(viewGroup);
                    contentFrameLayout.setAttachListener(new C1015a((Object) this));
                    this.f17363A = viewGroup;
                    Object obj = this.j;
                    if (obj instanceof Activity) {
                        charSequence = ((Activity) obj).getTitle();
                    } else {
                        charSequence = this.f17395q;
                    }
                    if (!TextUtils.isEmpty(charSequence)) {
                        C1514a0 a0Var2 = this.f17397r;
                        if (a0Var2 != null) {
                            a0Var2.setWindowTitle(charSequence);
                        } else {
                            A1 a12 = this.f17392o;
                            if (a12 != null) {
                                a12.D(charSequence);
                            } else {
                                TextView textView = this.f17364B;
                                if (textView != null) {
                                    textView.setText(charSequence);
                                }
                            }
                        }
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f17363A.findViewById(16908290);
                    View decorView = this.f17389l.getDecorView();
                    contentFrameLayout2.f7003g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    if (contentFrameLayout2.isLaidOut()) {
                        contentFrameLayout2.requestLayout();
                    }
                    TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(iArr);
                    obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
                    obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
                    if (obtainStyledAttributes2.hasValue(122)) {
                        obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(123)) {
                        obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
                    }
                    if (obtainStyledAttributes2.hasValue(120)) {
                        obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(121)) {
                        obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
                    }
                    obtainStyledAttributes2.recycle();
                    contentFrameLayout2.requestLayout();
                    this.f17408z = true;
                    C1095v A9 = A(0);
                    if (!this.Q && A9.f17350h == null) {
                        this.f17387Z |= 4096;
                        if (!this.f17386Y) {
                            ViewCompat.U(this.f17389l.getDecorView(), this.f17394p0);
                            this.f17386Y = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f17368F + ", windowActionBarOverlay: " + this.f17369G + ", android:windowIsFloating: " + this.f17371I + ", windowActionModeOverlay: " + this.f17370H + ", windowNoTitle: " + this.f17372J + " }");
            }
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0048, code lost:
        if (r6.f() != false) goto L_0x004a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v(o.k r6) {
        /*
            r5 = this;
            p.a0 r6 = r5.f17397r
            r0 = 1
            r1 = 0
            if (r6 == 0) goto L_0x00d3
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.k()
            p.b0 r6 = r6.f6910e
            p.d1 r6 = (p.d1) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f21772a
            int r2 = r6.getVisibility()
            if (r2 != 0) goto L_0x00d3
            androidx.appcompat.widget.ActionMenuView r6 = r6.f7124a
            if (r6 == 0) goto L_0x00d3
            boolean r6 = r6.f6934s
            if (r6 == 0) goto L_0x00d3
            android.content.Context r6 = r5.f17388k
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r6)
            boolean r6 = r6.hasPermanentMenuKey()
            if (r6 == 0) goto L_0x004a
            p.a0 r6 = r5.f17397r
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.k()
            p.b0 r6 = r6.f6910e
            p.d1 r6 = (p.d1) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f21772a
            androidx.appcompat.widget.ActionMenuView r6 = r6.f7124a
            if (r6 == 0) goto L_0x00d3
            p.k r6 = r6.f6935t
            if (r6 == 0) goto L_0x00d3
            p.h r2 = r6.f21843v
            if (r2 != 0) goto L_0x004a
            boolean r6 = r6.f()
            if (r6 == 0) goto L_0x00d3
        L_0x004a:
            android.view.Window r6 = r5.f17389l
            android.view.Window$Callback r6 = r6.getCallback()
            p.a0 r2 = r5.f17397r
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = (androidx.appcompat.widget.ActionBarOverlayLayout) r2
            r2.k()
            p.b0 r2 = r2.f6910e
            p.d1 r2 = (p.d1) r2
            androidx.appcompat.widget.Toolbar r2 = r2.f21772a
            boolean r2 = r2.p()
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 == 0) goto L_0x008c
            p.a0 r0 = r5.f17397r
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = (androidx.appcompat.widget.ActionBarOverlayLayout) r0
            r0.k()
            p.b0 r0 = r0.f6910e
            p.d1 r0 = (p.d1) r0
            androidx.appcompat.widget.Toolbar r0 = r0.f21772a
            androidx.appcompat.widget.ActionMenuView r0 = r0.f7124a
            if (r0 == 0) goto L_0x007e
            p.k r0 = r0.f6935t
            if (r0 == 0) goto L_0x007e
            boolean r0 = r0.c()
        L_0x007e:
            boolean r0 = r5.Q
            if (r0 != 0) goto L_0x00e0
            i.v r0 = r5.A(r1)
            o.k r0 = r0.f17350h
            r6.onPanelClosed(r3, r0)
            goto L_0x00e0
        L_0x008c:
            if (r6 == 0) goto L_0x00e0
            boolean r2 = r5.Q
            if (r2 != 0) goto L_0x00e0
            boolean r2 = r5.f17386Y
            if (r2 == 0) goto L_0x00a9
            int r2 = r5.f17387Z
            r0 = r0 & r2
            if (r0 == 0) goto L_0x00a9
            android.view.Window r0 = r5.f17389l
            android.view.View r0 = r0.getDecorView()
            i.m r2 = r5.f17394p0
            r0.removeCallbacks(r2)
            r2.run()
        L_0x00a9:
            i.v r0 = r5.A(r1)
            o.k r2 = r0.f17350h
            if (r2 == 0) goto L_0x00e0
            boolean r4 = r0.f17356o
            if (r4 != 0) goto L_0x00e0
            android.view.View r4 = r0.f17349g
            boolean r1 = r6.onPreparePanel(r1, r4, r2)
            if (r1 == 0) goto L_0x00e0
            o.k r0 = r0.f17350h
            r6.onMenuOpened(r3, r0)
            p.a0 r6 = r5.f17397r
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.k()
            p.b0 r6 = r6.f6910e
            p.d1 r6 = (p.d1) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f21772a
            r6.v()
            goto L_0x00e0
        L_0x00d3:
            i.v r6 = r5.A(r1)
            r6.f17355n = r0
            r5.q(r6, r1)
            r0 = 0
            r5.E(r6, r0)
        L_0x00e0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i.C1097x.v(o.k):void");
    }

    public final void w() {
        if (this.f17389l == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                l(((Activity) obj).getWindow());
            }
        }
        if (this.f17389l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final Context x() {
        Context context;
        B();
        A1 a12 = this.f17392o;
        if (a12 != null) {
            context = a12.n();
        } else {
            context = null;
        }
        if (context == null) {
            return this.f17388k;
        }
        return context;
    }

    public final C1093t y(Context context) {
        if (this.f17384W == null) {
            if (V.f16480e == null) {
                Context applicationContext = context.getApplicationContext();
                V.f16480e = new V(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f17384W = new C1092s(this, V.f16480e);
        }
        return this.f17384W;
    }

    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView((View) null, str, context, attributeSet);
    }
}
