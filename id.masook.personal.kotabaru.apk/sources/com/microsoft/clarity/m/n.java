package com.microsoft.clarity.m;

import com.microsoft.clarity.g.K;
import com.microsoft.clarity.models.display.paints.shaders.ImageShader;
import kotlin.jvm.internal.k;

public class n extends m {

    /* renamed from: d  reason: collision with root package name */
    public final long f15183d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(long j, K k2, s sVar) {
        super(j, k2, sVar);
        k.f(sVar, "parserFactory");
        this.f15183d = j;
    }

    public final boolean b() {
        return true;
    }

    public final boolean c() {
        return false;
    }

    public long d() {
        return this.f15183d;
    }

    public boolean e() {
        return !(this instanceof q);
    }

    public final ImageShader c(d dVar) {
        k.f(dVar, "buffer");
        ImageShader c9 = super.c(dVar);
        return new ImageShader(c9.getTX(), c9.getTY(), c9.getMatrix(), dVar.l() != 0, c9.getImage(), c9.getSampling());
    }
}
