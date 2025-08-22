package O0;

import A1.c;
import H7.r;
import I7.n;
import V7.l;
import d8.m;
import java.util.List;
import kotlin.jvm.internal.k;

public final class q {

    /* renamed from: a  reason: collision with root package name */
    public final String f4446a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4447b;

    /* renamed from: c  reason: collision with root package name */
    public final String f4448c;

    /* renamed from: d  reason: collision with root package name */
    public final List f4449d;

    /* renamed from: e  reason: collision with root package name */
    public final List f4450e;

    public q(String str, String str2, String str3, List list, List list2) {
        k.f(str, "referenceTable");
        k.f(str2, "onDelete");
        k.f(str3, "onUpdate");
        k.f(list, "columnNames");
        k.f(list2, "referenceColumnNames");
        this.f4446a = str;
        this.f4447b = str2;
        this.f4448c = str3;
        this.f4449d = list;
        this.f4450e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (k.a(this.f4446a, qVar.f4446a) && k.a(this.f4447b, qVar.f4447b) && k.a(this.f4448c, qVar.f4448c) && k.a(this.f4449d, qVar.f4449d)) {
                return k.a(this.f4450e, qVar.f4450e);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4450e.hashCode() + c.e(this.f4449d, c.d(this.f4448c, c.d(this.f4447b, this.f4446a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |ForeignKey {\n            |   referenceTable = '");
        sb.append(this.f4446a);
        sb.append("',\n            |   onDelete = '");
        sb.append(this.f4447b);
        sb.append("',\n            |   onUpdate = '");
        sb.append(this.f4448c);
        sb.append("',\n            |   columnNames = {");
        m.s(n.b0(n.k0(this.f4449d), ",", (String) null, (String) null, (l) null, 62));
        m.s("},");
        r rVar = r.f2055a;
        sb.append(rVar);
        sb.append("\n            |   referenceColumnNames = {");
        m.s(n.b0(n.k0(this.f4450e), ",", (String) null, (String) null, (l) null, 62));
        m.s(" }");
        sb.append(rVar);
        sb.append("\n            |}\n        ");
        return m.s(m.u(sb.toString()));
    }
}
