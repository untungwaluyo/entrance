package kotlin.jvm.internal;

import V7.l;
import V7.p;
import V7.q;
import V7.r;
import V7.t;
import W7.a;
import W7.c;
import java.util.Map;

public abstract class w {
    public static Map a(Object obj) {
        if (!(obj instanceof a) || (obj instanceof c)) {
            try {
                return (Map) obj;
            } catch (ClassCastException e9) {
                k.k(e9, w.class.getName());
                throw e9;
            }
        } else {
            e(obj, "kotlin.collections.MutableMap");
            throw null;
        }
    }

    public static void b(int i6, Object obj) {
        if (obj != null && !c(i6, obj)) {
            e(obj, "kotlin.jvm.functions.Function" + i6);
            throw null;
        }
    }

    public static boolean c(int i6, Object obj) {
        int i9;
        if (!(obj instanceof H7.a)) {
            return false;
        }
        if (obj instanceof g) {
            i9 = ((g) obj).getArity();
        } else if (obj instanceof V7.a) {
            i9 = 0;
        } else if (obj instanceof l) {
            i9 = 1;
        } else if (obj instanceof p) {
            i9 = 2;
        } else if (obj instanceof q) {
            i9 = 3;
        } else if (obj instanceof r) {
            i9 = 4;
        } else if (obj instanceof t) {
            i9 = 6;
        } else {
            i9 = -1;
        }
        if (i9 == i6) {
            return true;
        }
        return false;
    }

    public static final I7.c d(Object[] objArr) {
        k.f(objArr, "array");
        return new I7.c(objArr);
    }

    public static void e(Object obj, String str) {
        String str2;
        if (obj == null) {
            str2 = "null";
        } else {
            str2 = obj.getClass().getName();
        }
        ClassCastException classCastException = new ClassCastException(j.g(str2, " cannot be cast to ", str));
        k.k(classCastException, w.class.getName());
        throw classCastException;
    }
}
