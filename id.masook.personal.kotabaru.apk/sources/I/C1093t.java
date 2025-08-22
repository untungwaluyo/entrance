package i;

import O.a;
import R.c;
import W1.r;
import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import java.util.HashSet;
import s0.P;
import u.i;

/* renamed from: i.t  reason: case insensitive filesystem */
public abstract class C1093t {

    /* renamed from: a  reason: collision with root package name */
    public Object f17340a;

    /* renamed from: b  reason: collision with root package name */
    public Object f17341b;

    public C1093t(Context context) {
        this.f17340a = context;
    }

    public void c() {
        r rVar = (r) this.f17340a;
        if (rVar != null) {
            try {
                ((C1097x) this.f17341b).f17388k.unregisterReceiver(rVar);
            } catch (IllegalArgumentException unused) {
            }
            this.f17340a = null;
        }
    }

    public void d() {
        P p5 = (P) this.f17340a;
        HashSet hashSet = p5.f22985e;
        if (hashSet.remove((c) this.f17341b) && hashSet.isEmpty()) {
            p5.b();
        }
    }

    public abstract IntentFilter e();

    public abstract int f();

    public MenuItem g(MenuItem menuItem) {
        if (!(menuItem instanceof a)) {
            return menuItem;
        }
        a aVar = (a) menuItem;
        if (((i) this.f17341b) == null) {
            this.f17341b = new i(0);
        }
        MenuItem menuItem2 = (MenuItem) ((i) this.f17341b).get(aVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        o.r rVar = new o.r((Context) this.f17340a, aVar);
        ((i) this.f17341b).put(aVar, rVar);
        return rVar;
    }

    public abstract void h();

    public void i() {
        c();
        IntentFilter e9 = e();
        if (e9.countActions() != 0) {
            if (((r) this.f17340a) == null) {
                this.f17340a = new r(this, 1);
            }
            ((C1097x) this.f17341b).f17388k.registerReceiver((r) this.f17340a, e9);
        }
    }

    public C1093t(P p5, c cVar) {
        this.f17340a = p5;
        this.f17341b = cVar;
    }

    public C1093t(C1097x xVar) {
        this.f17341b = xVar;
    }
}
