package com.microsoft.clarity.m;

import com.microsoft.clarity.g.K;
import com.microsoft.clarity.models.display.images.AnisoSampling;
import com.microsoft.clarity.models.display.images.Sampling;
import kotlin.jvm.internal.k;

public class o extends n {

    /* renamed from: e  reason: collision with root package name */
    public final long f15184e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o(long j, K k2, s sVar) {
        super(j, k2, sVar);
        k.f(sVar, "parserFactory");
        this.f15184e = j;
    }

    public long d() {
        return this.f15184e;
    }

    public final Sampling d(d dVar) {
        k.f(dVar, "buffer");
        int d9 = dVar.d();
        AnisoSampling anisoSampling = d9 != 0 ? new AnisoSampling(d9) : null;
        return anisoSampling != null ? anisoSampling : dVar.j();
    }
}
