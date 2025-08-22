package androidx.media;

import android.os.Bundle;
import android.os.Messenger;
import android.os.Parcelable;
import c.C0426d;
import y1.C1867d;
import y1.C1868e;

public final class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7682a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1868e f7683b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0426d f7684c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C1867d f7685d;

    public h(C1867d dVar, C1868e eVar, String str, C0426d dVar2) {
        this.f7685d = dVar;
        this.f7683b = eVar;
        this.f7684c = dVar2;
    }

    public final void run() {
        switch (this.f7682a) {
            case 0:
                if (((a) ((MediaBrowserServiceCompat) this.f7685d.f24375b).f7659b.get(((Messenger) this.f7683b.f24377b).getBinder())) != null) {
                    C0426d dVar = this.f7684c;
                    if (true && true) {
                        dVar.b(-1, (Bundle) null);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("media_item", (Parcelable) null);
                    dVar.b(0, bundle);
                    return;
                }
                return;
            default:
                if (((a) ((MediaBrowserServiceCompat) this.f7685d.f24375b).f7659b.get(((Messenger) this.f7683b.f24377b).getBinder())) != null) {
                    this.f7684c.b(-1, (Bundle) null);
                    return;
                }
                return;
        }
    }

    public h(C1867d dVar, C1868e eVar, String str, Bundle bundle, C0426d dVar2) {
        this.f7685d = dVar;
        this.f7683b = eVar;
        this.f7684c = dVar2;
    }
}
