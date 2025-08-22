package M4;

import H7.r;
import L7.d;
import M7.a;
import f0.M;
import f0.N;
import i8.C1137h;
import j8.C1303a;
import kotlin.jvm.internal.t;

public final class F implements C1137h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3942a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3943b;

    public /* synthetic */ F(Object obj, int i6) {
        this.f3942a = i6;
        this.f3943b = obj;
    }

    public final Object c(Object obj, d dVar) {
        Object f9;
        switch (this.f3942a) {
            case 0:
                ((L) this.f3943b).f3959c.set((C0139v) obj);
                return r.f2055a;
            case 1:
                r rVar = (r) obj;
                M m4 = (M) this.f3943b;
                boolean z9 = m4.f15992h.q() instanceof N;
                r rVar2 = r.f2055a;
                if (z9 || (f9 = M.f(m4, true, dVar)) != a.f4149a) {
                    return rVar2;
                }
                return f9;
            default:
                ((t) this.f3943b).f20330a = obj;
                throw new C1303a(this);
        }
    }
}
