package j8;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import h8.i;
import i8.C1136g;
import java.util.concurrent.atomic.AtomicInteger;

public final class m extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f19762e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C1136g[] f19763f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f19764g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f19765h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ i f19766i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(C1136g[] gVarArr, int i6, AtomicInteger atomicInteger, i iVar, d dVar) {
        super(2, dVar);
        this.f19763f = gVarArr;
        this.f19764g = i6;
        this.f19765h = atomicInteger;
        this.f19766i = iVar;
    }

    public final d d(d dVar, Object obj) {
        return new m(this.f19763f, this.f19764g, this.f19765h, this.f19766i, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f19762e;
        AtomicInteger atomicInteger = this.f19765h;
        i iVar = this.f19766i;
        if (i6 == 0) {
            c.p(obj);
            C1136g[] gVarArr = this.f19763f;
            int i9 = this.f19764g;
            C1136g gVar = gVarArr[i9];
            l lVar = new l(iVar, i9);
            this.f19762e = 1;
            if (gVar.b(lVar, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Throwable th) {
                if (atomicInteger.decrementAndGet() == 0) {
                    iVar.f((Throwable) null);
                }
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (atomicInteger.decrementAndGet() == 0) {
            iVar.f((Throwable) null);
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((m) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
