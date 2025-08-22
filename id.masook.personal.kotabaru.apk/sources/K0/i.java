package K0;

import I7.n;
import I7.s;
import R0.a;
import R0.c;
import V3.b;
import d8.d;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.k;
import n8.C1469a;
import n8.C1472d;
import n8.C1473e;

public final class i implements a, C1469a {

    /* renamed from: a  reason: collision with root package name */
    public final a f3301a;

    /* renamed from: b  reason: collision with root package name */
    public final C1469a f3302b;

    /* renamed from: c  reason: collision with root package name */
    public L7.i f3303c;

    /* renamed from: d  reason: collision with root package name */
    public Throwable f3304d;

    public i(a aVar) {
        C1472d a3 = C1473e.a();
        k.f(aVar, "delegate");
        this.f3301a = aVar;
        this.f3302b = a3;
    }

    public final c C(String str) {
        k.f(str, "sql");
        return this.f3301a.C(str);
    }

    public final void a(Object obj) {
        this.f3302b.a((Object) null);
    }

    public final Object b(N7.c cVar) {
        return this.f3302b.b(cVar);
    }

    public final void c(StringBuilder sb) {
        List list;
        if (this.f3303c == null && this.f3304d == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append(10);
            return;
        }
        sb.append("\t\tStatus: Acquired connection");
        sb.append(10);
        L7.i iVar = this.f3303c;
        if (iVar != null) {
            sb.append("\t\tCoroutine: " + iVar);
            sb.append(10);
        }
        Throwable th = this.f3304d;
        if (th != null) {
            sb.append("\t\tAcquired:");
            sb.append(10);
            d dVar = new d(android.support.v4.media.session.i.B(th));
            boolean hasNext = dVar.hasNext();
            List list2 = s.f2836a;
            if (!hasNext) {
                list = list2;
            } else {
                Object next = dVar.next();
                if (!dVar.hasNext()) {
                    list = b.F(next);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(next);
                    while (dVar.hasNext()) {
                        arrayList.add(dVar.next());
                    }
                    list = arrayList;
                }
            }
            int size = list.size() - 1;
            List<String> list3 = list2;
            if (size > 0) {
                if (size == 1) {
                    list3 = b.F(n.c0(list));
                } else {
                    ArrayList arrayList2 = new ArrayList(size);
                    if (list instanceof RandomAccess) {
                        int size2 = list.size();
                        for (int i6 = 1; i6 < size2; i6++) {
                            arrayList2.add(list.get(i6));
                        }
                        list3 = arrayList2;
                    } else {
                        ListIterator listIterator = list.listIterator(1);
                        while (listIterator.hasNext()) {
                            arrayList2.add(listIterator.next());
                        }
                        list3 = arrayList2;
                    }
                }
            }
            for (String str : list3) {
                sb.append("\t\t" + str);
                sb.append(10);
            }
        }
    }

    public final void close() {
        this.f3301a.close();
    }

    public final String toString() {
        return this.f3301a.toString();
    }
}
