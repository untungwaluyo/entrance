package com.google.android.gms.internal.measurement;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* renamed from: com.google.android.gms.internal.measurement.g0  reason: case insensitive filesystem */
public final class C0548g0 implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final ThreadFactory f13541a = Executors.defaultThreadFactory();

    public C0548g0(C0573l0 l0Var) {
        Objects.requireNonNull(l0Var);
    }

    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f13541a.newThread(runnable);
        newThread.setName("ScionFrontendApi");
        return newThread;
    }
}
