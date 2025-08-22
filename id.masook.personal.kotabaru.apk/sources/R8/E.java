package R8;

import java.lang.reflect.Method;
import java.util.Objects;

public final class E extends X {

    /* renamed from: d  reason: collision with root package name */
    public final Method f5105d;

    /* renamed from: e  reason: collision with root package name */
    public final int f5106e;

    /* renamed from: f  reason: collision with root package name */
    public final String f5107f;

    /* renamed from: g  reason: collision with root package name */
    public final C0165a f5108g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f5109h;

    public E(Method method, int i6, String str, boolean z9) {
        C0165a aVar = C0165a.f5179b;
        this.f5105d = method;
        this.f5106e = i6;
        Objects.requireNonNull(str, "name == null");
        this.f5107f = str;
        this.f5108g = aVar;
        this.f5109h = z9;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: I8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: I8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: I8.i} */
    /* JADX WARNING: type inference failed for: r7v2, types: [I8.i, java.lang.Object] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(R8.M r22, java.lang.Object r23) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = 0
            java.lang.String r3 = r0.f5107f
            if (r23 == 0) goto L_0x011f
            R8.a r4 = r0.f5108g
            r4.getClass()
            java.lang.String r4 = r23.toString()
            java.lang.String r5 = r1.f5123c
            if (r5 == 0) goto L_0x0119
            int r5 = r4.length()
            r6 = 0
        L_0x001b:
            if (r6 >= r5) goto L_0x00e4
            int r7 = r4.codePointAt(r6)
            boolean r8 = r0.f5109h
            r9 = 37
            r10 = 47
            r11 = -1
            java.lang.String r12 = " \"<>^`{}|\\?#"
            r13 = 127(0x7f, float:1.78E-43)
            r14 = 32
            if (r7 < r14) goto L_0x0045
            if (r7 >= r13) goto L_0x0045
            int r15 = r12.indexOf(r7)
            if (r15 != r11) goto L_0x0045
            if (r8 != 0) goto L_0x003f
            if (r7 == r10) goto L_0x0045
            if (r7 != r9) goto L_0x003f
            goto L_0x0045
        L_0x003f:
            int r7 = java.lang.Character.charCount(r7)
            int r6 = r6 + r7
            goto L_0x001b
        L_0x0045:
            I8.i r7 = new I8.i
            r7.<init>()
            r7.M0(r4, r2, r6)
            r2 = 0
        L_0x004e:
            if (r6 >= r5) goto L_0x00df
            int r15 = r4.codePointAt(r6)
            if (r8 == 0) goto L_0x0067
            r9 = 9
            if (r15 == r9) goto L_0x007d
            r9 = 10
            if (r15 == r9) goto L_0x007d
            r9 = 12
            if (r15 == r9) goto L_0x007d
            r9 = 13
            if (r15 != r9) goto L_0x0067
            goto L_0x007d
        L_0x0067:
            if (r15 < r14) goto L_0x0084
            if (r15 >= r13) goto L_0x0084
            int r9 = r12.indexOf(r15)
            if (r9 != r11) goto L_0x0084
            if (r8 != 0) goto L_0x007a
            if (r15 == r10) goto L_0x0084
            r9 = 37
            if (r15 != r9) goto L_0x007a
            goto L_0x0084
        L_0x007a:
            r7.N0(r15)
        L_0x007d:
            r17 = r5
            r18 = r8
            r8 = 37
            goto L_0x00cb
        L_0x0084:
            if (r2 != 0) goto L_0x008b
            I8.i r2 = new I8.i
            r2.<init>()
        L_0x008b:
            r2.N0(r15)
            long r10 = r2.f2893b
            r16 = 0
            r13 = r16
        L_0x0094:
            int r16 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r16 >= 0) goto L_0x00c2
            byte r9 = r2.t(r13)
            r17 = r5
            r5 = r9 & 255(0xff, float:3.57E-43)
            r18 = r8
            r8 = 37
            r7.H0(r8)
            char[] r19 = R8.M.f5119l
            int r5 = r5 >> 4
            r5 = r5 & 15
            char r5 = r19[r5]
            r7.H0(r5)
            r5 = r9 & 15
            char r5 = r19[r5]
            r7.H0(r5)
            r19 = 1
            long r13 = r13 + r19
            r5 = r17
            r8 = r18
            goto L_0x0094
        L_0x00c2:
            r17 = r5
            r18 = r8
            r8 = 37
            r2.b()
        L_0x00cb:
            int r5 = java.lang.Character.charCount(r15)
            int r6 = r6 + r5
            r5 = r17
            r8 = r18
            r9 = 37
            r10 = 47
            r11 = -1
            r13 = 127(0x7f, float:1.78E-43)
            r14 = 32
            goto L_0x004e
        L_0x00df:
            java.lang.String r2 = r7.A0()
            goto L_0x00e5
        L_0x00e4:
            r2 = r4
        L_0x00e5:
            java.lang.String r5 = r1.f5123c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "{"
            r6.<init>(r7)
            r6.append(r3)
            java.lang.String r3 = "}"
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            java.lang.String r2 = r5.replace(r3, r2)
            java.util.regex.Pattern r3 = R8.M.f5120m
            java.util.regex.Matcher r3 = r3.matcher(r2)
            boolean r3 = r3.matches()
            if (r3 != 0) goto L_0x010d
            r1.f5123c = r2
            return
        L_0x010d:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "@Path parameters shouldn't perform path traversal ('.' or '..'): "
            java.lang.String r2 = r2.concat(r4)
            r1.<init>(r2)
            throw r1
        L_0x0119:
            java.lang.AssertionError r1 = new java.lang.AssertionError
            r1.<init>()
            throw r1
        L_0x011f:
            java.lang.String r1 = "Path parameter \""
            java.lang.String r4 = "\" value must not be null."
            java.lang.String r1 = A1.c.k(r1, r3, r4)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.reflect.Method r3 = r0.f5105d
            int r4 = r0.f5106e
            java.lang.IllegalArgumentException r1 = R8.X.o(r3, r4, r1, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: R8.E.a(R8.M, java.lang.Object):void");
    }
}
