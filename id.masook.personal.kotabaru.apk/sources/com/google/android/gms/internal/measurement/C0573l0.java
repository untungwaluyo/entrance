package com.google.android.gms.internal.measurement;

import I2.D;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import b3.F0;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import y1.C1867d;

/* renamed from: com.google.android.gms.internal.measurement.l0  reason: case insensitive filesystem */
public final class C0573l0 {

    /* renamed from: g  reason: collision with root package name */
    public static volatile C0573l0 f13574g;

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f13575a;

    /* renamed from: b  reason: collision with root package name */
    public final C1867d f13576b = new C1867d(this, 19);

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f13577c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public int f13578d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f13579e;

    /* renamed from: f  reason: collision with root package name */
    public volatile J f13580f;

    public C0573l0(Context context, Bundle bundle) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C0548g0(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f13575a = Executors.unconfigurableExecutorService(threadPoolExecutor);
        try {
            if (F0.b(context, F0.a(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, C0573l0.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.f13579e = true;
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        a(new C0523b0(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application != null) {
            application.registerActivityLifecycleCallbacks(new C0568k0(this));
        }
    }

    public static C0573l0 c(Context context, Bundle bundle) {
        D.g(context);
        if (f13574g == null) {
            synchronized (C0573l0.class) {
                try {
                    if (f13574g == null) {
                        f13574g = new C0573l0(context, bundle);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f13574g;
    }

    public final void a(C0553h0 h0Var) {
        this.f13575a.execute(h0Var);
    }

    public final void b(Exception exc, boolean z9, boolean z10) {
        this.f13579e |= z9;
        if (!z9 && z10) {
            a(new Y(this, exc));
        }
    }
}
