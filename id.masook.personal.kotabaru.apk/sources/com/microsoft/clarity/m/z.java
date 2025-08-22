package com.microsoft.clarity.m;

import H7.m;
import I7.o;
import com.microsoft.clarity.models.display.common.Point;
import com.microsoft.clarity.models.display.common.Vertices;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;

public final class z extends y {
    public final Vertices b(d dVar) {
        boolean z9;
        ArrayList arrayList;
        ArrayList<m> arrayList2;
        int i6;
        int i9;
        ArrayList arrayList3;
        d dVar2 = dVar;
        k.f(dVar2, "buffer");
        int l5 = dVar.l();
        int d9 = dVar.d();
        int d10 = dVar.d();
        boolean z10 = true;
        if ((l5 & 256) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if ((l5 & 512) == 0) {
            z10 = false;
        }
        int i10 = l5 & 255;
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        dVar.l();
        for (int i11 = 0; i11 < d9; i11++) {
            arrayList4.add(new Point(dVar.b(), dVar.b()));
        }
        if (dVar.l() != 0) {
            ArrayList arrayList6 = new ArrayList();
            for (int i12 = 0; i12 < d9; i12++) {
                arrayList6.add(new Point(dVar.b(), dVar.b()));
            }
            arrayList = arrayList6;
        } else {
            arrayList = null;
        }
        if (dVar.l() != 0) {
            arrayList2 = new ArrayList<>();
            for (int i13 = 0; i13 < d9; i13++) {
                arrayList2.add(new m(dVar.l()));
            }
        } else {
            arrayList2 = null;
        }
        dVar.l();
        for (int i14 = 0; i14 < d10; i14++) {
            arrayList5.add(new m((dVar.k() << 8) + dVar.k()));
        }
        int i15 = d9 * 8;
        if (z9) {
            i6 = i15;
        } else {
            i6 = 0;
        }
        if (z10) {
            i9 = d9 * 4;
        } else {
            i9 = 0;
        }
        int i16 = d10 * 2;
        dVar2.a((((((((((i15 + i6) + i9) + i16) + 3) >>> 2) << 2) - i15) - i6) - i9) - i16, false);
        long j = ((long) i10) & 4294967295L;
        if (arrayList2 != null) {
            ArrayList arrayList7 = new ArrayList(o.L(arrayList2));
            for (m mVar : arrayList2) {
                arrayList7.add(Long.valueOf(((long) mVar.f2053a) & 4294967295L));
            }
            arrayList3 = arrayList7;
        } else {
            arrayList3 = null;
        }
        ArrayList arrayList8 = new ArrayList(o.L(arrayList5));
        Iterator it = arrayList5.iterator();
        while (it.hasNext()) {
            arrayList8.add(Long.valueOf(((long) ((m) it.next()).f2053a) & 4294967295L));
        }
        return new Vertices(j, false, arrayList4, arrayList, arrayList3, (List<? extends List<Long>>) null, (List<? extends List<Float>>) null, arrayList8);
    }
}
