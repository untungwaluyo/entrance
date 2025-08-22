package io.sentry.android.core;

import android.content.Context;
import b3.C0340b1;
import com.google.android.gms.internal.measurement.C0540e2;
import io.sentry.C1227m0;
import io.sentry.S1;
import io.sentry.m2;
import io.sentry.transport.d;
import java.io.Closeable;
import java.util.concurrent.TimeUnit;
import k4.u0;

public class AnrV2Integration implements C1227m0, Closeable {

    /* renamed from: d  reason: collision with root package name */
    public static final long f18243d = TimeUnit.DAYS.toMillis(91);

    /* renamed from: a  reason: collision with root package name */
    public final Context f18244a;

    /* renamed from: b  reason: collision with root package name */
    public final d f18245b;

    /* renamed from: c  reason: collision with root package name */
    public SentryAndroidOptions f18246c;

    public AnrV2Integration(Context context) {
        d dVar = d.f19428a;
        io.sentry.util.d dVar2 = C.f18259a;
        Context applicationContext = context.getApplicationContext();
        this.f18244a = applicationContext != null ? applicationContext : context;
        this.f18245b = dVar;
    }

    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f18246c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().h(S1.DEBUG, "AnrV2Integration removed.", new Object[0]);
        }
    }

    public final void o(m2 m2Var) {
        SentryAndroidOptions sentryAndroidOptions;
        if (m2Var instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) m2Var;
        } else {
            sentryAndroidOptions = null;
        }
        u0.y(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f18246c = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().h(S1.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(this.f18246c.isAnrEnabled()));
        if (this.f18246c.getCacheDirPath() == null) {
            this.f18246c.getLogger().h(S1.INFO, "Cache dir is not set, unable to process ANRs", new Object[0]);
        } else if (this.f18246c.isAnrEnabled()) {
            try {
                m2Var.getExecutorService().submit(new C0340b1(this.f18244a, this.f18246c, this.f18245b));
            } catch (Throwable th) {
                m2Var.getLogger().q(S1.DEBUG, "Failed to start AnrProcessor.", th);
            }
            m2Var.getLogger().h(S1.DEBUG, "AnrV2Integration installed.", new Object[0]);
            C0540e2.d("AnrV2");
        }
    }
}
