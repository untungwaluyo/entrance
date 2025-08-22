package p2;

import kotlin.jvm.internal.j;
import s2.C1717e;
import u4.C1764c;
import u4.C1765d;
import u4.C1766e;
import x4.C1839a;
import x4.e;

public final class d implements C1765d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f22146a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C1764c f22147b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1764c f22148c;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, p2.d] */
    static {
        Class<e> cls = e.class;
        f22147b = new C1764c("logSource", j.j(j.i(cls, new C1839a(1))));
        f22148c = new C1764c("logEventDropped", j.j(j.i(cls, new C1839a(2))));
    }

    public final void a(Object obj, Object obj2) {
        C1717e eVar = (C1717e) obj;
        C1766e eVar2 = (C1766e) obj2;
        eVar2.a(f22147b, eVar.f23209a);
        eVar2.a(f22148c, eVar.f23210b);
    }
}
