package o1;

import N7.c;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import c1.w;
import h1.n;
import l1.q;

/* renamed from: o1.c  reason: case insensitive filesystem */
public final class C1482c extends c {

    /* renamed from: d  reason: collision with root package name */
    public /* synthetic */ Object f21136d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f21137e;

    /* renamed from: f  reason: collision with root package name */
    public int f21138f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1482c(ConstraintTrackingWorker constraintTrackingWorker, c cVar) {
        super(cVar);
        this.f21137e = constraintTrackingWorker;
    }

    public final Object g(Object obj) {
        this.f21136d = obj;
        this.f21138f |= Integer.MIN_VALUE;
        return ConstraintTrackingWorker.d(this.f21137e, (w) null, (n) null, (q) null, this);
    }
}
