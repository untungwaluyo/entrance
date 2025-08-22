package J5;

import H6.n;
import android.content.Context;
import b3.C0403z;
import id.masook.masookpersonal.data.remote.api.APIServices;
import y5.C1886b;

public final class c implements C1886b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3173a;

    /* renamed from: b  reason: collision with root package name */
    public final n f3174b;

    public /* synthetic */ c(n nVar, int i6) {
        this.f3173a = i6;
        this.f3174b = nVar;
    }

    public final Object get() {
        switch (this.f3173a) {
            case 0:
                return new b((Context) this.f3174b.get());
            case 1:
                return new M5.c((Context) this.f3174b.get());
            case 2:
                this.f3174b.get();
                return new Object();
            default:
                APIServices b9 = C0403z.b((Context) this.f3174b.get());
                if (b9 != null) {
                    return b9;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    public c(C0403z zVar, n nVar) {
        this.f3173a = 3;
        this.f3174b = nVar;
    }
}
