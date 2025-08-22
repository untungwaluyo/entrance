package android.support.v4.media;

import I2.C0075g;
import V2.n;
import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.b;
import android.support.v4.media.session.c;
import android.support.v4.media.session.e;
import android.view.KeyEvent;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import y1.C1868e;

public final class f extends MediaBrowser.ConnectionCallback {

    /* renamed from: a  reason: collision with root package name */
    public final C1868e f6790a;

    public f(C1868e eVar) {
        this.f6790a = eVar;
    }

    /* JADX WARNING: type inference failed for: r1v13, types: [android.support.v4.media.session.a, java.lang.Object] */
    public final void onConnected() {
        e eVar;
        MediaBrowser mediaBrowser;
        Bundle extras;
        c cVar;
        MediaSessionCompat$Token mediaSessionCompat$Token;
        C0075g gVar = (C0075g) this.f6790a.f24377b;
        b bVar = (b) gVar.f2500b;
        MediaSessionCompat$Token mediaSessionCompat$Token2 = null;
        if (!(bVar == null || (extras = mediaBrowser.getExtras()) == null)) {
            extras.getInt("extra_service_version", 0);
            IBinder binder = extras.getBinder("extra_messenger");
            if (binder != null) {
                n nVar = new n(6, false);
                nVar.f5930b = new Messenger(binder);
                nVar.f5931c = bVar.f6782c;
                bVar.f6785f = nVar;
                a aVar = bVar.f6783d;
                Messenger messenger = new Messenger(aVar);
                bVar.f6786g = messenger;
                aVar.getClass();
                aVar.f6779b = new WeakReference(messenger);
                try {
                    n nVar2 = bVar.f6785f;
                    Context context = bVar.f6780a;
                    Messenger messenger2 = bVar.f6786g;
                    nVar2.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString("data_package_name", context.getPackageName());
                    bundle.putBundle("data_root_hints", (Bundle) nVar2.f5931c);
                    nVar2.y(6, bundle, messenger2);
                } catch (RemoteException unused) {
                }
            }
            IBinder binder2 = extras.getBinder("extra_session_binder");
            int i6 = b.f6817g;
            if (binder2 == null) {
                cVar = null;
            } else {
                IInterface queryLocalInterface = binder2.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof c)) {
                    ? obj = new Object();
                    obj.f6816g = binder2;
                    cVar = obj;
                } else {
                    cVar = (c) queryLocalInterface;
                }
            }
            if (cVar != null) {
                MediaSession.Token sessionToken = (mediaBrowser = bVar.f6781b).getSessionToken();
                if (sessionToken != null) {
                    mediaSessionCompat$Token = new MediaSessionCompat$Token(sessionToken, cVar);
                } else {
                    mediaSessionCompat$Token = null;
                }
                bVar.f6787h = mediaSessionCompat$Token;
            }
        }
        try {
            Context context2 = (Context) gVar.f2501c;
            b bVar2 = ((e) gVar.f2504f).f6789a;
            if (bVar2.f6787h == null) {
                MediaSession.Token sessionToken2 = bVar2.f6781b.getSessionToken();
                if (sessionToken2 != null) {
                    mediaSessionCompat$Token2 = new MediaSessionCompat$Token(sessionToken2, (c) null);
                }
                bVar2.f6787h = mediaSessionCompat$Token2;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token3 = bVar2.f6787h;
            new HashSet();
            if (mediaSessionCompat$Token3 != null) {
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 24) {
                    eVar = new e(context2, mediaSessionCompat$Token3);
                } else if (i9 >= 23) {
                    eVar = new e(context2, mediaSessionCompat$Token3);
                } else {
                    eVar = new e(context2, mediaSessionCompat$Token3);
                }
                KeyEvent keyEvent = (KeyEvent) ((Intent) gVar.f2502d).getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    eVar.f6819a.dispatchMediaButtonEvent(keyEvent);
                    gVar.j();
                    return;
                }
                throw new IllegalArgumentException("KeyEvent may not be null");
            }
            throw new IllegalArgumentException("sessionToken must not be null");
        } catch (RemoteException unused2) {
        }
    }

    public final void onConnectionFailed() {
        C0075g gVar = (C0075g) this.f6790a.f24377b;
        Object obj = gVar.f2500b;
        gVar.j();
    }

    public final void onConnectionSuspended() {
        C0075g gVar = (C0075g) this.f6790a.f24377b;
        b bVar = (b) gVar.f2500b;
        if (bVar != null) {
            bVar.f6785f = null;
            bVar.f6786g = null;
            bVar.f6787h = null;
            a aVar = bVar.f6783d;
            aVar.getClass();
            aVar.f6779b = new WeakReference((Object) null);
        }
        gVar.j();
    }
}
