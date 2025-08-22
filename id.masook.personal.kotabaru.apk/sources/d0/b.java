package D0;

import E0.f;
import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import android.net.Uri;
import android.view.InputEvent;
import com.bumptech.glide.c;
import f8.C0964u;

public final class b extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f597e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ d f598f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Uri f599g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ InputEvent f600h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(d dVar, Uri uri, InputEvent inputEvent, d dVar2) {
        super(2, dVar2);
        this.f598f = dVar;
        this.f599g = uri;
        this.f600h = inputEvent;
    }

    public final d d(d dVar, Object obj) {
        return new b(this.f598f, this.f599g, this.f600h, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f597e;
        if (i6 == 0) {
            c.p(obj);
            f fVar = this.f598f.f604a;
            this.f597e = 1;
            if (fVar.f(this.f599g, this.f600h, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((b) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
