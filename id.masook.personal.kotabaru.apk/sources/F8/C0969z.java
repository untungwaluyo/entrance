package f8;

import L7.i;

/* renamed from: f8.z  reason: case insensitive filesystem */
public class C0969z extends C0945a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f16292d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0969z(i iVar, boolean z9, int i6) {
        super(iVar, z9);
        this.f16292d = i6;
    }

    public boolean L(Throwable th) {
        switch (this.f16292d) {
            case 1:
                C0966w.n(this.f16223c, th);
                return true;
            default:
                return super.L(th);
        }
    }
}
