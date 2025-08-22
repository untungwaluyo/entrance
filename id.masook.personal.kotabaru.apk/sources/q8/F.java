package Q8;

import K5.h;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public final class F {

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f4888a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4889b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4890c;

    /* renamed from: d  reason: collision with root package name */
    public A[] f4891d;

    static {
        new ConcurrentHashMap();
    }

    public static Object[] d(List list) {
        int size = list.size();
        if (size == 0) {
            C c9 = C.f4884a;
            return new Object[]{c9, c9};
        } else if (size != 1) {
            y yVar = new y(list);
            return new Object[]{yVar, yVar};
        } else {
            return new Object[]{list.get(0), list.get(1)};
        }
    }

    public static h e(List list, boolean z9, boolean z10) {
        if (!z9 || !z10) {
            int size = list.size();
            if (size >= 2 && (list.get(0) instanceof D)) {
                D d9 = (D) list.get(0);
                if (d9.f4886b == null && d9.f4885a == null) {
                    h e9 = e(list.subList(2, size), z9, z10);
                    d9.f4885a = (H) e9.f3555b;
                    d9.f4886b = (G) e9.f3556c;
                    return new h((Object) d9, (Object) d9, 19);
                }
            }
            Object[] d10 = d(list);
            if (z9) {
                return new h((Object) null, (Object) (G) d10[1], 19);
            }
            if (z10) {
                return new h((Object) (H) d10[0], (Object) null, 19);
            }
            return new h((Object) (H) d10[0], (Object) (G) d10[1], 19);
        }
        throw new IllegalStateException("Builder has created neither a printer nor a parser");
    }

    public final void a(H h5, G g5) {
        this.f4888a.add(h5);
        this.f4888a.add(g5);
        this.f4889b = this.f4889b;
        this.f4890c = this.f4890c;
    }

    public final void b(int i6) {
        A a3 = new A(i6, this.f4891d);
        a(a3, a3);
        this.f4891d[i6] = a3;
    }

    public final void c(String str) {
        Object obj;
        Object obj2;
        E e9 = new E(str);
        if (this.f4888a.size() > 0) {
            ArrayList arrayList = this.f4888a;
            obj = arrayList.get(arrayList.size() - 2);
            ArrayList arrayList2 = this.f4888a;
            obj2 = arrayList2.get(arrayList2.size() - 1);
        } else {
            obj = null;
            obj2 = null;
        }
        if (obj == null || obj2 == null || obj != obj2 || !(obj instanceof A)) {
            throw new IllegalStateException("No field to apply suffix to");
        }
        A a3 = new A((A) obj, e9);
        ArrayList arrayList3 = this.f4888a;
        arrayList3.set(arrayList3.size() - 2, a3);
        ArrayList arrayList4 = this.f4888a;
        arrayList4.set(arrayList4.size() - 1, a3);
        this.f4891d[a3.f4881a] = a3;
    }
}
