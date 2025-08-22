package com.microsoft.clarity.m;

import com.microsoft.clarity.g.K;
import com.microsoft.clarity.models.display.images.Image;
import com.microsoft.clarity.models.display.images.Sampling;
import com.microsoft.clarity.models.display.paints.shaders.ImageShader;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

public final class r extends l {

    /* renamed from: b  reason: collision with root package name */
    public final long f15187b;

    /* renamed from: c  reason: collision with root package name */
    public final s f15188c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r(long j, K k2, s sVar) {
        super(new t(), k2);
        k.f(sVar, "parserFactory");
        this.f15187b = j;
        this.f15188c = sVar;
    }

    public final boolean b() {
        return false;
    }

    public final boolean c() {
        return true;
    }

    public final ImageShader c(d dVar) {
        b bVar;
        k.f(dVar, "buffer");
        int l5 = dVar.l();
        int l7 = dVar.l();
        ArrayList e9 = dVar.e();
        s sVar = this.f15188c;
        long j = this.f15187b;
        sVar.getClass();
        if (j < 78) {
            bVar = new g();
        } else {
            bVar = new f();
        }
        Object a3 = bVar.a(dVar);
        k.c(a3);
        return new ImageShader(((long) l5) & 4294967295L, ((long) l7) & 4294967295L, e9, false, (Image) a3, (Sampling) null);
    }
}
