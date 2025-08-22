package io.sentry.android.core;

import io.sentry.S1;
import io.sentry.android.core.cache.a;
import io.sentry.util.c;
import java.io.File;

/* renamed from: io.sentry.android.core.m  reason: case insensitive filesystem */
public final /* synthetic */ class C1172m implements c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SentryAndroidOptions f18551a;

    public /* synthetic */ C1172m(SentryAndroidOptions sentryAndroidOptions) {
        this.f18551a = sentryAndroidOptions;
    }

    public Object g() {
        boolean z9 = false;
        int i6 = a.j;
        SentryAndroidOptions sentryAndroidOptions = this.f18551a;
        String outboxPath = sentryAndroidOptions.getOutboxPath();
        if (outboxPath == null) {
            sentryAndroidOptions.getLogger().h(S1.DEBUG, "Outbox path is null, the startup crash marker file does not exist", new Object[0]);
        } else {
            File file = new File(outboxPath, "startup_crash");
            try {
                boolean exists = file.exists();
                if (exists && !file.delete()) {
                    sentryAndroidOptions.getLogger().h(S1.ERROR, "Failed to delete the startup crash marker file. %s.", file.getAbsolutePath());
                }
                z9 = exists;
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().q(S1.ERROR, "Error reading/deleting the startup crash marker file on the disk", th);
            }
        }
        return Boolean.valueOf(z9);
    }
}
