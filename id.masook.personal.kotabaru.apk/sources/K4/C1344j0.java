package k4;

/* renamed from: k4.j0  reason: case insensitive filesystem */
public final class C1344j0 extends L0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f20131a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20132b;

    /* renamed from: c  reason: collision with root package name */
    public final String f20133c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f20134d;

    public C1344j0(int i6, String str, String str2, boolean z9) {
        this.f20131a = i6;
        this.f20132b = str;
        this.f20133c = str2;
        this.f20134d = z9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof L0)) {
            return false;
        }
        L0 l02 = (L0) obj;
        if (this.f20131a == ((C1344j0) l02).f20131a) {
            C1344j0 j0Var = (C1344j0) l02;
            if (!this.f20132b.equals(j0Var.f20132b) || !this.f20133c.equals(j0Var.f20133c) || this.f20134d != j0Var.f20134d) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (((((this.f20131a ^ 1000003) * 1000003) ^ this.f20132b.hashCode()) * 1000003) ^ this.f20133c.hashCode()) * 1000003;
        if (this.f20134d) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        return "OperatingSystem{platform=" + this.f20131a + ", version=" + this.f20132b + ", buildVersion=" + this.f20133c + ", jailbroken=" + this.f20134d + "}";
    }
}
