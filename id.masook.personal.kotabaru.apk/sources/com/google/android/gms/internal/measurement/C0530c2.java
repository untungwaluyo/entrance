package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.c2  reason: case insensitive filesystem */
public final class C0530c2 {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f13499c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final K2 f13500a = new K2();

    /* renamed from: b  reason: collision with root package name */
    public boolean f13501b;

    static {
        new C0530c2(0);
    }

    public C0530c2() {
    }

    public static void b(Z1 z12, U2 u22, int i6, Object obj) {
        if (u22 != U2.GROUP) {
            z12.P(i6, u22.f13356b);
            V2 v22 = V2.f13363a;
            switch (u22.ordinal()) {
                case 0:
                    z12.b0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                    return;
                case 1:
                    z12.Z(Float.floatToRawIntBits(((Float) obj).floatValue()));
                    return;
                case 2:
                    z12.a0(((Long) obj).longValue());
                    return;
                case 3:
                    z12.a0(((Long) obj).longValue());
                    return;
                case 4:
                    z12.X(((Integer) obj).intValue());
                    return;
                case 5:
                    z12.b0(((Long) obj).longValue());
                    return;
                case 6:
                    z12.Z(((Integer) obj).intValue());
                    return;
                case 7:
                    z12.W(((Boolean) obj).booleanValue() ? (byte) 1 : 0);
                    return;
                case 8:
                    if (obj instanceof Y1) {
                        z12.V((Y1) obj);
                        return;
                    } else {
                        z12.d0((String) obj);
                        return;
                    }
                case 9:
                    ((C0555h2) ((S1) obj)).d(z12);
                    return;
                case 10:
                    z12.getClass();
                    C0555h2 h2Var = (C0555h2) ((S1) obj);
                    z12.Y(h2Var.k());
                    h2Var.d(z12);
                    return;
                case 11:
                    if (obj instanceof Y1) {
                        z12.V((Y1) obj);
                        return;
                    }
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    z12.Y(length);
                    z12.c0(bArr, length);
                    return;
                case 12:
                    z12.Y(((Integer) obj).intValue());
                    return;
                case 13:
                    if (obj instanceof C0565j2) {
                        z12.X(((C0565j2) obj).a());
                        return;
                    } else {
                        z12.X(((Integer) obj).intValue());
                        return;
                    }
                case 14:
                    z12.Z(((Integer) obj).intValue());
                    return;
                case 15:
                    z12.b0(((Long) obj).longValue());
                    return;
                case 16:
                    int intValue = ((Integer) obj).intValue();
                    z12.Y((intValue >> 31) ^ (intValue + intValue));
                    return;
                case 17:
                    long longValue = ((Long) obj).longValue();
                    z12.a0((longValue >> 63) ^ (longValue + longValue));
                    return;
                default:
                    return;
            }
        } else {
            Charset charset = C0590o2.f13600a;
            z12.P(i6, 3);
            ((C0555h2) ((S1) obj)).d(z12);
            z12.P(i6, 4);
        }
    }

    public final void a() {
        Map map;
        Map map2;
        if (!this.f13501b) {
            K2 k2 = this.f13500a;
            int i6 = k2.f13269b;
            for (int i9 = 0; i9 < i6; i9++) {
                Object obj = k2.a(i9).f13277b;
                if (obj instanceof C0555h2) {
                    ((C0555h2) obj).g();
                }
            }
            for (Map.Entry value : k2.b()) {
                Object value2 = value.getValue();
                if (value2 instanceof C0555h2) {
                    ((C0555h2) value2).g();
                }
            }
            if (!k2.f13271d) {
                if (k2.f13269b <= 0) {
                    Iterator it = k2.b().iterator();
                    if (it.hasNext()) {
                        ((Map.Entry) it.next()).getKey().getClass();
                        throw new ClassCastException();
                    }
                } else {
                    k2.a(0).f13276a.getClass();
                    throw new ClassCastException();
                }
            }
            if (!k2.f13271d) {
                if (k2.f13270c.isEmpty()) {
                    map = Collections.emptyMap();
                } else {
                    map = Collections.unmodifiableMap(k2.f13270c);
                }
                k2.f13270c = map;
                if (k2.f13273f.isEmpty()) {
                    map2 = Collections.emptyMap();
                } else {
                    map2 = Collections.unmodifiableMap(k2.f13273f);
                }
                k2.f13273f = map2;
                k2.f13271d = true;
            }
            this.f13501b = true;
        }
    }

    public final Object clone() {
        C0530c2 c2Var = new C0530c2();
        K2 k2 = this.f13500a;
        if (k2.f13269b <= 0) {
            Iterator it = k2.b().iterator();
            if (!it.hasNext()) {
                return c2Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() == null) {
                entry.getValue();
                throw null;
            }
            throw new ClassCastException();
        }
        L2 a3 = k2.a(0);
        if (a3.f13276a == null) {
            Object obj = a3.f13277b;
            throw null;
        }
        throw new ClassCastException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0530c2)) {
            return false;
        }
        return this.f13500a.equals(((C0530c2) obj).f13500a);
    }

    public final int hashCode() {
        return this.f13500a.hashCode();
    }

    public C0530c2(int i6) {
        a();
        a();
    }
}
