package H2;

import E2.q;
import F2.d;
import K5.h;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.I1;
import f3.C0933j;
import io.sentry.internal.debugmeta.c;

public final class z extends s {

    /* renamed from: b  reason: collision with root package name */
    public final C0933j f1977b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1978c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f1979d;

    public z(int i6, C0933j jVar) {
        super(i6);
        this.f1977b = jVar;
    }

    public final boolean a(o oVar) {
        switch (this.f1978c) {
            case 0:
                ((w) this.f1979d).f1967a.getClass();
                return true;
            default:
                if (((w) oVar.f1938l.get((g) this.f1979d)) != null) {
                    return true;
                }
                return false;
        }
    }

    public final d[] b(o oVar) {
        switch (this.f1978c) {
            case 0:
                ((w) this.f1979d).f1967a.getClass();
                return null;
            default:
                w wVar = (w) oVar.f1938l.get((g) this.f1979d);
                return null;
        }
    }

    public final void c(Status status) {
        this.f1977b.b(new G2.d(status));
    }

    public final void d(RuntimeException runtimeException) {
        this.f1977b.b(runtimeException);
    }

    public final void e(o oVar) {
        try {
            h(oVar);
        } catch (DeadObjectException e9) {
            c(s.g(e9));
            throw e9;
        } catch (RemoteException e10) {
            c(s.g(e10));
        } catch (RuntimeException e11) {
            this.f1977b.b(e11);
        }
    }

    public final /* bridge */ /* synthetic */ void f(c cVar, boolean z9) {
        int i6 = this.f1978c;
    }

    public final void h(o oVar) {
        switch (this.f1978c) {
            case 0:
                c cVar = ((w) this.f1979d).f1967a;
                ((h) ((q) cVar.f18996c).f986b).q(oVar.f1935h, this.f1977b);
                g gVar = (g) ((i) ((w) this.f1979d).f1967a.f18995b).f1922b;
                if (gVar != null) {
                    oVar.f1938l.put(gVar, (w) this.f1979d);
                    return;
                }
                return;
            default:
                w wVar = (w) oVar.f1938l.remove((g) this.f1979d);
                C0933j jVar = this.f1977b;
                if (wVar != null) {
                    ((I1) ((q) wVar.f1968b.f24377b).f987c).q(oVar.f1935h, jVar);
                    i iVar = (i) wVar.f1967a.f18995b;
                    iVar.f1921a = null;
                    iVar.f1922b = null;
                    return;
                }
                jVar.c(Boolean.FALSE);
                return;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public z(g gVar, C0933j jVar) {
        this(4, jVar);
        this.f1978c = 1;
        this.f1979d = gVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public z(w wVar, C0933j jVar) {
        this(3, jVar);
        this.f1978c = 0;
        this.f1979d = wVar;
    }

    private final /* bridge */ /* synthetic */ void i(c cVar, boolean z9) {
    }

    private final /* bridge */ /* synthetic */ void j(c cVar, boolean z9) {
    }
}
