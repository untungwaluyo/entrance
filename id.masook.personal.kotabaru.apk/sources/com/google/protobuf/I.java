package com.google.protobuf;

import H0.C0024w;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class I {
    public static int a(Map.Entry entry) {
        return ((Y) entry.getKey()).f14456a;
    }

    public static Z b(H h5, G0 g0, int i6) {
        return h5.a(i6, g0);
    }

    public static P c(Object obj) {
        return ((GeneratedMessageLite$ExtendableMessage) obj).extensions;
    }

    public static P d(Object obj) {
        return ((GeneratedMessageLite$ExtendableMessage) obj).ensureExtensionsAreMutable();
    }

    public static void e(Object obj) {
        ((GeneratedMessageLite$ExtendableMessage) obj).extensions.m();
    }

    public static Object f(Object obj, C0024w wVar, Z z9, H h5, P p5, Object obj2, q1 q1Var) {
        Object obj3;
        Object obj4;
        ArrayList arrayList;
        Y y8 = z9.f14467d;
        int i6 = y8.f14456a;
        J1 j12 = y8.f14457b;
        if (y8.f14458c && y8.f14459d) {
            switch (j12.ordinal()) {
                case 0:
                    arrayList = new ArrayList();
                    wVar.p(arrayList);
                    break;
                case 1:
                    arrayList = new ArrayList();
                    wVar.z(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    wVar.D(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    wVar.S(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    wVar.B(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    wVar.x(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    wVar.v(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    wVar.j(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    wVar.Q(arrayList);
                    break;
                case 13:
                    ArrayList arrayList2 = new ArrayList();
                    wVar.r(arrayList2);
                    obj2 = C0654a1.z(obj, i6, arrayList2, (C0677i0) null, obj2, q1Var);
                    arrayList = arrayList2;
                    break;
                case 14:
                    arrayList = new ArrayList();
                    wVar.G(arrayList);
                    break;
                case 15:
                    arrayList = new ArrayList();
                    wVar.I(arrayList);
                    break;
                case 16:
                    arrayList = new ArrayList();
                    wVar.K(arrayList);
                    break;
                case 17:
                    arrayList = new ArrayList();
                    wVar.M(arrayList);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + y8.f14457b);
            }
            p5.p(y8, arrayList);
        } else if (j12 != J1.ENUM) {
            int ordinal = j12.ordinal();
            G0 g0 = z9.f14466c;
            switch (ordinal) {
                case 0:
                    wVar.U(1);
                    obj3 = Double.valueOf(((C0700t) wVar.f1839e).n());
                    break;
                case 1:
                    wVar.U(5);
                    obj3 = Float.valueOf(((C0700t) wVar.f1839e).r());
                    break;
                case 2:
                    wVar.U(0);
                    obj3 = Long.valueOf(((C0700t) wVar.f1839e).u());
                    break;
                case 3:
                    wVar.U(0);
                    obj3 = Long.valueOf(((C0700t) wVar.f1839e).G());
                    break;
                case 4:
                    wVar.U(0);
                    obj3 = Integer.valueOf(((C0700t) wVar.f1839e).t());
                    break;
                case 5:
                    wVar.U(1);
                    obj3 = Long.valueOf(((C0700t) wVar.f1839e).q());
                    break;
                case 6:
                    wVar.U(5);
                    obj3 = Integer.valueOf(((C0700t) wVar.f1839e).p());
                    break;
                case 7:
                    wVar.U(0);
                    obj3 = Boolean.valueOf(((C0700t) wVar.f1839e).l());
                    break;
                case 8:
                    wVar.U(2);
                    obj3 = ((C0700t) wVar.f1839e).C();
                    break;
                case 9:
                    if (!y8.f14458c) {
                        Object obj5 = p5.f14432a.get(y8);
                        if (obj5 instanceof C0656b0) {
                            Z0 b9 = W0.f14450c.b(obj5);
                            if (!((C0656b0) obj5).isMutable()) {
                                Object newInstance = b9.newInstance();
                                b9.a(newInstance, obj5);
                                p5.p(y8, newInstance);
                                obj5 = newInstance;
                            }
                            wVar.U(3);
                            wVar.f(obj5, b9, h5);
                            return obj2;
                        }
                    }
                    Class<?> cls = g0.getClass();
                    wVar.U(3);
                    Z0 a3 = W0.f14450c.a(cls);
                    Object newInstance2 = a3.newInstance();
                    wVar.f(newInstance2, a3, h5);
                    a3.b(newInstance2);
                    obj3 = newInstance2;
                    break;
                case 10:
                    if (!y8.f14458c) {
                        Object obj6 = p5.f14432a.get(y8);
                        if (obj6 instanceof C0656b0) {
                            Z0 b10 = W0.f14450c.b(obj6);
                            if (!((C0656b0) obj6).isMutable()) {
                                Object newInstance3 = b10.newInstance();
                                b10.a(newInstance3, obj6);
                                p5.p(y8, newInstance3);
                                obj6 = newInstance3;
                            }
                            wVar.U(2);
                            wVar.h(obj6, b10, h5);
                            return obj2;
                        }
                    }
                    obj3 = wVar.E(g0.getClass(), h5);
                    break;
                case 11:
                    obj3 = wVar.l();
                    break;
                case 12:
                    wVar.U(0);
                    obj3 = Integer.valueOf(((C0700t) wVar.f1839e).F());
                    break;
                case 13:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 14:
                    wVar.U(5);
                    obj3 = Integer.valueOf(((C0700t) wVar.f1839e).y());
                    break;
                case 15:
                    wVar.U(1);
                    obj3 = Long.valueOf(((C0700t) wVar.f1839e).z());
                    break;
                case 16:
                    wVar.U(0);
                    obj3 = Integer.valueOf(((C0700t) wVar.f1839e).A());
                    break;
                case 17:
                    wVar.U(0);
                    obj3 = Long.valueOf(((C0700t) wVar.f1839e).B());
                    break;
                default:
                    obj3 = null;
                    break;
            }
            if (y8.f14458c) {
                p5.a(y8, obj3);
            } else {
                int ordinal2 = y8.f14457b.ordinal();
                if ((ordinal2 == 9 || ordinal2 == 10) && (obj4 = p5.f14432a.get(y8)) != null) {
                    obj3 = ((G0) obj4).toBuilder().mergeFrom((G0) obj3).buildPartial();
                }
                p5.p(y8, obj3);
            }
        } else {
            wVar.U(0);
            ((C0700t) wVar.f1839e).t();
            throw null;
        }
        return obj2;
    }

    public static void g(C0713z0 z0Var, Map.Entry entry) {
        Y y8 = (Y) entry.getKey();
        boolean z9 = y8.f14458c;
        J1 j12 = y8.f14457b;
        int i6 = y8.f14456a;
        if (z9) {
            int ordinal = j12.ordinal();
            boolean z10 = y8.f14459d;
            switch (ordinal) {
                case 0:
                    C0654a1.F(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                case 1:
                    C0654a1.J(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                case 2:
                    C0654a1.M(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                case 3:
                    C0654a1.U(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                case 4:
                    C0654a1.L(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                case 5:
                    C0654a1.I(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                case 6:
                    C0654a1.H(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                case 7:
                    C0654a1.D(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                case 8:
                    C0654a1.S(i6, (List) entry.getValue(), z0Var);
                    return;
                case 9:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        C0654a1.K(i6, (List) entry.getValue(), z0Var, W0.f14450c.a(list.get(0).getClass()));
                        return;
                    }
                    return;
                case 10:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        C0654a1.N(i6, (List) entry.getValue(), z0Var, W0.f14450c.a(list2.get(0).getClass()));
                        return;
                    }
                    return;
                case 11:
                    C0654a1.E(i6, (List) entry.getValue(), z0Var);
                    return;
                case 12:
                    C0654a1.T(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                case 13:
                    C0654a1.L(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                case 14:
                    C0654a1.O(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                case 15:
                    C0654a1.P(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                case 16:
                    C0654a1.Q(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                case 17:
                    C0654a1.R(i6, (List) entry.getValue(), z0Var, z10);
                    return;
                default:
                    return;
            }
        } else {
            switch (j12.ordinal()) {
                case 0:
                    z0Var.c(i6, ((Double) entry.getValue()).doubleValue());
                    return;
                case 1:
                    z0Var.g(i6, ((Float) entry.getValue()).floatValue());
                    return;
                case 2:
                    z0Var.j(i6, ((Long) entry.getValue()).longValue());
                    return;
                case 3:
                    z0Var.q(i6, ((Long) entry.getValue()).longValue());
                    return;
                case 4:
                    z0Var.i(i6, ((Integer) entry.getValue()).intValue());
                    return;
                case 5:
                    z0Var.f(i6, ((Long) entry.getValue()).longValue());
                    return;
                case 6:
                    z0Var.e(i6, ((Integer) entry.getValue()).intValue());
                    return;
                case 7:
                    z0Var.a(i6, ((Boolean) entry.getValue()).booleanValue());
                    return;
                case 8:
                    ((C0706w) z0Var.f14597a).O0(i6, (String) entry.getValue());
                    return;
                case 9:
                    z0Var.h(i6, entry.getValue(), W0.f14450c.a(entry.getValue().getClass()));
                    return;
                case 10:
                    z0Var.k(i6, entry.getValue(), W0.f14450c.a(entry.getValue().getClass()));
                    return;
                case 11:
                    z0Var.b(i6, (C0691o) entry.getValue());
                    return;
                case 12:
                    z0Var.p(i6, ((Integer) entry.getValue()).intValue());
                    return;
                case 13:
                    z0Var.i(i6, ((Integer) entry.getValue()).intValue());
                    return;
                case 14:
                    z0Var.l(i6, ((Integer) entry.getValue()).intValue());
                    return;
                case 15:
                    z0Var.m(i6, ((Long) entry.getValue()).longValue());
                    return;
                case 16:
                    z0Var.n(i6, ((Integer) entry.getValue()).intValue());
                    return;
                case 17:
                    z0Var.o(i6, ((Long) entry.getValue()).longValue());
                    return;
                default:
                    return;
            }
        }
    }
}
