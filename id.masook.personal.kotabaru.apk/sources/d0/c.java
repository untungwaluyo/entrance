package D0;

import E0.f;
import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import android.net.Uri;
import f8.C0964u;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f601e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ d f602f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Uri f603g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(d dVar, Uri uri, d dVar2) {
        super(2, dVar2);
        this.f602f = dVar;
        this.f603g = uri;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f602f, this.f603g, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f601e;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            f fVar = this.f602f.f604a;
            this.f601e = 1;
            if (fVar.i(this.f603g, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            com.bumptech.glide.c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
