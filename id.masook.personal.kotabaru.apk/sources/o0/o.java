package O0;

import G.h;
import I7.n;
import R0.a;
import R0.c;
import V3.b;
import android.support.v4.media.session.i;
import d8.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.k;
import v7.C1806a;

public abstract class o {
    public static final List a(c cVar) {
        int b9 = C1806a.b(cVar, "id");
        int b10 = C1806a.b(cVar, "seq");
        int b11 = C1806a.b(cVar, "from");
        int b12 = C1806a.b(cVar, "to");
        J7.c g5 = b.g();
        while (cVar.e0()) {
            g5.add(new n((int) cVar.getLong(b9), (int) cVar.getLong(b10), cVar.m(b11), cVar.m(b12)));
        }
        return n.k0(b.c(g5));
    }

    public static final r b(a aVar, String str, boolean z9) {
        Throwable th;
        String str2;
        String str3 = str;
        c C2 = aVar.C("PRAGMA index_xinfo(`" + str3 + "`)");
        try {
            int b9 = C1806a.b(C2, "seqno");
            int b10 = C1806a.b(C2, "cid");
            int b11 = C1806a.b(C2, "name");
            int b12 = C1806a.b(C2, "desc");
            if (!(b9 == -1 || b10 == -1 || b11 == -1)) {
                if (b12 != -1) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    while (C2.e0()) {
                        if (((int) C2.getLong(b10)) >= 0) {
                            int i6 = (int) C2.getLong(b9);
                            String m4 = C2.m(b11);
                            if (C2.getLong(b12) > 0) {
                                str2 = "DESC";
                            } else {
                                str2 = "ASC";
                            }
                            linkedHashMap.put(Integer.valueOf(i6), m4);
                            linkedHashMap2.put(Integer.valueOf(i6), str2);
                        }
                    }
                    List<Map.Entry> l02 = n.l0(linkedHashMap.entrySet(), new h(5));
                    ArrayList arrayList = new ArrayList(I7.o.L(l02));
                    for (Map.Entry value : l02) {
                        arrayList.add((String) value.getValue());
                    }
                    List p02 = n.p0(arrayList);
                    List<Map.Entry> l03 = n.l0(linkedHashMap2.entrySet(), new h(6));
                    ArrayList arrayList2 = new ArrayList(I7.o.L(l03));
                    for (Map.Entry value2 : l03) {
                        arrayList2.add((String) value2.getValue());
                    }
                    r rVar = new r(str3, z9, p02, n.p0(arrayList2));
                    i.i(C2, (Throwable) null);
                    return rVar;
                }
            }
            i.i(C2, (Throwable) null);
            return null;
        } catch (Throwable th2) {
            Throwable th3 = th2;
            i.i(C2, th);
            throw th3;
        }
    }

    public static final int findAffinity(String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        k.e(upperCase, "toUpperCase(...)");
        if (l.D(upperCase, "INT", false)) {
            return 3;
        }
        if (l.D(upperCase, "CHAR", false) || l.D(upperCase, "CLOB", false) || l.D(upperCase, "TEXT", false)) {
            return 2;
        }
        if (l.D(upperCase, "BLOB", false)) {
            return 5;
        }
        if (l.D(upperCase, "REAL", false) || l.D(upperCase, "FLOA", false) || l.D(upperCase, "DOUB", false)) {
            return 4;
        }
        return 1;
    }
}
