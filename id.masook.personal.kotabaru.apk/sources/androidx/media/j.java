package androidx.media;

import K4.c;
import android.service.media.MediaBrowserService;

public class j extends i {
    public final void onLoadItem(String str, MediaBrowserService.Result result) {
        c cVar = new c((Object) result, 21);
        MediaBrowserServiceCompat mediaBrowserServiceCompat = ((b) this.f7686a).f7665g;
        ((MediaBrowserService.Result) cVar.f3545b).sendResult((Object) null);
    }
}
