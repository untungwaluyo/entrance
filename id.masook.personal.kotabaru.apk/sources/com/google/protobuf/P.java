package com.google.protobuf;

import androidx.datastore.preferences.protobuf.Z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public final class P {

    /* renamed from: c  reason: collision with root package name */
    public static final P f14431c = new P(0);

    /* renamed from: a  reason: collision with root package name */
    public final C0657b1 f14432a = new C0657b1(16);

    /* renamed from: b  reason: collision with root package name */
    public boolean f14433b;

    public P() {
    }

    public static int c(J1 j12, int i6, Object obj) {
        int t02 = C0706w.t0(i6);
        if (j12 == J1.GROUP) {
            t02 *= 2;
        }
        return d(j12, obj) + t02;
    }

    public static int d(J1 j12, Object obj) {
        switch (j12.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                Logger logger = C0706w.f14577d;
                return 8;
            case 1:
                ((Float) obj).getClass();
                Logger logger2 = C0706w.f14577d;
                return 4;
            case 2:
                return C0706w.x0(((Long) obj).longValue());
            case 3:
                return C0706w.x0(((Long) obj).longValue());
            case 4:
                return C0706w.l0(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                Logger logger3 = C0706w.f14577d;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                Logger logger4 = C0706w.f14577d;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                Logger logger5 = C0706w.f14577d;
                return 1;
            case 8:
                if (obj instanceof C0691o) {
                    return C0706w.d0((C0691o) obj);
                }
                return C0706w.s0((String) obj);
            case 9:
                Logger logger6 = C0706w.f14577d;
                return ((G0) obj).getSerializedSize();
            case 10:
                Logger logger7 = C0706w.f14577d;
                int serializedSize = ((G0) obj).getSerializedSize();
                return C0706w.v0(serializedSize) + serializedSize;
            case 11:
                if (obj instanceof C0691o) {
                    return C0706w.d0((C0691o) obj);
                }
                Logger logger8 = C0706w.f14577d;
                int length = ((byte[]) obj).length;
                return C0706w.v0(length) + length;
            case 12:
                return C0706w.v0(((Integer) obj).intValue());
            case 13:
                if (obj instanceof C0674h0) {
                    return C0706w.l0(((C0674h0) obj).getNumber());
                }
                return C0706w.l0(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = C0706w.f14577d;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = C0706w.f14577d;
                return 8;
            case 16:
                int intValue = ((Integer) obj).intValue();
                return C0706w.v0((intValue >> 31) ^ (intValue << 1));
            case 17:
                long longValue = ((Long) obj).longValue();
                return C0706w.x0((longValue >> 63) ^ (longValue << 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int e(Y y8, Object obj) {
        J1 j12 = y8.f14457b;
        boolean z9 = y8.f14458c;
        int i6 = y8.f14456a;
        if (!z9) {
            return c(j12, i6, obj);
        }
        List<Object> list = (List) obj;
        int i9 = 0;
        if (!y8.f14459d) {
            for (Object c9 : list) {
                i9 += c(j12, i6, c9);
            }
            return i9;
        } else if (list.isEmpty()) {
            return 0;
        } else {
            for (Object d9 : list) {
                i9 += d(j12, d9);
            }
            return C0706w.v0(i9) + C0706w.t0(i6) + i9;
        }
    }

    public static int g(Map.Entry entry) {
        Y y8 = (Y) entry.getKey();
        Object value = entry.getValue();
        if (y8.f14457b.f14388a != K1.MESSAGE || y8.f14458c || y8.f14459d) {
            return e(y8, value);
        }
        int u02 = C0706w.u0(2, ((Y) entry.getKey()).f14456a) + (C0706w.t0(1) * 2);
        int t02 = C0706w.t0(3);
        int serializedSize = ((G0) value).getSerializedSize();
        return C0706w.v0(serializedSize) + serializedSize + t02 + u02;
    }

    public static boolean k(Map.Entry entry) {
        Y y8 = (Y) entry.getKey();
        if (y8.f14457b.f14388a != K1.MESSAGE) {
            return true;
        }
        if (y8.f14458c) {
            for (Object next : (List) entry.getValue()) {
                if (!(next instanceof H0)) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                } else if (!((H0) next).isInitialized()) {
                    return false;
                }
            }
            return true;
        }
        Object value = entry.getValue();
        if (value instanceof H0) {
            return ((H0) value).isInitialized();
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0027, code lost:
        if ((r6 instanceof byte[]) == false) goto L_0x0012;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003b, code lost:
        if (r2 == false) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003d, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0065, code lost:
        throw new java.lang.IllegalArgumentException(java.lang.String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new java.lang.Object[]{java.lang.Integer.valueOf(r5.f14456a), r5.f14457b.f14388a, r6.getClass().getName()}));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0012, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001d, code lost:
        if ((r6 instanceof com.google.protobuf.C0674h0) == false) goto L_0x0012;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001f, code lost:
        r2 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void q(com.google.protobuf.Y r5, java.lang.Object r6) {
        /*
            r0 = 0
            r1 = 1
            com.google.protobuf.J1 r2 = r5.f14457b
            java.nio.charset.Charset r3 = com.google.protobuf.C0690n0.f14517a
            r6.getClass()
            com.google.protobuf.K1 r2 = r2.f14388a
            int r2 = r2.ordinal()
            switch(r2) {
                case 0: goto L_0x0039;
                case 1: goto L_0x0036;
                case 2: goto L_0x0033;
                case 3: goto L_0x0030;
                case 4: goto L_0x002d;
                case 5: goto L_0x002a;
                case 6: goto L_0x0021;
                case 7: goto L_0x0017;
                case 8: goto L_0x0014;
                default: goto L_0x0012;
            }
        L_0x0012:
            r2 = 0
            goto L_0x003b
        L_0x0014:
            boolean r2 = r6 instanceof com.google.protobuf.G0
            goto L_0x003b
        L_0x0017:
            boolean r2 = r6 instanceof java.lang.Integer
            if (r2 != 0) goto L_0x001f
            boolean r2 = r6 instanceof com.google.protobuf.C0674h0
            if (r2 == 0) goto L_0x0012
        L_0x001f:
            r2 = 1
            goto L_0x003b
        L_0x0021:
            boolean r2 = r6 instanceof com.google.protobuf.C0691o
            if (r2 != 0) goto L_0x001f
            boolean r2 = r6 instanceof byte[]
            if (r2 == 0) goto L_0x0012
            goto L_0x001f
        L_0x002a:
            boolean r2 = r6 instanceof java.lang.String
            goto L_0x003b
        L_0x002d:
            boolean r2 = r6 instanceof java.lang.Boolean
            goto L_0x003b
        L_0x0030:
            boolean r2 = r6 instanceof java.lang.Double
            goto L_0x003b
        L_0x0033:
            boolean r2 = r6 instanceof java.lang.Float
            goto L_0x003b
        L_0x0036:
            boolean r2 = r6 instanceof java.lang.Long
            goto L_0x003b
        L_0x0039:
            boolean r2 = r6 instanceof java.lang.Integer
        L_0x003b:
            if (r2 == 0) goto L_0x003e
            return
        L_0x003e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            int r3 = r5.f14456a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.google.protobuf.J1 r5 = r5.f14457b
            com.google.protobuf.K1 r5 = r5.f14388a
            java.lang.Class r6 = r6.getClass()
            java.lang.String r6 = r6.getName()
            r4 = 3
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r0] = r3
            r4[r1] = r5
            r5 = 2
            r4[r5] = r6
            java.lang.String r5 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r5 = java.lang.String.format(r5, r4)
            r2.<init>(r5)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.P.q(com.google.protobuf.Y, java.lang.Object):void");
    }

    public static void r(C0706w wVar, J1 j12, int i6, Object obj) {
        if (j12 == J1.GROUP) {
            wVar.Q0(i6, 3);
            ((G0) obj).writeTo(wVar);
            wVar.Q0(i6, 4);
            return;
        }
        wVar.Q0(i6, j12.f14389b);
        switch (j12.ordinal()) {
            case 0:
                wVar.H0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                wVar.F0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                wVar.U0(((Long) obj).longValue());
                return;
            case 3:
                wVar.U0(((Long) obj).longValue());
                return;
            case 4:
                wVar.J0(((Integer) obj).intValue());
                return;
            case 5:
                wVar.H0(((Long) obj).longValue());
                return;
            case 6:
                wVar.F0(((Integer) obj).intValue());
                return;
            case 7:
                wVar.z0(((Boolean) obj).booleanValue() ? (byte) 1 : 0);
                return;
            case 8:
                if (obj instanceof C0691o) {
                    wVar.D0((C0691o) obj);
                    return;
                } else {
                    wVar.P0((String) obj);
                    return;
                }
            case 9:
                ((G0) obj).writeTo(wVar);
                return;
            case 10:
                wVar.L0((G0) obj);
                return;
            case 11:
                if (obj instanceof C0691o) {
                    wVar.D0((C0691o) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                wVar.B0(bArr, bArr.length);
                return;
            case 12:
                wVar.S0(((Integer) obj).intValue());
                return;
            case 13:
                if (obj instanceof C0674h0) {
                    wVar.J0(((C0674h0) obj).getNumber());
                    return;
                } else {
                    wVar.J0(((Integer) obj).intValue());
                    return;
                }
            case 14:
                wVar.F0(((Integer) obj).intValue());
                return;
            case 15:
                wVar.H0(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                wVar.S0((intValue >> 31) ^ (intValue << 1));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                wVar.U0((longValue >> 63) ^ (longValue << 1));
                return;
            default:
                return;
        }
    }

    public final void a(Y y8, Object obj) {
        List list;
        if (y8.f14458c) {
            q(y8, obj);
            C0657b1 b1Var = this.f14432a;
            Object obj2 = b1Var.get(y8);
            if (obj2 == null) {
                list = new ArrayList();
                b1Var.put(y8, list);
            } else {
                list = (List) obj2;
            }
            list.add(obj);
            return;
        }
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    /* renamed from: b */
    public final P clone() {
        C0657b1 b1Var;
        P p5 = new P();
        int i6 = 0;
        while (true) {
            b1Var = this.f14432a;
            if (i6 >= b1Var.f14483b.size()) {
                break;
            }
            Map.Entry c9 = b1Var.c(i6);
            p5.p((Y) c9.getKey(), c9.getValue());
            i6++;
        }
        for (Map.Entry entry : b1Var.d()) {
            p5.p((Y) entry.getKey(), entry.getValue());
        }
        return p5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        return this.f14432a.equals(((P) obj).f14432a);
    }

    public final int f() {
        C0657b1 b1Var;
        int i6 = 0;
        int i9 = 0;
        while (true) {
            b1Var = this.f14432a;
            if (i6 >= b1Var.f14483b.size()) {
                break;
            }
            i9 += g(b1Var.c(i6));
            i6++;
        }
        for (Map.Entry g5 : b1Var.d()) {
            i9 += g(g5);
        }
        return i9;
    }

    public final int h() {
        C0657b1 b1Var;
        int i6 = 0;
        int i9 = 0;
        while (true) {
            b1Var = this.f14432a;
            if (i6 >= b1Var.f14483b.size()) {
                break;
            }
            Map.Entry c9 = b1Var.c(i6);
            i9 += e((Y) c9.getKey(), c9.getValue());
            i6++;
        }
        for (Map.Entry entry : b1Var.d()) {
            i9 += e((Y) entry.getKey(), entry.getValue());
        }
        return i9;
    }

    public final int hashCode() {
        return this.f14432a.hashCode();
    }

    public final boolean i() {
        return this.f14432a.isEmpty();
    }

    public final boolean j() {
        int i6 = 0;
        while (true) {
            C0657b1 b1Var = this.f14432a;
            if (i6 >= b1Var.f14483b.size()) {
                for (Map.Entry k2 : b1Var.d()) {
                    if (!k(k2)) {
                        return false;
                    }
                }
                return true;
            } else if (!k(b1Var.c(i6))) {
                return false;
            } else {
                i6++;
            }
        }
    }

    public final Iterator l() {
        return ((Z) this.f14432a.entrySet()).iterator();
    }

    public final void m() {
        C0657b1 b1Var;
        Map map;
        Map map2;
        if (!this.f14433b) {
            int i6 = 0;
            while (true) {
                b1Var = this.f14432a;
                if (i6 >= b1Var.f14483b.size()) {
                    break;
                }
                Map.Entry c9 = b1Var.c(i6);
                if (c9.getValue() instanceof C0656b0) {
                    ((C0656b0) c9.getValue()).makeImmutable();
                }
                i6++;
            }
            if (!b1Var.f14485d) {
                for (int i9 = 0; i9 < b1Var.f14483b.size(); i9++) {
                    Map.Entry c10 = b1Var.c(i9);
                    if (((Y) c10.getKey()).f14458c) {
                        c10.setValue(Collections.unmodifiableList((List) c10.getValue()));
                    }
                }
                for (Map.Entry entry : b1Var.d()) {
                    if (((Y) entry.getKey()).f14458c) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            if (!b1Var.f14485d) {
                if (b1Var.f14484c.isEmpty()) {
                    map = Collections.emptyMap();
                } else {
                    map = Collections.unmodifiableMap(b1Var.f14484c);
                }
                b1Var.f14484c = map;
                if (b1Var.f14487f.isEmpty()) {
                    map2 = Collections.emptyMap();
                } else {
                    map2 = Collections.unmodifiableMap(b1Var.f14487f);
                }
                b1Var.f14487f = map2;
                b1Var.f14485d = true;
            }
            this.f14433b = true;
        }
    }

    public final void n(P p5) {
        C0657b1 b1Var;
        int i6 = 0;
        while (true) {
            int size = p5.f14432a.f14483b.size();
            b1Var = p5.f14432a;
            if (i6 >= size) {
                break;
            }
            o(b1Var.c(i6));
            i6++;
        }
        for (Map.Entry o5 : b1Var.d()) {
            o(o5);
        }
    }

    public final void o(Map.Entry entry) {
        Y y8 = (Y) entry.getKey();
        Object value = entry.getValue();
        boolean z9 = y8.f14458c;
        C0657b1 b1Var = this.f14432a;
        if (z9) {
            Object obj = b1Var.get(y8);
            if (obj == null) {
                obj = new ArrayList();
            }
            for (Object next : (List) value) {
                List list = (List) obj;
                if (next instanceof byte[]) {
                    byte[] bArr = (byte[]) next;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    next = bArr2;
                }
                list.add(next);
            }
            b1Var.put(y8, obj);
        } else if (y8.f14457b.f14388a == K1.MESSAGE) {
            Object obj2 = b1Var.get(y8);
            if (obj2 == null) {
                if (value instanceof byte[]) {
                    byte[] bArr3 = (byte[]) value;
                    byte[] bArr4 = new byte[bArr3.length];
                    System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                    value = bArr4;
                }
                b1Var.put(y8, value);
                return;
            }
            b1Var.put(y8, ((V) ((G0) obj2).toBuilder()).mergeFrom((C0656b0) ((G0) value)).build());
        } else {
            if (value instanceof byte[]) {
                byte[] bArr5 = (byte[]) value;
                byte[] bArr6 = new byte[bArr5.length];
                System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
                value = bArr6;
            }
            b1Var.put(y8, value);
        }
    }

    public final void p(Y y8, Object obj) {
        if (!y8.f14458c) {
            q(y8, obj);
        } else if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                q(y8, it.next());
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        this.f14432a.put(y8, obj);
    }

    public P(int i6) {
        m();
        m();
    }
}
