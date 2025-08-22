package io.sentry.android.core;

import com.google.android.gms.internal.measurement.C0540e2;
import io.sentry.C1227m0;
import io.sentry.C1245q;
import io.sentry.C1255t1;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.W0;
import io.sentry.m2;
import io.sentry.util.a;
import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;

public abstract class EnvelopeFileObserverIntegration implements C1227m0, Closeable {

    /* renamed from: a  reason: collision with root package name */
    public J f18271a;

    /* renamed from: b  reason: collision with root package name */
    public ILogger f18272b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f18273c = false;

    /* renamed from: d  reason: collision with root package name */
    public final a f18274d = new ReentrantLock();

    public static final class OutboxEnvelopeFileObserverIntegration extends EnvelopeFileObserverIntegration {
        private OutboxEnvelopeFileObserverIntegration() {
        }

        public /* synthetic */ OutboxEnvelopeFileObserverIntegration(int i6) {
            this();
        }
    }

    public static EnvelopeFileObserverIntegration b() {
        return new OutboxEnvelopeFileObserverIntegration(0);
    }

    public final void c(m2 m2Var, String str) {
        J j = new J(str, new W0(C1255t1.f19396a, m2Var.getEnvelopeReader(), m2Var.getSerializer(), m2Var.getLogger(), m2Var.getFlushTimeoutMillis(), m2Var.getMaxQueueSize()), m2Var.getLogger(), m2Var.getFlushTimeoutMillis());
        this.f18271a = j;
        try {
            j.startWatching();
            m2Var.getLogger().h(S1.DEBUG, "EnvelopeFileObserverIntegration installed.", new Object[0]);
            C0540e2.d("EnvelopeFileObserver");
        } catch (Throwable th) {
            m2Var.getLogger().q(S1.ERROR, "Failed to initialize EnvelopeFileObserverIntegration.", th);
        }
    }

    public final void close() {
        C1245q a3 = this.f18274d.a();
        try {
            this.f18273c = true;
            a3.close();
            J j = this.f18271a;
            if (j != null) {
                j.stopWatching();
                ILogger iLogger = this.f18272b;
                if (iLogger != null) {
                    iLogger.h(S1.DEBUG, "EnvelopeFileObserverIntegration removed.", new Object[0]);
                    return;
                }
                return;
            }
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void o(m2 m2Var) {
        this.f18272b = m2Var.getLogger();
        String outboxPath = m2Var.getOutboxPath();
        if (outboxPath == null) {
            this.f18272b.h(S1.WARNING, "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered.", new Object[0]);
            return;
        }
        this.f18272b.h(S1.DEBUG, "Registering EnvelopeFileObserverIntegration for path: %s", outboxPath);
        try {
            m2Var.getExecutorService().submit(new S(this, m2Var, outboxPath, 3));
        } catch (Throwable th) {
            this.f18272b.q(S1.DEBUG, "Failed to start EnvelopeFileObserverIntegration on executor thread.", th);
        }
    }
}
