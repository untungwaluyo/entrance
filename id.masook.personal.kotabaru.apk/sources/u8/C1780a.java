package u8;

import h0.C1015a;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashSet;
import java.util.TimeZone;
import kotlin.jvm.internal.k;
import q8.C1633Q;
import q8.C1647m;
import r8.C1683e;
import v8.f;

/* renamed from: u8.a  reason: case insensitive filesystem */
public final class C1780a {

    /* renamed from: a  reason: collision with root package name */
    public final o f23497a;

    /* renamed from: b  reason: collision with root package name */
    public final f f23498b;

    /* renamed from: c  reason: collision with root package name */
    public final f f23499c;

    public C1780a(o oVar, f fVar, f fVar2) {
        k.f(oVar, "call");
        this.f23497a = oVar;
        this.f23498b = fVar;
        this.f23499c = fVar2;
    }

    public final void a(p pVar) {
        k.f(pVar, "connection");
        o oVar = this.f23497a;
        oVar.getClass();
        TimeZone timeZone = C1683e.f22887a;
        if (oVar.f23554h == null) {
            oVar.f23554h = pVar;
            pVar.f23577s.add(new m(oVar, oVar.f23552f));
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final void b(e eVar) {
        k.f(eVar, "connectPlan");
        this.f23497a.f23560o.add(eVar);
    }

    public final void c(C1633Q q5) {
        k.f(q5, "route");
        this.f23497a.getClass();
        k.f(q5.f22502c, "inetSocketAddress");
    }

    public final p d() {
        return this.f23497a.f23554h;
    }

    public final void e(C1633Q q5, IOException iOException) {
        k.f(q5, "route");
        this.f23497a.getClass();
        k.f(q5.f22502c, "inetSocketAddress");
    }

    public final void f(C1633Q q5) {
        k.f(q5, "route");
        this.f23497a.getClass();
        k.f(q5.f22502c, "inetSocketAddress");
    }

    public final void g(C1647m mVar) {
        k.f(mVar, "connection");
        this.f23497a.getClass();
    }

    public final void h(p pVar) {
        k.f(pVar, "connection");
        pVar.f23569k.getClass();
        k.f(this.f23497a, "call");
    }

    public final void i(p pVar) {
    }

    public final boolean j() {
        return !k.a(this.f23499c.f23794e.f22451b, "GET");
    }

    public final boolean k() {
        return this.f23497a.f23558m;
    }

    public final void l(p pVar) {
    }

    public final Socket m() {
        return this.f23497a.h();
    }

    public final void n(e eVar) {
        k.f(eVar, "connectPlan");
        this.f23497a.f23560o.remove(eVar);
    }

    public final void o(C1633Q q5) {
        k.f(q5, "route");
        C1015a aVar = this.f23497a.f23547a.f22440z;
        synchronized (aVar) {
            ((LinkedHashSet) aVar.f16829a).remove(q5);
        }
    }
}
