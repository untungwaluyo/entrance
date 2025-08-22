package V5;

import J5.b;
import J5.c;
import W5.l;
import a6.C0270g;
import c6.e;
import id.masook.masookpersonal.data.remote.api.APIServices;
import y5.C1886b;
import y5.C1887c;

public final class i implements C1886b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6135a;

    /* renamed from: b  reason: collision with root package name */
    public final C1887c f6136b;

    /* renamed from: c  reason: collision with root package name */
    public final c f6137c;

    /* renamed from: d  reason: collision with root package name */
    public final H6.c f6138d;

    public /* synthetic */ i(H6.c cVar, C1887c cVar2, c cVar3, int i6) {
        this.f6135a = i6;
        this.f6138d = cVar;
        this.f6136b = cVar2;
        this.f6137c = cVar3;
    }

    public final Object get() {
        switch (this.f6135a) {
            case 0:
                return new h((b) this.f6137c.get(), (M5.b) this.f6138d.get(), (APIServices) this.f6136b.get());
            case 1:
                return new l((b) this.f6137c.get(), (M5.b) this.f6138d.get(), (APIServices) this.f6136b.get());
            case 2:
                return new C0270g((b) this.f6137c.get(), (M5.b) this.f6138d.get(), (APIServices) this.f6136b.get());
            default:
                return new e((b) this.f6137c.get(), (M5.b) this.f6138d.get(), (APIServices) this.f6136b.get());
        }
    }

    public i(C1887c cVar, c cVar2, H6.c cVar3) {
        this.f6135a = 1;
        this.f6136b = cVar;
        this.f6137c = cVar2;
        this.f6138d = cVar3;
    }
}
