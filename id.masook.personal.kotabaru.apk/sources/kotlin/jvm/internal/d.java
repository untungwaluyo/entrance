package kotlin.jvm.internal;

import V3.b;
import V7.a;
import V7.c;
import V7.e;
import V7.f;
import V7.g;
import V7.h;
import V7.i;
import V7.j;
import V7.k;
import V7.l;
import V7.m;
import V7.n;
import V7.o;
import V7.p;
import V7.q;
import V7.r;
import V7.s;
import V7.t;
import V7.u;
import V7.v;
import V7.w;
import b8.C0415c;
import com.google.android.gms.internal.measurement.A1;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class d implements C0415c, c {

    /* renamed from: b  reason: collision with root package name */
    public static final Map f20322b;

    /* renamed from: a  reason: collision with root package name */
    public final Class f20323a;

    static {
        int i6 = 0;
        List G9 = b.G(a.class, l.class, p.class, q.class, r.class, s.class, t.class, u.class, v.class, w.class, V7.b.class, c.class, V7.d.class, e.class, f.class, g.class, h.class, i.class, j.class, k.class, m.class, n.class, o.class);
        ArrayList arrayList = new ArrayList(I7.o.L(G9));
        for (Object next : G9) {
            int i9 = i6 + 1;
            if (i6 >= 0) {
                arrayList.add(new H7.g((Class) next, Integer.valueOf(i6)));
                i6 = i9;
            } else {
                b.K();
                throw null;
            }
        }
        f20322b = I7.w.L(arrayList);
    }

    public d(Class cls) {
        k.f(cls, "jClass");
        this.f20323a = cls;
    }

    public final Class a() {
        return this.f20323a;
    }

    public final String c() {
        String h5;
        Class cls = this.f20323a;
        k.f(cls, "jClass");
        String str = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (h5 = k.h(componentType.getName())) != null) {
                str = h5.concat("Array");
            }
            if (str == null) {
                return "kotlin.Array";
            }
            return str;
        }
        String h9 = k.h(cls.getName());
        if (h9 == null) {
            return cls.getCanonicalName();
        }
        return h9;
    }

    public final String d() {
        String l5;
        Class cls = this.f20323a;
        k.f(cls, "jClass");
        String str = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (cls.isLocalClass()) {
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                return d8.l.a0(simpleName, enclosingMethod.getName() + '$');
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                return d8.l.a0(simpleName, enclosingConstructor.getName() + '$');
            }
            int K9 = d8.l.K(simpleName, '$', 0, 6);
            if (K9 == -1) {
                return simpleName;
            }
            String substring = simpleName.substring(K9 + 1, simpleName.length());
            k.e(substring, "substring(...)");
            return substring;
        } else if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (l5 = k.l(componentType.getName())) != null) {
                str = l5.concat("Array");
            }
            if (str == null) {
                return "Array";
            }
            return str;
        } else {
            String l7 = k.l(cls.getName());
            if (l7 == null) {
                return cls.getSimpleName();
            }
            return l7;
        }
    }

    public final boolean e(Object obj) {
        Class cls = this.f20323a;
        k.f(cls, "jClass");
        Map map = f20322b;
        k.d(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return w.c(num.intValue(), obj);
        }
        if (cls.isPrimitive()) {
            cls = A1.l(u.a(cls));
        }
        return cls.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d) || !A1.l(this).equals(A1.l((C0415c) obj))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return A1.l(this).hashCode();
    }

    public final String toString() {
        return this.f20323a + " (Kotlin reflection is not available)";
    }
}
