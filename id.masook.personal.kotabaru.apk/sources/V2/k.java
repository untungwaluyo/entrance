package V2;

import H2.i;
import P3.d;
import U3.a;
import Y2.l;
import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import java.util.concurrent.Executor;
import y1.C1867d;
import y1.C1868e;

public final class k extends d implements l {

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ int f5918i = 0;

    /* renamed from: h  reason: collision with root package name */
    public final j f5919h;

    public k(j jVar) {
        super("com.google.android.gms.location.ILocationCallback", 3);
        this.f5919h = jVar;
    }

    public final boolean Q(Parcel parcel, int i6) {
        j jVar = this.f5919h;
        if (i6 == 1) {
            C0218c.c(parcel);
            i a3 = jVar.a();
            C1867d dVar = new C1867d((LocationResult) C0218c.a(parcel, LocationResult.CREATOR), 16);
            a3.getClass();
            ((Executor) a3.f1923c).execute(new a((Object) a3, (Object) dVar, 6));
        } else if (i6 == 2) {
            LocationAvailability locationAvailability = (LocationAvailability) C0218c.a(parcel, LocationAvailability.CREATOR);
            C0218c.c(parcel);
            i a7 = jVar.a();
            z4.d dVar2 = new z4.d(14);
            a7.getClass();
            ((Executor) a7.f1923c).execute(new a((Object) a7, (Object) dVar2, 6));
        } else if (i6 != 3) {
            return false;
        } else {
            R();
        }
        return true;
    }

    public final void R() {
        i a3 = this.f5919h.a();
        C1868e eVar = new C1868e(this, 16);
        a3.getClass();
        ((Executor) a3.f1923c).execute(new a((Object) a3, (Object) eVar, 6));
    }
}
