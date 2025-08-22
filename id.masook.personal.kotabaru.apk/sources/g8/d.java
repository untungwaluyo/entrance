package g8;

import L7.i;
import android.os.Handler;
import android.os.Looper;
import f8.C0944A;
import f8.C0952h;
import f8.C0966w;
import f8.F;
import f8.H;
import f8.i0;
import f8.o0;
import f8.r;
import java.util.concurrent.CancellationException;
import k8.C1375b;
import k8.o;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import m8.e;

public final class d extends r implements C0944A {

    /* renamed from: c  reason: collision with root package name */
    public final Handler f16799c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f16800d;

    /* renamed from: e  reason: collision with root package name */
    public final d f16801e;

    public d(Handler handler, boolean z9) {
        d dVar;
        this.f16799c = handler;
        this.f16800d = z9;
        if (z9) {
            dVar = this;
        } else {
            dVar = new d(handler, true);
        }
        this.f16801e = dVar;
    }

    public final H e(long j, o0 o0Var, i iVar) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f16799c.postDelayed(o0Var, j)) {
            return new C1013c(this, o0Var);
        }
        q0(iVar, o0Var);
        return i0.f16251a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (dVar.f16799c == this.f16799c && dVar.f16800d == this.f16800d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int identityHashCode = System.identityHashCode(this.f16799c);
        if (this.f16800d) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return identityHashCode ^ i6;
    }

    public final void n(long j, C0952h hVar) {
        B5.d dVar = new B5.d((Object) hVar, (Object) this, 17);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f16799c.postDelayed(dVar, j)) {
            hVar.w(new K5.d(this, dVar, 10));
        } else {
            q0(hVar.f16248e, dVar);
        }
    }

    public final boolean n0(i iVar) {
        if (!this.f16800d || !k.a(Looper.myLooper(), this.f16799c.getLooper())) {
            return true;
        }
        return false;
    }

    public r p0(int i6) {
        C1375b.a(1);
        return this;
    }

    public final void q0(i iVar, Runnable runnable) {
        C0966w.f(iVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        e eVar = F.f16199a;
        m8.d.f20640c.x(iVar, runnable);
    }

    public final String toString() {
        String str;
        d dVar;
        e eVar = F.f16199a;
        d dVar2 = o.f20302a;
        if (this == dVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar2.f16801e;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            if (this == dVar) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str != null) {
            return str;
        }
        String handler = this.f16799c.toString();
        if (this.f16800d) {
            return j.f(handler, ".immediate");
        }
        return handler;
    }

    public final void x(i iVar, Runnable runnable) {
        if (!this.f16799c.post(runnable)) {
            q0(iVar, runnable);
        }
    }
}
