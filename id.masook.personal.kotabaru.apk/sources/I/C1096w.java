package i;

import G7.a;
import V.C0204n;
import V.Q;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import dagger.android.support.DaggerAppCompatActivity;
import f.C0882a;
import f.b;
import h0.C1015a;
import io.sentry.transport.o;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import o.C;
import o.e;
import o.i;
import o.k;
import o.v;
import p.C1533k;
import p.C1557w0;
import p2.l;
import p2.m;
import p2.q;
import q2.C1608e;
import q2.C1610g;
import r2.C1669a;
import r8.C1682d;
import s0.C1686B;
import s0.C1690F;
import s0.C1709q;
import s0.y;
import v2.C1794i;
import v2.C1796k;
import y3.s;

/* renamed from: i.w  reason: case insensitive filesystem */
public final class C1096w implements v, Q, C1557w0, i, b, C0204n {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17358a;

    /* renamed from: b  reason: collision with root package name */
    public Object f17359b;

    public /* synthetic */ C1096w(Object obj, int i6) {
        this.f17358a = i6;
        this.f17359b = obj;
    }

    public o a() {
        Context context = (Context) this.f17359b;
        if (context != null) {
            o oVar = new o();
            oVar.f19445b = C1669a.a(l.f22170a);
            C1608e eVar = new C1608e(context, 3);
            oVar.f19446c = eVar;
            oVar.f19447d = C1669a.a(new C1610g(eVar, new C1608e(eVar, 0), 0));
            C1608e eVar2 = (C1608e) oVar.f19446c;
            oVar.f19448e = new C1608e(eVar2, 2);
            a a3 = C1669a.a(new C1610g((C1608e) oVar.f19448e, C1669a.a(new C1608e(eVar2, 1)), 1));
            oVar.f19449f = a3;
            m mVar = new m(1);
            C1608e eVar3 = (C1608e) oVar.f19446c;
            q qVar = new q(eVar3, a3, mVar, 1);
            a aVar = (a) oVar.f19445b;
            a aVar2 = (a) oVar.f19447d;
            oVar.f19450g = C1669a.a(new q(new u2.b(aVar, aVar2, qVar, a3, a3), new C1794i(eVar3, aVar2, a3, qVar, aVar, a3, a3), new C1796k(aVar, a3, qVar, a3), 0));
            return oVar;
        }
        throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
    }

    public void b(k kVar, boolean z9) {
        boolean z10;
        int i6;
        C1095v vVar;
        switch (this.f17358a) {
            case 0:
                k k2 = kVar.k();
                int i9 = 0;
                if (k2 != kVar) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    kVar = k2;
                }
                C1097x xVar = (C1097x) this.f17359b;
                C1095v[] vVarArr = xVar.f17374L;
                if (vVarArr != null) {
                    i6 = vVarArr.length;
                } else {
                    i6 = 0;
                }
                while (true) {
                    if (i9 >= i6) {
                        vVar = null;
                    } else {
                        vVar = vVarArr[i9];
                        if (vVar == null || vVar.f17350h != kVar) {
                            i9++;
                        }
                    }
                }
                if (vVar == null) {
                    return;
                }
                if (z10) {
                    xVar.o(vVar.f17343a, vVar, k2);
                    xVar.q(vVar, true);
                    return;
                }
                xVar.q(vVar, z9);
                return;
            default:
                if (kVar instanceof C) {
                    ((C) kVar).f21000z.k().c(false);
                }
                v vVar2 = ((C1533k) this.f17359b).f21827e;
                if (vVar2 != null) {
                    vVar2.b(kVar, z9);
                    return;
                }
                return;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: o.d} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(o.k r11, o.m r12) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f17359b
            o.e r0 = (o.e) r0
            android.os.Handler r1 = r0.f21024f
            r2 = 0
            r1.removeCallbacksAndMessages(r2)
            java.util.ArrayList r1 = r0.f21026h
            int r3 = r1.size()
            r4 = 0
        L_0x0011:
            r5 = -1
            if (r4 >= r3) goto L_0x0022
            java.lang.Object r6 = r1.get(r4)
            o.d r6 = (o.d) r6
            o.k r6 = r6.f21018b
            if (r11 != r6) goto L_0x001f
            goto L_0x0023
        L_0x001f:
            int r4 = r4 + 1
            goto L_0x0011
        L_0x0022:
            r4 = -1
        L_0x0023:
            if (r4 != r5) goto L_0x0026
            return
        L_0x0026:
            int r4 = r4 + 1
            int r3 = r1.size()
            if (r4 >= r3) goto L_0x0035
            java.lang.Object r1 = r1.get(r4)
            r2 = r1
            o.d r2 = (o.d) r2
        L_0x0035:
            r5 = r2
            I0.N r1 = new I0.N
            r8 = 13
            r9 = 0
            r3 = r1
            r4 = r10
            r6 = r12
            r7 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9)
            long r2 = android.os.SystemClock.uptimeMillis()
            r4 = 200(0xc8, double:9.9E-322)
            long r2 = r2 + r4
            android.os.Handler r12 = r0.f21024f
            r12.postAtTime(r1, r11, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i.C1096w.d(o.k, o.m):void");
    }

    public void e(Object obj) {
        C1709q h5;
        C0882a aVar = (C0882a) obj;
        C1690F f9 = (C1690F) this.f17359b;
        C1686B b9 = (C1686B) f9.f22897C.pollFirst();
        if (b9 != null && (h5 = f9.f22910c.h(b9.f22891a)) != null) {
            h5.z(b9.f22892b, aVar.f15914a, aVar.f15915b);
        }
    }

    public boolean i(k kVar) {
        Window.Callback callback;
        switch (this.f17358a) {
            case 0:
                if (kVar != kVar.k()) {
                    return true;
                }
                C1097x xVar = (C1097x) this.f17359b;
                if (!xVar.f17368F || (callback = xVar.f17389l.getCallback()) == null || xVar.Q) {
                    return true;
                }
                callback.onMenuOpened(108, kVar);
                return true;
            default:
                C1533k kVar2 = (C1533k) this.f17359b;
                if (kVar == kVar2.f21825c) {
                    return false;
                }
                kVar2.f21845y = ((C) kVar).f20999A.f21086a;
                v vVar = kVar2.f21827e;
                if (vVar != null) {
                    return vVar.i(kVar);
                }
                return false;
        }
    }

    public WindowInsetsCompat l(View view, WindowInsetsCompat windowInsetsCompat) {
        int i6;
        NavigationView navigationView = (NavigationView) this.f17359b;
        if (navigationView.f24507b == null) {
            navigationView.f24507b = new Rect();
        }
        navigationView.f24507b.set(windowInsetsCompat.i(), windowInsetsCompat.k(), windowInsetsCompat.j(), windowInsetsCompat.h());
        s sVar = navigationView.f14098i;
        sVar.getClass();
        int k2 = windowInsetsCompat.k();
        boolean z9 = false;
        if (sVar.f24505z != k2) {
            sVar.f24505z = k2;
            if (sVar.f24483b.getChildCount() <= 0 && sVar.x) {
                i6 = sVar.f24505z;
            } else {
                i6 = 0;
            }
            NavigationMenuView navigationMenuView = sVar.f24482a;
            navigationMenuView.setPadding(0, i6, 0, navigationMenuView.getPaddingBottom());
        }
        NavigationMenuView navigationMenuView2 = sVar.f24482a;
        navigationMenuView2.setPadding(0, navigationMenuView2.getPaddingTop(), 0, windowInsetsCompat.h());
        ViewCompat.d(sVar.f24483b, windowInsetsCompat);
        if (!windowInsetsCompat.l() || navigationView.f24506a == null) {
            z9 = true;
        }
        navigationView.setWillNotDraw(z9);
        ViewCompat.T(navigationView);
        return windowInsetsCompat.c();
    }

    public boolean n(k kVar, MenuItem menuItem) {
        C1015a aVar = ((Toolbar) this.f17359b).f7119O;
        return false;
    }

    public void o(k kVar, o.m mVar) {
        ((e) this.f17359b).f21024f.removeCallbacksAndMessages(kVar);
    }

    public void v(k kVar) {
        Toolbar toolbar = (Toolbar) this.f17359b;
        C1533k kVar2 = toolbar.f7124a.f6935t;
        if (kVar2 == null || !kVar2.f()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.f7111G.f464c).iterator();
            while (it.hasNext()) {
                ((y) it.next()).f23130a.s();
            }
        }
        C1015a aVar = toolbar.f7119O;
        if (aVar != null) {
            aVar.v(kVar);
        }
    }

    public C1096w(int i6) {
        this.f17358a = i6;
        switch (i6) {
            case 9:
                return;
            default:
                Looper mainLooper = Looper.getMainLooper();
                kotlin.jvm.internal.k.e(mainLooper, "getMainLooper()");
                this.f17359b = new Handler(mainLooper);
                return;
        }
    }

    public C1096w(DaggerAppCompatActivity daggerAppCompatActivity) {
        this.f17358a = 10;
        Object systemService = daggerAppCompatActivity.getSystemService("window");
        if (systemService != null) {
            this.f17359b = ((WindowManager) systemService).getDefaultDisplay();
            return;
        }
        throw new ClassCastException("null cannot be cast to non-null type android.view.WindowManager");
    }

    public C1096w(boolean z9) {
        this.f17358a = 3;
        this.f17359b = new AtomicBoolean(z9);
    }

    public C1096w(C1682d dVar) {
        this.f17358a = 13;
        this.f17359b = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), dVar);
    }
}
