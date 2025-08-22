package V2;

import I2.D;
import W6.d;
import Y2.b;
import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.location.LocationResult;
import f3.C0933j;
import io.sentry.hints.i;
import java.util.List;
import kotlin.jvm.internal.k;

public final class g extends b {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f5912b = 0;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f5913c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f5914d;

    public g(l lVar, C0933j jVar) {
        this.f5913c = jVar;
        this.f5914d = lVar;
    }

    public final void a(LocationResult locationResult) {
        Location location;
        Location location2;
        switch (this.f5912b) {
            case 0:
                C0933j jVar = (C0933j) this.f5913c;
                List list = locationResult.f13752a;
                int size = list.size();
                if (size == 0) {
                    location = null;
                } else {
                    location = (Location) list.get(size - 1);
                }
                jVar.c(location);
                try {
                    D.e("GetCurrentLocation", "Listener type must not be empty");
                    ((l) this.f5914d).C(new H2.g(this, "GetCurrentLocation"), false, new C0933j());
                    return;
                } catch (RemoteException unused) {
                    return;
                }
            default:
                k.f(locationResult, "result");
                List list2 = locationResult.f13752a;
                int size2 = list2.size();
                if (size2 == 0) {
                    location2 = null;
                } else {
                    location2 = (Location) list2.get(size2 - 1);
                }
                if (location2 != null && location2.getAccuracy() <= 100.0f) {
                    double latitude = location2.getLatitude();
                    d dVar = (d) this.f5913c;
                    dVar.f6268a = latitude;
                    dVar.f6269b = location2.getLongitude();
                    location2.getAccuracy();
                    L8.d.b().e(new Object());
                    String simpleName = b.class.getSimpleName();
                    D.e(simpleName, "Listener type must not be empty");
                    ((C0216a) this.f5914d).b(new H2.g(this, simpleName), 2418).e(d.f5905b, i.f18970b);
                    return;
                }
                return;
        }
    }

    public g(d dVar, C0216a aVar) {
        this.f5913c = dVar;
        this.f5914d = aVar;
    }
}
