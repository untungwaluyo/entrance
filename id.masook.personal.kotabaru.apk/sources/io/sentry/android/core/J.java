package io.sentry.android.core;

import A1.c;
import android.os.FileObserver;
import com.google.android.gms.internal.measurement.A1;
import io.sentry.F;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.W0;
import java.io.File;
import k4.u0;
import z.e;

public final class J extends FileObserver {

    /* renamed from: a  reason: collision with root package name */
    public final String f18291a;

    /* renamed from: b  reason: collision with root package name */
    public final W0 f18292b;

    /* renamed from: c  reason: collision with root package name */
    public final ILogger f18293c;

    /* renamed from: d  reason: collision with root package name */
    public final long f18294d;

    public J(String str, W0 w02, ILogger iLogger, long j) {
        super(str);
        this.f18291a = str;
        this.f18292b = w02;
        u0.y(iLogger, "Logger is required.");
        this.f18293c = iLogger;
        this.f18294d = j;
    }

    public final void onEvent(int i6, String str) {
        if (str != null && i6 == 8) {
            S1 s12 = S1.DEBUG;
            Integer valueOf = Integer.valueOf(i6);
            String str2 = this.f18291a;
            ILogger iLogger = this.f18293c;
            iLogger.h(s12, "onEvent fired for EnvelopeFileObserver with event type %d on path: %s for file %s.", valueOf, str2, str);
            F e9 = A1.e(new I(this.f18294d, iLogger));
            String n5 = c.n(e.b(str2), File.separator, str);
            W0 w02 = this.f18292b;
            w02.getClass();
            u0.y(n5, "Path is required.");
            w02.b(new File(n5), e9);
        }
    }
}
