package C1;

import F3.o;
import F3.p;
import F3.q;
import F3.s;
import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public float f529a;

    /* renamed from: b  reason: collision with root package name */
    public float f530b;

    /* renamed from: c  reason: collision with root package name */
    public float f531c;

    /* renamed from: d  reason: collision with root package name */
    public float f532d;

    /* renamed from: e  reason: collision with root package name */
    public float f533e;

    /* renamed from: f  reason: collision with root package name */
    public Object f534f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public Object f535g = new ArrayList();

    public b() {
        e(0.0f, 270.0f, 0.0f);
    }

    public void a(float f9, float f10, float f11, float f12, float f13, float f14) {
        boolean z9;
        float f15;
        q qVar = new q(f9, f10, f11, f12);
        qVar.f1277f = f13;
        qVar.f1278g = f14;
        ((ArrayList) this.f534f).add(qVar);
        o oVar = new o(qVar);
        float f16 = f13 + f14;
        if (f14 < 0.0f) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            f13 = (f13 + 180.0f) % 360.0f;
        }
        if (z9) {
            f15 = (180.0f + f16) % 360.0f;
        } else {
            f15 = f16;
        }
        b(f13);
        ((ArrayList) this.f535g).add(oVar);
        this.f532d = f15;
        double d9 = (double) f16;
        this.f530b = (((f11 - f9) / 2.0f) * ((float) Math.cos(Math.toRadians(d9)))) + ((f9 + f11) * 0.5f);
        this.f531c = (((f12 - f10) / 2.0f) * ((float) Math.sin(Math.toRadians(d9)))) + ((f10 + f12) * 0.5f);
    }

    public void b(float f9) {
        float f10 = this.f532d;
        if (f10 != f9) {
            float f11 = ((f9 - f10) + 360.0f) % 360.0f;
            if (f11 <= 180.0f) {
                float f12 = this.f530b;
                float f13 = this.f531c;
                q qVar = new q(f12, f13, f12, f13);
                qVar.f1277f = this.f532d;
                qVar.f1278g = f11;
                ((ArrayList) this.f535g).add(new o(qVar));
                this.f532d = f9;
            }
        }
    }

    public void c(Matrix matrix, Path path) {
        ArrayList arrayList = (ArrayList) this.f534f;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((s) arrayList.get(i6)).a(matrix, path);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [F3.r, F3.s, java.lang.Object] */
    public void d(float f9, float f10) {
        ? sVar = new s();
        sVar.f1279b = f9;
        sVar.f1280c = f10;
        ((ArrayList) this.f534f).add(sVar);
        p pVar = new p(sVar, this.f530b, this.f531c);
        b(pVar.b() + 270.0f);
        ((ArrayList) this.f535g).add(pVar);
        this.f532d = pVar.b() + 270.0f;
        this.f530b = f9;
        this.f531c = f10;
    }

    public void e(float f9, float f10, float f11) {
        this.f529a = f9;
        this.f530b = 0.0f;
        this.f531c = f9;
        this.f532d = f10;
        this.f533e = (f10 + f11) % 360.0f;
        ((ArrayList) this.f534f).clear();
        ((ArrayList) this.f535g).clear();
    }
}
