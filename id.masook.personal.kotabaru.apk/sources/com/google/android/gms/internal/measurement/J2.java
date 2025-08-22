package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.List;

public abstract class J2 {

    /* renamed from: a  reason: collision with root package name */
    public static final C0545f2 f13263a = new C0545f2(1);

    static {
        F2 f22 = F2.f13236c;
    }

    public static int A(List list) {
        return list.size() * 8;
    }

    public static int B(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (Z1.e0(i6 << 3) + 8) * size;
    }

    public static int C(int i6, Object obj, I2 i22) {
        return Z1.N((S1) obj, i22) + Z1.e0(i6 << 3);
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || !obj.equals(obj2)) {
            return false;
        }
        return true;
    }

    public static void b(Object obj, Object obj2) {
        C0555h2 h2Var = (C0555h2) obj;
        M2 m22 = h2Var.zzc;
        M2 m23 = ((C0555h2) obj2).zzc;
        M2 m24 = M2.f13286f;
        if (!m24.equals(m23)) {
            if (m24.equals(m22)) {
                int i6 = m22.f13287a + m23.f13287a;
                int[] copyOf = Arrays.copyOf(m22.f13288b, i6);
                System.arraycopy(m23.f13288b, 0, copyOf, m22.f13287a, m23.f13287a);
                Object[] copyOf2 = Arrays.copyOf(m22.f13289c, i6);
                System.arraycopy(m23.f13289c, 0, copyOf2, m22.f13287a, m23.f13287a);
                m22 = new M2(i6, copyOf, copyOf2, true);
            } else {
                m22.getClass();
                if (!m23.equals(m24)) {
                    if (m22.f13291e) {
                        int i9 = m22.f13287a + m23.f13287a;
                        m22.e(i9);
                        System.arraycopy(m23.f13288b, 0, m22.f13288b, m22.f13287a, m23.f13287a);
                        System.arraycopy(m23.f13289c, 0, m22.f13289c, m22.f13287a, m23.f13287a);
                        m22.f13287a = i9;
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        h2Var.zzc = m22;
    }

    public static Object c(Object obj, int i6, int i9, Object obj2, C0545f2 f2Var) {
        if (obj2 == null) {
            f2Var.getClass();
            obj2 = C0545f2.d(obj);
        }
        ((M2) obj2).d(i6 << 3, Long.valueOf((long) i9));
        return obj2;
    }

    public static void d(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z9) {
                z12.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Double) list.get(i11)).getClass();
                    i10 += 8;
                }
                z12.Y(i10);
                while (i9 < list.size()) {
                    z12.b0(Double.doubleToRawLongBits(((Double) list.get(i9)).doubleValue()));
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                z12.U(i6, Double.doubleToRawLongBits(((Double) list.get(i9)).doubleValue()));
                i9++;
            }
        }
    }

    public static void e(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z9) {
                z12.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Float) list.get(i11)).getClass();
                    i10 += 4;
                }
                z12.Y(i10);
                while (i9 < list.size()) {
                    z12.Z(Float.floatToRawIntBits(((Float) list.get(i9)).floatValue()));
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                z12.S(i6, Float.floatToRawIntBits(((Float) list.get(i9)).floatValue()));
                i9++;
            }
        }
    }

    public static void f(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            v2Var.getClass();
            boolean z10 = list instanceof C0614t2;
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z10) {
                C0614t2 t2Var = (C0614t2) list;
                if (z9) {
                    z12.P(i6, 2);
                    int i10 = 0;
                    for (int i11 = 0; i11 < t2Var.f13646c; i11++) {
                        i10 += Z1.L(t2Var.f(i11));
                    }
                    z12.Y(i10);
                    while (i9 < t2Var.f13646c) {
                        z12.a0(t2Var.f(i9));
                        i9++;
                    }
                    return;
                }
                while (i9 < t2Var.f13646c) {
                    z12.T(i6, t2Var.f(i9));
                    i9++;
                }
            } else if (z9) {
                z12.P(i6, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += Z1.L(((Long) list.get(i13)).longValue());
                }
                z12.Y(i12);
                while (i9 < list.size()) {
                    z12.a0(((Long) list.get(i9)).longValue());
                    i9++;
                }
            } else {
                while (i9 < list.size()) {
                    z12.T(i6, ((Long) list.get(i9)).longValue());
                    i9++;
                }
            }
        }
    }

    public static void g(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            v2Var.getClass();
            boolean z10 = list instanceof C0614t2;
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z10) {
                C0614t2 t2Var = (C0614t2) list;
                if (z9) {
                    z12.P(i6, 2);
                    int i10 = 0;
                    for (int i11 = 0; i11 < t2Var.f13646c; i11++) {
                        i10 += Z1.L(t2Var.f(i11));
                    }
                    z12.Y(i10);
                    while (i9 < t2Var.f13646c) {
                        z12.a0(t2Var.f(i9));
                        i9++;
                    }
                    return;
                }
                while (i9 < t2Var.f13646c) {
                    z12.T(i6, t2Var.f(i9));
                    i9++;
                }
            } else if (z9) {
                z12.P(i6, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += Z1.L(((Long) list.get(i13)).longValue());
                }
                z12.Y(i12);
                while (i9 < list.size()) {
                    z12.a0(((Long) list.get(i9)).longValue());
                    i9++;
                }
            } else {
                while (i9 < list.size()) {
                    z12.T(i6, ((Long) list.get(i9)).longValue());
                    i9++;
                }
            }
        }
    }

    public static void h(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            v2Var.getClass();
            boolean z10 = list instanceof C0614t2;
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z10) {
                C0614t2 t2Var = (C0614t2) list;
                if (z9) {
                    z12.P(i6, 2);
                    int i10 = 0;
                    for (int i11 = 0; i11 < t2Var.f13646c; i11++) {
                        long f9 = t2Var.f(i11);
                        i10 += Z1.L((f9 >> 63) ^ (f9 + f9));
                    }
                    z12.Y(i10);
                    while (i9 < t2Var.f13646c) {
                        long f10 = t2Var.f(i9);
                        z12.a0((f10 >> 63) ^ (f10 + f10));
                        i9++;
                    }
                    return;
                }
                while (i9 < t2Var.f13646c) {
                    long f11 = t2Var.f(i9);
                    z12.T(i6, (f11 >> 63) ^ (f11 + f11));
                    i9++;
                }
            } else if (z9) {
                z12.P(i6, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    long longValue = ((Long) list.get(i13)).longValue();
                    i12 += Z1.L((longValue >> 63) ^ (longValue + longValue));
                }
                z12.Y(i12);
                while (i9 < list.size()) {
                    long longValue2 = ((Long) list.get(i9)).longValue();
                    z12.a0((longValue2 >> 63) ^ (longValue2 + longValue2));
                    i9++;
                }
            } else {
                while (i9 < list.size()) {
                    long longValue3 = ((Long) list.get(i9)).longValue();
                    z12.T(i6, (longValue3 >> 63) ^ (longValue3 + longValue3));
                    i9++;
                }
            }
        }
    }

    public static void i(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            v2Var.getClass();
            boolean z10 = list instanceof C0614t2;
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z10) {
                C0614t2 t2Var = (C0614t2) list;
                if (z9) {
                    z12.P(i6, 2);
                    int i10 = 0;
                    for (int i11 = 0; i11 < t2Var.f13646c; i11++) {
                        t2Var.f(i11);
                        i10 += 8;
                    }
                    z12.Y(i10);
                    while (i9 < t2Var.f13646c) {
                        z12.b0(t2Var.f(i9));
                        i9++;
                    }
                    return;
                }
                while (i9 < t2Var.f13646c) {
                    z12.U(i6, t2Var.f(i9));
                    i9++;
                }
            } else if (z9) {
                z12.P(i6, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Long) list.get(i13)).getClass();
                    i12 += 8;
                }
                z12.Y(i12);
                while (i9 < list.size()) {
                    z12.b0(((Long) list.get(i9)).longValue());
                    i9++;
                }
            } else {
                while (i9 < list.size()) {
                    z12.U(i6, ((Long) list.get(i9)).longValue());
                    i9++;
                }
            }
        }
    }

    public static void j(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            v2Var.getClass();
            boolean z10 = list instanceof C0614t2;
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z10) {
                C0614t2 t2Var = (C0614t2) list;
                if (z9) {
                    z12.P(i6, 2);
                    int i10 = 0;
                    for (int i11 = 0; i11 < t2Var.f13646c; i11++) {
                        t2Var.f(i11);
                        i10 += 8;
                    }
                    z12.Y(i10);
                    while (i9 < t2Var.f13646c) {
                        z12.b0(t2Var.f(i9));
                        i9++;
                    }
                    return;
                }
                while (i9 < t2Var.f13646c) {
                    z12.U(i6, t2Var.f(i9));
                    i9++;
                }
            } else if (z9) {
                z12.P(i6, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Long) list.get(i13)).getClass();
                    i12 += 8;
                }
                z12.Y(i12);
                while (i9 < list.size()) {
                    z12.b0(((Long) list.get(i9)).longValue());
                    i9++;
                }
            } else {
                while (i9 < list.size()) {
                    z12.U(i6, ((Long) list.get(i9)).longValue());
                    i9++;
                }
            }
        }
    }

    public static void k(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            v2Var.getClass();
            boolean z10 = list instanceof C0560i2;
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z10) {
                C0560i2 i2Var = (C0560i2) list;
                if (z9) {
                    z12.P(i6, 2);
                    int i10 = 0;
                    for (int i11 = 0; i11 < i2Var.f13561c; i11++) {
                        i10 += Z1.L((long) i2Var.g(i11));
                    }
                    z12.Y(i10);
                    while (i9 < i2Var.f13561c) {
                        z12.X(i2Var.g(i9));
                        i9++;
                    }
                    return;
                }
                while (i9 < i2Var.f13561c) {
                    z12.Q(i6, i2Var.g(i9));
                    i9++;
                }
            } else if (z9) {
                z12.P(i6, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += Z1.L((long) ((Integer) list.get(i13)).intValue());
                }
                z12.Y(i12);
                while (i9 < list.size()) {
                    z12.X(((Integer) list.get(i9)).intValue());
                    i9++;
                }
            } else {
                while (i9 < list.size()) {
                    z12.Q(i6, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
            }
        }
    }

    public static void l(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            v2Var.getClass();
            boolean z10 = list instanceof C0560i2;
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z10) {
                C0560i2 i2Var = (C0560i2) list;
                if (z9) {
                    z12.P(i6, 2);
                    int i10 = 0;
                    for (int i11 = 0; i11 < i2Var.f13561c; i11++) {
                        i10 += Z1.e0(i2Var.g(i11));
                    }
                    z12.Y(i10);
                    while (i9 < i2Var.f13561c) {
                        z12.Y(i2Var.g(i9));
                        i9++;
                    }
                    return;
                }
                while (i9 < i2Var.f13561c) {
                    z12.R(i6, i2Var.g(i9));
                    i9++;
                }
            } else if (z9) {
                z12.P(i6, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += Z1.e0(((Integer) list.get(i13)).intValue());
                }
                z12.Y(i12);
                while (i9 < list.size()) {
                    z12.Y(((Integer) list.get(i9)).intValue());
                    i9++;
                }
            } else {
                while (i9 < list.size()) {
                    z12.R(i6, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
            }
        }
    }

    public static void m(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            v2Var.getClass();
            boolean z10 = list instanceof C0560i2;
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z10) {
                C0560i2 i2Var = (C0560i2) list;
                if (z9) {
                    z12.P(i6, 2);
                    int i10 = 0;
                    for (int i11 = 0; i11 < i2Var.f13561c; i11++) {
                        int g5 = i2Var.g(i11);
                        i10 += Z1.e0((g5 >> 31) ^ (g5 + g5));
                    }
                    z12.Y(i10);
                    while (i9 < i2Var.f13561c) {
                        int g9 = i2Var.g(i9);
                        z12.Y((g9 >> 31) ^ (g9 + g9));
                        i9++;
                    }
                    return;
                }
                while (i9 < i2Var.f13561c) {
                    int g10 = i2Var.g(i9);
                    z12.R(i6, (g10 >> 31) ^ (g10 + g10));
                    i9++;
                }
            } else if (z9) {
                z12.P(i6, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    int intValue = ((Integer) list.get(i13)).intValue();
                    i12 += Z1.e0((intValue >> 31) ^ (intValue + intValue));
                }
                z12.Y(i12);
                while (i9 < list.size()) {
                    int intValue2 = ((Integer) list.get(i9)).intValue();
                    z12.Y((intValue2 >> 31) ^ (intValue2 + intValue2));
                    i9++;
                }
            } else {
                while (i9 < list.size()) {
                    int intValue3 = ((Integer) list.get(i9)).intValue();
                    z12.R(i6, (intValue3 >> 31) ^ (intValue3 + intValue3));
                    i9++;
                }
            }
        }
    }

    public static void n(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            v2Var.getClass();
            boolean z10 = list instanceof C0560i2;
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z10) {
                C0560i2 i2Var = (C0560i2) list;
                if (z9) {
                    z12.P(i6, 2);
                    int i10 = 0;
                    for (int i11 = 0; i11 < i2Var.f13561c; i11++) {
                        i2Var.g(i11);
                        i10 += 4;
                    }
                    z12.Y(i10);
                    while (i9 < i2Var.f13561c) {
                        z12.Z(i2Var.g(i9));
                        i9++;
                    }
                    return;
                }
                while (i9 < i2Var.f13561c) {
                    z12.S(i6, i2Var.g(i9));
                    i9++;
                }
            } else if (z9) {
                z12.P(i6, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Integer) list.get(i13)).getClass();
                    i12 += 4;
                }
                z12.Y(i12);
                while (i9 < list.size()) {
                    z12.Z(((Integer) list.get(i9)).intValue());
                    i9++;
                }
            } else {
                while (i9 < list.size()) {
                    z12.S(i6, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
            }
        }
    }

    public static void o(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            v2Var.getClass();
            boolean z10 = list instanceof C0560i2;
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z10) {
                C0560i2 i2Var = (C0560i2) list;
                if (z9) {
                    z12.P(i6, 2);
                    int i10 = 0;
                    for (int i11 = 0; i11 < i2Var.f13561c; i11++) {
                        i2Var.g(i11);
                        i10 += 4;
                    }
                    z12.Y(i10);
                    while (i9 < i2Var.f13561c) {
                        z12.Z(i2Var.g(i9));
                        i9++;
                    }
                    return;
                }
                while (i9 < i2Var.f13561c) {
                    z12.S(i6, i2Var.g(i9));
                    i9++;
                }
            } else if (z9) {
                z12.P(i6, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Integer) list.get(i13)).getClass();
                    i12 += 4;
                }
                z12.Y(i12);
                while (i9 < list.size()) {
                    z12.Z(((Integer) list.get(i9)).intValue());
                    i9++;
                }
            } else {
                while (i9 < list.size()) {
                    z12.S(i6, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
            }
        }
    }

    public static void p(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            v2Var.getClass();
            boolean z10 = list instanceof C0560i2;
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z10) {
                C0560i2 i2Var = (C0560i2) list;
                if (z9) {
                    z12.P(i6, 2);
                    int i10 = 0;
                    for (int i11 = 0; i11 < i2Var.f13561c; i11++) {
                        i10 += Z1.L((long) i2Var.g(i11));
                    }
                    z12.Y(i10);
                    while (i9 < i2Var.f13561c) {
                        z12.X(i2Var.g(i9));
                        i9++;
                    }
                    return;
                }
                while (i9 < i2Var.f13561c) {
                    z12.Q(i6, i2Var.g(i9));
                    i9++;
                }
            } else if (z9) {
                z12.P(i6, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += Z1.L((long) ((Integer) list.get(i13)).intValue());
                }
                z12.Y(i12);
                while (i9 < list.size()) {
                    z12.X(((Integer) list.get(i9)).intValue());
                    i9++;
                }
            } else {
                while (i9 < list.size()) {
                    z12.Q(i6, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
            }
        }
    }

    public static void q(int i6, List list, C0624v2 v2Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            Z1 z12 = (Z1) v2Var.f13659a;
            int i9 = 0;
            if (z9) {
                z12.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Boolean) list.get(i11)).getClass();
                    i10++;
                }
                z12.Y(i10);
                while (i9 < list.size()) {
                    z12.W(((Boolean) list.get(i9)).booleanValue() ? (byte) 1 : 0);
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i9)).booleanValue();
                z12.Y(i6 << 3);
                z12.W(booleanValue ? (byte) 1 : 0);
                i9++;
            }
        }
    }

    public static int r(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0614t2) {
            C0614t2 t2Var = (C0614t2) list;
            i6 = 0;
            while (i9 < size) {
                i6 += Z1.L(t2Var.f(i9));
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                i10 = i6 + Z1.L(((Long) list.get(i9)).longValue());
                i9++;
            }
        }
        return i6;
    }

    public static int s(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0614t2) {
            C0614t2 t2Var = (C0614t2) list;
            i6 = 0;
            while (i9 < size) {
                i6 += Z1.L(t2Var.f(i9));
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                i10 = i6 + Z1.L(((Long) list.get(i9)).longValue());
                i9++;
            }
        }
        return i6;
    }

    public static int t(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0614t2) {
            C0614t2 t2Var = (C0614t2) list;
            i6 = 0;
            while (i9 < size) {
                long f9 = t2Var.f(i9);
                i6 += Z1.L((f9 >> 63) ^ (f9 + f9));
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                long longValue = ((Long) list.get(i9)).longValue();
                i10 = i6 + Z1.L((longValue >> 63) ^ (longValue + longValue));
                i9++;
            }
        }
        return i6;
    }

    public static int u(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0560i2) {
            C0560i2 i2Var = (C0560i2) list;
            i6 = 0;
            while (i9 < size) {
                i6 += Z1.L((long) i2Var.g(i9));
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                i10 = i6 + Z1.L((long) ((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
        return i6;
    }

    public static int v(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0560i2) {
            C0560i2 i2Var = (C0560i2) list;
            i6 = 0;
            while (i9 < size) {
                i6 += Z1.L((long) i2Var.g(i9));
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                i10 = i6 + Z1.L((long) ((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
        return i6;
    }

    public static int w(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0560i2) {
            C0560i2 i2Var = (C0560i2) list;
            i6 = 0;
            while (i9 < size) {
                i6 += Z1.e0(i2Var.g(i9));
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                i10 = i6 + Z1.e0(((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
        return i6;
    }

    public static int x(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0560i2) {
            C0560i2 i2Var = (C0560i2) list;
            i6 = 0;
            while (i9 < size) {
                int g5 = i2Var.g(i9);
                i6 += Z1.e0((g5 >> 31) ^ (g5 + g5));
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                int intValue = ((Integer) list.get(i9)).intValue();
                i10 = i6 + Z1.e0((intValue >> 31) ^ (intValue + intValue));
                i9++;
            }
        }
        return i6;
    }

    public static int y(List list) {
        return list.size() * 4;
    }

    public static int z(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (Z1.e0(i6 << 3) + 4) * size;
    }
}
