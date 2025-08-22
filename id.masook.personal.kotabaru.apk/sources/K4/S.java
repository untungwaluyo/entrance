package k4;

import java.util.List;

public final class S extends C0 {

    /* renamed from: a  reason: collision with root package name */
    public final List f19996a;

    /* renamed from: b  reason: collision with root package name */
    public final U f19997b;

    /* renamed from: c  reason: collision with root package name */
    public final q0 f19998c;

    /* renamed from: d  reason: collision with root package name */
    public final V f19999d;

    /* renamed from: e  reason: collision with root package name */
    public final List f20000e;

    public S(List list, U u9, q0 q0Var, V v9, List list2) {
        this.f19996a = list;
        this.f19997b = u9;
        this.f19998c = q0Var;
        this.f19999d = v9;
        this.f20000e = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0)) {
            return false;
        }
        C0 c02 = (C0) obj;
        List list = this.f19996a;
        if (list != null ? list.equals(((S) c02).f19996a) : ((S) c02).f19996a == null) {
            U u9 = this.f19997b;
            if (u9 != null ? u9.equals(((S) c02).f19997b) : ((S) c02).f19997b == null) {
                q0 q0Var = this.f19998c;
                if (q0Var != null ? q0Var.equals(((S) c02).f19998c) : ((S) c02).f19998c == null) {
                    S s3 = (S) c02;
                    if (!this.f19999d.equals(s3.f19999d) || !this.f20000e.equals(s3.f20000e)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10 = 0;
        List list = this.f19996a;
        if (list == null) {
            i6 = 0;
        } else {
            i6 = list.hashCode();
        }
        int i11 = (i6 ^ 1000003) * 1000003;
        U u9 = this.f19997b;
        if (u9 == null) {
            i9 = 0;
        } else {
            i9 = u9.hashCode();
        }
        int i12 = (i11 ^ i9) * 1000003;
        q0 q0Var = this.f19998c;
        if (q0Var != null) {
            i10 = q0Var.hashCode();
        }
        return ((((i10 ^ i12) * 1000003) ^ this.f19999d.hashCode()) * 1000003) ^ this.f20000e.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.f19996a + ", exception=" + this.f19997b + ", appExitInfo=" + this.f19998c + ", signal=" + this.f19999d + ", binaries=" + this.f20000e + "}";
    }
}
