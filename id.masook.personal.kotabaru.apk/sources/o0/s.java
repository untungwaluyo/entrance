package O0;

import B8.g;
import G.h;
import I7.n;
import L0.a;
import T0.c;
import androidx.datastore.preferences.protobuf.i0;
import d8.m;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.internal.k;

public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final String f4455a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4456b;

    /* renamed from: c  reason: collision with root package name */
    public final AbstractSet f4457c;

    /* renamed from: d  reason: collision with root package name */
    public final AbstractSet f4458d;

    public s(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        k.f(abstractSet, "foreignKeys");
        this.f4455a = str;
        this.f4456b = map;
        this.f4457c = abstractSet;
        this.f4458d = abstractSet2;
    }

    public static final s a(c cVar, String str) {
        return g.p(new a(cVar), str);
    }

    public final boolean equals(Object obj) {
        AbstractSet abstractSet;
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (this.f4455a.equals(sVar.f4455a) && this.f4456b.equals(sVar.f4456b) && k.a(this.f4457c, sVar.f4457c)) {
                AbstractSet abstractSet2 = this.f4458d;
                if (abstractSet2 == null || (abstractSet = sVar.f4458d) == null) {
                    return true;
                }
                return abstractSet2.equals(abstractSet);
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f4456b.hashCode();
        return this.f4457c.hashCode() + ((hashCode + (this.f4455a.hashCode() * 31)) * 31);
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [java.util.Map, java.lang.Object] */
    public final String toString() {
        Collection collection;
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.f4455a);
        sb.append("',\n            |    columns = {");
        sb.append(i0.h(n.l0(this.f4456b.values(), new h(7))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(i0.h(this.f4457c));
        sb.append("\n            |    indices = {");
        AbstractSet abstractSet = this.f4458d;
        if (abstractSet != null) {
            collection = n.l0(abstractSet, new h(8));
        } else {
            collection = I7.s.f2836a;
        }
        sb.append(i0.h(collection));
        sb.append("\n            |}\n        ");
        return m.u(sb.toString());
    }
}
