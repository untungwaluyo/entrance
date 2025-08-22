package O3;

import P3.d;
import P3.j;
import f3.C0933j;

public final class h extends d {

    /* renamed from: h  reason: collision with root package name */
    public final j f4495h;

    /* renamed from: i  reason: collision with root package name */
    public final C0933j f4496i;
    public final /* synthetic */ i j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ i f4497k;

    public h(i iVar, C0933j jVar, String str) {
        this.f4497k = iVar;
        j jVar2 = new j("OnRequestInstallCallback");
        this.j = iVar;
        attachInterface(this, "com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
        this.f4495h = jVar2;
        this.f4496i = jVar;
    }
}
