package H2;

import F2.d;
import G3.h;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import f3.C0933j;
import io.sentry.internal.debugmeta.c;
import java.util.Map;

public final class A extends s {

    /* renamed from: b  reason: collision with root package name */
    public final h f1883b;

    /* renamed from: c  reason: collision with root package name */
    public final C0933j f1884c;

    /* renamed from: d  reason: collision with root package name */
    public final C0028a f1885d;

    public A(int i6, h hVar, C0933j jVar, C0028a aVar) {
        super(i6);
        this.f1884c = jVar;
        this.f1883b = hVar;
        this.f1885d = aVar;
        if (i6 == 2 && hVar.f1424b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    public final boolean a(o oVar) {
        return this.f1883b.f1424b;
    }

    public final d[] b(o oVar) {
        return (d[]) this.f1883b.f1426d;
    }

    public final void c(Status status) {
        G2.d dVar;
        this.f1885d.getClass();
        if (status.f13189c != null) {
            dVar = new G2.d(status);
        } else {
            dVar = new G2.d(status);
        }
        this.f1884c.b(dVar);
    }

    public final void d(RuntimeException runtimeException) {
        this.f1884c.b(runtimeException);
    }

    public final void e(o oVar) {
        C0933j jVar = this.f1884c;
        try {
            h hVar = this.f1883b;
            ((k) ((h) hVar.f1427e).f1426d).q(oVar.f1935h, jVar);
        } catch (DeadObjectException e9) {
            throw e9;
        } catch (RemoteException e10) {
            c(s.g(e10));
        } catch (RuntimeException e11) {
            jVar.b(e11);
        }
    }

    public final void f(c cVar, boolean z9) {
        Boolean valueOf = Boolean.valueOf(z9);
        C0933j jVar = this.f1884c;
        ((Map) cVar.f18996c).put(jVar, valueOf);
        jVar.f16151a.a(new c(16, cVar, jVar, false));
    }
}
