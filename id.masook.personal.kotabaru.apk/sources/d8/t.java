package d8;

import V7.p;

public final /* synthetic */ class t implements p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15804a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f15805b;

    public /* synthetic */ t(Object obj, int i6) {
        this.f15804a = i6;
        this.f15805b = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003f, code lost:
        if (r4 == null) goto L_0x0041;
     */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0167  */
    /* JADX WARNING: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r20, java.lang.Object r21) {
        /*
            r19 = this;
            r0 = r19
            int r1 = r0.f15804a
            switch(r1) {
                case 0: goto L_0x017b;
                case 1: goto L_0x007e;
                default: goto L_0x0007;
            }
        L_0x0007:
            r1 = r20
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2 = r21
            L7.g r2 = (L7.g) r2
            L7.h r3 = r2.getKey()
            java.lang.Object r4 = r0.f15805b
            j8.t r4 = (j8.t) r4
            L7.i r4 = r4.f19781e
            L7.g r4 = r4.u(r3)
            f8.s r5 = f8.C0962s.f16272b
            if (r3 == r5) goto L_0x002d
            if (r2 == r4) goto L_0x002a
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x0041
        L_0x002a:
            int r1 = r1 + 1
            goto L_0x0041
        L_0x002d:
            f8.X r4 = (f8.X) r4
            f8.X r2 = (f8.X) r2
        L_0x0031:
            r3 = 0
            if (r2 != 0) goto L_0x0036
            r2 = r3
            goto L_0x003d
        L_0x0036:
            if (r2 != r4) goto L_0x0039
            goto L_0x003d
        L_0x0039:
            boolean r5 = r2 instanceof k8.r
            if (r5 != 0) goto L_0x006b
        L_0x003d:
            if (r2 != r4) goto L_0x0046
            if (r4 != 0) goto L_0x002a
        L_0x0041:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L_0x0046:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of "
            r3.<init>(r5)
            r3.append(r2)
            java.lang.String r2 = ", expected child of "
            r3.append(r2)
            r3.append(r4)
            java.lang.String r2 = ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x006b:
            k8.r r2 = (k8.r) r2
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = f8.e0.f16240b
            java.lang.Object r2 = r5.get(r2)
            f8.k r2 = (f8.C0955k) r2
            if (r2 == 0) goto L_0x007c
            f8.X r2 = r2.getParent()
            goto L_0x0031
        L_0x007c:
            r2 = r3
            goto L_0x0031
        L_0x007e:
            r1 = r20
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = r21
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$DelimitedRangesSequence"
            kotlin.jvm.internal.k.f(r1, r3)
            java.lang.Object r3 = r0.f15805b
            java.util.List r3 = (java.util.List) r3
            int r4 = r3.size()
            r5 = 0
            r11 = 0
            r6 = 1
            if (r4 != r6) goto L_0x00ce
            int r4 = r3.size()
            if (r4 == 0) goto L_0x00c6
            if (r4 != r6) goto L_0x00be
            java.lang.Object r3 = r3.get(r5)
            java.lang.String r3 = (java.lang.String) r3
            r4 = 4
            int r1 = d8.l.L(r1, r3, r2, r5, r4)
            if (r1 >= 0) goto L_0x00b3
            goto L_0x0164
        L_0x00b3:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            H7.g r2 = new H7.g
            r2.<init>(r1, r3)
            goto L_0x0165
        L_0x00be:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "List has more than one element."
            r1.<init>(r2)
            throw r1
        L_0x00c6:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r2 = "List is empty."
            r1.<init>(r2)
            throw r1
        L_0x00ce:
            a8.c r4 = new a8.c
            if (r2 >= 0) goto L_0x00d3
            r2 = 0
        L_0x00d3:
            int r5 = r1.length()
            r4.<init>(r2, r5, r6)
            boolean r5 = r1 instanceof java.lang.String
            r18 = 0
            int r10 = r4.f6750c
            int r4 = r4.f6749b
            if (r5 == 0) goto L_0x0123
            if (r10 <= 0) goto L_0x00e8
            if (r2 <= r4) goto L_0x00ec
        L_0x00e8:
            if (r10 >= 0) goto L_0x0164
            if (r4 > r2) goto L_0x0164
        L_0x00ec:
            java.util.Iterator r5 = r3.iterator()
        L_0x00f0:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0110
            java.lang.Object r6 = r5.next()
            r12 = r6
            java.lang.String r12 = (java.lang.String) r12
            r13 = r1
            java.lang.String r13 = (java.lang.String) r13
            int r17 = r12.length()
            r15 = 0
            r14 = r18
            r16 = r2
            boolean r7 = d8.s.x(r12, r13, r14, r15, r16, r17)
            if (r7 == 0) goto L_0x00f0
            goto L_0x0111
        L_0x0110:
            r6 = r11
        L_0x0111:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L_0x011f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            H7.g r2 = new H7.g
            r2.<init>(r1, r6)
            goto L_0x0165
        L_0x011f:
            if (r2 == r4) goto L_0x0164
            int r2 = r2 + r10
            goto L_0x00ec
        L_0x0123:
            if (r10 <= 0) goto L_0x0127
            if (r2 <= r4) goto L_0x012b
        L_0x0127:
            if (r10 >= 0) goto L_0x0164
            if (r4 > r2) goto L_0x0164
        L_0x012b:
            java.util.Iterator r12 = r3.iterator()
        L_0x012f:
            boolean r5 = r12.hasNext()
            if (r5 == 0) goto L_0x014f
            java.lang.Object r13 = r12.next()
            r5 = r13
            java.lang.String r5 = (java.lang.String) r5
            int r9 = r5.length()
            r6 = 0
            r7 = r1
            r8 = r2
            r14 = r10
            r10 = r18
            boolean r5 = d8.l.S(r5, r6, r7, r8, r9, r10)
            if (r5 == 0) goto L_0x014d
            goto L_0x0151
        L_0x014d:
            r10 = r14
            goto L_0x012f
        L_0x014f:
            r14 = r10
            r13 = r11
        L_0x0151:
            java.lang.String r13 = (java.lang.String) r13
            if (r13 == 0) goto L_0x015f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            H7.g r2 = new H7.g
            r2.<init>(r1, r13)
            goto L_0x0165
        L_0x015f:
            if (r2 == r4) goto L_0x0164
            int r2 = r2 + r14
            r10 = r14
            goto L_0x012b
        L_0x0164:
            r2 = r11
        L_0x0165:
            if (r2 == 0) goto L_0x017a
            java.lang.Object r1 = r2.f2048b
            java.lang.String r1 = (java.lang.String) r1
            int r1 = r1.length()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            H7.g r11 = new H7.g
            java.lang.Object r2 = r2.f2047a
            r11.<init>(r2, r1)
        L_0x017a:
            return r11
        L_0x017b:
            r1 = r20
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = r21
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$DelimitedRangesSequence"
            kotlin.jvm.internal.k.f(r1, r3)
            java.lang.Object r3 = r0.f15805b
            char[] r3 = (char[]) r3
            r4 = 0
            int r1 = d8.l.M(r1, r3, r2, r4)
            if (r1 >= 0) goto L_0x0199
            r1 = 0
            goto L_0x01a8
        L_0x0199:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            H7.g r3 = new H7.g
            r3.<init>(r1, r2)
            r1 = r3
        L_0x01a8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.t.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
