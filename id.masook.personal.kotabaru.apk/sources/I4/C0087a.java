package I4;

import J4.a;
import J4.c;
import J4.d;
import kotlin.jvm.internal.j;
import u4.C1764c;
import u4.C1765d;
import u4.C1766e;
import x4.C1839a;
import x4.e;

/* renamed from: I4.a  reason: case insensitive filesystem */
public final class C0087a implements C1765d {

    /* renamed from: a  reason: collision with root package name */
    public static final C0087a f2617a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C1764c f2618b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1764c f2619c;

    /* renamed from: d  reason: collision with root package name */
    public static final C1764c f2620d;

    /* renamed from: e  reason: collision with root package name */
    public static final C1764c f2621e;

    /* renamed from: f  reason: collision with root package name */
    public static final C1764c f2622f;

    /* renamed from: g  reason: collision with root package name */
    public static final C1764c f2623g;

    /* renamed from: h  reason: collision with root package name */
    public static final C1764c f2624h;

    /* renamed from: i  reason: collision with root package name */
    public static final C1764c f2625i;
    public static final C1764c j;

    /* renamed from: k  reason: collision with root package name */
    public static final C1764c f2626k;

    /* renamed from: l  reason: collision with root package name */
    public static final C1764c f2627l;

    /* renamed from: m  reason: collision with root package name */
    public static final C1764c f2628m;

    /* renamed from: n  reason: collision with root package name */
    public static final C1764c f2629n;

    /* renamed from: o  reason: collision with root package name */
    public static final C1764c f2630o;

    /* renamed from: p  reason: collision with root package name */
    public static final C1764c f2631p;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, I4.a] */
    static {
        Class<e> cls = e.class;
        f2618b = new C1764c("projectNumber", j.j(j.i(cls, new C1839a(1))));
        f2619c = new C1764c("messageId", j.j(j.i(cls, new C1839a(2))));
        f2620d = new C1764c("instanceId", j.j(j.i(cls, new C1839a(3))));
        f2621e = new C1764c("messageType", j.j(j.i(cls, new C1839a(4))));
        f2622f = new C1764c("sdkPlatform", j.j(j.i(cls, new C1839a(5))));
        f2623g = new C1764c("packageName", j.j(j.i(cls, new C1839a(6))));
        f2624h = new C1764c("collapseKey", j.j(j.i(cls, new C1839a(7))));
        f2625i = new C1764c("priority", j.j(j.i(cls, new C1839a(8))));
        j = new C1764c("ttl", j.j(j.i(cls, new C1839a(9))));
        f2626k = new C1764c("topic", j.j(j.i(cls, new C1839a(10))));
        f2627l = new C1764c("bulkId", j.j(j.i(cls, new C1839a(11))));
        f2628m = new C1764c("event", j.j(j.i(cls, new C1839a(12))));
        f2629n = new C1764c("analyticsLabel", j.j(j.i(cls, new C1839a(13))));
        f2630o = new C1764c("campaignId", j.j(j.i(cls, new C1839a(14))));
        f2631p = new C1764c("composerLabel", j.j(j.i(cls, new C1839a(15))));
    }

    public final void a(Object obj, Object obj2) {
        d dVar = (d) obj;
        C1766e eVar = (C1766e) obj2;
        eVar.g(f2618b, dVar.f3149a);
        eVar.a(f2619c, dVar.f3150b);
        eVar.a(f2620d, dVar.f3151c);
        eVar.a(f2621e, dVar.f3152d);
        eVar.a(f2622f, c.ANDROID);
        eVar.a(f2623g, dVar.f3153e);
        eVar.a(f2624h, dVar.f3154f);
        eVar.d(f2625i, dVar.f3155g);
        eVar.d(j, dVar.f3156h);
        eVar.a(f2626k, dVar.f3157i);
        eVar.g(f2627l, 0);
        eVar.a(f2628m, a.MESSAGE_DELIVERED);
        eVar.a(f2629n, dVar.j);
        eVar.g(f2630o, 0);
        eVar.a(f2631p, dVar.f3158k);
    }
}
