package Q5;

import J5.b;
import J5.c;
import U5.k;
import X5.e;
import id.masook.masookpersonal.data.remote.api.APIServices;
import y5.C1886b;
import y5.C1887c;

public final class i implements C1886b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4860a;

    /* renamed from: b  reason: collision with root package name */
    public final C1887c f4861b;

    /* renamed from: c  reason: collision with root package name */
    public final c f4862c;

    public /* synthetic */ i(C1887c cVar, c cVar2, int i6) {
        this.f4860a = i6;
        this.f4861b = cVar;
        this.f4862c = cVar2;
    }

    public final Object get() {
        switch (this.f4860a) {
            case 0:
                return new h((APIServices) this.f4861b.get(), (b) this.f4862c.get());
            case 1:
                return new k((APIServices) this.f4861b.get(), (b) this.f4862c.get());
            default:
                return new e((APIServices) this.f4861b.get(), (b) this.f4862c.get());
        }
    }
}
