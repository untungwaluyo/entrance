package M4;

import u4.C1764c;
import u4.C1765d;
import u4.C1766e;

/* renamed from: M4.d  reason: case insensitive filesystem */
public final class C0122d implements C1765d {

    /* renamed from: a  reason: collision with root package name */
    public static final C0122d f4036a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C1764c f4037b = C1764c.a("appId");

    /* renamed from: c  reason: collision with root package name */
    public static final C1764c f4038c = C1764c.a("deviceModel");

    /* renamed from: d  reason: collision with root package name */
    public static final C1764c f4039d = C1764c.a("sessionSdkVersion");

    /* renamed from: e  reason: collision with root package name */
    public static final C1764c f4040e = C1764c.a("osVersion");

    /* renamed from: f  reason: collision with root package name */
    public static final C1764c f4041f = C1764c.a("logEnvironment");

    /* renamed from: g  reason: collision with root package name */
    public static final C1764c f4042g = C1764c.a("androidAppInfo");

    public final void a(Object obj, Object obj2) {
        C0120b bVar = (C0120b) obj;
        C1766e eVar = (C1766e) obj2;
        eVar.a(f4037b, bVar.f4022a);
        eVar.a(f4038c, bVar.f4023b);
        eVar.a(f4039d, "2.1.2");
        eVar.a(f4040e, bVar.f4024c);
        eVar.a(f4041f, C.LOG_ENVIRONMENT_PROD);
        eVar.a(f4042g, bVar.f4025d);
    }
}
