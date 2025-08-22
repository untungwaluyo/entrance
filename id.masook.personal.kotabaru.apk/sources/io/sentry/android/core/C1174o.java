package io.sentry.android.core;

import android.os.SystemClock;
import io.sentry.Y1;
import io.sentry.android.core.internal.util.n;
import io.sentry.profilemeasurements.b;

/* renamed from: io.sentry.android.core.o  reason: case insensitive filesystem */
public final class C1174o implements n {

    /* renamed from: a  reason: collision with root package name */
    public float f18552a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1175p f18553b;

    public C1174o(C1175p pVar) {
        this.f18553b = pVar;
    }

    public final void c(long j, long j5, long j9, long j10, boolean z9, boolean z10, float f9) {
        Y1 y12 = new Y1();
        long nanoTime = j5 - System.nanoTime();
        C1175p pVar = this.f18553b;
        long elapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() + nanoTime) - pVar.f18554a;
        if (elapsedRealtimeNanos >= 0) {
            if (z10) {
                pVar.j.addLast(new b(Long.valueOf(elapsedRealtimeNanos), Long.valueOf(j9), y12));
            } else if (z9) {
                pVar.f18562i.addLast(new b(Long.valueOf(elapsedRealtimeNanos), Long.valueOf(j9), y12));
            }
            if (f9 != this.f18552a) {
                this.f18552a = f9;
                pVar.f18561h.addLast(new b(Long.valueOf(elapsedRealtimeNanos), Float.valueOf(f9), y12));
            }
        }
    }
}
