package I4;

import J4.d;
import J4.e;
import g6.V;
import java.util.HashMap;
import w4.C1827a;
import x4.g;

public abstract class s {

    /* renamed from: a  reason: collision with root package name */
    public static final V f2672a;

    static {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        C1827a aVar = g.f24158a;
        Class<s> cls = s.class;
        hashMap.put(cls, C0089c.f2634a);
        hashMap2.remove(cls);
        Class<e> cls2 = e.class;
        hashMap.put(cls2, C0088b.f2632a);
        hashMap2.remove(cls2);
        Class<d> cls3 = d.class;
        hashMap.put(cls3, C0087a.f2617a);
        hashMap2.remove(cls3);
        f2672a = new V((Object) new HashMap(hashMap), (Object) new HashMap(hashMap2), (Object) aVar, 14);
    }
}
