package I0;

import H7.r;
import L7.d;
import L7.g;
import M7.a;
import N7.j;
import O0.f;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import kotlin.jvm.internal.k;

public final class O extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2220e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f2221f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ f f2222g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public O(f fVar, d dVar) {
        super(2, dVar);
        this.f2222g = fVar;
    }

    public final d d(d dVar, Object obj) {
        O o5 = new O(this.f2222g, dVar);
        o5.f2221f = obj;
        return o5;
    }

    public final Object g(Object obj) {
        Throwable th;
        X x;
        a aVar = a.f4149a;
        int i6 = this.f2220e;
        if (i6 == 0) {
            c.p(obj);
            g u9 = ((C0964u) this.f2221f).n().u(X.f2248c);
            k.c(u9);
            X x9 = (X) u9;
            x9.f2250b.incrementAndGet();
            try {
                f fVar = this.f2222g;
                this.f2221f = x9;
                this.f2220e = 1;
                Object invoke = fVar.invoke(this);
                if (invoke == aVar) {
                    return aVar;
                }
                x = x9;
                obj = invoke;
            } catch (Throwable th2) {
                Throwable th3 = th2;
                x = x9;
                th = th3;
                if (x.f2250b.decrementAndGet() >= 0) {
                    throw th;
                }
                throw new IllegalStateException("Transaction was never started or was already released.");
            }
        } else if (i6 == 1) {
            x = (X) this.f2221f;
            try {
                c.p(obj);
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (x.f2250b.decrementAndGet() >= 0) {
            return obj;
        }
        throw new IllegalStateException("Transaction was never started or was already released.");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((O) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
