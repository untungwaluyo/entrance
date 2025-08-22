package com.microsoft.clarity.d;

import S.a;
import com.microsoft.clarity.e.b;
import com.microsoft.clarity.f.e;
import com.microsoft.clarity.m.d;
import com.microsoft.clarity.q.l;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.j;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f14704a = {0, 1, 0, 0};

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f14705b = {79, 84, 84, 79};

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f14706c = {116, 116, 99, 102};

    /* renamed from: d  reason: collision with root package name */
    public final List f14707d = Arrays.asList(new String[]{"maxp", "cmap"});

    public static /* synthetic */ int a(Long l5, Long l7) {
        long longValue = l5.longValue() - l7.longValue();
        int i6 = (int) longValue;
        if (longValue == ((long) i6)) {
            return i6;
        }
        throw new ArithmeticException();
    }

    public final ArrayList b(b bVar, int i6, int i9, Set set) {
        ArrayList arrayList = new ArrayList();
        byte[] a3 = bVar.a(4);
        if (Arrays.equals(a3, this.f14706c)) {
            int a7 = bVar.a();
            int a9 = bVar.a();
            if ((a7 | a9) >= 0) {
                float d9 = (((float) bVar.d()) / 65536.0f) + ((float) ((short) ((a7 << 8) + a9)));
                int c9 = (int) bVar.c();
                if (c9 <= 0 || c9 > 1024) {
                    throw new IOException(j.e(c9, "Invalid number of fonts "));
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i10 = 0; i10 < c9; i10++) {
                    arrayList2.add(Long.valueOf(bVar.c()));
                }
                Collections.sort(arrayList2, new a(4));
                if (d9 >= 2.0f) {
                    bVar.c();
                    bVar.c();
                    bVar.c();
                }
                for (int i11 = 0; i11 < c9; i11++) {
                    bVar.a((((Long) arrayList2.get(i11)).longValue() + ((long) i6)) - ((long) bVar.f14713a.f15171b));
                    bVar.a(4);
                    arrayList.add(a(bVar, i6, i9, set));
                }
            } else {
                throw new EOFException();
            }
        } else if (Arrays.equals(a3, this.f14704a) || Arrays.equals(a3, this.f14705b)) {
            arrayList.add(a(bVar, i6, i9, set));
        }
        return arrayList;
    }

    public final ArrayList a(b bVar, int i6, ArrayList arrayList) {
        byte[] bArr;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            Iterator it2 = this.f14707d.iterator();
            while (true) {
                if (it2.hasNext()) {
                    String str = (String) it2.next();
                    long j = ((e) dVar.f14709b.get(str)).f14724b;
                    long j5 = ((e) dVar.f14709b.get(str)).f14725c;
                    Iterator it3 = arrayList2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            bArr = null;
                            break;
                        }
                        a aVar = (a) it3.next();
                        if (aVar.f14701a == j && aVar.f14702b == j5) {
                            bArr = aVar.f14703c;
                            break;
                        }
                    }
                    if (bArr == null) {
                        int i9 = (int) j5;
                        if (j5 == ((long) i9)) {
                            arrayList2.add(new a(j, j5, new byte[i9]));
                        } else {
                            throw new ArithmeticException();
                        }
                    }
                }
            }
        }
        Collections.sort(arrayList2, new a(3));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            a aVar2 = (a) it4.next();
            long j9 = aVar2.f14701a + ((long) i6);
            d dVar2 = bVar.f14713a;
            long j10 = j9 - ((long) dVar2.f15171b);
            int i10 = (int) j10;
            if (j10 == ((long) i10)) {
                dVar2.a(i10, false);
                byte[] bArr2 = aVar2.f14703c;
                bVar.f14713a.a(bArr2, 0, bArr2.length, false);
            } else {
                throw new ArithmeticException();
            }
        }
        return arrayList2;
    }

    public static /* synthetic */ int a(a aVar, a aVar2) {
        long j = aVar.f14701a - aVar2.f14701a;
        int i6 = (int) j;
        if (j == ((long) i6)) {
            return i6;
        }
        throw new ArithmeticException();
    }

    public static d a(b bVar, int i6, int i9, Set set) {
        e eVar;
        d dVar = new d();
        dVar.f14710c = set;
        int d9 = bVar.d();
        bVar.d();
        bVar.d();
        bVar.d();
        for (int i10 = 0; i10 < d9; i10++) {
            String b9 = bVar.b();
            if (b9.equals("cmap")) {
                eVar = new com.microsoft.clarity.f.c();
            } else if (b9.equals("maxp")) {
                eVar = new com.microsoft.clarity.f.d();
            } else {
                eVar = new e();
            }
            eVar.f14723a = b9;
            bVar.c();
            eVar.f14724b = bVar.c();
            long c9 = bVar.c();
            eVar.f14725c = c9;
            if (c9 == 0 && !b9.equals("glyf")) {
                eVar = null;
            }
            if (eVar != null) {
                if ((eVar.f14724b - ((long) i6)) + eVar.f14725c > ((long) i9)) {
                    l.e("Skip table '" + eVar.f14723a + "' which goes past the file size; offset: " + eVar.f14724b + ", size: " + eVar.f14725c + ", font size: " + i9);
                } else {
                    dVar.f14709b.put(eVar.f14723a, eVar);
                }
            }
        }
        return dVar;
    }
}
