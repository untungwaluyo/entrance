package o1;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.bumptech.glide.c;
import f8.C0964u;

/* renamed from: o1.b  reason: case insensitive filesystem */
public final class C1481b extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f21134e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f21135f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1481b(ConstraintTrackingWorker constraintTrackingWorker, d dVar) {
        super(2, dVar);
        this.f21135f = constraintTrackingWorker;
    }

    public final d d(d dVar, Object obj) {
        return new C1481b(this.f21135f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f21134e;
        if (i6 == 0) {
            c.p(obj);
            this.f21134e = 1;
            obj = ConstraintTrackingWorker.e(this.f21135f, this);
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
        return ((C1481b) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
