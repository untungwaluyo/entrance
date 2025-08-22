package j0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f19580e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f19581f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ j f19582g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(p pVar, d dVar) {
        super(2, dVar);
        this.f19582g = (j) pVar;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [N7.j, V7.p] */
    public final d d(d dVar, Object obj) {
        c cVar = new c(this.f19582g, dVar);
        cVar.f19581f = obj;
        return cVar;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [N7.j, V7.p] */
    public final Object g(Object obj) {
        Object obj2 = a.f4149a;
        int i6 = this.f19580e;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            this.f19580e = 1;
            obj = this.f19582g.invoke((b) this.f19581f, this);
            if (obj == obj2) {
                return obj2;
            }
        } else if (i6 == 1) {
            com.bumptech.glide.c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b bVar = (b) obj;
        k.d(bVar, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        ((AtomicBoolean) bVar.f19579b.f17359b).set(true);
        return bVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c) d((d) obj2, (b) obj)).g(r.f2055a);
    }
}
