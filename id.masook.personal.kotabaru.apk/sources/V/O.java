package V;

import H7.r;
import L7.d;
import M7.a;
import N7.i;
import V7.p;
import android.view.View;
import android.view.ViewGroup;
import c8.g;
import com.bumptech.glide.c;

public final class O extends i implements p {

    /* renamed from: c  reason: collision with root package name */
    public int f5795c;

    /* renamed from: d  reason: collision with root package name */
    public /* synthetic */ d f5796d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ View f5797e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public O(View view, d dVar) {
        super(dVar);
        this.f5797e = view;
    }

    public final d d(d dVar, Object obj) {
        O o5 = new O(this.f5797e, dVar);
        o5.f5796d = (d) obj;
        return o5;
    }

    public final Object g(Object obj) {
        Object obj2;
        Object obj3 = a.f4149a;
        int i6 = this.f5795c;
        View view = this.f5797e;
        if (i6 != 0) {
            Object obj4 = r.f2055a;
            if (i6 == 1) {
                g gVar = (g) this.f5796d;
                c.p(obj);
                if (view instanceof ViewGroup) {
                    this.f5796d = null;
                    this.f5795c = 2;
                    gVar.getClass();
                    C0211v vVar = new C0211v(new I7.c((ViewGroup) view, 1));
                    if (!vVar.f5884b.hasNext()) {
                        obj2 = obj4;
                    } else {
                        gVar.f9197c = vVar;
                        gVar.f9195a = 2;
                        gVar.f9198d = this;
                        obj2 = obj3;
                    }
                    if (obj2 != obj3) {
                        obj2 = obj4;
                    }
                    if (obj2 == obj3) {
                        return obj3;
                    }
                }
            } else if (i6 == 2) {
                c.p(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj4;
        }
        c.p(obj);
        g gVar2 = (g) this.f5796d;
        this.f5796d = gVar2;
        this.f5795c = 1;
        gVar2.b(view, this);
        return obj3;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((O) d((d) obj2, (g) obj)).g(r.f2055a);
    }
}
