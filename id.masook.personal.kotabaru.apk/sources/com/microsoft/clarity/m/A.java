package com.microsoft.clarity.m;

import H7.m;
import I7.o;
import V3.b;
import com.microsoft.clarity.models.display.common.Point;
import com.microsoft.clarity.models.display.common.Vertices;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.k;

public final class A extends y {
    public final Vertices b(d dVar) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i6;
        ArrayList<m> arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList<ArrayList> arrayList6;
        ArrayList arrayList7;
        int i9;
        int i10;
        int i11;
        int i12;
        ArrayList arrayList8;
        ArrayList arrayList9;
        d dVar2 = dVar;
        k.f(dVar2, "buffer");
        dVar.l();
        int l5 = dVar.l();
        int d9 = dVar.d();
        int d10 = dVar.d();
        if ((l5 & 256) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if ((l5 & 512) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i13 = l5 & 255;
        if ((l5 & 1024) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if ((l5 & 2048) == 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        for (int i14 = 0; i14 < d9; i14++) {
            arrayList10.add(new Point(dVar.b(), dVar.b()));
        }
        if (z9) {
            arrayList = new ArrayList();
            for (int i15 = 0; i15 < d9; i15++) {
                arrayList.add(new Point(dVar.b(), dVar.b()));
            }
        } else {
            arrayList = null;
        }
        if (z10) {
            arrayList2 = new ArrayList();
            for (int i16 = 0; i16 < d9; i16++) {
                arrayList2.add(new m(dVar.l()));
            }
        } else {
            arrayList2 = null;
        }
        if (z11) {
            arrayList6 = new ArrayList<>();
            ArrayList arrayList12 = new ArrayList();
            int i17 = 0;
            while (i17 < d9) {
                ArrayList arrayList13 = arrayList;
                ArrayList arrayList14 = arrayList10;
                ArrayList arrayList15 = arrayList2;
                int i18 = i13;
                arrayList6.add(b.b(new m(dVar.l()), new m(dVar.l()), new m(dVar.l()), new m(dVar.l())));
                i17++;
                arrayList = arrayList13;
                arrayList10 = arrayList14;
                arrayList2 = arrayList15;
                i13 = i18;
            }
            arrayList3 = arrayList2;
            arrayList5 = arrayList;
            arrayList4 = arrayList10;
            i6 = i13;
            for (int i19 = 0; i19 < d9; i19++) {
                arrayList12.add(b.b(Float.valueOf(dVar.b()), Float.valueOf(dVar.b()), Float.valueOf(dVar.b()), Float.valueOf(dVar.b())));
            }
            arrayList7 = arrayList12;
        } else {
            arrayList3 = arrayList2;
            arrayList5 = arrayList;
            arrayList4 = arrayList10;
            i6 = i13;
            arrayList7 = null;
            arrayList6 = null;
        }
        for (int i20 = 0; i20 < d10; i20++) {
            arrayList11.add(new m((dVar.k() << 8) + dVar.k()));
        }
        int i21 = d9 * 8;
        if (z9) {
            i9 = i21;
        } else {
            i9 = 0;
        }
        if (z10) {
            i10 = d9 * 4;
        } else {
            i10 = 0;
        }
        if (z11) {
            i11 = d9 * 16;
        } else {
            i11 = 0;
        }
        if (z11) {
            i12 = d9 * 16;
        } else {
            i12 = 0;
        }
        int i22 = d10 * 2;
        dVar2.a((((((((((((((i21 + i9) + i10) + i11) + i12) + i22) + 3) >>> 2) << 2) - i21) - i9) - i10) - i11) - i12) - i22, false);
        long j = ((long) i6) & 4294967295L;
        if (arrayList3 != null) {
            arrayList8 = new ArrayList(o.L(arrayList3));
            for (m mVar : arrayList3) {
                arrayList8.add(Long.valueOf(((long) mVar.f2053a) & 4294967295L));
            }
        } else {
            arrayList8 = null;
        }
        if (arrayList6 != null) {
            ArrayList arrayList16 = new ArrayList(o.L(arrayList6));
            for (ArrayList<m> arrayList17 : arrayList6) {
                ArrayList arrayList18 = new ArrayList(o.L(arrayList17));
                for (m mVar2 : arrayList17) {
                    arrayList18.add(Long.valueOf(((long) mVar2.f2053a) & 4294967295L));
                }
                arrayList16.add(arrayList18);
            }
            arrayList9 = arrayList16;
        } else {
            arrayList9 = null;
        }
        ArrayList arrayList19 = new ArrayList(o.L(arrayList11));
        Iterator it = arrayList11.iterator();
        while (it.hasNext()) {
            arrayList19.add(Long.valueOf(((long) ((m) it.next()).f2053a) & 4294967295L));
        }
        return new Vertices(j, z12, arrayList4, arrayList5, arrayList8, arrayList9, arrayList7, arrayList19);
    }
}
