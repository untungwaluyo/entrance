package V4;

import S4.B;
import U4.o;
import a5.C0263a;
import a5.b;
import android.support.v4.media.session.h;
import io.sentry.hints.i;
import java.util.Map;

/* renamed from: V4.n  reason: case insensitive filesystem */
public final class C0232n extends B {

    /* renamed from: a  reason: collision with root package name */
    public final A f6055a;

    /* renamed from: b  reason: collision with root package name */
    public final A f6056b;

    /* renamed from: c  reason: collision with root package name */
    public final o f6057c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0222d f6058d;

    public C0232n(C0222d dVar, A a3, A a7, o oVar) {
        this.f6058d = dVar;
        this.f6055a = a3;
        this.f6056b = a7;
        this.f6057c = oVar;
    }

    public final Object b(C0263a aVar) {
        int z0 = aVar.z0();
        if (z0 == 9) {
            aVar.v0();
            return null;
        }
        Map map = (Map) this.f6057c.d();
        if (z0 == 1) {
            aVar.b();
            while (aVar.x()) {
                aVar.b();
                Object b9 = this.f6055a.f5999b.b(aVar);
                if (map.put(b9, this.f6056b.f5999b.b(aVar)) == null) {
                    aVar.r();
                } else {
                    throw new RuntimeException(h.n(b9, "duplicate key: "));
                }
            }
            aVar.r();
        } else {
            aVar.e();
            while (aVar.x()) {
                i.f18972d.getClass();
                int i6 = aVar.f6703g;
                if (i6 == 0) {
                    i6 = aVar.p();
                }
                if (i6 == 13) {
                    aVar.f6703g = 9;
                } else if (i6 == 12) {
                    aVar.f6703g = 8;
                } else if (i6 == 14) {
                    aVar.f6703g = 10;
                } else {
                    throw aVar.I0("a name");
                }
                Object b10 = this.f6055a.f5999b.b(aVar);
                if (map.put(b10, this.f6056b.f5999b.b(aVar)) != null) {
                    throw new RuntimeException(h.n(b10, "duplicate key: "));
                }
            }
            aVar.t();
        }
        return map;
    }

    public final void c(b bVar, Object obj) {
        Map map = (Map) obj;
        if (map == null) {
            bVar.w();
            return;
        }
        this.f6058d.getClass();
        A a3 = this.f6056b;
        bVar.n();
        for (Map.Entry entry : map.entrySet()) {
            bVar.t(String.valueOf(entry.getKey()));
            a3.c(bVar, entry.getValue());
        }
        bVar.r();
    }
}
