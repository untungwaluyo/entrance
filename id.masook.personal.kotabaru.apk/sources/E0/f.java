package E0;

import H7.r;
import L7.d;
import M7.a;
import Q2.e;
import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import c1.K;
import f8.C0952h;
import kotlin.jvm.internal.k;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public final MeasurementManager f902a;

    public f(MeasurementManager measurementManager) {
        k.f(measurementManager, "mMeasurementManager");
        this.f902a = measurementManager;
    }

    public static Object b(f fVar, a aVar, d<? super r> dVar) {
        new C0952h(1, K.p(dVar)).u();
        MeasurementManager measurementManager = fVar.f902a;
        throw null;
    }

    public static Object d(f fVar, d<? super Integer> dVar) {
        C0952h hVar = new C0952h(1, K.p(dVar));
        hVar.u();
        fVar.f902a.getMeasurementApiStatus(new d(0), new R.d(hVar));
        return hVar.t();
    }

    public static Object g(f fVar, g gVar, d<? super r> dVar) {
        e eVar = new e(fVar, (d) null);
        k8.r rVar = new k8.r(dVar, dVar.getContext());
        Object A9 = e.A(rVar, true, rVar, eVar);
        if (A9 == a.f4149a) {
            return A9;
        }
        return r.f2055a;
    }

    public static Object h(f fVar, Uri uri, InputEvent inputEvent, d<? super r> dVar) {
        C0952h hVar = new C0952h(1, K.p(dVar));
        hVar.u();
        fVar.f902a.registerSource(uri, inputEvent, new d(0), new R.d(hVar));
        Object t2 = hVar.t();
        if (t2 == a.f4149a) {
            return t2;
        }
        return r.f2055a;
    }

    public static Object j(f fVar, Uri uri, d<? super r> dVar) {
        C0952h hVar = new C0952h(1, K.p(dVar));
        hVar.u();
        fVar.f902a.registerTrigger(uri, new d(0), new R.d(hVar));
        Object t2 = hVar.t();
        if (t2 == a.f4149a) {
            return t2;
        }
        return r.f2055a;
    }

    public static Object l(f fVar, h hVar, d<? super r> dVar) {
        new C0952h(1, K.p(dVar)).u();
        MeasurementManager measurementManager = fVar.f902a;
        throw null;
    }

    public static Object n(f fVar, i iVar, d<? super r> dVar) {
        new C0952h(1, K.p(dVar)).u();
        MeasurementManager measurementManager = fVar.f902a;
        throw null;
    }

    public Object a(a aVar, d<? super r> dVar) {
        return b(this, aVar, dVar);
    }

    public Object c(d<? super Integer> dVar) {
        return d(this, dVar);
    }

    public Object e(g gVar, d<? super r> dVar) {
        return g(this, gVar, dVar);
    }

    public Object f(Uri uri, InputEvent inputEvent, d<? super r> dVar) {
        return h(this, uri, inputEvent, dVar);
    }

    public Object i(Uri uri, d<? super r> dVar) {
        return j(this, uri, dVar);
    }

    public Object k(h hVar, d<? super r> dVar) {
        return l(this, hVar, dVar);
    }

    public Object m(i iVar, d<? super r> dVar) {
        return n(this, iVar, dVar);
    }
}
