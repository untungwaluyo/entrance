package f0;

import H7.r;
import I4.w;
import L7.d;
import N7.j;
import V7.l;
import java.io.Serializable;
import java.util.Iterator;

/* renamed from: f0.l  reason: case insensitive filesystem */
public final class C0905l extends j implements l {

    /* renamed from: e  reason: collision with root package name */
    public Object f16058e;

    /* renamed from: f  reason: collision with root package name */
    public Serializable f16059f;

    /* renamed from: g  reason: collision with root package name */
    public Object f16060g;

    /* renamed from: h  reason: collision with root package name */
    public Object f16061h;

    /* renamed from: i  reason: collision with root package name */
    public Iterator f16062i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public int f16063k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ M f16064l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ w f16065m;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0905l(M m4, w wVar, d dVar) {
        super(1, dVar);
        this.f16064l = m4;
        this.f16065m = wVar;
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: kotlin.jvm.internal.t} */
    /* JADX WARNING: type inference failed for: r10v5, types: [java.lang.Object, java.io.Serializable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00d7 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00fd A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00fe  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r14) {
        /*
            r13 = this;
            M7.a r0 = M7.a.f4149a
            int r1 = r13.f16063k
            I4.w r2 = r13.f16065m
            r3 = 4
            r4 = 3
            r5 = 2
            f0.M r6 = r13.f16064l
            r7 = 1
            r8 = 0
            if (r1 == 0) goto L_0x0063
            if (r1 == r7) goto L_0x004f
            if (r1 == r5) goto L_0x0039
            if (r1 == r4) goto L_0x0028
            if (r1 != r3) goto L_0x0020
            int r0 = r13.j
            java.lang.Object r1 = r13.f16058e
            com.bumptech.glide.c.p(r14)
            goto L_0x0100
        L_0x0020:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0028:
            java.lang.Object r1 = r13.f16060g
            n8.a r1 = (n8.C1469a) r1
            java.io.Serializable r2 = r13.f16059f
            kotlin.jvm.internal.t r2 = (kotlin.jvm.internal.t) r2
            java.lang.Object r4 = r13.f16058e
            kotlin.jvm.internal.q r4 = (kotlin.jvm.internal.q) r4
            com.bumptech.glide.c.p(r14)
            goto L_0x00da
        L_0x0039:
            java.util.Iterator r1 = r13.f16062i
            java.lang.Object r9 = r13.f16061h
            f0.k r9 = (f0.C0904k) r9
            java.lang.Object r10 = r13.f16060g
            kotlin.jvm.internal.t r10 = (kotlin.jvm.internal.t) r10
            java.io.Serializable r11 = r13.f16059f
            kotlin.jvm.internal.q r11 = (kotlin.jvm.internal.q) r11
            java.lang.Object r12 = r13.f16058e
            n8.a r12 = (n8.C1469a) r12
            com.bumptech.glide.c.p(r14)
            goto L_0x009f
        L_0x004f:
            java.lang.Object r1 = r13.f16061h
            kotlin.jvm.internal.t r1 = (kotlin.jvm.internal.t) r1
            java.lang.Object r9 = r13.f16060g
            kotlin.jvm.internal.t r9 = (kotlin.jvm.internal.t) r9
            java.io.Serializable r10 = r13.f16059f
            kotlin.jvm.internal.q r10 = (kotlin.jvm.internal.q) r10
            java.lang.Object r11 = r13.f16058e
            n8.a r11 = (n8.C1469a) r11
            com.bumptech.glide.c.p(r14)
            goto L_0x0086
        L_0x0063:
            com.bumptech.glide.c.p(r14)
            n8.d r11 = n8.C1473e.a()
            kotlin.jvm.internal.q r10 = new kotlin.jvm.internal.q
            r10.<init>()
            kotlin.jvm.internal.t r1 = new kotlin.jvm.internal.t
            r1.<init>()
            r13.f16058e = r11
            r13.f16059f = r10
            r13.f16060g = r1
            r13.f16061h = r1
            r13.f16063k = r7
            java.lang.Object r14 = f0.M.g(r6, r7, r13)
            if (r14 != r0) goto L_0x0085
            return r0
        L_0x0085:
            r9 = r1
        L_0x0086:
            f0.c r14 = (f0.C0896c) r14
            java.lang.Object r14 = r14.f16028b
            r1.f20330a = r14
            f0.k r14 = new f0.k
            r14.<init>(r11, r10, r9, r6)
            java.lang.Object r1 = r2.f2685d
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L_0x00c2
            java.util.Iterator r1 = r1.iterator()
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r14
        L_0x009f:
            boolean r14 = r1.hasNext()
            if (r14 == 0) goto L_0x00be
            java.lang.Object r14 = r1.next()
            V7.p r14 = (V7.p) r14
            r13.f16058e = r12
            r13.f16059f = r11
            r13.f16060g = r10
            r13.f16061h = r9
            r13.f16062i = r1
            r13.f16063k = r5
            java.lang.Object r14 = r14.invoke(r9, r13)
            if (r14 != r0) goto L_0x009f
            return r0
        L_0x00be:
            r9 = r10
            r10 = r11
            r1 = r12
            goto L_0x00c3
        L_0x00c2:
            r1 = r11
        L_0x00c3:
            r2.f2685d = r8
            r13.f16058e = r10
            r13.f16059f = r9
            r13.f16060g = r1
            r13.f16061h = r8
            r13.f16062i = r8
            r13.f16063k = r4
            java.lang.Object r14 = r1.b(r13)
            if (r14 != r0) goto L_0x00d8
            return r0
        L_0x00d8:
            r2 = r9
            r4 = r10
        L_0x00da:
            r4.f20327a = r7     // Catch:{ all -> 0x010c }
            r1.a(r8)
            java.lang.Object r1 = r2.f20330a
            if (r1 == 0) goto L_0x00e8
            int r14 = r1.hashCode()
            goto L_0x00e9
        L_0x00e8:
            r14 = 0
        L_0x00e9:
            f0.W r2 = r6.h()
            r13.f16058e = r1
            r13.f16059f = r8
            r13.f16060g = r8
            r13.j = r14
            r13.f16063k = r3
            java.lang.Integer r2 = r2.a()
            if (r2 != r0) goto L_0x00fe
            return r0
        L_0x00fe:
            r0 = r14
            r14 = r2
        L_0x0100:
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            f0.c r2 = new f0.c
            r2.<init>(r1, r0, r14)
            return r2
        L_0x010c:
            r14 = move-exception
            r1.a(r8)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.C0905l.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj) {
        return new C0905l(this.f16064l, this.f16065m, (d) obj).g(r.f2055a);
    }
}
