package O0;

import A1.c;
import I7.n;
import V7.l;
import d8.m;
import d8.s;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final String f4451a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4452b;

    /* renamed from: c  reason: collision with root package name */
    public final List f4453c;

    /* renamed from: d  reason: collision with root package name */
    public final List f4454d;

    public r(String str, boolean z9, List list, List list2) {
        k.f(str, "name");
        k.f(list, "columns");
        k.f(list2, "orders");
        this.f4451a = str;
        this.f4452b = z9;
        this.f4453c = list;
        this.f4454d = list2;
        boolean isEmpty = list2.isEmpty();
        ArrayList arrayList = list2;
        if (isEmpty) {
            int size = list.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i6 = 0; i6 < size; i6++) {
                arrayList2.add("ASC");
            }
            arrayList = arrayList2;
        }
        this.f4454d = arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000b, code lost:
        r5 = (O0.r) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            if (r4 != r5) goto L_0x0004
            r5 = 1
            goto L_0x003f
        L_0x0004:
            boolean r0 = r5 instanceof O0.r
            r1 = 0
            if (r0 != 0) goto L_0x000b
        L_0x0009:
            r5 = 0
            goto L_0x003f
        L_0x000b:
            O0.r r5 = (O0.r) r5
            boolean r0 = r5.f4452b
            boolean r2 = r4.f4452b
            if (r2 == r0) goto L_0x0014
            goto L_0x0009
        L_0x0014:
            java.util.List r0 = r4.f4453c
            java.util.List r2 = r5.f4453c
            boolean r0 = kotlin.jvm.internal.k.a(r0, r2)
            if (r0 != 0) goto L_0x001f
            goto L_0x0009
        L_0x001f:
            java.util.List r0 = r4.f4454d
            java.util.List r2 = r5.f4454d
            boolean r0 = kotlin.jvm.internal.k.a(r0, r2)
            if (r0 != 0) goto L_0x002a
            goto L_0x0009
        L_0x002a:
            java.lang.String r0 = r4.f4451a
            java.lang.String r2 = "index_"
            boolean r3 = d8.s.A(r0, r2, r1)
            java.lang.String r5 = r5.f4451a
            if (r3 == 0) goto L_0x003b
            boolean r5 = d8.s.A(r5, r2, r1)
            goto L_0x003f
        L_0x003b:
            boolean r5 = r0.equals(r5)
        L_0x003f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: O0.r.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        String str = this.f4451a;
        if (s.A(str, "index_", false)) {
            i6 = -1184239155;
        } else {
            i6 = str.hashCode();
        }
        return this.f4454d.hashCode() + c.e(this.f4453c, ((i6 * 31) + (this.f4452b ? 1 : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Index {\n            |   name = '");
        sb.append(this.f4451a);
        sb.append("',\n            |   unique = '");
        sb.append(this.f4452b);
        sb.append("',\n            |   columns = {");
        m.s(n.b0(this.f4453c, ",", (String) null, (String) null, (l) null, 62));
        m.s("},");
        H7.r rVar = H7.r.f2055a;
        sb.append(rVar);
        sb.append("\n            |   orders = {");
        m.s(n.b0(this.f4454d, ",", (String) null, (String) null, (l) null, 62));
        m.s(" }");
        sb.append(rVar);
        sb.append("\n            |}\n        ");
        return m.s(m.u(sb.toString()));
    }
}
