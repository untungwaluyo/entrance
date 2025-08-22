package R8;

import Y1.e;
import com.google.android.gms.internal.measurement.J1;
import java.lang.reflect.Method;
import q8.C1654t;

public final class C extends X {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5097d;

    /* renamed from: e  reason: collision with root package name */
    public final Method f5098e;

    /* renamed from: f  reason: collision with root package name */
    public final int f5099f;

    public /* synthetic */ C(Method method, int i6, int i9) {
        this.f5097d = i9;
        this.f5098e = method;
        this.f5099f = i6;
    }

    public final void a(M m4, Object obj) {
        switch (this.f5097d) {
            case 0:
                C1654t tVar = (C1654t) obj;
                if (tVar != null) {
                    e eVar = m4.f5126f;
                    eVar.getClass();
                    int size = tVar.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        J1.b(eVar, tVar.b(i6), tVar.f(i6));
                    }
                    return;
                }
                throw X.o(this.f5098e, this.f5099f, "Headers parameter must not be null.", new Object[0]);
            default:
                if (obj != null) {
                    m4.f5123c = obj.toString();
                    return;
                }
                throw X.o(this.f5098e, this.f5099f, "@Url parameter is null.", new Object[0]);
        }
    }
}
