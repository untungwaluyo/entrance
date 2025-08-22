package k4;

/* renamed from: k4.a0  reason: case insensitive filesystem */
public final class C1326a0 extends D0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f20036a;

    /* renamed from: b  reason: collision with root package name */
    public final int f20037b;

    /* renamed from: c  reason: collision with root package name */
    public final int f20038c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f20039d;

    public C1326a0(String str, int i6, int i9, boolean z9) {
        this.f20036a = str;
        this.f20037b = i6;
        this.f20038c = i9;
        this.f20039d = z9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof D0)) {
            return false;
        }
        D0 d02 = (D0) obj;
        if (this.f20036a.equals(((C1326a0) d02).f20036a)) {
            C1326a0 a0Var = (C1326a0) d02;
            if (this.f20037b == a0Var.f20037b && this.f20038c == a0Var.f20038c && this.f20039d == a0Var.f20039d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (((((this.f20036a.hashCode() ^ 1000003) * 1000003) ^ this.f20037b) * 1000003) ^ this.f20038c) * 1000003;
        if (this.f20039d) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        return "ProcessDetails{processName=" + this.f20036a + ", pid=" + this.f20037b + ", importance=" + this.f20038c + ", defaultProcess=" + this.f20039d + "}";
    }
}
