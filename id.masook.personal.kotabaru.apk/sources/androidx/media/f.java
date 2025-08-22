package androidx.media;

import android.os.IBinder;
import android.os.Messenger;
import y1.C1867d;
import y1.C1868e;

public final class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7673a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1868e f7674b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1867d f7675c;

    public /* synthetic */ f(C1867d dVar, C1868e eVar, int i6) {
        this.f7673a = i6;
        this.f7675c = dVar;
        this.f7674b = eVar;
    }

    public final void run() {
        switch (this.f7673a) {
            case 0:
                a aVar = (a) ((MediaBrowserServiceCompat) this.f7675c.f24375b).f7659b.remove(((Messenger) this.f7674b.f24377b).getBinder());
                if (aVar != null) {
                    ((Messenger) aVar.f7662b.f24377b).getBinder().unlinkToDeath(aVar, 0);
                    return;
                }
                return;
            default:
                IBinder binder = ((Messenger) this.f7674b.f24377b).getBinder();
                a aVar2 = (a) ((MediaBrowserServiceCompat) this.f7675c.f24375b).f7659b.remove(binder);
                if (aVar2 != null) {
                    binder.unlinkToDeath(aVar2, 0);
                    return;
                }
                return;
        }
    }
}
