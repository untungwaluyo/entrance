package androidx.lifecycle;

public final class D implements G {

    /* renamed from: a  reason: collision with root package name */
    public final C f7567a;

    /* renamed from: b  reason: collision with root package name */
    public final G f7568b;

    /* renamed from: c  reason: collision with root package name */
    public int f7569c = -1;

    public D(C c9, G g5) {
        this.f7567a = c9;
        this.f7568b = g5;
    }

    public final void a(Object obj) {
        int i6 = this.f7569c;
        int i9 = this.f7567a.f7564g;
        if (i6 != i9) {
            this.f7569c = i9;
            this.f7568b.a(obj);
        }
    }
}
