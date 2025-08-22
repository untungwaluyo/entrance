package f8;

import L7.i;
import b3.C0367k1;
import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k8.C1374a;
import m8.d;
import m8.e;

public final class Q extends P implements C0944A {

    /* renamed from: c  reason: collision with root package name */
    public final Executor f16215c;

    public Q(Executor executor) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        this.f16215c = executor;
        Method method = C1374a.f20265a;
        try {
            if (executor instanceof ScheduledThreadPoolExecutor) {
                scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) executor;
            } else {
                scheduledThreadPoolExecutor = null;
            }
            if (scheduledThreadPoolExecutor != null) {
                Method method2 = C1374a.f20265a;
                if (method2 != null) {
                    method2.invoke(scheduledThreadPoolExecutor, new Object[]{Boolean.TRUE});
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void close() {
        ExecutorService executorService;
        Executor executor = this.f16215c;
        if (executor instanceof ExecutorService) {
            executorService = (ExecutorService) executor;
        } else {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final H e(long j, o0 o0Var, i iVar) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.f16215c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(o0Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e9) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e9);
                C0966w.f(iVar, cancellationException);
            }
        }
        if (scheduledFuture != null) {
            return new G(scheduledFuture);
        }
        return C0967x.j.e(j, o0Var, iVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Q) || ((Q) obj).f16215c != this.f16215c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f16215c);
    }

    public final void n(long j, C0952h hVar) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.f16215c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(new C0367k1(13, this, hVar, false), j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e9) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e9);
                C0966w.f(hVar.f16248e, cancellationException);
            }
        }
        if (scheduledFuture != null) {
            hVar.x(new C0949e(scheduledFuture, 0));
        } else {
            C0967x.j.n(j, hVar);
        }
    }

    public final Executor q0() {
        return this.f16215c;
    }

    public final String toString() {
        return this.f16215c.toString();
    }

    public final void x(i iVar, Runnable runnable) {
        try {
            this.f16215c.execute(runnable);
        } catch (RejectedExecutionException e9) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e9);
            C0966w.f(iVar, cancellationException);
            e eVar = F.f16199a;
            d.f20640c.x(iVar, runnable);
        }
    }
}
