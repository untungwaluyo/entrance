package com.google.android.gms.internal.measurement;

import A1.c;
import I4.w;
import O2.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.s  reason: case insensitive filesystem */
public final class C0606s {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f13624a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f13625b;

    public C0606s(int i6) {
        this.f13625b = i6;
    }

    private final C0582n b(String str, w wVar, ArrayList arrayList) {
        C0626w wVar2 = C0626w.ADD;
        int ordinal = a.s(str).ordinal();
        if (ordinal == 0) {
            a.o("ADD", 2, arrayList);
            C0582n c9 = ((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(0));
            C0582n c10 = ((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(1));
            if ((c9 instanceof C0562j) || (c9 instanceof C0597q) || (c10 instanceof C0562j) || (c10 instanceof C0597q)) {
                return new C0597q(String.valueOf(c9.b()).concat(String.valueOf(c10.b())));
            }
            return new C0547g(Double.valueOf(c10.c().doubleValue() + c9.c().doubleValue()));
        } else if (ordinal == 21) {
            a.o("DIVIDE", 2, arrayList);
            return new C0547g(Double.valueOf(((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(0)).c().doubleValue() / ((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(1)).c().doubleValue()));
        } else if (ordinal == 59) {
            a.o("SUBTRACT", 2, arrayList);
            C0582n c11 = ((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(0));
            C0611t tVar = (C0611t) wVar.f2684c;
            return new C0547g(Double.valueOf(c11.c().doubleValue() + (-tVar.c(wVar, (C0582n) arrayList.get(1)).c().doubleValue())));
        } else if (ordinal == 52 || ordinal == 53) {
            a.o(str, 2, arrayList);
            C0582n c12 = ((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(0));
            wVar.A((C0582n) arrayList.get(1));
            return c12;
        } else if (ordinal == 55 || ordinal == 56) {
            a.o(str, 1, arrayList);
            return ((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(0));
        } else {
            switch (ordinal) {
                case 44:
                    a.o("MODULUS", 2, arrayList);
                    return new C0547g(Double.valueOf(((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(0)).c().doubleValue() % ((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(1)).c().doubleValue()));
                case 45:
                    a.o("MULTIPLY", 2, arrayList);
                    return new C0547g(Double.valueOf(((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(1)).c().doubleValue() * ((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(0)).c().doubleValue()));
                case 46:
                    a.o("NEGATE", 1, arrayList);
                    return new C0547g(Double.valueOf(-((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(0)).c().doubleValue()));
                default:
                    c(str);
                    throw null;
            }
        }
    }

    public static C0577m d(w wVar, ArrayList arrayList) {
        C0626w wVar2 = C0626w.ADD;
        a.p("FN", 2, arrayList);
        C0582n c9 = ((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(0));
        C0582n c10 = ((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(1));
        if (c10 instanceof C0532d) {
            List l5 = ((C0532d) c10).l();
            List arrayList2 = new ArrayList();
            if (arrayList.size() > 2) {
                arrayList2 = arrayList.subList(2, arrayList.size());
            }
            return new C0577m(c9.b(), (ArrayList) l5, arrayList2, wVar);
        }
        throw new IllegalArgumentException(c.j("FN requires an ArrayValue of parameter names found ", c10.getClass().getCanonicalName()));
    }

    public static boolean e(C0582n nVar, C0582n nVar2) {
        int i6;
        if (nVar instanceof C0562j) {
            nVar = new C0597q(nVar.b());
        }
        if (nVar2 instanceof C0562j) {
            nVar2 = new C0597q(nVar2.b());
        }
        if (!(nVar instanceof C0597q) || !(nVar2 instanceof C0597q)) {
            double doubleValue = nVar.c().doubleValue();
            double doubleValue2 = nVar2.c().doubleValue();
            if (Double.isNaN(doubleValue) || Double.isNaN(doubleValue2) || ((doubleValue == 0.0d && doubleValue2 == 0.0d) || ((i6 == 0 && doubleValue2 == 0.0d) || Double.compare(doubleValue, doubleValue2) >= 0))) {
                return false;
            }
            return true;
        } else if (((C0597q) nVar).f13609a.compareTo(((C0597q) nVar2).f13609a) < 0) {
            return true;
        } else {
            return false;
        }
    }

    public static C0582n f(C0621v vVar, C0582n nVar, C0582n nVar2) {
        if (nVar instanceof Iterable) {
            return h(vVar, ((Iterable) nVar).iterator(), nVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    public static boolean g(C0582n nVar, C0582n nVar2) {
        if (nVar.getClass().equals(nVar2.getClass())) {
            if ((nVar instanceof r) || (nVar instanceof C0572l)) {
                return true;
            }
            if (nVar instanceof C0547g) {
                if (Double.isNaN(nVar.c().doubleValue()) || Double.isNaN(nVar2.c().doubleValue()) || nVar.c().doubleValue() != nVar2.c().doubleValue()) {
                    return false;
                }
                return true;
            } else if (nVar instanceof C0597q) {
                return nVar.b().equals(nVar2.b());
            } else {
                if (nVar instanceof C0537e) {
                    return nVar.a().equals(nVar2.a());
                }
                if (nVar == nVar2) {
                    return true;
                }
                return false;
            }
        } else if (((nVar instanceof r) || (nVar instanceof C0572l)) && ((nVar2 instanceof r) || (nVar2 instanceof C0572l))) {
            return true;
        } else {
            boolean z9 = nVar instanceof C0547g;
            if (z9 && (nVar2 instanceof C0597q)) {
                return g(nVar, new C0547g(nVar2.c()));
            }
            boolean z10 = nVar instanceof C0597q;
            if (z10 && (nVar2 instanceof C0547g)) {
                return g(new C0547g(nVar.c()), nVar2);
            }
            if (nVar instanceof C0537e) {
                return g(new C0547g(nVar.c()), nVar2);
            }
            if (nVar2 instanceof C0537e) {
                return g(nVar, new C0547g(nVar2.c()));
            }
            if ((z10 || z9) && (nVar2 instanceof C0562j)) {
                return g(nVar, new C0597q(nVar2.b()));
            }
            if (!(nVar instanceof C0562j) || (!(nVar2 instanceof C0597q) && !(nVar2 instanceof C0547g))) {
                return false;
            }
            return g(new C0597q(nVar.b()), nVar2);
        }
    }

    public static C0582n h(C0621v vVar, Iterator it, C0582n nVar) {
        w wVar;
        if (it != null) {
            while (it.hasNext()) {
                C0582n nVar2 = (C0582n) it.next();
                switch (vVar.f13655a) {
                    case 0:
                        wVar = vVar.f13656b.D();
                        String str = vVar.f13657c;
                        wVar.G(str, nVar2);
                        ((HashMap) wVar.f2686e).put(str, Boolean.TRUE);
                        break;
                    case 1:
                        wVar = vVar.f13656b.D();
                        wVar.G(vVar.f13657c, nVar2);
                        break;
                    default:
                        String str2 = vVar.f13657c;
                        wVar = vVar.f13656b;
                        wVar.G(str2, nVar2);
                        break;
                }
                C0582n B9 = wVar.B((C0532d) nVar);
                if (B9 instanceof C0542f) {
                    C0542f fVar = (C0542f) B9;
                    if ("break".equals(fVar.f13530b)) {
                        return C0582n.f13587f0;
                    }
                    if ("return".equals(fVar.f13530b)) {
                        return fVar;
                    }
                }
            }
        }
        return C0582n.f13587f0;
    }

    public static boolean i(C0582n nVar, C0582n nVar2) {
        if (nVar instanceof C0562j) {
            nVar = new C0597q(nVar.b());
        }
        if (nVar2 instanceof C0562j) {
            nVar2 = new C0597q(nVar2.b());
        }
        if (((!(nVar instanceof C0597q) || !(nVar2 instanceof C0597q)) && (Double.isNaN(nVar.c().doubleValue()) || Double.isNaN(nVar2.c().doubleValue()))) || e(nVar2, nVar)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:262:0x0747, code lost:
        if ("return".equals(r4.f13530b) != false) goto L_0x0749;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.measurement.C0582n a(java.lang.String r13, I4.w r14, java.util.ArrayList r15) {
        /*
            r12 = this;
            java.lang.String r0 = "return"
            java.lang.String r1 = "break"
            r2 = 3
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 1
            int r7 = r12.f13625b
            switch(r7) {
                case 0: goto L_0x0af9;
                case 1: goto L_0x0a83;
                case 2: goto L_0x0818;
                case 3: goto L_0x0781;
                case 4: goto L_0x041e;
                case 5: goto L_0x0419;
                case 6: goto L_0x03e2;
                default: goto L_0x000e;
            }
        L_0x000e:
            com.google.android.gms.internal.measurement.w r0 = com.google.android.gms.internal.measurement.C0626w.ADD
            com.google.android.gms.internal.measurement.w r0 = O2.a.s(r13)
            int r0 = r0.ordinal()
            if (r0 == r2) goto L_0x038a
            r1 = 14
            if (r0 == r1) goto L_0x031b
            r1 = 24
            if (r0 == r1) goto L_0x02f2
            r1 = 33
            if (r0 == r1) goto L_0x02bd
            r1 = 49
            if (r0 == r1) goto L_0x02b4
            r1 = 58
            if (r0 == r1) goto L_0x0236
            r1 = 17
            if (r0 == r1) goto L_0x01f9
            r1 = 18
            if (r0 == r1) goto L_0x0191
            r1 = 35
            if (r0 == r1) goto L_0x00e9
            r1 = 36
            if (r0 == r1) goto L_0x00e9
            switch(r0) {
                case 62: goto L_0x0091;
                case 63: goto L_0x0088;
                case 64: goto L_0x0045;
                default: goto L_0x0041;
            }
        L_0x0041:
            r12.c(r13)
            throw r3
        L_0x0045:
            java.lang.String r13 = "VAR"
            O2.a.p(r13, r6, r15)
            java.util.Iterator r13 = r15.iterator()
        L_0x004e:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto L_0x0084
            java.lang.Object r15 = r13.next()
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r15 = r0.c(r14, r15)
            boolean r0 = r15 instanceof com.google.android.gms.internal.measurement.C0597q
            if (r0 == 0) goto L_0x0070
            com.google.android.gms.internal.measurement.q r15 = (com.google.android.gms.internal.measurement.C0597q) r15
            java.lang.String r15 = r15.f13609a
            com.google.android.gms.internal.measurement.r r0 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            r14.G(r15, r0)
            goto L_0x004e
        L_0x0070:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Class r14 = r15.getClass()
            java.lang.String r14 = r14.getCanonicalName()
            java.lang.String r15 = "Expected string for var name. got "
            java.lang.String r14 = A1.c.j(r15, r14)
            r13.<init>(r14)
            throw r13
        L_0x0084:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x03c0
        L_0x0088:
            java.lang.String r13 = "UNDEFINED"
            O2.a.o(r13, r4, r15)
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x03c0
        L_0x0091:
            java.lang.String r13 = "TYPEOF"
            O2.a.o(r13, r6, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r15 = r14.f2684c
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C0611t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.r
            if (r14 == 0) goto L_0x00ab
            java.lang.String r13 = "undefined"
            goto L_0x00d1
        L_0x00ab:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C0537e
            if (r14 == 0) goto L_0x00b2
            java.lang.String r13 = "boolean"
            goto L_0x00d1
        L_0x00b2:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C0547g
            if (r14 == 0) goto L_0x00b9
            java.lang.String r13 = "number"
            goto L_0x00d1
        L_0x00b9:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C0597q
            if (r14 == 0) goto L_0x00c0
            java.lang.String r13 = "string"
            goto L_0x00d1
        L_0x00c0:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C0577m
            if (r14 == 0) goto L_0x00c7
            java.lang.String r13 = "function"
            goto L_0x00d1
        L_0x00c7:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C0587o
            if (r14 != 0) goto L_0x00d9
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r14 != 0) goto L_0x00d9
            java.lang.String r13 = "object"
        L_0x00d1:
            com.google.android.gms.internal.measurement.q r14 = new com.google.android.gms.internal.measurement.q
            r14.<init>(r13)
        L_0x00d6:
            r13 = r14
            goto L_0x03c0
        L_0x00d9:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.Object[] r15 = new java.lang.Object[r6]
            r15[r4] = r13
            java.lang.String r13 = "Unsupported value type %s in typeof"
            java.lang.String r13 = java.lang.String.format(r13, r15)
            r14.<init>(r13)
            throw r14
        L_0x00e9:
            java.lang.String r13 = "GET_PROPERTY"
            O2.a.o(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C0532d
            if (r15 == 0) goto L_0x0124
            boolean r15 = O2.a.r(r14)
            if (r15 == 0) goto L_0x0124
            com.google.android.gms.internal.measurement.d r13 = (com.google.android.gms.internal.measurement.C0532d) r13
            java.lang.Double r14 = r14.c()
            int r14 = r14.intValue()
            com.google.android.gms.internal.measurement.n r13 = r13.r(r14)
            goto L_0x03c0
        L_0x0124:
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C0562j
            if (r15 == 0) goto L_0x0134
            com.google.android.gms.internal.measurement.j r13 = (com.google.android.gms.internal.measurement.C0562j) r13
            java.lang.String r14 = r14.b()
            com.google.android.gms.internal.measurement.n r13 = r13.g(r14)
            goto L_0x03c0
        L_0x0134:
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C0597q
            if (r15 == 0) goto L_0x018d
            java.lang.String r15 = r14.b()
            java.lang.String r0 = "length"
            boolean r15 = r0.equals(r15)
            if (r15 == 0) goto L_0x0158
            com.google.android.gms.internal.measurement.g r14 = new com.google.android.gms.internal.measurement.g
            com.google.android.gms.internal.measurement.q r13 = (com.google.android.gms.internal.measurement.C0597q) r13
            java.lang.String r13 = r13.f13609a
            int r13 = r13.length()
            double r0 = (double) r13
            java.lang.Double r13 = java.lang.Double.valueOf(r0)
            r14.<init>(r13)
            goto L_0x00d6
        L_0x0158:
            boolean r15 = O2.a.r(r14)
            if (r15 == 0) goto L_0x018d
            java.lang.Double r15 = r14.c()
            double r0 = r15.doubleValue()
            com.google.android.gms.internal.measurement.q r13 = (com.google.android.gms.internal.measurement.C0597q) r13
            java.lang.String r15 = r13.f13609a
            int r15 = r15.length()
            double r2 = (double) r15
            int r15 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r15 >= 0) goto L_0x018d
            com.google.android.gms.internal.measurement.q r15 = new com.google.android.gms.internal.measurement.q
            java.lang.Double r14 = r14.c()
            int r14 = r14.intValue()
            java.lang.String r13 = r13.f13609a
            char r13 = r13.charAt(r14)
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r15.<init>(r13)
        L_0x018a:
            r13 = r15
            goto L_0x03c0
        L_0x018d:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x03c0
        L_0x0191:
            boolean r13 = r15.isEmpty()
            if (r13 == 0) goto L_0x019e
            com.google.android.gms.internal.measurement.k r13 = new com.google.android.gms.internal.measurement.k
            r13.<init>()
            goto L_0x03c0
        L_0x019e:
            int r13 = r15.size()
            int r13 = r13 % r5
            if (r13 != 0) goto L_0x01e9
            com.google.android.gms.internal.measurement.k r13 = new com.google.android.gms.internal.measurement.k
            r13.<init>()
        L_0x01aa:
            int r0 = r15.size()
            int r0 = r0 + -1
            if (r4 >= r0) goto L_0x03c0
            java.lang.Object r0 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            int r1 = r4 + 1
            java.lang.Object r1 = r15.get(r1)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r2 = r14.f2684c
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C0611t) r2
            com.google.android.gms.internal.measurement.n r1 = r2.c(r14, r1)
            boolean r2 = r0 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r2 != 0) goto L_0x01e1
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r2 != 0) goto L_0x01e1
            java.lang.String r0 = r0.b()
            r13.i(r0, r1)
            int r4 = r4 + r5
            goto L_0x01aa
        L_0x01e1:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "Failed to evaluate map entry"
            r13.<init>(r14)
            throw r13
        L_0x01e9:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            int r14 = r15.size()
            java.lang.String r15 = "CREATE_OBJECT requires an even number of arguments, found "
            java.lang.String r14 = kotlin.jvm.internal.j.e(r14, r15)
            r13.<init>(r14)
            throw r13
        L_0x01f9:
            boolean r13 = r15.isEmpty()
            if (r13 == 0) goto L_0x0206
            com.google.android.gms.internal.measurement.d r13 = new com.google.android.gms.internal.measurement.d
            r13.<init>()
            goto L_0x03c0
        L_0x0206:
            com.google.android.gms.internal.measurement.d r13 = new com.google.android.gms.internal.measurement.d
            r13.<init>()
            java.util.Iterator r15 = r15.iterator()
        L_0x020f:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L_0x03c0
            java.lang.Object r0 = r15.next()
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r1 != 0) goto L_0x022e
            int r1 = r4 + 1
            r13.s(r4, r0)
            r4 = r1
            goto L_0x020f
        L_0x022e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "Failed to evaluate array element"
            r13.<init>(r14)
            throw r13
        L_0x0236:
            java.lang.String r13 = "SET_PROPERTY"
            O2.a.o(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            com.google.android.gms.internal.measurement.n r14 = r1.c(r14, r15)
            com.google.android.gms.internal.measurement.r r15 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            if (r13 == r15) goto L_0x0290
            com.google.android.gms.internal.measurement.l r15 = com.google.android.gms.internal.measurement.C0582n.g0
            if (r13 == r15) goto L_0x0290
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C0532d
            if (r15 == 0) goto L_0x027f
            boolean r15 = r0 instanceof com.google.android.gms.internal.measurement.C0547g
            if (r15 == 0) goto L_0x027f
            com.google.android.gms.internal.measurement.d r13 = (com.google.android.gms.internal.measurement.C0532d) r13
            com.google.android.gms.internal.measurement.g r0 = (com.google.android.gms.internal.measurement.C0547g) r0
            java.lang.Double r15 = r0.f13540a
            int r15 = r15.intValue()
            r13.s(r15, r14)
            goto L_0x0283
        L_0x027f:
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C0562j
            if (r15 != 0) goto L_0x0285
        L_0x0283:
            goto L_0x00d6
        L_0x0285:
            com.google.android.gms.internal.measurement.j r13 = (com.google.android.gms.internal.measurement.C0562j) r13
            java.lang.String r15 = r0.b()
            r13.i(r15, r14)
            goto L_0x03c1
        L_0x0290:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = r0.b()
            java.lang.String r13 = r13.b()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Can't set property "
            r0.<init>(r1)
            r0.append(r15)
            java.lang.String r15 = " of "
            r0.append(r15)
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            r14.<init>(r13)
            throw r14
        L_0x02b4:
            java.lang.String r13 = "NULL"
            O2.a.o(r13, r4, r15)
            com.google.android.gms.internal.measurement.l r13 = com.google.android.gms.internal.measurement.C0582n.g0
            goto L_0x03c0
        L_0x02bd:
            java.lang.String r13 = "GET"
            O2.a.o(r13, r6, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r15 = r14.f2684c
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C0611t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C0597q
            if (r15 == 0) goto L_0x02de
            com.google.android.gms.internal.measurement.q r13 = (com.google.android.gms.internal.measurement.C0597q) r13
            java.lang.String r13 = r13.f13609a
            com.google.android.gms.internal.measurement.n r13 = r14.H(r13)
            goto L_0x03c0
        L_0x02de:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.Class r13 = r13.getClass()
            java.lang.String r13 = r13.getCanonicalName()
            java.lang.String r15 = "Expected string for get var. got "
            java.lang.String r13 = A1.c.j(r15, r13)
            r14.<init>(r13)
            throw r14
        L_0x02f2:
            java.lang.String r13 = "EXPRESSION_LIST"
            O2.a.p(r13, r6, r15)
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
        L_0x02f9:
            int r0 = r15.size()
            if (r4 >= r0) goto L_0x03c0
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            boolean r0 = r13 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r0 != 0) goto L_0x0313
            int r4 = r4 + r6
            goto L_0x02f9
        L_0x0313:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "ControlValue cannot be in an expression list"
            r13.<init>(r14)
            throw r13
        L_0x031b:
            java.lang.String r13 = "CONST"
            O2.a.p(r13, r5, r15)
            int r13 = r15.size()
            int r13 = r13 % r5
            if (r13 != 0) goto L_0x037a
        L_0x0327:
            int r13 = r15.size()
            int r13 = r13 + -1
            if (r4 >= r13) goto L_0x0377
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            boolean r0 = r13 instanceof com.google.android.gms.internal.measurement.C0597q
            if (r0 == 0) goto L_0x0363
            com.google.android.gms.internal.measurement.q r13 = (com.google.android.gms.internal.measurement.C0597q) r13
            java.lang.String r13 = r13.f13609a
            int r0 = r4 + 1
            java.lang.Object r0 = r15.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            r14.G(r13, r0)
            java.lang.Object r0 = r14.f2686e
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.put(r13, r1)
            int r4 = r4 + r5
            goto L_0x0327
        L_0x0363:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.Class r13 = r13.getClass()
            java.lang.String r13 = r13.getCanonicalName()
            java.lang.String r15 = "Expected string for const name. got "
            java.lang.String r13 = A1.c.j(r15, r13)
            r14.<init>(r13)
            throw r14
        L_0x0377:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x03c0
        L_0x037a:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            int r14 = r15.size()
            java.lang.String r15 = "CONST requires an even number of arguments, found "
            java.lang.String r14 = kotlin.jvm.internal.j.e(r14, r15)
            r13.<init>(r14)
            throw r13
        L_0x038a:
            java.lang.String r13 = "ASSIGN"
            O2.a.o(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            boolean r0 = r13 instanceof com.google.android.gms.internal.measurement.C0597q
            if (r0 == 0) goto L_0x03ce
            com.google.android.gms.internal.measurement.q r13 = (com.google.android.gms.internal.measurement.C0597q) r13
            java.lang.String r0 = r13.f13609a
            boolean r0 = r14.E(r0)
            java.lang.String r13 = r13.f13609a
            if (r0 == 0) goto L_0x03c2
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r15 = r0.c(r14, r15)
            r14.F(r13, r15)
            goto L_0x018a
        L_0x03c0:
            r14 = r13
        L_0x03c1:
            return r14
        L_0x03c2:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r15 = "Attempting to assign undefined value "
            java.lang.String r13 = A1.c.j(r15, r13)
            r14.<init>(r13)
            throw r14
        L_0x03ce:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.Class r13 = r13.getClass()
            java.lang.String r13 = r13.getCanonicalName()
            java.lang.String r15 = "Expected string for assign var. got "
            java.lang.String r13 = A1.c.j(r15, r13)
            r14.<init>(r13)
            throw r14
        L_0x03e2:
            if (r13 == 0) goto L_0x040d
            boolean r0 = r13.isEmpty()
            if (r0 != 0) goto L_0x040d
            boolean r0 = r14.E(r13)
            if (r0 == 0) goto L_0x040d
            com.google.android.gms.internal.measurement.n r0 = r14.H(r13)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C0552h
            if (r1 == 0) goto L_0x03ff
            com.google.android.gms.internal.measurement.h r0 = (com.google.android.gms.internal.measurement.C0552h) r0
            com.google.android.gms.internal.measurement.n r13 = r0.d(r14, r15)
            return r13
        L_0x03ff:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r15 = "Function "
            java.lang.String r0 = " is not defined"
            java.lang.String r13 = A1.c.k(r15, r13, r0)
            r14.<init>(r13)
            throw r14
        L_0x040d:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r15 = "Command not found: "
            java.lang.String r13 = A1.c.j(r15, r13)
            r14.<init>(r13)
            throw r14
        L_0x0419:
            com.google.android.gms.internal.measurement.n r13 = r12.b(r13, r14, r15)
            return r13
        L_0x041e:
            com.google.android.gms.internal.measurement.w r7 = com.google.android.gms.internal.measurement.C0626w.ADD
            com.google.android.gms.internal.measurement.w r7 = O2.a.s(r13)
            int r7 = r7.ordinal()
            r8 = 65
            r9 = 4
            if (r7 == r8) goto L_0x06f1
            switch(r7) {
                case 26: goto L_0x067a;
                case 27: goto L_0x0630;
                case 28: goto L_0x05b4;
                case 29: goto L_0x0506;
                case 30: goto L_0x04c0;
                case 31: goto L_0x047a;
                case 32: goto L_0x0434;
                default: goto L_0x0430;
            }
        L_0x0430:
            r12.c(r13)
            throw r3
        L_0x0434:
            java.lang.String r13 = "FOR_OF_LET"
            O2.a.o(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            boolean r13 = r13 instanceof com.google.android.gms.internal.measurement.C0597q
            if (r13 == 0) goto L_0x0472
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.String r13 = r13.b()
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r15 = r1.c(r14, r15)
            com.google.android.gms.internal.measurement.v r1 = new com.google.android.gms.internal.measurement.v
            r1.<init>(r14, r13, r6)
            com.google.android.gms.internal.measurement.n r13 = f(r1, r0, r15)
            goto L_0x0780
        L_0x0472:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_OF_LET must be a string"
            r13.<init>(r14)
            throw r13
        L_0x047a:
            java.lang.String r13 = "FOR_OF_CONST"
            O2.a.o(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            boolean r13 = r13 instanceof com.google.android.gms.internal.measurement.C0597q
            if (r13 == 0) goto L_0x04b8
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.String r13 = r13.b()
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r15 = r1.c(r14, r15)
            com.google.android.gms.internal.measurement.v r1 = new com.google.android.gms.internal.measurement.v
            r1.<init>(r14, r13, r4)
            com.google.android.gms.internal.measurement.n r13 = f(r1, r0, r15)
            goto L_0x0780
        L_0x04b8:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_OF_CONST must be a string"
            r13.<init>(r14)
            throw r13
        L_0x04c0:
            java.lang.String r13 = "FOR_OF"
            O2.a.o(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            boolean r13 = r13 instanceof com.google.android.gms.internal.measurement.C0597q
            if (r13 == 0) goto L_0x04fe
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.String r13 = r13.b()
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r15 = r1.c(r14, r15)
            com.google.android.gms.internal.measurement.v r1 = new com.google.android.gms.internal.measurement.v
            r1.<init>(r14, r13, r5)
            com.google.android.gms.internal.measurement.n r13 = f(r1, r0, r15)
            goto L_0x0780
        L_0x04fe:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_OF must be a string"
            r13.<init>(r14)
            throw r13
        L_0x0506:
            java.lang.String r13 = "FOR_LET"
            O2.a.o(r13, r9, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r3 = r14.f2684c
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C0611t) r3
            com.google.android.gms.internal.measurement.n r13 = r3.c(r14, r13)
            boolean r3 = r13 instanceof com.google.android.gms.internal.measurement.C0532d
            if (r3 == 0) goto L_0x05ac
            com.google.android.gms.internal.measurement.d r13 = (com.google.android.gms.internal.measurement.C0532d) r13
            java.lang.Object r3 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C0582n) r3
            java.lang.Object r5 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r5 = (com.google.android.gms.internal.measurement.C0582n) r5
            java.lang.Object r15 = r15.get(r2)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r2 = r14.f2684c
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C0611t) r2
            com.google.android.gms.internal.measurement.n r15 = r2.c(r14, r15)
            I4.w r7 = r14.D()
            r8 = 0
        L_0x053e:
            int r9 = r13.q()
            if (r8 >= r9) goto L_0x0555
            com.google.android.gms.internal.measurement.n r9 = r13.r(r8)
            java.lang.String r9 = r9.b()
            com.google.android.gms.internal.measurement.n r10 = r14.H(r9)
            r7.F(r9, r10)
            int r8 = r8 + r6
            goto L_0x053e
        L_0x0555:
            com.google.android.gms.internal.measurement.n r8 = r2.c(r14, r3)
            java.lang.Boolean r8 = r8.a()
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x05a8
            r8 = r15
            com.google.android.gms.internal.measurement.d r8 = (com.google.android.gms.internal.measurement.C0532d) r8
            com.google.android.gms.internal.measurement.n r8 = r14.B(r8)
            boolean r9 = r8 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r9 == 0) goto L_0x0587
            com.google.android.gms.internal.measurement.f r8 = (com.google.android.gms.internal.measurement.C0542f) r8
            java.lang.String r9 = r8.f13530b
            boolean r9 = r1.equals(r9)
            if (r9 == 0) goto L_0x057c
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x0780
        L_0x057c:
            java.lang.String r9 = r8.f13530b
            boolean r9 = r0.equals(r9)
            if (r9 == 0) goto L_0x0587
            r13 = r8
            goto L_0x0780
        L_0x0587:
            I4.w r8 = r14.D()
            r9 = 0
        L_0x058c:
            int r10 = r13.q()
            if (r9 >= r10) goto L_0x05a3
            com.google.android.gms.internal.measurement.n r10 = r13.r(r9)
            java.lang.String r10 = r10.b()
            com.google.android.gms.internal.measurement.n r11 = r7.H(r10)
            r8.F(r10, r11)
            int r9 = r9 + r6
            goto L_0x058c
        L_0x05a3:
            r8.A(r5)
            r7 = r8
            goto L_0x0555
        L_0x05a8:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x0780
        L_0x05ac:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Initializer variables in FOR_LET must be an ArrayList"
            r13.<init>(r14)
            throw r13
        L_0x05b4:
            java.lang.String r13 = "FOR_IN_LET"
            O2.a.o(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            boolean r13 = r13 instanceof com.google.android.gms.internal.measurement.C0597q
            if (r13 == 0) goto L_0x0628
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.String r13 = r13.b()
            java.lang.Object r2 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C0582n) r2
            java.lang.Object r3 = r14.f2684c
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C0611t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r14, r2)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r3 = r14.f2684c
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C0611t) r3
            com.google.android.gms.internal.measurement.n r15 = r3.c(r14, r15)
            java.util.Iterator r2 = r2.f()
            if (r2 == 0) goto L_0x0624
        L_0x05ed:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0624
            java.lang.Object r3 = r2.next()
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C0582n) r3
            I4.w r4 = r14.D()
            r4.G(r13, r3)
            r3 = r15
            com.google.android.gms.internal.measurement.d r3 = (com.google.android.gms.internal.measurement.C0532d) r3
            com.google.android.gms.internal.measurement.n r3 = r4.B(r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r4 == 0) goto L_0x05ed
            com.google.android.gms.internal.measurement.f r3 = (com.google.android.gms.internal.measurement.C0542f) r3
            java.lang.String r4 = r3.f13530b
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L_0x0619
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x0780
        L_0x0619:
            java.lang.String r4 = r3.f13530b
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x05ed
        L_0x0621:
            r13 = r3
            goto L_0x0780
        L_0x0624:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x0780
        L_0x0628:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_IN_LET must be a string"
            r13.<init>(r14)
            throw r13
        L_0x0630:
            java.lang.String r13 = "FOR_IN_CONST"
            O2.a.o(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            boolean r13 = r13 instanceof com.google.android.gms.internal.measurement.C0597q
            if (r13 == 0) goto L_0x0672
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.String r13 = r13.b()
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r15 = r1.c(r14, r15)
            com.google.android.gms.internal.measurement.v r1 = new com.google.android.gms.internal.measurement.v
            r1.<init>(r14, r13, r4)
            java.util.Iterator r13 = r0.f()
            com.google.android.gms.internal.measurement.n r13 = h(r1, r13, r15)
            goto L_0x0780
        L_0x0672:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_IN_CONST must be a string"
            r13.<init>(r14)
            throw r13
        L_0x067a:
            java.lang.String r13 = "FOR_IN"
            O2.a.o(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            boolean r13 = r13 instanceof com.google.android.gms.internal.measurement.C0597q
            if (r13 == 0) goto L_0x06e9
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.String r13 = r13.b()
            java.lang.Object r2 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C0582n) r2
            java.lang.Object r3 = r14.f2684c
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C0611t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r14, r2)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r3 = r14.f2684c
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C0611t) r3
            com.google.android.gms.internal.measurement.n r15 = r3.c(r14, r15)
            java.util.Iterator r2 = r2.f()
            if (r2 == 0) goto L_0x06e5
        L_0x06b3:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x06e5
            java.lang.Object r3 = r2.next()
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C0582n) r3
            r14.G(r13, r3)
            r3 = r15
            com.google.android.gms.internal.measurement.d r3 = (com.google.android.gms.internal.measurement.C0532d) r3
            com.google.android.gms.internal.measurement.n r3 = r14.B(r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r4 == 0) goto L_0x06b3
            com.google.android.gms.internal.measurement.f r3 = (com.google.android.gms.internal.measurement.C0542f) r3
            java.lang.String r4 = r3.f13530b
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L_0x06db
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x0780
        L_0x06db:
            java.lang.String r4 = r3.f13530b
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x06b3
            goto L_0x0621
        L_0x06e5:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x0780
        L_0x06e9:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_IN must be a string"
            r13.<init>(r14)
            throw r13
        L_0x06f1:
            java.lang.String r13 = "WHILE"
            O2.a.o(r13, r9, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r3 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C0582n) r3
            java.lang.Object r4 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r4 = (com.google.android.gms.internal.measurement.C0582n) r4
            java.lang.Object r15 = r15.get(r2)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r2 = r14.f2684c
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C0611t) r2
            com.google.android.gms.internal.measurement.n r15 = r2.c(r14, r15)
            java.lang.Object r2 = r14.f2684c
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C0611t) r2
            com.google.android.gms.internal.measurement.n r4 = r2.c(r14, r4)
            java.lang.Boolean r4 = r4.a()
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L_0x0729
            goto L_0x074b
        L_0x0729:
            r4 = r15
            com.google.android.gms.internal.measurement.d r4 = (com.google.android.gms.internal.measurement.C0532d) r4
            com.google.android.gms.internal.measurement.n r4 = r14.B(r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r5 == 0) goto L_0x074b
            com.google.android.gms.internal.measurement.f r4 = (com.google.android.gms.internal.measurement.C0542f) r4
            java.lang.String r5 = r4.f13530b
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x0741
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x0780
        L_0x0741:
            java.lang.String r5 = r4.f13530b
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L_0x074b
        L_0x0749:
            r13 = r4
            goto L_0x0780
        L_0x074b:
            com.google.android.gms.internal.measurement.n r4 = r2.c(r14, r13)
            java.lang.Boolean r4 = r4.a()
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x077e
            r4 = r15
            com.google.android.gms.internal.measurement.d r4 = (com.google.android.gms.internal.measurement.C0532d) r4
            com.google.android.gms.internal.measurement.n r4 = r14.B(r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r5 == 0) goto L_0x077a
            com.google.android.gms.internal.measurement.f r4 = (com.google.android.gms.internal.measurement.C0542f) r4
            java.lang.String r5 = r4.f13530b
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x0771
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x0780
        L_0x0771:
            java.lang.String r5 = r4.f13530b
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L_0x077a
            goto L_0x0749
        L_0x077a:
            r14.A(r3)
            goto L_0x074b
        L_0x077e:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
        L_0x0780:
            return r13
        L_0x0781:
            com.google.android.gms.internal.measurement.w r0 = com.google.android.gms.internal.measurement.C0626w.ADD
            com.google.android.gms.internal.measurement.w r0 = O2.a.s(r13)
            int r0 = r0.ordinal()
            if (r0 == r6) goto L_0x07ec
            r1 = 47
            if (r0 == r1) goto L_0x07c5
            r1 = 50
            if (r0 != r1) goto L_0x07c1
            java.lang.String r13 = "OR"
            O2.a.o(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Boolean r0 = r13.a()
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x0817
            java.lang.Object r13 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r15 = r14.f2684c
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C0611t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            goto L_0x0817
        L_0x07c1:
            r12.c(r13)
            throw r3
        L_0x07c5:
            java.lang.String r13 = "NOT"
            O2.a.o(r13, r6, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r15 = r14.f2684c
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C0611t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            com.google.android.gms.internal.measurement.e r14 = new com.google.android.gms.internal.measurement.e
            java.lang.Boolean r13 = r13.a()
            boolean r13 = r13.booleanValue()
            r13 = r13 ^ r6
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            r14.<init>(r13)
            r13 = r14
            goto L_0x0817
        L_0x07ec:
            java.lang.String r13 = "AND"
            O2.a.o(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Boolean r0 = r13.a()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0817
            java.lang.Object r13 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r15 = r14.f2684c
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C0611t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
        L_0x0817:
            return r13
        L_0x0818:
            com.google.android.gms.internal.measurement.w r7 = com.google.android.gms.internal.measurement.C0626w.ADD
            com.google.android.gms.internal.measurement.w r7 = O2.a.s(r13)
            int r7 = r7.ordinal()
            if (r7 == r5) goto L_0x0a21
            r8 = 15
            java.lang.String r9 = "BREAK"
            if (r7 == r8) goto L_0x0a1b
            r8 = 25
            if (r7 == r8) goto L_0x0a16
            r8 = 41
            if (r7 == r8) goto L_0x09c2
            r8 = 54
            if (r7 == r8) goto L_0x09bb
            r8 = 57
            if (r7 == r8) goto L_0x0996
            r8 = 19
            if (r7 == r8) goto L_0x096e
            r8 = 20
            if (r7 == r8) goto L_0x0955
            r8 = 60
            if (r7 == r8) goto L_0x08a0
            r0 = 61
            if (r7 == r0) goto L_0x0867
            switch(r7) {
                case 11: goto L_0x0858;
                case 12: goto L_0x0851;
                case 13: goto L_0x096e;
                default: goto L_0x084d;
            }
        L_0x084d:
            r12.c(r13)
            throw r3
        L_0x0851:
            O2.a.o(r9, r4, r15)
            com.google.android.gms.internal.measurement.f r13 = com.google.android.gms.internal.measurement.C0582n.f13589i0
            goto L_0x0a66
        L_0x0858:
            I4.w r13 = r14.D()
            com.google.android.gms.internal.measurement.d r14 = new com.google.android.gms.internal.measurement.d
            r14.<init>(r15)
            com.google.android.gms.internal.measurement.n r13 = r13.B(r14)
            goto L_0x0a66
        L_0x0867:
            java.lang.String r13 = "TERNARY"
            O2.a.o(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Boolean r13 = r13.a()
            boolean r13 = r13.booleanValue()
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            if (r13 == 0) goto L_0x0894
            java.lang.Object r13 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            goto L_0x0a66
        L_0x0894:
            java.lang.Object r13 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            goto L_0x0a66
        L_0x08a0:
            java.lang.String r13 = "SWITCH"
            O2.a.o(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r2 = r14.f2684c
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C0611t) r2
            com.google.android.gms.internal.measurement.n r13 = r2.c(r14, r13)
            java.lang.Object r2 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C0582n) r2
            java.lang.Object r3 = r14.f2684c
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C0611t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r14, r2)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            com.google.android.gms.internal.measurement.n r15 = r3.c(r14, r15)
            boolean r5 = r2 instanceof com.google.android.gms.internal.measurement.C0532d
            if (r5 == 0) goto L_0x094d
            boolean r5 = r15 instanceof com.google.android.gms.internal.measurement.C0532d
            if (r5 == 0) goto L_0x0945
            com.google.android.gms.internal.measurement.d r2 = (com.google.android.gms.internal.measurement.C0532d) r2
            com.google.android.gms.internal.measurement.d r15 = (com.google.android.gms.internal.measurement.C0532d) r15
            r5 = 0
            r7 = 0
        L_0x08d9:
            int r8 = r2.q()
            if (r5 >= r8) goto L_0x0913
            if (r7 != 0) goto L_0x08f2
            com.google.android.gms.internal.measurement.n r7 = r2.r(r5)
            com.google.android.gms.internal.measurement.n r7 = r3.c(r14, r7)
            boolean r7 = r13.equals(r7)
            if (r7 == 0) goto L_0x08f0
            goto L_0x08f2
        L_0x08f0:
            r7 = 0
            goto L_0x0911
        L_0x08f2:
            com.google.android.gms.internal.measurement.n r7 = r15.r(r5)
            com.google.android.gms.internal.measurement.n r7 = r3.c(r14, r7)
            boolean r8 = r7 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r8 == 0) goto L_0x0910
            r13 = r7
            com.google.android.gms.internal.measurement.f r13 = (com.google.android.gms.internal.measurement.C0542f) r13
            java.lang.String r13 = r13.f13530b
            boolean r13 = r13.equals(r1)
            if (r13 == 0) goto L_0x090d
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x0a66
        L_0x090d:
            r13 = r7
            goto L_0x0a66
        L_0x0910:
            r7 = 1
        L_0x0911:
            int r5 = r5 + r6
            goto L_0x08d9
        L_0x0913:
            int r13 = r2.q()
            int r13 = r13 + r6
            int r1 = r15.q()
            if (r13 != r1) goto L_0x0941
            int r13 = r2.q()
            com.google.android.gms.internal.measurement.n r13 = r15.r(r13)
            com.google.android.gms.internal.measurement.n r13 = r3.c(r14, r13)
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r14 == 0) goto L_0x0941
            r14 = r13
            com.google.android.gms.internal.measurement.f r14 = (com.google.android.gms.internal.measurement.C0542f) r14
            java.lang.String r14 = r14.f13530b
            boolean r15 = r14.equals(r0)
            if (r15 != 0) goto L_0x0a66
            java.lang.String r15 = "continue"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L_0x0a66
        L_0x0941:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x0a66
        L_0x0945:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Malformed SWITCH statement, case statements are not a list"
            r13.<init>(r14)
            throw r13
        L_0x094d:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Malformed SWITCH statement, cases are not a list"
            r13.<init>(r14)
            throw r13
        L_0x0955:
            java.lang.String r13 = "DEFINE_FUNCTION"
            O2.a.p(r13, r5, r15)
            com.google.android.gms.internal.measurement.m r13 = d(r14, r15)
            java.lang.String r15 = r13.f13546a
            if (r15 != 0) goto L_0x0969
            java.lang.String r15 = ""
            r14.F(r15, r13)
            goto L_0x0a66
        L_0x0969:
            r14.F(r15, r13)
            goto L_0x0a66
        L_0x096e:
            boolean r13 = r15.isEmpty()
            if (r13 == 0) goto L_0x0978
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x0a66
        L_0x0978:
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r15 = r14.f2684c
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C0611t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C0532d
            if (r15 == 0) goto L_0x0992
            com.google.android.gms.internal.measurement.d r13 = (com.google.android.gms.internal.measurement.C0532d) r13
            com.google.android.gms.internal.measurement.n r13 = r14.B(r13)
            goto L_0x0a66
        L_0x0992:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            goto L_0x0a66
        L_0x0996:
            boolean r13 = r15.isEmpty()
            if (r13 == 0) goto L_0x09a0
            com.google.android.gms.internal.measurement.f r13 = com.google.android.gms.internal.measurement.C0582n.f13590j0
            goto L_0x0a66
        L_0x09a0:
            java.lang.String r13 = "RETURN"
            O2.a.o(r13, r6, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r15 = r14.f2684c
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C0611t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            com.google.android.gms.internal.measurement.f r14 = new com.google.android.gms.internal.measurement.f
            r14.<init>(r0, r13)
            r13 = r14
            goto L_0x0a66
        L_0x09bb:
            com.google.android.gms.internal.measurement.d r13 = new com.google.android.gms.internal.measurement.d
            r13.<init>(r15)
            goto L_0x0a66
        L_0x09c2:
            java.lang.String r13 = "IF"
            O2.a.p(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            int r2 = r15.size()
            if (r2 <= r5) goto L_0x09f3
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            com.google.android.gms.internal.measurement.n r3 = r1.c(r14, r15)
        L_0x09f3:
            com.google.android.gms.internal.measurement.r r15 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            java.lang.Boolean r13 = r13.a()
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L_0x0a06
            com.google.android.gms.internal.measurement.d r0 = (com.google.android.gms.internal.measurement.C0532d) r0
            com.google.android.gms.internal.measurement.n r13 = r14.B(r0)
            goto L_0x0a10
        L_0x0a06:
            if (r3 == 0) goto L_0x0a0f
            com.google.android.gms.internal.measurement.d r3 = (com.google.android.gms.internal.measurement.C0532d) r3
            com.google.android.gms.internal.measurement.n r13 = r14.B(r3)
            goto L_0x0a10
        L_0x0a0f:
            r13 = r15
        L_0x0a10:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r6 == r14) goto L_0x0a66
            r13 = r15
            goto L_0x0a66
        L_0x0a16:
            com.google.android.gms.internal.measurement.m r13 = d(r14, r15)
            goto L_0x0a66
        L_0x0a1b:
            O2.a.o(r9, r4, r15)
            com.google.android.gms.internal.measurement.f r13 = com.google.android.gms.internal.measurement.C0582n.f13588h0
            goto L_0x0a66
        L_0x0a21:
            java.lang.String r13 = "APPLY"
            O2.a.o(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.String r0 = r0.b()
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            com.google.android.gms.internal.measurement.n r15 = r1.c(r14, r15)
            boolean r1 = r15 instanceof com.google.android.gms.internal.measurement.C0532d
            if (r1 == 0) goto L_0x0a6f
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x0a67
            com.google.android.gms.internal.measurement.d r15 = (com.google.android.gms.internal.measurement.C0532d) r15
            java.util.List r15 = r15.l()
            java.util.ArrayList r15 = (java.util.ArrayList) r15
            com.google.android.gms.internal.measurement.n r13 = r13.j(r0, r14, r15)
        L_0x0a66:
            return r13
        L_0x0a67:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Function name for apply is undefined"
            r13.<init>(r14)
            throw r13
        L_0x0a6f:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Class r14 = r15.getClass()
            java.lang.String r14 = r14.getCanonicalName()
            java.lang.String r15 = "Function arguments for Apply are not a list found "
            java.lang.String r14 = A1.c.j(r15, r14)
            r13.<init>(r14)
            throw r13
        L_0x0a83:
            com.google.android.gms.internal.measurement.w r0 = O2.a.s(r13)
            java.lang.String r0 = r0.name()
            O2.a.o(r0, r5, r15)
            java.lang.Object r0 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r1 = r14.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r14 = r1.c(r14, r15)
            com.google.android.gms.internal.measurement.w r15 = O2.a.s(r13)
            int r15 = r15.ordinal()
            r1 = 23
            if (r15 == r1) goto L_0x0aed
            r1 = 48
            if (r15 == r1) goto L_0x0ae8
            r1 = 42
            if (r15 == r1) goto L_0x0ae3
            r1 = 43
            if (r15 == r1) goto L_0x0ade
            switch(r15) {
                case 37: goto L_0x0ad9;
                case 38: goto L_0x0ad4;
                case 39: goto L_0x0acf;
                case 40: goto L_0x0ac9;
                default: goto L_0x0ac5;
            }
        L_0x0ac5:
            r12.c(r13)
            throw r3
        L_0x0ac9:
            boolean r13 = O2.a.t(r0, r14)
        L_0x0acd:
            r13 = r13 ^ r6
            goto L_0x0af1
        L_0x0acf:
            boolean r13 = O2.a.t(r0, r14)
            goto L_0x0af1
        L_0x0ad4:
            boolean r13 = i(r14, r0)
            goto L_0x0af1
        L_0x0ad9:
            boolean r13 = e(r14, r0)
            goto L_0x0af1
        L_0x0ade:
            boolean r13 = i(r0, r14)
            goto L_0x0af1
        L_0x0ae3:
            boolean r13 = e(r0, r14)
            goto L_0x0af1
        L_0x0ae8:
            boolean r13 = g(r0, r14)
            goto L_0x0acd
        L_0x0aed:
            boolean r13 = g(r0, r14)
        L_0x0af1:
            if (r13 == 0) goto L_0x0af6
            com.google.android.gms.internal.measurement.e r13 = com.google.android.gms.internal.measurement.C0582n.f13591k0
            goto L_0x0af8
        L_0x0af6:
            com.google.android.gms.internal.measurement.e r13 = com.google.android.gms.internal.measurement.C0582n.f13592l0
        L_0x0af8:
            return r13
        L_0x0af9:
            com.google.android.gms.internal.measurement.w r0 = com.google.android.gms.internal.measurement.C0626w.ADD
            com.google.android.gms.internal.measurement.w r0 = O2.a.s(r13)
            int r0 = r0.ordinal()
            r1 = 31
            switch(r0) {
                case 4: goto L_0x0ca6;
                case 5: goto L_0x0c5e;
                case 6: goto L_0x0c32;
                case 7: goto L_0x0bec;
                case 8: goto L_0x0ba3;
                case 9: goto L_0x0b52;
                case 10: goto L_0x0b0c;
                default: goto L_0x0b08;
            }
        L_0x0b08:
            r12.c(r13)
            throw r3
        L_0x0b0c:
            java.lang.String r13 = "BITWISE_XOR"
            O2.a.o(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.c()
            double r0 = r13.doubleValue()
            int r13 = O2.a.u(r0)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            java.lang.Double r14 = r14.c()
            double r14 = r14.doubleValue()
            int r14 = O2.a.u(r14)
            r13 = r13 ^ r14
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
            goto L_0x0cea
        L_0x0b52:
            java.lang.String r13 = "BITWISE_UNSIGNED_RIGHT_SHIFT"
            O2.a.o(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.c()
            double r3 = r13.doubleValue()
            int r13 = O2.a.u(r3)
            long r3 = (long) r13
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r7
            java.lang.Object r13 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r15 = r14.f2684c
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C0611t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            java.lang.Double r13 = r13.c()
            double r13 = r13.doubleValue()
            int r13 = O2.a.u(r13)
            long r13 = (long) r13
            long r13 = r13 & r1
            int r14 = (int) r13
            long r13 = r3 >>> r14
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
            goto L_0x0cea
        L_0x0ba3:
            java.lang.String r13 = "BITWISE_RIGHT_SHIFT"
            O2.a.o(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.c()
            double r3 = r13.doubleValue()
            int r13 = O2.a.u(r3)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            java.lang.Double r14 = r14.c()
            double r14 = r14.doubleValue()
            int r14 = O2.a.u(r14)
            long r14 = (long) r14
            long r14 = r14 & r1
            int r15 = (int) r14
            int r13 = r13 >> r15
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
            goto L_0x0cea
        L_0x0bec:
            java.lang.String r13 = "BITWISE_OR"
            O2.a.o(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.c()
            double r0 = r13.doubleValue()
            int r13 = O2.a.u(r0)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            java.lang.Double r14 = r14.c()
            double r14 = r14.doubleValue()
            int r14 = O2.a.u(r14)
            r13 = r13 | r14
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
            goto L_0x0cea
        L_0x0c32:
            java.lang.String r13 = "BITWISE_NOT"
            O2.a.o(r13, r6, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r15 = r14.f2684c
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C0611t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            java.lang.Double r13 = r13.c()
            double r13 = r13.doubleValue()
            int r13 = O2.a.u(r13)
            int r13 = ~r13
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
            goto L_0x0cea
        L_0x0c5e:
            java.lang.String r13 = "BITWISE_LEFT_SHIFT"
            O2.a.o(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.c()
            double r3 = r13.doubleValue()
            int r13 = O2.a.u(r3)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            java.lang.Double r14 = r14.c()
            double r14 = r14.doubleValue()
            int r14 = O2.a.u(r14)
            long r14 = (long) r14
            long r14 = r14 & r1
            int r15 = (int) r14
            int r13 = r13 << r15
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
            goto L_0x0cea
        L_0x0ca6:
            java.lang.String r13 = "BITWISE_AND"
            O2.a.o(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C0582n) r13
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.c()
            double r0 = r13.doubleValue()
            int r13 = O2.a.u(r0)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C0582n) r15
            java.lang.Object r0 = r14.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            java.lang.Double r14 = r14.c()
            double r14 = r14.doubleValue()
            int r14 = O2.a.u(r14)
            r13 = r13 & r14
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
        L_0x0cea:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0606s.a(java.lang.String, I4.w, java.util.ArrayList):com.google.android.gms.internal.measurement.n");
    }

    public final void c(String str) {
        if (this.f13624a.contains(a.s(str))) {
            throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
        }
        throw new IllegalArgumentException("Command not supported");
    }
}
