package androidx.media;

import E2.e;
import T.c;
import android.os.Build;
import android.os.IBinder;
import java.util.HashMap;
import y1.C1868e;

public final class a implements IBinder.DeathRecipient {

    /* renamed from: a  reason: collision with root package name */
    public final String f7661a;

    /* renamed from: b  reason: collision with root package name */
    public final C1868e f7662b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f7663c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat f7664d;

    public a(MediaBrowserServiceCompat mediaBrowserServiceCompat, String str, int i6, int i9, C1868e eVar) {
        this.f7664d = mediaBrowserServiceCompat;
        this.f7661a = str;
        if (Build.VERSION.SDK_INT >= 28) {
            c.e(str, i6, i9);
        }
        this.f7662b = eVar;
    }

    public final void binderDied() {
        MediaBrowserServiceCompat mediaBrowserServiceCompat = this.f7664d;
        mediaBrowserServiceCompat.f7660c.post(new e((Object) this, 12));
    }
}
