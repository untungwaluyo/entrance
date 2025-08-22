package io.sentry.android.replay.capture;

import H7.r;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class p extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f18718h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ q f18719i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(q qVar, int i6) {
        super(1);
        this.f18718h = i6;
        this.f18719i = qVar;
    }

    public final Object invoke(Object obj) {
        switch (this.f18718h) {
            case 0:
                m mVar = (m) obj;
                k.f(mVar, "segment");
                if (mVar instanceof k) {
                    k kVar = (k) mVar;
                    q qVar = this.f18719i;
                    k.a(kVar, qVar.f18721s);
                    qVar.m(qVar.k() + 1);
                    qVar.n(kVar.f18711a.f19061u);
                }
                return r.f2055a;
            default:
                m mVar2 = (m) obj;
                k.f(mVar2, "segment");
                if (mVar2 instanceof k) {
                    q qVar2 = this.f18719i;
                    k.a((k) mVar2, qVar2.f18721s);
                    qVar2.m(qVar2.k() + 1);
                }
                return r.f2055a;
        }
    }
}
