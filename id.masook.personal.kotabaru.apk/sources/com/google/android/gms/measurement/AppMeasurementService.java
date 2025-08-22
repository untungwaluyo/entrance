package com.google.android.gms.measurement;

import H0.C0006d;
import L8.h;
import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.SparseArray;
import androidx.legacy.content.WakefulBroadcastReceiver;
import b3.C0367k1;
import b3.C0385q1;
import b3.C0389s0;
import b3.C0402y0;
import b3.K1;
import b3.Y;
import com.google.android.gms.internal.measurement.U;

public final class AppMeasurementService extends Service implements C0385q1 {

    /* renamed from: a  reason: collision with root package name */
    public h f13757a;

    public final boolean a(int i6) {
        return stopSelfResult(i6);
    }

    public final void b(Intent intent) {
        SparseArray sparseArray = WakefulBroadcastReceiver.f7549a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra != 0) {
            SparseArray sparseArray2 = WakefulBroadcastReceiver.f7549a;
            synchronized (sparseArray2) {
                try {
                    PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) sparseArray2.get(intExtra);
                    if (wakeLock != null) {
                        wakeLock.release();
                        sparseArray2.remove(intExtra);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void c(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    public final h d() {
        if (this.f13757a == null) {
            this.f13757a = new h((Object) this, 24);
        }
        return this.f13757a;
    }

    public final IBinder onBind(Intent intent) {
        h d9 = d();
        d9.getClass();
        if (intent == null) {
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new C0402y0(K1.B((Service) d9.f3856b));
        }
        "onBind received unknown action: ".concat(String.valueOf(action));
        return null;
    }

    public final void onCreate() {
        super.onCreate();
        ((Service) d().f3856b).getClass().getSimpleName().concat(" is starting up.");
    }

    public final void onDestroy() {
        ((Service) d().f3856b).getClass().getSimpleName().concat(" is shutting down.");
        super.onDestroy();
    }

    public final void onRebind(Intent intent) {
        d();
        if (intent != null) {
            "onRebind called. action: ".concat(String.valueOf(intent.getAction()));
        }
    }

    public final int onStartCommand(Intent intent, int i6, int i9) {
        h d9 = d();
        if (intent == null) {
            d9.getClass();
            return 2;
        }
        Service service = (Service) d9.f3856b;
        Y y8 = C0389s0.r(service, (U) null, (Long) null).f8737f;
        C0389s0.l(y8);
        String action = intent.getAction();
        y8.f8428o.c(Integer.valueOf(i9), action, "Local AppMeasurementService called. startId, action");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        C0006d dVar = new C0006d(d9, i9, y8, intent);
        K1 B9 = K1.B(service);
        B9.c().v(new C0367k1(d9, B9, (Runnable) dVar));
        return 2;
    }

    public final boolean onUnbind(Intent intent) {
        d();
        if (intent == null) {
            return true;
        }
        "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction()));
        return true;
    }
}
