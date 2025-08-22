package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

class MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver extends ResultReceiver {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference f6791a;

    /* JADX WARNING: type inference failed for: r3v3, types: [android.support.v4.media.session.a, java.lang.Object] */
    public final void onReceiveResult(int i6, Bundle bundle) {
        c cVar;
        e eVar = (e) this.f6791a.get();
        if (eVar != null && bundle != null) {
            synchronized (eVar.f6820b) {
                MediaSessionCompat$Token mediaSessionCompat$Token = eVar.f6823e;
                IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                int i9 = b.f6817g;
                if (binder == null) {
                    cVar = null;
                } else {
                    IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof c)) {
                        ? obj = new Object();
                        obj.f6816g = binder;
                        cVar = obj;
                    } else {
                        cVar = (c) queryLocalInterface;
                    }
                }
                mediaSessionCompat$Token.f6796b = cVar;
                MediaSessionCompat$Token mediaSessionCompat$Token2 = eVar.f6823e;
                bundle.getBundle("android.support.v4.media.session.SESSION_TOKEN2_BUNDLE");
                mediaSessionCompat$Token2.getClass();
                eVar.a();
            }
        }
    }
}
