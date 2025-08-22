package m8;

import f8.r;
import k8.C1375b;

public final class e extends h {

    /* renamed from: d  reason: collision with root package name */
    public static final e f20642d;

    /* JADX WARNING: type inference failed for: r0v0, types: [m8.e, m8.h, f8.r] */
    static {
        int i6 = k.f20650c;
        int i9 = k.f20651d;
        long j = k.f20652e;
        String str = k.f20648a;
        ? rVar = new r();
        rVar.f20644c = new c(i6, i9, j, str);
        f20642d = rVar;
    }

    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    public final r p0(int i6) {
        C1375b.a(1);
        if (1 >= k.f20650c) {
            return this;
        }
        return super.p0(1);
    }

    public final String toString() {
        return "Dispatchers.Default";
    }
}
