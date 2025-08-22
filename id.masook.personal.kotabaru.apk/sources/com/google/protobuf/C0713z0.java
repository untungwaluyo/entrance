package com.google.protobuf;

import java.nio.charset.Charset;

/* renamed from: com.google.protobuf.z0  reason: case insensitive filesystem */
public final class C0713z0 {

    /* renamed from: b  reason: collision with root package name */
    public static final U f14596b = new U(1);

    /* renamed from: a  reason: collision with root package name */
    public final Object f14597a;

    public C0713z0(C0706w wVar) {
        C0690n0.a(wVar, "output");
        this.f14597a = wVar;
        wVar.f14579c = this;
    }

    public void a(int i6, boolean z9) {
        ((C0706w) this.f14597a).A0(i6, z9);
    }

    public void b(int i6, C0691o oVar) {
        ((C0706w) this.f14597a).C0(i6, oVar);
    }

    public void c(int i6, double d9) {
        C0706w wVar = (C0706w) this.f14597a;
        wVar.getClass();
        wVar.G0(i6, Double.doubleToRawLongBits(d9));
    }

    public void d(int i6, int i9) {
        ((C0706w) this.f14597a).I0(i6, i9);
    }

    public void e(int i6, int i9) {
        ((C0706w) this.f14597a).E0(i6, i9);
    }

    public void f(int i6, long j) {
        ((C0706w) this.f14597a).G0(i6, j);
    }

    public void g(int i6, float f9) {
        C0706w wVar = (C0706w) this.f14597a;
        wVar.getClass();
        wVar.E0(i6, Float.floatToRawIntBits(f9));
    }

    public void h(int i6, Object obj, Z0 z0) {
        C0706w wVar = (C0706w) this.f14597a;
        wVar.Q0(i6, 3);
        z0.e((G0) obj, wVar.f14579c);
        wVar.Q0(i6, 4);
    }

    public void i(int i6, int i9) {
        ((C0706w) this.f14597a).I0(i6, i9);
    }

    public void j(int i6, long j) {
        ((C0706w) this.f14597a).T0(i6, j);
    }

    public void k(int i6, Object obj, Z0 z0) {
        ((C0706w) this.f14597a).K0(i6, (G0) obj, z0);
    }

    public void l(int i6, int i9) {
        ((C0706w) this.f14597a).E0(i6, i9);
    }

    public void m(int i6, long j) {
        ((C0706w) this.f14597a).G0(i6, j);
    }

    public void n(int i6, int i9) {
        ((C0706w) this.f14597a).R0(i6, (i9 >> 31) ^ (i9 << 1));
    }

    public void o(int i6, long j) {
        ((C0706w) this.f14597a).T0(i6, (j >> 63) ^ (j << 1));
    }

    public void p(int i6, int i9) {
        ((C0706w) this.f14597a).R0(i6, i9);
    }

    public void q(int i6, long j) {
        ((C0706w) this.f14597a).T0(i6, j);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.protobuf.y0, java.lang.Object] */
    public C0713z0() {
        E0 e0;
        try {
            e0 = (E0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke((Object) null, new Object[0]);
        } catch (Exception unused) {
            e0 = f14596b;
        }
        E0[] e0Arr = {U.f14448b, e0};
        ? obj = new Object();
        obj.f14587a = e0Arr;
        Charset charset = C0690n0.f14517a;
        this.f14597a = obj;
    }
}
