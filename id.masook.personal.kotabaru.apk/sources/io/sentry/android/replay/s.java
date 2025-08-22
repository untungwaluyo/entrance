package io.sentry.android.replay;

import io.sentry.util.a;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

public final class s implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f18764a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    public final a f18765b = new ReentrantLock();

    /* renamed from: c  reason: collision with root package name */
    public final r f18766c = new r(this);

    /* renamed from: d  reason: collision with root package name */
    public final q f18767d = new q(this);

    public final void close() {
        this.f18764a.set(true);
        this.f18766c.clear();
    }
}
