package b4;

import C0.a;
import Q2.e;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: b4.b  reason: case insensitive filesystem */
public final class C0406b {

    /* renamed from: a  reason: collision with root package name */
    public final String f8849a;

    /* renamed from: b  reason: collision with root package name */
    public final Set f8850b;

    /* renamed from: c  reason: collision with root package name */
    public final Set f8851c;

    /* renamed from: d  reason: collision with root package name */
    public final int f8852d;

    /* renamed from: e  reason: collision with root package name */
    public final int f8853e;

    /* renamed from: f  reason: collision with root package name */
    public final d f8854f;

    /* renamed from: g  reason: collision with root package name */
    public final Set f8855g;

    public C0406b(String str, Set set, Set set2, int i6, int i9, d dVar, Set set3) {
        this.f8849a = str;
        this.f8850b = Collections.unmodifiableSet(set);
        this.f8851c = Collections.unmodifiableSet(set2);
        this.f8852d = i6;
        this.f8853e = i9;
        this.f8854f = dVar;
        this.f8855g = Collections.unmodifiableSet(set3);
    }

    public static C0405a a(p pVar) {
        return new C0405a(pVar, new p[0]);
    }

    public static C0405a b(Class cls) {
        return new C0405a(cls, new Class[0]);
    }

    public static C0406b c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(p.a(cls));
        for (Class cls2 : clsArr) {
            e.d(cls2, "Null interface");
            hashSet.add(p.a(cls2));
        }
        return new C0406b((String) null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new a(obj, 12), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f8850b.toArray()) + ">{" + this.f8852d + ", type=" + this.f8853e + ", deps=" + Arrays.toString(this.f8851c.toArray()) + "}";
    }
}
