package f0;

import H7.r;
import L7.d;
import N7.j;
import V7.p;

/* renamed from: f0.D  reason: case insensitive filesystem */
public final class C0886D extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public Object f15952e;

    /* renamed from: f  reason: collision with root package name */
    public int f15953f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ boolean f15954g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ M f15955h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f15956i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0886D(M m4, int i6, d dVar) {
        super(2, dVar);
        this.f15955h = m4;
        this.f15956i = i6;
    }

    public final d d(d dVar, Object obj) {
        C0886D d9 = new C0886D(this.f15955h, this.f15956i, dVar);
        d9.f15954g = ((Boolean) obj).booleanValue();
        return d9;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r7) {
        /*
            r6 = this;
            M7.a r0 = M7.a.f4149a
            int r1 = r6.f15953f
            f0.M r2 = r6.f15955h
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0022
            if (r1 == r4) goto L_0x001c
            if (r1 != r3) goto L_0x0014
            java.lang.Object r0 = r6.f15952e
            com.bumptech.glide.c.p(r7)
            goto L_0x0045
        L_0x0014:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x001c:
            boolean r1 = r6.f15954g
            com.bumptech.glide.c.p(r7)
            goto L_0x0032
        L_0x0022:
            com.bumptech.glide.c.p(r7)
            boolean r1 = r6.f15954g
            r6.f15954g = r1
            r6.f15953f = r4
            java.lang.Object r7 = r2.j(r6)
            if (r7 != r0) goto L_0x0032
            return r0
        L_0x0032:
            if (r1 == 0) goto L_0x004c
            f0.W r1 = r2.h()
            r6.f15952e = r7
            r6.f15953f = r3
            java.lang.Integer r1 = r1.a()
            if (r1 != r0) goto L_0x0043
            return r0
        L_0x0043:
            r0 = r7
            r7 = r1
        L_0x0045:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            goto L_0x0051
        L_0x004c:
            int r0 = r6.f15956i
            r5 = r0
            r0 = r7
            r7 = r5
        L_0x0051:
            f0.c r1 = new f0.c
            if (r0 == 0) goto L_0x005a
            int r2 = r0.hashCode()
            goto L_0x005b
        L_0x005a:
            r2 = 0
        L_0x005b:
            r1.<init>(r0, r2, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.C0886D.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C0886D) d((d) obj2, bool)).g(r.f2055a);
    }
}
