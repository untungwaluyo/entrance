package I2;

import F2.b;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

public final class I extends x {

    /* renamed from: g  reason: collision with root package name */
    public final IBinder f2445g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C0073e f2446h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public I(C0073e eVar, int i6, IBinder iBinder, Bundle bundle) {
        super(eVar, i6, bundle);
        this.f2446h = eVar;
        this.f2445g = iBinder;
    }

    public final void a(b bVar) {
        C0071c cVar = this.f2446h.f2489p;
        if (cVar != null) {
            cVar.g(bVar);
        }
        System.currentTimeMillis();
    }

    public final boolean b() {
        IInterface o5;
        IBinder iBinder = this.f2445g;
        try {
            D.g(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            C0073e eVar = this.f2446h;
            if (eVar.u().equals(interfaceDescriptor) && (o5 = eVar.o(iBinder)) != null && (C0073e.z(eVar, 2, 4, o5) || C0073e.z(eVar, 3, 4, o5))) {
                eVar.f2493t = null;
                C0070b bVar = eVar.f2488o;
                if (bVar == null) {
                    return true;
                }
                bVar.e();
                return true;
            }
        } catch (RemoteException unused) {
        }
        return false;
    }
}
