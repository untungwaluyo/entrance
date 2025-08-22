package d1;

import M7.a;
import N7.j;
import V7.r;
import c1.G;
import com.bumptech.glide.c;
import f8.C0966w;

public final class k extends j implements r {

    /* renamed from: e  reason: collision with root package name */
    public int f15614e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ long f15615f;

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f15614e;
        if (i6 == 0) {
            c.p(obj);
            long j = this.f15615f;
            G b9 = G.b();
            int i9 = m.f15619b;
            b9.getClass();
            long min = Math.min(j * ((long) 30000), m.f15618a);
            this.f15614e = 1;
            if (C0966w.g(min, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boolean.TRUE;
    }
}
