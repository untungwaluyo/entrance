package d2;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class j {

    /* renamed from: a  reason: collision with root package name */
    public final long f15665a;

    /* renamed from: b  reason: collision with root package name */
    public long f15666b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f15667c;

    public /* synthetic */ j(long j, long j5, Comparable comparable) {
        this.f15665a = j;
        this.f15666b = j5;
        this.f15667c = comparable;
    }

    public synchronized Object a(Object obj) {
        Object obj2;
        i iVar = (i) ((LinkedHashMap) this.f15667c).get(obj);
        if (iVar != null) {
            obj2 = iVar.f15663a;
        } else {
            obj2 = null;
        }
        return obj2;
    }

    public int b(Object obj) {
        return 1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004f, code lost:
        return r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.lang.Object d(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            monitor-enter(r7)
            int r0 = r7.b(r9)     // Catch:{ all -> 0x0012 }
            long r1 = (long) r0     // Catch:{ all -> 0x0012 }
            long r3 = r7.f15665a     // Catch:{ all -> 0x0012 }
            r5 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 < 0) goto L_0x0014
            r7.c(r8, r9)     // Catch:{ all -> 0x0012 }
            monitor-exit(r7)
            return r5
        L_0x0012:
            r8 = move-exception
            goto L_0x0050
        L_0x0014:
            if (r9 == 0) goto L_0x001b
            long r3 = r7.f15666b     // Catch:{ all -> 0x0012 }
            long r3 = r3 + r1
            r7.f15666b = r3     // Catch:{ all -> 0x0012 }
        L_0x001b:
            java.lang.Object r1 = r7.f15667c     // Catch:{ all -> 0x0012 }
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch:{ all -> 0x0012 }
            if (r9 != 0) goto L_0x0023
            r2 = r5
            goto L_0x0028
        L_0x0023:
            d2.i r2 = new d2.i     // Catch:{ all -> 0x0012 }
            r2.<init>(r9, r0)     // Catch:{ all -> 0x0012 }
        L_0x0028:
            java.lang.Object r0 = r1.put(r8, r2)     // Catch:{ all -> 0x0012 }
            d2.i r0 = (d2.i) r0     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0045
            long r1 = r7.f15666b     // Catch:{ all -> 0x0012 }
            int r3 = r0.f15664b     // Catch:{ all -> 0x0012 }
            long r3 = (long) r3     // Catch:{ all -> 0x0012 }
            long r1 = r1 - r3
            r7.f15666b = r1     // Catch:{ all -> 0x0012 }
            java.lang.Object r1 = r0.f15663a     // Catch:{ all -> 0x0012 }
            boolean r9 = r1.equals(r9)     // Catch:{ all -> 0x0012 }
            if (r9 != 0) goto L_0x0045
            java.lang.Object r9 = r0.f15663a     // Catch:{ all -> 0x0012 }
            r7.c(r8, r9)     // Catch:{ all -> 0x0012 }
        L_0x0045:
            long r8 = r7.f15665a     // Catch:{ all -> 0x0012 }
            r7.e(r8)     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x004e
            java.lang.Object r5 = r0.f15663a     // Catch:{ all -> 0x0012 }
        L_0x004e:
            monitor-exit(r7)
            return r5
        L_0x0050:
            monitor-exit(r7)     // Catch:{ all -> 0x0012 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.j.d(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public synchronized void e(long j) {
        while (this.f15666b > j) {
            Iterator it = ((LinkedHashMap) this.f15667c).entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            i iVar = (i) entry.getValue();
            this.f15666b -= (long) iVar.f15664b;
            Object key = entry.getKey();
            it.remove();
            c(key, iVar.f15663a);
        }
    }

    public j(long j) {
        this.f15667c = new LinkedHashMap(100, 0.75f, true);
        this.f15665a = j;
    }

    public void c(Object obj, Object obj2) {
    }
}
