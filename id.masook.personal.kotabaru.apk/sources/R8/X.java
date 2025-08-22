package R8;

import H7.r;
import K3.g;
import K4.c;
import L7.d;
import android.support.v4.media.session.h;
import c1.K;
import f8.C0952h;
import id.masook.masookpersonal.data.remote.api.APIServices;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import z.e;

public abstract class X {

    /* renamed from: a  reason: collision with root package name */
    public static final Type[] f5176a = new Type[0];

    /* renamed from: b  reason: collision with root package name */
    public static boolean f5177b = true;

    /* renamed from: c  reason: collision with root package name */
    public static Constructor f5178c;

    public static final Object b(C0168d dVar, d dVar2) {
        C0952h hVar = new C0952h(1, K.p(dVar2));
        hVar.u();
        hVar.w(new r(dVar, 0));
        dVar.n0(new c((Object) hVar, 15));
        return hVar.t();
    }

    public static final Object c(C0168d dVar, d dVar2) {
        C0952h hVar = new C0952h(1, K.p(dVar2));
        hVar.u();
        hVar.w(new r(dVar, 1));
        dVar.n0(new C0182s(hVar));
        return hVar.t();
    }

    public static void d(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    public static boolean e(Type type, Type type2) {
        boolean z9;
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            if (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean equals = parameterizedType.getRawType().equals(parameterizedType2.getRawType());
            boolean equals2 = Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
            if (!z9 || !equals || !equals2) {
                return false;
            }
            return true;
        } else if (type instanceof GenericArrayType) {
            if (!(type2 instanceof GenericArrayType)) {
                return false;
            }
            return e(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
        } else if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            if (!Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) || !Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds())) {
                return false;
            }
            return true;
        } else if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        } else {
            TypeVariable typeVariable = (TypeVariable) type;
            TypeVariable typeVariable2 = (TypeVariable) type2;
            if (typeVariable.getGenericDeclaration() != typeVariable2.getGenericDeclaration() || !typeVariable.getName().equals(typeVariable2.getName())) {
                return false;
            }
            return true;
        }
    }

    public static Type f(Type type, Class<? super Object> cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i6 = 0; i6 < length; i6++) {
                Class cls3 = interfaces[i6];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i6];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return f(cls.getGenericInterfaces()[i6], interfaces[i6], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return f(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static Type g(int i6, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i6 < 0 || i6 >= actualTypeArguments.length) {
            StringBuilder r7 = h.r(i6, "Index ", " not in range [0,");
            r7.append(actualTypeArguments.length);
            r7.append(") for ");
            r7.append(parameterizedType);
            throw new IllegalArgumentException(r7.toString());
        }
        Type type = actualTypeArguments[i6];
        if (type instanceof WildcardType) {
            return ((WildcardType) type).getUpperBounds()[0];
        }
        return type;
    }

    public static Class h(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            throw new IllegalArgumentException();
        } else if (type instanceof GenericArrayType) {
            return Array.newInstance(h(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        } else {
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                return h(((WildcardType) type).getUpperBounds()[0]);
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
        }
    }

    public static Type i(Type type, Class cls) {
        Class<Map> cls2 = Map.class;
        if (cls2.isAssignableFrom(cls)) {
            return q(type, cls, f(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }

    public static boolean j(Type type) {
        String str;
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type j : ((ParameterizedType) type).getActualTypeArguments()) {
                if (j(j)) {
                    return true;
                }
            }
            return false;
        } else if (type instanceof GenericArrayType) {
            return j(((GenericArrayType) type).getGenericComponentType());
        } else {
            if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
                return true;
            }
            if (type == null) {
                str = "null";
            } else {
                str = type.getClass().getName();
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + str);
        }
    }

    public static Object k(Method method, Object obj, Object[] objArr) {
        Constructor constructor = f5178c;
        if (constructor == null) {
            constructor = g.f().getDeclaredConstructor(new Class[]{Class.class, Integer.TYPE});
            constructor.setAccessible(true);
            f5178c = constructor;
        }
        return g.l(constructor.newInstance(new Object[]{APIServices.class, -1})).unreflectSpecial(method, APIServices.class).bindTo(obj).invokeWithArguments(objArr);
    }

    public static boolean l(Annotation[] annotationArr, Class cls) {
        for (Annotation isInstance : annotationArr) {
            if (cls.isInstance(isInstance)) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(Type type) {
        if (!f5177b || type != r.class) {
            return false;
        }
        return true;
    }

    public static IllegalArgumentException n(Method method, Exception exc, String str, Object... objArr) {
        StringBuilder c9 = e.c(String.format(str, objArr), "\n    for method ");
        c9.append(method.getDeclaringClass().getSimpleName());
        c9.append(".");
        c9.append(method.getName());
        return new IllegalArgumentException(c9.toString(), exc);
    }

    public static IllegalArgumentException o(Method method, int i6, String str, Object... objArr) {
        String c9 = I.f5114b.c(method, i6);
        return n(method, (Exception) null, str + " (" + c9 + ")", objArr);
    }

    public static IllegalArgumentException p(Method method, Exception exc, int i6, String str, Object... objArr) {
        String c9 = I.f5114b.c(method, i6);
        return n(method, exc, str + " (" + c9 + ")", objArr);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: java.lang.reflect.Type[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v27, resolved type: java.lang.reflect.TypeVariable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v15, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v16, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v17, resolved type: java.lang.reflect.WildcardType} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0044 A[LOOP:0: B:1:0x0002->B:22:0x0044, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0043 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.reflect.Type q(java.lang.reflect.Type r8, java.lang.Class r9, java.lang.reflect.Type r10) {
        /*
            r0 = 0
            r1 = 1
        L_0x0002:
            boolean r2 = r10 instanceof java.lang.reflect.TypeVariable
            if (r2 == 0) goto L_0x0046
            java.lang.reflect.TypeVariable r10 = (java.lang.reflect.TypeVariable) r10
            java.lang.reflect.GenericDeclaration r2 = r10.getGenericDeclaration()
            boolean r3 = r2 instanceof java.lang.Class
            if (r3 == 0) goto L_0x0013
            java.lang.Class r2 = (java.lang.Class) r2
            goto L_0x0014
        L_0x0013:
            r2 = 0
        L_0x0014:
            if (r2 != 0) goto L_0x0018
        L_0x0016:
            r2 = r10
            goto L_0x0041
        L_0x0018:
            java.lang.reflect.Type r3 = f(r8, r9, r2)
            boolean r4 = r3 instanceof java.lang.reflect.ParameterizedType
            if (r4 == 0) goto L_0x0016
            java.lang.reflect.TypeVariable[] r2 = r2.getTypeParameters()
            r4 = 0
        L_0x0025:
            int r5 = r2.length
            if (r4 >= r5) goto L_0x003b
            r5 = r2[r4]
            boolean r5 = r10.equals(r5)
            if (r5 == 0) goto L_0x0039
            java.lang.reflect.ParameterizedType r3 = (java.lang.reflect.ParameterizedType) r3
            java.lang.reflect.Type[] r2 = r3.getActualTypeArguments()
            r2 = r2[r4]
            goto L_0x0041
        L_0x0039:
            int r4 = r4 + r1
            goto L_0x0025
        L_0x003b:
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException
            r8.<init>()
            throw r8
        L_0x0041:
            if (r2 != r10) goto L_0x0044
            return r2
        L_0x0044:
            r10 = r2
            goto L_0x0002
        L_0x0046:
            boolean r2 = r10 instanceof java.lang.Class
            if (r2 == 0) goto L_0x0064
            r2 = r10
            java.lang.Class r2 = (java.lang.Class) r2
            boolean r3 = r2.isArray()
            if (r3 == 0) goto L_0x0064
            java.lang.Class r10 = r2.getComponentType()
            java.lang.reflect.Type r8 = q(r8, r9, r10)
            if (r10 != r8) goto L_0x005e
            goto L_0x0063
        L_0x005e:
            R8.U r2 = new R8.U
            r2.<init>(r8)
        L_0x0063:
            return r2
        L_0x0064:
            boolean r2 = r10 instanceof java.lang.reflect.GenericArrayType
            if (r2 == 0) goto L_0x007b
            java.lang.reflect.GenericArrayType r10 = (java.lang.reflect.GenericArrayType) r10
            java.lang.reflect.Type r0 = r10.getGenericComponentType()
            java.lang.reflect.Type r8 = q(r8, r9, r0)
            if (r0 != r8) goto L_0x0075
            goto L_0x007a
        L_0x0075:
            R8.U r10 = new R8.U
            r10.<init>(r8)
        L_0x007a:
            return r10
        L_0x007b:
            boolean r2 = r10 instanceof java.lang.reflect.ParameterizedType
            if (r2 == 0) goto L_0x00ba
            java.lang.reflect.ParameterizedType r10 = (java.lang.reflect.ParameterizedType) r10
            java.lang.reflect.Type r2 = r10.getOwnerType()
            java.lang.reflect.Type r3 = q(r8, r9, r2)
            if (r3 == r2) goto L_0x008d
            r2 = 1
            goto L_0x008e
        L_0x008d:
            r2 = 0
        L_0x008e:
            java.lang.reflect.Type[] r4 = r10.getActualTypeArguments()
            int r5 = r4.length
        L_0x0093:
            if (r0 >= r5) goto L_0x00ad
            r6 = r4[r0]
            java.lang.reflect.Type r6 = q(r8, r9, r6)
            r7 = r4[r0]
            if (r6 == r7) goto L_0x00ab
            if (r2 != 0) goto L_0x00a9
            java.lang.Object r2 = r4.clone()
            r4 = r2
            java.lang.reflect.Type[] r4 = (java.lang.reflect.Type[]) r4
            r2 = 1
        L_0x00a9:
            r4[r0] = r6
        L_0x00ab:
            int r0 = r0 + r1
            goto L_0x0093
        L_0x00ad:
            if (r2 == 0) goto L_0x00b9
            R8.V r8 = new R8.V
            java.lang.reflect.Type r9 = r10.getRawType()
            r8.<init>(r3, r9, r4)
            r10 = r8
        L_0x00b9:
            return r10
        L_0x00ba:
            boolean r2 = r10 instanceof java.lang.reflect.WildcardType
            if (r2 == 0) goto L_0x0100
            java.lang.reflect.WildcardType r10 = (java.lang.reflect.WildcardType) r10
            java.lang.reflect.Type[] r2 = r10.getLowerBounds()
            java.lang.reflect.Type[] r3 = r10.getUpperBounds()
            int r4 = r2.length
            if (r4 != r1) goto L_0x00e5
            r3 = r2[r0]
            java.lang.reflect.Type r8 = q(r8, r9, r3)
            r9 = r2[r0]
            if (r8 == r9) goto L_0x0100
            R8.W r9 = new R8.W
            java.lang.reflect.Type[] r10 = new java.lang.reflect.Type[r1]
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            r10[r0] = r2
            java.lang.reflect.Type[] r1 = new java.lang.reflect.Type[r1]
            r1[r0] = r8
            r9.<init>(r10, r1)
            return r9
        L_0x00e5:
            int r2 = r3.length
            if (r2 != r1) goto L_0x0100
            r2 = r3[r0]
            java.lang.reflect.Type r8 = q(r8, r9, r2)     // Catch:{ all -> 0x00fe }
            r9 = r3[r0]
            if (r8 == r9) goto L_0x0100
            R8.W r9 = new R8.W
            java.lang.reflect.Type[] r10 = new java.lang.reflect.Type[r1]
            r10[r0] = r8
            java.lang.reflect.Type[] r8 = f5176a
            r9.<init>(r10, r8)
            return r9
        L_0x00fe:
            r8 = move-exception
            throw r8
        L_0x0100:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: R8.X.q(java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type):java.lang.reflect.Type");
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [N7.c] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x001f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void r(java.lang.Throwable r4, L7.d r5) {
        /*
            boolean r0 = r5 instanceof R8.C0183t
            if (r0 == 0) goto L_0x0013
            r0 = r5
            R8.t r0 = (R8.C0183t) r0
            int r1 = r0.f5205e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f5205e = r1
            goto L_0x0018
        L_0x0013:
            R8.t r0 = new R8.t
            r0.<init>(r5)
        L_0x0018:
            java.lang.Object r5 = r0.f5204d
            int r1 = r0.f5205e
            r2 = 1
            if (r1 == 0) goto L_0x0032
            if (r1 == r2) goto L_0x0029
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0029:
            com.bumptech.glide.c.p(r5)
            A1.a r4 = new A1.a
            r4.<init>()
            throw r4
        L_0x0032:
            com.bumptech.glide.c.p(r5)
            r0.f5205e = r2
            m8.e r5 = f8.F.f16199a
            L7.i r1 = r0.f4370b
            kotlin.jvm.internal.k.c(r1)
            U3.a r2 = new U3.a
            r3 = 15
            r2.<init>((java.lang.Object) r0, (java.lang.Object) r4, (int) r3)
            r5.x(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: R8.X.r(java.lang.Throwable, L7.d):void");
    }

    public static void s(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        } else if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        } else if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static String t(Type type) {
        if (type instanceof Class) {
            return ((Class) type).getName();
        }
        return type.toString();
    }

    public abstract void a(M m4, Object obj);
}
