package c1;

import K5.e;
import com.google.android.gms.internal.measurement.C0540e2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import y5.C1887c;

/* renamed from: c1.i  reason: case insensitive filesystem */
public final class C0440i {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f9033a;

    public C0440i(int i6) {
        switch (i6) {
            case 1:
                this.f9033a = C0540e2.u(19);
                return;
            default:
                this.f9033a = new LinkedHashMap();
                return;
        }
    }

    public void a(Class cls, C1887c cVar) {
        LinkedHashMap linkedHashMap = this.f9033a;
        e.e(cVar, "provider");
        linkedHashMap.put(cls, cVar);
    }

    public void b(HashMap hashMap) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        Object[] objArr;
        k.f(hashMap, "values");
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            k.f(str, "key");
            LinkedHashMap linkedHashMap = this.f9033a;
            if (value == null) {
                value = null;
            } else {
                d a3 = u.a(value.getClass());
                if (a3.equals(u.a(Boolean.TYPE))) {
                    z9 = true;
                } else {
                    z9 = a3.equals(u.a(Byte.TYPE));
                }
                if (z9) {
                    z10 = true;
                } else {
                    z10 = a3.equals(u.a(Integer.TYPE));
                }
                if (z10) {
                    z11 = true;
                } else {
                    z11 = a3.equals(u.a(Long.TYPE));
                }
                if (z11) {
                    z12 = true;
                } else {
                    z12 = a3.equals(u.a(Float.TYPE));
                }
                if (z12) {
                    z13 = true;
                } else {
                    z13 = a3.equals(u.a(Double.TYPE));
                }
                if (z13) {
                    z14 = true;
                } else {
                    z14 = a3.equals(u.a(String.class));
                }
                if (z14) {
                    z15 = true;
                } else {
                    z15 = a3.equals(u.a(Boolean[].class));
                }
                if (z15) {
                    z16 = true;
                } else {
                    z16 = a3.equals(u.a(Byte[].class));
                }
                if (z16) {
                    z17 = true;
                } else {
                    z17 = a3.equals(u.a(Integer[].class));
                }
                if (z17) {
                    z18 = true;
                } else {
                    z18 = a3.equals(u.a(Long[].class));
                }
                if (z18) {
                    z19 = true;
                } else {
                    z19 = a3.equals(u.a(Float[].class));
                }
                if (z19) {
                    z20 = true;
                } else {
                    z20 = a3.equals(u.a(Double[].class));
                }
                if (z20) {
                    z21 = true;
                } else {
                    z21 = a3.equals(u.a(String[].class));
                }
                if (z21) {
                    continue;
                } else {
                    int i6 = 0;
                    if (a3.equals(u.a(boolean[].class))) {
                        boolean[] zArr = (boolean[]) value;
                        int i9 = C0444m.f9038a;
                        int length = zArr.length;
                        objArr = new Boolean[length];
                        while (i6 < length) {
                            objArr[i6] = Boolean.valueOf(zArr[i6]);
                            i6++;
                        }
                    } else if (a3.equals(u.a(byte[].class))) {
                        byte[] bArr = (byte[]) value;
                        int i10 = C0444m.f9038a;
                        int length2 = bArr.length;
                        objArr = new Byte[length2];
                        while (i6 < length2) {
                            objArr[i6] = Byte.valueOf(bArr[i6]);
                            i6++;
                        }
                    } else if (a3.equals(u.a(int[].class))) {
                        int[] iArr = (int[]) value;
                        int i11 = C0444m.f9038a;
                        int length3 = iArr.length;
                        objArr = new Integer[length3];
                        while (i6 < length3) {
                            objArr[i6] = Integer.valueOf(iArr[i6]);
                            i6++;
                        }
                    } else if (a3.equals(u.a(long[].class))) {
                        long[] jArr = (long[]) value;
                        int i12 = C0444m.f9038a;
                        int length4 = jArr.length;
                        objArr = new Long[length4];
                        while (i6 < length4) {
                            objArr[i6] = Long.valueOf(jArr[i6]);
                            i6++;
                        }
                    } else if (a3.equals(u.a(float[].class))) {
                        float[] fArr = (float[]) value;
                        int i13 = C0444m.f9038a;
                        int length5 = fArr.length;
                        objArr = new Float[length5];
                        while (i6 < length5) {
                            objArr[i6] = Float.valueOf(fArr[i6]);
                            i6++;
                        }
                    } else if (a3.equals(u.a(double[].class))) {
                        double[] dArr = (double[]) value;
                        int i14 = C0444m.f9038a;
                        int length6 = dArr.length;
                        objArr = new Double[length6];
                        while (i6 < length6) {
                            objArr[i6] = Double.valueOf(dArr[i6]);
                            i6++;
                        }
                    } else {
                        throw new IllegalArgumentException("Key " + str + " has invalid type " + a3);
                    }
                    value = objArr;
                }
            }
            linkedHashMap.put(str, value);
        }
    }
}
