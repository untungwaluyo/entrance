package C;

import java.util.ArrayList;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public p f491a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f492b;

    public static long a(g gVar, long j) {
        p pVar = gVar.f480d;
        if (pVar instanceof k) {
            return j;
        }
        ArrayList arrayList = gVar.f486k;
        int size = arrayList.size();
        long j5 = j;
        for (int i6 = 0; i6 < size; i6++) {
            e eVar = (e) arrayList.get(i6);
            if (eVar instanceof g) {
                g gVar2 = (g) eVar;
                if (gVar2.f480d != pVar) {
                    j5 = Math.min(j5, a(gVar2, ((long) gVar2.f482f) + j));
                }
            }
        }
        if (gVar != pVar.f509i) {
            return j5;
        }
        long j9 = pVar.j();
        g gVar3 = pVar.f508h;
        long j10 = j - j9;
        return Math.min(Math.min(j5, a(gVar3, j10)), j10 - ((long) gVar3.f482f));
    }

    public static long b(g gVar, long j) {
        p pVar = gVar.f480d;
        if (pVar instanceof k) {
            return j;
        }
        ArrayList arrayList = gVar.f486k;
        int size = arrayList.size();
        long j5 = j;
        for (int i6 = 0; i6 < size; i6++) {
            e eVar = (e) arrayList.get(i6);
            if (eVar instanceof g) {
                g gVar2 = (g) eVar;
                if (gVar2.f480d != pVar) {
                    j5 = Math.max(j5, b(gVar2, ((long) gVar2.f482f) + j));
                }
            }
        }
        if (gVar != pVar.f508h) {
            return j5;
        }
        long j9 = pVar.j();
        g gVar3 = pVar.f509i;
        long j10 = j + j9;
        return Math.max(Math.max(j5, b(gVar3, j10)), j10 - ((long) gVar3.f482f));
    }
}
