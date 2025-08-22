package d1;

import A6.f;
import H7.r;
import I4.C0095i;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import c1.G;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import f8.Z;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.k;

/* renamed from: d1.A  reason: case insensitive filesystem */
public final class C0831A extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f15552e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ E f15553f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0831A(E e9, d dVar) {
        super(2, dVar);
        this.f15553f = e9;
    }

    public final d d(d dVar, Object obj) {
        return new C0831A(this.f15553f, dVar);
    }

    public final Object g(Object obj) {
        Object obj2;
        a aVar = a.f4149a;
        int i6 = this.f15552e;
        E e9 = this.f15553f;
        if (i6 == 0) {
            c.p(obj);
            Z z9 = e9.f15576m;
            z zVar = new z(e9, (d) null);
            this.f15552e = 1;
            obj = C0966w.z(z9, zVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (t e10) {
                obj2 = new x(e10.f15643a);
            } catch (CancellationException unused) {
                obj2 = new v();
            } catch (Throwable unused2) {
                int i9 = F.f15577a;
                G.b().getClass();
                obj2 = new v();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj2 = (y) obj;
        Object s3 = e9.f15572h.s(new f(new C0095i(obj2, e9, 1), 7));
        k.e(s3, "workDatabase.runInTransa…          }\n            )");
        return s3;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0831A) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
