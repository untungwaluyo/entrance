package io.sentry;

import I7.j;
import W6.c;
import android.animation.AnimatorSet;
import android.support.v4.media.session.h;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.bottomappbar.BottomAppBar;
import f.C0882a;
import f.b;
import g6.C1006w;
import h0.C1015a;
import i.C1068E;
import io.sentry.android.core.C1172m;
import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import k4.u0;
import kotlin.jvm.internal.k;
import n4.C1444b;
import o.i;
import org.json.JSONObject;
import p.C1539n;
import p.a1;
import q8.C1635a;
import q8.C1648n;
import q8.C1656v;
import r3.g;
import s0.C1686B;
import s0.C1690F;
import s0.C1709q;
import s0.y;
import t8.C1745c;
import u8.f;
import u8.p;
import u8.q;
import u8.r;
import u8.u;
import u8.v;
import y1.C1868e;
import y3.F;
import y3.G;

/* renamed from: io.sentry.v1  reason: case insensitive filesystem */
public final class C1261v1 implements C1258u1, AccessibilityViewCommand, F, i, g, b, v {

    /* renamed from: a  reason: collision with root package name */
    public final Object f19476a;

    public /* synthetic */ C1261v1(Object obj) {
        this.f19476a = obj;
    }

    public boolean a(View view) {
        int i6;
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f19476a;
        boolean z9 = false;
        if (!swipeDismissBehavior.v(view)) {
            return false;
        }
        if (ViewCompat.s(view) == 1) {
            z9 = true;
        }
        int i9 = swipeDismissBehavior.f13785d;
        if ((i9 != 0 || !z9) && (i9 != 1 || z9)) {
            i6 = view.getWidth();
        } else {
            i6 = -view.getWidth();
        }
        ViewCompat.N(view, i6);
        view.setAlpha(0.0f);
        return true;
    }

    public c b(C1255t1 t1Var, m2 m2Var) {
        u0.y(t1Var, "Scopes are required");
        u0.y(m2Var, "SentryOptions is required");
        String cacheDirPath = ((C1172m) this.f19476a).f18551a.getCacheDirPath();
        if (cacheDirPath == null || !h.c(cacheDirPath, m2Var.getLogger())) {
            m2Var.getLogger().h(S1.ERROR, "No cache dir path is defined in options.", new Object[0]);
            return null;
        }
        return new c(m2Var.getLogger(), cacheDirPath, new C1271z(t1Var, m2Var.getSerializer(), m2Var.getLogger(), m2Var.getFlushTimeoutMillis(), m2Var.getMaxQueueSize()), new File(cacheDirPath));
    }

    public WindowInsetsCompat c(View view, WindowInsetsCompat windowInsetsCompat, G g5) {
        boolean z9;
        BottomAppBar bottomAppBar = (BottomAppBar) this.f19476a;
        if (bottomAppBar.f13810y0) {
            bottomAppBar.f13794E0 = windowInsetsCompat.h();
        }
        boolean z10 = true;
        boolean z11 = false;
        if (bottomAppBar.z0) {
            if (bottomAppBar.f13796G0 != windowInsetsCompat.i()) {
                z9 = true;
            } else {
                z9 = false;
            }
            bottomAppBar.f13796G0 = windowInsetsCompat.i();
        } else {
            z9 = false;
        }
        if (bottomAppBar.f13790A0) {
            if (bottomAppBar.f13795F0 == windowInsetsCompat.j()) {
                z10 = false;
            }
            bottomAppBar.f13795F0 = windowInsetsCompat.j();
            z11 = z10;
        }
        if (z9 || z11) {
            AnimatorSet animatorSet = bottomAppBar.f13802p0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = bottomAppBar.f13801W;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            bottomAppBar.J();
            bottomAppBar.I();
        }
        return windowInsetsCompat;
    }

    public boolean d(C1656v vVar) {
        k.f(vVar, "url");
        return ((r) this.f19476a).d(vVar);
    }

    public void e(Object obj) {
        C1709q h5;
        C0882a aVar = (C0882a) obj;
        C1690F f9 = (C1690F) this.f19476a;
        C1686B b9 = (C1686B) f9.f22897C.pollFirst();
        if (b9 != null && (h5 = f9.f22910c.h(b9.f22891a)) != null) {
            h5.z(b9.f22892b, aVar.f15914a, aVar.f15915b);
        }
    }

    public j f() {
        return ((r) this.f19476a).f23598o;
    }

    public u g() {
        return ((r) this.f19476a).a();
    }

    public /* synthetic */ boolean h(String str, ILogger iLogger) {
        return h.c(str, iLogger);
    }

    public C1635a i() {
        return ((r) this.f19476a).f23593i;
    }

    public boolean j(p pVar) {
        return ((r) this.f19476a).j(pVar);
    }

    public JSONObject k() {
        FileInputStream fileInputStream;
        Throwable th;
        JSONObject jSONObject;
        Log.isLoggable("FirebaseCrashlytics", 3);
        FileInputStream fileInputStream2 = null;
        try {
            File file = (File) this.f19476a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    jSONObject = new JSONObject(h4.g.i(fileInputStream));
                    fileInputStream2 = fileInputStream;
                } catch (Exception unused) {
                    h4.g.b(fileInputStream);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    h4.g.b(fileInputStream);
                    throw th;
                }
            } else {
                Log.isLoggable("FirebaseCrashlytics", 2);
                jSONObject = null;
            }
            h4.g.b(fileInputStream2);
            return jSONObject;
        } catch (Exception unused2) {
            fileInputStream = null;
            h4.g.b(fileInputStream);
            return null;
        } catch (Throwable th3) {
            Throwable th4 = th3;
            fileInputStream = null;
            th = th4;
            h4.g.b(fileInputStream);
            throw th;
        }
    }

    public boolean n(o.k kVar, MenuItem menuItem) {
        boolean z9;
        boolean z10;
        C1539n nVar = ((ActionMenuView) this.f19476a).f6930A;
        if (nVar == null) {
            return false;
        }
        Toolbar toolbar = (Toolbar) ((C1006w) nVar).f16763a;
        Iterator it = ((CopyOnWriteArrayList) toolbar.f7111G.f464c).iterator();
        while (true) {
            if (it.hasNext()) {
                if (((y) it.next()).f23130a.o()) {
                    z9 = true;
                    break;
                }
            } else {
                z9 = false;
                break;
            }
        }
        if (z9) {
            z10 = true;
        } else {
            a1 a1Var = toolbar.f7113I;
            if (a1Var != null) {
                z10 = ((C1068E) ((C1868e) a1Var).f24377b).f17230c.f17331a.onMenuItemSelected(0, menuItem);
            } else {
                z10 = false;
            }
        }
        if (z10) {
            return true;
        }
        return false;
    }

    public boolean u() {
        return ((r) this.f19476a).f23594k.k();
    }

    public void v(o.k kVar) {
        i iVar = ((ActionMenuView) this.f19476a).f6937v;
        if (iVar != null) {
            iVar.v(kVar);
        }
    }

    public C1261v1(C1444b bVar) {
        this.f19476a = new File((File) bVar.f20837c, "com.crashlytics.settings.json");
    }

    public C1261v1(int i6, int i9, int i10, int i11, boolean z9, boolean z10, C1015a aVar) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        C1745c cVar = C1745c.f23373l;
        f fVar = f.f23527a;
        k.f(timeUnit, "timeUnit");
        k.f(cVar, "taskRunner");
        this.f19476a = new q(cVar, timeUnit, fVar, new C1648n(cVar, i6, i9, i10, i11, z9, z10, aVar));
    }

    public C1261v1(EditText editText) {
        this.f19476a = new C1219j1(editText);
    }
}
