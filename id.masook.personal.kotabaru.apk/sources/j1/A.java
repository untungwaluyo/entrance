package J1;

import H1.e;
import H1.l;
import N1.q;
import N1.r;
import V2.n;
import com.bumptech.glide.i;
import com.bumptech.glide.load.data.d;
import d2.k;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public final class A implements h, d {

    /* renamed from: a  reason: collision with root package name */
    public final k f2939a;

    /* renamed from: b  reason: collision with root package name */
    public final i f2940b;

    /* renamed from: c  reason: collision with root package name */
    public int f2941c;

    /* renamed from: d  reason: collision with root package name */
    public int f2942d = -1;

    /* renamed from: e  reason: collision with root package name */
    public e f2943e;

    /* renamed from: f  reason: collision with root package name */
    public List f2944f;

    /* renamed from: g  reason: collision with root package name */
    public int f2945g;

    /* renamed from: h  reason: collision with root package name */
    public volatile q f2946h;

    /* renamed from: i  reason: collision with root package name */
    public File f2947i;
    public B j;

    public A(i iVar, k kVar) {
        this.f2940b = iVar;
        this.f2939a = kVar;
    }

    public final boolean b() {
        List list;
        ArrayList a3 = this.f2940b.a();
        boolean z9 = false;
        if (a3.isEmpty()) {
            return false;
        }
        i iVar = this.f2940b;
        i b9 = iVar.f2984c.b();
        Class<?> cls = iVar.f2985d.getClass();
        Class cls2 = iVar.f2988g;
        Class cls3 = iVar.f2991k;
        n nVar = b9.f9255h;
        k kVar = (k) ((AtomicReference) nVar.f5930b).getAndSet((Object) null);
        if (kVar == null) {
            kVar = new k(cls, cls2, cls3);
        } else {
            kVar.f15668a = cls;
            kVar.f15669b = cls2;
            kVar.f15670c = cls3;
        }
        synchronized (((u.e) nVar.f5931c)) {
            list = (List) ((u.e) nVar.f5931c).get(kVar);
        }
        ((AtomicReference) nVar.f5930b).set(kVar);
        ArrayList arrayList = list;
        if (list == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = b9.f9248a.a(cls).iterator();
            while (it.hasNext()) {
                Iterator it2 = b9.f9250c.j((Class) it.next(), cls2).iterator();
                while (it2.hasNext()) {
                    Class cls4 = (Class) it2.next();
                    if (!b9.f9253f.b(cls4, cls3).isEmpty() && !arrayList2.contains(cls4)) {
                        arrayList2.add(cls4);
                    }
                }
            }
            b9.f9255h.v(cls, cls2, cls3, Collections.unmodifiableList(arrayList2));
            arrayList = arrayList2;
        }
        if (!arrayList.isEmpty()) {
            while (true) {
                List list2 = this.f2944f;
                if (list2 == null || this.f2945g >= list2.size()) {
                    int i6 = this.f2942d + 1;
                    this.f2942d = i6;
                    if (i6 >= arrayList.size()) {
                        int i9 = this.f2941c + 1;
                        this.f2941c = i9;
                        if (i9 >= a3.size()) {
                            return false;
                        }
                        this.f2942d = 0;
                    }
                    e eVar = (e) a3.get(this.f2941c);
                    Class cls5 = (Class) arrayList.get(this.f2942d);
                    l e9 = this.f2940b.e(cls5);
                    i iVar2 = this.f2940b;
                    this.j = new B(iVar2.f2984c.f9233a, eVar, iVar2.f2994n, iVar2.f2986e, iVar2.f2987f, e9, cls5, iVar2.f2990i);
                    File j5 = iVar2.f2989h.a().j(this.j);
                    this.f2947i = j5;
                    if (j5 != null) {
                        this.f2943e = eVar;
                        this.f2944f = this.f2940b.f2984c.b().g(j5);
                        this.f2945g = 0;
                    }
                } else {
                    this.f2946h = null;
                    while (!z9 && this.f2945g < this.f2944f.size()) {
                        List list3 = this.f2944f;
                        int i10 = this.f2945g;
                        this.f2945g = i10 + 1;
                        File file = this.f2947i;
                        i iVar3 = this.f2940b;
                        this.f2946h = ((r) list3.get(i10)).b(file, iVar3.f2986e, iVar3.f2987f, iVar3.f2990i);
                        if (!(this.f2946h == null || this.f2940b.c(this.f2946h.f4238c.a()) == null)) {
                            this.f2946h.f4238c.g(this.f2940b.f2995o, this);
                            z9 = true;
                        }
                    }
                    return z9;
                }
            }
        } else if (File.class.equals(this.f2940b.f2991k)) {
            return false;
        } else {
            throw new IllegalStateException("Failed to find any load path from " + this.f2940b.f2985d.getClass() + " to " + this.f2940b.f2991k);
        }
    }

    public final void c(Exception exc) {
        this.f2939a.c(this.j, exc, this.f2946h.f4238c, 4);
    }

    public final void cancel() {
        q qVar = this.f2946h;
        if (qVar != null) {
            qVar.f4238c.cancel();
        }
    }

    public final void d(Object obj) {
        this.f2939a.a(this.f2943e, obj, this.f2946h.f4238c, 4, this.j);
    }
}
