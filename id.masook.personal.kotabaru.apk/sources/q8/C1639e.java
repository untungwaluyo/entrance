package q8;

import E1.c;
import I8.F;
import I8.p;
import io.sentry.C1;

/* renamed from: q8.e  reason: case insensitive filesystem */
public final class C1639e extends p {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1640f f22536b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1 f22537c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1639e(C1640f fVar, C1 c12, F f9) {
        super(f9);
        this.f22536b = fVar;
        this.f22537c = c12;
    }

    public final void close() {
        C1640f fVar = this.f22536b;
        C1 c12 = this.f22537c;
        synchronized (fVar) {
            if (!c12.f18016a) {
                c12.f18016a = true;
                super.close();
                ((c) this.f22537c.f18017b).e();
            }
        }
    }
}
