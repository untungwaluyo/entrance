package u8;

import I7.s;
import h0.C1015a;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import q8.C1635a;
import q8.C1656v;
import r8.C1683e;

public final class w {

    /* renamed from: a  reason: collision with root package name */
    public final C1635a f23603a;

    /* renamed from: b  reason: collision with root package name */
    public final C1015a f23604b;

    /* renamed from: c  reason: collision with root package name */
    public final C1780a f23605c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f23606d;

    /* renamed from: e  reason: collision with root package name */
    public final List f23607e;

    /* renamed from: f  reason: collision with root package name */
    public int f23608f;

    /* renamed from: g  reason: collision with root package name */
    public Object f23609g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f23610h = new ArrayList();

    public w(C1635a aVar, C1015a aVar2, C1780a aVar3, boolean z9) {
        List list;
        k.f(aVar, "address");
        k.f(aVar2, "routeDatabase");
        k.f(aVar3, "connectionUser");
        this.f23603a = aVar;
        this.f23604b = aVar2;
        this.f23605c = aVar3;
        this.f23606d = z9;
        s sVar = s.f2836a;
        this.f23607e = sVar;
        this.f23609g = sVar;
        C1656v vVar = aVar.f22518h;
        aVar3.getClass();
        k.f(vVar, "url");
        aVar3.f23497a.getClass();
        URI j = vVar.j();
        if (j.getHost() == null) {
            list = C1683e.l(new Proxy[]{Proxy.NO_PROXY});
        } else {
            List<Proxy> select = aVar.f22517g.select(j);
            if (select == null || select.isEmpty()) {
                list = C1683e.l(new Proxy[]{Proxy.NO_PROXY});
            } else {
                list = C1683e.k(select);
            }
        }
        this.f23607e = list;
        this.f23608f = 0;
        k.f(vVar, "url");
        aVar3.f23497a.getClass();
    }

    public final boolean a() {
        if (this.f23608f >= this.f23607e.size() && this.f23610h.isEmpty()) {
            return false;
        }
        return true;
    }
}
