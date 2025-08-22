package io.sentry.android.core.cache;

import I4.C0093g;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.A1;
import io.sentry.C1219j1;
import io.sentry.F;
import io.sentry.G2;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.android.core.C1181w;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.performance.f;
import io.sentry.android.core.performance.g;
import io.sentry.cache.b;
import io.sentry.m2;
import java.io.File;
import java.io.FileOutputStream;

public final class a extends b {
    public static final /* synthetic */ int j = 0;

    /* renamed from: i  reason: collision with root package name */
    public final io.sentry.android.core.internal.util.b f18418i;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(io.sentry.android.core.SentryAndroidOptions r4) {
        /*
            r3 = this;
            io.sentry.android.core.internal.util.b r0 = io.sentry.android.core.internal.util.b.f18504a
            java.lang.String r1 = r4.getCacheDirPath()
            java.lang.String r2 = "cacheDirPath must not be null"
            k4.u0.y(r1, r2)
            int r2 = r4.getMaxCacheItems()
            r3.<init>(r4, r1, r2)
            r3.f18418i = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.cache.a.<init>(io.sentry.android.core.SentryAndroidOptions):void");
    }

    public final void d(C1219j1 j1Var, F f9) {
        FileOutputStream fileOutputStream;
        super.d(j1Var, f9);
        m2 m2Var = this.f18854a;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) m2Var;
        g gVar = f.d().f18583d;
        if (G2.class.isInstance(A1.m(f9)) && gVar.b()) {
            this.f18418i.getClass();
            long uptimeMillis = SystemClock.uptimeMillis() - gVar.f18595c;
            if (uptimeMillis <= sentryAndroidOptions.getStartupCrashDurationThresholdMillis()) {
                ILogger logger = sentryAndroidOptions.getLogger();
                S1 s12 = S1.DEBUG;
                logger.h(s12, "Startup Crash detected %d milliseconds after SDK init. Writing a startup crash marker file to disk.", Long.valueOf(uptimeMillis));
                String outboxPath = m2Var.getOutboxPath();
                if (outboxPath == null) {
                    m2Var.getLogger().h(s12, "Outbox path is null, the startup crash marker file will not be written", new Object[0]);
                } else {
                    try {
                        new File(outboxPath, "startup_crash").createNewFile();
                    } catch (Throwable th) {
                        m2Var.getLogger().q(S1.ERROR, "Error writing the startup crash marker file to the disk", th);
                    }
                }
            }
        }
        C0093g gVar2 = new C0093g((Object) this, (Object) sentryAndroidOptions, 12);
        Object m4 = A1.m(f9);
        if (C1181w.class.isInstance(A1.m(f9)) && m4 != null) {
            a aVar = (a) gVar2.f2640b;
            aVar.getClass();
            Long valueOf = Long.valueOf(((C1181w) m4).f18623d);
            ILogger logger2 = ((SentryAndroidOptions) gVar2.f2641c).getLogger();
            S1 s13 = S1.DEBUG;
            logger2.h(s13, "Writing last reported ANR marker with timestamp %d", valueOf);
            m2 m2Var2 = aVar.f18854a;
            String cacheDirPath = m2Var2.getCacheDirPath();
            if (cacheDirPath == null) {
                m2Var2.getLogger().h(s13, "Cache dir path is null, the ANR marker will not be written", new Object[0]);
                return;
            }
            try {
                fileOutputStream = new FileOutputStream(new File(cacheDirPath, "last_anr_report"));
                fileOutputStream.write(String.valueOf(valueOf).getBytes(b.f18853h));
                fileOutputStream.flush();
                fileOutputStream.close();
                return;
            } catch (Throwable th2) {
                m2Var2.getLogger().q(S1.ERROR, "Error writing the ANR marker to the disk", th2);
                return;
            }
        } else {
            return;
        }
        throw th;
    }
}
