package io.sentry.android.core;

import D8.a;
import android.app.Application;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import io.sentry.C1219j1;
import io.sentry.C1245q;
import io.sentry.C1270y1;
import io.sentry.C1272z0;
import io.sentry.D2;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.android.core.internal.util.o;
import io.sentry.android.core.performance.f;
import io.sentry.m2;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.util.concurrent.locks.ReentrantLock;

public final class SentryPerformanceProvider extends H {

    /* renamed from: e  reason: collision with root package name */
    public static final long f18347e = SystemClock.uptimeMillis();

    /* renamed from: b  reason: collision with root package name */
    public Application f18348b;

    /* renamed from: c  reason: collision with root package name */
    public final C1176q f18349c;

    /* renamed from: d  reason: collision with root package name */
    public final D f18350d;

    public SentryPerformanceProvider() {
        new ReentrantLock();
        C1176q qVar = new C1176q(3);
        this.f18349c = qVar;
        this.f18350d = new D((ILogger) qVar);
    }

    public final void a(Context context, C1270y1 y1Var, f fVar) {
        double d9;
        boolean z9 = y1Var.f19564i;
        C1176q qVar = this.f18349c;
        if (!z9) {
            qVar.h(S1.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
            return;
        }
        C1167h hVar = new C1167h(this.f18350d, new o(context.getApplicationContext(), qVar, this.f18350d), qVar, y1Var.f19560e, y1Var.f19563h, new C1219j1(4));
        fVar.f18587h = null;
        fVar.f18588i = hVar;
        qVar.h(S1.DEBUG, "App start continuous profiling started.", new Object[0]);
        m2 empty = m2.empty();
        if (y1Var.f19564i) {
            d9 = 1.0d;
        } else {
            d9 = 0.0d;
        }
        empty.setProfileSessionSampleRate(Double.valueOf(d9));
        hVar.j(y1Var.f19566l, new D2(empty));
    }

    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        if (!SentryPerformanceProvider.class.getName().equals(providerInfo.authority)) {
            super.attachInfo(context, providerInfo);
            return;
        }
        throw new IllegalStateException("An applicationId is required to fulfill the manifest placeholder.");
    }

    public final void b(Context context, C1270y1 y1Var, f fVar) {
        C1270y1 y1Var2 = y1Var;
        f fVar2 = fVar;
        boolean z9 = y1Var2.f19558c;
        a aVar = new a(Boolean.valueOf(z9), y1Var2.f19559d, (Double) null, Boolean.valueOf(y1Var2.f19556a), y1Var2.f19557b);
        fVar2.j = aVar;
        boolean booleanValue = ((Boolean) aVar.f674f).booleanValue();
        C1176q qVar = this.f18349c;
        if (!booleanValue || !z9) {
            qVar.h(S1.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
            return;
        }
        Context context2 = context;
        r rVar = new r(context2, this.f18350d, new o(context, qVar, this.f18350d), qVar, y1Var2.f19560e, y1Var2.f19561f, y1Var2.f19563h, new C1219j1(4));
        fVar2.f18588i = null;
        fVar2.f18587h = rVar;
        qVar.h(S1.DEBUG, "App start profiling started.", new Object[0]);
        rVar.start();
    }

    public final String getType(Uri uri) {
        return null;
    }

    public final boolean onCreate() {
        BufferedReader bufferedReader;
        f d9 = f.d();
        Context context = getContext();
        d9.f18583d.c(f18347e);
        this.f18350d.getClass();
        if (Build.VERSION.SDK_INT >= 24) {
            d9.f18582c.c(Process.getStartUptimeMillis());
        }
        if (context instanceof Application) {
            this.f18348b = (Application) context;
        }
        Application application = this.f18348b;
        if (application != null) {
            d9.f(application);
        }
        Context context2 = getContext();
        C1176q qVar = this.f18349c;
        if (context2 == null) {
            qVar.h(S1.FATAL, "App. Context from ContentProvider is null", new Object[0]);
            return true;
        }
        File file = new File(new File(context2.getCacheDir(), "sentry"), "app_start_profiling_config");
        if (!file.exists() || !file.canRead()) {
            return true;
        }
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            C1270y1 y1Var = (C1270y1) new C1272z0(m2.empty()).a(bufferedReader, C1270y1.class);
            if (y1Var == null) {
                qVar.h(S1.WARNING, "Unable to deserialize the SentryAppStartProfilingOptions. App start profiling will not start.", new Object[0]);
            } else if (y1Var.f19562g && y1Var.f19565k) {
                a(context2, y1Var, d9);
            } else if (!y1Var.f19561f) {
                qVar.h(S1.INFO, "Profiling is not enabled. App start profiling will not start.", new Object[0]);
            } else if (y1Var.j) {
                b(context2, y1Var, d9);
            }
            bufferedReader.close();
            return true;
        } catch (FileNotFoundException e9) {
            qVar.q(S1.ERROR, "App start profiling config file not found. ", e9);
            return true;
        } catch (Throwable th) {
            qVar.q(S1.ERROR, "Error reading app start profiling config file. ", th);
            return true;
        }
        throw th;
    }

    public final void shutdown() {
        C1245q a3 = f.f18579q.a();
        try {
            r rVar = f.d().f18587h;
            if (rVar != null) {
                rVar.close();
            }
            C1167h hVar = f.d().f18588i;
            if (hVar != null) {
                hVar.f(true);
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }
}
