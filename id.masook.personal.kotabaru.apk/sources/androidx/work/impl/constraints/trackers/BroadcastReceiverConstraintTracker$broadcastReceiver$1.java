package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import j1.C1278d;
import kotlin.jvm.internal.k;

public final class BroadcastReceiverConstraintTracker$broadcastReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1278d f7971a;

    public BroadcastReceiverConstraintTracker$broadcastReceiver$1(C1278d dVar) {
        this.f7971a = dVar;
    }

    public final void onReceive(Context context, Intent intent) {
        k.f(context, "context");
        k.f(intent, "intent");
        this.f7971a.f(intent);
    }
}
