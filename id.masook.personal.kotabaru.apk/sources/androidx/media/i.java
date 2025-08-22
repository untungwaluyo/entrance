package androidx.media;

import I4.w;
import T.c;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Messenger;
import android.service.media.MediaBrowserService;
import java.util.ArrayList;
import java.util.HashMap;

public class i extends MediaBrowserService {

    /* renamed from: a  reason: collision with root package name */
    public final w f7686a;

    public i(Context context, w wVar) {
        attachBaseContext(context);
        this.f7686a = wVar;
    }

    public final MediaBrowserService.BrowserRoot onGetRoot(String str, int i6, Bundle bundle) {
        Bundle bundle2;
        android.support.v4.media.session.i.o(bundle);
        if (bundle == null) {
            bundle2 = null;
        } else {
            bundle2 = new Bundle(bundle);
        }
        w wVar = this.f7686a;
        MediaBrowserServiceCompat mediaBrowserServiceCompat = (MediaBrowserServiceCompat) wVar.f2686e;
        if (!(bundle2 == null || bundle2.getInt("extra_client_version", 0) == 0)) {
            bundle2.remove("extra_client_version");
            wVar.f2685d = new Messenger(mediaBrowserServiceCompat.f7660c);
            Bundle bundle3 = new Bundle();
            bundle3.putInt("extra_service_version", 2);
            bundle3.putBinder("extra_messenger", ((Messenger) wVar.f2685d).getBinder());
            ((ArrayList) wVar.f2683b).add(bundle3);
        }
        new HashMap();
        if (Build.VERSION.SDK_INT >= 28) {
            c.e(str, -1, i6);
        }
        mediaBrowserServiceCompat.a();
        return null;
    }

    public final void onLoadChildren(String str, MediaBrowserService.Result result) {
        w wVar = this.f7686a;
        wVar.getClass();
        ((MediaBrowserServiceCompat) wVar.f2686e).b();
    }
}
