package androidx.appcompat.app;

import F0.g;
import I.C0038g;
import I0.Y;
import K.e;
import K5.h;
import L.b;
import P0.a;
import R.f;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.internal.measurement.A1;
import i.C1068E;
import i.C1073J;
import i.C1081h;
import i.C1082i;
import i.C1085l;
import i.C1089p;
import i.C1097x;
import java.util.ArrayList;
import java.util.Objects;
import n.C1426c;
import p.i1;
import p.r;

public class AppCompatActivity extends FragmentActivity implements C1082i {

    /* renamed from: z  reason: collision with root package name */
    public C1097x f6843z;

    public AppCompatActivity() {
        ((h) this.f6827d.f3556c).F("androidx:appcompat", new a(this));
        j(new C1081h(this));
    }

    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l();
        C1097x xVar = (C1097x) p();
        xVar.u();
        ((ViewGroup) xVar.f17363A.findViewById(16908290)).addView(view, layoutParams);
        xVar.f17390m.a(xVar.f17389l.getCallback());
    }

    public final void attachBaseContext(Context context) {
        C1097x xVar = (C1097x) p();
        xVar.f17377O = true;
        int i6 = xVar.f17380S;
        if (i6 == -100) {
            i6 = C1085l.f17320b;
        }
        int C2 = xVar.C(context, i6);
        if (C1085l.b(context) && C1085l.b(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (C1085l.f17327i) {
                    try {
                        f fVar = C1085l.f17321c;
                        if (fVar == null) {
                            if (C1085l.f17322d == null) {
                                C1085l.f17322d = f.b(C0038g.e(context));
                            }
                            if (!C1085l.f17322d.f5012a.isEmpty()) {
                                C1085l.f17321c = C1085l.f17322d;
                            }
                        } else if (!fVar.equals(C1085l.f17322d)) {
                            f fVar2 = C1085l.f17321c;
                            C1085l.f17322d = fVar2;
                            C0038g.d(context, fVar2.f5012a.a());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (!C1085l.f17324f) {
                C1085l.f17319a.execute(new g(context, 2));
            }
        }
        f m4 = C1097x.m(context);
        Configuration configuration = null;
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(C1097x.r(context, C2, m4, (Configuration) null, false));
            } catch (IllegalStateException unused) {
            }
            super.attachBaseContext(context);
        }
        if (context instanceof C1426c) {
            try {
                ((C1426c) context).a(C1097x.r(context, C2, m4, (Configuration) null, false));
            } catch (IllegalStateException unused2) {
            }
            super.attachBaseContext(context);
        }
        if (C1097x.f17362y0) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (!configuration3.equals(configuration4)) {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configuration3.diff(configuration4) != 0) {
                    float f9 = configuration3.fontScale;
                    float f10 = configuration4.fontScale;
                    if (f9 != f10) {
                        configuration.fontScale = f10;
                    }
                    int i9 = configuration3.mcc;
                    int i10 = configuration4.mcc;
                    if (i9 != i10) {
                        configuration.mcc = i10;
                    }
                    int i11 = configuration3.mnc;
                    int i12 = configuration4.mnc;
                    if (i11 != i12) {
                        configuration.mnc = i12;
                    }
                    int i13 = Build.VERSION.SDK_INT;
                    if (i13 >= 24) {
                        C1089p.a(configuration3, configuration4, configuration);
                    } else if (!Objects.equals(configuration3.locale, configuration4.locale)) {
                        configuration.locale = configuration4.locale;
                    }
                    int i14 = configuration3.touchscreen;
                    int i15 = configuration4.touchscreen;
                    if (i14 != i15) {
                        configuration.touchscreen = i15;
                    }
                    int i16 = configuration3.keyboard;
                    int i17 = configuration4.keyboard;
                    if (i16 != i17) {
                        configuration.keyboard = i17;
                    }
                    int i18 = configuration3.keyboardHidden;
                    int i19 = configuration4.keyboardHidden;
                    if (i18 != i19) {
                        configuration.keyboardHidden = i19;
                    }
                    int i20 = configuration3.navigation;
                    int i21 = configuration4.navigation;
                    if (i20 != i21) {
                        configuration.navigation = i21;
                    }
                    int i22 = configuration3.navigationHidden;
                    int i23 = configuration4.navigationHidden;
                    if (i22 != i23) {
                        configuration.navigationHidden = i23;
                    }
                    int i24 = configuration3.orientation;
                    int i25 = configuration4.orientation;
                    if (i24 != i25) {
                        configuration.orientation = i25;
                    }
                    int i26 = configuration3.screenLayout & 15;
                    int i27 = configuration4.screenLayout & 15;
                    if (i26 != i27) {
                        configuration.screenLayout |= i27;
                    }
                    int i28 = configuration3.screenLayout & 192;
                    int i29 = configuration4.screenLayout & 192;
                    if (i28 != i29) {
                        configuration.screenLayout |= i29;
                    }
                    int i30 = configuration3.screenLayout & 48;
                    int i31 = configuration4.screenLayout & 48;
                    if (i30 != i31) {
                        configuration.screenLayout |= i31;
                    }
                    int i32 = configuration3.screenLayout & 768;
                    int i33 = configuration4.screenLayout & 768;
                    if (i32 != i33) {
                        configuration.screenLayout |= i33;
                    }
                    if (i13 >= 26) {
                        if ((configuration3.colorMode & 3) != (configuration4.colorMode & 3)) {
                            configuration.colorMode = configuration.colorMode | (configuration4.colorMode & 3);
                        }
                        if ((configuration3.colorMode & 12) != (configuration4.colorMode & 12)) {
                            configuration.colorMode = configuration.colorMode | (configuration4.colorMode & 12);
                        }
                    }
                    int i34 = configuration3.uiMode & 15;
                    int i35 = configuration4.uiMode & 15;
                    if (i34 != i35) {
                        configuration.uiMode |= i35;
                    }
                    int i36 = configuration3.uiMode & 48;
                    int i37 = configuration4.uiMode & 48;
                    if (i36 != i37) {
                        configuration.uiMode |= i37;
                    }
                    int i38 = configuration3.screenWidthDp;
                    int i39 = configuration4.screenWidthDp;
                    if (i38 != i39) {
                        configuration.screenWidthDp = i39;
                    }
                    int i40 = configuration3.screenHeightDp;
                    int i41 = configuration4.screenHeightDp;
                    if (i40 != i41) {
                        configuration.screenHeightDp = i41;
                    }
                    int i42 = configuration3.smallestScreenWidthDp;
                    int i43 = configuration4.smallestScreenWidthDp;
                    if (i42 != i43) {
                        configuration.smallestScreenWidthDp = i43;
                    }
                    int i44 = configuration3.densityDpi;
                    int i45 = configuration4.densityDpi;
                    if (i44 != i45) {
                        configuration.densityDpi = i45;
                    }
                }
            }
            Configuration r7 = C1097x.r(context, C2, m4, configuration, true);
            C1426c cVar = new C1426c(context, 2131886644);
            cVar.a(r7);
            try {
                if (context.getTheme() != null) {
                    b.l(cVar.getTheme());
                }
            } catch (NullPointerException unused3) {
            }
            context = cVar;
        }
        super.attachBaseContext(context);
    }

    public final void closeOptionsMenu() {
        C1097x xVar = (C1097x) p();
        xVar.B();
        A1 a12 = xVar.f17392o;
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (a12 == null || !a12.c()) {
            super.closeOptionsMenu();
        }
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        C1097x xVar = (C1097x) p();
        xVar.B();
        A1 a12 = xVar.f17392o;
        if (keyCode != 82 || a12 == null || !a12.z(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    public final View findViewById(int i6) {
        C1097x xVar = (C1097x) p();
        xVar.u();
        return xVar.f17389l.findViewById(i6);
    }

    public final MenuInflater getMenuInflater() {
        Context context;
        C1097x xVar = (C1097x) p();
        if (xVar.f17393p == null) {
            xVar.B();
            A1 a12 = xVar.f17392o;
            if (a12 != null) {
                context = a12.n();
            } else {
                context = xVar.f17388k;
            }
            xVar.f17393p = new n.h(context);
        }
        return xVar.f17393p;
    }

    public final Resources getResources() {
        int i6 = i1.f21819a;
        return super.getResources();
    }

    public final void invalidateOptionsMenu() {
        p().a();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C1097x xVar = (C1097x) p();
        if (xVar.f17368F && xVar.f17408z) {
            xVar.B();
            A1 a12 = xVar.f17392o;
            if (a12 != null) {
                a12.u();
            }
        }
        r a3 = r.a();
        Context context = xVar.f17388k;
        synchronized (a3) {
            a3.f21894a.l(context);
        }
        xVar.f17379R = new Configuration(xVar.f17388k.getResources().getConfiguration());
        xVar.k(false, false);
    }

    public final void onContentChanged() {
    }

    public void onDestroy() {
        super.onDestroy();
        p().d();
    }

    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i6, keyEvent);
        }
        return true;
    }

    public final boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        Intent a3;
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        C1097x xVar = (C1097x) p();
        xVar.B();
        A1 a12 = xVar.f17392o;
        if (menuItem.getItemId() != 16908332 || a12 == null || (a12.i() & 4) == 0 || (a3 = C0038g.a(this)) == null) {
            return false;
        }
        if (shouldUpRecreateTask(a3)) {
            ArrayList arrayList = new ArrayList();
            Intent a7 = C0038g.a(this);
            if (a7 == null) {
                a7 = C0038g.a(this);
            }
            if (a7 != null) {
                ComponentName component = a7.getComponent();
                if (component == null) {
                    component = a7.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                try {
                    Intent b9 = C0038g.b(this, component);
                    while (b9 != null) {
                        arrayList.add(size, b9);
                        b9 = C0038g.b(this, b9.getComponent());
                    }
                    arrayList.add(a7);
                } catch (PackageManager.NameNotFoundException e9) {
                    throw new IllegalArgumentException(e9);
                }
            }
            if (!arrayList.isEmpty()) {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                if (!e.n(this, intentArr, (Bundle) null)) {
                    Intent intent = new Intent(intentArr[intentArr.length - 1]);
                    intent.addFlags(268435456);
                    startActivity(intent);
                }
                try {
                    ActivityCompat.q(this);
                    return true;
                } catch (IllegalStateException unused) {
                    finish();
                    return true;
                }
            } else {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
            }
        } else {
            navigateUpTo(a3);
            return true;
        }
    }

    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((C1097x) p()).u();
    }

    public final void onPostResume() {
        super.onPostResume();
        C1097x xVar = (C1097x) p();
        xVar.B();
        A1 a12 = xVar.f17392o;
        if (a12 != null) {
            a12.C(true);
        }
    }

    public void onStart() {
        super.onStart();
        ((C1097x) p()).k(true, false);
    }

    public void onStop() {
        super.onStop();
        C1097x xVar = (C1097x) p();
        xVar.B();
        A1 a12 = xVar.f17392o;
        if (a12 != null) {
            a12.C(false);
        }
    }

    public final void onTitleChanged(CharSequence charSequence, int i6) {
        super.onTitleChanged(charSequence, i6);
        p().j(charSequence);
    }

    public final void openOptionsMenu() {
        C1097x xVar = (C1097x) p();
        xVar.B();
        A1 a12 = xVar.f17392o;
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (a12 == null || !a12.A()) {
            super.openOptionsMenu();
        }
    }

    public final C1085l p() {
        if (this.f6843z == null) {
            Y y8 = C1085l.f17319a;
            this.f6843z = new C1097x(this, (Window) null, this, this);
        }
        return this.f6843z;
    }

    public final void q(Toolbar toolbar) {
        CharSequence charSequence;
        C1097x xVar = (C1097x) p();
        if (xVar.j instanceof Activity) {
            xVar.B();
            A1 a12 = xVar.f17392o;
            if (!(a12 instanceof C1073J)) {
                xVar.f17393p = null;
                if (a12 != null) {
                    a12.v();
                }
                xVar.f17392o = null;
                Object obj = xVar.j;
                if (obj instanceof Activity) {
                    charSequence = ((Activity) obj).getTitle();
                } else {
                    charSequence = xVar.f17395q;
                }
                C1068E e9 = new C1068E(toolbar, charSequence, xVar.f17390m);
                xVar.f17392o = e9;
                xVar.f17390m.f17332b = e9.f17231d;
                toolbar.setBackInvokedCallbackEnabled(true);
                xVar.a();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    public final void setContentView(int i6) {
        l();
        p().g(i6);
    }

    public final void setTheme(int i6) {
        super.setTheme(i6);
        ((C1097x) p()).f17381T = i6;
    }

    public void setContentView(View view) {
        l();
        p().h(view);
    }

    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l();
        p().i(view, layoutParams);
    }
}
