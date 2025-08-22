package w8;

import I8.A;
import I8.C0109i;
import I8.F;
import I8.I;
import I8.r;
import kotlin.jvm.internal.k;

public final class b implements F {

    /* renamed from: a  reason: collision with root package name */
    public final r f23935a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f23936b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g f23937c;

    public b(g gVar) {
        this.f23937c = gVar;
        this.f23935a = new r(gVar.f23951d.f2847a.G());
    }

    public final I G() {
        return this.f23935a;
    }

    public final void U(C0109i iVar, long j) {
        k.f(iVar, "source");
        if (this.f23936b) {
            throw new IllegalStateException("closed");
        } else if (j != 0) {
            g gVar = this.f23937c;
            A a3 = gVar.f23951d;
            if (!a3.f2849c) {
                a3.f2848b.J0(j);
                a3.b();
                A a7 = gVar.f23951d;
                a7.f0("\r\n");
                a7.U(iVar, j);
                a7.f0("\r\n");
                return;
            }
            throw new IllegalStateException("closed");
        }
    }

    public final synchronized void close() {
        if (!this.f23936b) {
            this.f23936b = true;
            this.f23937c.f23951d.f0("0\r\n\r\n");
            g gVar = this.f23937c;
            r rVar = this.f23935a;
            gVar.getClass();
            I i6 = rVar.f2907e;
            rVar.f2907e = I.f2865d;
            i6.a();
            i6.b();
            this.f23937c.f23952e = 3;
        }
    }

    public final synchronized void flush() {
        if (!this.f23936b) {
            this.f23937c.f23951d.flush();
        }
    }
}
