package y;

/* renamed from: y.i  reason: case insensitive filesystem */
public final class C1857i {

    /* renamed from: a  reason: collision with root package name */
    public Object f24357a;

    /* renamed from: b  reason: collision with root package name */
    public C1860l f24358b;

    /* renamed from: c  reason: collision with root package name */
    public C1862n f24359c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f24360d;

    public final void a(Object obj) {
        this.f24360d = true;
        C1860l lVar = this.f24358b;
        if (lVar != null && lVar.f24363b.j(obj)) {
            this.f24357a = null;
            this.f24358b = null;
            this.f24359c = null;
        }
    }

    public final void b(Throwable th) {
        this.f24360d = true;
        C1860l lVar = this.f24358b;
        if (lVar != null && lVar.f24363b.k(th)) {
            this.f24357a = null;
            this.f24358b = null;
            this.f24359c = null;
        }
    }

    public final void finalize() {
        C1862n nVar;
        C1860l lVar = this.f24358b;
        if (lVar != null) {
            C1859k kVar = lVar.f24363b;
            if (!kVar.isDone()) {
                kVar.k(new C1850b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f24357a, 1));
            }
        }
        if (!this.f24360d && (nVar = this.f24359c) != null) {
            nVar.j((Object) null);
        }
    }
}
