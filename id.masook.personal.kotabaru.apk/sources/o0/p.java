package O0;

import androidx.datastore.preferences.protobuf.i0;
import d8.m;
import kotlin.jvm.internal.k;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final String f4439a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4440b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f4441c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4442d;

    /* renamed from: e  reason: collision with root package name */
    public final String f4443e;

    /* renamed from: f  reason: collision with root package name */
    public final int f4444f;

    /* renamed from: g  reason: collision with root package name */
    public final int f4445g;

    public p(String str, String str2, boolean z9, int i6, String str3, int i9) {
        k.f(str, "name");
        k.f(str2, "type");
        this.f4439a = str;
        this.f4440b = str2;
        this.f4441c = z9;
        this.f4442d = i6;
        this.f4443e = str3;
        this.f4444f = i9;
        this.f4445g = o.findAffinity(str2);
    }

    public final boolean equals(Object obj) {
        boolean z9;
        boolean z10;
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            if (this.f4442d > 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            p pVar = (p) obj;
            if (pVar.f4442d > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z9 == z10 && k.a(this.f4439a, pVar.f4439a) && this.f4441c == pVar.f4441c) {
                int i6 = pVar.f4444f;
                String str = pVar.f4443e;
                int i9 = this.f4444f;
                String str2 = this.f4443e;
                if ((i9 != 1 || i6 != 2 || str2 == null || i0.f(str2, str)) && ((i9 != 2 || i6 != 1 || str == null || i0.f(str, str2)) && ((i9 == 0 || i9 != i6 || (str2 == null ? str == null : i0.f(str2, str))) && this.f4445g == pVar.f4445g))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = ((this.f4439a.hashCode() * 31) + this.f4445g) * 31;
        if (this.f4441c) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return ((hashCode + i6) * 31) + this.f4442d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.f4439a);
        sb.append("',\n            |   type = '");
        sb.append(this.f4440b);
        sb.append("',\n            |   affinity = '");
        sb.append(this.f4445g);
        sb.append("',\n            |   notNull = '");
        sb.append(this.f4441c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.f4442d);
        sb.append("',\n            |   defaultValue = '");
        String str = this.f4443e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return m.s(m.u(sb.toString()));
    }

    public static /* synthetic */ void getAffinity$annotations() {
    }
}
