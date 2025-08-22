package f0;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: f0.g  reason: case insensitive filesystem */
public final class C0900g extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public Iterator f16038e;

    /* renamed from: f  reason: collision with root package name */
    public Object f16039f;

    /* renamed from: g  reason: collision with root package name */
    public int f16040g;

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ Object f16041h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ List f16042i;
    public final /* synthetic */ ArrayList j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0900g(List list, ArrayList arrayList, d dVar) {
        super(2, dVar);
        this.f16042i = list;
        this.j = arrayList;
    }

    public final d d(d dVar, Object obj) {
        C0900g gVar = new C0900g(this.f16042i, this.j, dVar);
        gVar.f16041h = obj;
        return gVar;
    }

    public final Object g(Object obj) {
        List list;
        Iterator it;
        int i6 = this.f16040g;
        if (i6 == 0) {
            c.p(obj);
            obj = this.f16041h;
            it = this.f16042i.iterator();
            list = this.j;
        } else if (i6 == 1) {
            Object obj2 = this.f16039f;
            Iterator it2 = this.f16038e;
            List list2 = (List) this.f16041h;
            c.p(obj);
            if (!((Boolean) obj).booleanValue()) {
                obj = obj2;
                it = it2;
                list = list2;
            } else {
                list2.add(new j(1, (d) null));
                this.f16041h = list2;
                this.f16038e = it2;
                this.f16039f = null;
                this.f16040g = 2;
                throw null;
            }
        } else if (i6 == 2) {
            it = this.f16038e;
            list = (List) this.f16041h;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!it.hasNext()) {
            return obj;
        }
        if (it.next() == null) {
            this.f16041h = list;
            this.f16038e = it;
            this.f16039f = obj;
            this.f16040g = 1;
            throw null;
        }
        throw new ClassCastException();
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0900g) d((d) obj2, obj)).g(r.f2055a);
    }
}
