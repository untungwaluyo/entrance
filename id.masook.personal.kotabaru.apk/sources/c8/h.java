package c8;

import I7.s;
import V3.b;
import V7.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import v7.C1806a;
import w.C1807a;

public abstract class h extends C1806a {
    public static f q(f fVar) {
        if (fVar instanceof C0464a) {
            return fVar;
        }
        return new C0464a(fVar);
    }

    public static String r(f fVar, String str) {
        k.f(fVar, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("");
        int i6 = 0;
        for (Object next : fVar) {
            i6++;
            if (i6 > 1) {
                sb.append(str);
            }
            C1807a.a(sb, next, (l) null);
        }
        sb.append("");
        return sb.toString();
    }

    public static List s(f fVar) {
        Iterator it = fVar.iterator();
        if (!it.hasNext()) {
            return s.f2836a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return b.F(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
