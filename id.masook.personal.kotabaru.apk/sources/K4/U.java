package k4;

import A1.c;
import java.util.List;

public final class U extends y0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f20005a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20006b;

    /* renamed from: c  reason: collision with root package name */
    public final List f20007c;

    /* renamed from: d  reason: collision with root package name */
    public final y0 f20008d;

    /* renamed from: e  reason: collision with root package name */
    public final int f20009e;

    public U(String str, String str2, List list, y0 y0Var, int i6) {
        this.f20005a = str;
        this.f20006b = str2;
        this.f20007c = list;
        this.f20008d = y0Var;
        this.f20009e = i6;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        if (this.f20005a.equals(((U) y0Var).f20005a) && ((str = this.f20006b) != null ? str.equals(((U) y0Var).f20006b) : ((U) y0Var).f20006b == null)) {
            U u9 = (U) y0Var;
            if (this.f20007c.equals(u9.f20007c)) {
                y0 y0Var2 = u9.f20008d;
                y0 y0Var3 = this.f20008d;
                if (y0Var3 != null ? y0Var3.equals(y0Var2) : y0Var2 == null) {
                    if (this.f20009e == u9.f20009e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (this.f20005a.hashCode() ^ 1000003) * 1000003;
        int i9 = 0;
        String str = this.f20006b;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int hashCode2 = (((hashCode ^ i6) * 1000003) ^ this.f20007c.hashCode()) * 1000003;
        y0 y0Var = this.f20008d;
        if (y0Var != null) {
            i9 = y0Var.hashCode();
        }
        return ((hashCode2 ^ i9) * 1000003) ^ this.f20009e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exception{type=");
        sb.append(this.f20005a);
        sb.append(", reason=");
        sb.append(this.f20006b);
        sb.append(", frames=");
        sb.append(this.f20007c);
        sb.append(", causedBy=");
        sb.append(this.f20008d);
        sb.append(", overflowCount=");
        return c.l(sb, this.f20009e, "}");
    }
}
