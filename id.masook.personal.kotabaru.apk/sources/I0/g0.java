package I0;

import H7.r;
import L7.d;
import L7.i;
import L8.h;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import com.google.android.gms.internal.measurement.C0540e2;
import f8.C0966w;
import i8.C1137h;

public final class g0 extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2302e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f2303f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ q0 f2304g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int[] f2305h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String[] f2306i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g0(q0 q0Var, int[] iArr, String[] strArr, d dVar) {
        super(2, dVar);
        this.f2304g = q0Var;
        this.f2305h = iArr;
        this.f2306i = strArr;
    }

    public final d d(d dVar, Object obj) {
        g0 g0Var = new g0(this.f2304g, this.f2305h, this.f2306i, dVar);
        g0Var.f2303f = obj;
        return g0Var;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [kotlin.jvm.internal.t, java.lang.Object] */
    public final Object g(Object obj) {
        C1137h hVar;
        C1137h hVar2;
        Object obj2 = a.f4149a;
        int i6 = this.f2302e;
        int[] iArr = this.f2305h;
        q0 q0Var = this.f2304g;
        if (i6 == 0) {
            c.p(obj);
            hVar = (C1137h) this.f2303f;
            if (q0Var.f2390h.l(iArr)) {
                L l5 = q0Var.f2383a;
                this.f2303f = hVar;
                this.f2302e = 1;
                Object p5 = C0540e2.p(l5, false, this);
                if (p5 == obj2) {
                    return obj2;
                }
                Object obj3 = p5;
                hVar2 = hVar;
                obj = obj3;
            }
            ? obj4 = new Object();
            h hVar3 = q0Var.f2391i;
            f0 f0Var = new f0(obj4, hVar, this.f2306i, iArr);
            this.f2303f = null;
            this.f2302e = 3;
            hVar3.w(f0Var, this);
            return obj2;
        } else if (i6 == 1) {
            hVar2 = (C1137h) this.f2303f;
            c.p(obj);
        } else if (i6 == 2) {
            hVar2 = (C1137h) this.f2303f;
            c.p(obj);
            hVar = hVar2;
            ? obj42 = new Object();
            h hVar32 = q0Var.f2391i;
            f0 f0Var2 = new f0(obj42, hVar, this.f2306i, iArr);
            this.f2303f = null;
            this.f2302e = 3;
            hVar32.w(f0Var2, this);
            return obj2;
        } else if (i6 != 3) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            try {
                c.p(obj);
                throw new RuntimeException();
            } catch (Throwable th) {
                q0Var.f2390h.m(iArr);
                throw th;
            }
        }
        d0 d0Var = new d0(q0Var, (d) null);
        this.f2303f = hVar2;
        this.f2302e = 2;
        if (C0966w.z((i) obj, d0Var, this) == obj2) {
            return obj2;
        }
        hVar = hVar2;
        ? obj422 = new Object();
        h hVar322 = q0Var.f2391i;
        f0 f0Var22 = new f0(obj422, hVar, this.f2306i, iArr);
        this.f2303f = null;
        this.f2302e = 3;
        hVar322.w(f0Var22, this);
        return obj2;
    }

    public final Object invoke(Object obj, Object obj2) {
        ((g0) d((d) obj2, (C1137h) obj)).g(r.f2055a);
        return a.f4149a;
    }
}
