package W6;

import G3.h;
import H7.g;
import H7.r;
import I2.D;
import L8.d;
import V2.C0216a;
import V2.C0217b;
import V2.m;
import V7.l;
import Y2.a;
import Y2.f;
import android.app.Activity;
import android.content.Intent;
import android.location.Location;
import android.os.Build;
import android.os.WorkSource;
import com.google.android.gms.location.LocationRequest;
import f3.C0933j;
import f3.C0934k;
import f3.C0939p;
import id.masook.masookpersonal.ui.MainActivity;
import y1.C1868e;

public final /* synthetic */ class b implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6259a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f6260b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Activity f6261c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0216a f6262d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ LocationRequest f6263e;

    public /* synthetic */ b(C0216a aVar, d dVar, Activity activity, LocationRequest locationRequest) {
        this.f6262d = aVar;
        this.f6260b = dVar;
        this.f6261c = activity;
        this.f6263e = locationRequest;
    }

    public final Object invoke(Object obj) {
        boolean z9;
        r rVar = r.f2055a;
        Activity activity = this.f6261c;
        d dVar = this.f6260b;
        LocationRequest locationRequest = this.f6263e;
        C0216a aVar = this.f6262d;
        switch (this.f6259a) {
            case 0:
                f fVar = (f) obj;
                C1868e eVar = new C1868e(23);
                Y2.b.b(100);
                a aVar2 = new a(10000, 0, 100, Long.MAX_VALUE, false, 0, new WorkSource((WorkSource) null), (m) null);
                D.a("cancellationToken may not be already canceled", !((C0939p) eVar.f24377b).i());
                h hVar = new h();
                hVar.f1424b = true;
                hVar.f1426d = new K5.h((Object) aVar2, (Object) eVar, 27);
                hVar.f1425c = 2415;
                C0939p c9 = aVar.c(0, hVar.a());
                C0933j jVar = new C0933j(eVar);
                C0217b bVar = new C0217b(jVar);
                c9.getClass();
                H2.m mVar = C0934k.f16152a;
                c9.e(mVar, bVar);
                C0.a aVar3 = new C0.a(new b(dVar, activity, aVar, locationRequest), 10);
                C0939p pVar = jVar.f16151a;
                pVar.getClass();
                pVar.d(mVar, aVar3);
                pVar.c(mVar, new c(dVar, activity, aVar, locationRequest));
                return rVar;
            default:
                Location location = (Location) obj;
                if (location == null) {
                    dVar.a(activity, aVar, locationRequest);
                } else {
                    if (Build.VERSION.SDK_INT >= 31) {
                        z9 = location.isMock();
                    } else {
                        z9 = location.isFromMockProvider();
                    }
                    if (z9) {
                        Intent f9 = V3.b.f(activity, MainActivity.class, new g[]{new g("locationMocked", Boolean.TRUE)});
                        f9.addFlags(32768);
                        f9.addFlags(268435456);
                        activity.startActivity(f9);
                    } else if (location.getAccuracy() <= 100.0f) {
                        dVar.f6268a = location.getLatitude();
                        dVar.f6269b = location.getLongitude();
                        location.getAccuracy();
                        d.b().e(new Object());
                    } else {
                        dVar.a(activity, aVar, locationRequest);
                    }
                }
                return rVar;
        }
    }

    public /* synthetic */ b(d dVar, Activity activity, C0216a aVar, LocationRequest locationRequest) {
        this.f6260b = dVar;
        this.f6261c = activity;
        this.f6262d = aVar;
        this.f6263e = locationRequest;
    }
}
