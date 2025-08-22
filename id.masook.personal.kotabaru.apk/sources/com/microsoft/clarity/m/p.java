package com.microsoft.clarity.m;

import com.microsoft.clarity.g.K;
import com.microsoft.clarity.models.display.paints.Color4f;
import com.microsoft.clarity.models.display.paints.colorfilters.ModeColorFilter;
import kotlin.jvm.internal.k;

public class p extends o {

    /* renamed from: f  reason: collision with root package name */
    public final long f15185f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p(long j, K k2, s sVar) {
        super(j, k2, sVar);
        k.f(sVar, "parserFactory");
        this.f15185f = j;
    }

    public long d() {
        return this.f15185f;
    }

    public final ModeColorFilter e(d dVar) {
        k.f(dVar, "buffer");
        return new ModeColorFilter((Long) null, new Color4f(dVar.b(), dVar.b(), dVar.b(), dVar.b()), ((long) dVar.l()) & 4294967295L);
    }
}
