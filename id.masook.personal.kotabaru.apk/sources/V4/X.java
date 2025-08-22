package V4;

import S4.B;
import S4.C;
import S4.n;
import Z4.a;

public final class X implements C {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Class f6004a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Class f6005b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ B f6006c;

    public X(Class cls, Class cls2, B b9) {
        this.f6004a = cls;
        this.f6005b = cls2;
        this.f6006c = b9;
    }

    public final B a(n nVar, a aVar) {
        Class cls = aVar.f6647a;
        if (cls == this.f6004a || cls == this.f6005b) {
            return this.f6006c;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.f6005b.getName() + "+" + this.f6004a.getName() + ",adapter=" + this.f6006c + "]";
    }
}
