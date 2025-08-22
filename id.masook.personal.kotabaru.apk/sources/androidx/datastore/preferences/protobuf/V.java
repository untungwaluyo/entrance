package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

public abstract class V {

    /* renamed from: a  reason: collision with root package name */
    public static final Class f7390a;

    /* renamed from: b  reason: collision with root package name */
    public static final c0 f7391b;

    /* renamed from: c  reason: collision with root package name */
    public static final c0 f7392c = new Object();

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, androidx.datastore.preferences.protobuf.c0] */
    static {
        Class<?> cls;
        Class<?> cls2;
        Q q5 = Q.f7380c;
        c0 c0Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f7390a = cls;
        try {
            Q q9 = Q.f7380c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                c0Var = (c0) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            }
        } catch (Throwable unused3) {
        }
        f7391b = c0Var;
    }

    public static void A(c0 c0Var, Object obj, Object obj2) {
        c0Var.getClass();
        C0296u uVar = (C0296u) obj;
        b0 b0Var = uVar.unknownFields;
        b0 b0Var2 = ((C0296u) obj2).unknownFields;
        b0 b0Var3 = b0.f7410f;
        if (!b0Var3.equals(b0Var2)) {
            if (b0Var3.equals(b0Var)) {
                int i6 = b0Var.f7411a + b0Var2.f7411a;
                int[] copyOf = Arrays.copyOf(b0Var.f7412b, i6);
                System.arraycopy(b0Var2.f7412b, 0, copyOf, b0Var.f7411a, b0Var2.f7411a);
                Object[] copyOf2 = Arrays.copyOf(b0Var.f7413c, i6);
                System.arraycopy(b0Var2.f7413c, 0, copyOf2, b0Var.f7411a, b0Var2.f7411a);
                b0Var = new b0(i6, copyOf, copyOf2, true);
            } else {
                b0Var.getClass();
                if (!b0Var2.equals(b0Var3)) {
                    if (b0Var.f7415e) {
                        int i9 = b0Var.f7411a + b0Var2.f7411a;
                        b0Var.a(i9);
                        System.arraycopy(b0Var2.f7412b, 0, b0Var.f7412b, b0Var.f7411a, b0Var2.f7411a);
                        System.arraycopy(b0Var2.f7413c, 0, b0Var.f7413c, b0Var.f7411a, b0Var2.f7411a);
                        b0Var.f7411a = i9;
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        uVar.unknownFields = b0Var;
    }

    public static boolean B(Object obj, Object obj2) {
        if (obj == obj2 || (obj != null && obj.equals(obj2))) {
            return true;
        }
        return false;
    }

    public static void C(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Boolean) list.get(i11)).getClass();
                    Logger logger = C0287k.f7455f;
                    i10++;
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    kVar.S(((Boolean) list.get(i9)).booleanValue() ? (byte) 1 : 0);
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                kVar.U(i6, ((Boolean) list.get(i9)).booleanValue());
                i9++;
            }
        }
    }

    public static void D(int i6, List list, D d9) {
        if (list != null && !list.isEmpty()) {
            d9.getClass();
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((C0287k) d9.f7351a).V(i6, (C0283g) list.get(i9));
            }
        }
    }

    public static void E(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Double) list.get(i11)).getClass();
                    Logger logger = C0287k.f7455f;
                    i10 += 8;
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    kVar.a0(Double.doubleToRawLongBits(((Double) list.get(i9)).doubleValue()));
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                double doubleValue = ((Double) list.get(i9)).doubleValue();
                kVar.getClass();
                kVar.Z(i6, Double.doubleToRawLongBits(doubleValue));
                i9++;
            }
        }
    }

    public static void F(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C0287k.P((long) ((Integer) list.get(i11)).intValue());
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    kVar.c0(((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                kVar.b0(i6, ((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
    }

    public static void G(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Integer) list.get(i11)).getClass();
                    Logger logger = C0287k.f7455f;
                    i10 += 4;
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    kVar.Y(((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                kVar.X(i6, ((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
    }

    public static void H(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Long) list.get(i11)).getClass();
                    Logger logger = C0287k.f7455f;
                    i10 += 8;
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    kVar.a0(((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                kVar.Z(i6, ((Long) list.get(i9)).longValue());
                i9++;
            }
        }
    }

    public static void I(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Float) list.get(i11)).getClass();
                    Logger logger = C0287k.f7455f;
                    i10 += 4;
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    kVar.Y(Float.floatToRawIntBits(((Float) list.get(i9)).floatValue()));
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                float floatValue = ((Float) list.get(i9)).floatValue();
                kVar.getClass();
                kVar.X(i6, Float.floatToRawIntBits(floatValue));
                i9++;
            }
        }
    }

    public static void J(int i6, List list, D d9, U u9) {
        if (list != null && !list.isEmpty()) {
            d9.getClass();
            for (int i9 = 0; i9 < list.size(); i9++) {
                d9.h(i6, list.get(i9), u9);
            }
        }
    }

    public static void K(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C0287k.P((long) ((Integer) list.get(i11)).intValue());
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    kVar.c0(((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                kVar.b0(i6, ((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
    }

    public static void L(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C0287k.P(((Long) list.get(i11)).longValue());
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    kVar.j0(((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                kVar.i0(i6, ((Long) list.get(i9)).longValue());
                i9++;
            }
        }
    }

    public static void M(int i6, List list, D d9, U u9) {
        if (list != null && !list.isEmpty()) {
            d9.getClass();
            for (int i9 = 0; i9 < list.size(); i9++) {
                d9.k(i6, list.get(i9), u9);
            }
        }
    }

    public static void N(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Integer) list.get(i11)).getClass();
                    Logger logger = C0287k.f7455f;
                    i10 += 4;
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    kVar.Y(((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                kVar.X(i6, ((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
    }

    public static void O(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Long) list.get(i11)).getClass();
                    Logger logger = C0287k.f7455f;
                    i10 += 8;
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    kVar.a0(((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                kVar.Z(i6, ((Long) list.get(i9)).longValue());
                i9++;
            }
        }
    }

    public static void P(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    int intValue = ((Integer) list.get(i11)).intValue();
                    i10 += C0287k.N((intValue >> 31) ^ (intValue << 1));
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    int intValue2 = ((Integer) list.get(i9)).intValue();
                    kVar.h0((intValue2 >> 31) ^ (intValue2 << 1));
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                int intValue3 = ((Integer) list.get(i9)).intValue();
                kVar.g0(i6, (intValue3 >> 31) ^ (intValue3 << 1));
                i9++;
            }
        }
    }

    public static void Q(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    long longValue = ((Long) list.get(i11)).longValue();
                    i10 += C0287k.P((longValue >> 63) ^ (longValue << 1));
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    long longValue2 = ((Long) list.get(i9)).longValue();
                    kVar.j0((longValue2 >> 63) ^ (longValue2 << 1));
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                long longValue3 = ((Long) list.get(i9)).longValue();
                kVar.i0(i6, (longValue3 >> 63) ^ (longValue3 << 1));
                i9++;
            }
        }
    }

    public static void R(int i6, List list, D d9) {
        if (list != null && !list.isEmpty()) {
            d9.getClass();
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((C0287k) d9.f7351a).d0(i6, (String) list.get(i9));
            }
        }
    }

    public static void S(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C0287k.N(((Integer) list.get(i11)).intValue());
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    kVar.h0(((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                kVar.g0(i6, ((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
    }

    public static void T(int i6, List list, D d9, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0287k kVar = (C0287k) d9.f7351a;
            int i9 = 0;
            if (z9) {
                kVar.f0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C0287k.P(((Long) list.get(i11)).longValue());
                }
                kVar.h0(i10);
                while (i9 < list.size()) {
                    kVar.j0(((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                kVar.i0(i6, ((Long) list.get(i9)).longValue());
                i9++;
            }
        }
    }

    public static int a(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0287k.v(i6) * size;
    }

    public static int b(List list) {
        return list.size();
    }

    public static int c(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int L9 = C0287k.L(i6) * size;
        for (int i9 = 0; i9 < list.size(); i9++) {
            int size2 = ((C0283g) list.get(i9)).size();
            L9 += C0287k.N(size2) + size2;
        }
        return L9;
    }

    public static int d(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0287k.L(i6) * size) + e(list);
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i6 += C0287k.P((long) ((Integer) list.get(i9)).intValue());
        }
        return i6;
    }

    public static int f(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0287k.z(i6) * size;
    }

    public static int g(List list) {
        return list.size() * 4;
    }

    public static int h(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0287k.A(i6) * size;
    }

    public static int i(List list) {
        return list.size() * 8;
    }

    public static int j(int i6, List list, U u9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0287k.C(i6, (C0277a) list.get(i10), u9);
        }
        return i9;
    }

    public static int k(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0287k.L(i6) * size) + l(list);
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i6 += C0287k.P((long) ((Integer) list.get(i9)).intValue());
        }
        return i6;
    }

    public static int m(int i6, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C0287k.L(i6) * list.size()) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i6 += C0287k.P(((Long) list.get(i9)).longValue());
        }
        return i6;
    }

    public static int o(int i6, Object obj, U u9) {
        int L9 = C0287k.L(i6);
        int a3 = ((C0277a) obj).a(u9);
        return C0287k.N(a3) + a3 + L9;
    }

    public static int p(int i6, List list, U u9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int L9 = C0287k.L(i6) * size;
        for (int i9 = 0; i9 < size; i9++) {
            int a3 = ((C0277a) list.get(i9)).a(u9);
            L9 += C0287k.N(a3) + a3;
        }
        return L9;
    }

    public static int q(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0287k.L(i6) * size) + r(list);
    }

    public static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            int intValue = ((Integer) list.get(i9)).intValue();
            i6 += C0287k.N((intValue >> 31) ^ (intValue << 1));
        }
        return i6;
    }

    public static int s(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0287k.L(i6) * size) + t(list);
    }

    public static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            long longValue = ((Long) list.get(i9)).longValue();
            i6 += C0287k.P((longValue >> 63) ^ (longValue << 1));
        }
        return i6;
    }

    public static int u(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int L9 = C0287k.L(i6) * size;
        for (int i9 = 0; i9 < size; i9++) {
            Object obj = list.get(i9);
            if (obj instanceof C0283g) {
                int size2 = ((C0283g) obj).size();
                L9 = C0287k.N(size2) + size2 + L9;
            } else {
                L9 = C0287k.K((String) obj) + L9;
            }
        }
        return L9;
    }

    public static int v(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0287k.L(i6) * size) + w(list);
    }

    public static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i6 += C0287k.N(((Integer) list.get(i9)).intValue());
        }
        return i6;
    }

    public static int x(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0287k.L(i6) * size) + y(list);
    }

    public static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i6 += C0287k.P(((Long) list.get(i9)).longValue());
        }
        return i6;
    }

    public static Object z(Object obj, int i6, C0297v vVar, Object obj2, c0 c0Var) {
        return obj2;
    }
}
