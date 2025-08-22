package x3;

public final class g extends h {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f24101e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ k f24102f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(k kVar, int i6) {
        super(kVar);
        this.f24101e = i6;
        this.f24102f = kVar;
    }

    public final float a() {
        switch (this.f24101e) {
            case 0:
                k kVar = this.f24102f;
                return kVar.f24127h + kVar.f24128i;
            case 1:
                k kVar2 = this.f24102f;
                return kVar2.f24127h + kVar2.j;
            default:
                return this.f24102f.f24127h;
        }
    }
}
