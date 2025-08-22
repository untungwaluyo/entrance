package f0;

import H7.g;
import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;

/* renamed from: f0.B  reason: case insensitive filesystem */
public final class C0884B extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public Throwable f15939e;

    /* renamed from: f  reason: collision with root package name */
    public int f15940f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ boolean f15941g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ M f15942h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f15943i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0884B(M m4, int i6, d dVar) {
        super(2, dVar);
        this.f15942h = m4;
        this.f15943i = i6;
    }

    public final d d(d dVar, Object obj) {
        C0884B b9 = new C0884B(this.f15942h, this.f15943i, dVar);
        b9.f15941g = ((Boolean) obj).booleanValue();
        return b9;
    }

    public final Object g(Object obj) {
        X x;
        boolean z9;
        int i6;
        Throwable th;
        boolean z10;
        a aVar = a.f4149a;
        int i9 = this.f15940f;
        M m4 = this.f15942h;
        if (i9 == 0) {
            c.p(obj);
            z9 = this.f15941g;
            this.f15941g = z9;
            this.f15940f = 1;
            obj = M.g(m4, z9, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i9 == 1) {
            z9 = this.f15941g;
            try {
                c.p(obj);
            } catch (Throwable th2) {
                if (z9) {
                    W h5 = m4.h();
                    this.f15939e = th2;
                    this.f15941g = z9;
                    this.f15940f = 2;
                    Integer a3 = h5.a();
                    if (a3 == aVar) {
                        return aVar;
                    }
                    z10 = z9;
                    th = th2;
                    obj = a3;
                } else {
                    boolean z11 = z9;
                    th = th2;
                    i6 = this.f15943i;
                    z10 = z11;
                }
            }
        } else if (i9 == 2) {
            z10 = this.f15941g;
            th = this.f15939e;
            c.p(obj);
            i6 = ((Number) obj).intValue();
            P p5 = new P(th, i6);
            z9 = z10;
            x = p5;
            return new g(x, Boolean.valueOf(z9));
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        x = (X) obj;
        return new g(x, Boolean.valueOf(z9));
    }

    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C0884B) d((d) obj2, bool)).g(r.f2055a);
    }
}
