package io.sentry.transport;

import com.google.android.gms.internal.measurement.A1;
import io.sentry.F;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.cache.c;
import io.sentry.hints.d;
import io.sentry.hints.g;
import io.sentry.hints.j;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

public final /* synthetic */ class a implements RejectedExecutionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f19414a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ILogger f19415b;

    public /* synthetic */ a(c cVar, ILogger iLogger) {
        this.f19414a = cVar;
        this.f19415b = iLogger;
    }

    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        if (runnable instanceof b) {
            b bVar = (b) runnable;
            boolean o5 = A1.o(bVar.f19417b, d.class);
            F f9 = bVar.f19417b;
            if (!o5) {
                this.f19414a.d(bVar.f19416a, f9);
            }
            Object m4 = A1.m(f9);
            if (j.class.isInstance(A1.m(f9)) && m4 != null) {
                ((j) m4).b(false);
            }
            Object m9 = A1.m(f9);
            if (g.class.isInstance(A1.m(f9)) && m9 != null) {
                ((g) m9).e(true);
            }
            this.f19415b.h(S1.WARNING, "Envelope rejected", new Object[0]);
        }
    }
}
