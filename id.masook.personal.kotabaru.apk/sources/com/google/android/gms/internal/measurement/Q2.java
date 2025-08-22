package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

public abstract class Q2 {

    /* renamed from: a  reason: collision with root package name */
    public final Unsafe f13326a;

    public Q2(Unsafe unsafe) {
        this.f13326a = unsafe;
    }

    public abstract void a(Object obj, long j, byte b9);

    public abstract boolean b(long j, Object obj);

    public abstract void c(Object obj, long j, boolean z9);

    public abstract float d(long j, Object obj);

    public abstract void e(Object obj, long j, float f9);

    public abstract double f(long j, Object obj);

    public abstract void g(Object obj, long j, double d9);
}
