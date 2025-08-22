package androidx.media;

import T.c;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.HashMap;
import y1.C1867d;
import y1.C1868e;

public final class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7667a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1868e f7668b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f7669c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f7670d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7671e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C1867d f7672f;

    public /* synthetic */ e(C1867d dVar, C1868e eVar, String str, int i6, int i9, Bundle bundle, int i10) {
        this.f7667a = i10;
        this.f7672f = dVar;
        this.f7668b = eVar;
        this.f7669c = str;
        this.f7670d = i6;
        this.f7671e = i9;
    }

    public final void run() {
        switch (this.f7667a) {
            case 0:
                Messenger messenger = (Messenger) this.f7668b.f24377b;
                IBinder binder = messenger.getBinder();
                C1867d dVar = this.f7672f;
                ((MediaBrowserServiceCompat) dVar.f24375b).f7659b.remove(binder);
                new HashMap();
                int i6 = Build.VERSION.SDK_INT;
                String str = this.f7669c;
                if (i6 >= 28) {
                    c.e(str, this.f7670d, this.f7671e);
                }
                ((MediaBrowserServiceCompat) dVar.f24375b).a();
                try {
                    Message obtain = Message.obtain();
                    obtain.what = 2;
                    obtain.arg1 = 2;
                    obtain.setData((Bundle) null);
                    messenger.send(obtain);
                    return;
                } catch (RemoteException unused) {
                    return;
                }
            default:
                C1868e eVar = this.f7668b;
                IBinder binder2 = ((Messenger) eVar.f24377b).getBinder();
                C1867d dVar2 = this.f7672f;
                ((MediaBrowserServiceCompat) dVar2.f24375b).f7659b.remove(binder2);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = (MediaBrowserServiceCompat) dVar2.f24375b;
                MediaBrowserServiceCompat mediaBrowserServiceCompat2 = mediaBrowserServiceCompat;
                a aVar = new a(mediaBrowserServiceCompat2, this.f7669c, this.f7670d, this.f7671e, eVar);
                mediaBrowserServiceCompat.f7659b.put(binder2, aVar);
                try {
                    binder2.linkToDeath(aVar, 0);
                    return;
                } catch (RemoteException unused2) {
                    return;
                }
        }
    }
}
