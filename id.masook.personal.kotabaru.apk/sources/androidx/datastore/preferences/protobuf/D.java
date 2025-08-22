package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

public final class D {

    /* renamed from: b  reason: collision with root package name */
    public static final r f7350b = new r(1);

    /* renamed from: a  reason: collision with root package name */
    public final Object f7351a;

    public D(C0287k kVar) {
        C0298w.a(kVar, "output");
        this.f7351a = kVar;
        kVar.f7457a = this;
    }

    public void a(int i6, boolean z9) {
        ((C0287k) this.f7351a).U(i6, z9);
    }

    public void b(int i6, C0283g gVar) {
        ((C0287k) this.f7351a).V(i6, gVar);
    }

    public void c(int i6, double d9) {
        C0287k kVar = (C0287k) this.f7351a;
        kVar.getClass();
        kVar.Z(i6, Double.doubleToRawLongBits(d9));
    }

    public void d(int i6, int i9) {
        ((C0287k) this.f7351a).b0(i6, i9);
    }

    public void e(int i6, int i9) {
        ((C0287k) this.f7351a).X(i6, i9);
    }

    public void f(int i6, long j) {
        ((C0287k) this.f7351a).Z(i6, j);
    }

    public void g(int i6, float f9) {
        C0287k kVar = (C0287k) this.f7351a;
        kVar.getClass();
        kVar.X(i6, Float.floatToRawIntBits(f9));
    }

    public void h(int i6, Object obj, U u9) {
        C0287k kVar = (C0287k) this.f7351a;
        kVar.f0(i6, 3);
        u9.d((C0277a) obj, kVar.f7457a);
        kVar.f0(i6, 4);
    }

    public void i(int i6, int i9) {
        ((C0287k) this.f7351a).b0(i6, i9);
    }

    public void j(int i6, long j) {
        ((C0287k) this.f7351a).i0(i6, j);
    }

    public void k(int i6, Object obj, U u9) {
        C0287k kVar = (C0287k) this.f7351a;
        C0277a aVar = (C0277a) obj;
        kVar.f0(i6, 2);
        kVar.h0(aVar.a(u9));
        u9.d(aVar, kVar.f7457a);
    }

    public void l(int i6, int i9) {
        ((C0287k) this.f7351a).X(i6, i9);
    }

    public void m(int i6, long j) {
        ((C0287k) this.f7351a).Z(i6, j);
    }

    public void n(int i6, int i9) {
        ((C0287k) this.f7351a).g0(i6, (i9 >> 31) ^ (i9 << 1));
    }

    public void o(int i6, long j) {
        ((C0287k) this.f7351a).i0(i6, (j >> 63) ^ (j << 1));
    }

    public void p(int i6, int i9) {
        ((C0287k) this.f7351a).g0(i6, i9);
    }

    public void q(int i6, long j) {
        ((C0287k) this.f7351a).i0(i6, j);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, androidx.datastore.preferences.protobuf.C] */
    public D() {
        Q q5 = Q.f7380c;
        J j = f7350b;
        try {
            j = (J) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke((Object) null, new Object[0]);
        } catch (Exception unused) {
        }
        J[] jArr = {r.f7491b, j};
        ? obj = new Object();
        obj.f7349a = jArr;
        Charset charset = C0298w.f7495a;
        this.f7351a = obj;
    }
}
