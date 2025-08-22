package W1;

import android.content.IntentFilter;
import android.util.Log;
import d2.m;

public final class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6180a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t f6181b;

    public /* synthetic */ s(t tVar, int i6) {
        this.f6180a = i6;
        this.f6181b = tVar;
    }

    public final void run() {
        switch (this.f6180a) {
            case 0:
                t tVar = this.f6181b;
                tVar.f6186d = tVar.c();
                try {
                    t tVar2 = this.f6181b;
                    tVar2.f6183a.registerReceiver(tVar2.f6188f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    this.f6181b.f6187e = true;
                    return;
                } catch (SecurityException unused) {
                    Log.isLoggable("ConnectivityMonitor", 5);
                    this.f6181b.f6187e = false;
                    return;
                }
            case 1:
                if (this.f6181b.f6187e) {
                    this.f6181b.f6187e = false;
                    t tVar3 = this.f6181b;
                    tVar3.f6183a.unregisterReceiver(tVar3.f6188f);
                    return;
                }
                return;
            default:
                boolean z9 = this.f6181b.f6186d;
                t tVar4 = this.f6181b;
                tVar4.f6186d = tVar4.c();
                if (z9 != this.f6181b.f6186d) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        boolean z10 = this.f6181b.f6186d;
                    }
                    t tVar5 = this.f6181b;
                    m.f().post(new p(1, tVar5, tVar5.f6186d));
                    return;
                }
                return;
        }
    }
}
