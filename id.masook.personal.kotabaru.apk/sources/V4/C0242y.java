package V4;

import S4.B;
import S4.C;
import S4.n;
import Z4.a;
import h6.C1059n;

/* renamed from: V4.y  reason: case insensitive filesystem */
public final class C0242y implements C {

    /* renamed from: a  reason: collision with root package name */
    public final a f6088a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f6089b;

    /* renamed from: c  reason: collision with root package name */
    public final C1059n f6090c;

    public C0242y(C1059n nVar, a aVar, boolean z9) {
        this.f6090c = nVar;
        this.f6088a = aVar;
        this.f6089b = z9;
    }

    public final B a(n nVar, a aVar) {
        a aVar2 = this.f6088a;
        if (aVar2 == null) {
            Class cls = aVar.f6647a;
            throw null;
        } else if (aVar2.equals(aVar) || (this.f6089b && aVar2.f6648b == aVar.f6647a)) {
            return new C0243z(this.f6090c, nVar, aVar, this, true);
        } else {
            return null;
        }
    }
}
