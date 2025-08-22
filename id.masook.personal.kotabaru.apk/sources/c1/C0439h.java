package c1;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.work.CoroutineWorker;
import com.bumptech.glide.c;
import f8.C0964u;

/* renamed from: c1.h  reason: case insensitive filesystem */
public final class C0439h extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f9031e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ CoroutineWorker f9032f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0439h(CoroutineWorker coroutineWorker, d dVar) {
        super(2, dVar);
        this.f9032f = coroutineWorker;
    }

    public final d d(d dVar, Object obj) {
        return new C0439h(this.f9032f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f9031e;
        if (i6 == 0) {
            c.p(obj);
            this.f9031e = 1;
            obj = this.f9032f.c(this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0439h) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
