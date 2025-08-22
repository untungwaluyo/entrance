package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.j;

/* renamed from: com.google.protobuf.b0  reason: case insensitive filesystem */
public abstract class C0656b0 extends C0658c {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, C0656b0> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected p1 unknownFields = p1.f14523f;

    public C0656b0() {
        this.memoizedHashCode = 0;
    }

    public static Z access$000(E e9) {
        e9.getClass();
        return (Z) e9;
    }

    public static void b(C0656b0 b0Var) {
        if (b0Var != null && !b0Var.isInitialized()) {
            o1 newUninitializedMessageException = b0Var.newUninitializedMessageException();
            newUninitializedMessageException.getClass();
            throw new IOException(newUninitializedMessageException.getMessage());
        }
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [java.io.IOException] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.protobuf.C0656b0 c(com.google.protobuf.C0656b0 r2, java.io.InputStream r3, com.google.protobuf.H r4) {
        /*
            int r0 = r3.read()     // Catch:{ p0 -> 0x0021, IOException -> 0x001f }
            r1 = -1
            if (r0 != r1) goto L_0x0009
            r2 = 0
            return r2
        L_0x0009:
            int r0 = com.google.protobuf.C0700t.x(r3, r0)     // Catch:{ p0 -> 0x0021, IOException -> 0x001f }
            com.google.protobuf.a r1 = new com.google.protobuf.a
            r1.<init>(r3, r0)
            com.google.protobuf.t r3 = com.google.protobuf.C0700t.i(r1)
            com.google.protobuf.b0 r2 = parsePartialFrom(r2, r3, r4)
            r4 = 0
            r3.a(r4)
            return r2
        L_0x001f:
            r2 = move-exception
            goto L_0x0023
        L_0x0021:
            r2 = move-exception
            goto L_0x002d
        L_0x0023:
            com.google.protobuf.p0 r3 = new com.google.protobuf.p0
            java.lang.String r4 = r2.getMessage()
            r3.<init>(r4, r2)
            throw r3
        L_0x002d:
            boolean r3 = r2.f14522a
            if (r3 == 0) goto L_0x003b
            com.google.protobuf.p0 r3 = new com.google.protobuf.p0
            java.lang.String r4 = r2.getMessage()
            r3.<init>(r4, r2)
            r2 = r3
        L_0x003b:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0656b0.c(com.google.protobuf.b0, java.io.InputStream, com.google.protobuf.H):com.google.protobuf.b0");
    }

    /* JADX WARNING: type inference failed for: r8v2, types: [java.io.IOException] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.protobuf.C0656b0 d(com.google.protobuf.C0656b0 r7, byte[] r8, int r9, int r10, com.google.protobuf.H r11) {
        /*
            com.google.protobuf.b0 r7 = r7.newMutableInstance()
            com.google.protobuf.W0 r0 = com.google.protobuf.W0.f14450c     // Catch:{ p0 -> 0x0020, o1 -> 0x001e, IOException -> 0x001c, IndexOutOfBoundsException -> 0x0022 }
            com.google.protobuf.Z0 r6 = r0.b(r7)     // Catch:{ p0 -> 0x0020, o1 -> 0x001e, IOException -> 0x001c, IndexOutOfBoundsException -> 0x0022 }
            int r4 = r9 + r10
            com.google.protobuf.h r5 = new com.google.protobuf.h     // Catch:{ p0 -> 0x0020, o1 -> 0x001e, IOException -> 0x001c, IndexOutOfBoundsException -> 0x0022 }
            r5.<init>(r11)     // Catch:{ p0 -> 0x0020, o1 -> 0x001e, IOException -> 0x001c, IndexOutOfBoundsException -> 0x0022 }
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.g(r1, r2, r3, r4, r5)     // Catch:{ p0 -> 0x0020, o1 -> 0x001e, IOException -> 0x001c, IndexOutOfBoundsException -> 0x0022 }
            r6.b(r7)     // Catch:{ p0 -> 0x0020, o1 -> 0x001e, IOException -> 0x001c, IndexOutOfBoundsException -> 0x0022 }
            return r7
        L_0x001c:
            r7 = move-exception
            goto L_0x0027
        L_0x001e:
            r7 = move-exception
            goto L_0x0040
        L_0x0020:
            r7 = move-exception
            goto L_0x004a
        L_0x0022:
            com.google.protobuf.p0 r7 = com.google.protobuf.C0694p0.g()
            throw r7
        L_0x0027:
            java.lang.Throwable r8 = r7.getCause()
            boolean r8 = r8 instanceof com.google.protobuf.C0694p0
            if (r8 == 0) goto L_0x0036
            java.lang.Throwable r7 = r7.getCause()
            com.google.protobuf.p0 r7 = (com.google.protobuf.C0694p0) r7
            throw r7
        L_0x0036:
            com.google.protobuf.p0 r8 = new com.google.protobuf.p0
            java.lang.String r9 = r7.getMessage()
            r8.<init>(r9, r7)
            throw r8
        L_0x0040:
            com.google.protobuf.p0 r8 = new com.google.protobuf.p0
            java.lang.String r7 = r7.getMessage()
            r8.<init>(r7)
            throw r8
        L_0x004a:
            boolean r8 = r7.f14522a
            if (r8 == 0) goto L_0x0058
            com.google.protobuf.p0 r8 = new com.google.protobuf.p0
            java.lang.String r9 = r7.getMessage()
            r8.<init>(r9, r7)
            r7 = r8
        L_0x0058:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0656b0.d(com.google.protobuf.b0, byte[], int, int, com.google.protobuf.H):com.google.protobuf.b0");
    }

    public static C0668f0 emptyBooleanList() {
        return C0682k.f14510d;
    }

    public static C0671g0 emptyDoubleList() {
        return C0708x.f14580d;
    }

    public static C0680j0 emptyFloatList() {
        return S.f14445d;
    }

    public static C0683k0 emptyIntList() {
        return C0665e0.f14491d;
    }

    public static C0686l0 emptyLongList() {
        return C0709x0.f14583d;
    }

    public static <E> C0688m0 emptyProtobufList() {
        return X0.f14453d;
    }

    public static <T extends C0656b0> T getDefaultInstance(Class<T> cls) {
        T t2 = (C0656b0) defaultInstanceMap.get(cls);
        if (t2 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t2 = (C0656b0) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e9) {
                throw new IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (t2 == null) {
            t2 = ((C0656b0) y1.b(cls)).getDefaultInstanceForType();
            if (t2 != null) {
                defaultInstanceMap.put(cls, t2);
            } else {
                throw new IllegalStateException();
            }
        }
        return t2;
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e9) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e9);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e9);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }
    }

    public static C0683k0 mutableCopy(C0683k0 k0Var) {
        C0665e0 e0Var = (C0665e0) k0Var;
        int i6 = e0Var.f14493c;
        int i9 = i6 == 0 ? 10 : i6 * 2;
        if (i9 >= i6) {
            return new C0665e0(Arrays.copyOf(e0Var.f14492b, i9), e0Var.f14493c, true);
        }
        throw new IllegalArgumentException();
    }

    public static Object newMessageInfo(G0 g0, String str, Object[] objArr) {
        return new Y0(g0, str, objArr);
    }

    public static <ContainingType extends G0, Type> Z newRepeatedGeneratedExtension(ContainingType containingtype, G0 g0, C0677i0 i0Var, int i6, J1 j12, boolean z9, Class cls) {
        return new Z(containingtype, Collections.emptyList(), g0, new Y(i0Var, i6, j12, true, z9));
    }

    public static <ContainingType extends G0, Type> Z newSingularGeneratedExtension(ContainingType containingtype, Type type, G0 g0, C0677i0 i0Var, int i6, J1 j12, Class cls) {
        return new Z(containingtype, type, g0, new Y(i0Var, i6, j12, false, false));
    }

    public static <T extends C0656b0> T parseDelimitedFrom(T t2, InputStream inputStream) {
        T c9 = c(t2, inputStream, H.b());
        b(c9);
        return c9;
    }

    public static <T extends C0656b0> T parseFrom(T t2, ByteBuffer byteBuffer, H h5) {
        C0700t tVar;
        if (byteBuffer.hasArray()) {
            tVar = C0700t.h(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), false);
        } else if (!byteBuffer.isDirect() || !y1.f14591d) {
            int remaining = byteBuffer.remaining();
            byte[] bArr = new byte[remaining];
            byteBuffer.duplicate().get(bArr);
            tVar = C0700t.h(bArr, 0, remaining, true);
        } else {
            tVar = new C0698s(byteBuffer, false);
        }
        T parseFrom = parseFrom(t2, tVar, h5);
        b(parseFrom);
        return parseFrom;
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [java.io.IOException] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <T extends com.google.protobuf.C0656b0> T parsePartialFrom(T r2, com.google.protobuf.C0700t r3, com.google.protobuf.H r4) {
        /*
            com.google.protobuf.b0 r2 = r2.newMutableInstance()
            com.google.protobuf.W0 r0 = com.google.protobuf.W0.f14450c     // Catch:{ p0 -> 0x0021, o1 -> 0x001f, IOException -> 0x001d, RuntimeException -> 0x001b }
            com.google.protobuf.Z0 r0 = r0.b(r2)     // Catch:{ p0 -> 0x0021, o1 -> 0x001f, IOException -> 0x001d, RuntimeException -> 0x001b }
            H0.w r1 = r3.f14564b     // Catch:{ p0 -> 0x0021, o1 -> 0x001f, IOException -> 0x001d, RuntimeException -> 0x001b }
            if (r1 == 0) goto L_0x000f
            goto L_0x0014
        L_0x000f:
            H0.w r1 = new H0.w     // Catch:{ p0 -> 0x0021, o1 -> 0x001f, IOException -> 0x001d, RuntimeException -> 0x001b }
            r1.<init>((com.google.protobuf.C0700t) r3)     // Catch:{ p0 -> 0x0021, o1 -> 0x001f, IOException -> 0x001d, RuntimeException -> 0x001b }
        L_0x0014:
            r0.i(r2, r1, r4)     // Catch:{ p0 -> 0x0021, o1 -> 0x001f, IOException -> 0x001d, RuntimeException -> 0x001b }
            r0.b(r2)     // Catch:{ p0 -> 0x0021, o1 -> 0x001f, IOException -> 0x001d, RuntimeException -> 0x001b }
            return r2
        L_0x001b:
            r2 = move-exception
            goto L_0x0023
        L_0x001d:
            r2 = move-exception
            goto L_0x0033
        L_0x001f:
            r2 = move-exception
            goto L_0x004c
        L_0x0021:
            r2 = move-exception
            goto L_0x0056
        L_0x0023:
            java.lang.Throwable r3 = r2.getCause()
            boolean r3 = r3 instanceof com.google.protobuf.C0694p0
            if (r3 == 0) goto L_0x0032
            java.lang.Throwable r2 = r2.getCause()
            com.google.protobuf.p0 r2 = (com.google.protobuf.C0694p0) r2
            throw r2
        L_0x0032:
            throw r2
        L_0x0033:
            java.lang.Throwable r3 = r2.getCause()
            boolean r3 = r3 instanceof com.google.protobuf.C0694p0
            if (r3 == 0) goto L_0x0042
            java.lang.Throwable r2 = r2.getCause()
            com.google.protobuf.p0 r2 = (com.google.protobuf.C0694p0) r2
            throw r2
        L_0x0042:
            com.google.protobuf.p0 r3 = new com.google.protobuf.p0
            java.lang.String r4 = r2.getMessage()
            r3.<init>(r4, r2)
            throw r3
        L_0x004c:
            com.google.protobuf.p0 r3 = new com.google.protobuf.p0
            java.lang.String r2 = r2.getMessage()
            r3.<init>(r2)
            throw r3
        L_0x0056:
            boolean r3 = r2.f14522a
            if (r3 == 0) goto L_0x0064
            com.google.protobuf.p0 r3 = new com.google.protobuf.p0
            java.lang.String r4 = r2.getMessage()
            r3.<init>(r4, r2)
            r2 = r3
        L_0x0064:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0656b0.parsePartialFrom(com.google.protobuf.b0, com.google.protobuf.t, com.google.protobuf.H):com.google.protobuf.b0");
    }

    public static <T extends C0656b0> void registerDefaultInstance(Class<T> cls, T t2) {
        t2.markImmutable();
        defaultInstanceMap.put(cls, t2);
    }

    public Object buildMessageInfo() {
        return dynamicMethod(C0653a0.f14472c);
    }

    public void clearMemoizedHashCode() {
        this.memoizedHashCode = 0;
    }

    public void clearMemoizedSerializedSize() {
        setMemoizedSerializedSize(Integer.MAX_VALUE);
    }

    public int computeHashCode() {
        W0 w02 = W0.f14450c;
        w02.getClass();
        return w02.a(getClass()).h(this);
    }

    public final <MessageType extends C0656b0, BuilderType extends V> BuilderType createBuilder() {
        return (V) dynamicMethod(C0653a0.f14474e);
    }

    public Object dynamicMethod(C0653a0 a0Var, Object obj) {
        return dynamicMethod(a0Var, obj, (Object) null);
    }

    public abstract Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        W0 w02 = W0.f14450c;
        w02.getClass();
        return w02.a(getClass()).f(this, (C0656b0) obj);
    }

    public int getMemoizedHashCode() {
        return this.memoizedHashCode;
    }

    public int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    public final U0 getParserForType() {
        return (U0) dynamicMethod(C0653a0.f14476g);
    }

    public int getSerializedSize(Z0 z0) {
        int i6;
        int i9;
        if (isMutable()) {
            if (z0 == null) {
                W0 w02 = W0.f14450c;
                w02.getClass();
                i9 = w02.a(getClass()).d(this);
            } else {
                i9 = z0.d(this);
            }
            if (i9 >= 0) {
                return i9;
            }
            throw new IllegalStateException(j.e(i9, "serialized size must be non-negative, was "));
        } else if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
            return getMemoizedSerializedSize();
        } else {
            if (z0 == null) {
                W0 w03 = W0.f14450c;
                w03.getClass();
                i6 = w03.a(getClass()).d(this);
            } else {
                i6 = z0.d(this);
            }
            setMemoizedSerializedSize(i6);
            return i6;
        }
    }

    public int hashCode() {
        if (isMutable()) {
            return computeHashCode();
        }
        if (hashCodeIsNotMemoized()) {
            setMemoizedHashCode(computeHashCode());
        }
        return getMemoizedHashCode();
    }

    public boolean hashCodeIsNotMemoized() {
        if (getMemoizedHashCode() == 0) {
            return true;
        }
        return false;
    }

    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    public boolean isMutable() {
        if ((this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0) {
            return true;
        }
        return false;
    }

    public void makeImmutable() {
        W0 w02 = W0.f14450c;
        w02.getClass();
        w02.a(getClass()).b(this);
        markImmutable();
    }

    public void markImmutable() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public void mergeLengthDelimitedField(int i6, C0691o oVar) {
        if (this.unknownFields == p1.f14523f) {
            this.unknownFields = new p1();
        }
        p1 p1Var = this.unknownFields;
        p1Var.a();
        if (i6 != 0) {
            p1Var.f((i6 << 3) | 2, oVar);
            return;
        }
        throw new IllegalArgumentException("Zero is not a valid field number.");
    }

    public final void mergeUnknownFields(p1 p1Var) {
        this.unknownFields = p1.e(this.unknownFields, p1Var);
    }

    public void mergeVarintField(int i6, int i9) {
        if (this.unknownFields == p1.f14523f) {
            this.unknownFields = new p1();
        }
        p1 p1Var = this.unknownFields;
        p1Var.a();
        if (i6 != 0) {
            p1Var.f(i6 << 3, Long.valueOf((long) i9));
            return;
        }
        throw new IllegalArgumentException("Zero is not a valid field number.");
    }

    public C0656b0 newMutableInstance() {
        return (C0656b0) dynamicMethod(C0653a0.f14473d);
    }

    public boolean parseUnknownField(int i6, C0700t tVar) {
        if ((i6 & 7) == 4) {
            return false;
        }
        if (this.unknownFields == p1.f14523f) {
            this.unknownFields = new p1();
        }
        return this.unknownFields.d(i6, tVar);
    }

    public void setMemoizedHashCode(int i6) {
        this.memoizedHashCode = i6;
    }

    public void setMemoizedSerializedSize(int i6) {
        if (i6 >= 0) {
            this.memoizedSerializedSize = (i6 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
            return;
        }
        throw new IllegalStateException(j.e(i6, "serialized size must be non-negative, was "));
    }

    public String toString() {
        String obj = super.toString();
        char[] cArr = I0.f14364a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        I0.c(this, sb, 0);
        return sb.toString();
    }

    public void writeTo(C0706w wVar) {
        W0 w02 = W0.f14450c;
        w02.getClass();
        Z0 a3 = w02.a(getClass());
        C0713z0 z0Var = wVar.f14579c;
        if (z0Var == null) {
            z0Var = new C0713z0(wVar);
        }
        a3.e(this, z0Var);
    }

    public static final <T extends C0656b0> boolean isInitialized(T t2, boolean z9) {
        byte byteValue = ((Byte) t2.dynamicMethod(C0653a0.f14470a)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        W0 w02 = W0.f14450c;
        w02.getClass();
        boolean c9 = w02.a(t2.getClass()).c(t2);
        if (z9) {
            t2.dynamicMethod(C0653a0.f14471b, c9 ? t2 : null);
        }
        return c9;
    }

    public final <MessageType extends C0656b0, BuilderType extends V> BuilderType createBuilder(MessageType messagetype) {
        return createBuilder().mergeFrom(messagetype);
    }

    public Object dynamicMethod(C0653a0 a0Var) {
        return dynamicMethod(a0Var, (Object) null, (Object) null);
    }

    public final C0656b0 getDefaultInstanceForType() {
        return (C0656b0) dynamicMethod(C0653a0.f14475f);
    }

    public final V newBuilderForType() {
        return (V) dynamicMethod(C0653a0.f14474e);
    }

    public final V toBuilder() {
        return ((V) dynamicMethod(C0653a0.f14474e)).mergeFrom(this);
    }

    public static <T extends C0656b0> T parseDelimitedFrom(T t2, InputStream inputStream, H h5) {
        T c9 = c(t2, inputStream, h5);
        b(c9);
        return c9;
    }

    public static C0686l0 mutableCopy(C0686l0 l0Var) {
        C0709x0 x0Var = (C0709x0) l0Var;
        int i6 = x0Var.f14585c;
        int i9 = i6 == 0 ? 10 : i6 * 2;
        if (i9 >= i6) {
            return new C0709x0(Arrays.copyOf(x0Var.f14584b, i9), x0Var.f14585c, true);
        }
        throw new IllegalArgumentException();
    }

    public static C0680j0 mutableCopy(C0680j0 j0Var) {
        S s3 = (S) j0Var;
        int i6 = s3.f14447c;
        int i9 = i6 == 0 ? 10 : i6 * 2;
        if (i9 >= i6) {
            return new S(Arrays.copyOf(s3.f14446b, i9), s3.f14447c, true);
        }
        throw new IllegalArgumentException();
    }

    public static <T extends C0656b0> T parseFrom(T t2, ByteBuffer byteBuffer) {
        return parseFrom(t2, byteBuffer, H.b());
    }

    public static C0671g0 mutableCopy(C0671g0 g0Var) {
        C0708x xVar = (C0708x) g0Var;
        int i6 = xVar.f14582c;
        int i9 = i6 == 0 ? 10 : i6 * 2;
        if (i9 >= i6) {
            return new C0708x(Arrays.copyOf(xVar.f14581b, i9), xVar.f14582c, true);
        }
        throw new IllegalArgumentException();
    }

    public static <T extends C0656b0> T parseFrom(T t2, C0691o oVar) {
        T parseFrom = parseFrom(t2, oVar, H.b());
        b(parseFrom);
        return parseFrom;
    }

    public static <T extends C0656b0> T parseFrom(T t2, C0691o oVar, H h5) {
        C0700t i6 = oVar.i();
        T parsePartialFrom = parsePartialFrom(t2, i6, h5);
        i6.a(0);
        b(parsePartialFrom);
        return parsePartialFrom;
    }

    public static C0668f0 mutableCopy(C0668f0 f0Var) {
        C0682k kVar = (C0682k) f0Var;
        int i6 = kVar.f14512c;
        int i9 = i6 == 0 ? 10 : i6 * 2;
        if (i9 >= i6) {
            return new C0682k(Arrays.copyOf(kVar.f14511b, i9), kVar.f14512c, true);
        }
        throw new IllegalArgumentException();
    }

    public static <T extends C0656b0> T parseFrom(T t2, byte[] bArr) {
        T d9 = d(t2, bArr, 0, bArr.length, H.b());
        b(d9);
        return d9;
    }

    public static <E> C0688m0 mutableCopy(C0688m0 m0Var) {
        int size = m0Var.size();
        return m0Var.n(size == 0 ? 10 : size * 2);
    }

    public static <T extends C0656b0> T parseFrom(T t2, byte[] bArr, H h5) {
        T d9 = d(t2, bArr, 0, bArr.length, h5);
        b(d9);
        return d9;
    }

    public int getSerializedSize() {
        return getSerializedSize((Z0) null);
    }

    public static <T extends C0656b0> T parsePartialFrom(T t2, C0700t tVar) {
        return parsePartialFrom(t2, tVar, H.b());
    }

    public static <T extends C0656b0> T parseFrom(T t2, InputStream inputStream) {
        T parsePartialFrom = parsePartialFrom(t2, C0700t.i(inputStream), H.b());
        b(parsePartialFrom);
        return parsePartialFrom;
    }

    public static <T extends C0656b0> T parseFrom(T t2, InputStream inputStream, H h5) {
        T parsePartialFrom = parsePartialFrom(t2, C0700t.i(inputStream), h5);
        b(parsePartialFrom);
        return parsePartialFrom;
    }

    public static <T extends C0656b0> T parseFrom(T t2, C0700t tVar) {
        return parseFrom(t2, tVar, H.b());
    }

    public static <T extends C0656b0> T parseFrom(T t2, C0700t tVar, H h5) {
        T parsePartialFrom = parsePartialFrom(t2, tVar, h5);
        b(parsePartialFrom);
        return parsePartialFrom;
    }
}
