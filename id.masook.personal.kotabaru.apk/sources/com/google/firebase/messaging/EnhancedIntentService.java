package com.google.firebase.messaging;

import E0.d;
import I4.C0093g;
import I4.C0094h;
import I4.G;
import I4.H;
import N2.a;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import f3.C0933j;
import f3.C0939p;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import y1.C1868e;

public abstract class EnhancedIntentService extends Service {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f14319f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f14320a;

    /* renamed from: b  reason: collision with root package name */
    public H f14321b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f14322c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public int f14323d;

    /* renamed from: e  reason: collision with root package name */
    public int f14324e = 0;

    public EnhancedIntentService() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a("Firebase-Messaging-Intent-Handle"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f14320a = Executors.unconfigurableExecutorService(threadPoolExecutor);
    }

    public final void a(Intent intent) {
        if (intent != null) {
            G.b(intent);
        }
        synchronized (this.f14322c) {
            try {
                int i6 = this.f14324e - 1;
                this.f14324e = i6;
                if (i6 == 0) {
                    stopSelfResult(this.f14323d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Intent b(Intent intent) {
        return intent;
    }

    public abstract void c(Intent intent);

    public final synchronized IBinder onBind(Intent intent) {
        try {
            Log.isLoggable("EnhancedIntentService", 3);
            if (this.f14321b == null) {
                this.f14321b = new H(new C1868e(this, 7));
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return this.f14321b;
    }

    public final void onDestroy() {
        this.f14320a.shutdown();
        super.onDestroy();
    }

    public final int onStartCommand(Intent intent, int i6, int i9) {
        synchronized (this.f14322c) {
            this.f14323d = i9;
            this.f14324e++;
        }
        Intent b9 = b(intent);
        if (b9 == null) {
            a(intent);
            return 2;
        }
        C0933j jVar = new C0933j();
        this.f14320a.execute(new C0094h(this, b9, jVar, 0));
        C0939p pVar = jVar.f16151a;
        if (pVar.i()) {
            a(intent);
            return 2;
        }
        pVar.b(new d(0), new C0093g((Object) this, (Object) intent, 0));
        return 3;
    }
}
