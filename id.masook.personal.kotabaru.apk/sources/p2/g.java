package p2;

import kotlin.jvm.internal.j;
import u4.C1764c;
import u4.C1765d;
import u4.C1766e;
import x4.C1839a;
import x4.e;

public final class g implements C1765d {

    /* renamed from: a  reason: collision with root package name */
    public static final g f22153a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C1764c f22154b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1764c f22155c;

    /* JADX WARNING: type inference failed for: r0v0, types: [p2.g, java.lang.Object] */
    static {
        Class<e> cls = e.class;
        f22154b = new C1764c("startMs", j.j(j.i(cls, new C1839a(1))));
        f22155c = new C1764c("endMs", j.j(j.i(cls, new C1839a(2))));
    }

    public final void a(Object obj, Object obj2) {
        s2.g gVar = (s2.g) obj;
        C1766e eVar = (C1766e) obj2;
        eVar.g(f22154b, gVar.f23213a);
        eVar.g(f22155c, gVar.f23214b);
    }
}
