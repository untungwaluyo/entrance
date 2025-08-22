package com.microsoft.clarity.m;

import com.microsoft.clarity.g.K;
import com.microsoft.clarity.l.a;
import com.microsoft.clarity.models.display.commands.DrawVertices;
import java.util.ArrayList;

public final class k extends h {

    /* renamed from: c  reason: collision with root package name */
    public final K f15179c;

    public k(K k2) {
        this.f15179c = k2;
    }

    public final a a() {
        return this.f15179c;
    }

    public final DrawVertices c(d dVar) {
        kotlin.jvm.internal.k.f(dVar, "buffer");
        int d9 = dVar.d() - 1;
        int d10 = dVar.d() - 1;
        int d11 = dVar.d();
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < d11; i6++) {
            ArrayList arrayList2 = new ArrayList();
            for (int i9 = 0; i9 < 6; i9++) {
                arrayList2.add(Float.valueOf(dVar.b()));
            }
            arrayList.add(arrayList2);
        }
        return new DrawVertices(d10, ((long) dVar.l()) & 4294967295L, Integer.valueOf(d9), arrayList);
    }
}
