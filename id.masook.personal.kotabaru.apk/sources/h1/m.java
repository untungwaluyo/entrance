package h1;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.q;
import com.bumptech.glide.c;
import i8.C1137h;
import kotlin.jvm.internal.k;

public final class m extends j implements q {

    /* renamed from: e  reason: collision with root package name */
    public int f16893e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ C1137h f16894f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ Object[] f16895g;

    /* JADX WARNING: type inference failed for: r0v0, types: [N7.j, h1.m] */
    public final Object a(Object obj, Object obj2, Object obj3) {
        ? jVar = new j(3, (d) obj3);
        jVar.f16894f = (C1137h) obj;
        jVar.f16895g = (Object[]) obj2;
        return jVar.g(r.f2055a);
    }

    public final Object g(Object obj) {
        C1028c cVar;
        C1028c cVar2;
        a aVar = a.f4149a;
        int i6 = this.f16893e;
        if (i6 == 0) {
            c.p(obj);
            C1137h hVar = this.f16894f;
            C1028c[] cVarArr = (C1028c[]) this.f16895g;
            int length = cVarArr.length;
            int i9 = 0;
            while (true) {
                cVar = C1026a.f16871a;
                if (i9 >= length) {
                    cVar2 = null;
                    break;
                }
                cVar2 = cVarArr[i9];
                if (!k.a(cVar2, cVar)) {
                    break;
                }
                i9++;
            }
            if (cVar2 != null) {
                cVar = cVar2;
            }
            this.f16893e = 1;
            if (hVar.c(cVar, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return r.f2055a;
    }
}
