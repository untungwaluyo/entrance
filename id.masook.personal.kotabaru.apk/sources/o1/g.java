package o1;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import c1.w;
import com.bumptech.glide.c;
import f8.C0964u;
import h1.n;
import l1.q;

public final class g extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f21155e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f21156f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ w f21157g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ n f21158h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ q f21159i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(ConstraintTrackingWorker constraintTrackingWorker, w wVar, n nVar, q qVar, d dVar) {
        super(2, dVar);
        this.f21156f = constraintTrackingWorker;
        this.f21157g = wVar;
        this.f21158h = nVar;
        this.f21159i = qVar;
    }

    public final d d(d dVar, Object obj) {
        return new g(this.f21156f, this.f21157g, this.f21158h, this.f21159i, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f21155e;
        if (i6 == 0) {
            c.p(obj);
            this.f21155e = 1;
            obj = ConstraintTrackingWorker.d(this.f21156f, this.f21157g, this.f21158h, this.f21159i, this);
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
        return ((g) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
