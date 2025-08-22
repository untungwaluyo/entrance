package W6;

import E2.q;
import G2.a;
import G2.f;
import H2.i;
import H2.v;
import H2.w;
import H2.z;
import I2.D;
import K.e;
import K5.h;
import V2.C0216a;
import V2.g;
import V2.m;
import Y2.b;
import android.app.Activity;
import android.os.Looper;
import android.os.WorkSource;
import androidx.core.app.ActivityCompat;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.internal.measurement.I1;
import com.google.android.gms.location.LocationRequest;
import f3.C0933j;
import f3.C0934k;
import f3.C0939p;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import y1.C1868e;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public double f6268a;

    /* renamed from: b  reason: collision with root package name */
    public double f6269b;

    /* JADX WARNING: type inference failed for: r8v1, types: [E2.q, java.lang.Object] */
    public final void a(Activity activity, C0216a aVar, LocationRequest locationRequest) {
        g gVar = new g(this, aVar);
        if (e.a(activity, "android.permission.ACCESS_FINE_LOCATION") == 0 || e.a(activity, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == null) {
                mainLooper = Looper.myLooper();
                D.h(mainLooper, "invalid null looper");
            }
            i iVar = new i(mainLooper, gVar, b.class.getSimpleName());
            I1 i12 = new I1(aVar, iVar);
            h hVar = new h((Object) i12, (Object) locationRequest, 28);
            ? obj = new Object();
            obj.f986b = hVar;
            obj.f987c = i12;
            obj.f988d = iVar;
            obj.f985a = 2436;
            H2.g gVar2 = (H2.g) iVar.f1922b;
            D.h(gVar2, "Key must not be null");
            i iVar2 = (i) obj.f988d;
            int i6 = obj.f985a;
            c cVar = new c((q) obj, iVar2, i6);
            C1868e eVar = new C1868e(obj, gVar2, 6);
            D.h((H2.g) iVar2.f1922b, "Listener has already been released.");
            H2.e eVar2 = aVar.f1405h;
            eVar2.getClass();
            C0933j jVar = new C0933j();
            eVar2.f(jVar, i6, aVar);
            v vVar = new v(new z(new w(cVar, eVar), jVar), eVar2.f1913i.get(), aVar);
            S2.e eVar3 = eVar2.f1917n;
            eVar3.sendMessage(eVar3.obtainMessage(8, vVar));
            return;
        }
        ActivityCompat.s(activity, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, CloseCodes.NORMAL_CLOSURE);
    }

    public final void b(Activity activity) {
        boolean z9;
        boolean z10;
        long j;
        long j5;
        Activity activity2 = activity;
        k.f(activity2, "activity");
        int i6 = Y2.d.f6478a;
        a aVar = G2.b.f1394a;
        G2.e eVar = G2.e.f1396b;
        c cVar = C0216a.f5903i;
        f fVar = new f(activity, activity, cVar, aVar, eVar);
        if (e.a(activity2, "android.permission.ACCESS_FINE_LOCATION") == 0 && e.a(activity2, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            if (1000 >= 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            D.a("intervalMillis must be greater than or equal to 0", z9);
            b.b(100);
            if (1000 == -1 || 1000 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            D.a("minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL", z10);
            if (1000 == -1) {
                j = 1000;
            } else {
                j = Math.min(1000, 1000);
            }
            long max = Math.max(5000, 1000);
            if (-1 == -1) {
                j5 = 1000;
            } else {
                j5 = -1;
            }
            WorkSource workSource = r0;
            WorkSource workSource2 = new WorkSource((WorkSource) null);
            LocationRequest locationRequest = new LocationRequest(100, 1000, j, max, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, j5, 0, 0, false, workSource, (m) null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(locationRequest);
            f fVar2 = new f(activity, activity, cVar, aVar, eVar);
            Y2.e eVar2 = new Y2.e(arrayList, false, false);
            G3.h hVar = new G3.h();
            hVar.f1424b = true;
            hVar.f1426d = new L8.h((Object) eVar2, 17);
            hVar.f1425c = 2426;
            C0939p c9 = fVar2.c(0, hVar.a());
            C0.a aVar2 = new C0.a(new b((C0216a) fVar, this, activity2, locationRequest), 9);
            c9.getClass();
            H2.m mVar = C0934k.f16152a;
            c9.d(mVar, aVar2);
            c9.c(mVar, new C4.g(26));
            return;
        }
        ActivityCompat.s(activity2, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, CloseCodes.NORMAL_CLOSURE);
    }
}
