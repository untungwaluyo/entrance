package d7;

import I8.A;
import I8.C0103c;
import I8.C0110j;
import I8.I;
import com.bumptech.glide.d;
import java.io.OutputStream;
import q8.C1624H;
import q8.C1625I;
import q8.C1659y;

public final class h extends C1625I {

    /* renamed from: b  reason: collision with root package name */
    public final C1624H f15770b;

    /* renamed from: c  reason: collision with root package name */
    public final f f15771c;

    public h(C1624H h5, f fVar) {
        this.f15770b = h5;
        this.f15771c = fVar;
    }

    public final long a() {
        return (long) this.f15770b.f22461c;
    }

    public final C1659y b() {
        return this.f15770b.f22460b;
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [I8.I, java.lang.Object] */
    public final void d(C0110j jVar) {
        OutputStream k02 = jVar.k0();
        C1624H h5 = this.f15770b;
        int i6 = h5.f22461c;
        A a3 = d.a(new C0103c((OutputStream) new g(this, k02, (long) i6), (I) new Object()));
        a3.c0(h5.f22462d, i6);
        a3.flush();
    }
}
