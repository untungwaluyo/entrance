package j1;

import I4.w;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1;
import c1.G;

/* renamed from: j1.d  reason: case insensitive filesystem */
public abstract class C1278d extends C1280f {

    /* renamed from: f  reason: collision with root package name */
    public final BroadcastReceiverConstraintTracker$broadcastReceiver$1 f19593f = new BroadcastReceiverConstraintTracker$broadcastReceiver$1(this);

    public C1278d(Context context, w wVar) {
        super(context, wVar);
    }

    public final void c() {
        G b9 = G.b();
        int i6 = C1279e.f19594a;
        b9.getClass();
        this.f19596b.registerReceiver(this.f19593f, e());
    }

    public final void d() {
        G b9 = G.b();
        int i6 = C1279e.f19594a;
        b9.getClass();
        this.f19596b.unregisterReceiver(this.f19593f);
    }

    public abstract IntentFilter e();

    public abstract void f(Intent intent);
}
