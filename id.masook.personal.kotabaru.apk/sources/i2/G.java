package I2;

import P3.d;
import U2.a;
import V2.l;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

public final class G extends d {

    /* renamed from: h  reason: collision with root package name */
    public C0073e f2441h;

    /* renamed from: i  reason: collision with root package name */
    public final int f2442i;

    public G(C0073e eVar, int i6) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 2);
        this.f2441h = eVar;
        this.f2442i = i6;
    }

    public final boolean P(int i6, Parcel parcel, Parcel parcel2) {
        C0085q qVar;
        if (i6 == 1) {
            a.b(parcel);
            D.h(this.f2441h, "onPostInitComplete can be called only once per call to getRemoteService");
            C0073e eVar = this.f2441h;
            eVar.getClass();
            I i9 = new I(eVar, parcel.readInt(), parcel.readStrongBinder(), (Bundle) a.a(parcel, Bundle.CREATOR));
            F f9 = eVar.f2480f;
            f9.sendMessage(f9.obtainMessage(1, this.f2442i, -1, i9));
            this.f2441h = null;
        } else if (i6 == 2) {
            parcel.readInt();
            Bundle bundle = (Bundle) a.a(parcel, Bundle.CREATOR);
            a.b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else if (i6 != 3) {
            return false;
        } else {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            K k2 = (K) a.a(parcel, K.CREATOR);
            a.b(parcel);
            C0073e eVar2 = this.f2441h;
            D.h(eVar2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            D.g(k2);
            eVar2.f2495v = k2;
            if (eVar2 instanceof l) {
                C0076h hVar = k2.f2451d;
                C0084p b9 = C0084p.b();
                if (hVar == null) {
                    qVar = null;
                } else {
                    qVar = hVar.f2505a;
                }
                synchronized (b9) {
                    if (qVar == null) {
                        qVar = C0084p.f2541c;
                    } else {
                        C0085q qVar2 = (C0085q) b9.f2542a;
                        if (qVar2 != null) {
                            if (qVar2.f2543a < qVar.f2543a) {
                            }
                        }
                    }
                    b9.f2542a = qVar;
                }
            }
            Bundle bundle2 = k2.f2448a;
            D.h(this.f2441h, "onPostInitComplete can be called only once per call to getRemoteService");
            C0073e eVar3 = this.f2441h;
            eVar3.getClass();
            I i10 = new I(eVar3, readInt, readStrongBinder, bundle2);
            F f10 = eVar3.f2480f;
            f10.sendMessage(f10.obtainMessage(1, this.f2442i, -1, i10));
            this.f2441h = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
