package io.sentry.android.core;

import k4.u0;

final class ApplicationNotResponding extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    public final Thread f18255a;

    public ApplicationNotResponding(String str, Thread thread) {
        super(str);
        u0.y(thread, "Thread must be provided.");
        this.f18255a = thread;
        setStackTrace(thread.getStackTrace());
    }
}
