package y;

/* renamed from: y.k  reason: case insensitive filesystem */
public final class C1859k extends C1856h {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C1860l f24361h;

    public C1859k(C1860l lVar) {
        this.f24361h = lVar;
    }

    public final String h() {
        C1857i iVar = (C1857i) this.f24361h.f24362a.get();
        if (iVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + iVar.f24357a + "]";
    }
}
