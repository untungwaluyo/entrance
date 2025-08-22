package T3;

public final class k extends f {

    /* renamed from: d  reason: collision with root package name */
    public final transient m f5472d;

    /* renamed from: e  reason: collision with root package name */
    public final transient l f5473e;

    public k(m mVar, l lVar) {
        this.f5472d = mVar;
        this.f5473e = lVar;
    }

    public final int a(Object[] objArr) {
        return this.f5473e.a(objArr);
    }

    public final boolean contains(Object obj) {
        if (this.f5472d.get(obj) != null) {
            return true;
        }
        return false;
    }

    public final d g() {
        throw null;
    }

    /* renamed from: k */
    public final p iterator() {
        return this.f5473e.listIterator(0);
    }

    public final int size() {
        return this.f5472d.f5483f;
    }
}
