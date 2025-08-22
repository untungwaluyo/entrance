package com.google.android.gms.cloudmessaging;

import E2.a;
import E2.k;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.lang.ref.SoftReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public abstract class CloudMessagingReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static SoftReference f13181a;

    /* renamed from: b  reason: collision with root package name */
    public static SoftReference f13182b;

    public abstract int a(Context context, a aVar);

    public final void onReceive(Context context, Intent intent) {
        ExecutorService executorService;
        ExecutorService executorService2;
        if (intent != null) {
            boolean isOrderedBroadcast = isOrderedBroadcast();
            BroadcastReceiver.PendingResult goAsync = goAsync();
            synchronized (CloudMessagingReceiver.class) {
                try {
                    SoftReference softReference = f13181a;
                    if (softReference != null) {
                        executorService = (ExecutorService) softReference.get();
                    } else {
                        executorService = null;
                    }
                    if (executorService == null) {
                        executorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new N2.a("firebase-iid-executor")));
                        f13181a = new SoftReference(executorService);
                    }
                    executorService2 = executorService;
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            executorService2.execute(new k(this, intent, context, isOrderedBroadcast, goAsync));
        }
    }

    public void b(Bundle bundle) {
    }
}
