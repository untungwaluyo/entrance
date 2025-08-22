package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.h0  reason: case insensitive filesystem */
public abstract class C0553h0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final long f13548a = System.currentTimeMillis();

    /* renamed from: b  reason: collision with root package name */
    public final long f13549b = SystemClock.elapsedRealtime();

    /* renamed from: c  reason: collision with root package name */
    public final boolean f13550c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0573l0 f13551d;

    public C0553h0(C0573l0 l0Var, boolean z9) {
        Objects.requireNonNull(l0Var);
        this.f13551d = l0Var;
        this.f13550c = z9;
    }

    public abstract void a();

    public void b() {
    }

    public final void run() {
        C0573l0 l0Var = this.f13551d;
        if (l0Var.f13579e) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e9) {
            l0Var.b(e9, false, this.f13550c);
            b();
        }
    }
}
