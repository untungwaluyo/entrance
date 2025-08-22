package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

public abstract class S1 {
    protected int zza;

    public static void c(Iterable iterable, List list) {
        Charset charset = C0590o2.f13600a;
        iterable.getClass();
        if (!(iterable instanceof E2)) {
            if (iterable instanceof Collection) {
                int size = ((Collection) iterable).size();
                if (list instanceof ArrayList) {
                    ((ArrayList) list).ensureCapacity(list.size() + size);
                } else if (list instanceof G2) {
                    G2 g22 = (G2) list;
                    int i6 = ((G2) list).f13246c + size;
                    int length = g22.f13245b.length;
                    if (i6 > length) {
                        if (length != 0) {
                            while (length < i6) {
                                length = Math.max(((length * 3) / 2) + 1, 10);
                            }
                            g22.f13245b = Arrays.copyOf(g22.f13245b, length);
                        } else {
                            g22.f13245b = new Object[Math.max(i6, 10)];
                        }
                    }
                }
            }
            int size2 = list.size();
            if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
                for (Object next : iterable) {
                    if (next != null) {
                        list.add(next);
                    } else {
                        C0550g2.a(size2, list);
                        throw null;
                    }
                }
                return;
            }
            List list2 = (List) iterable;
            int size3 = list2.size();
            int i9 = 0;
            while (i9 < size3) {
                Object obj = list2.get(i9);
                if (obj != null) {
                    list.add(obj);
                    i9++;
                } else {
                    C0550g2.a(size2, list);
                    throw null;
                }
            }
            return;
        }
        list.addAll((Collection) iterable);
    }

    public final byte[] a() {
        try {
            C0555h2 h2Var = (C0555h2) this;
            int k2 = h2Var.k();
            byte[] bArr = new byte[k2];
            Z1 z12 = new Z1(bArr, k2);
            h2Var.d(z12);
            if (k2 - z12.f13403h == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e9) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e9);
        }
    }

    public abstract int b(I2 i22);
}
