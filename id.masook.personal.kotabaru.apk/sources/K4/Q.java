package k4;

import A1.c;
import java.util.List;

public final class Q extends E0 {

    /* renamed from: a  reason: collision with root package name */
    public final S f19989a;

    /* renamed from: b  reason: collision with root package name */
    public final List f19990b;

    /* renamed from: c  reason: collision with root package name */
    public final List f19991c;

    /* renamed from: d  reason: collision with root package name */
    public final Boolean f19992d;

    /* renamed from: e  reason: collision with root package name */
    public final D0 f19993e;

    /* renamed from: f  reason: collision with root package name */
    public final List f19994f;

    /* renamed from: g  reason: collision with root package name */
    public final int f19995g;

    public Q(S s3, List list, List list2, Boolean bool, D0 d02, List list3, int i6) {
        this.f19989a = s3;
        this.f19990b = list;
        this.f19991c = list2;
        this.f19992d = bool;
        this.f19993e = d02;
        this.f19994f = list3;
        this.f19995g = i6;
    }

    public final boolean equals(Object obj) {
        List list;
        List list2;
        Boolean bool;
        D0 d02;
        List list3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof E0)) {
            return false;
        }
        Q q5 = (Q) ((E0) obj);
        if (!this.f19989a.equals(q5.f19989a) || ((list = this.f19990b) != null ? !list.equals(q5.f19990b) : q5.f19990b != null) || ((list2 = this.f19991c) != null ? !list2.equals(q5.f19991c) : q5.f19991c != null) || ((bool = this.f19992d) != null ? !bool.equals(q5.f19992d) : q5.f19992d != null) || ((d02 = this.f19993e) != null ? !d02.equals(q5.f19993e) : q5.f19993e != null) || ((list3 = this.f19994f) != null ? !list3.equals(q5.f19994f) : q5.f19994f != null) || this.f19995g != q5.f19995g) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        int hashCode = (this.f19989a.hashCode() ^ 1000003) * 1000003;
        int i12 = 0;
        List list = this.f19990b;
        if (list == null) {
            i6 = 0;
        } else {
            i6 = list.hashCode();
        }
        int i13 = (hashCode ^ i6) * 1000003;
        List list2 = this.f19991c;
        if (list2 == null) {
            i9 = 0;
        } else {
            i9 = list2.hashCode();
        }
        int i14 = (i13 ^ i9) * 1000003;
        Boolean bool = this.f19992d;
        if (bool == null) {
            i10 = 0;
        } else {
            i10 = bool.hashCode();
        }
        int i15 = (i14 ^ i10) * 1000003;
        D0 d02 = this.f19993e;
        if (d02 == null) {
            i11 = 0;
        } else {
            i11 = d02.hashCode();
        }
        int i16 = (i15 ^ i11) * 1000003;
        List list3 = this.f19994f;
        if (list3 != null) {
            i12 = list3.hashCode();
        }
        return ((i16 ^ i12) * 1000003) ^ this.f19995g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Application{execution=");
        sb.append(this.f19989a);
        sb.append(", customAttributes=");
        sb.append(this.f19990b);
        sb.append(", internalKeys=");
        sb.append(this.f19991c);
        sb.append(", background=");
        sb.append(this.f19992d);
        sb.append(", currentProcessDetails=");
        sb.append(this.f19993e);
        sb.append(", appProcessDetails=");
        sb.append(this.f19994f);
        sb.append(", uiOrientation=");
        return c.l(sb, this.f19995g, "}");
    }
}
