package N7;

import L7.d;
import com.bumptech.glide.c;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.k;

public abstract class a implements d, d, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final d f4368a;

    public a(d dVar) {
        this.f4368a = dVar;
    }

    public d d(d dVar, Object obj) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public d e() {
        d dVar = this.f4368a;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    public StackTraceElement f() {
        int i6;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        Object obj;
        Integer num;
        int i9;
        e eVar = (e) getClass().getAnnotation(e.class);
        String str2 = null;
        if (eVar == null) {
            return null;
        }
        int v9 = eVar.v();
        if (v9 <= 1) {
            int i10 = -1;
            try {
                Field declaredField = getClass().getDeclaredField("label");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(this);
                if (obj2 instanceof Integer) {
                    num = (Integer) obj2;
                } else {
                    num = null;
                }
                if (num != null) {
                    i9 = num.intValue();
                } else {
                    i9 = 0;
                }
                i6 = i9 - 1;
            } catch (Exception unused) {
                i6 = -1;
            }
            if (i6 >= 0) {
                i10 = eVar.l()[i6];
            }
            f fVar = g.f4376b;
            f fVar2 = g.f4375a;
            if (fVar == null) {
                try {
                    f fVar3 = new f(Class.class.getDeclaredMethod("getModule", new Class[0]), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
                    g.f4376b = fVar3;
                    fVar = fVar3;
                } catch (Exception unused2) {
                    g.f4376b = fVar2;
                    fVar = fVar2;
                }
            }
            if (!(fVar == fVar2 || (method = fVar.f4372a) == null || (invoke = method.invoke(getClass(), new Object[0])) == null || (method2 = fVar.f4373b) == null || (invoke2 = method2.invoke(invoke, new Object[0])) == null)) {
                Method method3 = fVar.f4374c;
                if (method3 != null) {
                    obj = method3.invoke(invoke2, new Object[0]);
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str2 = (String) obj;
                }
            }
            if (str2 == null) {
                str = eVar.c();
            } else {
                str = str2 + '/' + eVar.c();
            }
            return new StackTraceElement(str, eVar.m(), eVar.f(), i10);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v9 + ". Please update the Kotlin standard library.").toString());
    }

    public abstract Object g(Object obj);

    public final void h(Object obj) {
        d dVar = this;
        while (true) {
            a aVar = (a) dVar;
            d dVar2 = aVar.f4368a;
            k.c(dVar2);
            try {
                obj = aVar.g(obj);
                if (obj == M7.a.f4149a) {
                    return;
                }
            } catch (Throwable th) {
                obj = c.f(th);
            }
            aVar.i();
            if (dVar2 instanceof a) {
                dVar = dVar2;
            } else {
                dVar2.h(obj);
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object f9 = f();
        if (f9 == null) {
            f9 = getClass().getName();
        }
        sb.append(f9);
        return sb.toString();
    }

    public void i() {
    }
}
