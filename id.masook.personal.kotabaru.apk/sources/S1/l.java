package s1;

import B1.m;
import C1.a;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import p1.h;

public final class l extends a {

    /* renamed from: q  reason: collision with root package name */
    public Path f23158q;

    /* renamed from: r  reason: collision with root package name */
    public final a f23159r;

    public l(h hVar, a aVar) {
        super(hVar, (PointF) aVar.f515b, (PointF) aVar.f516c, aVar.f517d, aVar.f518e, aVar.f519f, aVar.f520g, aVar.f521h);
        this.f23159r = aVar;
        d();
    }

    public final void d() {
        boolean z9;
        Object obj;
        Object obj2 = this.f516c;
        Object obj3 = this.f515b;
        if (obj2 == null || obj3 == null || !((PointF) obj3).equals(((PointF) obj2).x, ((PointF) obj2).y)) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (obj3 != null && (obj = this.f516c) != null && !z9) {
            PointF pointF = (PointF) obj3;
            PointF pointF2 = (PointF) obj;
            a aVar = this.f23159r;
            PointF pointF3 = aVar.f527o;
            PointF pointF4 = aVar.f528p;
            Matrix matrix = m.f388a;
            Path path = new Path();
            path.moveTo(pointF.x, pointF.y);
            if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
                path.lineTo(pointF2.x, pointF2.y);
            } else {
                float f9 = pointF.x;
                float f10 = pointF2.x;
                float f11 = pointF2.y;
                path.cubicTo(pointF3.x + f9, pointF.y + pointF3.y, f10 + pointF4.x, f11 + pointF4.y, f10, f11);
            }
            this.f23158q = path;
        }
    }
}
