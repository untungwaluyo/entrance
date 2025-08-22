package R8;

import A1.a;
import com.bumptech.glide.c;
import f3.C0927d;
import f3.C0939p;
import f8.C0952h;
import kotlin.jvm.internal.k;
import q8.C1628L;

/* renamed from: R8.s  reason: case insensitive filesystem */
public final class C0182s implements C0171g, C0927d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0952h f5203a;

    public /* synthetic */ C0182s(C0952h hVar) {
        this.f5203a = hVar;
    }

    public void l(C0168d dVar, P p5) {
        k.f(dVar, "call");
        C1628L l5 = p5.f5164a;
        C0952h hVar = this.f5203a;
        if (l5.f22492p) {
            hVar.h(p5.f5165b);
        } else {
            hVar.h(c.f(new a(p5)));
        }
    }

    public void t(C0168d dVar, Throwable th) {
        k.f(dVar, "call");
        this.f5203a.h(c.f(th));
    }

    public void u(C0939p pVar) {
        Exception g5 = pVar.g();
        if (g5 != null) {
            this.f5203a.h(c.f(g5));
        } else if (pVar.f16173d) {
            this.f5203a.n((Throwable) null);
        } else {
            this.f5203a.h(pVar.h());
        }
    }
}
