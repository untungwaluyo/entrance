package M4;

import u4.C1764c;
import u4.C1765d;
import u4.C1766e;

/* renamed from: M4.h  reason: case insensitive filesystem */
public final class C0126h implements C1765d {

    /* renamed from: a  reason: collision with root package name */
    public static final C0126h f4063a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C1764c f4064b = C1764c.a("sessionId");

    /* renamed from: c  reason: collision with root package name */
    public static final C1764c f4065c = C1764c.a("firstSessionId");

    /* renamed from: d  reason: collision with root package name */
    public static final C1764c f4066d = C1764c.a("sessionIndex");

    /* renamed from: e  reason: collision with root package name */
    public static final C1764c f4067e = C1764c.a("eventTimestampUs");

    /* renamed from: f  reason: collision with root package name */
    public static final C1764c f4068f = C1764c.a("dataCollectionStatus");

    /* renamed from: g  reason: collision with root package name */
    public static final C1764c f4069g = C1764c.a("firebaseInstallationId");

    /* renamed from: h  reason: collision with root package name */
    public static final C1764c f4070h = C1764c.a("firebaseAuthenticationToken");

    public final void a(Object obj, Object obj2) {
        Y y8 = (Y) obj;
        C1766e eVar = (C1766e) obj2;
        eVar.a(f4064b, y8.f4005a);
        eVar.a(f4065c, y8.f4006b);
        eVar.d(f4066d, y8.f4007c);
        eVar.g(f4067e, y8.f4008d);
        eVar.a(f4068f, y8.f4009e);
        eVar.a(f4069g, y8.f4010f);
        eVar.a(f4070h, y8.f4011g);
    }
}
