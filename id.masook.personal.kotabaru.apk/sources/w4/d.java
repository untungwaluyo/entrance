package w4;

import java.util.Date;
import java.util.HashMap;
import u4.C1765d;
import v4.C1798a;

public final class d implements C1798a {

    /* renamed from: e  reason: collision with root package name */
    public static final C1827a f23912e = new C1827a(0);

    /* renamed from: f  reason: collision with root package name */
    public static final b f23913f = new b(0);

    /* renamed from: g  reason: collision with root package name */
    public static final b f23914g = new b(1);

    /* renamed from: h  reason: collision with root package name */
    public static final c f23915h = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f23916a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f23917b;

    /* renamed from: c  reason: collision with root package name */
    public final C1827a f23918c = f23912e;

    /* renamed from: d  reason: collision with root package name */
    public boolean f23919d = false;

    public d() {
        HashMap hashMap = new HashMap();
        this.f23916a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.f23917b = hashMap2;
        Class<String> cls = String.class;
        hashMap2.put(cls, f23913f);
        hashMap.remove(cls);
        Class<Boolean> cls2 = Boolean.class;
        hashMap2.put(cls2, f23914g);
        hashMap.remove(cls2);
        Class<Date> cls3 = Date.class;
        hashMap2.put(cls3, f23915h);
        hashMap.remove(cls3);
    }

    public final C1798a a(Class cls, C1765d dVar) {
        this.f23916a.put(cls, dVar);
        this.f23917b.remove(cls);
        return this;
    }
}
