package Y5;

import J5.b;
import J5.c;
import Q5.h;
import Q5.i;
import id.masook.masookpersonal.data.remote.api.APIServices;
import y5.C1886b;
import y5.C1887c;

public final class f implements C1886b {

    /* renamed from: a  reason: collision with root package name */
    public final C1887c f6549a;

    /* renamed from: b  reason: collision with root package name */
    public final c f6550b;

    /* renamed from: c  reason: collision with root package name */
    public final c f6551c;

    /* renamed from: d  reason: collision with root package name */
    public final i f6552d;

    public f(C1887c cVar, c cVar2, c cVar3, i iVar) {
        this.f6549a = cVar;
        this.f6550b = cVar2;
        this.f6551c = cVar3;
        this.f6552d = iVar;
    }

    public final Object get() {
        return new e((APIServices) this.f6549a.get(), (b) this.f6550b.get(), (W6.f) this.f6551c.get(), (h) this.f6552d.get());
    }
}
