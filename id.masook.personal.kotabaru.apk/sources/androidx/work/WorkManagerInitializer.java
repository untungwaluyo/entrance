package androidx.work;

import K5.e;
import V0.b;
import android.content.Context;
import c1.C0433b;
import c1.G;
import d1.r;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.k;

public final class WorkManagerInitializer implements b {
    static {
        G.c("WrkMgrInitializer");
    }

    public final List a() {
        return Collections.emptyList();
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, c1.G] */
    public final Object b(Context context) {
        G.b().getClass();
        C0433b bVar = new C0433b(new Object());
        k.f(context, "context");
        synchronized (r.f15632o) {
            try {
                r rVar = r.f15630m;
                if (rVar != null) {
                    if (r.f15631n != null) {
                        throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                    }
                }
                if (rVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (r.f15631n == null) {
                        r.f15631n = e.j(applicationContext, bVar);
                    }
                    r.f15630m = r.f15631n;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return r.F(context);
    }
}
