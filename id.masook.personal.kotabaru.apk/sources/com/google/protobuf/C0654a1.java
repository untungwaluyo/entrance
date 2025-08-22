package com.google.protobuf;

import java.util.AbstractList;
import java.util.List;
import java.util.logging.Logger;

/* renamed from: com.google.protobuf.a1  reason: case insensitive filesystem */
public abstract class C0654a1 {

    /* renamed from: a  reason: collision with root package name */
    public static final Class f14478a;

    /* renamed from: b  reason: collision with root package name */
    public static final q1 f14479b;

    /* renamed from: c  reason: collision with root package name */
    public static final q1 f14480c = new Object();

    /* JADX WARNING: type inference failed for: r0v2, types: [com.google.protobuf.q1, java.lang.Object] */
    static {
        Class<?> cls;
        Class<?> cls2;
        q1 q1Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f14478a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                q1Var = (q1) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        f14479b = q1Var;
    }

    public static void B(q1 q1Var, Object obj, Object obj2) {
        q1Var.getClass();
        C0656b0 b0Var = (C0656b0) obj;
        p1 p1Var = b0Var.unknownFields;
        p1 p1Var2 = ((C0656b0) obj2).unknownFields;
        p1 p1Var3 = p1.f14523f;
        if (!p1Var3.equals(p1Var2)) {
            if (p1Var3.equals(p1Var)) {
                p1Var = p1.e(p1Var, p1Var2);
            } else {
                p1Var.getClass();
                if (!p1Var2.equals(p1Var3)) {
                    p1Var.a();
                    int i6 = p1Var.f14524a + p1Var2.f14524a;
                    p1Var.b(i6);
                    System.arraycopy(p1Var2.f14525b, 0, p1Var.f14525b, p1Var.f14524a, p1Var2.f14524a);
                    System.arraycopy(p1Var2.f14526c, 0, p1Var.f14526c, p1Var.f14524a, p1Var2.f14524a);
                    p1Var.f14524a = i6;
                }
            }
        }
        b0Var.unknownFields = p1Var;
    }

    public static boolean C(Object obj, Object obj2) {
        if (obj == obj2 || (obj != null && obj.equals(obj2))) {
            return true;
        }
        return false;
    }

    public static void D(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Boolean) list.get(i11)).getClass();
                    Logger logger = C0706w.f14577d;
                    i10++;
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    wVar.z0(((Boolean) list.get(i9)).booleanValue() ? (byte) 1 : 0);
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                wVar.A0(i6, ((Boolean) list.get(i9)).booleanValue());
                i9++;
            }
        }
    }

    public static void E(int i6, List list, C0713z0 z0Var) {
        if (list != null && !list.isEmpty()) {
            z0Var.getClass();
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((C0706w) z0Var.f14597a).C0(i6, (C0691o) list.get(i9));
            }
        }
    }

    public static void F(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Double) list.get(i11)).getClass();
                    Logger logger = C0706w.f14577d;
                    i10 += 8;
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    wVar.H0(Double.doubleToRawLongBits(((Double) list.get(i9)).doubleValue()));
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                double doubleValue = ((Double) list.get(i9)).doubleValue();
                wVar.getClass();
                wVar.G0(i6, Double.doubleToRawLongBits(doubleValue));
                i9++;
            }
        }
    }

    public static void G(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C0706w.l0(((Integer) list.get(i11)).intValue());
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    wVar.J0(((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                wVar.I0(i6, ((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
    }

    public static void H(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Integer) list.get(i11)).getClass();
                    Logger logger = C0706w.f14577d;
                    i10 += 4;
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    wVar.F0(((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                wVar.E0(i6, ((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
    }

    public static void I(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Long) list.get(i11)).getClass();
                    Logger logger = C0706w.f14577d;
                    i10 += 8;
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    wVar.H0(((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                wVar.G0(i6, ((Long) list.get(i9)).longValue());
                i9++;
            }
        }
    }

    public static void J(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Float) list.get(i11)).getClass();
                    Logger logger = C0706w.f14577d;
                    i10 += 4;
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    wVar.F0(Float.floatToRawIntBits(((Float) list.get(i9)).floatValue()));
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                float floatValue = ((Float) list.get(i9)).floatValue();
                wVar.getClass();
                wVar.E0(i6, Float.floatToRawIntBits(floatValue));
                i9++;
            }
        }
    }

    public static void K(int i6, List list, C0713z0 z0Var, Z0 z0) {
        if (list != null && !list.isEmpty()) {
            z0Var.getClass();
            for (int i9 = 0; i9 < list.size(); i9++) {
                z0Var.h(i6, list.get(i9), z0);
            }
        }
    }

    public static void L(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C0706w.l0(((Integer) list.get(i11)).intValue());
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    wVar.J0(((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                wVar.I0(i6, ((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
    }

    public static void M(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C0706w.x0(((Long) list.get(i11)).longValue());
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    wVar.U0(((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                wVar.T0(i6, ((Long) list.get(i9)).longValue());
                i9++;
            }
        }
    }

    public static void N(int i6, List list, C0713z0 z0Var, Z0 z0) {
        if (list != null && !list.isEmpty()) {
            z0Var.getClass();
            for (int i9 = 0; i9 < list.size(); i9++) {
                z0Var.k(i6, list.get(i9), z0);
            }
        }
    }

    public static void O(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Integer) list.get(i11)).getClass();
                    Logger logger = C0706w.f14577d;
                    i10 += 4;
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    wVar.F0(((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                wVar.E0(i6, ((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
    }

    public static void P(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Long) list.get(i11)).getClass();
                    Logger logger = C0706w.f14577d;
                    i10 += 8;
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    wVar.H0(((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                wVar.G0(i6, ((Long) list.get(i9)).longValue());
                i9++;
            }
        }
    }

    public static void Q(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    int intValue = ((Integer) list.get(i11)).intValue();
                    i10 += C0706w.v0((intValue >> 31) ^ (intValue << 1));
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    int intValue2 = ((Integer) list.get(i9)).intValue();
                    wVar.S0((intValue2 >> 31) ^ (intValue2 << 1));
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                int intValue3 = ((Integer) list.get(i9)).intValue();
                wVar.R0(i6, (intValue3 >> 31) ^ (intValue3 << 1));
                i9++;
            }
        }
    }

    public static void R(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    long longValue = ((Long) list.get(i11)).longValue();
                    i10 += C0706w.x0((longValue >> 63) ^ (longValue << 1));
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    long longValue2 = ((Long) list.get(i9)).longValue();
                    wVar.U0((longValue2 >> 63) ^ (longValue2 << 1));
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                long longValue3 = ((Long) list.get(i9)).longValue();
                wVar.T0(i6, (longValue3 >> 63) ^ (longValue3 << 1));
                i9++;
            }
        }
    }

    public static void S(int i6, List list, C0713z0 z0Var) {
        if (list != null && !list.isEmpty()) {
            z0Var.getClass();
            boolean z9 = list instanceof C0699s0;
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                C0699s0 s0Var = (C0699s0) list;
                while (i9 < list.size()) {
                    Object w7 = s0Var.w(i9);
                    if (w7 instanceof String) {
                        wVar.O0(i6, (String) w7);
                    } else {
                        wVar.C0(i6, (C0691o) w7);
                    }
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                wVar.O0(i6, (String) list.get(i9));
                i9++;
            }
        }
    }

    public static void T(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C0706w.v0(((Integer) list.get(i11)).intValue());
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    wVar.S0(((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                wVar.R0(i6, ((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
    }

    public static void U(int i6, List list, C0713z0 z0Var, boolean z9) {
        if (list != null && !list.isEmpty()) {
            C0706w wVar = (C0706w) z0Var.f14597a;
            int i9 = 0;
            if (z9) {
                wVar.Q0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C0706w.x0(((Long) list.get(i11)).longValue());
                }
                wVar.S0(i10);
                while (i9 < list.size()) {
                    wVar.U0(((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                wVar.T0(i6, ((Long) list.get(i9)).longValue());
                i9++;
            }
        }
    }

    public static int a(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0706w.b0(i6) * size;
    }

    public static int b(List list) {
        return list.size();
    }

    public static int c(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int t02 = C0706w.t0(i6) * size;
        for (int i9 = 0; i9 < list.size(); i9++) {
            t02 += C0706w.d0((C0691o) list.get(i9));
        }
        return t02;
    }

    public static int d(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0706w.t0(i6) * size) + e(list);
    }

    public static int e(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0665e0) {
            C0665e0 e0Var = (C0665e0) list;
            i6 = 0;
            while (i9 < size) {
                i6 += C0706w.l0(e0Var.g(i9));
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                i10 = i6 + C0706w.l0(((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
        return i6;
    }

    public static int f(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0706w.g0(i6) * size;
    }

    public static int g(List list) {
        return list.size() * 4;
    }

    public static int h(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0706w.h0(i6) * size;
    }

    public static int i(List list) {
        return list.size() * 8;
    }

    public static int j(int i6, List list, Z0 z0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0706w.j0(i6, (G0) list.get(i10), z0);
        }
        return i9;
    }

    public static int k(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0706w.t0(i6) * size) + l(list);
    }

    public static int l(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0665e0) {
            C0665e0 e0Var = (C0665e0) list;
            i6 = 0;
            while (i9 < size) {
                i6 += C0706w.l0(e0Var.g(i9));
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                i10 = i6 + C0706w.l0(((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
        return i6;
    }

    public static int m(int i6, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C0706w.t0(i6) * list.size()) + n(list);
    }

    public static int n(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0709x0) {
            C0709x0 x0Var = (C0709x0) list;
            i6 = 0;
            while (i9 < size) {
                x0Var.f(i9);
                i6 += C0706w.x0(x0Var.f14584b[i9]);
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                i10 = i6 + C0706w.x0(((Long) list.get(i9)).longValue());
                i9++;
            }
        }
        return i6;
    }

    public static int o(int i6, Object obj, Z0 z0) {
        int t02 = C0706w.t0(i6);
        int serializedSize = ((C0658c) ((G0) obj)).getSerializedSize(z0);
        return C0706w.v0(serializedSize) + serializedSize + t02;
    }

    public static int p(int i6, List list, Z0 z0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int t02 = C0706w.t0(i6) * size;
        for (int i9 = 0; i9 < size; i9++) {
            int serializedSize = ((C0658c) ((G0) list.get(i9))).getSerializedSize(z0);
            t02 += C0706w.v0(serializedSize) + serializedSize;
        }
        return t02;
    }

    public static int q(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0706w.t0(i6) * size) + r(list);
    }

    public static int r(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0665e0) {
            C0665e0 e0Var = (C0665e0) list;
            i6 = 0;
            while (i9 < size) {
                int g5 = e0Var.g(i9);
                i6 += C0706w.v0((g5 >> 31) ^ (g5 << 1));
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                int intValue = ((Integer) list.get(i9)).intValue();
                i10 = i6 + C0706w.v0((intValue >> 31) ^ (intValue << 1));
                i9++;
            }
        }
        return i6;
    }

    public static int s(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0706w.t0(i6) * size) + t(list);
    }

    public static int t(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0709x0) {
            C0709x0 x0Var = (C0709x0) list;
            i6 = 0;
            while (i9 < size) {
                x0Var.f(i9);
                long j = x0Var.f14584b[i9];
                i6 += C0706w.x0((j >> 63) ^ (j << 1));
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                long longValue = ((Long) list.get(i9)).longValue();
                i10 = i6 + C0706w.x0((longValue >> 63) ^ (longValue << 1));
                i9++;
            }
        }
        return i6;
    }

    public static int u(int i6, List list) {
        int s02;
        int s03;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        int t02 = C0706w.t0(i6) * size;
        if (list instanceof C0699s0) {
            C0699s0 s0Var = (C0699s0) list;
            while (i9 < size) {
                Object w7 = s0Var.w(i9);
                if (w7 instanceof C0691o) {
                    s03 = C0706w.d0((C0691o) w7);
                } else {
                    s03 = C0706w.s0((String) w7);
                }
                t02 = s03 + t02;
                i9++;
            }
        } else {
            while (i9 < size) {
                Object obj = list.get(i9);
                if (obj instanceof C0691o) {
                    s02 = C0706w.d0((C0691o) obj);
                } else {
                    s02 = C0706w.s0((String) obj);
                }
                t02 = s02 + t02;
                i9++;
            }
        }
        return t02;
    }

    public static int v(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0706w.t0(i6) * size) + w(list);
    }

    public static int w(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0665e0) {
            C0665e0 e0Var = (C0665e0) list;
            i6 = 0;
            while (i9 < size) {
                i6 += C0706w.v0(e0Var.g(i9));
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                i10 = i6 + C0706w.v0(((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
        return i6;
    }

    public static int x(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0706w.t0(i6) * size) + y(list);
    }

    public static int y(List list) {
        int i6;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0709x0) {
            C0709x0 x0Var = (C0709x0) list;
            i6 = 0;
            while (i9 < size) {
                x0Var.f(i9);
                i6 += C0706w.x0(x0Var.f14584b[i9]);
                i9++;
            }
        } else {
            int i10 = 0;
            while (i9 < size) {
                i10 = i6 + C0706w.x0(((Long) list.get(i9)).longValue());
                i9++;
            }
        }
        return i6;
    }

    public static Object z(Object obj, int i6, AbstractList abstractList, C0677i0 i0Var, Object obj2, q1 q1Var) {
        if (i0Var == null) {
            return obj2;
        }
        int size = abstractList.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Integer num = (Integer) abstractList.get(i10);
            int intValue = num.intValue();
            if (i0Var.a(intValue) != null) {
                if (i10 != i9) {
                    abstractList.set(i9, num);
                }
                i9++;
            } else {
                if (obj2 == null) {
                    q1Var.getClass();
                    obj2 = q1.a(obj);
                }
                q1Var.getClass();
                ((p1) obj2).f(i6 << 3, Long.valueOf((long) intValue));
            }
        }
        if (i9 != size) {
            abstractList.subList(i9, size).clear();
        }
        return obj2;
    }

    public static Object A(Object obj, int i6, List list, Object obj2, q1 q1Var) {
        return obj2;
    }
}
