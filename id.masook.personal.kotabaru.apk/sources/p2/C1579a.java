package p2;

import kotlin.jvm.internal.j;
import s2.C1713a;
import u4.C1764c;
import u4.C1765d;
import u4.C1766e;
import x4.C1839a;
import x4.e;

/* renamed from: p2.a  reason: case insensitive filesystem */
public final class C1579a implements C1765d {

    /* renamed from: a  reason: collision with root package name */
    public static final C1579a f22136a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C1764c f22137b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1764c f22138c;

    /* renamed from: d  reason: collision with root package name */
    public static final C1764c f22139d;

    /* renamed from: e  reason: collision with root package name */
    public static final C1764c f22140e;

    /* JADX WARNING: type inference failed for: r0v0, types: [p2.a, java.lang.Object] */
    static {
        Class<e> cls = e.class;
        f22137b = new C1764c("window", j.j(j.i(cls, new C1839a(1))));
        f22138c = new C1764c("logSourceMetrics", j.j(j.i(cls, new C1839a(2))));
        f22139d = new C1764c("globalMetrics", j.j(j.i(cls, new C1839a(3))));
        f22140e = new C1764c("appNamespace", j.j(j.i(cls, new C1839a(4))));
    }

    public final void a(Object obj, Object obj2) {
        C1713a aVar = (C1713a) obj;
        C1766e eVar = (C1766e) obj2;
        eVar.a(f22137b, aVar.f23192a);
        eVar.a(f22138c, aVar.f23193b);
        eVar.a(f22139d, aVar.f23194c);
        eVar.a(f22140e, aVar.f23195d);
    }
}
