package k4;

import u4.C1764c;
import u4.C1765d;
import u4.C1766e;

/* renamed from: k4.l  reason: case insensitive filesystem */
public final class C1347l implements C1765d {

    /* renamed from: a  reason: collision with root package name */
    public static final C1347l f20144a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C1764c f20145b = C1764c.a("baseAddress");

    /* renamed from: c  reason: collision with root package name */
    public static final C1764c f20146c = C1764c.a("size");

    /* renamed from: d  reason: collision with root package name */
    public static final C1764c f20147d = C1764c.a("name");

    /* renamed from: e  reason: collision with root package name */
    public static final C1764c f20148e = C1764c.a("uuid");

    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        C1766e eVar = (C1766e) obj2;
        T t2 = (T) ((x0) obj);
        eVar.g(f20145b, t2.f20001a);
        eVar.g(f20146c, t2.f20002b);
        eVar.a(f20147d, t2.f20003c);
        String str = t2.f20004d;
        if (str != null) {
            bArr = str.getBytes(O0.f19982a);
        } else {
            bArr = null;
        }
        eVar.a(f20148e, bArr);
    }
}
