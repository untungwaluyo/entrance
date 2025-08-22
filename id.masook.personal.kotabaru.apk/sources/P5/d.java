package P5;

import S5.e;
import T5.b;
import b6.C0410b;
import e6.C0875b;
import f6.C0942b;
import id.masook.masookpersonal.data.remote.api.APIServices;
import y5.C1886b;
import y5.C1887c;

public final class d implements C1886b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4588a;

    /* renamed from: b  reason: collision with root package name */
    public final C1887c f4589b;

    public /* synthetic */ d(C1887c cVar, int i6) {
        this.f4588a = i6;
        this.f4589b = cVar;
    }

    public final Object get() {
        switch (this.f4588a) {
            case 0:
                return new c((APIServices) this.f4589b.get());
            case 1:
                return new e((APIServices) this.f4589b.get());
            case 2:
                return new b((APIServices) this.f4589b.get());
            case 3:
                return new C0410b((APIServices) this.f4589b.get());
            case 4:
                return new C0875b((APIServices) this.f4589b.get());
            default:
                return new C0942b((APIServices) this.f4589b.get());
        }
    }
}
