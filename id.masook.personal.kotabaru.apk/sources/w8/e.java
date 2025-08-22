package w8;

import I8.C0109i;
import I8.F;
import I8.I;
import I8.r;
import kotlin.jvm.internal.k;
import r8.C1681c;

public final class e implements F {

    /* renamed from: a  reason: collision with root package name */
    public final r f23943a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f23944b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g f23945c;

    public e(g gVar) {
        this.f23945c = gVar;
        this.f23943a = new r(gVar.f23951d.f2847a.G());
    }

    public final I G() {
        return this.f23943a;
    }

    public final void U(C0109i iVar, long j) {
        k.f(iVar, "source");
        if (!this.f23944b) {
            C1681c.a(iVar.f2893b, 0, j);
            this.f23945c.f23951d.U(iVar, j);
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final void close() {
        if (!this.f23944b) {
            this.f23944b = true;
            g gVar = this.f23945c;
            gVar.getClass();
            r rVar = this.f23943a;
            I i6 = rVar.f2907e;
            rVar.f2907e = I.f2865d;
            i6.a();
            i6.b();
            gVar.f23952e = 3;
        }
    }

    public final void flush() {
        if (!this.f23944b) {
            this.f23945c.f23951d.flush();
        }
    }
}
