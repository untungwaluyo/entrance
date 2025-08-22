package o1;

import N7.c;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import c1.w;

public final class f extends c {

    /* renamed from: d  reason: collision with root package name */
    public ConstraintTrackingWorker f21150d;

    /* renamed from: e  reason: collision with root package name */
    public w f21151e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f21152f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f21153g;

    /* renamed from: h  reason: collision with root package name */
    public int f21154h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(ConstraintTrackingWorker constraintTrackingWorker, c cVar) {
        super(cVar);
        this.f21153g = constraintTrackingWorker;
    }

    public final Object g(Object obj) {
        this.f21152f = obj;
        this.f21154h |= Integer.MIN_VALUE;
        return ConstraintTrackingWorker.e(this.f21153g, this);
    }
}
