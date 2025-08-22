package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.j;

/* renamed from: androidx.datastore.preferences.protobuf.u  reason: case insensitive filesystem */
public abstract class C0296u extends C0277a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, C0296u> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected b0 unknownFields = b0.f7410f;

    public C0296u() {
        this.memoizedHashCode = 0;
    }

    public static C0296u f(Class cls) {
        C0296u uVar = defaultInstanceMap.get(cls);
        if (uVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                uVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e9) {
                throw new IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (uVar == null) {
            uVar = (C0296u) ((C0296u) h0.d(cls)).e(6);
            if (uVar != null) {
                defaultInstanceMap.put(cls, uVar);
            } else {
                throw new IllegalStateException();
            }
        }
        return uVar;
    }

    public static Object g(Method method, C0277a aVar, Object... objArr) {
        try {
            return method.invoke(aVar, objArr);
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

    public static final boolean h(C0296u uVar, boolean z9) {
        byte byteValue = ((Byte) uVar.e(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        Q q5 = Q.f7380c;
        q5.getClass();
        boolean c9 = q5.a(uVar.getClass()).c(uVar);
        if (z9) {
            uVar.e(2);
        }
        return c9;
    }

    public static void l(Class cls, C0296u uVar) {
        uVar.j();
        defaultInstanceMap.put(cls, uVar);
    }

    public final int a(U u9) {
        int i6;
        int i9;
        if (i()) {
            if (u9 == null) {
                Q q5 = Q.f7380c;
                q5.getClass();
                i9 = q5.a(getClass()).h(this);
            } else {
                i9 = u9.h(this);
            }
            if (i9 >= 0) {
                return i9;
            }
            throw new IllegalStateException(j.e(i9, "serialized size must be non-negative, was "));
        }
        int i10 = this.memoizedSerializedSize;
        if ((i10 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i10 & Integer.MAX_VALUE;
        }
        if (u9 == null) {
            Q q9 = Q.f7380c;
            q9.getClass();
            i6 = q9.a(getClass()).h(this);
        } else {
            i6 = u9.h(this);
        }
        m(i6);
        return i6;
    }

    public final void b(C0287k kVar) {
        Q q5 = Q.f7380c;
        q5.getClass();
        U a3 = q5.a(getClass());
        D d9 = kVar.f7457a;
        if (d9 == null) {
            d9 = new D(kVar);
        }
        a3.d(this, d9);
    }

    public final void c() {
        this.memoizedHashCode = 0;
    }

    public final void d() {
        m(Integer.MAX_VALUE);
    }

    public abstract Object e(int i6);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Q q5 = Q.f7380c;
        q5.getClass();
        return q5.a(getClass()).g(this, (C0296u) obj);
    }

    public final int hashCode() {
        if (i()) {
            Q q5 = Q.f7380c;
            q5.getClass();
            return q5.a(getClass()).e(this);
        }
        if (this.memoizedHashCode == 0) {
            Q q9 = Q.f7380c;
            q9.getClass();
            this.memoizedHashCode = q9.a(getClass()).e(this);
        }
        return this.memoizedHashCode;
    }

    public final boolean i() {
        if ((this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0) {
            return true;
        }
        return false;
    }

    public final void j() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final C0296u k() {
        return (C0296u) e(4);
    }

    public final void m(int i6) {
        if (i6 >= 0) {
            this.memoizedSerializedSize = (i6 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
            return;
        }
        throw new IllegalStateException(j.e(i6, "serialized size must be non-negative, was "));
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = K.f7360a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        K.c(this, sb, 0);
        return sb.toString();
    }
}
