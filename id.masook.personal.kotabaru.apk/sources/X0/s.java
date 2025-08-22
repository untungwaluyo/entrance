package X0;

public final class s extends o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6363a = 1;

    /* renamed from: b  reason: collision with root package name */
    public n f6364b;

    public /* synthetic */ s() {
    }

    public void f(n nVar) {
        switch (this.f6363a) {
            case 1:
                C0244a aVar = (C0244a) this.f6364b;
                if (!aVar.f6299D) {
                    aVar.I();
                    aVar.f6299D = true;
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void g(n nVar) {
        switch (this.f6363a) {
            case 0:
                this.f6364b.B();
                nVar.z(this);
                return;
            default:
                C0244a aVar = (C0244a) this.f6364b;
                int i6 = aVar.f6298C - 1;
                aVar.f6298C = i6;
                if (i6 == 0) {
                    aVar.f6299D = false;
                    aVar.l();
                }
                nVar.z(this);
                return;
        }
    }

    public s(n nVar) {
        this.f6364b = nVar;
    }
}
