package E2;

import android.os.Bundle;
import android.util.Log;
import f3.C0933j;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final int f979a;

    /* renamed from: b  reason: collision with root package name */
    public final C0933j f980b = new C0933j();

    /* renamed from: c  reason: collision with root package name */
    public final int f981c;

    /* renamed from: d  reason: collision with root package name */
    public final Bundle f982d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f983e;

    public o(int i6, int i9, Bundle bundle, int i10) {
        this.f983e = i10;
        this.f979a = i6;
        this.f981c = i9;
        this.f982d = bundle;
    }

    public final boolean a() {
        switch (this.f983e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public final void b(p pVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
            pVar.toString();
        }
        this.f980b.f16151a.l(pVar);
    }

    public final String toString() {
        return "Request { what=" + this.f981c + " id=" + this.f979a + " oneWay=" + a() + "}";
    }
}
