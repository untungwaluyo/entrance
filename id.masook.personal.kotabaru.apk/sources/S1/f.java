package s1;

import B1.g;
import C1.a;
import O3.b;
import android.graphics.PointF;
import io.sentry.internal.debugmeta.c;
import java.util.List;
import u1.C1752b;

public final class f extends k {

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f23147i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i6, List list) {
        super(list);
        this.f23147i = i6;
    }

    public final Object f(a aVar, float f9) {
        int i6;
        int i9;
        Object obj;
        float f10;
        C1752b bVar;
        switch (this.f23147i) {
            case 0:
                return Integer.valueOf(l(aVar, f9));
            case 1:
                Object obj2 = aVar.f515b;
                if (obj2 != null) {
                    Object obj3 = aVar.f516c;
                    if (obj3 == null) {
                        if (aVar.f523k == 784923401) {
                            aVar.f523k = ((Integer) obj2).intValue();
                        }
                        i6 = aVar.f523k;
                    } else {
                        if (aVar.f524l == 784923401) {
                            aVar.f524l = ((Integer) obj3).intValue();
                        }
                        i6 = aVar.f524l;
                    }
                    c cVar = this.f23143e;
                    if (cVar != null) {
                        Integer valueOf = Integer.valueOf(i6);
                        float d9 = d();
                        float f11 = this.f23142d;
                        Integer num = (Integer) cVar.t(aVar.f520g, aVar.f521h.floatValue(), (Integer) obj2, valueOf, f9, d9, f11);
                        if (num != null) {
                            i9 = num.intValue();
                            return Integer.valueOf(i9);
                        }
                    }
                    if (aVar.f523k == 784923401) {
                        aVar.f523k = ((Integer) obj2).intValue();
                    }
                    int i10 = aVar.f523k;
                    PointF pointF = g.f358a;
                    i9 = (int) ((f9 * ((float) (i6 - i10))) + ((float) i10));
                    return Integer.valueOf(i9);
                }
                throw new IllegalStateException("Missing values for keyframe.");
            default:
                c cVar2 = this.f23143e;
                Object obj4 = aVar.f515b;
                if (cVar2 != null) {
                    Float f12 = aVar.f521h;
                    if (f12 == null) {
                        f10 = Float.MAX_VALUE;
                    } else {
                        f10 = f12.floatValue();
                    }
                    C1752b bVar2 = (C1752b) obj4;
                    Object obj5 = aVar.f516c;
                    if (obj5 == null) {
                        bVar = bVar2;
                    } else {
                        bVar = (C1752b) obj5;
                    }
                    return (C1752b) cVar2.t(aVar.f520g, f10, bVar2, bVar, f9, c(), this.f23142d);
                } else if (f9 != 1.0f || (obj = aVar.f516c) == null) {
                    return (C1752b) obj4;
                } else {
                    return (C1752b) obj;
                }
        }
    }

    public int l(a aVar, float f9) {
        Float f10;
        if (aVar.f515b == null || aVar.f516c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        c cVar = this.f23143e;
        Object obj = aVar.f515b;
        if (!(cVar == null || (f10 = aVar.f521h) == null)) {
            float d9 = d();
            float f11 = this.f23142d;
            Integer num = (Integer) cVar.t(aVar.f520g, f10.floatValue(), (Integer) obj, (Integer) aVar.f516c, f9, d9, f11);
            if (num != null) {
                return num.intValue();
            }
        }
        return b.k(g.b(f9, 0.0f, 1.0f), ((Integer) obj).intValue(), ((Integer) aVar.f516c).intValue());
    }
}
