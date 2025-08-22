package com.microsoft.clarity.m;

import com.microsoft.clarity.g.K;
import com.microsoft.clarity.l.a;
import com.microsoft.clarity.models.display.images.AnisoSampling;
import com.microsoft.clarity.models.display.images.Sampling;
import kotlin.jvm.internal.k;

public final class j extends i {

    /* renamed from: d  reason: collision with root package name */
    public final K f15178d;

    public j(long j, K k2) {
        super(k2);
        this.f15178d = k2;
    }

    public final a a() {
        return this.f15178d;
    }

    public final Sampling e(d dVar) {
        AnisoSampling anisoSampling;
        k.f(dVar, "buffer");
        int d9 = dVar.d();
        if (d9 != 0) {
            anisoSampling = new AnisoSampling(d9);
        } else {
            anisoSampling = null;
        }
        if (anisoSampling != null) {
            return anisoSampling;
        }
        return dVar.j();
    }
}
