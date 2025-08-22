package x1;

import s1.C1710a;

public final /* synthetic */ class a implements C1710a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f23959a;

    public /* synthetic */ a(b bVar) {
        this.f23959a = bVar;
    }

    public final void b() {
        boolean z9;
        b bVar = this.f23959a;
        if (bVar.f23979r.l() == 1.0f) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9 != bVar.x) {
            bVar.x = z9;
            bVar.f23976o.invalidateSelf();
        }
    }
}
