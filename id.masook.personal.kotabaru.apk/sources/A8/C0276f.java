package a8;

/* renamed from: a8.f  reason: case insensitive filesystem */
public final class C0276f extends C0274d {

    /* renamed from: d  reason: collision with root package name */
    public static final C0276f f6763d = new C0276f(1, 0);

    public C0276f(long j, long j5) {
        super(j, j5, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0276f) {
            if (!isEmpty() || !((C0276f) obj).isEmpty()) {
                C0276f fVar = (C0276f) obj;
                if (this.f6756a == fVar.f6756a) {
                    if (this.f6757b == fVar.f6757b) {
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.f6756a;
        long j5 = ((long) 31) * (j ^ (j >>> 32));
        long j9 = this.f6757b;
        return (int) (j5 + (j9 ^ (j9 >>> 32)));
    }

    public final boolean isEmpty() {
        if (this.f6756a > this.f6757b) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return this.f6756a + ".." + this.f6757b;
    }
}
