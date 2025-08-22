package io.sentry.android.core;

import M6.h;
import androidx.lifecycle.C0306e;
import androidx.lifecycle.C0322v;
import androidx.lifecycle.DefaultLifecycleObserver;
import io.sentry.C1198e;
import io.sentry.C1245q;
import io.sentry.C1255t1;
import io.sentry.S1;
import io.sentry.transport.d;
import io.sentry.util.a;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

public final class M implements DefaultLifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicLong f18298a = new AtomicLong(0);

    /* renamed from: b  reason: collision with root package name */
    public final long f18299b;

    /* renamed from: c  reason: collision with root package name */
    public h f18300c;

    /* renamed from: d  reason: collision with root package name */
    public final Timer f18301d = new Timer(true);

    /* renamed from: e  reason: collision with root package name */
    public final a f18302e = new ReentrantLock();

    /* renamed from: f  reason: collision with root package name */
    public final C1255t1 f18303f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f18304g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f18305h;

    /* renamed from: i  reason: collision with root package name */
    public final d f18306i;

    /* JADX WARNING: type inference failed for: r2v2, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public M(long j, boolean z9, boolean z10) {
        C1255t1 t1Var = C1255t1.f19396a;
        d dVar = d.f19428a;
        this.f18299b = j;
        this.f18304g = z9;
        this.f18305h = z10;
        this.f18303f = t1Var;
        this.f18306i = dVar;
    }

    public final void b(String str) {
        if (this.f18305h) {
            C1198e eVar = new C1198e();
            eVar.f18932e = "navigation";
            eVar.b(str, "state");
            eVar.f18934g = "app.lifecycle";
            eVar.f18936i = S1.INFO;
            this.f18303f.g(eVar);
        }
    }

    public final void c() {
        C1245q a3 = this.f18302e.a();
        try {
            h hVar = this.f18300c;
            if (hVar != null) {
                hVar.cancel();
                this.f18300c = null;
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final /* synthetic */ void onCreate(C0322v vVar) {
        C0306e.a(this, vVar);
    }

    public final /* synthetic */ void onDestroy(C0322v vVar) {
        C0306e.b(this, vVar);
    }

    public final /* synthetic */ void onPause(C0322v vVar) {
        C0306e.c(this, vVar);
    }

    public final /* synthetic */ void onResume(C0322v vVar) {
        C0306e.d(this, vVar);
    }

    public final void onStart(C0322v vVar) {
        c();
        this.f18306i.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        C0.a aVar = new C0.a(this, 20);
        C1255t1 t1Var = this.f18303f;
        t1Var.I(aVar);
        AtomicLong atomicLong = this.f18298a;
        long j = atomicLong.get();
        if (j == 0 || j + this.f18299b <= currentTimeMillis) {
            if (this.f18304g) {
                t1Var.e();
            }
            t1Var.h().getReplayController().n();
        }
        t1Var.h().getReplayController().e();
        atomicLong.set(currentTimeMillis);
        b("foreground");
        B.f18256c.a(false);
    }

    public final void onStop(C0322v vVar) {
        this.f18306i.getClass();
        this.f18298a.set(System.currentTimeMillis());
        this.f18303f.h().getReplayController().b();
        C1245q a3 = this.f18302e.a();
        try {
            c();
            Timer timer = this.f18301d;
            if (timer != null) {
                h hVar = new h(this, 6);
                this.f18300c = hVar;
                timer.schedule(hVar, this.f18299b);
            }
            a3.close();
            B.f18256c.a(true);
            b("background");
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }
}
