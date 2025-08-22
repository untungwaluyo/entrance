package M4;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f0.C0901h;
import f8.C0964u;
import j0.h;
import java.io.IOException;

public final class K extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f3954e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ L f3955f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f3956g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public K(L l5, String str, d dVar) {
        super(2, dVar);
        this.f3955f = l5;
        this.f3956g = str;
    }

    public final d d(d dVar, Object obj) {
        return new K(this.f3955f, this.f3956g, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f3954e;
        if (i6 == 0) {
            c.p(obj);
            C0901h hVar = this.f3955f.f3958b;
            J j = new J(this.f3956g, (d) null);
            this.f3954e = 1;
            if (hVar.a(new h(j, (d) null), this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (IOException e9) {
                e9.toString();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((K) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
