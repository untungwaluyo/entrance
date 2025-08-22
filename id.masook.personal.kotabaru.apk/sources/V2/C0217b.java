package V2;

import android.location.Location;
import f3.C0924a;
import f3.C0927d;
import f3.C0930g;
import f3.C0933j;
import f3.C0939p;
import java.util.Objects;

/* renamed from: V2.b  reason: case insensitive filesystem */
public final /* synthetic */ class C0217b implements C0924a, C0927d, C0930g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0933j f5904a;

    public /* synthetic */ C0217b(C0933j jVar) {
        this.f5904a = jVar;
    }

    public void b() {
        this.f5904a.f16151a.n();
    }

    public /* synthetic */ Object p(C0939p pVar) {
        boolean j = pVar.j();
        C0933j jVar = this.f5904a;
        if (j) {
            jVar.c((Location) pVar.h());
            return null;
        }
        Exception g5 = pVar.g();
        Objects.requireNonNull(g5);
        jVar.b(g5);
        return null;
    }

    public /* synthetic */ void u(C0939p pVar) {
        if (!pVar.j()) {
            Exception g5 = pVar.g();
            Objects.requireNonNull(g5);
            this.f5904a.b(g5);
        }
    }
}
