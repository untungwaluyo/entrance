package N1;

import C.c;
import G1.b;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public final class x {

    /* renamed from: e  reason: collision with root package name */
    public static final C0146c f4252e = new C0146c(6);

    /* renamed from: f  reason: collision with root package name */
    public static final B f4253f = new B(2);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f4254a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final C0146c f4255b;

    /* renamed from: c  reason: collision with root package name */
    public final HashSet f4256c = new HashSet();

    /* renamed from: d  reason: collision with root package name */
    public final c f4257d;

    public x(c cVar) {
        C0146c cVar2 = f4252e;
        this.f4257d = cVar;
        this.f4255b = cVar2;
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 111 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void a(java.lang.Class r2, java.lang.Class r3, N1.s r4) {
        /*
            r1 = this;
            monitor-enter(r1)
            N1.w r0 = new N1.w     // Catch:{ all -> 0x0013 }
            r0.<init>(r2, r3, r4)     // Catch:{ all -> 0x0013 }
            java.util.ArrayList r2 = r1.f4254a     // Catch:{ all -> 0x0013 }
            int r3 = r2.size()     // Catch:{ all -> 0x0013 }
            r2.add(r3, r0)     // Catch:{ all -> 0x0013 }
            monitor-exit(r1)
            return
        L_0x0011:
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            throw r2
        L_0x0013:
            r2 = move-exception
            goto L_0x0011
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.x.a(java.lang.Class, java.lang.Class, N1.s):void");
    }

    public final synchronized r b(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f4254a.iterator();
            boolean z9 = false;
            while (true) {
                boolean z10 = true;
                if (!it.hasNext()) {
                    break;
                }
                w wVar = (w) it.next();
                if (this.f4256c.contains(wVar)) {
                    z9 = true;
                } else {
                    if (!wVar.f4249a.isAssignableFrom(cls) || !wVar.f4250b.isAssignableFrom(cls2)) {
                        z10 = false;
                    }
                    if (z10) {
                        this.f4256c.add(wVar);
                        arrayList.add(wVar.f4251c.a(this));
                        this.f4256c.remove(wVar);
                    }
                }
            }
            if (arrayList.size() > 1) {
                C0146c cVar = this.f4255b;
                c cVar2 = this.f4257d;
                cVar.getClass();
                return new C0145b(arrayList, cVar2, 2);
            } else if (arrayList.size() == 1) {
                return (r) arrayList.get(0);
            } else if (z9) {
                return f4253f;
            } else {
                throw new RuntimeException("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
            }
        } catch (Throwable th) {
            this.f4256c.clear();
            throw th;
        }
    }

    public final synchronized ArrayList c(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.f4254a.iterator();
            while (it.hasNext()) {
                w wVar = (w) it.next();
                if (!this.f4256c.contains(wVar)) {
                    if (wVar.f4249a.isAssignableFrom(cls)) {
                        this.f4256c.add(wVar);
                        arrayList.add(wVar.f4251c.a(this));
                        this.f4256c.remove(wVar);
                    }
                }
            }
        } catch (Throwable th) {
            this.f4256c.clear();
            throw th;
        }
        return arrayList;
    }

    public final synchronized ArrayList d(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f4254a.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            if (!arrayList.contains(wVar.f4250b) && wVar.f4249a.isAssignableFrom(cls)) {
                arrayList.add(wVar.f4250b);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList e() {
        ArrayList arrayList;
        boolean z9;
        Class<h> cls = h.class;
        Class<InputStream> cls2 = InputStream.class;
        synchronized (this) {
            arrayList = new ArrayList();
            Iterator it = this.f4254a.iterator();
            while (it.hasNext()) {
                w wVar = (w) it.next();
                if (!wVar.f4249a.isAssignableFrom(cls) || !wVar.f4250b.isAssignableFrom(cls2)) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                if (z9) {
                    it.remove();
                    arrayList.add(wVar.f4251c);
                }
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList f(b bVar) {
        ArrayList e9;
        Class<h> cls = h.class;
        Class<InputStream> cls2 = InputStream.class;
        synchronized (this) {
            e9 = e();
            a(cls, cls2, bVar);
        }
        return e9;
    }
}
