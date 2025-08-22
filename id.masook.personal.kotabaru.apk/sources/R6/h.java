package R6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import d6.C0853c;
import f8.C0964u;

public final class h extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f5078e;

    /* renamed from: f  reason: collision with root package name */
    public int f5079f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ i f5080g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f5081h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(i iVar, String str, d dVar) {
        super(2, dVar);
        this.f5080g = iVar;
        this.f5081h = str;
    }

    public final d d(d dVar, Object obj) {
        return new h(this.f5080g, this.f5081h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f5079f;
        i iVar = this.f5080g;
        if (i6 == 0) {
            c.p(obj);
            F f10 = iVar.f5083c;
            C0853c cVar = iVar.f5082b;
            String str = this.f5081h;
            this.f5078e = f10;
            this.f5079f = 1;
            Object b9 = cVar.b(str, this);
            if (b9 == aVar) {
                return aVar;
            }
            f9 = f10;
            obj = b9;
        } else if (i6 == 1) {
            f9 = this.f5078e;
            try {
                c.p(obj);
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        iVar.f5084d.k(Boolean.FALSE);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((h) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
