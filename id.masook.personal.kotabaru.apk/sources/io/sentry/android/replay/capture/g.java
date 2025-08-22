package io.sentry.android.replay.capture;

import H7.r;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class g extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f18704h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ h f18705i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(h hVar, int i6) {
        super(1);
        this.f18704h = i6;
        this.f18705i = hVar;
    }

    public final Object invoke(Object obj) {
        switch (this.f18704h) {
            case 0:
                m mVar = (m) obj;
                k.f(mVar, "segment");
                if (mVar instanceof k) {
                    h hVar = this.f18705i;
                    hVar.f18710v.add(mVar);
                    hVar.m(hVar.k() + 1);
                }
                return r.f2055a;
            default:
                m mVar2 = (m) obj;
                k.f(mVar2, "segment");
                if (mVar2 instanceof k) {
                    h hVar2 = this.f18705i;
                    hVar2.f18710v.add(mVar2);
                    hVar2.m(hVar2.k() + 1);
                }
                return r.f2055a;
        }
    }
}
