package io.sentry;

import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.internal.measurement.C0540e2;
import io.sentry.exception.a;
import io.sentry.hints.e;
import io.sentry.protocol.t;
import java.io.Closeable;
import java.lang.Thread;

public final class UncaughtExceptionHandlerIntegration implements C1227m0, Thread.UncaughtExceptionHandler, Closeable {

    /* renamed from: a  reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f18169a;

    /* renamed from: b  reason: collision with root package name */
    public C1255t1 f18170b;

    /* renamed from: c  reason: collision with root package name */
    public m2 f18171c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f18172d = false;

    public final void close() {
        if (this == Thread.getDefaultUncaughtExceptionHandler()) {
            Thread.setDefaultUncaughtExceptionHandler(this.f18169a);
            m2 m2Var = this.f18171c;
            if (m2Var != null) {
                m2Var.getLogger().h(S1.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
            }
        }
    }

    public final void o(m2 m2Var) {
        C1255t1 t1Var = C1255t1.f19396a;
        if (this.f18172d) {
            m2Var.getLogger().h(S1.ERROR, "Attempt to register a UncaughtExceptionHandlerIntegration twice.", new Object[0]);
            return;
        }
        this.f18172d = true;
        this.f18170b = t1Var;
        this.f18171c = m2Var;
        ILogger logger = m2Var.getLogger();
        S1 s12 = S1.DEBUG;
        logger.h(s12, "UncaughtExceptionHandlerIntegration enabled: %s", Boolean.valueOf(this.f18171c.isEnableUncaughtExceptionHandler()));
        if (this.f18171c.isEnableUncaughtExceptionHandler()) {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                ILogger logger2 = this.f18171c.getLogger();
                logger2.h(s12, "default UncaughtExceptionHandler class='" + defaultUncaughtExceptionHandler.getClass().getName() + "'", new Object[0]);
                if (defaultUncaughtExceptionHandler instanceof UncaughtExceptionHandlerIntegration) {
                    this.f18169a = ((UncaughtExceptionHandlerIntegration) defaultUncaughtExceptionHandler).f18169a;
                } else {
                    this.f18169a = defaultUncaughtExceptionHandler;
                }
            }
            Thread.setDefaultUncaughtExceptionHandler(this);
            this.f18171c.getLogger().h(s12, "UncaughtExceptionHandlerIntegration installed.", new Object[0]);
            C0540e2.d("UncaughtExceptionHandler");
        }
    }

    /* JADX WARNING: type inference failed for: r2v7, types: [java.lang.Object, io.sentry.protocol.k] */
    public final void uncaughtException(Thread thread, Throwable th) {
        t tVar;
        m2 m2Var = this.f18171c;
        if (m2Var != null && this.f18170b != null) {
            m2Var.getLogger().h(S1.INFO, "Uncaught exception received.", new Object[0]);
            try {
                G2 g22 = new G2(this.f18171c.getFlushTimeoutMillis(), this.f18171c.getLogger());
                ? obj = new Object();
                obj.f19197d = Boolean.FALSE;
                obj.f19194a = "UncaughtExceptionHandler";
                M1 m12 = new M1(new a(obj, th, thread, false));
                m12.f18124u = S1.FATAL;
                if (this.f18170b.b() == null && (tVar = m12.f17963a) != null) {
                    g22.g(tVar);
                }
                F e9 = A1.e(g22);
                boolean equals = this.f18170b.P(m12, e9).equals(t.f19249b);
                e eVar = (e) e9.b(e.class, "sentry:eventDropReason");
                if ((!equals || e.MULTITHREADED_DEDUPLICATION.equals(eVar)) && !g22.d()) {
                    this.f18171c.getLogger().h(S1.WARNING, "Timed out waiting to flush event to disk before crashing. Event: %s", m12.f17963a);
                }
            } catch (Throwable th2) {
                this.f18171c.getLogger().q(S1.ERROR, "Error sending uncaught exception to Sentry.", th2);
            }
            if (this.f18169a != null) {
                this.f18171c.getLogger().h(S1.INFO, "Invoking inner uncaught exception handler.", new Object[0]);
                this.f18169a.uncaughtException(thread, th);
            } else if (this.f18171c.isPrintUncaughtStackTrace()) {
                th.printStackTrace();
            }
        }
    }
}
