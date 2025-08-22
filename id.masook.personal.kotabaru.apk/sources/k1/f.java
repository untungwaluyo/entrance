package K1;

import android.util.Log;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final c f3386a = new c(27);

    /* renamed from: b  reason: collision with root package name */
    public final e f3387b = new e(0);

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f3388c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f3389d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final int f3390e;

    /* renamed from: f  reason: collision with root package name */
    public int f3391f;

    public f(int i6) {
        this.f3390e = i6;
    }

    public final synchronized void a() {
        c(0);
    }

    public final void b(int i6, Class cls) {
        NavigableMap g5 = g(cls);
        Integer num = (Integer) g5.get(Integer.valueOf(i6));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i6 + ", this: " + this);
        } else if (num.intValue() == 1) {
            g5.remove(Integer.valueOf(i6));
        } else {
            g5.put(Integer.valueOf(i6), Integer.valueOf(num.intValue() - 1));
        }
    }

    public final void c(int i6) {
        while (this.f3391f > i6) {
            Object J9 = this.f3386a.J();
            d2.f.b(J9);
            b e9 = e(J9.getClass());
            this.f3391f -= e9.b() * e9.a(J9);
            b(e9.a(J9), J9.getClass());
            if (Log.isLoggable(e9.c(), 2)) {
                e9.a(J9);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0022, code lost:
        if (r0.intValue() <= (r4 * 8)) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.Object d(int r4, java.lang.Class r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.NavigableMap r0 = r3.g(r5)     // Catch:{ all -> 0x0041 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0041 }
            java.lang.Object r0 = r0.ceilingKey(r1)     // Catch:{ all -> 0x0041 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x0041 }
            if (r0 == 0) goto L_0x0043
            int r1 = r3.f3391f     // Catch:{ all -> 0x0041 }
            if (r1 == 0) goto L_0x0024
            int r2 = r3.f3390e     // Catch:{ all -> 0x0041 }
            int r2 = r2 / r1
            r1 = 2
            if (r2 < r1) goto L_0x001c
            goto L_0x0024
        L_0x001c:
            int r1 = r0.intValue()     // Catch:{ all -> 0x0041 }
            int r2 = r4 * 8
            if (r1 > r2) goto L_0x0043
        L_0x0024:
            K1.e r4 = r3.f3387b     // Catch:{ all -> 0x0041 }
            int r0 = r0.intValue()     // Catch:{ all -> 0x0041 }
            java.lang.Object r1 = r4.f2148b     // Catch:{ all -> 0x0041 }
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch:{ all -> 0x0041 }
            java.lang.Object r1 = r1.poll()     // Catch:{ all -> 0x0041 }
            K1.h r1 = (K1.h) r1     // Catch:{ all -> 0x0041 }
            if (r1 != 0) goto L_0x003a
            K1.h r1 = r4.n()     // Catch:{ all -> 0x0041 }
        L_0x003a:
            K1.d r1 = (K1.d) r1     // Catch:{ all -> 0x0041 }
            r1.f3383b = r0     // Catch:{ all -> 0x0041 }
            r1.f3384c = r5     // Catch:{ all -> 0x0041 }
            goto L_0x005b
        L_0x0041:
            r4 = move-exception
            goto L_0x0061
        L_0x0043:
            K1.e r0 = r3.f3387b     // Catch:{ all -> 0x0041 }
            java.lang.Object r1 = r0.f2148b     // Catch:{ all -> 0x0041 }
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch:{ all -> 0x0041 }
            java.lang.Object r1 = r1.poll()     // Catch:{ all -> 0x0041 }
            K1.h r1 = (K1.h) r1     // Catch:{ all -> 0x0041 }
            if (r1 != 0) goto L_0x0055
            K1.h r1 = r0.n()     // Catch:{ all -> 0x0041 }
        L_0x0055:
            K1.d r1 = (K1.d) r1     // Catch:{ all -> 0x0041 }
            r1.f3383b = r4     // Catch:{ all -> 0x0041 }
            r1.f3384c = r5     // Catch:{ all -> 0x0041 }
        L_0x005b:
            java.lang.Object r4 = r3.f(r1, r5)     // Catch:{ all -> 0x0041 }
            monitor-exit(r3)
            return r4
        L_0x0061:
            monitor-exit(r3)     // Catch:{ all -> 0x0041 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.f.d(int, java.lang.Class):java.lang.Object");
    }

    public final b e(Class cls) {
        HashMap hashMap = this.f3389d;
        b bVar = (b) hashMap.get(cls);
        if (bVar == null) {
            if (cls.equals(int[].class)) {
                bVar = new b(1);
            } else if (cls.equals(byte[].class)) {
                bVar = new b(0);
            } else {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            hashMap.put(cls, bVar);
        }
        return bVar;
    }

    public final Object f(d dVar, Class cls) {
        Object obj;
        b e9 = e(cls);
        Object k2 = this.f3386a.k(dVar);
        if (k2 != null) {
            this.f3391f -= e9.b() * e9.a(k2);
            b(e9.a(k2), cls);
        }
        if (k2 != null) {
            return k2;
        }
        Log.isLoggable(e9.c(), 2);
        int i6 = dVar.f3383b;
        switch (e9.f3377a) {
            case 0:
                obj = new byte[i6];
                break;
            default:
                obj = new int[i6];
                break;
        }
        return obj;
    }

    public final NavigableMap g(Class cls) {
        HashMap hashMap = this.f3388c;
        NavigableMap navigableMap = (NavigableMap) hashMap.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        hashMap.put(cls, treeMap);
        return treeMap;
    }

    public final synchronized void h(Object obj) {
        Class<?> cls = obj.getClass();
        b e9 = e(cls);
        int a3 = e9.a(obj);
        int b9 = e9.b() * a3;
        if (b9 <= this.f3390e / 2) {
            e eVar = this.f3387b;
            h hVar = (h) ((ArrayDeque) eVar.f2148b).poll();
            if (hVar == null) {
                hVar = eVar.n();
            }
            d dVar = (d) hVar;
            dVar.f3383b = a3;
            dVar.f3384c = cls;
            this.f3386a.F(dVar, obj);
            NavigableMap g5 = g(cls);
            Integer num = (Integer) g5.get(Integer.valueOf(dVar.f3383b));
            Integer valueOf = Integer.valueOf(dVar.f3383b);
            int i6 = 1;
            if (num != null) {
                i6 = 1 + num.intValue();
            }
            g5.put(valueOf, Integer.valueOf(i6));
            this.f3391f += b9;
            c(this.f3390e);
        }
    }

    public final synchronized void i(int i6) {
        if (i6 >= 40) {
            try {
                a();
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        } else if (i6 >= 20 || i6 == 15) {
            c(this.f3390e / 2);
        }
    }
}
