package S8;

import I8.l;
import R8.C0175k;
import S4.B;
import S4.n;
import a.C0252a;
import d8.k;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import q8.C1623G;
import q8.C1625I;
import q8.C1659y;

public final class b implements C0175k {

    /* renamed from: c  reason: collision with root package name */
    public static final C1659y f5397c = C0252a.r("application/json; charset=UTF-8");

    /* renamed from: a  reason: collision with root package name */
    public final n f5398a;

    /* renamed from: b  reason: collision with root package name */
    public final B f5399b;

    static {
        k kVar = C1659y.f22632e;
    }

    public b(n nVar, B b9) {
        this.f5398a = nVar;
        this.f5399b = b9;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [I8.i, java.lang.Object] */
    public final Object k(Object obj) {
        ? obj2 = new Object();
        n nVar = this.f5398a;
        B b9 = this.f5399b;
        a5.b e9 = nVar.e(new OutputStreamWriter(obj2.k0(), StandardCharsets.UTF_8));
        b9.c(e9, obj);
        e9.close();
        l t02 = obj2.t0(obj2.f2893b);
        int i6 = C1625I.f22463a;
        kotlin.jvm.internal.k.f(t02, "content");
        return new C1623G(t02, f5397c);
    }
}
