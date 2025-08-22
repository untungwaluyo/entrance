package d;

import H7.g;
import I0.C0055l;
import I7.j;
import R.a;
import V3.b;
import android.content.Intent;
import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0316o;
import androidx.lifecycle.C0322v;
import androidx.lifecycle.C0324x;
import id.masook.masookpersonal.ui.auth.LoginActivity;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.SuccessBuatSandiBaruActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import m6.k;
import s0.C1689E;

public final class y {

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f15527a;

    /* renamed from: b  reason: collision with root package name */
    public final j f15528b = new j();

    /* renamed from: c  reason: collision with root package name */
    public k f15529c;

    /* renamed from: d  reason: collision with root package name */
    public final OnBackInvokedCallback f15530d;

    /* renamed from: e  reason: collision with root package name */
    public OnBackInvokedDispatcher f15531e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f15532f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f15533g;

    public y(Runnable runnable) {
        OnBackInvokedCallback onBackInvokedCallback;
        this.f15527a = runnable;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33) {
            if (i6 >= 34) {
                onBackInvokedCallback = new v(new s(this, 0), new s(this, 1), new t(this, 0), new t(this, 1));
            } else {
                onBackInvokedCallback = new u(new t(this, 2), 0);
            }
            this.f15530d = onBackInvokedCallback;
        }
    }

    public final void a(C0322v vVar, k kVar) {
        kotlin.jvm.internal.k.f(kVar, "onBackPressedCallback");
        C0324x h5 = vVar.h();
        if (h5.f7642d != C0316o.f7626a) {
            kVar.f20605b.add(new w(this, h5, kVar));
            e();
            kVar.f20606c = new C0055l(0, this, y.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 2);
        }
    }

    public final void b() {
        Object obj;
        if (this.f15529c == null) {
            j jVar = this.f15528b;
            ListIterator listIterator = jVar.listIterator(jVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (((k) obj).f20604a) {
                    break;
                }
            }
            k kVar = (k) obj;
        }
        this.f15529c = null;
    }

    public final void c() {
        Object obj;
        k kVar = this.f15529c;
        if (kVar == null) {
            j jVar = this.f15528b;
            ListIterator listIterator = jVar.listIterator(jVar.a());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (((k) obj).f20604a) {
                    break;
                }
            }
            kVar = (k) obj;
        }
        this.f15529c = null;
        if (kVar != null) {
            switch (kVar.f20607d) {
                case 0:
                    SuccessBuatSandiBaruActivity successBuatSandiBaruActivity = (SuccessBuatSandiBaruActivity) kVar.f20608e;
                    Intent f9 = b.f(successBuatSandiBaruActivity, LoginActivity.class, new g[0]);
                    f9.addFlags(32768);
                    f9.addFlags(268435456);
                    successBuatSandiBaruActivity.startActivity(f9);
                    return;
                default:
                    C1689E e9 = (C1689E) kVar.f20608e;
                    e9.y(true);
                    if (e9.f22915h.f20604a) {
                        e9.N();
                        return;
                    } else {
                        e9.f22914g.c();
                        return;
                    }
            }
        } else {
            this.f15527a.run();
        }
    }

    public final void d(boolean z9) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f15531e;
        OnBackInvokedCallback onBackInvokedCallback = this.f15530d;
        if (onBackInvokedDispatcher != null && onBackInvokedCallback != null) {
            if (z9 && !this.f15532f) {
                a.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f15532f = true;
            } else if (!z9 && this.f15532f) {
                a.d(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f15532f = false;
            }
        }
    }

    public final void e() {
        boolean z9 = this.f15533g;
        j jVar = this.f15528b;
        boolean z10 = false;
        if (!(jVar instanceof Collection) || !jVar.isEmpty()) {
            Iterator it = jVar.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((k) it.next()).f20604a) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.f15533g = z10;
        if (z10 != z9 && Build.VERSION.SDK_INT >= 33) {
            d(z10);
        }
    }
}
