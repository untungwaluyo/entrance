package r;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: r.f  reason: case insensitive filesystem */
public class C1666f implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    public C1663c f22651a;

    /* renamed from: b  reason: collision with root package name */
    public C1663c f22652b;

    /* renamed from: c  reason: collision with root package name */
    public final WeakHashMap f22653c = new WeakHashMap();

    /* renamed from: d  reason: collision with root package name */
    public int f22654d = 0;

    public C1663c a(Object obj) {
        C1663c cVar = this.f22651a;
        while (cVar != null && !cVar.f22644a.equals(obj)) {
            cVar = cVar.f22646c;
        }
        return cVar;
    }

    public Object b(Object obj) {
        C1663c a3 = a(obj);
        if (a3 == null) {
            return null;
        }
        this.f22654d--;
        WeakHashMap weakHashMap = this.f22653c;
        if (!weakHashMap.isEmpty()) {
            for (C1665e a7 : weakHashMap.keySet()) {
                a7.a(a3);
            }
        }
        C1663c cVar = a3.f22647d;
        if (cVar != null) {
            cVar.f22646c = a3.f22646c;
        } else {
            this.f22651a = a3.f22646c;
        }
        C1663c cVar2 = a3.f22646c;
        if (cVar2 != null) {
            cVar2.f22647d = cVar;
        } else {
            this.f22652b = cVar;
        }
        a3.f22646c = null;
        a3.f22647d = null;
        return a3.f22645b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0048, code lost:
        if (r3.hasNext() != false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0050, code lost:
        if (((r.C1662b) r7).hasNext() != false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0053, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r7 instanceof r.C1666f
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            r.f r7 = (r.C1666f) r7
            int r1 = r6.f22654d
            int r3 = r7.f22654d
            if (r1 == r3) goto L_0x0013
            return r2
        L_0x0013:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L_0x001b:
            r3 = r1
            r.b r3 = (r.C1662b) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0044
            r4 = r7
            r.b r4 = (r.C1662b) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0044
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L_0x003b
            if (r4 != 0) goto L_0x0043
        L_0x003b:
            if (r3 == 0) goto L_0x001b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x001b
        L_0x0043:
            return r2
        L_0x0044:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L_0x0053
            r.b r7 = (r.C1662b) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L_0x0053
            goto L_0x0054
        L_0x0053:
            r0 = 0
        L_0x0054:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r.C1666f.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i6 = 0;
        while (true) {
            C1662b bVar = (C1662b) it;
            if (!bVar.hasNext()) {
                return i6;
            }
            i6 += ((Map.Entry) bVar.next()).hashCode();
        }
    }

    public final Iterator iterator() {
        C1662b bVar = new C1662b(this.f22651a, this.f22652b, 0);
        this.f22653c.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C1662b bVar = (C1662b) it;
            if (bVar.hasNext()) {
                sb.append(((Map.Entry) bVar.next()).toString());
                if (bVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
