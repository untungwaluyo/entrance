package d1;

import N7.j;
import U3.b;
import c1.C0445n;
import c1.G;
import c1.K;
import c1.w;
import f8.C0952h;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.jvm.internal.k;

public abstract class F {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f15577a = 0;

    static {
        k.e(G.c("WorkerWrapper"), "tagWithPrefix(\"WorkerWrapper\")");
    }

    public static final Object a(b bVar, w wVar, j jVar) {
        try {
            if (bVar.isDone()) {
                return b(bVar);
            }
            C0952h hVar = new C0952h(1, K.p(jVar));
            hVar.u();
            bVar.b(new j(bVar, hVar, 0), C0445n.f9039a);
            hVar.w(new C0.b((Object) wVar, (Object) bVar, 2));
            return hVar.t();
        } catch (ExecutionException e9) {
            Throwable cause = e9.getCause();
            k.c(cause);
            throw cause;
        }
    }

    public static final Object b(Future future) {
        Object obj;
        boolean z9 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z9 = true;
            } catch (Throwable th) {
                if (z9) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z9) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }
}
