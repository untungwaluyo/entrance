package com.google.firebase.sessions;

import M4.e0;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import kotlin.jvm.internal.k;

public final class SessionLifecycleService extends Service {

    /* renamed from: a  reason: collision with root package name */
    public final HandlerThread f14341a = new HandlerThread("FirebaseSessions_HandlerThread");

    /* renamed from: b  reason: collision with root package name */
    public e0 f14342b;

    /* renamed from: c  reason: collision with root package name */
    public Messenger f14343c;

    public final IBinder onBind(Intent intent) {
        Messenger messenger;
        if (intent == null) {
            return null;
        }
        intent.getAction();
        if (Build.VERSION.SDK_INT >= 33) {
            messenger = (Messenger) intent.getParcelableExtra("ClientCallbackMessenger", Messenger.class);
        } else {
            messenger = (Messenger) intent.getParcelableExtra("ClientCallbackMessenger");
        }
        if (messenger != null) {
            Message obtain = Message.obtain((Handler) null, 4, 0, 0);
            obtain.replyTo = messenger;
            e0 e0Var = this.f14342b;
            if (e0Var != null) {
                e0Var.sendMessage(obtain);
            }
        }
        Messenger messenger2 = this.f14343c;
        if (messenger2 != null) {
            return messenger2.getBinder();
        }
        return null;
    }

    public final void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = this.f14341a;
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        k.e(looper, "handlerThread.looper");
        this.f14342b = new e0(looper);
        this.f14343c = new Messenger(this.f14342b);
        Process.myPid();
    }

    public final void onDestroy() {
        super.onDestroy();
        this.f14341a.quit();
    }
}
