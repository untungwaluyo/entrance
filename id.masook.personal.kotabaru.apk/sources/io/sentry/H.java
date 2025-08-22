package io.sentry;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.k;

public final class H implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18068a;

    /* renamed from: b  reason: collision with root package name */
    public int f18069b;

    public /* synthetic */ H(int i6) {
        this.f18068a = i6;
    }

    public final Thread newThread(Runnable runnable) {
        switch (this.f18068a) {
            case 0:
                StringBuilder sb = new StringBuilder("SentryHostnameCache-");
                int i6 = this.f18069b;
                this.f18069b = i6 + 1;
                sb.append(i6);
                Thread thread = new Thread(runnable, sb.toString());
                thread.setDaemon(true);
                return thread;
            case 1:
                StringBuilder sb2 = new StringBuilder("SentryExecutorServiceThreadFactory-");
                int i9 = this.f18069b;
                this.f18069b = i9 + 1;
                sb2.append(i9);
                Thread thread2 = new Thread(runnable, sb2.toString());
                thread2.setDaemon(true);
                return thread2;
            case 2:
                k.f(runnable, "r");
                StringBuilder sb3 = new StringBuilder("SentryReplayIntegration-");
                int i10 = this.f18069b;
                this.f18069b = i10 + 1;
                sb3.append(i10);
                Thread thread3 = new Thread(runnable, sb3.toString());
                thread3.setDaemon(true);
                return thread3;
            case 3:
                k.f(runnable, "r");
                StringBuilder sb4 = new StringBuilder("SentryWindowRecorder-");
                int i11 = this.f18069b;
                this.f18069b = i11 + 1;
                sb4.append(i11);
                Thread thread4 = new Thread(runnable, sb4.toString());
                thread4.setDaemon(true);
                return thread4;
            case 4:
                k.f(runnable, "r");
                StringBuilder sb5 = new StringBuilder("SentryReplayPersister-");
                int i12 = this.f18069b;
                this.f18069b = i12 + 1;
                sb5.append(i12);
                Thread thread5 = new Thread(runnable, sb5.toString());
                thread5.setDaemon(true);
                return thread5;
            default:
                StringBuilder sb6 = new StringBuilder("SentryAsyncConnection-");
                int i13 = this.f18069b;
                this.f18069b = i13 + 1;
                sb6.append(i13);
                Thread thread6 = new Thread(runnable, sb6.toString());
                thread6.setDaemon(true);
                return thread6;
        }
    }
}
