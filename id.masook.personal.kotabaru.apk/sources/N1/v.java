package N1;

import C.c;
import com.bumptech.glide.g;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import d2.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class v implements e, d {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f4242a;

    /* renamed from: b  reason: collision with root package name */
    public final c f4243b;

    /* renamed from: c  reason: collision with root package name */
    public int f4244c;

    /* renamed from: d  reason: collision with root package name */
    public g f4245d;

    /* renamed from: e  reason: collision with root package name */
    public d f4246e;

    /* renamed from: f  reason: collision with root package name */
    public List f4247f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f4248g;

    public v(ArrayList arrayList, c cVar) {
        this.f4243b = cVar;
        if (!arrayList.isEmpty()) {
            this.f4242a = arrayList;
            this.f4244c = 0;
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    public final Class a() {
        return ((e) this.f4242a.get(0)).a();
    }

    public final void b() {
        List list = this.f4247f;
        if (list != null) {
            this.f4243b.A(list);
        }
        this.f4247f = null;
        Iterator it = this.f4242a.iterator();
        while (it.hasNext()) {
            ((e) it.next()).b();
        }
    }

    public final void c(Exception exc) {
        List list = this.f4247f;
        f.c(list, "Argument must not be null");
        list.add(exc);
        e();
    }

    public final void cancel() {
        this.f4248g = true;
        Iterator it = this.f4242a.iterator();
        while (it.hasNext()) {
            ((e) it.next()).cancel();
        }
    }

    public final void d(Object obj) {
        if (obj != null) {
            this.f4246e.d(obj);
        } else {
            e();
        }
    }

    public final void e() {
        if (!this.f4248g) {
            if (this.f4244c < this.f4242a.size() - 1) {
                this.f4244c++;
                g(this.f4245d, this.f4246e);
                return;
            }
            f.b(this.f4247f);
            this.f4246e.c(new J1.v("Fetch failed", new ArrayList(this.f4247f)));
        }
    }

    public final int f() {
        return ((e) this.f4242a.get(0)).f();
    }

    public final void g(g gVar, d dVar) {
        this.f4245d = gVar;
        this.f4246e = dVar;
        this.f4247f = (List) this.f4243b.j();
        ((e) this.f4242a.get(this.f4244c)).g(gVar, this);
        if (this.f4248g) {
            cancel();
        }
    }
}
