package I7;

import H7.r;
import L7.d;
import N7.i;
import V7.p;
import c8.g;
import java.util.Iterator;

public final class B extends i implements p {

    /* renamed from: c  reason: collision with root package name */
    public Object f2806c;

    /* renamed from: d  reason: collision with root package name */
    public Iterator f2807d;

    /* renamed from: e  reason: collision with root package name */
    public int f2808e;

    /* renamed from: f  reason: collision with root package name */
    public int f2809f;

    /* renamed from: g  reason: collision with root package name */
    public int f2810g;

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ d f2811h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f2812i;
    public final /* synthetic */ int j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ Iterator f2813k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ boolean f2814l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public B(int i6, int i9, Iterator it, boolean z9, d dVar) {
        super(dVar);
        this.f2812i = i6;
        this.j = i9;
        this.f2813k = it;
        this.f2814l = z9;
    }

    public final d d(d dVar, Object obj) {
        B b9 = new B(this.f2812i, this.j, this.f2813k, this.f2814l, dVar);
        b9.f2811h = (d) obj;
        return b9;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00de  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            L7.d r1 = r0.f2811h
            c8.g r1 = (c8.g) r1
            M7.a r2 = M7.a.f4149a
            int r3 = r0.f2810g
            r4 = 1
            r5 = 5
            r6 = 4
            r7 = 3
            r8 = 2
            boolean r9 = r0.f2814l
            int r10 = r0.j
            int r11 = r0.f2812i
            r12 = 0
            if (r3 == 0) goto L_0x0074
            if (r3 == r4) goto L_0x005a
            if (r3 == r8) goto L_0x0055
            if (r3 == r7) goto L_0x0043
            if (r3 == r6) goto L_0x0033
            if (r3 != r5) goto L_0x002b
            java.lang.Object r1 = r0.f2806c
            I7.A r1 = (I7.A) r1
        L_0x0026:
            com.bumptech.glide.c.p(r18)
            goto L_0x0184
        L_0x002b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0033:
            int r3 = r0.f2809f
            int r4 = r0.f2808e
            java.lang.Object r7 = r0.f2806c
            I7.A r7 = (I7.A) r7
            com.bumptech.glide.c.p(r18)
            r7.b(r10)
            goto L_0x014d
        L_0x0043:
            int r3 = r0.f2809f
            int r8 = r0.f2808e
            java.util.Iterator r13 = r0.f2807d
            java.lang.Object r14 = r0.f2806c
            I7.A r14 = (I7.A) r14
            com.bumptech.glide.c.p(r18)
            r14.b(r10)
            goto L_0x00d8
        L_0x0055:
            java.lang.Object r1 = r0.f2806c
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            goto L_0x0026
        L_0x005a:
            int r3 = r0.f2809f
            int r5 = r0.f2808e
            java.util.Iterator r6 = r0.f2807d
            java.lang.Object r7 = r0.f2806c
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            com.bumptech.glide.c.p(r18)
            if (r9 == 0) goto L_0x006d
            r7.clear()
            goto L_0x0072
        L_0x006d:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r11)
        L_0x0072:
            r13 = r3
            goto L_0x008c
        L_0x0074:
            com.bumptech.glide.c.p(r18)
            r3 = 1024(0x400, float:1.435E-42)
            if (r11 <= r3) goto L_0x007c
            goto L_0x007d
        L_0x007c:
            r3 = r11
        L_0x007d:
            int r13 = r10 - r11
            java.util.Iterator r14 = r0.f2813k
            r15 = 0
            if (r13 < 0) goto L_0x00ca
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r3)
            r5 = r3
            r6 = r14
            r3 = 0
        L_0x008c:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x00b4
            java.lang.Object r9 = r6.next()
            if (r3 <= 0) goto L_0x009b
            int r3 = r3 + -1
            goto L_0x008c
        L_0x009b:
            r7.add(r9)
            int r9 = r7.size()
            if (r9 != r11) goto L_0x008c
            r0.f2811h = r1
            r0.f2806c = r7
            r0.f2807d = r6
            r0.f2808e = r5
            r0.f2809f = r13
            r0.f2810g = r4
            r1.b(r7, r0)
            return r2
        L_0x00b4:
            boolean r3 = r7.isEmpty()
            if (r3 != 0) goto L_0x0184
            r0.f2811h = r12
            r0.f2806c = r12
            r0.f2807d = r12
            r0.f2808e = r5
            r0.f2809f = r13
            r0.f2810g = r8
            r1.b(r7, r0)
            return r2
        L_0x00ca:
            I7.A r8 = new I7.A
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r8.<init>(r15, r5)
            r16 = r8
            r8 = r3
            r3 = r13
            r13 = r14
            r14 = r16
        L_0x00d8:
            boolean r5 = r13.hasNext()
            if (r5 == 0) goto L_0x014b
            java.lang.Object r5 = r13.next()
            int r15 = r14.a()
            int r6 = r14.f2803b
            if (r15 == r6) goto L_0x0143
            int r15 = r14.f2804c
            int r12 = r14.f2805d
            int r15 = r15 + r12
            int r15 = r15 % r6
            java.lang.Object[] r7 = r14.f2802a
            r7[r15] = r5
            int r12 = r12 + 1
            r14.f2805d = r12
            int r5 = r14.a()
            if (r5 != r6) goto L_0x0125
            int r5 = r14.f2805d
            if (r5 >= r11) goto L_0x0129
            int r5 = r6 >> 1
            int r6 = r6 + r5
            int r6 = r6 + r4
            if (r6 <= r11) goto L_0x0109
            r6 = r11
        L_0x0109:
            int r5 = r14.f2804c
            if (r5 != 0) goto L_0x0117
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r7, r6)
            java.lang.String r6 = "copyOf(...)"
            kotlin.jvm.internal.k.e(r5, r6)
            goto L_0x011d
        L_0x0117:
            java.lang.Object[] r5 = new java.lang.Object[r6]
            java.lang.Object[] r5 = r14.toArray(r5)
        L_0x011d:
            I7.A r6 = new I7.A
            int r7 = r14.f2805d
            r6.<init>(r7, r5)
            r14 = r6
        L_0x0125:
            r6 = 4
            r7 = 3
            r12 = 0
            goto L_0x00d8
        L_0x0129:
            if (r9 == 0) goto L_0x012d
            r4 = r14
            goto L_0x0132
        L_0x012d:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r14)
        L_0x0132:
            r0.f2811h = r1
            r0.f2806c = r14
            r0.f2807d = r13
            r0.f2808e = r8
            r0.f2809f = r3
            r5 = 3
            r0.f2810g = r5
            r1.b(r4, r0)
            return r2
        L_0x0143:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "ring buffer is full"
            r1.<init>(r2)
            throw r1
        L_0x014b:
            r4 = r8
            r7 = r14
        L_0x014d:
            int r5 = r7.f2805d
            if (r5 <= r10) goto L_0x016c
            if (r9 == 0) goto L_0x0155
            r5 = r7
            goto L_0x015a
        L_0x0155:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r7)
        L_0x015a:
            r0.f2811h = r1
            r0.f2806c = r7
            r6 = 0
            r0.f2807d = r6
            r0.f2808e = r4
            r0.f2809f = r3
            r3 = 4
            r0.f2810g = r3
            r1.b(r5, r0)
            return r2
        L_0x016c:
            r6 = 0
            boolean r5 = r7.isEmpty()
            if (r5 != 0) goto L_0x0184
            r0.f2811h = r6
            r0.f2806c = r6
            r0.f2807d = r6
            r0.f2808e = r4
            r0.f2809f = r3
            r3 = 5
            r0.f2810g = r3
            r1.b(r7, r0)
            return r2
        L_0x0184:
            H7.r r1 = H7.r.f2055a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I7.B.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((B) d((d) obj2, (g) obj)).g(r.f2055a);
    }
}
