package androidx.work;

import I4.C0093g;
import android.content.Context;
import c1.M;
import c1.u;
import c1.w;
import com.google.android.gms.internal.measurement.A1;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.k;
import y.C1860l;

public abstract class Worker extends w {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k.f(context, "context");
        k.f(workerParameters, "workerParams");
    }

    public final C1860l a() {
        ExecutorService executorService = this.f9054b.f7952c;
        k.e(executorService, "backgroundExecutor");
        return A1.j(new C0093g(executorService, new M(this, 0)));
    }

    public final C1860l b() {
        ExecutorService executorService = this.f9054b.f7952c;
        k.e(executorService, "backgroundExecutor");
        return A1.j(new C0093g(executorService, new M(this, 1)));
    }

    public abstract u c();
}
