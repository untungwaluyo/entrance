package U4;

import A1.c;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static final Type[] f5591a = new Type[0];

    public static Type a(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isArray()) {
                return new e(a(cls.getComponentType()));
            }
            return cls;
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new f(parameterizedType.getOwnerType(), (Class) parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        } else if (type instanceof GenericArrayType) {
            return new e(((GenericArrayType) type).getGenericComponentType());
        } else {
            if (!(type instanceof WildcardType)) {
                return type;
            }
            WildcardType wildcardType = (WildcardType) type;
            return new g(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
        }
    }

    public static void b(boolean z9) {
        if (!z9) {
            throw new IllegalArgumentException();
        }
    }

    public static void c(Type type) {
        boolean z9;
        if (!(type instanceof Class) || !((Class) type).isPrimitive()) {
            z9 = true;
        } else {
            z9 = false;
        }
        b(z9);
    }

    public static void d(String str) {
        if (str.length() > 10000) {
            throw new NumberFormatException("Number string too large: " + str.substring(0, 30) + "...");
        }
    }

    public static boolean e(Type type, Type type2) {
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
            if (!Objects.equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) || !parameterizedType.getRawType().equals(parameterizedType2.getRawType()) || !Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments())) {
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
            if (!Objects.equals(typeVariable.getGenericDeclaration(), typeVariable2.getGenericDeclaration()) || !typeVariable.getName().equals(typeVariable2.getName())) {
                return false;
            }
            return true;
        }
    }

    public static void f(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw c.f(it);
        }
    }

    public static Type g(Type type, Class<? super Object> cls, Class cls2) {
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
                    return g(cls.getGenericInterfaces()[i6], interfaces[i6], cls2);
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
                    return g(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static Class h(Type type) {
        String str;
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            b(rawType instanceof Class);
            return (Class) rawType;
        } else if (type instanceof GenericArrayType) {
            return Array.newInstance(h(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        } else {
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                return h(((WildcardType) type).getUpperBounds()[0]);
            }
            if (type == null) {
                str = "null";
            } else {
                str = type.getClass().getName();
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + str);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001a, code lost:
        throw new java.lang.RuntimeException(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        throw new java.lang.RuntimeException(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0026, code lost:
        throw new java.lang.RuntimeException(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002d, code lost:
        return S4.s.f5323a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0033, code lost:
        throw new java.lang.RuntimeException(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000d, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000f, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0011, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        r2 = e;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:6:0x000d A[ExcHandler: NumberFormatException (r2v6 'e' java.lang.NumberFormatException A[CUSTOM_DECLARE]), Splitter:B:0:0x0000] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x000f A[ExcHandler: IOException (r2v5 'e' java.io.IOException A[CUSTOM_DECLARE]), Splitter:B:0:0x0000] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0011 A[ExcHandler: c (r2v4 'e' a5.c A[CUSTOM_DECLARE]), Splitter:B:0:0x0000] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static S4.q i(a5.C0263a r2) {
        /*
            r2.z0()     // Catch:{ EOFException -> 0x0027, c -> 0x0011, IOException -> 0x000f, NumberFormatException -> 0x000d }
            r0 = 0
            V4.m r1 = V4.f0.f6040z     // Catch:{ EOFException -> 0x0013, c -> 0x0011, IOException -> 0x000f, NumberFormatException -> 0x000d }
            java.lang.Object r2 = r1.b(r2)     // Catch:{ EOFException -> 0x0013, c -> 0x0011, IOException -> 0x000f, NumberFormatException -> 0x000d }
            S4.q r2 = (S4.q) r2     // Catch:{ EOFException -> 0x0013, c -> 0x0011, IOException -> 0x000f, NumberFormatException -> 0x000d }
            return r2
        L_0x000d:
            r2 = move-exception
            goto L_0x0015
        L_0x000f:
            r2 = move-exception
            goto L_0x001b
        L_0x0011:
            r2 = move-exception
            goto L_0x0021
        L_0x0013:
            r2 = move-exception
            goto L_0x0029
        L_0x0015:
            S4.r r0 = new S4.r
            r0.<init>(r2)
            throw r0
        L_0x001b:
            S4.r r0 = new S4.r
            r0.<init>(r2)
            throw r0
        L_0x0021:
            S4.r r0 = new S4.r
            r0.<init>(r2)
            throw r0
        L_0x0027:
            r2 = move-exception
            r0 = 1
        L_0x0029:
            if (r0 == 0) goto L_0x002e
            S4.s r2 = S4.s.f5323a
            return r2
        L_0x002e:
            S4.r r0 = new S4.r
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: U4.h.i(a5.a):S4.q");
    }

    public static BigDecimal j(String str) {
        d(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs((long) bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: ".concat(str));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.Class} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: java.lang.reflect.Type[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: java.lang.Class} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: java.lang.Class} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v15, resolved type: java.lang.Class} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v19, resolved type: java.lang.Class} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v23, resolved type: java.lang.reflect.GenericArrayType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v24, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v25, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v26, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v27, resolved type: U4.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v28, resolved type: U4.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v29, resolved type: java.lang.reflect.ParameterizedType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v30, resolved type: java.lang.reflect.GenericArrayType} */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00da, code lost:
        if (r5 != false) goto L_0x00dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00dc, code lost:
        r11 = new U4.f(r4, (java.lang.Class) r12.getRawType(), r7);
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0146 A[EDGE_INSN: B:86:0x0146->B:80:0x0146 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.reflect.Type k(java.lang.reflect.Type r10, java.lang.Class r11, java.lang.reflect.Type r12, java.util.HashMap r13) {
        /*
            r0 = 0
            r1 = 1
            r2 = 0
            r3 = r2
        L_0x0004:
            boolean r4 = r12 instanceof java.lang.reflect.TypeVariable
            if (r4 == 0) goto L_0x005f
            r4 = r12
            java.lang.reflect.TypeVariable r4 = (java.lang.reflect.TypeVariable) r4
            java.lang.Object r5 = r13.get(r4)
            java.lang.reflect.Type r5 = (java.lang.reflect.Type) r5
            if (r5 == 0) goto L_0x001a
            java.lang.Class r10 = java.lang.Void.TYPE
            if (r5 != r10) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            r12 = r5
        L_0x0019:
            return r12
        L_0x001a:
            java.lang.Class r12 = java.lang.Void.TYPE
            r13.put(r4, r12)
            if (r3 != 0) goto L_0x0022
            r3 = r4
        L_0x0022:
            java.lang.reflect.GenericDeclaration r12 = r4.getGenericDeclaration()
            boolean r5 = r12 instanceof java.lang.Class
            if (r5 == 0) goto L_0x002d
            java.lang.Class r12 = (java.lang.Class) r12
            goto L_0x002e
        L_0x002d:
            r12 = r2
        L_0x002e:
            if (r12 != 0) goto L_0x0032
        L_0x0030:
            r12 = r4
            goto L_0x005b
        L_0x0032:
            java.lang.reflect.Type r5 = g(r10, r11, r12)
            boolean r6 = r5 instanceof java.lang.reflect.ParameterizedType
            if (r6 == 0) goto L_0x0030
            java.lang.reflect.TypeVariable[] r12 = r12.getTypeParameters()
            int r6 = r12.length
            r7 = 0
        L_0x0040:
            if (r7 >= r6) goto L_0x0055
            r8 = r12[r7]
            boolean r8 = r4.equals(r8)
            if (r8 == 0) goto L_0x0053
            java.lang.reflect.ParameterizedType r5 = (java.lang.reflect.ParameterizedType) r5
            java.lang.reflect.Type[] r12 = r5.getActualTypeArguments()
            r12 = r12[r7]
            goto L_0x005b
        L_0x0053:
            int r7 = r7 + r1
            goto L_0x0040
        L_0x0055:
            java.util.NoSuchElementException r10 = new java.util.NoSuchElementException
            r10.<init>()
            throw r10
        L_0x005b:
            if (r12 != r4) goto L_0x0004
            goto L_0x0146
        L_0x005f:
            boolean r2 = r12 instanceof java.lang.Class
            if (r2 == 0) goto L_0x0085
            r2 = r12
            java.lang.Class r2 = (java.lang.Class) r2
            boolean r4 = r2.isArray()
            if (r4 == 0) goto L_0x0085
            java.lang.Class r12 = r2.getComponentType()
            java.lang.reflect.Type r10 = k(r10, r11, r12, r13)
            boolean r11 = java.util.Objects.equals(r12, r10)
            if (r11 == 0) goto L_0x007d
            r12 = r2
            goto L_0x0146
        L_0x007d:
            U4.e r11 = new U4.e
            r11.<init>(r10)
        L_0x0082:
            r12 = r11
            goto L_0x0146
        L_0x0085:
            boolean r2 = r12 instanceof java.lang.reflect.GenericArrayType
            if (r2 == 0) goto L_0x00a1
            java.lang.reflect.GenericArrayType r12 = (java.lang.reflect.GenericArrayType) r12
            java.lang.reflect.Type r0 = r12.getGenericComponentType()
            java.lang.reflect.Type r10 = k(r10, r11, r0, r13)
            boolean r11 = java.util.Objects.equals(r0, r10)
            if (r11 == 0) goto L_0x009b
            goto L_0x0146
        L_0x009b:
            U4.e r11 = new U4.e
            r11.<init>(r10)
            goto L_0x0082
        L_0x00a1:
            boolean r2 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r2 == 0) goto L_0x00e8
            java.lang.reflect.ParameterizedType r12 = (java.lang.reflect.ParameterizedType) r12
            java.lang.reflect.Type r2 = r12.getOwnerType()
            java.lang.reflect.Type r4 = k(r10, r11, r2, r13)
            boolean r2 = java.util.Objects.equals(r4, r2)
            java.lang.reflect.Type[] r5 = r12.getActualTypeArguments()
            int r6 = r5.length
            r7 = r5
            r5 = 0
        L_0x00ba:
            if (r0 >= r6) goto L_0x00d8
            r8 = r7[r0]
            java.lang.reflect.Type r8 = k(r10, r11, r8, r13)
            r9 = r7[r0]
            boolean r9 = java.util.Objects.equals(r8, r9)
            if (r9 != 0) goto L_0x00d6
            if (r5 != 0) goto L_0x00d4
            java.lang.Object r5 = r7.clone()
            r7 = r5
            java.lang.reflect.Type[] r7 = (java.lang.reflect.Type[]) r7
            r5 = 1
        L_0x00d4:
            r7[r0] = r8
        L_0x00d6:
            int r0 = r0 + r1
            goto L_0x00ba
        L_0x00d8:
            if (r2 == 0) goto L_0x00dc
            if (r5 == 0) goto L_0x0146
        L_0x00dc:
            java.lang.reflect.Type r10 = r12.getRawType()
            java.lang.Class r10 = (java.lang.Class) r10
            U4.f r11 = new U4.f
            r11.<init>(r4, r10, r7)
            goto L_0x0082
        L_0x00e8:
            boolean r2 = r12 instanceof java.lang.reflect.WildcardType
            if (r2 == 0) goto L_0x0146
            java.lang.reflect.WildcardType r12 = (java.lang.reflect.WildcardType) r12
            java.lang.reflect.Type[] r2 = r12.getLowerBounds()
            java.lang.reflect.Type[] r4 = r12.getUpperBounds()
            int r5 = r2.length
            if (r5 != r1) goto L_0x011f
            r4 = r2[r0]
            java.lang.reflect.Type r10 = k(r10, r11, r4, r13)
            r11 = r2[r0]
            if (r10 == r11) goto L_0x0146
            boolean r11 = r10 instanceof java.lang.reflect.WildcardType
            if (r11 == 0) goto L_0x010e
            java.lang.reflect.WildcardType r10 = (java.lang.reflect.WildcardType) r10
            java.lang.reflect.Type[] r10 = r10.getLowerBounds()
            goto L_0x0113
        L_0x010e:
            java.lang.reflect.Type[] r11 = new java.lang.reflect.Type[r1]
            r11[r0] = r10
            r10 = r11
        L_0x0113:
            U4.g r12 = new U4.g
            java.lang.reflect.Type[] r11 = new java.lang.reflect.Type[r1]
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            r11[r0] = r1
            r12.<init>(r11, r10)
            goto L_0x0146
        L_0x011f:
            int r2 = r4.length
            if (r2 != r1) goto L_0x0146
            r2 = r4[r0]
            java.lang.reflect.Type r10 = k(r10, r11, r2, r13)     // Catch:{ all -> 0x0144 }
            r11 = r4[r0]
            if (r10 == r11) goto L_0x0146
            boolean r11 = r10 instanceof java.lang.reflect.WildcardType
            if (r11 == 0) goto L_0x0137
            java.lang.reflect.WildcardType r10 = (java.lang.reflect.WildcardType) r10
            java.lang.reflect.Type[] r10 = r10.getUpperBounds()
            goto L_0x013c
        L_0x0137:
            java.lang.reflect.Type[] r11 = new java.lang.reflect.Type[r1]
            r11[r0] = r10
            r10 = r11
        L_0x013c:
            U4.g r12 = new U4.g
            java.lang.reflect.Type[] r11 = f5591a
            r12.<init>(r10, r11)
            goto L_0x0146
        L_0x0144:
            r10 = move-exception
            throw r10
        L_0x0146:
            if (r3 == 0) goto L_0x014b
            r13.put(r3, r12)
        L_0x014b:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: U4.h.k(java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type, java.util.HashMap):java.lang.reflect.Type");
    }

    public static String l(Type type) {
        if (type instanceof Class) {
            return ((Class) type).getName();
        }
        return type.toString();
    }

    public static Class m(Class cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        if (cls == Void.TYPE) {
            return Void.class;
        }
        return cls;
    }
}
