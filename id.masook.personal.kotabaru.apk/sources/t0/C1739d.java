package t0;

import android.util.Log;
import kotlin.jvm.internal.k;
import s0.C1709q;

/* renamed from: t0.d  reason: case insensitive filesystem */
public abstract class C1739d {

    /* renamed from: a  reason: collision with root package name */
    public static final C1738c f23340a = C1738c.f23339a;

    public static C1738c a(C1709q qVar) {
        while (qVar != null) {
            if (qVar.v()) {
                qVar.p();
            }
            qVar = qVar.f23109v;
        }
        return f23340a;
    }

    public static void b(C1736a aVar) {
        if (Log.isLoggable("FragmentManager", 3)) {
            aVar.f23333a.getClass();
        }
    }

    public static final void c(C1709q qVar, String str) {
        k.f(qVar, "fragment");
        k.f(str, "previousFragmentId");
        b(new C1736a(qVar, "Attempting to reuse fragment " + qVar + " with previous ID " + str));
        a(qVar).getClass();
    }
}
