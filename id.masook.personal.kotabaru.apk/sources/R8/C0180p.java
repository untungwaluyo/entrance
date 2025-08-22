package R8;

import q8.C1642h;

/* renamed from: R8.p  reason: case insensitive filesystem */
public abstract class C0180p {

    /* renamed from: a  reason: collision with root package name */
    public final O f5195a;

    /* renamed from: b  reason: collision with root package name */
    public final C1642h f5196b;

    /* renamed from: c  reason: collision with root package name */
    public final C0175k f5197c;

    public C0180p(O o5, C1642h hVar, C0175k kVar) {
        this.f5195a = o5;
        this.f5196b = hVar;
        this.f5197c = kVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:370:0x08ad, code lost:
        throw R8.X.o(r10, r8, "@Body parameters cannot be used with form or multi-part encoding.", new java.lang.Object[0]);
     */
    /* JADX WARNING: Removed duplicated region for block: B:387:0x0913  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static R8.C0180p b(D8.a r26, java.lang.reflect.Method r27) {
        /*
            r0 = r26
            r1 = r27
            r2 = -1
            r3 = 2
            r4 = 0
            r5 = 1
            R8.N r6 = new R8.N
            r6.<init>(r0, r1)
            java.lang.annotation.Annotation[] r7 = r6.f5134c
            int r8 = r7.length
            r9 = 0
        L_0x0011:
            java.lang.reflect.Method r10 = r6.f5133b
            java.lang.String r11 = "HEAD"
            if (r9 >= r8) goto L_0x0161
            r13 = r7[r9]
            boolean r14 = r13 instanceof T8.b
            if (r14 == 0) goto L_0x002c
            T8.b r13 = (T8.b) r13
            java.lang.String r10 = r13.value()
            java.lang.String r11 = "DELETE"
            r6.b(r11, r10, r4)
        L_0x0028:
            r17 = r8
            goto L_0x0159
        L_0x002c:
            boolean r14 = r13 instanceof T8.f
            if (r14 == 0) goto L_0x003c
            T8.f r13 = (T8.f) r13
            java.lang.String r10 = r13.value()
            java.lang.String r11 = "GET"
            r6.b(r11, r10, r4)
            goto L_0x0028
        L_0x003c:
            boolean r14 = r13 instanceof T8.g
            if (r14 == 0) goto L_0x004a
            T8.g r13 = (T8.g) r13
            java.lang.String r10 = r13.value()
            r6.b(r11, r10, r4)
            goto L_0x0028
        L_0x004a:
            boolean r11 = r13 instanceof T8.n
            if (r11 == 0) goto L_0x005a
            T8.n r13 = (T8.n) r13
            java.lang.String r10 = r13.value()
            java.lang.String r11 = "PATCH"
            r6.b(r11, r10, r5)
            goto L_0x0028
        L_0x005a:
            boolean r11 = r13 instanceof T8.o
            if (r11 == 0) goto L_0x006a
            T8.o r13 = (T8.o) r13
            java.lang.String r10 = r13.value()
            java.lang.String r11 = "POST"
            r6.b(r11, r10, r5)
            goto L_0x0028
        L_0x006a:
            boolean r11 = r13 instanceof T8.p
            if (r11 == 0) goto L_0x007a
            T8.p r13 = (T8.p) r13
            java.lang.String r10 = r13.value()
            java.lang.String r11 = "PUT"
            r6.b(r11, r10, r5)
            goto L_0x0028
        L_0x007a:
            boolean r11 = r13 instanceof T8.m
            if (r11 == 0) goto L_0x008a
            T8.m r13 = (T8.m) r13
            java.lang.String r10 = r13.value()
            java.lang.String r11 = "OPTIONS"
            r6.b(r11, r10, r4)
            goto L_0x0028
        L_0x008a:
            boolean r11 = r13 instanceof T8.h
            if (r11 == 0) goto L_0x00a0
            T8.h r13 = (T8.h) r13
            java.lang.String r10 = r13.method()
            java.lang.String r11 = r13.path()
            boolean r12 = r13.hasBody()
            r6.b(r10, r11, r12)
            goto L_0x0028
        L_0x00a0:
            boolean r11 = r13 instanceof T8.k
            if (r11 == 0) goto L_0x012d
            T8.k r13 = (T8.k) r13
            java.lang.String[] r11 = r13.value()
            int r14 = r11.length
            if (r14 == 0) goto L_0x0122
            boolean r13 = r13.allowUnsafeNonAsciiValues()
            Y1.e r14 = new Y1.e
            r14.<init>(r3)
            int r15 = r11.length
            r3 = 0
        L_0x00b8:
            if (r3 >= r15) goto L_0x0118
            r12 = r11[r3]
            r4 = 58
            int r4 = r12.indexOf(r4)
            if (r4 == r2) goto L_0x010b
            if (r4 == 0) goto L_0x010b
            int r17 = r12.length()
            int r2 = r17 + -1
            if (r4 == r2) goto L_0x010b
            r17 = r8
            r2 = 0
            java.lang.String r8 = r12.substring(r2, r4)
            int r4 = r4 + r5
            java.lang.String r2 = r12.substring(r4)
            java.lang.String r2 = r2.trim()
            java.lang.String r4 = "Content-Type"
            boolean r4 = r4.equalsIgnoreCase(r8)
            if (r4 == 0) goto L_0x00fc
            d8.k r4 = q8.C1659y.f22632e     // Catch:{ IllegalArgumentException -> 0x00ef }
            q8.y r4 = a.C0252a.r(r2)     // Catch:{ IllegalArgumentException -> 0x00ef }
            r6.f5150t = r4     // Catch:{ IllegalArgumentException -> 0x00ef }
            goto L_0x0105
        L_0x00ef:
            r0 = move-exception
            java.lang.String r1 = "Malformed content type: %s"
            java.lang.Object[] r3 = new java.lang.Object[r5]
            r4 = 0
            r3[r4] = r2
            java.lang.IllegalArgumentException r0 = R8.X.n(r10, r0, r1, r3)
            throw r0
        L_0x00fc:
            if (r13 == 0) goto L_0x0102
            r14.d(r8, r2)
            goto L_0x0105
        L_0x0102:
            r14.a(r8, r2)
        L_0x0105:
            int r3 = r3 + r5
            r8 = r17
            r2 = -1
            r4 = 0
            goto L_0x00b8
        L_0x010b:
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r2 = 0
            r0[r2] = r12
            java.lang.String r1 = "@Headers value must be in the form \"Name: Value\". Found: \"%s\""
            r3 = 0
            java.lang.IllegalArgumentException r0 = R8.X.n(r10, r3, r1, r0)
            throw r0
        L_0x0118:
            r17 = r8
            r2 = 0
            q8.t r3 = r14.e()
            r6.f5149s = r3
            goto L_0x0159
        L_0x0122:
            r2 = 0
            r3 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.String r1 = "@Headers annotation is empty."
            java.lang.IllegalArgumentException r0 = R8.X.n(r10, r3, r1, r0)
            throw r0
        L_0x012d:
            r17 = r8
            boolean r2 = r13 instanceof T8.l
            java.lang.String r3 = "Only one encoding annotation is allowed."
            if (r2 == 0) goto L_0x0145
            boolean r2 = r6.f5146p
            if (r2 != 0) goto L_0x013c
            r6.f5147q = r5
            goto L_0x0159
        L_0x013c:
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r4 = 0
            java.lang.IllegalArgumentException r0 = R8.X.n(r10, r4, r3, r0)
            throw r0
        L_0x0145:
            r2 = 0
            r4 = 0
            boolean r8 = r13 instanceof T8.e
            if (r8 == 0) goto L_0x0159
            boolean r8 = r6.f5147q
            if (r8 != 0) goto L_0x0152
            r6.f5146p = r5
            goto L_0x0159
        L_0x0152:
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = R8.X.n(r10, r4, r3, r0)
            throw r0
        L_0x0159:
            int r9 = r9 + r5
            r8 = r17
            r2 = -1
            r3 = 2
            r4 = 0
            goto L_0x0011
        L_0x0161:
            java.lang.String r2 = r6.f5144n
            if (r2 == 0) goto L_0x0b4b
            boolean r2 = r6.f5145o
            if (r2 != 0) goto L_0x0188
            boolean r2 = r6.f5147q
            if (r2 != 0) goto L_0x017d
            boolean r2 = r6.f5146p
            if (r2 != 0) goto L_0x0172
            goto L_0x0188
        L_0x0172:
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.String r1 = "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST)."
            r3 = 0
            java.lang.IllegalArgumentException r0 = R8.X.n(r10, r3, r1, r0)
            throw r0
        L_0x017d:
            r2 = 0
            r3 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.String r1 = "Multipart can only be specified on HTTP methods with request body (e.g., @POST)."
            java.lang.IllegalArgumentException r0 = R8.X.n(r10, r3, r1, r0)
            throw r0
        L_0x0188:
            java.lang.annotation.Annotation[][] r2 = r6.f5135d
            int r3 = r2.length
            R8.X[] r4 = new R8.X[r3]
            r6.f5152v = r4
            int r4 = r3 + -1
            r8 = 0
        L_0x0192:
            if (r8 >= r3) goto L_0x0982
            R8.X[] r9 = r6.f5152v
            java.lang.reflect.Type[] r12 = r6.f5136e
            r12 = r12[r8]
            r13 = r2[r8]
            if (r8 != r4) goto L_0x01a0
            r14 = 1
            goto L_0x01a1
        L_0x01a0:
            r14 = 0
        L_0x01a1:
            if (r13 == 0) goto L_0x0944
            int r15 = r13.length
            r5 = 0
            r17 = 0
        L_0x01a7:
            r18 = r2
            if (r5 >= r15) goto L_0x0938
            r2 = r13[r5]
            r19 = r3
            boolean r3 = r2 instanceof T8.y
            r20 = r4
            java.lang.String r4 = "@Path parameters may not be used with @Url."
            r21 = r15
            java.lang.Class<java.lang.String> r15 = java.lang.String.class
            if (r3 == 0) goto L_0x0253
            r6.c(r8, r12)
            boolean r2 = r6.f5143m
            if (r2 != 0) goto L_0x0249
            boolean r2 = r6.f5140i
            if (r2 != 0) goto L_0x0241
            boolean r2 = r6.j
            if (r2 != 0) goto L_0x0237
            boolean r2 = r6.f5141k
            if (r2 != 0) goto L_0x022d
            boolean r2 = r6.f5142l
            if (r2 != 0) goto L_0x0223
            java.lang.String r2 = r6.f5148r
            if (r2 != 0) goto L_0x0214
            r2 = 1
            r6.f5143m = r2
            java.lang.Class<q8.v> r2 = q8.C1656v.class
            if (r12 == r2) goto L_0x01f6
            if (r12 == r15) goto L_0x01f6
            java.lang.Class<java.net.URI> r2 = java.net.URI.class
            if (r12 == r2) goto L_0x01f6
            boolean r2 = r12 instanceof java.lang.Class
            if (r2 == 0) goto L_0x01f8
            r2 = r12
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.String r2 = r2.getName()
            java.lang.String r3 = "android.net.Uri"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x01f8
        L_0x01f6:
            r2 = 0
            goto L_0x0202
        L_0x01f8:
            java.lang.String r0 = "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type."
            r2 = 0
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0202:
            R8.C r3 = new R8.C
            r4 = 1
            r3.<init>(r10, r8, r4)
            r0 = r3
            r25 = r5
            r23 = r9
            r22 = r11
        L_0x020f:
            r24 = r14
        L_0x0211:
            r1 = -1
            goto L_0x090f
        L_0x0214:
            r2 = 0
            r4 = 1
            java.lang.String r0 = r6.f5144n
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r1[r2] = r0
            java.lang.String r0 = "@Url cannot be used with @%s URL"
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0223:
            r2 = 0
            java.lang.String r0 = "A @Url parameter must not come after a @QueryMap."
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x022d:
            r2 = 0
            java.lang.String r0 = "A @Url parameter must not come after a @QueryName."
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0237:
            r2 = 0
            java.lang.String r0 = "A @Url parameter must not come after a @Query."
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0241:
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r4, r0)
            throw r0
        L_0x0249:
            r2 = 0
            java.lang.String r0 = "Multiple @Url method annotations found."
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0253:
            boolean r3 = r2 instanceof T8.s
            r22 = r11
            D8.a r11 = r6.f5132a
            if (r3 == 0) goto L_0x02ff
            r6.c(r8, r12)
            boolean r3 = r6.j
            if (r3 != 0) goto L_0x02f5
            boolean r3 = r6.f5141k
            if (r3 != 0) goto L_0x02eb
            boolean r3 = r6.f5142l
            if (r3 != 0) goto L_0x02e1
            boolean r3 = r6.f5143m
            if (r3 != 0) goto L_0x02d9
            java.lang.String r3 = r6.f5148r
            if (r3 == 0) goto L_0x02ca
            r3 = 1
            r6.f5140i = r3
            T8.s r2 = (T8.s) r2
            java.lang.String r3 = r2.value()
            java.util.regex.Pattern r4 = R8.N.f5131y
            java.util.regex.Matcher r4 = r4.matcher(r3)
            boolean r4 = r4.matches()
            if (r4 == 0) goto L_0x02b4
            java.util.LinkedHashSet r4 = r6.f5151u
            boolean r4 = r4.contains(r3)
            if (r4 == 0) goto L_0x02a2
            r11.y(r12, r13)
            R8.E r4 = new R8.E
            boolean r2 = r2.encoded()
            r4.<init>(r10, r8, r3, r2)
            r0 = r4
            r25 = r5
            r23 = r9
            goto L_0x020f
        L_0x02a2:
            java.lang.String r0 = r6.f5148r
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            r1[r2] = r0
            r4 = 1
            r1[r4] = r3
            java.lang.String r0 = "URL \"%s\" does not contain \"{%s}\"."
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x02b4:
            r1 = 2
            r2 = 0
            r4 = 1
            java.util.regex.Pattern r0 = R8.N.x
            java.lang.String r0 = r0.pattern()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r2] = r0
            r1[r4] = r3
            java.lang.String r0 = "@Path parameter name must match %s. Found: %s"
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x02ca:
            r2 = 0
            r4 = 1
            java.lang.String r0 = r6.f5144n
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r1[r2] = r0
            java.lang.String r0 = "@Path can only be used with relative url on @%s"
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x02d9:
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r4, r0)
            throw r0
        L_0x02e1:
            r2 = 0
            java.lang.String r0 = "A @Path parameter must not come after a @QueryMap."
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x02eb:
            r2 = 0
            java.lang.String r0 = "A @Path parameter must not come after a @QueryName."
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x02f5:
            r2 = 0
            java.lang.String r0 = "A @Path parameter must not come after a @Query."
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x02ff:
            boolean r3 = r2 instanceof T8.t
            java.lang.String r4 = "<String>)"
            java.lang.String r0 = " must include generic type (e.g., "
            java.lang.Class<java.lang.Iterable> r1 = java.lang.Iterable.class
            if (r3 == 0) goto L_0x0391
            r6.c(r8, r12)
            T8.t r2 = (T8.t) r2
            java.lang.String r3 = r2.value()
            boolean r2 = r2.encoded()
            java.lang.Class r15 = R8.X.h(r12)
            r23 = r9
            r9 = 1
            r6.j = r9
            boolean r1 = r1.isAssignableFrom(r15)
            if (r1 == 0) goto L_0x0369
            boolean r1 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r1 == 0) goto L_0x0344
            r0 = r12
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            r1 = 0
            java.lang.reflect.Type r0 = R8.X.g(r1, r0)
            r11.y(r0, r13)
            R8.A r0 = new R8.A
            r4 = 2
            r0.<init>(r3, r2, r4)
            R8.y r2 = new R8.y
            r2.<init>(r0, r1)
        L_0x033f:
            r0 = r2
        L_0x0340:
            r25 = r5
            goto L_0x020f
        L_0x0344:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r15.getSimpleName()
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r15.getSimpleName()
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0369:
            boolean r0 = r15.isArray()
            if (r0 == 0) goto L_0x0387
            java.lang.Class r0 = r15.getComponentType()
            java.lang.Class r0 = R8.N.a(r0)
            r11.y(r0, r13)
            R8.A r0 = new R8.A
            r1 = 2
            r0.<init>(r3, r2, r1)
            R8.y r2 = new R8.y
            r3 = 1
            r2.<init>(r0, r3)
            goto L_0x033f
        L_0x0387:
            r1 = 2
            r11.y(r12, r13)
            R8.A r0 = new R8.A
            r0.<init>(r3, r2, r1)
            goto L_0x0340
        L_0x0391:
            r23 = r9
            boolean r3 = r2 instanceof T8.v
            if (r3 == 0) goto L_0x0416
            r6.c(r8, r12)
            T8.v r2 = (T8.v) r2
            boolean r2 = r2.encoded()
            java.lang.Class r3 = R8.X.h(r12)
            r9 = 1
            r6.f5141k = r9
            boolean r1 = r1.isAssignableFrom(r3)
            if (r1 == 0) goto L_0x03ed
            boolean r1 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r1 == 0) goto L_0x03c8
            r0 = r12
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            r1 = 0
            java.lang.reflect.Type r0 = R8.X.g(r1, r0)
            r11.y(r0, r13)
            R8.F r0 = new R8.F
            r0.<init>(r2)
            R8.y r2 = new R8.y
            r2.<init>(r0, r1)
            goto L_0x033f
        L_0x03c8:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.getSimpleName()
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r3.getSimpleName()
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x03ed:
            boolean r0 = r3.isArray()
            if (r0 == 0) goto L_0x040c
            java.lang.Class r0 = r3.getComponentType()
            java.lang.Class r0 = R8.N.a(r0)
            r11.y(r0, r13)
            R8.F r0 = new R8.F
            r0.<init>(r2)
            R8.y r1 = new R8.y
            r2 = 1
            r1.<init>(r0, r2)
            r0 = r1
            goto L_0x0340
        L_0x040c:
            r11.y(r12, r13)
            R8.F r0 = new R8.F
            r0.<init>(r2)
            goto L_0x0340
        L_0x0416:
            boolean r3 = r2 instanceof T8.u
            java.lang.String r9 = "Map must include generic types (e.g., Map<String, String>)"
            r24 = r14
            java.lang.Class<java.util.Map> r14 = java.util.Map.class
            if (r3 == 0) goto L_0x0480
            r6.c(r8, r12)
            java.lang.Class r0 = R8.X.h(r12)
            r1 = 1
            r6.f5142l = r1
            boolean r3 = r14.isAssignableFrom(r0)
            if (r3 == 0) goto L_0x0476
            java.lang.reflect.Type r0 = R8.X.i(r12, r0)
            boolean r3 = r0 instanceof java.lang.reflect.ParameterizedType
            if (r3 == 0) goto L_0x046e
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            r3 = 0
            java.lang.reflect.Type r4 = R8.X.g(r3, r0)
            if (r15 != r4) goto L_0x0458
            java.lang.reflect.Type r0 = R8.X.g(r1, r0)
            r11.y(r0, r13)
            R8.B r0 = new R8.B
            T8.u r2 = (T8.u) r2
            boolean r1 = r2.encoded()
            r3 = 2
            r0.<init>(r10, r8, r1, r3)
        L_0x0454:
            r25 = r5
            goto L_0x0211
        L_0x0458:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "@QueryMap keys must be of type String: "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x046e:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r9, r0)
            throw r0
        L_0x0476:
            r1 = 0
            java.lang.String r0 = "@QueryMap parameter type must be Map."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0480:
            boolean r3 = r2 instanceof T8.i
            if (r3 == 0) goto L_0x050e
            r6.c(r8, r12)
            T8.i r2 = (T8.i) r2
            java.lang.String r3 = r2.value()
            java.lang.Class r9 = R8.X.h(r12)
            boolean r1 = r1.isAssignableFrom(r9)
            if (r1 == 0) goto L_0x04dc
            boolean r1 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r1 == 0) goto L_0x04b7
            r0 = r12
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            r1 = 0
            java.lang.reflect.Type r0 = R8.X.g(r1, r0)
            r11.y(r0, r13)
            R8.A r0 = new R8.A
            boolean r2 = r2.allowUnsafeNonAsciiValues()
            r4 = 1
            r0.<init>(r3, r2, r4)
            R8.y r2 = new R8.y
            r2.<init>(r0, r1)
        L_0x04b5:
            r0 = r2
            goto L_0x0454
        L_0x04b7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r9.getSimpleName()
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r9.getSimpleName()
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x04dc:
            boolean r0 = r9.isArray()
            if (r0 == 0) goto L_0x04ff
            java.lang.Class r0 = r9.getComponentType()
            java.lang.Class r0 = R8.N.a(r0)
            r11.y(r0, r13)
            R8.A r0 = new R8.A
            boolean r1 = r2.allowUnsafeNonAsciiValues()
            r4 = 1
            r0.<init>(r3, r1, r4)
            R8.y r1 = new R8.y
            r1.<init>(r0, r4)
            r0 = r1
            goto L_0x0454
        L_0x04ff:
            r4 = 1
            r11.y(r12, r13)
            R8.A r0 = new R8.A
            boolean r1 = r2.allowUnsafeNonAsciiValues()
            r0.<init>(r3, r1, r4)
            goto L_0x0454
        L_0x050e:
            boolean r3 = r2 instanceof T8.j
            if (r3 == 0) goto L_0x0577
            java.lang.Class<q8.t> r0 = q8.C1654t.class
            if (r12 != r0) goto L_0x051e
            R8.C r0 = new R8.C
            r1 = 0
            r0.<init>(r10, r8, r1)
            goto L_0x0454
        L_0x051e:
            r1 = 0
            r6.c(r8, r12)
            java.lang.Class r0 = R8.X.h(r12)
            boolean r3 = r14.isAssignableFrom(r0)
            if (r3 == 0) goto L_0x056e
            java.lang.reflect.Type r0 = R8.X.i(r12, r0)
            boolean r3 = r0 instanceof java.lang.reflect.ParameterizedType
            if (r3 == 0) goto L_0x0567
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            java.lang.reflect.Type r3 = R8.X.g(r1, r0)
            if (r15 != r3) goto L_0x0551
            r1 = 1
            java.lang.reflect.Type r0 = R8.X.g(r1, r0)
            r11.y(r0, r13)
            R8.B r0 = new R8.B
            T8.j r2 = (T8.j) r2
            boolean r2 = r2.allowUnsafeNonAsciiValues()
            r0.<init>(r10, r8, r2, r1)
            goto L_0x0454
        L_0x0551:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "@HeaderMap keys must be of type String: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0567:
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r9, r0)
            throw r0
        L_0x056e:
            java.lang.String r0 = "@HeaderMap parameter type must be Map or Headers."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0577:
            boolean r3 = r2 instanceof T8.c
            if (r3 == 0) goto L_0x060c
            r6.c(r8, r12)
            boolean r3 = r6.f5146p
            if (r3 == 0) goto L_0x0602
            T8.c r2 = (T8.c) r2
            java.lang.String r3 = r2.value()
            boolean r2 = r2.encoded()
            r9 = 1
            r6.f5137f = r9
            java.lang.Class r9 = R8.X.h(r12)
            boolean r1 = r1.isAssignableFrom(r9)
            if (r1 == 0) goto L_0x05d9
            boolean r1 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r1 == 0) goto L_0x05b4
            r0 = r12
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            r1 = 0
            java.lang.reflect.Type r0 = R8.X.g(r1, r0)
            r11.y(r0, r13)
            R8.A r0 = new R8.A
            r0.<init>(r3, r2, r1)
            R8.y r2 = new R8.y
            r2.<init>(r0, r1)
            goto L_0x04b5
        L_0x05b4:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r9.getSimpleName()
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r9.getSimpleName()
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x05d9:
            r1 = 0
            boolean r0 = r9.isArray()
            if (r0 == 0) goto L_0x05f8
            java.lang.Class r0 = r9.getComponentType()
            java.lang.Class r0 = R8.N.a(r0)
            r11.y(r0, r13)
            R8.A r0 = new R8.A
            r0.<init>(r3, r2, r1)
            R8.y r2 = new R8.y
            r3 = 1
            r2.<init>(r0, r3)
            goto L_0x04b5
        L_0x05f8:
            r11.y(r12, r13)
            R8.A r0 = new R8.A
            r0.<init>(r3, r2, r1)
            goto L_0x0454
        L_0x0602:
            r1 = 0
            java.lang.String r0 = "@Field parameters can only be used with form encoding."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x060c:
            boolean r3 = r2 instanceof T8.d
            if (r3 == 0) goto L_0x067a
            r6.c(r8, r12)
            boolean r0 = r6.f5146p
            if (r0 == 0) goto L_0x0670
            java.lang.Class r0 = R8.X.h(r12)
            boolean r1 = r14.isAssignableFrom(r0)
            if (r1 == 0) goto L_0x0666
            java.lang.reflect.Type r0 = R8.X.i(r12, r0)
            boolean r1 = r0 instanceof java.lang.reflect.ParameterizedType
            if (r1 == 0) goto L_0x065e
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            r1 = 0
            java.lang.reflect.Type r3 = R8.X.g(r1, r0)
            if (r15 != r3) goto L_0x0649
            r4 = 1
            java.lang.reflect.Type r0 = R8.X.g(r4, r0)
            r11.y(r0, r13)
            r6.f5137f = r4
            R8.B r0 = new R8.B
            T8.d r2 = (T8.d) r2
            boolean r2 = r2.encoded()
            r0.<init>(r10, r8, r2, r1)
            goto L_0x0454
        L_0x0649:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "@FieldMap keys must be of type String: "
            r0.<init>(r2)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x065e:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r9, r0)
            throw r0
        L_0x0666:
            r1 = 0
            java.lang.String r0 = "@FieldMap parameter type must be Map."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0670:
            r1 = 0
            java.lang.String r0 = "@FieldMap parameters can only be used with form encoding."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x067a:
            boolean r3 = r2 instanceof T8.q
            r25 = r5
            java.lang.Class<q8.z> r5 = q8.C1660z.class
            if (r3 == 0) goto L_0x07e5
            r6.c(r8, r12)
            boolean r3 = r6.f5147q
            if (r3 == 0) goto L_0x07db
            T8.q r2 = (T8.q) r2
            r3 = 1
            r6.f5138g = r3
            java.lang.String r3 = r2.value()
            java.lang.Class r9 = R8.X.h(r12)
            boolean r14 = r3.isEmpty()
            if (r14 == 0) goto L_0x0720
            boolean r1 = r1.isAssignableFrom(r9)
            R8.G r2 = R8.G.f5111d
            java.lang.String r3 = "@Part annotation must supply a name or use MultipartBody.Part parameter type."
            if (r1 == 0) goto L_0x06ef
            boolean r1 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r1 == 0) goto L_0x06ca
            r0 = r12
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            r1 = 0
            java.lang.reflect.Type r0 = R8.X.g(r1, r0)
            java.lang.Class r0 = R8.X.h(r0)
            boolean r0 = r5.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x06c3
            R8.y r0 = new R8.y
            r0.<init>(r2, r1)
            goto L_0x0211
        L_0x06c3:
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r3, r0)
            throw r0
        L_0x06ca:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r9.getSimpleName()
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r9.getSimpleName()
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x06ef:
            boolean r0 = r9.isArray()
            if (r0 == 0) goto L_0x070f
            java.lang.Class r0 = r9.getComponentType()
            boolean r0 = r5.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x0707
            R8.y r0 = new R8.y
            r1 = 1
            r0.<init>(r2, r1)
            goto L_0x0211
        L_0x0707:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r3, r0)
            throw r0
        L_0x070f:
            r1 = 0
            boolean r0 = r5.isAssignableFrom(r9)
            if (r0 == 0) goto L_0x0719
        L_0x0716:
            r0 = r2
            goto L_0x0211
        L_0x0719:
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r3, r0)
            throw r0
        L_0x0720:
            java.lang.String r14 = "form-data; name=\""
            java.lang.String r15 = "\""
            java.lang.String r3 = A1.c.k(r14, r3, r15)
            java.lang.String r2 = r2.encoding()
            java.lang.String r14 = "Content-Disposition"
            java.lang.String r15 = "Content-Transfer-Encoding"
            java.lang.String[] r2 = new java.lang.String[]{r14, r3, r15, r2}
            q8.t r3 = q8.C1654t.f22613b
            q8.t r2 = V3.b.I(r2)
            boolean r1 = r1.isAssignableFrom(r9)
            java.lang.String r3 = "@Part parameters using the MultipartBody.Part must not include a part name in the annotation."
            if (r1 == 0) goto L_0x0794
            boolean r1 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r1 == 0) goto L_0x076f
            r0 = r12
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            r1 = 0
            java.lang.reflect.Type r0 = R8.X.g(r1, r0)
            java.lang.Class r4 = R8.X.h(r0)
            boolean r4 = r5.isAssignableFrom(r4)
            if (r4 != 0) goto L_0x0768
            R8.k r0 = r11.t(r0, r13, r7)
            R8.D r3 = new R8.D
            r3.<init>((java.lang.reflect.Method) r10, (int) r8, (q8.C1654t) r2, (R8.C0175k) r0)
            R8.y r0 = new R8.y
            r0.<init>(r3, r1)
            goto L_0x0211
        L_0x0768:
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r3, r0)
            throw r0
        L_0x076f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r9.getSimpleName()
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r9.getSimpleName()
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0794:
            boolean r0 = r9.isArray()
            if (r0 == 0) goto L_0x07c1
            java.lang.Class r0 = r9.getComponentType()
            java.lang.Class r0 = R8.N.a(r0)
            boolean r1 = r5.isAssignableFrom(r0)
            if (r1 != 0) goto L_0x07b9
            R8.k r0 = r11.t(r0, r13, r7)
            R8.D r1 = new R8.D
            r1.<init>((java.lang.reflect.Method) r10, (int) r8, (q8.C1654t) r2, (R8.C0175k) r0)
            R8.y r0 = new R8.y
            r2 = 1
            r0.<init>(r1, r2)
            goto L_0x0211
        L_0x07b9:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r3, r0)
            throw r0
        L_0x07c1:
            r1 = 0
            boolean r0 = r5.isAssignableFrom(r9)
            if (r0 != 0) goto L_0x07d4
            R8.k r0 = r11.t(r12, r13, r7)
            R8.D r3 = new R8.D
            r3.<init>((java.lang.reflect.Method) r10, (int) r8, (q8.C1654t) r2, (R8.C0175k) r0)
            r0 = r3
            goto L_0x0211
        L_0x07d4:
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r3, r0)
            throw r0
        L_0x07db:
            r1 = 0
            java.lang.String r0 = "@Part parameters can only be used with multipart encoding."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x07e5:
            boolean r0 = r2 instanceof T8.r
            if (r0 == 0) goto L_0x086a
            r6.c(r8, r12)
            boolean r0 = r6.f5147q
            if (r0 == 0) goto L_0x0860
            r1 = 1
            r6.f5138g = r1
            java.lang.Class r0 = R8.X.h(r12)
            boolean r3 = r14.isAssignableFrom(r0)
            if (r3 == 0) goto L_0x0856
            java.lang.reflect.Type r0 = R8.X.i(r12, r0)
            boolean r3 = r0 instanceof java.lang.reflect.ParameterizedType
            if (r3 == 0) goto L_0x084e
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            r3 = 0
            java.lang.reflect.Type r4 = R8.X.g(r3, r0)
            if (r15 != r4) goto L_0x0838
            java.lang.reflect.Type r0 = R8.X.g(r1, r0)
            java.lang.Class r1 = R8.X.h(r0)
            boolean r1 = r5.isAssignableFrom(r1)
            if (r1 != 0) goto L_0x082e
            R8.k r0 = r11.t(r0, r13, r7)
            T8.r r2 = (T8.r) r2
            R8.D r1 = new R8.D
            java.lang.String r2 = r2.encoding()
            r1.<init>((java.lang.reflect.Method) r10, (int) r8, (R8.C0175k) r0, (java.lang.String) r2)
            r0 = r1
            goto L_0x0211
        L_0x082e:
            java.lang.String r0 = "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead."
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0838:
            r1 = 0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "@PartMap keys must be of type String: "
            r0.<init>(r2)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x084e:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r9, r0)
            throw r0
        L_0x0856:
            r1 = 0
            java.lang.String r0 = "@PartMap parameter type must be Map."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0860:
            r1 = 0
            java.lang.String r0 = "@PartMap parameters can only be used with multipart encoding."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x086a:
            boolean r0 = r2 instanceof T8.a
            if (r0 == 0) goto L_0x08ae
            r6.c(r8, r12)
            boolean r0 = r6.f5146p
            if (r0 != 0) goto L_0x08a4
            boolean r0 = r6.f5147q
            if (r0 != 0) goto L_0x08a4
            boolean r0 = r6.f5139h
            if (r0 != 0) goto L_0x089a
            R8.k r0 = r11.t(r12, r13, r7)     // Catch:{ RuntimeException -> 0x088b }
            r1 = 1
            r6.f5139h = r1
            R8.z r2 = new R8.z
            r2.<init>(r10, r8, r0)
            goto L_0x0716
        L_0x088b:
            r0 = move-exception
            r1 = 1
            r2 = r0
            java.lang.String r0 = "Unable to create @Body converter for %s"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r3 = 0
            r1[r3] = r12
            java.lang.IllegalArgumentException r0 = R8.X.p(r10, r2, r8, r0, r1)
            throw r0
        L_0x089a:
            r3 = 0
            java.lang.String r0 = "Multiple @Body method annotations found."
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x08a4:
            r3 = 0
            java.lang.String r0 = "@Body parameters cannot be used with form or multi-part encoding."
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x08ae:
            boolean r0 = r2 instanceof T8.x
            if (r0 == 0) goto L_0x090d
            r6.c(r8, r12)
            java.lang.Class r0 = R8.X.h(r12)
            java.lang.Class r0 = R8.N.a(r0)
            r1 = 1
            int r2 = r8 + -1
        L_0x08c0:
            if (r2 < 0) goto L_0x0905
            R8.X[] r1 = r6.f5152v
            r1 = r1[r2]
            boolean r3 = r1 instanceof R8.H
            if (r3 == 0) goto L_0x08d4
            R8.H r1 = (R8.H) r1
            java.lang.Class r1 = r1.f5112d
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x08d6
        L_0x08d4:
            r1 = -1
            goto L_0x0903
        L_0x08d6:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "@Tag type "
            r1.<init>(r3)
            java.lang.String r0 = r0.getName()
            r1.append(r0)
            java.lang.String r0 = " is duplicate of "
            r1.append(r0)
            R8.a r0 = R8.I.f5114b
            java.lang.String r0 = r0.c(r10, r2)
            r1.append(r0)
            java.lang.String r0 = " and would always overwrite its value."
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0903:
            int r2 = r2 + r1
            goto L_0x08c0
        L_0x0905:
            r1 = -1
            R8.H r2 = new R8.H
            r2.<init>(r0)
            r0 = r2
            goto L_0x090f
        L_0x090d:
            r1 = -1
            r0 = 0
        L_0x090f:
            if (r0 != 0) goto L_0x0913
        L_0x0911:
            r2 = 1
            goto L_0x0918
        L_0x0913:
            if (r17 != 0) goto L_0x092e
            r17 = r0
            goto L_0x0911
        L_0x0918:
            int r5 = r25 + 1
            r0 = r26
            r1 = r27
            r2 = r18
            r3 = r19
            r4 = r20
            r15 = r21
            r11 = r22
            r9 = r23
            r14 = r24
            goto L_0x01a7
        L_0x092e:
            java.lang.String r0 = "Multiple Retrofit annotations found, only one allowed."
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x0938:
            r19 = r3
            r20 = r4
            r23 = r9
            r22 = r11
            r24 = r14
            r1 = -1
            goto L_0x0953
        L_0x0944:
            r18 = r2
            r19 = r3
            r20 = r4
            r23 = r9
            r22 = r11
            r24 = r14
            r1 = -1
            r17 = 0
        L_0x0953:
            if (r17 != 0) goto L_0x096f
            if (r24 == 0) goto L_0x0965
            java.lang.Class r0 = R8.X.h(r12)     // Catch:{ NoClassDefFoundError -> 0x0965 }
            java.lang.Class<L7.d> r2 = L7.d.class
            if (r0 != r2) goto L_0x0965
            r2 = 1
            r6.f5153w = r2     // Catch:{ NoClassDefFoundError -> 0x0965 }
            r17 = 0
            goto L_0x096f
        L_0x0965:
            java.lang.String r0 = "No Retrofit annotation found."
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = R8.X.o(r10, r8, r0, r1)
            throw r0
        L_0x096f:
            r23[r8] = r17
            r2 = 1
            int r8 = r8 + r2
            r0 = r26
            r1 = r27
            r2 = r18
            r3 = r19
            r4 = r20
            r11 = r22
            r5 = 1
            goto L_0x0192
        L_0x0982:
            r22 = r11
            r2 = 1
            java.lang.String r0 = r6.f5148r
            if (r0 != 0) goto L_0x099d
            boolean r0 = r6.f5143m
            if (r0 == 0) goto L_0x098e
            goto L_0x099d
        L_0x098e:
            java.lang.String r0 = r6.f5144n
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r2 = 0
            r1[r2] = r0
            java.lang.String r0 = "Missing either @%s URL or @Url parameter."
            r2 = 0
            java.lang.IllegalArgumentException r0 = R8.X.n(r10, r2, r0, r1)
            throw r0
        L_0x099d:
            boolean r0 = r6.f5146p
            if (r0 != 0) goto L_0x09b9
            boolean r1 = r6.f5147q
            if (r1 != 0) goto L_0x09b9
            boolean r1 = r6.f5145o
            if (r1 != 0) goto L_0x09b9
            boolean r1 = r6.f5139h
            if (r1 != 0) goto L_0x09ae
            goto L_0x09b9
        L_0x09ae:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r1 = "Non-body HTTP method cannot contain @Body."
            r2 = 0
            java.lang.IllegalArgumentException r0 = R8.X.n(r10, r2, r1, r0)
            throw r0
        L_0x09b9:
            if (r0 == 0) goto L_0x09cb
            boolean r0 = r6.f5137f
            if (r0 == 0) goto L_0x09c0
            goto L_0x09cb
        L_0x09c0:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r1 = "Form-encoded method must contain at least one @Field."
            r2 = 0
            java.lang.IllegalArgumentException r0 = R8.X.n(r10, r2, r1, r0)
            throw r0
        L_0x09cb:
            boolean r0 = r6.f5147q
            if (r0 == 0) goto L_0x09df
            boolean r0 = r6.f5138g
            if (r0 == 0) goto L_0x09d4
            goto L_0x09df
        L_0x09d4:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r1 = "Multipart method must contain at least one @Part."
            r2 = 0
            java.lang.IllegalArgumentException r0 = R8.X.n(r10, r2, r1, r0)
            throw r0
        L_0x09df:
            R8.O r2 = new R8.O
            r2.<init>(r6)
            java.lang.reflect.Type r0 = r27.getGenericReturnType()
            boolean r1 = R8.X.j(r0)
            if (r1 != 0) goto L_0x0b3b
            java.lang.Class r1 = java.lang.Void.TYPE
            if (r0 == r1) goto L_0x0b2e
            java.lang.annotation.Annotation[] r0 = r27.getAnnotations()
            boolean r1 = r2.f5163k
            java.lang.Class<R8.P> r3 = R8.P.class
            if (r1 == 0) goto L_0x0a7b
            java.lang.reflect.Type[] r4 = r27.getGenericParameterTypes()
            int r5 = r4.length
            r6 = 1
            int r5 = r5 - r6
            r4 = r4[r5]
            java.lang.reflect.ParameterizedType r4 = (java.lang.reflect.ParameterizedType) r4
            java.lang.reflect.Type[] r4 = r4.getActualTypeArguments()
            r5 = 0
            r4 = r4[r5]
            boolean r6 = r4 instanceof java.lang.reflect.WildcardType
            if (r6 == 0) goto L_0x0a1a
            java.lang.reflect.WildcardType r4 = (java.lang.reflect.WildcardType) r4
            java.lang.reflect.Type[] r4 = r4.getLowerBounds()
            r4 = r4[r5]
        L_0x0a1a:
            java.lang.Class r6 = R8.X.h(r4)
            java.lang.Class<R8.d> r7 = R8.C0168d.class
            if (r6 != r3) goto L_0x0a30
            boolean r6 = r4 instanceof java.lang.reflect.ParameterizedType
            if (r6 == 0) goto L_0x0a30
            java.lang.reflect.ParameterizedType r4 = (java.lang.reflect.ParameterizedType) r4
            java.lang.reflect.Type r4 = R8.X.g(r5, r4)
            r6 = 0
            r16 = 1
            goto L_0x0a3e
        L_0x0a30:
            java.lang.Class r6 = R8.X.h(r4)
            if (r6 == r7) goto L_0x0a66
            boolean r16 = R8.X.m(r4)
            r6 = r16
            r16 = 0
        L_0x0a3e:
            R8.V r8 = new R8.V
            r9 = 1
            java.lang.reflect.Type[] r10 = new java.lang.reflect.Type[r9]
            r10[r5] = r4
            r4 = 0
            r8.<init>(r4, r7, r10)
            java.lang.Class<R8.S> r4 = R8.S.class
            boolean r4 = R8.X.l(r0, r4)
            if (r4 == 0) goto L_0x0a52
            goto L_0x0a5f
        L_0x0a52:
            int r4 = r0.length
            int r4 = r4 + r9
            java.lang.annotation.Annotation[] r4 = new java.lang.annotation.Annotation[r4]
            R8.T r7 = R8.T.f5169a
            r4[r5] = r7
            int r7 = r0.length
            java.lang.System.arraycopy(r0, r5, r4, r9, r7)
            r0 = r4
        L_0x0a5f:
            r7 = r26
            r4 = r27
            r5 = r16
            goto L_0x0a85
        L_0x0a66:
            r9 = 1
            java.lang.reflect.ParameterizedType r4 = (java.lang.reflect.ParameterizedType) r4
            java.lang.reflect.Type r0 = R8.X.g(r5, r4)
            java.lang.Object[] r1 = new java.lang.Object[r9]
            r1[r5] = r0
            java.lang.String r0 = "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s"
            r4 = r27
            r2 = 0
            java.lang.IllegalArgumentException r0 = R8.X.n(r4, r2, r0, r1)
            throw r0
        L_0x0a7b:
            r4 = r27
            java.lang.reflect.Type r8 = r27.getGenericReturnType()
            r5 = 0
            r6 = 0
            r7 = r26
        L_0x0a85:
            R8.f r0 = r7.h(r8, r0)     // Catch:{ RuntimeException -> 0x0b1f }
            java.lang.reflect.Type r8 = r0.m()
            java.lang.Class<q8.L> r9 = q8.C1628L.class
            if (r8 == r9) goto L_0x0afb
            if (r8 == r3) goto L_0x0af0
            java.lang.String r3 = r2.f5156c
            r9 = r22
            boolean r3 = r3.equals(r9)
            if (r3 == 0) goto L_0x0ab7
            java.lang.Class<java.lang.Void> r3 = java.lang.Void.class
            boolean r3 = r3.equals(r8)
            if (r3 != 0) goto L_0x0ab7
            boolean r3 = R8.X.m(r8)
            if (r3 == 0) goto L_0x0aac
            goto L_0x0ab7
        L_0x0aac:
            r3 = 0
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r1 = "HEAD method must use Void or Unit as response type."
            r2 = 0
            java.lang.IllegalArgumentException r0 = R8.X.n(r4, r2, r1, r0)
            throw r0
        L_0x0ab7:
            java.lang.annotation.Annotation[] r3 = r27.getAnnotations()
            R8.k r4 = r7.u(r8, r3)     // Catch:{ RuntimeException -> 0x0ae1 }
            java.lang.Object r3 = r7.f672d
            q8.h r3 = (q8.C1642h) r3
            if (r1 != 0) goto L_0x0ace
            R8.n r7 = new R8.n
            r6 = 0
            r1 = r7
            r5 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            goto L_0x0ae0
        L_0x0ace:
            if (r5 == 0) goto L_0x0ad9
            R8.n r7 = new R8.n
            r6 = 1
            r1 = r7
            r5 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            goto L_0x0ae0
        L_0x0ad9:
            R8.o r7 = new R8.o
            r1 = r7
            r5 = r0
            r1.<init>(r2, r3, r4, r5, r6)
        L_0x0ae0:
            return r7
        L_0x0ae1:
            r0 = move-exception
            r1 = r0
            java.lang.String r0 = "Unable to create converter for %s"
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r8
            java.lang.IllegalArgumentException r0 = R8.X.n(r4, r1, r0, r2)
            throw r0
        L_0x0af0:
            r3 = 0
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r1 = "Response must include generic type (e.g., Response<String>)"
            r2 = 0
            java.lang.IllegalArgumentException r0 = R8.X.n(r4, r2, r1, r0)
            throw r0
        L_0x0afb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "'"
            r0.<init>(r1)
            java.lang.Class r1 = R8.X.h(r8)
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = "' is not a valid response body type. Did you mean ResponseBody?"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            java.lang.IllegalArgumentException r0 = R8.X.n(r4, r2, r0, r1)
            throw r0
        L_0x0b1f:
            r0 = move-exception
            r1 = 0
            r2 = r0
            java.lang.String r0 = "Unable to create call adapter for %s"
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r1] = r8
            java.lang.IllegalArgumentException r0 = R8.X.n(r4, r2, r0, r3)
            throw r0
        L_0x0b2e:
            r4 = r27
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r1 = "Service methods cannot return void."
            r2 = 0
            java.lang.IllegalArgumentException r0 = R8.X.n(r4, r2, r1, r0)
            throw r0
        L_0x0b3b:
            r4 = r27
            r1 = 0
            r2 = 0
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r1] = r0
            java.lang.String r0 = "Method return type must not include a type variable or wildcard: %s"
            java.lang.IllegalArgumentException r0 = R8.X.n(r4, r2, r0, r3)
            throw r0
        L_0x0b4b:
            r1 = 0
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r1 = "HTTP method annotation is required (e.g., @GET, @POST, etc.)."
            java.lang.IllegalArgumentException r0 = R8.X.n(r10, r2, r1, r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: R8.C0180p.b(D8.a, java.lang.reflect.Method):R8.p");
    }

    public abstract Object a(C0187x xVar, Object[] objArr);
}
