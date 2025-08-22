package p1;

import B1.e;
import B1.g;

public final /* synthetic */ class p implements t {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22037a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u f22038b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ float f22039c;

    public /* synthetic */ p(u uVar, float f9, int i6) {
        this.f22037a = i6;
        this.f22038b = uVar;
        this.f22039c = f9;
    }

    public final void run() {
        switch (this.f22037a) {
            case 0:
                u uVar = this.f22038b;
                h hVar = uVar.f22067a;
                float f9 = this.f22039c;
                if (hVar == null) {
                    uVar.f22072f.add(new p(uVar, f9, 0));
                    return;
                }
                float f10 = g.f(hVar.f22007l, hVar.f22008m, f9);
                e eVar = uVar.f22068b;
                eVar.i(eVar.j, f10);
                return;
            case 1:
                u uVar2 = this.f22038b;
                h hVar2 = uVar2.f22067a;
                float f11 = this.f22039c;
                if (hVar2 == null) {
                    uVar2.f22072f.add(new p(uVar2, f11, 1));
                    return;
                } else {
                    uVar2.q((int) g.f(hVar2.f22007l, hVar2.f22008m, f11));
                    return;
                }
            default:
                this.f22038b.s(this.f22039c);
                return;
        }
    }
}
