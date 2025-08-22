package R5;

import H6.c;
import M5.b;
import V5.i;
import W5.l;
import Z5.e;
import id.masook.masookpersonal.data.remote.api.APIServices;
import n6.C1465r;
import y5.C1886b;
import y5.C1887c;

public final class f implements C1886b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5045a;

    /* renamed from: b  reason: collision with root package name */
    public final C1887c f5046b;

    /* renamed from: c  reason: collision with root package name */
    public final c f5047c;

    /* renamed from: d  reason: collision with root package name */
    public final C1886b f5048d;

    public /* synthetic */ f(C1887c cVar, c cVar2, C1886b bVar, int i6) {
        this.f5045a = i6;
        this.f5046b = cVar;
        this.f5047c = cVar2;
        this.f5048d = bVar;
    }

    public final Object get() {
        switch (this.f5045a) {
            case 0:
                return new e((APIServices) this.f5046b.get(), (b) this.f5047c.get(), (M5.c) ((J5.c) this.f5048d).get());
            case 1:
                return new e((APIServices) this.f5046b.get(), (b) this.f5047c.get(), (W6.f) ((J5.c) this.f5048d).get());
            default:
                return new C1465r((l) ((i) this.f5046b).get(), (b) this.f5047c.get(), (c6.e) ((i) this.f5048d).get());
        }
    }
}
