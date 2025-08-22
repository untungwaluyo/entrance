package Q8;

import K5.h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public abstract class u {

    /* renamed from: a  reason: collision with root package name */
    public static h f5000a;

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, Q8.F] */
    /* JADX WARNING: type inference failed for: r2v2, types: [Q8.H, Q8.G, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v14, types: [Q8.H, Q8.G, java.lang.Object] */
    public static h a() {
        D d9;
        List list;
        if (f5000a == null) {
            ? obj = new Object();
            ArrayList arrayList = obj.f4888a;
            if (arrayList == null) {
                obj.f4888a = new ArrayList();
            } else {
                arrayList.clear();
            }
            obj.f4889b = false;
            obj.f4890c = false;
            obj.f4891d = new A[10];
            ? obj2 = new Object();
            obj.a(obj2, obj2);
            obj.b(0);
            obj.c("Y");
            obj.b(1);
            obj.c("M");
            obj.b(2);
            obj.c("W");
            obj.b(3);
            obj.c("D");
            ArrayList arrayList2 = obj.f4888a;
            Object obj3 = null;
            if (arrayList2.size() == 0) {
                ? obj4 = new Object();
                obj.a(obj4, obj4);
            } else {
                int size = arrayList2.size();
                while (true) {
                    int i6 = size - 1;
                    if (i6 < 0) {
                        d9 = null;
                        list = arrayList2;
                        break;
                    } else if (arrayList2.get(i6) instanceof D) {
                        d9 = (D) arrayList2.get(i6);
                        list = arrayList2.subList(size, arrayList2.size());
                        break;
                    } else {
                        size -= 2;
                    }
                }
                if (d9 == null || list.size() != 0) {
                    Object[] d10 = F.d(list);
                    list.clear();
                    H h5 = (H) d10[0];
                    G g5 = (G) d10[1];
                    Object obj5 = new Object();
                    list.add(obj5);
                    list.add(obj5);
                } else {
                    throw new IllegalStateException("Cannot have two adjacent separators");
                }
            }
            obj.b(4);
            obj.c("H");
            obj.b(5);
            obj.c("M");
            obj.b(9);
            obj.c("S");
            h e9 = F.e(obj.f4888a, obj.f4889b, obj.f4890c);
            A[] aArr = obj.f4891d;
            int length = aArr.length;
            int i9 = 0;
            while (i9 < length) {
                A a3 = aArr[i9];
                if (a3 != null) {
                    A[] aArr2 = obj.f4891d;
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    for (A a7 : aArr2) {
                        if (a7 != null && !a3.equals(a7)) {
                            hashSet.add(obj3);
                            hashSet2.add(a7.f4882b);
                        }
                    }
                    B b9 = a3.f4882b;
                    if (b9 != null && b9.f4883a == null) {
                        int i10 = Integer.MAX_VALUE;
                        String str = null;
                        for (String str2 : b9.a()) {
                            if (str2.length() < i10) {
                                i10 = str2.length();
                                str = str2;
                            }
                        }
                        HashSet hashSet3 = new HashSet();
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            B b10 = (B) it.next();
                            if (b10 != null) {
                                for (String str3 : b10.a()) {
                                    if (str3.length() > i10 || (str3.equalsIgnoreCase(str) && !str3.equals(str))) {
                                        hashSet3.add(str3);
                                    }
                                }
                            }
                        }
                        b9.f4883a = (String[]) hashSet3.toArray(new String[hashSet3.size()]);
                    }
                }
                i9++;
                obj3 = null;
            }
            obj.f4891d = (A[]) obj.f4891d.clone();
            f5000a = e9;
        }
        return f5000a;
    }
}
