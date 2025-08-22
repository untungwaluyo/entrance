package com.microsoft.clarity.m;

import V3.b;
import com.microsoft.clarity.g.K;
import com.microsoft.clarity.models.display.common.SkiaPictureHeader;
import com.microsoft.clarity.models.display.paints.Paint;
import com.microsoft.clarity.models.display.paints.shaders.ImageShader;
import com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final s f15194a;

    /* renamed from: b  reason: collision with root package name */
    public final K f15195b;

    public v(s sVar, K k2) {
        k.f(sVar, "factory");
        this.f15194a = sVar;
        this.f15195b = k2;
    }

    public final C0774a a(d dVar) {
        k.f(dVar, "buffer");
        k.a(dVar.a(8), "skiapict");
        int l5 = dVar.l();
        dVar.i();
        dVar.a();
        Object a3 = new u(new SkiaPictureHeader(((long) l5) & 4294967295L).getPictureVersion(), this.f15195b, this.f15194a).a(dVar);
        k.c(a3);
        C0774a aVar = (C0774a) a3;
        List list = aVar.f15164c;
        k.d(list, "null cannot be cast to non-null type java.util.ArrayList<com.microsoft.clarity.models.display.images.Image>{ kotlin.collections.TypeAliasesKt.ArrayList<com.microsoft.clarity.models.display.images.Image> }");
        ArrayList arrayList = (ArrayList) list;
        for (Paint paint : aVar.f15167f) {
            if (paint.getShader() != null && (paint.getShader() instanceof ImageShader)) {
                arrayList.add(((ImageShader) paint.getShader()).getImage());
                ((ImageShader) paint.getShader()).setImageIndex(Integer.valueOf(b.s(arrayList)));
            } else if (paint.getShader() != null && (paint.getShader() instanceof LocalMatrixShader) && (((LocalMatrixShader) paint.getShader()).getShader() instanceof ImageShader)) {
                arrayList.add(((ImageShader) ((LocalMatrixShader) paint.getShader()).getShader()).getImage());
                ((ImageShader) ((LocalMatrixShader) paint.getShader()).getShader()).setImageIndex(Integer.valueOf(b.s(arrayList)));
            }
        }
        return aVar;
    }
}
