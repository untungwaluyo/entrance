package E0;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

public final class e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ Object f900e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ f f901f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(f fVar, d dVar) {
        super(2, dVar);
        this.f901f = fVar;
    }

    public final d d(d dVar, Object obj) {
        e eVar = new e(this.f901f, dVar);
        eVar.f900e = obj;
        return eVar;
    }

    public final Object g(Object obj) {
        c.p(obj);
        C0964u uVar = (C0964u) this.f900e;
        throw null;
    }

    public final Object invoke(Object obj, Object obj2) {
        ((e) d((d) obj2, (C0964u) obj)).g(r.f2055a);
        throw null;
    }
}
