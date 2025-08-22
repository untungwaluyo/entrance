package J1;

import F2.h;
import H1.b;
import H1.l;
import N1.q;
import N1.r;
import Y1.a;
import androidx.datastore.preferences.protobuf.Z;
import com.bumptech.glide.e;
import com.bumptech.glide.g;
import d2.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import y1.C1867d;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f2982a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f2983b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public e f2984c;

    /* renamed from: d  reason: collision with root package name */
    public Object f2985d;

    /* renamed from: e  reason: collision with root package name */
    public int f2986e;

    /* renamed from: f  reason: collision with root package name */
    public int f2987f;

    /* renamed from: g  reason: collision with root package name */
    public Class f2988g;

    /* renamed from: h  reason: collision with root package name */
    public h f2989h;

    /* renamed from: i  reason: collision with root package name */
    public H1.h f2990i;
    public c j;

    /* renamed from: k  reason: collision with root package name */
    public Class f2991k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f2992l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2993m;

    /* renamed from: n  reason: collision with root package name */
    public H1.e f2994n;

    /* renamed from: o  reason: collision with root package name */
    public g f2995o;

    /* renamed from: p  reason: collision with root package name */
    public m f2996p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f2997q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f2998r;

    public final ArrayList a() {
        boolean z9 = this.f2993m;
        ArrayList arrayList = this.f2983b;
        if (!z9) {
            this.f2993m = true;
            arrayList.clear();
            ArrayList b9 = b();
            int size = b9.size();
            for (int i6 = 0; i6 < size; i6++) {
                q qVar = (q) b9.get(i6);
                if (!arrayList.contains(qVar.f4236a)) {
                    arrayList.add(qVar.f4236a);
                }
                int i9 = 0;
                while (true) {
                    List list = qVar.f4237b;
                    if (i9 >= list.size()) {
                        break;
                    }
                    if (!arrayList.contains(list.get(i9))) {
                        arrayList.add(list.get(i9));
                    }
                    i9++;
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z9 = this.f2992l;
        ArrayList arrayList = this.f2982a;
        if (!z9) {
            this.f2992l = true;
            arrayList.clear();
            List g5 = this.f2984c.b().g(this.f2985d);
            int size = g5.size();
            for (int i6 = 0; i6 < size; i6++) {
                q b9 = ((r) g5.get(i6)).b(this.f2985d, this.f2986e, this.f2987f, this.f2990i);
                if (b9 != null) {
                    arrayList.add(b9);
                }
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: d2.k} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: d2.k} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: d2.k} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final J1.x c(java.lang.Class r11) {
        /*
            r10 = this;
            com.bumptech.glide.e r0 = r10.f2984c
            com.bumptech.glide.i r0 = r0.b()
            java.lang.Class r7 = r10.f2988g
            java.lang.Class r8 = r10.f2991k
            Y1.b r1 = r0.f9256i
            java.util.concurrent.atomic.AtomicReference r2 = r1.f6450b
            r3 = 0
            java.lang.Object r2 = r2.getAndSet(r3)
            d2.k r2 = (d2.k) r2
            if (r2 != 0) goto L_0x001c
            d2.k r2 = new d2.k
            r2.<init>()
        L_0x001c:
            r2.f15668a = r11
            r2.f15669b = r7
            r2.f15670c = r8
            u.e r4 = r1.f6449a
            monitor-enter(r4)
            u.e r5 = r1.f6449a     // Catch:{ all -> 0x0062 }
            java.lang.Object r5 = r5.get(r2)     // Catch:{ all -> 0x0062 }
            J1.x r5 = (J1.x) r5     // Catch:{ all -> 0x0062 }
            monitor-exit(r4)     // Catch:{ all -> 0x0062 }
            java.util.concurrent.atomic.AtomicReference r1 = r1.f6450b
            r1.set(r2)
            Y1.b r1 = r0.f9256i
            r1.getClass()
            J1.x r1 = Y1.b.f6448c
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x0041
            goto L_0x0061
        L_0x0041:
            if (r5 != 0) goto L_0x0060
            java.util.ArrayList r5 = r0.e(r11, r7, r8)
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto L_0x004e
            goto L_0x005a
        L_0x004e:
            J1.x r9 = new J1.x
            C.c r6 = r0.j
            r1 = r9
            r2 = r11
            r3 = r7
            r4 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            r3 = r9
        L_0x005a:
            Y1.b r0 = r0.f9256i
            r0.a(r11, r7, r8, r3)
            goto L_0x0061
        L_0x0060:
            r3 = r5
        L_0x0061:
            return r3
        L_0x0062:
            r11 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0062 }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: J1.i.c(java.lang.Class):J1.x");
    }

    public final b d(Object obj) {
        b bVar;
        C1867d dVar = this.f2984c.b().f9249b;
        Class<?> cls = obj.getClass();
        synchronized (dVar) {
            Iterator it = ((ArrayList) dVar.f24375b).iterator();
            while (true) {
                if (!it.hasNext()) {
                    bVar = null;
                    break;
                }
                a aVar = (a) it.next();
                if (aVar.f6446a.isAssignableFrom(cls)) {
                    bVar = aVar.f6447b;
                    break;
                }
            }
        }
        if (bVar != null) {
            return bVar;
        }
        Class<?> cls2 = obj.getClass();
        throw new RuntimeException("Failed to find source encoder for data class: " + cls2);
    }

    public final l e(Class cls) {
        l lVar = (l) this.j.get(cls);
        if (lVar == null) {
            Iterator it = ((Z) this.j.entrySet()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    lVar = (l) entry.getValue();
                    break;
                }
            }
        }
        if (lVar != null) {
            return lVar;
        }
        if (!this.j.isEmpty() || !this.f2997q) {
            return P1.c.f4540b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }
}
