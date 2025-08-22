package com.microsoft.clarity.m;

import com.microsoft.clarity.g.K;
import com.microsoft.clarity.models.display.images.Image;
import com.microsoft.clarity.models.display.images.Sampling;
import com.microsoft.clarity.models.display.paints.shaders.ImageShader;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

public class m extends l {

    /* renamed from: b  reason: collision with root package name */
    public final long f15181b;

    /* renamed from: c  reason: collision with root package name */
    public final s f15182c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(long j, K k2, s sVar) {
        super(new t(), k2);
        k.f(sVar, "parserFactory");
        this.f15181b = j;
        this.f15182c = sVar;
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return true;
    }

    public long d() {
        return this.f15181b;
    }

    public boolean e() {
        return true;
    }

    public ImageShader c(d dVar) {
        b bVar;
        k.f(dVar, "buffer");
        int l5 = dVar.l();
        int l7 = dVar.l();
        Sampling d9 = d(dVar);
        ArrayList e9 = e() ? dVar.e() : null;
        s sVar = this.f15182c;
        long d10 = d();
        sVar.getClass();
        if (d10 < 78) {
            bVar = new g();
        } else {
            bVar = new f();
        }
        Object a3 = bVar.a(dVar);
        k.c(a3);
        return new ImageShader(((long) l5) & 4294967295L, ((long) l7) & 4294967295L, e9, false, (Image) a3, d9);
    }
}
