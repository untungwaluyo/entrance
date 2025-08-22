package x8;

import H7.r;
import V7.a;
import java.io.IOException;

public final /* synthetic */ class i implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f24243a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f24244b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f24245c;

    public /* synthetic */ i(q qVar, int i6, long j) {
        this.f24243a = qVar;
        this.f24244b = i6;
        this.f24245c = j;
    }

    public final Object invoke() {
        q qVar = this.f24243a;
        try {
            qVar.f24284w.r(this.f24244b, this.f24245c);
        } catch (IOException e9) {
            C1846b bVar = C1846b.PROTOCOL_ERROR;
            qVar.a(bVar, bVar, e9);
        }
        return r.f2055a;
    }
}
