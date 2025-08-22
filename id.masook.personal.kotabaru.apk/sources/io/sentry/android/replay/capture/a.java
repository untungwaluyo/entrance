package io.sentry.android.replay.capture;

import io.sentry.H;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.l;

public final class a extends l implements V7.a {

    /* renamed from: h  reason: collision with root package name */
    public static final a f18672h = new l(0);

    public final Object invoke() {
        return Executors.newSingleThreadScheduledExecutor(new H(4));
    }
}
