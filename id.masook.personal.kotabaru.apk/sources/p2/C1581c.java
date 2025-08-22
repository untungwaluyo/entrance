package p2;

import kotlin.jvm.internal.j;
import s2.C1716d;
import u4.C1764c;
import u4.C1765d;
import u4.C1766e;
import x4.C1839a;
import x4.e;

/* renamed from: p2.c  reason: case insensitive filesystem */
public final class C1581c implements C1765d {

    /* renamed from: a  reason: collision with root package name */
    public static final C1581c f22143a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C1764c f22144b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1764c f22145c;

    /* JADX WARNING: type inference failed for: r0v0, types: [p2.c, java.lang.Object] */
    static {
        Class<e> cls = e.class;
        f22144b = new C1764c("eventsDroppedCount", j.j(j.i(cls, new C1839a(1))));
        f22145c = new C1764c("reason", j.j(j.i(cls, new C1839a(3))));
    }

    public final void a(Object obj, Object obj2) {
        C1716d dVar = (C1716d) obj;
        C1766e eVar = (C1766e) obj2;
        eVar.g(f22144b, dVar.f23206a);
        eVar.a(f22145c, dVar.f23207b);
    }
}
