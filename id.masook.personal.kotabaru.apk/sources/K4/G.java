package k4;

import A1.c;
import java.util.List;

public final class G extends t0 {

    /* renamed from: a  reason: collision with root package name */
    public final List f19924a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19925b;

    public G(String str, List list) {
        this.f19924a = list;
        this.f19925b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        if (this.f19924a.equals(((G) t0Var).f19924a)) {
            String str = this.f19925b;
            if (str == null) {
                if (((G) t0Var).f19925b == null) {
                    return true;
                }
            } else if (str.equals(((G) t0Var).f19925b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (this.f19924a.hashCode() ^ 1000003) * 1000003;
        String str = this.f19925b;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FilesPayload{files=");
        sb.append(this.f19924a);
        sb.append(", orgId=");
        return c.n(sb, this.f19925b, "}");
    }
}
