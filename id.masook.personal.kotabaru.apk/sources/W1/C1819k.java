package w1;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* renamed from: w1.k  reason: case insensitive filesystem */
public final class C1819k {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f23854a;

    /* renamed from: b  reason: collision with root package name */
    public PointF f23855b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f23856c;

    public C1819k(PointF pointF, boolean z9, List list) {
        this.f23855b = pointF;
        this.f23856c = z9;
        this.f23854a = new ArrayList(list);
    }

    public final void a(float f9, float f10) {
        if (this.f23855b == null) {
            this.f23855b = new PointF();
        }
        this.f23855b.set(f9, f10);
    }

    public final String toString() {
        return "ShapeData{numCurves=" + this.f23854a.size() + "closed=" + this.f23856c + '}';
    }

    public C1819k() {
        this.f23854a = new ArrayList();
    }
}
