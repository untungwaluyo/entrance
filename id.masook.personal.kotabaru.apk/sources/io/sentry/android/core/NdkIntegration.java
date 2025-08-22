package io.sentry.android.core;

import com.google.android.gms.internal.measurement.C0540e2;
import io.sentry.C1227m0;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.m2;
import java.io.Closeable;
import k4.u0;

public final class NdkIntegration implements C1227m0, Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final Class f18307a;

    /* renamed from: b  reason: collision with root package name */
    public SentryAndroidOptions f18308b;

    public NdkIntegration(Class cls) {
        this.f18307a = cls;
    }

    public static void a(SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.setEnableNdk(false);
        sentryAndroidOptions.setEnableScopeSync(false);
    }

    public final void close() {
        Class cls;
        SentryAndroidOptions sentryAndroidOptions = this.f18308b;
        if (sentryAndroidOptions != null && sentryAndroidOptions.isEnableNdk() && (cls = this.f18307a) != null) {
            try {
                cls.getMethod("close", new Class[0]).invoke((Object) null, new Object[0]);
                this.f18308b.getLogger().h(S1.DEBUG, "NdkIntegration removed.", new Object[0]);
            } catch (NoSuchMethodException e9) {
                this.f18308b.getLogger().q(S1.ERROR, "Failed to invoke the SentryNdk.close method.", e9);
            } catch (Throwable th) {
                a(this.f18308b);
                throw th;
            }
            a(this.f18308b);
        }
    }

    public final void o(m2 m2Var) {
        SentryAndroidOptions sentryAndroidOptions;
        Class cls;
        if (m2Var instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) m2Var;
        } else {
            sentryAndroidOptions = null;
        }
        u0.y(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f18308b = sentryAndroidOptions;
        boolean isEnableNdk = sentryAndroidOptions.isEnableNdk();
        ILogger logger = this.f18308b.getLogger();
        S1 s12 = S1.DEBUG;
        logger.h(s12, "NdkIntegration enabled: %s", Boolean.valueOf(isEnableNdk));
        if (!isEnableNdk || (cls = this.f18307a) == null) {
            a(this.f18308b);
        } else if (this.f18308b.getCacheDirPath() == null) {
            this.f18308b.getLogger().h(S1.ERROR, "No cache dir path is defined in options.", new Object[0]);
            a(this.f18308b);
        } else {
            try {
                cls.getMethod("init", new Class[]{SentryAndroidOptions.class}).invoke((Object) null, new Object[]{this.f18308b});
                this.f18308b.getLogger().h(s12, "NdkIntegration installed.", new Object[0]);
                C0540e2.d("Ndk");
            } catch (NoSuchMethodException e9) {
                a(this.f18308b);
                this.f18308b.getLogger().q(S1.ERROR, "Failed to invoke the SentryNdk.init method.", e9);
            } catch (Throwable th) {
                a(this.f18308b);
                this.f18308b.getLogger().q(S1.ERROR, "Failed to initialize SentryNdk.", th);
            }
        }
    }
}
