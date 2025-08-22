package com.google.android.gms.measurement;

import K4.c;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import androidx.legacy.content.WakefulBroadcastReceiver;
import b3.C0389s0;
import b3.Y;
import com.google.android.gms.internal.measurement.U;

public final class AppMeasurementReceiver extends WakefulBroadcastReceiver {

    /* renamed from: c  reason: collision with root package name */
    public c f13756c;

    public final void onReceive(Context context, Intent intent) {
        if (this.f13756c == null) {
            this.f13756c = new c((Object) this, 22);
        }
        c cVar = this.f13756c;
        cVar.getClass();
        Y y8 = C0389s0.r(context, (U) null, (Long) null).f8737f;
        C0389s0.l(y8);
        if (intent == null) {
            y8.j.a("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        y8.f8428o.b(action, "Local receiver got");
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            y8.f8428o.a("Starting wakeful intent.");
            ((AppMeasurementReceiver) cVar.f3545b).getClass();
            SparseArray sparseArray = WakefulBroadcastReceiver.f7549a;
            synchronized (sparseArray) {
                try {
                    int i6 = WakefulBroadcastReceiver.f7550b;
                    int i9 = i6 + 1;
                    WakefulBroadcastReceiver.f7550b = i9;
                    if (i9 <= 0) {
                        WakefulBroadcastReceiver.f7550b = 1;
                    }
                    className.putExtra("androidx.contentpager.content.wakelockid", i6);
                    ComponentName startService = context.startService(className);
                    if (startService != null) {
                        PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + startService.flattenToShortString());
                        newWakeLock.setReferenceCounted(false);
                        newWakeLock.acquire(60000);
                        sparseArray.put(i6, newWakeLock);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
            y8.j.a("Install Referrer Broadcasts are deprecated");
        }
    }
}
