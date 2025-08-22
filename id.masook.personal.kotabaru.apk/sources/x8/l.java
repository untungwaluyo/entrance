package x8;

import H7.r;
import V7.a;

public final /* synthetic */ class l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f24254a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f24255b;

    public /* synthetic */ l(q qVar, int i6, C1846b bVar) {
        this.f24254a = qVar;
        this.f24255b = i6;
    }

    public final Object invoke() {
        q qVar = this.f24254a;
        int i6 = this.f24255b;
        qVar.f24272k.getClass();
        synchronized (qVar) {
            qVar.f24285y.remove(Integer.valueOf(i6));
        }
        return r.f2055a;
    }
}
