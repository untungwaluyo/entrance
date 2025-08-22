package com.microsoft.clarity.m;

import com.microsoft.clarity.g.K;
import com.microsoft.clarity.l.a;
import com.microsoft.clarity.models.display.commands.DrawVertices;
import java.util.List;
import kotlin.jvm.internal.k;

public class i extends h {

    /* renamed from: c  reason: collision with root package name */
    public final K f15177c;

    public i(K k2) {
        this.f15177c = k2;
    }

    public a a() {
        return this.f15177c;
    }

    public final DrawVertices c(d dVar) {
        k.f(dVar, "buffer");
        dVar.d();
        return new DrawVertices(dVar.d() - 1, ((long) dVar.l()) & 4294967295L, Integer.valueOf(dVar.d() - 1), (List<? extends List<Float>>) null);
    }
}
