package io.sentry;

import java.io.File;

/* renamed from: io.sentry.u  reason: case insensitive filesystem */
public abstract class C1256u {

    /* renamed from: a  reason: collision with root package name */
    public final C1255t1 f19454a;

    /* renamed from: b  reason: collision with root package name */
    public final ILogger f19455b;

    /* renamed from: c  reason: collision with root package name */
    public final long f19456c;

    /* renamed from: d  reason: collision with root package name */
    public final B2 f19457d;

    public C1256u(C1255t1 t1Var, ILogger iLogger, long j, int i6) {
        this.f19454a = t1Var;
        this.f19455b = iLogger;
        this.f19456c = j;
        this.f19457d = new B2(new C1206g(i6));
    }

    public abstract boolean a(String str);

    public abstract void b(File file, F f9);
}
