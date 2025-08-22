package d;

import I7.j;
import m6.k;

public final class x implements b {

    /* renamed from: a  reason: collision with root package name */
    public final k f15525a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ y f15526b;

    public x(y yVar, k kVar) {
        kotlin.jvm.internal.k.f(kVar, "onBackPressedCallback");
        this.f15526b = yVar;
        this.f15525a = kVar;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [V7.a, kotlin.jvm.internal.i] */
    public final void cancel() {
        y yVar = this.f15526b;
        j jVar = yVar.f15528b;
        k kVar = this.f15525a;
        jVar.remove(kVar);
        if (kotlin.jvm.internal.k.a(yVar.f15529c, kVar)) {
            kVar.getClass();
            yVar.f15529c = null;
        }
        kVar.f20605b.remove(this);
        ? r02 = kVar.f20606c;
        if (r02 != 0) {
            r02.invoke();
        }
        kVar.f20606c = null;
    }
}
