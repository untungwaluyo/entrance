package I0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import java.util.concurrent.locks.ReentrantLock;

public final class p0 extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2376e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f2377f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ q0 f2378g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p0(q0 q0Var, d dVar) {
        super(2, dVar);
        this.f2378g = q0Var;
    }

    public final d d(d dVar, Object obj) {
        p0 p0Var = new p0(this.f2378g, dVar);
        p0Var.f2377f = obj;
        return p0Var;
    }

    public final Object g(Object obj) {
        Object obj2;
        a0 a0Var;
        C0067y[] yVarArr;
        C0067y yVar;
        a aVar = a.f4149a;
        int i6 = this.f2376e;
        r rVar = r.f2055a;
        boolean z9 = true;
        if (i6 == 0) {
            c.p(obj);
            a0Var = (a0) this.f2377f;
            this.f2377f = a0Var;
            this.f2376e = 1;
            obj2 = a0Var.b(this);
            if (obj2 == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            a0Var = (a0) this.f2377f;
            c.p(obj);
            obj2 = obj;
        } else if (i6 == 2) {
            c.p(obj);
            return rVar;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Boolean) obj2).booleanValue()) {
            return rVar;
        }
        q0 q0Var = this.f2378g;
        E1.c cVar = q0Var.f2390h;
        long[] jArr = (long[]) cVar.f909e;
        ReentrantLock reentrantLock = (ReentrantLock) cVar.f908d;
        reentrantLock.lock();
        try {
            if (!cVar.f907c) {
                reentrantLock.unlock();
                yVarArr = null;
            } else {
                cVar.f907c = false;
                int length = jArr.length;
                yVarArr = new C0067y[length];
                int i9 = 0;
                boolean z10 = false;
                while (i9 < length) {
                    if (jArr[i9] <= 0) {
                        z9 = false;
                    }
                    boolean[] zArr = (boolean[]) cVar.f906b;
                    if (z9 != zArr[i9]) {
                        zArr[i9] = z9;
                        if (z9) {
                            yVar = C0067y.f2417b;
                        } else {
                            yVar = C0067y.f2418c;
                        }
                        z10 = true;
                    } else {
                        yVar = C0067y.f2416a;
                    }
                    yVarArr[i9] = yVar;
                    i9++;
                    z9 = true;
                }
                if (!z10) {
                    yVarArr = null;
                }
                reentrantLock.unlock();
            }
            if (yVarArr != null) {
                Z z11 = Z.f2257b;
                o0 o0Var = new o0(yVarArr, q0Var, a0Var, (d) null);
                this.f2377f = null;
                this.f2376e = 2;
                if (a0Var.a(z11, o0Var, this) == aVar) {
                    return aVar;
                }
            }
            return rVar;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((p0) d((d) obj2, (a0) obj)).g(r.f2055a);
    }
}
