package s1;

import D8.a;
import android.graphics.Color;
import android.graphics.Matrix;
import io.sentry.internal.debugmeta.c;
import v1.C1782a;
import v1.C1783b;
import x1.b;

public final class h implements C1710a {

    /* renamed from: a  reason: collision with root package name */
    public final b f23149a;

    /* renamed from: b  reason: collision with root package name */
    public final b f23150b;

    /* renamed from: c  reason: collision with root package name */
    public final f f23151c;

    /* renamed from: d  reason: collision with root package name */
    public final i f23152d;

    /* renamed from: e  reason: collision with root package name */
    public final i f23153e;

    /* renamed from: f  reason: collision with root package name */
    public final i f23154f;

    /* renamed from: g  reason: collision with root package name */
    public final i f23155g;

    /* renamed from: h  reason: collision with root package name */
    public Matrix f23156h;

    public h(b bVar, b bVar2, a aVar) {
        this.f23150b = bVar;
        this.f23149a = bVar2;
        e f9 = ((C1782a) aVar.f671c).f();
        this.f23151c = (f) f9;
        f9.a(this);
        bVar2.d(f9);
        i n5 = ((C1783b) aVar.f672d).f();
        this.f23152d = n5;
        n5.a(this);
        bVar2.d(n5);
        i n9 = ((C1783b) aVar.f673e).f();
        this.f23153e = n9;
        n9.a(this);
        bVar2.d(n9);
        i n10 = ((C1783b) aVar.f674f).f();
        this.f23154f = n10;
        n10.a(this);
        bVar2.d(n10);
        i n11 = ((C1783b) aVar.f670b).f();
        this.f23155g = n11;
        n11.a(this);
        bVar2.d(n11);
    }

    /* JADX WARNING: type inference failed for: r3v5, types: [java.lang.Object, B1.a] */
    public final B1.a a(Matrix matrix, int i6) {
        float floatValue = ((Float) this.f23154f.e()).floatValue();
        double l5 = (double) (this.f23153e.l() * 0.017453292f);
        float sin = ((float) Math.sin(l5)) * floatValue;
        float cos = ((float) Math.cos(l5 + 3.141592653589793d)) * floatValue;
        float floatValue2 = ((Float) this.f23155g.e()).floatValue();
        int intValue = ((Integer) this.f23151c.e()).intValue();
        int argb = Color.argb(Math.round((((Float) this.f23152d.e()).floatValue() * ((float) i6)) / 255.0f), Color.red(intValue), Color.green(intValue), Color.blue(intValue));
        ? obj = new Object();
        obj.f333a = floatValue2 * 0.33f;
        obj.f334b = sin;
        obj.f335c = cos;
        obj.f336d = argb;
        obj.f337e = null;
        obj.c(matrix);
        if (this.f23156h == null) {
            this.f23156h = new Matrix();
        }
        this.f23149a.f23984w.e().invert(this.f23156h);
        obj.c(this.f23156h);
        return obj;
    }

    public final void b() {
        this.f23150b.b();
    }

    public final void c(c cVar) {
        this.f23152d.j(new g(cVar));
    }
}
