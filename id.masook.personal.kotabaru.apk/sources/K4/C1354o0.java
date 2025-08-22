package k4;

/* renamed from: k4.o0  reason: case insensitive filesystem */
public final class C1354o0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f20183a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20184b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f20185c;

    public C1354o0(String str, String str2, boolean z9) {
        if (str != null) {
            this.f20183a = str;
            if (str2 != null) {
                this.f20184b = str2;
                this.f20185c = z9;
                return;
            }
            throw new NullPointerException("Null osCodeName");
        }
        throw new NullPointerException("Null osRelease");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1354o0)) {
            return false;
        }
        C1354o0 o0Var = (C1354o0) obj;
        if (!this.f20183a.equals(o0Var.f20183a) || !this.f20184b.equals(o0Var.f20184b) || this.f20185c != o0Var.f20185c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (((this.f20183a.hashCode() ^ 1000003) * 1000003) ^ this.f20184b.hashCode()) * 1000003;
        if (this.f20185c) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        return "OsData{osRelease=" + this.f20183a + ", osCodeName=" + this.f20184b + ", isRooted=" + this.f20185c + "}";
    }
}
