package h1;

import L7.d;
import L7.j;
import android.net.ConnectivityManager;
import c1.C0436e;
import i1.e;
import i8.C1132c;
import kotlin.jvm.internal.k;
import l1.q;

/* renamed from: h1.g  reason: case insensitive filesystem */
public final class C1032g implements e {

    /* renamed from: a  reason: collision with root package name */
    public final ConnectivityManager f16882a;

    public C1032g(ConnectivityManager connectivityManager) {
        this.f16882a = connectivityManager;
    }

    public final C1132c a(C0436e eVar) {
        k.f(eVar, "constraints");
        return new C1132c(new C1031f(eVar, this, (d) null), j.f3822a, -2, h8.d.f17158a);
    }

    public final boolean b(q qVar) {
        k.f(qVar, "workSpec");
        if (qVar.j.f9019b.f20521a != null) {
            return true;
        }
        return false;
    }

    public final boolean c(q qVar) {
        if (!b(qVar)) {
            return false;
        }
        throw new IllegalStateException("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
    }
}
