package J1;

import N1.q;
import N1.r;
import com.bumptech.glide.load.data.d;
import java.io.File;
import java.util.List;

public final class e implements h, d {

    /* renamed from: a  reason: collision with root package name */
    public final List f2971a;

    /* renamed from: b  reason: collision with root package name */
    public final i f2972b;

    /* renamed from: c  reason: collision with root package name */
    public final g f2973c;

    /* renamed from: d  reason: collision with root package name */
    public int f2974d = -1;

    /* renamed from: e  reason: collision with root package name */
    public H1.e f2975e;

    /* renamed from: f  reason: collision with root package name */
    public List f2976f;

    /* renamed from: g  reason: collision with root package name */
    public int f2977g;

    /* renamed from: h  reason: collision with root package name */
    public volatile q f2978h;

    /* renamed from: i  reason: collision with root package name */
    public File f2979i;

    public e(List list, i iVar, g gVar) {
        this.f2971a = list;
        this.f2972b = iVar;
        this.f2973c = gVar;
    }

    public final boolean b() {
        while (true) {
            List list = this.f2976f;
            boolean z9 = false;
            if (list == null || this.f2977g >= list.size()) {
                int i6 = this.f2974d + 1;
                this.f2974d = i6;
                if (i6 >= this.f2971a.size()) {
                    return false;
                }
                H1.e eVar = (H1.e) this.f2971a.get(this.f2974d);
                i iVar = this.f2972b;
                File j = iVar.f2989h.a().j(new f(eVar, iVar.f2994n));
                this.f2979i = j;
                if (j != null) {
                    this.f2975e = eVar;
                    this.f2976f = this.f2972b.f2984c.b().g(j);
                    this.f2977g = 0;
                }
            } else {
                this.f2978h = null;
                while (!z9 && this.f2977g < this.f2976f.size()) {
                    List list2 = this.f2976f;
                    int i9 = this.f2977g;
                    this.f2977g = i9 + 1;
                    File file = this.f2979i;
                    i iVar2 = this.f2972b;
                    this.f2978h = ((r) list2.get(i9)).b(file, iVar2.f2986e, iVar2.f2987f, iVar2.f2990i);
                    if (!(this.f2978h == null || this.f2972b.c(this.f2978h.f4238c.a()) == null)) {
                        this.f2978h.f4238c.g(this.f2972b.f2995o, this);
                        z9 = true;
                    }
                }
                return z9;
            }
        }
    }

    public final void c(Exception exc) {
        this.f2973c.c(this.f2975e, exc, this.f2978h.f4238c, 3);
    }

    public final void cancel() {
        q qVar = this.f2978h;
        if (qVar != null) {
            qVar.f4238c.cancel();
        }
    }

    public final void d(Object obj) {
        this.f2973c.a(this.f2975e, obj, this.f2978h.f4238c, 3, this.f2975e);
    }
}
