package p2;

import kotlin.jvm.internal.j;
import u4.C1764c;
import u4.C1765d;
import u4.C1766e;
import x4.C1839a;
import x4.e;

public final class f implements C1765d {

    /* renamed from: a  reason: collision with root package name */
    public static final f f22150a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C1764c f22151b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1764c f22152c;

    /* JADX WARNING: type inference failed for: r0v0, types: [p2.f, java.lang.Object] */
    static {
        Class<e> cls = e.class;
        f22151b = new C1764c("currentCacheSizeBytes", j.j(j.i(cls, new C1839a(1))));
        f22152c = new C1764c("maxCacheSizeBytes", j.j(j.i(cls, new C1839a(2))));
    }

    public final void a(Object obj, Object obj2) {
        s2.f fVar = (s2.f) obj;
        C1766e eVar = (C1766e) obj2;
        eVar.g(f22151b, fVar.f23211a);
        eVar.g(f22152c, fVar.f23212b);
    }
}
