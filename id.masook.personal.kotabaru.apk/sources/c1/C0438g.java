package c1;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import androidx.work.CoroutineWorker;
import com.bumptech.glide.c;
import f8.C0964u;

/* renamed from: c1.g  reason: case insensitive filesystem */
public final class C0438g extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f9029e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ CoroutineWorker f9030f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0438g(CoroutineWorker coroutineWorker, d dVar) {
        super(2, dVar);
        this.f9030f = coroutineWorker;
    }

    public final d d(d dVar, Object obj) {
        return new C0438g(this.f9030f, dVar);
    }

    public final Object g(Object obj) {
        int i6 = this.f9029e;
        if (i6 == 0) {
            c.p(obj);
            this.f9029e = 1;
            this.f9030f.getClass();
            throw new IllegalStateException("Not implemented");
        } else if (i6 == 1) {
            c.p(obj);
            return obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) obj2;
        r rVar = r.f2055a;
        ((C0438g) d(dVar, (C0964u) obj)).g(rVar);
        return rVar;
    }
}
