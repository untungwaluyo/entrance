package com.microsoft.clarity.k;

import android.app.Activity;
import com.microsoft.clarity.l.b;
import com.microsoft.clarity.models.telemetry.ErrorType;
import java.util.ArrayList;
import java.util.Timer;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;

/* renamed from: com.microsoft.clarity.k.d  reason: case insensitive filesystem */
public final class C0765d implements b {

    /* renamed from: a  reason: collision with root package name */
    public final C0767f f15089a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f15090b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public boolean f15091c;

    /* renamed from: d  reason: collision with root package name */
    public final int f15092d = 3;

    /* renamed from: e  reason: collision with root package name */
    public Timer f15093e = new Timer();

    /* renamed from: f  reason: collision with root package name */
    public Long f15094f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f15095g;

    /* renamed from: h  reason: collision with root package name */
    public C0763b f15096h;

    /* renamed from: i  reason: collision with root package name */
    public final Object f15097i = new Object();
    public final long j = TimeUnit.MINUTES.toMillis(5);

    public C0765d(C0767f fVar) {
        k.f(fVar, "lifecycleObserver");
        this.f15089a = fVar;
    }

    public final void a(Exception exc, ErrorType errorType) {
        k.f(exc, "exception");
        k.f(errorType, "errorType");
    }

    public final void onActivityDestroyed(Activity activity) {
        k.f(activity, "activity");
    }

    public final void onActivityPaused(Activity activity) {
        k.f(activity, "activity");
    }

    public final void onActivityResumed(Activity activity) {
        k.f(activity, "activity");
        synchronized (this.f15097i) {
            if (!this.f15095g) {
                this.f15093e = new Timer();
                C0763b bVar = new C0763b(this);
                this.f15096h = bVar;
                this.f15093e.schedule(bVar, 0, 10000);
                this.f15094f = null;
                this.f15095g = true;
            }
        }
    }
}
