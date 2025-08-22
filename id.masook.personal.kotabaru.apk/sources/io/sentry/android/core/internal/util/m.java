package io.sentry.android.core.internal.util;

import io.sentry.S1;
import io.sentry.android.core.C1176q;
import java.lang.Thread;

public final /* synthetic */ class m implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1176q f18533a;

    public /* synthetic */ m(C1176q qVar) {
        this.f18533a = qVar;
    }

    public final void uncaughtException(Thread thread, Throwable th) {
        this.f18533a.q(S1.ERROR, "Error during frames measurements.", th);
    }
}
