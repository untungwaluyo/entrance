package m1;

import I4.w;
import androidx.work.impl.WorkDatabase;
import c1.G;
import d1.C0836c;
import l1.r;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final w f20536a;

    /* renamed from: b  reason: collision with root package name */
    public final C0836c f20537b;

    /* renamed from: c  reason: collision with root package name */
    public final r f20538c;

    static {
        G.c("WMFgUpdater");
    }

    public o(WorkDatabase workDatabase, C0836c cVar, w wVar) {
        this.f20537b = cVar;
        this.f20536a = wVar;
        this.f20538c = workDatabase.A();
    }
}
