package com.google.android.gms.internal.measurement;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.measurement.h2  reason: case insensitive filesystem */
public abstract class C0555h2 extends S1 {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected M2 zzc = M2.f13286f;

    public C0555h2() {
        this.zza = 0;
    }

    public static C0555h2 l(Class cls) {
        Map map = zzd;
        C0555h2 h2Var = (C0555h2) map.get(cls);
        if (h2Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                h2Var = (C0555h2) map.get(cls);
            } catch (ClassNotFoundException e9) {
                throw new IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (h2Var == null) {
            h2Var = (C0555h2) ((C0555h2) R2.d(cls)).o(6);
            if (h2Var != null) {
                map.put(cls, h2Var);
            } else {
                throw new IllegalStateException();
            }
        }
        return h2Var;
    }

    public static void m(Class cls, C0555h2 h2Var) {
        h2Var.f();
        zzd.put(cls, h2Var);
    }

    public static Object n(Method method, S1 s12, Object... objArr) {
        try {
            return method.invoke(s12, objArr);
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

    public final int b(I2 i22) {
        if (e()) {
            int c9 = i22.c(this);
            if (c9 >= 0) {
                return c9;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(c9).length() + 42);
            sb.append("serialized size must be non-negative, was ");
            sb.append(c9);
            throw new IllegalStateException(sb.toString());
        }
        int i6 = this.zzb & Integer.MAX_VALUE;
        if (i6 != Integer.MAX_VALUE) {
            return i6;
        }
        int c10 = i22.c(this);
        if (c10 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | c10;
            return c10;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(c10).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(c10);
        throw new IllegalStateException(sb2.toString());
    }

    public final void d(Z1 z12) {
        I2 b9 = F2.f13236c.b(getClass());
        C0624v2 v2Var = z12.f13400e;
        if (v2Var == null) {
            v2Var = new C0624v2(z12);
        }
        b9.g(this, v2Var);
    }

    public final boolean e() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return F2.f13236c.b(getClass()).d(this, (C0555h2) obj);
    }

    public final void f() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final void g() {
        F2.f13236c.b(getClass()).b(this);
        f();
    }

    public final C0550g2 h() {
        return (C0550g2) o(5);
    }

    public final int hashCode() {
        if (e()) {
            return F2.f13236c.b(getClass()).h(this);
        }
        int i6 = this.zza;
        if (i6 != 0) {
            return i6;
        }
        int h5 = F2.f13236c.b(getClass()).h(this);
        this.zza = h5;
        return h5;
    }

    public final C0550g2 i() {
        C0550g2 g2Var = (C0550g2) o(5);
        g2Var.f(this);
        return g2Var;
    }

    public final void j() {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final int k() {
        int i6;
        if (e()) {
            i6 = F2.f13236c.b(getClass()).c(this);
            if (i6 < 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 42);
                sb.append("serialized size must be non-negative, was ");
                sb.append(i6);
                throw new IllegalStateException(sb.toString());
            }
        } else {
            i6 = this.zzb & Integer.MAX_VALUE;
            if (i6 == Integer.MAX_VALUE) {
                i6 = F2.f13236c.b(getClass()).c(this);
                if (i6 >= 0) {
                    this.zzb = (this.zzb & Integer.MIN_VALUE) | i6;
                } else {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + 42);
                    sb2.append("serialized size must be non-negative, was ");
                    sb2.append(i6);
                    throw new IllegalStateException(sb2.toString());
                }
            }
        }
        return i6;
    }

    public abstract Object o(int i6);

    public final String toString() {
        String obj = super.toString();
        char[] cArr = A2.f13195a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        A2.b(this, sb, 0);
        return sb.toString();
    }
}
