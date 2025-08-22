package b4;

import A1.c;
import B4.b;
import B5.d;
import I4.m;
import X0.l;
import io.sentry.hints.i;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

public final class e implements c {

    /* renamed from: h  reason: collision with root package name */
    public static final m f8856h = new m(1);

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f8857a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f8858b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f8859c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final HashSet f8860d = new HashSet();

    /* renamed from: e  reason: collision with root package name */
    public final j f8861e;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicReference f8862f = new AtomicReference();

    /* renamed from: g  reason: collision with root package name */
    public final i f8863g;

    /* JADX WARNING: Can't wrap try/catch for region: R(3:22|23|65) */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        r10.remove();
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:22:0x00b2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(java.util.ArrayList r9, java.util.ArrayList r10, io.sentry.hints.i r11) {
        /*
            r8 = this;
            r0 = 0
            r1 = 1
            c4.k r2 = c4.C0458k.f9105a
            r8.<init>()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r8.f8857a = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r8.f8858b = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r8.f8859c = r2
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r8.f8860d = r2
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            r2.<init>()
            r8.f8862f = r2
            b4.j r2 = new b4.j
            r2.<init>()
            r8.f8861e = r2
            r8.f8863g = r11
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.Class<b4.j> r3 = b4.j.class
            r4 = 2
            java.lang.Class[] r4 = new java.lang.Class[r4]
            java.lang.Class<y4.c> r5 = y4.C1884c.class
            r4[r0] = r5
            java.lang.Class<y4.b> r5 = y4.C1883b.class
            r4[r1] = r5
            b4.b r2 = b4.C0406b.c(r2, r3, r4)
            r11.add(r2)
            java.lang.Class<b4.e> r2 = b4.e.class
            java.lang.Class[] r3 = new java.lang.Class[r0]
            b4.b r2 = b4.C0406b.c(r8, r2, r3)
            r11.add(r2)
            java.util.Iterator r10 = r10.iterator()
        L_0x005b:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L_0x006d
            java.lang.Object r2 = r10.next()
            b4.b r2 = (b4.C0406b) r2
            if (r2 == 0) goto L_0x005b
            r11.add(r2)
            goto L_0x005b
        L_0x006d:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r9 = r9.iterator()
        L_0x0076:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L_0x0084
            java.lang.Object r2 = r9.next()
            r10.add(r2)
            goto L_0x0076
        L_0x0084:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            monitor-enter(r8)
            java.util.Iterator r10 = r10.iterator()     // Catch:{ all -> 0x00af }
        L_0x008e:
            boolean r2 = r10.hasNext()     // Catch:{ all -> 0x00af }
            if (r2 == 0) goto L_0x00b6
            java.lang.Object r2 = r10.next()     // Catch:{ all -> 0x00af }
            B4.b r2 = (B4.b) r2     // Catch:{ all -> 0x00af }
            java.lang.Object r2 = r2.get()     // Catch:{ k -> 0x00b2 }
            com.google.firebase.components.ComponentRegistrar r2 = (com.google.firebase.components.ComponentRegistrar) r2     // Catch:{ k -> 0x00b2 }
            if (r2 == 0) goto L_0x008e
            io.sentry.hints.i r3 = r8.f8863g     // Catch:{ k -> 0x00b2 }
            java.util.List r2 = r3.y(r2)     // Catch:{ k -> 0x00b2 }
            r11.addAll(r2)     // Catch:{ k -> 0x00b2 }
            r10.remove()     // Catch:{ k -> 0x00b2 }
            goto L_0x008e
        L_0x00af:
            r9 = move-exception
            goto L_0x0170
        L_0x00b2:
            r10.remove()     // Catch:{ all -> 0x00af }
            goto L_0x008e
        L_0x00b6:
            java.util.Iterator r10 = r11.iterator()     // Catch:{ all -> 0x00af }
        L_0x00ba:
            boolean r2 = r10.hasNext()     // Catch:{ all -> 0x00af }
            if (r2 == 0) goto L_0x00f9
            java.lang.Object r2 = r10.next()     // Catch:{ all -> 0x00af }
            b4.b r2 = (b4.C0406b) r2     // Catch:{ all -> 0x00af }
            java.util.Set r2 = r2.f8850b     // Catch:{ all -> 0x00af }
            java.lang.Object[] r2 = r2.toArray()     // Catch:{ all -> 0x00af }
            int r3 = r2.length     // Catch:{ all -> 0x00af }
            r4 = 0
        L_0x00ce:
            if (r4 >= r3) goto L_0x00ba
            r5 = r2[r4]     // Catch:{ all -> 0x00af }
            java.lang.String r6 = r5.toString()     // Catch:{ all -> 0x00af }
            java.lang.String r7 = "kotlinx.coroutines.CoroutineDispatcher"
            boolean r6 = r6.contains(r7)     // Catch:{ all -> 0x00af }
            if (r6 == 0) goto L_0x00f7
            java.util.HashSet r6 = r8.f8860d     // Catch:{ all -> 0x00af }
            java.lang.String r7 = r5.toString()     // Catch:{ all -> 0x00af }
            boolean r6 = r6.contains(r7)     // Catch:{ all -> 0x00af }
            if (r6 == 0) goto L_0x00ee
            r10.remove()     // Catch:{ all -> 0x00af }
            goto L_0x00ba
        L_0x00ee:
            java.util.HashSet r6 = r8.f8860d     // Catch:{ all -> 0x00af }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x00af }
            r6.add(r5)     // Catch:{ all -> 0x00af }
        L_0x00f7:
            int r4 = r4 + r1
            goto L_0x00ce
        L_0x00f9:
            java.util.HashMap r10 = r8.f8857a     // Catch:{ all -> 0x00af }
            boolean r10 = r10.isEmpty()     // Catch:{ all -> 0x00af }
            if (r10 == 0) goto L_0x0105
            O3.b.j(r11)     // Catch:{ all -> 0x00af }
            goto L_0x0116
        L_0x0105:
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ all -> 0x00af }
            java.util.HashMap r0 = r8.f8857a     // Catch:{ all -> 0x00af }
            java.util.Set r0 = r0.keySet()     // Catch:{ all -> 0x00af }
            r10.<init>(r0)     // Catch:{ all -> 0x00af }
            r10.addAll(r11)     // Catch:{ all -> 0x00af }
            O3.b.j(r10)     // Catch:{ all -> 0x00af }
        L_0x0116:
            java.util.Iterator r10 = r11.iterator()     // Catch:{ all -> 0x00af }
        L_0x011a:
            boolean r0 = r10.hasNext()     // Catch:{ all -> 0x00af }
            if (r0 == 0) goto L_0x0136
            java.lang.Object r0 = r10.next()     // Catch:{ all -> 0x00af }
            b4.b r0 = (b4.C0406b) r0     // Catch:{ all -> 0x00af }
            b4.l r2 = new b4.l     // Catch:{ all -> 0x00af }
            V3.c r3 = new V3.c     // Catch:{ all -> 0x00af }
            r3.<init>(r8, r0, r1)     // Catch:{ all -> 0x00af }
            r2.<init>(r3)     // Catch:{ all -> 0x00af }
            java.util.HashMap r3 = r8.f8857a     // Catch:{ all -> 0x00af }
            r3.put(r0, r2)     // Catch:{ all -> 0x00af }
            goto L_0x011a
        L_0x0136:
            java.util.ArrayList r10 = r8.i(r11)     // Catch:{ all -> 0x00af }
            r9.addAll(r10)     // Catch:{ all -> 0x00af }
            java.util.ArrayList r10 = r8.j()     // Catch:{ all -> 0x00af }
            r9.addAll(r10)     // Catch:{ all -> 0x00af }
            r8.h()     // Catch:{ all -> 0x00af }
            monitor-exit(r8)     // Catch:{ all -> 0x00af }
            java.util.Iterator r9 = r9.iterator()
        L_0x014c:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x015c
            java.lang.Object r10 = r9.next()
            java.lang.Runnable r10 = (java.lang.Runnable) r10
            r10.run()
            goto L_0x014c
        L_0x015c:
            java.util.concurrent.atomic.AtomicReference r9 = r8.f8862f
            java.lang.Object r9 = r9.get()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            if (r9 == 0) goto L_0x016f
            java.util.HashMap r10 = r8.f8857a
            boolean r9 = r9.booleanValue()
            r8.g(r10, r9)
        L_0x016f:
            return
        L_0x0170:
            monitor-exit(r8)     // Catch:{ all -> 0x00af }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.e.<init>(java.util.ArrayList, java.util.ArrayList, io.sentry.hints.i):void");
    }

    public final Object a(Class cls) {
        return e(p.a(cls));
    }

    public final n b(p pVar) {
        b f9 = f(pVar);
        if (f9 == null) {
            return new n(n.f8880c, n.f8881d);
        }
        if (f9 instanceof n) {
            return (n) f9;
        }
        return new n((l) null, f9);
    }

    public final b c(Class cls) {
        return f(p.a(cls));
    }

    public final Set d(p pVar) {
        b bVar;
        synchronized (this) {
            bVar = (m) this.f8859c.get(pVar);
            if (bVar == null) {
                bVar = f8856h;
            }
        }
        return (Set) bVar.get();
    }

    public final Object e(p pVar) {
        b f9 = f(pVar);
        if (f9 == null) {
            return null;
        }
        return f9.get();
    }

    public final synchronized b f(p pVar) {
        Q2.e.d(pVar, "Null interface requested.");
        return (b) this.f8858b.get(pVar);
    }

    public final void g(HashMap hashMap, boolean z9) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            b bVar = (b) entry.getValue();
            int i6 = ((C0406b) entry.getKey()).f8852d;
            if (i6 == 1 || (i6 == 2 && z9)) {
                bVar.get();
            }
        }
        j jVar = this.f8861e;
        synchronized (jVar) {
            arrayDeque = jVar.f8873b;
            if (arrayDeque != null) {
                jVar.f8873b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw c.f(it);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r5v2, types: [java.lang.Object, b4.m] */
    public final void h() {
        boolean z9;
        for (C0406b bVar : this.f8857a.keySet()) {
            Iterator it = bVar.f8851c.iterator();
            while (true) {
                if (it.hasNext()) {
                    h hVar = (h) it.next();
                    if (hVar.f8870b == 2) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    p pVar = hVar.f8869a;
                    if (z9) {
                        HashMap hashMap = this.f8859c;
                        if (!hashMap.containsKey(pVar)) {
                            Set emptySet = Collections.emptySet();
                            ? obj = new Object();
                            obj.f8879b = null;
                            obj.f8878a = Collections.newSetFromMap(new ConcurrentHashMap());
                            obj.f8878a.addAll(emptySet);
                            hashMap.put(pVar, obj);
                        }
                    }
                    HashMap hashMap2 = this.f8858b;
                    if (hashMap2.containsKey(pVar)) {
                        continue;
                    } else {
                        int i6 = hVar.f8870b;
                        if (i6 == 1) {
                            throw new RuntimeException("Unsatisfied dependency for component " + bVar + ": " + pVar);
                        } else if (i6 != 2) {
                            hashMap2.put(pVar, new n(n.f8880c, n.f8881d));
                        }
                    }
                }
            }
        }
    }

    public final ArrayList i(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0406b bVar = (C0406b) it.next();
            if (bVar.f8853e == 0) {
                b bVar2 = (b) this.f8857a.get(bVar);
                for (p pVar : bVar.f8850b) {
                    HashMap hashMap = this.f8858b;
                    if (!hashMap.containsKey(pVar)) {
                        hashMap.put(pVar, bVar2);
                    } else {
                        arrayList2.add(new d((Object) (n) ((b) hashMap.get(pVar)), (Object) bVar2, 9));
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX WARNING: type inference failed for: r5v1, types: [java.lang.Object, b4.m] */
    public final ArrayList j() {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f8857a.entrySet()) {
            C0406b bVar = (C0406b) entry.getKey();
            if (bVar.f8853e != 0) {
                b bVar2 = (b) entry.getValue();
                for (p pVar : bVar.f8850b) {
                    if (!hashMap.containsKey(pVar)) {
                        hashMap.put(pVar, new HashSet());
                    }
                    ((Set) hashMap.get(pVar)).add(bVar2);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            Object key = entry2.getKey();
            HashMap hashMap2 = this.f8859c;
            if (!hashMap2.containsKey(key)) {
                ? obj = new Object();
                obj.f8879b = null;
                obj.f8878a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.f8878a.addAll((Set) ((Collection) entry2.getValue()));
                hashMap2.put((p) entry2.getKey(), obj);
            } else {
                m mVar = (m) hashMap2.get(entry2.getKey());
                for (b dVar : (Set) entry2.getValue()) {
                    arrayList.add(new d((Object) mVar, (Object) dVar, 10));
                }
            }
        }
        return arrayList;
    }
}
