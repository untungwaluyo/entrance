package androidx.media;

import I4.w;

public class b extends w {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat f7665g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        super(mediaBrowserServiceCompat);
        this.f7665g = mediaBrowserServiceCompat;
    }

    public void q() {
        i iVar = new i(this.f7665g, this);
        this.f2684c = iVar;
        iVar.onCreate();
    }
}
