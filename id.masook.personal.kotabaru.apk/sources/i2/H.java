package I2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;

public final class H implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final int f2443a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0073e f2444b;

    public H(C0073e eVar, int i6) {
        this.f2444b = eVar;
        this.f2443a = i6;
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        z zVar;
        C0073e eVar = this.f2444b;
        if (iBinder == null) {
            C0073e.y(eVar);
            return;
        }
        synchronized (eVar.f2482h) {
            try {
                C0073e eVar2 = this.f2444b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof z)) {
                    zVar = new z(iBinder);
                } else {
                    zVar = (z) queryLocalInterface;
                }
                eVar2.f2483i = zVar;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        C0073e eVar3 = this.f2444b;
        int i6 = this.f2443a;
        eVar3.getClass();
        J j = new J(eVar3, 0, (Bundle) null);
        F f9 = eVar3.f2480f;
        f9.sendMessage(f9.obtainMessage(7, i6, -1, j));
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        C0073e eVar;
        synchronized (this.f2444b.f2482h) {
            eVar = this.f2444b;
            eVar.f2483i = null;
        }
        int i6 = this.f2443a;
        F f9 = eVar.f2480f;
        f9.sendMessage(f9.obtainMessage(6, i6, 1));
    }
}
