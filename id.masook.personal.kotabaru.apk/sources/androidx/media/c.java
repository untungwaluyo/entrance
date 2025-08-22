package androidx.media;

public class c extends b {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat f7666h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        super(mediaBrowserServiceCompat);
        this.f7666h = mediaBrowserServiceCompat;
    }

    public final void q() {
        int i6 = l.f7687a;
        i iVar = new i(this.f7666h, this);
        this.f2684c = iVar;
        iVar.onCreate();
    }
}
