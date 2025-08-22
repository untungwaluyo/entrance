package b4;

import B4.a;
import B4.b;
import I4.C0093g;
import I4.m;
import X0.l;

public final class n implements b {

    /* renamed from: c  reason: collision with root package name */
    public static final l f8880c = new l(2);

    /* renamed from: d  reason: collision with root package name */
    public static final m f8881d = new m(2);

    /* renamed from: a  reason: collision with root package name */
    public a f8882a;

    /* renamed from: b  reason: collision with root package name */
    public volatile b f8883b;

    public n(l lVar, b bVar) {
        this.f8882a = lVar;
        this.f8883b = bVar;
    }

    public final void a(a aVar) {
        b bVar;
        b bVar2;
        b bVar3 = this.f8883b;
        m mVar = f8881d;
        if (bVar3 != mVar) {
            aVar.f(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f8883b;
            if (bVar != mVar) {
                bVar2 = bVar;
            } else {
                this.f8882a = new C0093g((Object) this.f8882a, (Object) aVar, 4);
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            aVar.f(bVar);
        }
    }

    public final Object get() {
        return this.f8883b.get();
    }
}
