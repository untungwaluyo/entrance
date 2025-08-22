package N0;

import I0.C0055l;
import L7.d;
import L7.i;
import S0.a;
import S0.e;
import V7.l;
import android.os.SystemClock;
import f8.C0965v;
import f8.C0966w;
import f8.C0969z;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import k8.C1377d;
import kotlin.jvm.internal.k;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public e f4165a;

    /* renamed from: b  reason: collision with root package name */
    public C1377d f4166b;

    /* renamed from: c  reason: collision with root package name */
    public C0055l f4167c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f4168d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public final long f4169e;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicInteger f4170f;

    /* renamed from: g  reason: collision with root package name */
    public final AtomicLong f4171g;

    /* renamed from: h  reason: collision with root package name */
    public a f4172h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f4173i;
    public C0969z j;

    public b(long j5, TimeUnit timeUnit) {
        k.f(timeUnit, "timeUnit");
        this.f4169e = timeUnit.toMillis(j5);
        this.f4170f = new AtomicInteger(0);
        this.f4171g = new AtomicLong(SystemClock.uptimeMillis());
    }

    public final void a() {
        int decrementAndGet = this.f4170f.decrementAndGet();
        if (decrementAndGet >= 0) {
            this.f4171g.set(SystemClock.uptimeMillis());
            if (decrementAndGet == 0) {
                C1377d dVar = this.f4166b;
                if (dVar != null) {
                    this.j = C0966w.q(dVar, (i) null, (C0965v) null, new a(this, (d) null), 3);
                } else {
                    k.m("coroutineScope");
                    throw null;
                }
            }
        } else {
            throw new IllegalStateException("Unbalanced reference count.");
        }
    }

    public final Object b(l lVar) {
        try {
            return lVar.invoke(c());
        } finally {
            a();
        }
    }

    public final a c() {
        C0969z zVar = this.j;
        if (zVar != null) {
            zVar.a((CancellationException) null);
        }
        this.j = null;
        this.f4170f.incrementAndGet();
        if (!this.f4173i) {
            synchronized (this.f4168d) {
                a aVar = this.f4172h;
                if (aVar != null && aVar.isOpen()) {
                    return aVar;
                }
                e eVar = this.f4165a;
                if (eVar != null) {
                    a i02 = eVar.i0();
                    this.f4172h = i02;
                    return i02;
                }
                k.m("delegateOpenHelper");
                throw null;
            }
        }
        throw new IllegalStateException("Attempting to open already closed database.");
    }
}
