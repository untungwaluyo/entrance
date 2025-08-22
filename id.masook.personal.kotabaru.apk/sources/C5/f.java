package c5;

import I7.n;
import I7.o;
import V3.b;
import a8.C0271a;
import a8.C0272b;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class f extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ h f9118h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f9119i;
    public final /* synthetic */ ArrayList j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ YearMonth f9120k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ int f9121l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(h hVar, int i6, ArrayList arrayList, YearMonth yearMonth, int i9) {
        super(1);
        this.f9118h = hVar;
        this.f9119i = i6;
        this.j = arrayList;
        this.f9120k = yearMonth;
        this.f9121l = i9;
    }

    public final Object invoke(Object obj) {
        int i6;
        List list = (List) obj;
        k.f(list, "ephemeralMonthWeeks");
        ArrayList q02 = n.q0(list);
        int size = ((List) n.c0(q02)).size();
        h hVar = h.f9132b;
        h hVar2 = this.f9118h;
        if ((size < 7 && hVar2 == h.f9131a) || hVar2 == hVar) {
            List list2 = (List) n.c0(q02);
            C0459a aVar = (C0459a) n.c0(list2);
            C0271a aVar2 = new C0271a(1, 7 - list2.size(), 1);
            ArrayList arrayList = new ArrayList(o.L(aVar2));
            Iterator it = aVar2.iterator();
            while (((C0272b) it).f6753c) {
                LocalDate n5 = aVar.f9108a.plusDays((long) ((C0272b) it).a());
                k.e(n5, "lastDay.date.plusDays(it.toLong())");
                arrayList.add(new C0459a(n5, 3));
                aVar = aVar;
            }
            q02.set(b.s(q02), n.g0(list2, arrayList));
        }
        while (true) {
            int size2 = q02.size();
            int i9 = this.f9119i;
            if (size2 >= i9 || hVar2 != hVar) {
                if (q02.size() != i9) {
                    break;
                }
                i6 = 7;
                if (((List) n.c0(q02)).size() < 7) {
                    if (hVar2 != hVar) {
                        break;
                    }
                } else {
                    break;
                }
            } else {
                i6 = 7;
            }
            C0459a aVar3 = (C0459a) n.c0((List) n.c0(q02));
            C0271a aVar4 = new C0271a(1, i6, 1);
            ArrayList arrayList2 = new ArrayList(o.L(aVar4));
            Iterator it2 = aVar4.iterator();
            while (((C0272b) it2).f6753c) {
                LocalDate n9 = aVar3.f9108a.plusDays((long) ((C0272b) it2).a());
                k.e(n9, "lastDay.date.plusDays(it.toLong())");
                arrayList2.add(new C0459a(n9, 3));
            }
            if (((List) n.c0(q02)).size() < 7) {
                q02.set(b.s(q02), n.m0(7, n.g0((Collection) n.c0(q02), arrayList2)));
            } else {
                q02.add(arrayList2);
            }
        }
        YearMonth yearMonth = this.f9120k;
        ArrayList arrayList3 = this.j;
        return Boolean.valueOf(arrayList3.add(new C0460b(yearMonth, q02, arrayList3.size(), this.f9121l)));
    }
}
