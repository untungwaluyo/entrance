package f8;

import H7.r;
import L7.d;
import L7.i;
import N7.a;
import V7.p;
import c1.K;
import com.bumptech.glide.c;
import k8.C1375b;

public final class f0 extends C0969z {

    /* renamed from: e  reason: collision with root package name */
    public final d f16241e;

    public f0(i iVar, p pVar) {
        super(iVar, false, 1);
        this.f16241e = ((a) pVar).d(this, this);
    }

    public final void X() {
        try {
            C1375b.h(K.p(this.f16241e), r.f2055a);
        } catch (Throwable th) {
            th = th;
            if (th instanceof B) {
                th = ((B) th).f16195a;
            }
            h(c.f(th));
            throw th;
        }
    }
}
