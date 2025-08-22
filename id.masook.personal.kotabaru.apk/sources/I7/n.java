package I7;

import A1.c;
import V3.b;
import V7.l;
import W7.a;
import a8.C0271a;
import android.support.v4.media.session.h;
import c1.K;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;
import w.C1807a;

public abstract class n extends q {
    public static final int P(y yVar, int i6) {
        if (i6 >= 0 && i6 <= b.s(yVar)) {
            return b.s(yVar) - i6;
        }
        StringBuilder r7 = h.r(i6, "Element index ", " must be in range [");
        r7.append(new C0271a(0, b.s(yVar), 1));
        r7.append("].");
        throw new IndexOutOfBoundsException(r7.toString());
    }

    public static final int Q(y yVar, int i6) {
        if (i6 >= 0 && i6 <= yVar.a()) {
            return yVar.a() - i6;
        }
        StringBuilder r7 = h.r(i6, "Position index ", " must be in range [");
        r7.append(new C0271a(0, yVar.a(), 1));
        r7.append("].");
        throw new IndexOutOfBoundsException(r7.toString());
    }

    public static void R(Iterable iterable, AbstractCollection abstractCollection) {
        k.f(abstractCollection, "<this>");
        k.f(iterable, "elements");
        if (iterable instanceof Collection) {
            abstractCollection.addAll((Collection) iterable);
            return;
        }
        for (Object add : iterable) {
            abstractCollection.add(add);
        }
    }

    public static ArrayList S(ArrayList arrayList) {
        int i6;
        K.e(7, 7);
        int size = arrayList.size();
        int i9 = size / 7;
        if (size % 7 == 0) {
            i6 = 0;
        } else {
            i6 = 1;
        }
        ArrayList arrayList2 = new ArrayList(i9 + i6);
        int i10 = 0;
        while (i10 >= 0 && i10 < size) {
            int i11 = size - i10;
            if (7 <= i11) {
                i11 = 7;
            }
            ArrayList arrayList3 = new ArrayList(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList3.add(arrayList.get(i12 + i10));
            }
            arrayList2.add(arrayList3);
            i10 += 7;
        }
        return arrayList2;
    }

    /* JADX WARNING: type inference failed for: r8v4, types: [L7.d, c8.g, java.lang.Object] */
    public static ArrayList T(List list, int i6, l lVar) {
        r rVar;
        K.e(i6, i6);
        int i9 = 1;
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i10 = size / i6;
            int i11 = 0;
            if (size % i6 == 0) {
                i9 = 0;
            }
            ArrayList arrayList = new ArrayList(i10 + i9);
            e eVar = new e(list);
            while (i11 >= 0 && i11 < size) {
                int i12 = size - i11;
                if (i6 <= i12) {
                    i12 = i6;
                }
                int i13 = i12 + i11;
                O3.b.g(i11, i13, eVar.f2824d.size());
                eVar.f2822b = i11;
                eVar.f2823c = i13 - i11;
                arrayList.add(lVar.invoke(eVar));
                i11 += i6;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        k.f(it, "iterator");
        if (!it.hasNext()) {
            rVar = r.f2835a;
        } else {
            ? obj = new Object();
            B b9 = new B(i6, i6, it, true, obj);
            b9.f2811h = obj;
            obj.f9198d = b9;
            rVar = obj;
        }
        while (rVar.hasNext()) {
            arrayList2.add(lVar.invoke((List) rVar.next()));
        }
        return arrayList2;
    }

    public static boolean U(Iterable iterable, Object obj) {
        int i6;
        k.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            int i9 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i6 = -1;
                    break;
                }
                Object next = it.next();
                if (i9 < 0) {
                    b.K();
                    throw null;
                } else if (k.a(obj, next)) {
                    i6 = i9;
                    break;
                } else {
                    i9++;
                }
            }
        } else {
            i6 = ((List) iterable).indexOf(obj);
        }
        if (i6 >= 0) {
            return true;
        }
        return false;
    }

    public static List V(ArrayList arrayList) {
        return p0(new LinkedHashSet(arrayList));
    }

    public static final boolean W(Iterable iterable, l lVar) {
        Iterator it = iterable.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            if (((Boolean) lVar.invoke(it.next())).booleanValue()) {
                it.remove();
                z9 = true;
            }
        }
        return z9;
    }

    public static ArrayList X(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            if (next != null) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static Object Y(List list) {
        k.f(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static final void Z(Collection collection, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, l lVar) {
        k.f(collection, "<this>");
        sb.append(charSequence2);
        int i6 = 0;
        for (Object next : collection) {
            i6++;
            if (i6 > 1) {
                sb.append(charSequence);
            }
            C1807a.a(sb, next, lVar);
        }
        sb.append(charSequence3);
    }

    public static String b0(Collection collection, String str, String str2, String str3, l lVar, int i6) {
        String str4;
        String str5;
        if ((i6 & 1) != 0) {
            str = ", ";
        }
        String str6 = str;
        if ((i6 & 2) != 0) {
            str4 = "";
        } else {
            str4 = str2;
        }
        if ((i6 & 4) != 0) {
            str5 = "";
        } else {
            str5 = str3;
        }
        if ((i6 & 32) != 0) {
            lVar = null;
        }
        k.f(collection, "<this>");
        StringBuilder sb = new StringBuilder();
        Z(collection, sb, str6, str4, str5, "...", lVar);
        return sb.toString();
    }

    public static Object c0(List list) {
        k.f(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(b.s(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Object d0(ArrayList arrayList) {
        k.f(arrayList, "<this>");
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList.get(arrayList.size() - 1);
    }

    public static Object e0(ArrayList arrayList, Comparator comparator) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    public static ArrayList f0(Object obj, List list) {
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(obj);
        return arrayList;
    }

    public static ArrayList g0(Collection collection, List list) {
        k.f(collection, "<this>");
        k.f(list, "elements");
        ArrayList arrayList = new ArrayList(list.size() + collection.size());
        arrayList.addAll(collection);
        arrayList.addAll(list);
        return arrayList;
    }

    public static void h0(Iterable iterable, l lVar) {
        k.f(iterable, "<this>");
        k.f(lVar, "predicate");
        W(iterable, lVar);
    }

    public static void i0(List list, l lVar) {
        int s3;
        k.f(list, "<this>");
        if (list instanceof RandomAccess) {
            int s9 = b.s(list);
            int i6 = 0;
            if (s9 >= 0) {
                int i9 = 0;
                while (true) {
                    Object obj = list.get(i6);
                    if (!((Boolean) lVar.invoke(obj)).booleanValue()) {
                        if (i9 != i6) {
                            list.set(i9, obj);
                        }
                        i9++;
                    }
                    if (i6 == s9) {
                        break;
                    }
                    i6++;
                }
                i6 = i9;
            }
            if (i6 < list.size() && i6 <= (s3 = b.s(list))) {
                while (true) {
                    list.remove(s3);
                    if (s3 != i6) {
                        s3--;
                    } else {
                        return;
                    }
                }
            }
        } else if (!(list instanceof a) || (list instanceof W7.b)) {
            W(list, lVar);
        } else {
            w.e(list, "kotlin.collections.MutableIterable");
            throw null;
        }
    }

    public static Object j0(AbstractList abstractList) {
        k.f(abstractList, "<this>");
        if (!abstractList.isEmpty()) {
            return abstractList.remove(b.s(abstractList));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static List k0(Iterable iterable) {
        k.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= 1) {
                return p0(iterable);
            }
            Object[] array = collection.toArray(new Comparable[0]);
            Comparable[] comparableArr = (Comparable[]) array;
            k.f(comparableArr, "<this>");
            if (comparableArr.length > 1) {
                Arrays.sort(comparableArr);
            }
            return m.V(array);
        }
        List r02 = r0(iterable);
        q.N(r02);
        return r02;
    }

    public static List l0(Collection collection, Comparator comparator) {
        k.f(collection, "<this>");
        if (collection.size() <= 1) {
            return p0(collection);
        }
        Object[] array = collection.toArray(new Object[0]);
        k.f(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return m.V(array);
    }

    public static List m0(int i6, List list) {
        if (i6 >= 0) {
            s sVar = s.f2836a;
            if (i6 == 0) {
                return sVar;
            }
            if (i6 >= list.size()) {
                return p0(list);
            }
            if (i6 == 1) {
                return b.F(Y(list));
            }
            ArrayList arrayList = new ArrayList(i6);
            int i9 = 0;
            for (Object add : list) {
                arrayList.add(add);
                i9++;
                if (i9 == i6) {
                    break;
                }
            }
            int size = arrayList.size();
            if (size == 0) {
                return sVar;
            }
            if (size != 1) {
                return arrayList;
            }
            return b.F(arrayList.get(0));
        }
        throw new IllegalArgumentException(c.g(i6, "Requested element count ", " is less than zero.").toString());
    }

    public static final void n0(Iterable iterable, AbstractCollection abstractCollection) {
        k.f(iterable, "<this>");
        for (Object add : iterable) {
            abstractCollection.add(add);
        }
    }

    public static int[] o0(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            iArr[i6] = ((Number) it.next()).intValue();
            i6++;
        }
        return iArr;
    }

    public static List p0(Iterable iterable) {
        Object obj;
        k.f(iterable, "<this>");
        boolean z9 = iterable instanceof Collection;
        s sVar = s.f2836a;
        if (z9) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return sVar;
            }
            if (size != 1) {
                return q0(collection);
            }
            if (iterable instanceof List) {
                obj = ((List) iterable).get(0);
            } else {
                obj = collection.iterator().next();
            }
            return b.F(obj);
        }
        List r02 = r0(iterable);
        ArrayList arrayList = (ArrayList) r02;
        int size2 = arrayList.size();
        if (size2 == 0) {
            return sVar;
        }
        if (size2 != 1) {
            return r02;
        }
        return b.F(arrayList.get(0));
    }

    public static ArrayList q0(Collection collection) {
        k.f(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final List r0(Iterable iterable) {
        k.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return q0((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        n0(iterable, arrayList);
        return arrayList;
    }

    public static Set s0(Collection collection) {
        Object obj;
        k.f(collection, "<this>");
        u uVar = u.f2838a;
        int size = collection.size();
        if (size == 0) {
            return uVar;
        }
        if (size != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(w.H(collection.size()));
            n0(collection, linkedHashSet);
            return linkedHashSet;
        }
        if (collection instanceof List) {
            obj = ((List) collection).get(0);
        } else {
            obj = collection.iterator().next();
        }
        Set singleton = Collections.singleton(obj);
        k.e(singleton, "singleton(...)");
        return singleton;
    }
}
