package com.bumptech.glide;

import H1.j;
import H1.k;
import J1.l;
import N1.r;
import N1.s;
import N1.t;
import N1.u;
import U.d;
import V1.c;
import V2.n;
import Y1.a;
import Y1.b;
import Y1.e;
import b3.B;
import b3.C0334A;
import com.bumptech.glide.load.data.g;
import com.bumptech.glide.load.data.h;
import d2.f;
import e2.C0863a;
import e2.C0865c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import y1.C1867d;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final u f9248a;

    /* renamed from: b  reason: collision with root package name */
    public final C1867d f9249b;

    /* renamed from: c  reason: collision with root package name */
    public final n f9250c;

    /* renamed from: d  reason: collision with root package name */
    public final e f9251d;

    /* renamed from: e  reason: collision with root package name */
    public final h f9252e;

    /* renamed from: f  reason: collision with root package name */
    public final c f9253f;

    /* renamed from: g  reason: collision with root package name */
    public final c f9254g;

    /* renamed from: h  reason: collision with root package name */
    public final n f9255h = new n(2);

    /* renamed from: i  reason: collision with root package name */
    public final b f9256i = new b();
    public final C.c j;

    public i() {
        C.c cVar = new C.c(new d(20), (C0863a) new C0334A(21), (C0865c) new B(21));
        this.j = cVar;
        this.f9248a = new u(cVar);
        this.f9249b = new C1867d(18);
        this.f9250c = new n(3);
        this.f9251d = new e(0);
        this.f9252e = new h();
        this.f9253f = new c(0);
        this.f9254g = new c(1);
        List<String> asList = Arrays.asList(new String[]{"Animation", "Bitmap", "BitmapDrawable"});
        ArrayList arrayList = new ArrayList(asList.size());
        arrayList.add("legacy_prepend_all");
        for (String add : asList) {
            arrayList.add(add);
        }
        arrayList.add("legacy_append");
        n nVar = this.f9250c;
        synchronized (nVar) {
            try {
                ArrayList arrayList2 = new ArrayList((ArrayList) nVar.f5930b);
                ((ArrayList) nVar.f5930b).clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ArrayList) nVar.f5930b).add((String) it.next());
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (!arrayList.contains(str)) {
                        ((ArrayList) nVar.f5930b).add(str);
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final void a(Class cls, H1.b bVar) {
        C1867d dVar = this.f9249b;
        synchronized (dVar) {
            ((ArrayList) dVar.f24375b).add(new a(cls, bVar));
        }
    }

    public final void b(Class cls, k kVar) {
        e eVar = this.f9251d;
        synchronized (eVar) {
            eVar.f6456a.add(new Y1.d(cls, kVar));
        }
    }

    public final void c(Class cls, Class cls2, s sVar) {
        u uVar = this.f9248a;
        synchronized (uVar) {
            uVar.f4240a.a(cls, cls2, sVar);
            ((HashMap) uVar.f4241b.f24375b).clear();
        }
    }

    public final void d(String str, Class cls, Class cls2, j jVar) {
        n nVar = this.f9250c;
        synchronized (nVar) {
            nVar.i(str).add(new Y1.c(cls, cls2, jVar));
        }
    }

    public final ArrayList e(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList;
        boolean z9;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.f9250c.j(cls, cls2).iterator();
        while (it.hasNext()) {
            Class cls4 = (Class) it.next();
            Iterator it2 = this.f9253f.b(cls4, cls3).iterator();
            while (true) {
                if (it2.hasNext()) {
                    Class cls5 = (Class) it2.next();
                    n nVar = this.f9250c;
                    synchronized (nVar) {
                        arrayList = new ArrayList();
                        Iterator it3 = ((ArrayList) nVar.f5930b).iterator();
                        while (it3.hasNext()) {
                            List<Y1.c> list = (List) ((HashMap) nVar.f5931c).get((String) it3.next());
                            if (list != null) {
                                for (Y1.c cVar : list) {
                                    if (!cVar.f6451a.isAssignableFrom(cls) || !cls4.isAssignableFrom(cVar.f6452b)) {
                                        z9 = false;
                                    } else {
                                        z9 = true;
                                    }
                                    if (z9) {
                                        arrayList.add(cVar.f6453c);
                                    }
                                }
                            }
                        }
                    }
                    arrayList2.add(new l(cls, cls4, cls5, arrayList, this.f9253f.a(cls4, cls5), this.j));
                }
            }
            while (true) {
            }
        }
        return arrayList2;
    }

    public final ArrayList f() {
        ArrayList arrayList;
        c cVar = this.f9254g;
        synchronized (cVar) {
            arrayList = cVar.f5900a;
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new RuntimeException("Failed to find image header parser.");
    }

    public final List g(Object obj) {
        List list;
        u uVar = this.f9248a;
        uVar.getClass();
        Class<?> cls = obj.getClass();
        synchronized (uVar) {
            t tVar = (t) ((HashMap) uVar.f4241b.f24375b).get(cls);
            if (tVar == null) {
                list = null;
            } else {
                list = tVar.f4239a;
            }
            if (list == null) {
                list = Collections.unmodifiableList(uVar.f4240a.c(cls));
                if (((t) ((HashMap) uVar.f4241b.f24375b).put(cls, new t(list))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (!list.isEmpty()) {
            int size = list.size();
            List emptyList = Collections.emptyList();
            boolean z9 = true;
            for (int i6 = 0; i6 < size; i6++) {
                r rVar = (r) list.get(i6);
                if (rVar.a(obj)) {
                    if (z9) {
                        emptyList = new ArrayList(size - i6);
                        z9 = false;
                    }
                    emptyList.add(rVar);
                }
            }
            if (!emptyList.isEmpty()) {
                return emptyList;
            }
            throw new RuntimeException("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + obj);
        }
        throw new RuntimeException("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
    }

    public final g h(Object obj) {
        g b9;
        h hVar = this.f9252e;
        synchronized (hVar) {
            try {
                f.b(obj);
                com.bumptech.glide.load.data.f fVar = (com.bumptech.glide.load.data.f) ((HashMap) hVar.f9285b).get(obj.getClass());
                if (fVar == null) {
                    Iterator it = ((HashMap) hVar.f9285b).values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        com.bumptech.glide.load.data.f fVar2 = (com.bumptech.glide.load.data.f) it.next();
                        if (fVar2.a().isAssignableFrom(obj.getClass())) {
                            fVar = fVar2;
                            break;
                        }
                    }
                }
                if (fVar == null) {
                    fVar = h.f9283c;
                }
                b9 = fVar.b(obj);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return b9;
    }

    public final void i(H1.d dVar) {
        c cVar = this.f9254g;
        synchronized (cVar) {
            cVar.f5900a.add(dVar);
        }
    }

    public final void j(com.bumptech.glide.load.data.f fVar) {
        h hVar = this.f9252e;
        synchronized (hVar) {
            ((HashMap) hVar.f9285b).put(fVar.a(), fVar);
        }
    }

    public final void k(Class cls, Class cls2, V1.a aVar) {
        c cVar = this.f9253f;
        synchronized (cVar) {
            cVar.f5900a.add(new V1.b(cls, cls2, aVar));
        }
    }
}
