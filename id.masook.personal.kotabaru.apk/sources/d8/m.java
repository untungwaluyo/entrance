package d8;

import I7.l;
import I7.n;
import I7.o;
import I7.s;
import V3.b;
import c8.h;
import c8.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import v7.C1806a;
import w.C1807a;

public abstract class m extends C1807a {
    public static String s(String str) {
        k.f(str, "<this>");
        return h.r(new i(new l(str, 4), new K5.k("    ", 2)), "\n");
    }

    public static String t(String str) {
        List list;
        int i6;
        Comparable comparable;
        int i9;
        String str2;
        k.f(str, "<this>");
        d dVar = new d(str);
        if (!dVar.hasNext()) {
            list = s.f2836a;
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
        ArrayList arrayList2 = new ArrayList();
        for (Object next2 : list) {
            if (!l.N((String) next2)) {
                arrayList2.add(next2);
            }
        }
        ArrayList arrayList3 = new ArrayList(o.L(arrayList2));
        Iterator it = arrayList2.iterator();
        while (true) {
            i6 = 0;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            int length = str3.length();
            while (true) {
                if (i6 >= length) {
                    i6 = -1;
                    break;
                } else if (!C1806a.j(str3.charAt(i6))) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 == -1) {
                i6 = str3.length();
            }
            arrayList3.add(Integer.valueOf(i6));
        }
        Iterator it2 = arrayList3.iterator();
        if (!it2.hasNext()) {
            comparable = null;
        } else {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        }
        Integer num = (Integer) comparable;
        if (num != null) {
            i9 = num.intValue();
        } else {
            i9 = 0;
        }
        int length2 = str.length();
        list.size();
        int s3 = b.s(list);
        ArrayList arrayList4 = new ArrayList();
        for (Object next3 : list) {
            int i10 = i6 + 1;
            if (i6 >= 0) {
                String str4 = (String) next3;
                if ((i6 == 0 || i6 == s3) && l.N(str4)) {
                    str2 = null;
                } else {
                    str2 = l.F(i9, str4);
                }
                if (str2 != null) {
                    arrayList4.add(str2);
                }
                i6 = i10;
            } else {
                b.K();
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder(length2);
        n.Z(arrayList4, sb, "\n", "", "", "...", (V7.l) null);
        return sb.toString();
    }

    public static String u(String str) {
        List list;
        k.f(str, "<this>");
        if (!l.N("|")) {
            d dVar = new d(str);
            if (!dVar.hasNext()) {
                list = s.f2836a;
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
            int length = str.length();
            list.size();
            int s3 = b.s(list);
            ArrayList arrayList2 = new ArrayList();
            int i6 = 0;
            for (Object next2 : list) {
                int i9 = i6 + 1;
                String str2 = null;
                if (i6 >= 0) {
                    String str3 = (String) next2;
                    if (!(i6 == 0 || i6 == s3) || !l.N(str3)) {
                        int length2 = str3.length();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= length2) {
                                i10 = -1;
                                break;
                            } else if (!C1806a.j(str3.charAt(i10))) {
                                break;
                            } else {
                                i10++;
                            }
                        }
                        if (i10 != -1 && s.z(i10, str3, "|", false)) {
                            str2 = str3.substring("|".length() + i10);
                            k.e(str2, "substring(...)");
                        }
                        if (str2 == null) {
                            str2 = str3;
                        }
                    }
                    if (str2 != null) {
                        arrayList2.add(str2);
                    }
                    i6 = i9;
                } else {
                    b.K();
                    throw null;
                }
            }
            StringBuilder sb = new StringBuilder(length);
            n.Z(arrayList2, sb, "\n", "", "", "...", (V7.l) null);
            return sb.toString();
        }
        throw new IllegalArgumentException("marginPrefix must be non-blank string.");
    }
}
