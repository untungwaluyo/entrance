package com.facetec.sdk;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.h;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import com.facetec.sdk.bu;
import com.facetec.sdk.et;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

public final class fa {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static long f11177a = -2295955018397429413L;

    /* renamed from: b  reason: collision with root package name */
    private static char[] f11178b = {2927, 2936, 2923, 2942, 2913, 2924, 2922, 2987, 2921, 2941, 2925, 2916, 2915, 2940, 2926, 2896, 2986, 2912, 2917, 2918, 2980, 2943, 2914, 2984, 2899, 2898, 2920, 2990, 2938, 2963, 2897, 2934, 2985, 2960, 2932, 2982, 2903, 2919, 2957};

    /* renamed from: f  reason: collision with root package name */
    private static int f11179f = 11144153;

    /* renamed from: g  reason: collision with root package name */
    private static boolean f11180g = true;

    /* renamed from: h  reason: collision with root package name */
    private static boolean f11181h = true;

    /* renamed from: i  reason: collision with root package name */
    private static int f11182i = 0;
    private static int j = 1;

    /* renamed from: c  reason: collision with root package name */
    private final List<et> f11183c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f11184d;

    /* renamed from: e  reason: collision with root package name */
    private final Map<Type, ei<?>> f11185e;

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$e(byte r6, int r7, int r8) {
        /*
            int r6 = r6 + 66
            int r7 = r7 * 3
            int r0 = 1 - r7
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r1 = $$c
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            r3 = -1
            if (r1 != 0) goto L_0x0018
            r3 = r1
            r4 = -1
            r1 = r8
            goto L_0x002d
        L_0x0018:
            int r3 = r3 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L_0x0025
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L_0x0025:
            byte r4 = r1[r8]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L_0x002d:
            int r6 = r6 + r8
            int r8 = r1 + 1
            r1 = r3
            r3 = r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fa.$$e(byte, int, int):java.lang.String");
    }

    static {
        init$1();
        init$0();
    }

    public fa(Map<Type, ei<?>> map, boolean z9, List<et> list) {
        this.f11185e = map;
        this.f11184d = z9;
        this.f11183c = list;
    }

    private static <T> fk<T> b(Class<? super T> cls, et.c cVar) {
        if (Modifier.isAbstract(cls.getModifiers())) {
            int i6 = j + 5;
            f11182i = i6 % 128;
            if (i6 % 2 == 0) {
                return null;
            }
            throw null;
        }
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            int i9 = f11182i + 35;
            j = i9 % 128;
            if (i9 % 2 != 0) {
                et.c cVar2 = et.c.ALLOW;
                if (cVar != cVar2) {
                    int i10 = f11182i + 25;
                    j = i10 % 128;
                    if (i10 % 2 == 0) {
                        fl.b(declaredConstructor, (Object) null);
                        throw null;
                    } else if (!fl.b(declaredConstructor, (Object) null) || (cVar == et.c.BLOCK_ALL && !Modifier.isPublic(declaredConstructor.getModifiers()))) {
                        StringBuilder sb = new StringBuilder("Unable to invoke no-args constructor of ");
                        sb.append(cls);
                        sb.append("; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
                        final String obj = sb.toString();
                        return new fk<T>() {

                            /* renamed from: a  reason: collision with root package name */
                            public static int f11225a;

                            /* renamed from: b  reason: collision with root package name */
                            public static int f11226b;

                            public static int d() {
                                int i6 = f11226b;
                                int i9 = i6 % 9101555;
                                f11226b = i6 + 1;
                                if (i9 != 0) {
                                    return f11225a;
                                }
                                int uptimeMillis = (int) SystemClock.uptimeMillis();
                                f11225a = uptimeMillis;
                                return uptimeMillis;
                            }

                            public final T a() {
                                throw new eg(obj);
                            }
                        };
                    }
                }
                if (cVar == cVar2) {
                    int i11 = f11182i + 35;
                    j = i11 % 128;
                    if (i11 % 2 != 0) {
                        final String c9 = ge.c((Constructor<?>) declaredConstructor);
                        if (c9 != null) {
                            return new fk<T>() {

                                /* renamed from: a  reason: collision with root package name */
                                public static int f11222a;

                                /* renamed from: c  reason: collision with root package name */
                                public static int f11223c;

                                public static int b() {
                                    int i6 = f11223c;
                                    int i9 = i6 % 8474085;
                                    f11223c = i6 + 1;
                                    if (i9 != 0) {
                                        return f11222a;
                                    }
                                    int myPid = Process.myPid();
                                    f11222a = myPid;
                                    return myPid;
                                }

                                public final T a() {
                                    throw new eg(c9);
                                }
                            };
                        }
                    } else {
                        ge.c((Constructor<?>) declaredConstructor);
                        throw null;
                    }
                }
                return new fk<T>() {

                    /* renamed from: a  reason: collision with root package name */
                    public static int f11231a;

                    /* renamed from: b  reason: collision with root package name */
                    public static int f11232b;

                    public static int e() {
                        int i6 = f11232b;
                        int i9 = i6 % 8130259;
                        f11232b = i6 + 1;
                        if (i9 != 0) {
                            return f11231a;
                        }
                        int i10 = h.i(1330228345);
                        f11231a = i10;
                        return i10;
                    }

                    public final T a() {
                        try {
                            return declaredConstructor.newInstance(new Object[0]);
                        } catch (InstantiationException e9) {
                            StringBuilder sb = new StringBuilder("Failed to invoke constructor '");
                            sb.append(ge.e(declaredConstructor));
                            sb.append("' with no args");
                            throw new RuntimeException(sb.toString(), e9);
                        } catch (InvocationTargetException e10) {
                            StringBuilder sb2 = new StringBuilder("Failed to invoke constructor '");
                            sb2.append(ge.e(declaredConstructor));
                            sb2.append("' with no args");
                            throw new RuntimeException(sb2.toString(), e10.getCause());
                        } catch (IllegalAccessException e11) {
                            throw ge.b(e11);
                        }
                    }
                };
            }
            et.c cVar3 = et.c.ALLOW;
            throw null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static String c(Class<?> cls) {
        f11182i = (j + 15) % 128;
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        j = (f11182i + 39) % 128;
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r45v0, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v0, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v33, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v8, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v88, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v76, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v78, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v153, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v154, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v200, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v192, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v156, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v158, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v17, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v223, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v224, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v225, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v226, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v227, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v143, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v250, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v251, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v252, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v253, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v14, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v15, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v26, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v27, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v28, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v35, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v36, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v167, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v168, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v95, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v285, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v96, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v173, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v254, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v108, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v18, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v12, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v19, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v20, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v13, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v14, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v21, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v128, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v304, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v129, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v204, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v281, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v180, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v230, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v30, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v22, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v24, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v15, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v16, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v17, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v231, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v232, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v126, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v127, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v245, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v302, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v315, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v303, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v304, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v305, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v306, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v307, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v308, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v246, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v247, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v248, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v318, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v193, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v138, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v194, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v195, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v139, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v249, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v250, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v251, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v252, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v323, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v97, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v1, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v2, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v2, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v142, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v143, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v144, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v145, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v146, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v98, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v99, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v324, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v325, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v326, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v327, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v148, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v161, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v162, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v184, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v185, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v203, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v186, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v321, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v258, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v346, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v347, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v348, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v293, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v245, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v246, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v214, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v247, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v369, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v319, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v271, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v147, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v272, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v220, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v394, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v396, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v1, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v2, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v305, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v306, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v3, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v4, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v10, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v11, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v12, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v350, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v264, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v380, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v495, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v32, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v33, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v34, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v35, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v46, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v47, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v279, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v509, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v510, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v511, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v36, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v4, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v5, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v50, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v51, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v37, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v38, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v52, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v445, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v39, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v40, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v41, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v42, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v270, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v302, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v553, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v277, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v554, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v315, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v497, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v326, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v600, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v289, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v601, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v342, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v521, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v424, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v297, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v365, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v310, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v382, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v656, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v657, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v658, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v484, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v659, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v435, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v315, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v436, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v564, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v491, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v448, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v154, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v319, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v449, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v412, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v586, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v602, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v66, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v67, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v68, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v512, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v513, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v209, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v514, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v441, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v619, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v623, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v624, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v35, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v729, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v731, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v732, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v123, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v124, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v751, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v610, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v222, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v611, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v612, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v223, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v234, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v224, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v225, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v360, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v226, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v227, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v228, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v361, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v613, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v614, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v615, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v616, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v308, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v309, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v310, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v311, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v312, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v313, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v661, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v314, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v315, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v662, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v237, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r44v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r44v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v554, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v555, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v556, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v569, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v676, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v570, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v571, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v572, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v677, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v238, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v678, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v679, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v239, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v573, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v574, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v575, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v576, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v577, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v578, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v752, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v753, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v754, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v259, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v377, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v260, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v261, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v262, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v378, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v755, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v756, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v639, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v640, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v451, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v757, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v758, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v759, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v760, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v761, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v762, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v39, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v271, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v272, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v806, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v714, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v671, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v476, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v477, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v479, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v480, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v482, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v483, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v834, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v490, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v491, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v703, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v733, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v704, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v734, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v705, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v706, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v707, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v708, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v709, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v710, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v711, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v494, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v394, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v265, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v395, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v396, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v266, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v712, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v713, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v714, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v715, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v301, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v735, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v736, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v737, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v495, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v510, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v522, resolved type: java.lang.Class[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v526, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v902, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v903, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v544, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v904, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v791, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v753, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v611, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v612, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v549, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v613, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v802, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v775, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v778, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v779, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v780, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v781, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v782, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v642, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v643, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v794, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v935, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r48v9, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v83, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v85, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v56, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v450, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v451, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v593, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v861, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v390, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r48v22, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v391, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v392, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v1, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v2, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v3, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v958, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v5, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v6, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v760, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v761, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v762, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v763, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v764, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v93, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v94, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v6, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v7, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v8, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v990, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v991, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v697, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v698, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v699, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v700, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v701, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v7, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v96, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v97, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v550, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v551, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v552, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v553, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v554, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1032, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1033, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1034, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1035, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1036, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v739, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v740, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v741, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v742, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v743, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v507, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v508, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v8, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v9, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v105, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v791, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v792, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v793, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v10, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r48v51, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v122, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v108, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v72, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v73, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v109, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v74, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v75, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v11, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v12, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r48v52, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r48v53, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v13, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v35, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r48v54, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r48v55, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v36, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v433, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v434, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v435, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v37, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v436, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v816, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v817, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v818, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v819, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v820, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v15, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v851, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v852, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v854, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v855, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v856, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v857, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v858, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v859, resolved type: java.lang.Class[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0a9a, code lost:
        if (((r2 & r3) | (r2 ^ r3)) == 1) goto L_0x0b9f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0b9d, code lost:
        if (((r1 & r2) | (r1 ^ r2)) == 1) goto L_0x0b9f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0ba4, code lost:
        r2 = r39;
        r13 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x1415, code lost:
        if (((r1 & r2) | (r1 ^ r2)) != 477111747) goto L_0x151e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x1519, code lost:
        if (((r1 & r2) | (r1 ^ r2)) != 477111747) goto L_0x151e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x162c, code lost:
        if (r6 != r1) goto L_0x162e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x162e, code lost:
        r1 = 0;
        r13 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x1632, code lost:
        if (r13 >= 28) goto L_0x1770;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x1634, code lost:
        r2 = f11182i;
        j = ((r2 ^ 51) + ((r2 & 51) << 1)) % 128;
        r2 = r3[r13];
        r6 = -(android.os.Process.getElapsedCpuTime() > 0 ? 1 : (android.os.Process.getElapsedCpuTime() == 0 ? 0 : -1));
        r7 = ((r6 | 128) << 1) - (r6 ^ 128);
        r6 = new java.lang.Object[1];
        m((java.lang.String) null, (int[]) null, r7, "", r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:?, code lost:
        r6 = new java.lang.Object[]{((java.lang.String) r6[0]).concat(java.lang.String.valueOf(r2))};
        r4 = com.facetec.sdk.jf.c(649460466);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x1670, code lost:
        if (r4 != null) goto L_0x16b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x1672, code lost:
        r48 = android.widget.ExpandableListView.getPackedPositionType(0) + 23;
        r7 = (byte) ($$b & 3);
        r8 = (byte) (r7 - 3);
        r12 = new java.lang.Object[1];
        k(r7, r8, (byte) (r8 + 1), r12);
        r4 = com.facetec.sdk.jf.c(r48, (char) (24219 - (android.view.ViewConfiguration.getEdgeSlop() >> 16)), android.view.KeyEvent.normalizeMetaState(0) + 2019, -164708644, false, (java.lang.String) r12[0], new java.lang.Class[]{r43});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x16b4, code lost:
        r4 = ((java.lang.Long) ((java.lang.reflect.Method) r4).invoke((java.lang.Object) null, r6)).longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:202:0x16c1, code lost:
        r6 = (long) -747093855;
        r14 = (long) 85;
        r14 = (r14 * r4) + (r14 * r6);
        r10 = r3;
        r2 = (long) -84;
        r27 = r6 ^ r41;
        r48 = r4 ^ r41;
        r8 = (long) ((int) java.lang.Runtime.getRuntime().maxMemory());
        r52 = r8 ^ r41;
        r50 = r6 | r4;
        r4 = (r52 | r4) ^ r41;
        r6 = ((((long) 84) * (r4 | (r50 ^ r41))) + ((r2 * ((r6 | ((r48 | r8) ^ r41)) | r4)) + (((((((r27 | r48) ^ r41) | ((r27 | r52) ^ r41)) | ((r48 | r52) ^ r41)) | ((r50 | r8) ^ r41)) * r2) + r14))) + ((long) -119407125);
        r2 = ((int) (r6 >> 32)) & (((~(2101171710 | r11)) * 566) + ((((~(1832473974 | r11)) | 268697736) * -566) - 1098677670));
        r3 = ((int) r6) & ((((~(1972799132 | r11)) | 174600290) * 116) + (((535572722 | r11) * 116) + (((~(r38 | -1611826701)) * -116) + 2072280017)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x175c, code lost:
        if (((r2 & r3) | (r2 ^ r3)) != 0) goto L_0x1760;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x175e, code lost:
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x1760, code lost:
        r2 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:206:0x1761, code lost:
        r1 = (r1 - (~r2)) - 1;
        r13 = (((r13 | -52) << 1) - (r13 ^ -52)) + 53;
        r3 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x1779, code lost:
        if (((double) r1) < 25.2d) goto L_0x177d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x177b, code lost:
        r13 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x177d, code lost:
        r13 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x177e, code lost:
        if (r13 == true) goto L_0x1781;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x1781, code lost:
        r13 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:343:0x20e5, code lost:
        if ((!r13 ? '\\' : 8) != '\\') goto L_0x20ed;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:368:0x2193, code lost:
        if (r4.equals((java.lang.String) r6[0]) == false) goto L_0x20e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:411:0x22bc, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:412:0x22bd, code lost:
        r6 = r38;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:418:0x22cd, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:419:0x22ce, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:531:0x2ba7, code lost:
        if (r8 != null) goto L_0x2b94;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:559:?, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:560:0x2c91, code lost:
        r2 = f11182i;
        j = (((r2 | 49) << 1) - (r2 ^ 49)) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0670, code lost:
        if (((r1 & r2) | (r1 ^ r2)) != 477111747) goto L_0x067b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0786, code lost:
        if (((r2 & r3) | (r2 ^ r3)) != 477111747) goto L_0x0788;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:720:0x3b76, code lost:
        if (((r2 & r3) | (r2 ^ r3)) != 0) goto L_0x3c77;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:728:0x3c75, code lost:
        if (((r2 & r3) | (r2 ^ r3)) != 0) goto L_0x3c77;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:733:?, code lost:
        r3 = com.facetec.sdk.jf.c(-1973610220);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:734:0x3d33, code lost:
        if (r3 != null) goto L_0x3d76;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:735:0x3d35, code lost:
        r45 = 23 - (android.os.Process.myTid() >> 22);
        r1 = (char) (36277 - android.text.TextUtils.indexOf(r1, r1, 0, 0));
        r2 = android.view.View.MeasureSpec.getSize(0) + 1466;
        r3 = (byte) ($$b & 3);
        r4 = (byte) (r3 - 3);
        r8 = new java.lang.Object[1];
        k(r3, r4, (byte) (r4 + 1), r8);
        r3 = com.facetec.sdk.jf.c(r45, r1, r2, 1522949434, false, (java.lang.String) r8[0], new java.lang.Class[0]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:736:0x3d76, code lost:
        r1 = ((java.lang.Long) ((java.lang.reflect.Method) r3).invoke((java.lang.Object) null, (java.lang.Object[]) null)).longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:737:0x3d83, code lost:
        r3 = (long) -61724806;
        r8 = (long) 471;
        r8 = (r8 * r1) + (r8 * r3);
        r14 = (long) -470;
        r25 = r1 ^ r41;
        r5 = (long) ((int) java.lang.Thread.currentThread().getId());
        r1 = (((r5 ^ r41) | r3) | r1) ^ r41;
        r8 = ((((long) 470) * (r1 | (((r25 | r3) | r5) ^ r41))) + ((r14 * (((((r3 ^ r41) | r25) ^ r41) | ((r25 | r5) ^ r41)) | r1)) + (((r3 | r1) * r14) + r8))) + ((long) -1544224609);
        r1 = (int) java.lang.Runtime.getRuntime().freeMemory();
        r1 = ((((~(r1 | -670966712)) | 766259699) * 376) + ((((~((~r1) | 670966711)) | -805188600) * -376) + (((-173150789 | r1) * 376) - 2088991750))) & ((int) (r8 >> 32));
        r2 = ((int) r8) & ((((~(600451430 | r7)) | 270533633) * 983) + ((((~(836774979 | r7)) | 600451430) * -983) + 749420840));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:738:0x3e22, code lost:
        if (((r1 & r2) | (r1 ^ r2)) == 0) goto L_0x3e86;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:739:0x3e24, code lost:
        r1 = new java.lang.Object[4];
        r3 = new int[1];
        r1[1] = r3;
        r4 = new int[1];
        r1[2] = r4;
        r5 = new int[1];
        r1[3] = r5;
        r5[0] = r11;
        r4[0] = (~(r11 & 279)) & (r11 | 279);
        r1[0] = null;
        r2 = android.support.v4.media.session.h.k(~(-2228537 | r11), 283, (((~(-70648121 | r11)) | 68419584) * -283) - 1858258825, 16);
        r5 = (r2 ^ -445850041) + ((r2 & -445850041) << 1);
        r2 = (r5 << 13) ^ r5;
        r4 = r2 >>> 17;
        r2 = ((~r2) & r4) | ((~r4) & r2);
        r4 = r2 << 5;
        r3[0] = ((~r2) & r4) | ((~r4) & r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:740:0x3e85, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:743:?, code lost:
        r2 = new java.lang.Object[4];
        r2[3] = 16777216;
        r2[2] = -445850041;
        r2[1] = r78;
        r2[0] = java.lang.Integer.valueOf(r77);
        r1 = com.facetec.sdk.jf.c(2007935931);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:744:0x3ead, code lost:
        if (r1 != null) goto L_0x3f07;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:745:0x3eaf, code lost:
        r6 = java.lang.Integer.TYPE;
        r1 = com.facetec.sdk.jf.c(24 - (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (android.graphics.drawable.Drawable.resolveOpacity(0, 0) + 35514), 2089 - (android.view.ViewConfiguration.getPressedStateDuration() >> 16), -1489637483, false, (java.lang.String) null, new java.lang.Class[]{r6, (java.lang.Class) com.facetec.sdk.jf.e((android.view.ViewConfiguration.getEdgeSlop() >> 16) + 24, (char) (android.view.ViewConfiguration.getEdgeSlop() >> 16), android.view.View.MeasureSpec.makeMeasureSpec(0, 0) + 2065), r6, r6});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:746:0x3f07, code lost:
        r1 = ((java.lang.reflect.Constructor) r1).newInstance(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:748:?, code lost:
        r2 = -(-(android.view.KeyEvent.getMaxKeyCode() >> 16));
        r5 = new java.lang.Object[1];
        m((java.lang.String) null, (int[]) null, (r2 ^ 127) + ((r2 & 127) << 1), "§¦", r5);
        r3 = java.lang.Class.forName((java.lang.String) r5[0]);
        r8 = new java.lang.Object[1];
        l("市䍘撪ؔ⭱", 7516 - (~(-android.view.View.MeasureSpec.getMode(0))), r8);
        r3.getMethod((java.lang.String) r8[0], (java.lang.Class[]) null).invoke(r1, (java.lang.Object[]) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:749:0x3f4a, code lost:
        r1 = new java.lang.Object[4];
        r3 = new int[1];
        r1[1] = r3;
        r4 = new int[1];
        r1[2] = r4;
        r5 = new int[1];
        r1[3] = r5;
        r5[0] = r11;
        r4[0] = r11;
        r1[0] = null;
        r2 = ~(291284924 | r11);
        r4 = ((((~(-291284925 | r11)) | 1582852) | (~(-37449541 | r11))) * 407) + (((r2 | ((~(37449540 | r7)) | 1582852)) * 407) + (((-327151613 | r2) * -814) + 1309014524));
        r4 = -445850042 - (~(-(-((r4 << 1) - r4))));
        r2 = r4 << 13;
        r2 = (r2 | r4) & (~(r4 & r2));
        r4 = r2 >>> 17;
        r2 = (r2 | r4) & (~(r2 & r4));
        r3[0] = r2 ^ (r2 << 5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:750:0x3fb7, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:751:0x3fb8, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:752:0x3fb9, code lost:
        r1 = r0;
        r2 = r1.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:753:0x3fbe, code lost:
        if (r2 != null) goto L_0x3fc0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:754:0x3fc0, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:755:0x3fc1, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0887, code lost:
        if (((r1 & r2) | (r1 ^ r2)) != -1032769152) goto L_0x0889;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0982, code lost:
        if (((r2 & r6) | (r6 ^ r2)) == 542074309) goto L_0x0984;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0ca5  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0ca8  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x0cae  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x1788  */
    /* JADX WARNING: Removed duplicated region for block: B:218:0x17f7  */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x1a61  */
    /* JADX WARNING: Removed duplicated region for block: B:249:0x1ae0  */
    /* JADX WARNING: Removed duplicated region for block: B:277:0x1d61  */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x1de0  */
    /* JADX WARNING: Removed duplicated region for block: B:403:0x22ae A[Catch:{ Exception -> 0x22a1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:404:0x22af A[Catch:{ Exception -> 0x22a1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:409:0x22ba A[Catch:{ Exception -> 0x22a1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:410:0x22bb A[Catch:{ Exception -> 0x22a1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:418:0x22cd A[Catch:{ Exception -> 0x22a1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:419:0x22ce A[Catch:{ Exception -> 0x22a1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:423:0x22d6  */
    /* JADX WARNING: Removed duplicated region for block: B:425:0x2341  */
    /* JADX WARNING: Removed duplicated region for block: B:457:0x2860  */
    /* JADX WARNING: Removed duplicated region for block: B:459:0x28df  */
    /* JADX WARNING: Removed duplicated region for block: B:526:0x2ba2 A[SYNTHETIC, Splitter:B:526:0x2ba2] */
    /* JADX WARNING: Removed duplicated region for block: B:534:0x2bad  */
    /* JADX WARNING: Removed duplicated region for block: B:535:0x2baf  */
    /* JADX WARNING: Removed duplicated region for block: B:586:0x2cec A[SYNTHETIC, Splitter:B:586:0x2cec] */
    /* JADX WARNING: Removed duplicated region for block: B:592:0x2cf3 A[SYNTHETIC, Splitter:B:592:0x2cf3] */
    /* JADX WARNING: Removed duplicated region for block: B:596:0x2cf9  */
    /* JADX WARNING: Removed duplicated region for block: B:597:0x2cfb  */
    /* JADX WARNING: Removed duplicated region for block: B:599:0x2cfe  */
    /* JADX WARNING: Removed duplicated region for block: B:601:0x2d70  */
    /* JADX WARNING: Removed duplicated region for block: B:657:0x3575  */
    /* JADX WARNING: Removed duplicated region for block: B:659:0x3578  */
    /* JADX WARNING: Removed duplicated region for block: B:661:0x357c A[SYNTHETIC, Splitter:B:661:0x357c] */
    /* JADX WARNING: Removed duplicated region for block: B:762:0x4115  */
    /* JADX WARNING: Removed duplicated region for block: B:769:0x4191  */
    /* JADX WARNING: Removed duplicated region for block: B:786:0x2bb2 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:793:0x2bca A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object[] e$7a2981e8(int r77, java.lang.Object r78) {
        /*
            r1 = r77
            r2 = 376(0x178, float:5.27E-43)
            r7 = 3
            r11 = 16
            r14 = 0
            r15 = 1
            r16 = 179889082(0xab8e3ba, float:1.7804217E-32)
            java.lang.Object r16 = com.facetec.sdk.jf.c((int) r16)     // Catch:{ all -> 0x0051 }
            r8 = 24
            if (r16 != 0) goto L_0x0055
            int r16 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0051 }
            int r16 = r16 >> 16
            int r18 = 24 - r16
            int r3 = android.view.KeyEvent.normalizeMetaState(r14)     // Catch:{ all -> 0x0051 }
            char r3 = (char) r3     // Catch:{ all -> 0x0051 }
            int r16 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0051 }
            int r4 = r16 >> 16
            int r4 = r4 + 1852
            int r16 = $$b     // Catch:{ all -> 0x0051 }
            r5 = r16 & 3
            byte r5 = (byte) r5     // Catch:{ all -> 0x0051 }
            int r6 = r5 + -3
            byte r6 = (byte) r6     // Catch:{ all -> 0x0051 }
            int r8 = r6 + 1
            byte r8 = (byte) r8     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r9 = new java.lang.Object[r15]     // Catch:{ all -> 0x0051 }
            k(r5, r6, r8, r9)     // Catch:{ all -> 0x0051 }
            r5 = r9[r14]     // Catch:{ all -> 0x0051 }
            r23 = r5
            java.lang.String r23 = (java.lang.String) r23     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r5 = new java.lang.Class[r14]     // Catch:{ all -> 0x0051 }
            r21 = -635197548(0xffffffffda23a794, float:-1.15161688E16)
            r22 = 0
            r19 = r3
            r20 = r4
            r24 = r5
            java.lang.Object r16 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0051 }
            goto L_0x0055
        L_0x0051:
            r0 = move-exception
            r1 = r0
            goto L_0x41f5
        L_0x0055:
            r3 = r16
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r3 = r3.invoke(r4, r4)     // Catch:{ all -> 0x0051 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0051 }
            long r5 = r3.longValue()     // Catch:{ all -> 0x0051 }
            r3 = -31879042(0xfffffffffe19907e, float:-5.103053E37)
            long r8 = (long) r3
            r3 = 442280500(0x1a5caa34, float:4.5632423E-23)
            int r3 = android.support.v4.media.session.h.i(r3)
            r13 = -375(0xfffffffffffffe89, float:NaN)
            long r12 = (long) r13
            long r19 = r12 * r8
            long r21 = r12 * r5
            long r21 = r21 + r19
            r23 = r12
            long r11 = (long) r2
            long r14 = (long) r3
            r3 = -1
            long r2 = (long) r3
            long r30 = r8 ^ r2
            long r32 = r5 ^ r2
            long r32 = r30 | r32
            long r32 = r32 ^ r2
            long r32 = r14 | r32
            long r34 = r8 | r5
            long r34 = r34 ^ r2
            long r32 = r32 | r34
            long r32 = r32 * r11
            long r32 = r32 + r21
            r13 = -376(0xfffffffffffffe88, float:NaN)
            r36 = r11
            long r10 = (long) r13
            long r12 = r14 ^ r2
            long r8 = r8 | r12
            long r8 = r8 ^ r2
            long r8 = r8 | r34
            long r8 = r8 * r10
            long r8 = r8 + r32
            long r12 = r30 | r14
            long r12 = r12 ^ r2
            long r5 = r5 | r12
            long r5 = r5 * r36
            long r5 = r5 + r8
            r8 = -1963641692(0xffffffff8af534a4, float:-2.3612443E-32)
            long r8 = (long) r8
            long r5 = r5 + r8
            r8 = 32
            long r12 = r5 >> r8
            int r9 = (int) r12
            r12 = -1076504587(0xffffffffbfd5d7f5, float:-1.670653)
            r12 = r12 | r1
            r13 = 376(0x178, float:5.27E-43)
            int r12 = r12 * 376
            r13 = -2088991750(0xffffffff837c83fa, float:-7.4207646E-37)
            int r12 = r12 + r13
            int r14 = ~r1
            r13 = -1964491054(0xffffffff8ae83ed2, float:-2.2364418E-32)
            r13 = r13 | r14
            int r13 = ~r13
            r15 = 890618149(0x3515c125, float:5.578789E-7)
            r13 = r13 | r15
            int r13 = r13 * -376
            int r13 = r13 + r12
            r12 = 1964491053(0x7517c12d, float:1.923718E32)
            r12 = r12 | r1
            int r12 = ~r12
            r15 = -893249832(0xffffffffcac216d8, float:-6359916.0)
            r12 = r12 | r15
            r15 = 376(0x178, float:5.27E-43)
            int r12 = r12 * 376
            int r12 = r12 + r13
            r9 = r9 & r12
            int r6 = (int) r5
            r5 = 896007015(0x3567fb67, float:8.6420044E-7)
            r5 = r5 | r14
            int r5 = ~r5
            r12 = -625138503(0xffffffffdabd24b9, float:-2.66195738E16)
            r12 = r12 | r1
            int r12 = ~r12
            r5 = r5 | r12
            int r5 = r5 * 520
            r12 = 1287183677(0x4cb8dd3d, float:9.6922088E7)
            int r5 = r5 + r12
            r12 = 625138502(0x2542db46, float:1.690111E-16)
            r12 = r12 | r14
            int r12 = ~r12
            r13 = -812087908(0xffffffffcf98859c, float:-5.1177861E9)
            r13 = r13 | r1
            int r13 = ~r13
            r12 = r12 | r13
            int r12 = r12 * -1040
            int r12 = r12 + r5
            r5 = 812087907(0x30677a63, float:8.421123E-10)
            r5 = r5 | r14
            int r5 = ~r5
            r15 = 270868513(0x10252021, float:3.2565264E-29)
            r5 = r5 | r15
            r5 = r5 | r13
            int r5 = r5 * 520
            int r5 = r5 + r12
            r5 = r5 & r6
            r6 = r9 ^ r5
            r5 = r5 & r9
            r5 = r5 | r6
            r6 = 4
            if (r5 == 0) goto L_0x017f
            java.lang.Object[] r2 = new java.lang.Object[r6]
            r3 = 1
            int[] r5 = new int[r3]
            r2[r3] = r5
            int[] r5 = new int[r3]
            r6 = 2
            r2[r6] = r5
            int[] r6 = new int[r3]
            r2[r7] = r6
            r3 = r1 & -272(0xfffffffffffffef0, float:NaN)
            r7 = r14 & 271(0x10f, float:3.8E-43)
            r3 = r3 | r7
            int[] r6 = (int[]) r6
            r7 = 0
            r6[r7] = r1
            int[] r5 = (int[]) r5
            r5[r7] = r3
            r2[r7] = r4
            int r1 = android.os.Process.myTid()
            int r3 = ~r1
            r4 = -290104019(0xffffffffeeb55d2d, float:-2.8064715E28)
            r4 = r4 | r3
            int r4 = ~r4
            r5 = 4883010(0x4a8242, float:6.842554E-39)
            r4 = r4 | r5
            int r4 = r4 * -1188
            r6 = -2017483433(0xffffffff87bfa557, float:-2.8835664E-34)
            int r4 = r4 + r6
            r6 = 290104018(0x114aa2d2, float:1.5985163E-28)
            r1 = r1 | r6
            int r1 = ~r1
            r1 = r1 | r5
            r5 = 543939402(0x206bdb4a, float:1.9977831E-19)
            r5 = r5 | r3
            int r5 = ~r5
            r1 = r1 | r5
            int r1 = r1 * 594
            int r1 = r1 + r4
            r3 = r3 | r6
            int r3 = ~r3
            r4 = -829160411(0xffffffffce940425, float:-1.24164979E9)
            r3 = r3 | r4
            r3 = r3 | r5
            r4 = 594(0x252, float:8.32E-43)
            r5 = 16
            int r1 = android.support.v4.media.session.h.k(r3, r4, r1, r5)
            int r1 = ~r1
            r3 = -445850042(0xffffffffe56cde46, float:-6.991117E22)
            int r3 = r3 - r1
            r1 = 13
            int r1 = r3 << 13
            int r4 = ~r1
            r4 = r4 & r3
            int r3 = ~r3
            r1 = r1 & r3
            r1 = r1 | r4
            int r3 = r1 >>> 17
            r1 = r1 ^ r3
            r3 = 5
            int r3 = r1 << 5
            r1 = r1 ^ r3
            r3 = 1
            r3 = r2[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r1
            return r2
        L_0x017f:
            int r5 = android.os.Process.myPid()
            int r5 = r5 >> 22
            int r5 = -r5
            int r5 = -r5
            int r5 = ~r5
            int r5 = 24876 - r5
            r9 = 1
            java.lang.Object[] r12 = new java.lang.Object[r9]
            java.lang.String r15 = "布㼳鰅綞?믢ᤛ坸㒖闖"
            l(r15, r5, r12)
            r5 = 0
            r12 = r12[r5]
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object[] r15 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            r15[r5] = r12     // Catch:{ all -> 0x0051 }
            r5 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0051 }
            r5 = 48
            java.lang.Class<java.lang.String> r12 = java.lang.String.class
            r30 = 0
            java.lang.String r13 = ""
            if (r9 != 0) goto L_0x01fa
            int r9 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0051 }
            r19 = 16
            int r9 = r9 >> 16
            r29 = 24
            int r38 = r9 + 24
            r9 = 0
            int r21 = android.text.TextUtils.indexOf(r13, r5, r9, r9)     // Catch:{ all -> 0x0051 }
            r32 = 52383(0xcc9f, float:7.3404E-41)
            int r7 = r21 + r32
            char r7 = (char) r7     // Catch:{ all -> 0x0051 }
            long r34 = android.widget.ExpandableListView.getPackedPositionForChild(r9, r9)     // Catch:{ all -> 0x0051 }
            int r9 = (r34 > r30 ? 1 : (r34 == r30 ? 0 : -1))
            int r9 = r9 + 1924
            byte[] r6 = $$a     // Catch:{ all -> 0x0051 }
            int r6 = r6.length     // Catch:{ all -> 0x0051 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x0051 }
            r16 = 5
            int r5 = r6 + -5
            byte r5 = (byte) r5     // Catch:{ all -> 0x0051 }
            r8 = 1
            int r4 = r5 + 1
            byte r4 = (byte) r4     // Catch:{ all -> 0x0051 }
            r45 = r10
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x0051 }
            k(r6, r5, r4, r10)     // Catch:{ all -> 0x0051 }
            r4 = 0
            r5 = r10[r4]     // Catch:{ all -> 0x0051 }
            r43 = r5
            java.lang.String r43 = (java.lang.String) r43     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r5 = new java.lang.Class[r8]     // Catch:{ all -> 0x0051 }
            r5[r4] = r12     // Catch:{ all -> 0x0051 }
            r41 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r42 = 0
            r39 = r7
            r40 = r9
            r44 = r5
            java.lang.Object r9 = com.facetec.sdk.jf.c(r38, r39, r40, r41, r42, r43, r44)     // Catch:{ all -> 0x0051 }
            goto L_0x01fc
        L_0x01fa:
            r45 = r10
        L_0x01fc:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0051 }
            r5 = 0
            java.lang.Object r6 = r9.invoke(r5, r15)     // Catch:{ all -> 0x0051 }
            r7 = 0
            if (r6 == 0) goto L_0x0c9d
            int r8 = j
            int r8 = r8 + 27
            int r8 = r8 % 128
            f11182i = r8
            int r8 = android.view.KeyEvent.keyCodeFromString(r13)
            int r8 = -r8
            int r8 = -r8
            r9 = r8 & 127(0x7f, float:1.78E-43)
            r8 = r8 | 127(0x7f, float:1.78E-43)
            int r9 = r9 + r8
            r8 = 1
            java.lang.Object[] r10 = new java.lang.Object[r8]
            java.lang.String r11 = ""
            r15 = 0
            m(r15, r15, r9, r11, r10)
            r4 = 0
            r9 = r10[r4]
            java.lang.String r9 = (java.lang.String) r9
            int r10 = android.text.TextUtils.getOffsetAfter(r13, r4)
            int r10 = -r10
            r11 = r10 | 30689(0x77e1, float:4.3004E-41)
            int r11 = r11 << r8
            r10 = r10 ^ 30689(0x77e1, float:4.3004E-41)
            int r11 = r11 - r10
            java.lang.Object[] r10 = new java.lang.Object[r8]
            java.lang.String r15 = "帖⧿뇟㦶膓ॽ酄᤾"
            l(r15, r11, r10)
            r10 = r10[r4]
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String[] r9 = new java.lang.String[]{r9, r10}
            r10 = 2
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x0051 }
            r11[r8] = r9     // Catch:{ all -> 0x0051 }
            r11[r4] = r6     // Catch:{ all -> 0x0051 }
            r6 = 1111658202(0x42428eda, float:48.639503)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0051 }
            if (r6 != 0) goto L_0x0299
            int r6 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0051 }
            r8 = 16
            int r6 = r6 >> r8
            r8 = 24
            int r38 = 24 - r6
            float r6 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0051 }
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            r9 = 1
            int r15 = 1 - r6
            char r6 = (char) r15     // Catch:{ all -> 0x0051 }
            int r10 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0051 }
            int r10 = r10 >> r8
            int r8 = 831 - r10
            r4 = 0
            byte r10 = (byte) r4     // Catch:{ all -> 0x0051 }
            int r15 = r10 + -1
            byte r15 = (byte) r15     // Catch:{ all -> 0x0051 }
            int r7 = r15 + 1
            byte r7 = (byte) r7     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r5 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r10, r15, r7, r5)     // Catch:{ all -> 0x0051 }
            r5 = r5[r4]     // Catch:{ all -> 0x0051 }
            r43 = r5
            java.lang.String r43 = (java.lang.String) r43     // Catch:{ all -> 0x0051 }
            r5 = 2
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch:{ all -> 0x0051 }
            r7[r4] = r12     // Catch:{ all -> 0x0051 }
            java.lang.Class<java.lang.String[]> r5 = java.lang.String[].class
            r9 = 1
            r7[r9] = r5     // Catch:{ all -> 0x0051 }
            r41 = -1831220492(0xffffffff92d9caf4, float:-1.3744657E-27)
            r42 = 0
            r39 = r6
            r40 = r8
            r44 = r7
            java.lang.Object r6 = com.facetec.sdk.jf.c(r38, r39, r40, r41, r42, r43, r44)     // Catch:{ all -> 0x0051 }
        L_0x0299:
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0051 }
            r5 = 0
            java.lang.Object r6 = r6.invoke(r5, r11)     // Catch:{ all -> 0x0051 }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0051 }
            long r5 = r6.longValue()     // Catch:{ all -> 0x0051 }
            r7 = 35595723(0x21f25cb, float:1.1692321E-37)
            long r7 = (long) r7
            r9 = 371(0x173, float:5.2E-43)
            long r9 = (long) r9
            long r38 = r9 * r7
            long r9 = r9 * r5
            long r9 = r9 + r38
            r11 = -370(0xfffffffffffffe8e, float:NaN)
            r15 = r12
            long r11 = (long) r11
            long r38 = r5 ^ r2
            r41 = r5
            long r4 = (long) r1
            long r43 = r4 ^ r2
            long r48 = r38 | r43
            long r48 = r48 ^ r2
            long r50 = r7 ^ r2
            long r52 = r50 | r4
            long r52 = r52 ^ r2
            long r48 = r48 | r52
            long r48 = r48 * r11
            long r48 = r48 + r9
            long r9 = r50 | r43
            long r9 = r9 ^ r2
            long r38 = r38 | r4
            long r38 = r38 ^ r2
            long r9 = r9 | r38
            long r6 = r7 | r41
            long r6 = r6 ^ r2
            long r8 = r9 | r6
            long r11 = r11 * r8
            long r11 = r11 + r48
            r8 = 370(0x172, float:5.18E-43)
            long r8 = (long) r8
            long r8 = r8 * r6
            long r8 = r8 + r11
            r6 = -588682080(0xffffffffdce96ca0, float:-5.25624832E17)
            long r6 = (long) r6
            long r8 = r8 + r6
            r6 = 32
            long r10 = r8 >> r6
            int r6 = (int) r10
            r7 = 2050113234(0x7a323ed2, float:2.3137575E35)
            r10 = r7 | r14
            int r10 = ~r10
            r11 = -2050195411(0xffffffff85cc802d, float:-1.9231152E-35)
            r10 = r10 | r11
            r11 = 807627650(0x30236b82, float:5.945183E-10)
            r12 = r11 | r14
            int r12 = ~r12
            r10 = r10 | r12
            int r10 = r10 * -1136
            r12 = 1738041050(0x679866da, float:1.439394E24)
            int r10 = r10 + r12
            r7 = r7 | r1
            int r7 = ~r7
            r11 = r11 | r1
            int r11 = ~r11
            r7 = r7 | r11
            r11 = -2050113235(0xffffffff85cdc12d, float:-1.9349069E-35)
            r11 = r11 | r14
            r12 = -807545475(0xffffffffcfddd57d, float:-7.4435118E9)
            r12 = r12 | r14
            int r12 = ~r12
            r7 = r7 | r12
            int r7 = r7 * -568
            int r7 = r7 + r10
            int r10 = ~r11
            r11 = -807627651(0xffffffffcfdc947d, float:-7.4014377E9)
            r11 = r11 | r14
            int r11 = ~r11
            r10 = r10 | r11
            r11 = 2050195410(0x7a337fd2, float:2.3300341E35)
            r11 = r11 | r1
            int r11 = ~r11
            r10 = r10 | r11
            int r10 = r10 * 568
            int r10 = r10 + r7
            r6 = r6 & r10
            int r7 = (int) r8
            java.lang.Thread r8 = java.lang.Thread.currentThread()
            long r8 = r8.getId()
            int r9 = (int) r8
            int r8 = ~r9
            r9 = -2098178(0xffffffffffdffbfe, float:NaN)
            r9 = r9 | r8
            int r9 = r9 * 494
            r10 = -1220578545(0xffffffffb73f730f, float:-1.1411276E-5)
            int r9 = r9 + r10
            r10 = -1646431410(0xffffffff9ddd734e, float:-5.8617435E-21)
            r8 = r8 | r10
            int r8 = ~r8
            r10 = 1851440054(0x6e5abbb6, float:1.6923665E28)
            r8 = r8 | r10
            int r8 = r8 * 494
            int r8 = r8 + r9
            r7 = r7 & r8
            r8 = r6 ^ r7
            r6 = r6 & r7
            r6 = r6 | r8
            if (r6 == 0) goto L_0x0c96
            r6 = 0
            int r7 = android.view.KeyEvent.normalizeMetaState(r6)
            int r7 = 127 - r7
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.String r10 = ""
            r11 = 0
            m(r11, r11, r7, r10, r9)
            r7 = r9[r6]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0051 }
            r9[r6] = r7     // Catch:{ all -> 0x0051 }
            r7 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0051 }
            if (r8 != 0) goto L_0x03bb
            int r7 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0051 }
            r8 = 16
            int r7 = r7 >> r8
            r8 = 24
            int r48 = r7 + 24
            int r7 = android.text.TextUtils.getTrimmedLength(r13)     // Catch:{ all -> 0x0051 }
            r8 = 52382(0xcc9e, float:7.3403E-41)
            int r8 = r8 - r7
            char r7 = (char) r8     // Catch:{ all -> 0x0051 }
            int r8 = android.widget.ExpandableListView.getPackedPositionType(r30)     // Catch:{ all -> 0x0051 }
            int r8 = r8 + 1923
            byte[] r10 = $$a     // Catch:{ all -> 0x0051 }
            int r10 = r10.length     // Catch:{ all -> 0x0051 }
            byte r10 = (byte) r10     // Catch:{ all -> 0x0051 }
            r11 = 5
            int r12 = r10 + -5
            byte r11 = (byte) r12     // Catch:{ all -> 0x0051 }
            r12 = 1
            int r6 = r11 + 1
            byte r6 = (byte) r6     // Catch:{ all -> 0x0051 }
            r38 = r14
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x0051 }
            k(r10, r11, r6, r14)     // Catch:{ all -> 0x0051 }
            r6 = 0
            r10 = r14[r6]     // Catch:{ all -> 0x0051 }
            r53 = r10
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r10 = new java.lang.Class[r12]     // Catch:{ all -> 0x0051 }
            r10[r6] = r15     // Catch:{ all -> 0x0051 }
            r51 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r52 = 0
            r49 = r7
            r50 = r8
            r54 = r10
            java.lang.Object r8 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
            goto L_0x03bd
        L_0x03bb:
            r38 = r14
        L_0x03bd:
            java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0051 }
            r7 = 0
            java.lang.Object r8 = r8.invoke(r7, r9)     // Catch:{ all -> 0x0051 }
            r6 = 0
            int r9 = android.text.TextUtils.getOffsetBefore(r13, r6)
            int r9 = -r9
            int r9 = -r9
            r10 = r9 & 127(0x7f, float:1.78E-43)
            r9 = r9 | 127(0x7f, float:1.78E-43)
            int r10 = r10 + r9
            r9 = 1
            java.lang.Object[] r11 = new java.lang.Object[r9]
            java.lang.String r12 = ""
            m(r7, r7, r10, r12, r11)
            r7 = r11[r6]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            r10[r6] = r7     // Catch:{ all -> 0x0051 }
            r7 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0051 }
            if (r9 != 0) goto L_0x0430
            r7 = 48
            char r9 = android.text.AndroidCharacter.getMirror(r7)     // Catch:{ all -> 0x0051 }
            int r48 = r9 + -24
            int r7 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0051 }
            r9 = 8
            int r7 = r7 >> r9
            r9 = 52382(0xcc9e, float:7.3403E-41)
            int r9 = r9 - r7
            char r7 = (char) r9     // Catch:{ all -> 0x0051 }
            int r9 = android.os.Process.myTid()     // Catch:{ all -> 0x0051 }
            int r9 = r9 >> 22
            int r9 = r9 + 1923
            byte[] r11 = $$a     // Catch:{ all -> 0x0051 }
            int r11 = r11.length     // Catch:{ all -> 0x0051 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0051 }
            r12 = 5
            int r14 = r11 + -5
            byte r12 = (byte) r14     // Catch:{ all -> 0x0051 }
            r14 = 1
            int r6 = r12 + 1
            byte r6 = (byte) r6     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r1 = new java.lang.Object[r14]     // Catch:{ all -> 0x0051 }
            k(r11, r12, r6, r1)     // Catch:{ all -> 0x0051 }
            r6 = 0
            r1 = r1[r6]     // Catch:{ all -> 0x0051 }
            r53 = r1
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r1 = new java.lang.Class[r14]     // Catch:{ all -> 0x0051 }
            r1[r6] = r15     // Catch:{ all -> 0x0051 }
            r51 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r52 = 0
            r49 = r7
            r50 = r9
            r54 = r1
            java.lang.Object r9 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x0430:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0051 }
            r1 = 0
            java.lang.Object r7 = r9.invoke(r1, r10)     // Catch:{ all -> 0x0051 }
            if (r8 == 0) goto L_0x0673
            int r1 = j
            r9 = r1 ^ 29
            r1 = r1 & 29
            r10 = 1
            int r1 = r1 << r10
            int r9 = r9 + r1
            int r1 = r9 % 128
            f11182i = r1
            r1 = 2
            int r9 = r9 % r1
            if (r9 == 0) goto L_0x0574
            java.lang.Object[] r9 = new java.lang.Object[r1]     // Catch:{ all -> 0x0051 }
            r1 = 27
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0051 }
            r9[r10] = r1     // Catch:{ all -> 0x0051 }
            r1 = 0
            r9[r1] = r8     // Catch:{ all -> 0x0051 }
            r6 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0051 }
            if (r10 != 0) goto L_0x04ac
            int r6 = android.view.MotionEvent.axisFromString(r13)     // Catch:{ all -> 0x0051 }
            int r48 = 23 - r6
            float r6 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0051 }
            r10 = 0
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            r10 = 1
            int r6 = 1 - r6
            char r6 = (char) r6     // Catch:{ all -> 0x0051 }
            r1 = 0
            int r10 = android.view.View.getDefaultSize(r1, r1)     // Catch:{ all -> 0x0051 }
            int r10 = r10 + 689
            byte[] r11 = $$a     // Catch:{ all -> 0x0051 }
            int r11 = r11.length     // Catch:{ all -> 0x0051 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0051 }
            r12 = 5
            int r14 = r11 + -5
            byte r12 = (byte) r14     // Catch:{ all -> 0x0051 }
            r14 = 1
            int r1 = r12 + 1
            byte r1 = (byte) r1     // Catch:{ all -> 0x0051 }
            r39 = r13
            java.lang.Object[] r13 = new java.lang.Object[r14]     // Catch:{ all -> 0x0051 }
            k(r11, r12, r1, r13)     // Catch:{ all -> 0x0051 }
            r1 = 0
            r11 = r13[r1]     // Catch:{ all -> 0x0051 }
            r53 = r11
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            r11 = 2
            java.lang.Class[] r12 = new java.lang.Class[r11]     // Catch:{ all -> 0x0051 }
            r12[r1] = r15     // Catch:{ all -> 0x0051 }
            java.lang.Class r11 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0051 }
            r13 = 1
            r12[r13] = r11     // Catch:{ all -> 0x0051 }
            r51 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r52 = 0
            r49 = r6
            r50 = r10
            r54 = r12
            java.lang.Object r10 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
            goto L_0x04ae
        L_0x04ac:
            r39 = r13
        L_0x04ae:
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0051 }
            r6 = 0
            java.lang.Object r9 = r10.invoke(r6, r9)     // Catch:{ all -> 0x0051 }
            java.lang.Long r9 = (java.lang.Long) r9     // Catch:{ all -> 0x0051 }
            long r9 = r9.longValue()     // Catch:{ all -> 0x0051 }
            r6 = 692750951(0x294a8a67, float:4.4973055E-14)
            long r11 = (long) r6     // Catch:{ all -> 0x0051 }
            r6 = 569(0x239, float:7.97E-43)
            long r13 = (long) r6     // Catch:{ all -> 0x0051 }
            long r40 = r13 * r11
            long r13 = r13 * r9
            long r13 = r13 + r40
            r6 = -1136(0xfffffffffffffb90, float:NaN)
            r40 = r7
            long r6 = (long) r6     // Catch:{ all -> 0x0051 }
            long r41 = r11 ^ r2
            long r48 = r9 ^ r2
            long r50 = r41 | r48
            long r52 = r50 ^ r2
            long r54 = r41 | r43
            long r54 = r54 ^ r2
            long r52 = r52 | r54
            long r54 = r48 | r43
            long r54 = r54 ^ r2
            long r52 = r52 | r54
            long r6 = r6 * r52
            long r6 = r6 + r13
            r13 = -568(0xfffffffffffffdc8, float:NaN)
            long r13 = (long) r13     // Catch:{ all -> 0x0051 }
            long r41 = r41 | r4
            long r41 = r41 ^ r2
            long r48 = r48 | r4
            long r48 = r48 ^ r2
            long r41 = r41 | r48
            long r11 = r43 | r11
            long r48 = r11 | r9
            long r48 = r48 ^ r2
            long r41 = r41 | r48
            long r13 = r13 * r41
            long r13 = r13 + r6
            r6 = 568(0x238, float:7.96E-43)
            long r6 = (long) r6     // Catch:{ all -> 0x0051 }
            long r11 = r11 ^ r2
            long r9 = r43 | r9
            long r9 = r9 ^ r2
            long r9 = r9 | r11
            long r11 = r50 | r4
            long r11 = r11 ^ r2
            long r9 = r9 | r11
            long r6 = r6 * r9
            long r6 = r6 + r13
            r9 = 944896596(0x3851fa54, float:5.006262E-5)
            long r9 = (long) r9     // Catch:{ all -> 0x0051 }
            long r6 = r6 + r9
            r9 = 44
            long r9 = r6 >> r9
            int r10 = (int) r9     // Catch:{ all -> 0x0051 }
            r9 = 524416261(0x1f41f505, float:4.1072015E-20)
            r11 = r77
            r9 = r9 | r11
            int r9 = ~r9     // Catch:{ all -> 0x0051 }
            r12 = 912810149(0x366860a5, float:3.4626948E-6)
            r9 = r9 | r12
            int r9 = r9 * 672
            r13 = -1093525366(0xffffffffbed2208a, float:-0.4104045)
            int r9 = r9 + r13
            r13 = -524416262(0xffffffffe0be0afa, float:-1.0955226E20)
            r13 = r13 | r38
            int r13 = ~r13     // Catch:{ all -> 0x0051 }
            r12 = r12 | r11
            int r12 = ~r12     // Catch:{ all -> 0x0051 }
            r12 = r12 | r13
            int r12 = r12 * -672
            int r12 = r12 + r9
            r9 = -912810150(0xffffffffc9979f5a, float:-1242091.2)
            r9 = r9 | r38
            int r9 = ~r9     // Catch:{ all -> 0x0051 }
            r13 = 539492512(0x202800a0, float:1.423036E-19)
            r9 = r9 | r13
            int r9 = r9 * 672
            int r9 = r9 + r12
            r9 = r9 & r10
            int r7 = (int) r6     // Catch:{ all -> 0x0051 }
            r6 = -1874490308(0xffffffff90458c3c, float:-3.8959432E-29)
            r10 = r6 | r11
            int r10 = r10 * -859
            r12 = 1335769542(0x4f9e39c6, float:5.3091727E9)
            int r10 = r10 + r12
            r6 = r38 | r6
            int r6 = ~r6     // Catch:{ all -> 0x0051 }
            r12 = -268438553(0xffffffffeffff3e7, float:-1.5842707E29)
            r12 = r12 | r11
            int r12 = ~r12     // Catch:{ all -> 0x0051 }
            r6 = r6 | r12
            int r6 = r6 * 859
            int r6 = r6 + r10
            r10 = -437263898(0xffffffffe5efe1e6, float:-1.41601585E23)
            r10 = r10 | r38
            int r10 = ~r10     // Catch:{ all -> 0x0051 }
            r12 = 168825345(0xa101201, float:6.936734E-33)
            r10 = r10 | r12
            int r10 = r10 * 859
            int r10 = r10 + r6
            r6 = r7 & r10
            r7 = r9 ^ r6
            r6 = r6 & r9
            r6 = r6 | r7
            r7 = 477111747(0x1c7025c3, float:7.9458145E-22)
            r41 = r2
            if (r6 == r7) goto L_0x0984
            goto L_0x067b
        L_0x0574:
            r6 = 2
            r11 = r77
            r40 = r7
            r39 = r13
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0051 }
            r6 = 42
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x0051 }
            r6 = 1
            r7[r6] = r9     // Catch:{ all -> 0x0051 }
            r1 = 0
            r7[r1] = r8     // Catch:{ all -> 0x0051 }
            r6 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0051 }
            if (r9 != 0) goto L_0x05d9
            int r6 = android.graphics.Color.green(r1)     // Catch:{ all -> 0x0051 }
            r9 = 24
            int r48 = r6 + 24
            int r6 = android.view.View.combineMeasuredStates(r1, r1)     // Catch:{ all -> 0x0051 }
            char r6 = (char) r6     // Catch:{ all -> 0x0051 }
            int r9 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0051 }
            r10 = 16
            int r9 = r9 >> r10
            int r9 = r9 + 689
            byte[] r10 = $$a     // Catch:{ all -> 0x0051 }
            int r10 = r10.length     // Catch:{ all -> 0x0051 }
            byte r10 = (byte) r10     // Catch:{ all -> 0x0051 }
            r12 = 5
            int r13 = r10 + -5
            byte r12 = (byte) r13     // Catch:{ all -> 0x0051 }
            r13 = 1
            int r14 = r12 + 1
            byte r14 = (byte) r14     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r1 = new java.lang.Object[r13]     // Catch:{ all -> 0x0051 }
            k(r10, r12, r14, r1)     // Catch:{ all -> 0x0051 }
            r10 = 0
            r1 = r1[r10]     // Catch:{ all -> 0x0051 }
            r53 = r1
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            r1 = 2
            java.lang.Class[] r12 = new java.lang.Class[r1]     // Catch:{ all -> 0x0051 }
            r12[r10] = r15     // Catch:{ all -> 0x0051 }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0051 }
            r13 = 1
            r12[r13] = r10     // Catch:{ all -> 0x0051 }
            r51 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r52 = 0
            r49 = r6
            r50 = r9
            r54 = r12
            java.lang.Object r9 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x05d9:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0051 }
            r6 = 0
            java.lang.Object r7 = r9.invoke(r6, r7)     // Catch:{ all -> 0x0051 }
            java.lang.Long r7 = (java.lang.Long) r7     // Catch:{ all -> 0x0051 }
            long r6 = r7.longValue()     // Catch:{ all -> 0x0051 }
            r9 = -436522227(0xffffffffe5fb330d, float:-1.4828196E23)
            long r9 = (long) r9
            r12 = -523(0xfffffffffffffdf5, float:NaN)
            long r12 = (long) r12
            long r12 = r12 * r9
            r14 = 263(0x107, float:3.69E-43)
            r41 = r2
            long r1 = (long) r14
            long r1 = r1 * r6
            long r1 = r1 + r12
            r12 = 262(0x106, float:3.67E-43)
            long r13 = (long) r12
            long r48 = r9 ^ r41
            long r48 = r48 | r6
            long r48 = r48 ^ r41
            long r6 = r6 ^ r41
            long r9 = r9 | r6
            long r9 = r9 ^ r41
            long r50 = r48 | r9
            long r52 = r6 | r4
            long r52 = r52 ^ r41
            long r50 = r50 | r52
            long r50 = r50 * r13
            long r50 = r50 + r1
            r1 = -786(0xfffffffffffffcee, float:NaN)
            long r1 = (long) r1
            long r1 = r1 * r9
            long r1 = r1 + r50
            long r6 = r6 | r43
            long r6 = r6 ^ r41
            long r6 = r6 | r48
            long r6 = r6 | r9
            long r13 = r13 * r6
            long r13 = r13 + r1
            r1 = 2074169774(0x7ba151ae, float:1.6752329E36)
            long r1 = (long) r1
            long r13 = r13 + r1
            r1 = 32
            long r6 = r13 >> r1
            int r1 = (int) r6
            r2 = 1869537199(0x6f6edfaf, float:7.392785E28)
            r2 = r2 | r11
            int r2 = r2 * -381
            r6 = -1532544882(0xffffffffa4a7388e, float:-7.252051E-17)
            int r2 = r2 + r6
            r6 = 1695456431(0x650e9caf, float:4.2091646E22)
            r6 = r38 | r6
            int r6 = ~r6
            r7 = 1785387947(0x6a6adbab, float:7.09815E25)
            r6 = r6 | r7
            r7 = 381(0x17d, float:5.34E-43)
            r9 = 670897936(0x27fd1710, float:7.024661E-15)
            int r2 = android.support.v4.media.session.h.k(r6, r7, r2, r9)
            r1 = r1 & r2
            int r2 = (int) r13
            r6 = -1503121348(0xffffffffa668303c, float:-8.055654E-16)
            r7 = r6 | r11
            int r7 = ~r7
            r9 = -65894938(0xfffffffffc1285e6, float:-3.0431645E36)
            r7 = r7 | r9
            int r7 = r7 * -668
            r10 = -84977671(0xfffffffffaef57f9, float:-6.2137162E35)
            int r7 = r7 + r10
            r9 = r9 | r11
            int r9 = ~r9
            r6 = r6 | r9
            int r6 = r6 * 1336
            int r6 = r6 + r7
            r7 = -25512450(0xfffffffffe7ab5fe, float:-8.331299E37)
            r7 = r7 | r11
            int r7 = r7 * 668
            int r7 = r7 + r6
            r2 = r2 & r7
            r6 = r1 ^ r2
            r1 = r1 & r2
            r1 = r1 | r6
            r2 = 477111747(0x1c7025c3, float:7.9458145E-22)
            if (r1 == r2) goto L_0x0984
            goto L_0x067b
        L_0x0673:
            r11 = r77
            r41 = r2
            r40 = r7
            r39 = r13
        L_0x067b:
            if (r40 == 0) goto L_0x0788
            r1 = 2
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x0051 }
            r1 = 42
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0051 }
            r1 = 1
            r2[r1] = r6     // Catch:{ all -> 0x0051 }
            r1 = 0
            r2[r1] = r40     // Catch:{ all -> 0x0051 }
            r3 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0051 }
            if (r6 != 0) goto L_0x06db
            int r3 = android.view.View.MeasureSpec.getMode(r1)     // Catch:{ all -> 0x0051 }
            r6 = 24
            int r48 = 24 - r3
            int r3 = android.os.Process.myTid()     // Catch:{ all -> 0x0051 }
            int r3 = r3 >> 22
            char r3 = (char) r3     // Catch:{ all -> 0x0051 }
            int r6 = android.view.View.combineMeasuredStates(r1, r1)     // Catch:{ all -> 0x0051 }
            int r6 = r6 + 689
            byte[] r7 = $$a     // Catch:{ all -> 0x0051 }
            int r7 = r7.length     // Catch:{ all -> 0x0051 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x0051 }
            r9 = 5
            int r10 = r7 + -5
            byte r9 = (byte) r10     // Catch:{ all -> 0x0051 }
            r10 = 1
            int r12 = r9 + 1
            byte r12 = (byte) r12     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0051 }
            k(r7, r9, r12, r13)     // Catch:{ all -> 0x0051 }
            r1 = 0
            r7 = r13[r1]     // Catch:{ all -> 0x0051 }
            r53 = r7
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            r7 = 2
            java.lang.Class[] r9 = new java.lang.Class[r7]     // Catch:{ all -> 0x0051 }
            r9[r1] = r15     // Catch:{ all -> 0x0051 }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0051 }
            r10 = 1
            r9[r10] = r7     // Catch:{ all -> 0x0051 }
            r51 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r52 = 0
            r49 = r3
            r50 = r6
            r54 = r9
            java.lang.Object r6 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x06db:
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0051 }
            r3 = 0
            java.lang.Object r2 = r6.invoke(r3, r2)     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0051 }
            long r2 = r2.longValue()     // Catch:{ all -> 0x0051 }
            r6 = 29886920(0x1c809c8, float:7.348243E-38)
            long r6 = (long) r6
            r9 = 284(0x11c, float:3.98E-43)
            long r9 = (long) r9
            long r9 = r9 * r6
            r12 = -282(0xfffffffffffffee6, float:NaN)
            long r12 = (long) r12
            long r12 = r12 * r2
            long r12 = r12 + r9
            r9 = -283(0xfffffffffffffee5, float:NaN)
            long r9 = (long) r9
            long r48 = r6 ^ r41
            long r50 = r48 | r2
            long r50 = r50 ^ r41
            long r52 = r48 | r4
            long r52 = r52 ^ r41
            long r50 = r50 | r52
            long r9 = r9 * r50
            long r9 = r9 + r12
            r12 = 283(0x11b, float:3.97E-43)
            long r12 = (long) r12
            long r2 = r2 ^ r41
            long r6 = r6 | r2
            long r6 = r6 ^ r41
            long r6 = r6 * r12
            long r6 = r6 + r9
            long r2 = r48 | r2
            long r2 = r2 | r4
            long r2 = r2 ^ r41
            long r12 = r12 * r2
            long r12 = r12 + r6
            r2 = 1607760627(0x5fd47af3, float:3.0621634E19)
            long r2 = (long) r2
            long r12 = r12 + r2
            r2 = 32
            long r6 = r12 >> r2
            int r2 = (int) r6
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
            long r6 = r3.freeMemory()
            int r3 = (int) r6
            r6 = -272629889(0xffffffffefbfff7f, float:-1.1884103E29)
            r6 = r6 | r3
            int r6 = r6 * -676
            r7 = -1188157766(0xffffffffb92e26ba, float:-1.660836E-4)
            int r6 = r6 + r7
            int r7 = ~r3
            r9 = 1161416487(0x4539cf27, float:2972.947)
            r9 = r9 | r7
            int r9 = ~r9
            r10 = 272629888(0x10400080, float:3.786571E-29)
            r9 = r9 | r10
            int r9 = r9 * 676
            int r9 = r9 + r6
            r6 = -275809924(0xffffffffef8f797c, float:-8.880644E28)
            r6 = r6 | r7
            int r6 = ~r6
            r7 = 3180035(0x308603, float:4.456178E-39)
            r6 = r6 | r7
            r7 = 1434046375(0x5579cfa7, float:1.7166891E13)
            r3 = r3 | r7
            int r3 = ~r3
            r3 = r3 | r6
            int r3 = r3 * 676
            int r3 = r3 + r9
            r2 = r2 & r3
            int r3 = (int) r12
            r6 = -845086019(0xffffffffcda102bd, float:-3.37663904E8)
            r7 = r6 | r11
            int r7 = ~r7
            r9 = 844541186(0x3256ad02, float:1.2495777E-8)
            r7 = r7 | r9
            int r7 = r7 * 336
            r9 = -501357939(0xffffffffe21de28d, float:-7.281159E20)
            int r7 = r7 + r9
            r9 = 2012654867(0x77f6ad13, float:1.000637E34)
            r10 = r9 | r11
            int r10 = ~r10
            r12 = -2013199700(0xffffffff880102ac, float:-3.8822666E-34)
            r10 = r10 | r12
            int r10 = r10 * -168
            int r10 = r10 + r7
            r7 = r38 | r9
            int r7 = ~r7
            r6 = r6 | r7
            int r6 = r6 * 168
            int r6 = r6 + r10
            r3 = r3 & r6
            r6 = r2 ^ r3
            r2 = r2 & r3
            r2 = r2 | r6
            r3 = 477111747(0x1c7025c3, float:7.9458145E-22)
            if (r2 == r3) goto L_0x0984
        L_0x0788:
            if (r8 == 0) goto L_0x0889
            r2 = 2
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x0051 }
            r2 = 42
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0051 }
            r2 = 1
            r3[r2] = r6     // Catch:{ all -> 0x0051 }
            r1 = 0
            r3[r1] = r8     // Catch:{ all -> 0x0051 }
            r2 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0051 }
            if (r6 != 0) goto L_0x07e6
            int r2 = android.view.View.MeasureSpec.getSize(r1)     // Catch:{ all -> 0x0051 }
            r6 = 24
            int r48 = r2 + 24
            int r2 = android.graphics.Color.alpha(r1)     // Catch:{ all -> 0x0051 }
            char r2 = (char) r2     // Catch:{ all -> 0x0051 }
            int r6 = android.graphics.Color.argb(r1, r1, r1, r1)     // Catch:{ all -> 0x0051 }
            int r6 = r6 + 689
            byte[] r7 = $$a     // Catch:{ all -> 0x0051 }
            int r7 = r7.length     // Catch:{ all -> 0x0051 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x0051 }
            r8 = 5
            int r9 = r7 + -5
            byte r8 = (byte) r9     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r10 = r8 + 1
            byte r10 = (byte) r10     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r7, r8, r10, r12)     // Catch:{ all -> 0x0051 }
            r1 = 0
            r7 = r12[r1]     // Catch:{ all -> 0x0051 }
            r53 = r7
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            r7 = 2
            java.lang.Class[] r8 = new java.lang.Class[r7]     // Catch:{ all -> 0x0051 }
            r8[r1] = r15     // Catch:{ all -> 0x0051 }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0051 }
            r9 = 1
            r8[r9] = r7     // Catch:{ all -> 0x0051 }
            r51 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r52 = 0
            r49 = r2
            r50 = r6
            r54 = r8
            java.lang.Object r6 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x07e6:
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0051 }
            r2 = 0
            java.lang.Object r3 = r6.invoke(r2, r3)     // Catch:{ all -> 0x0051 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0051 }
            long r2 = r3.longValue()     // Catch:{ all -> 0x0051 }
            r6 = -147294435(0xfffffffff738771d, float:-3.7414005E33)
            long r6 = (long) r6
            int r8 = java.lang.Thread.activeCount()
            r9 = 1058(0x422, float:1.483E-42)
            long r9 = (long) r9
            r12 = 530(0x212, float:7.43E-43)
            long r12 = (long) r12
            long r48 = r12 * r6
            long r48 = r48 + r9
            long r12 = r12 * r2
            long r12 = r12 + r48
            r9 = 529(0x211, float:7.41E-43)
            long r9 = (long) r9
            r48 = r2
            long r1 = (long) r8
            long r50 = r1 ^ r41
            long r50 = r50 | r6
            long r50 = r50 ^ r41
            long r52 = r6 | r48
            long r52 = r52 ^ r41
            long r50 = r50 | r52
            long r50 = r50 * r9
            long r50 = r50 + r12
            long r12 = r48 ^ r41
            long r1 = r1 | r6
            long r1 = r1 ^ r41
            long r1 = r1 | r12
            long r9 = r9 * r1
            long r9 = r9 + r50
            r1 = 1784941982(0x6a640d9e, float:6.892485E25)
            long r1 = (long) r1
            long r9 = r9 + r1
            r1 = 32
            long r2 = r9 >> r1
            int r1 = (int) r2
            r2 = 2036267724(0x795efacc, float:7.236104E34)
            int r2 = android.support.v4.media.session.h.i(r2)
            int r3 = ~r2
            r6 = -738518766(0xffffffffd3fb1912, float:-2.1569148E12)
            r6 = r6 | r3
            int r6 = ~r6
            r7 = 271496(0x42488, float:3.80447E-40)
            r6 = r6 | r7
            int r6 = r6 * 184
            r7 = 2083573082(0x7c30cd5a, float:3.672037E36)
            int r6 = r6 + r7
            r7 = 1380974850(0x52500102, float:2.23342526E11)
            r2 = r2 | r7
            int r2 = r2 * -184
            int r2 = r2 + r6
            r6 = 2119222119(0x7e50c367, float:6.93735E37)
            r3 = r3 | r6
            int r3 = ~r3
            int r3 = r3 * 184
            int r3 = r3 + r2
            r1 = r1 & r3
            int r2 = (int) r9
            r3 = 2049808367(0x7a2d97ef, float:2.2533723E35)
            r3 = r38 | r3
            int r3 = ~r3
            r6 = 807932518(0x30281266, float:6.114419E-10)
            r3 = r3 | r6
            int r3 = r3 * 220
            r6 = -715479471(0xffffffffd55aa651, float:-1.50254911E13)
            int r3 = r3 + r6
            r6 = 1915294574(0x7229136e, float:3.3488932E30)
            r6 = r38 | r6
            int r6 = ~r6
            r7 = 942446311(0x382c96e7, float:4.1148534E-5)
            r6 = r6 | r7
            int r6 = r6 * -440
            int r6 = r6 + r3
            r3 = 2049808367(0x7a2d97ef, float:2.2533723E35)
            r3 = r3 | r11
            int r3 = r3 * 220
            int r3 = r3 + r6
            r2 = r2 & r3
            r3 = r1 ^ r2
            r1 = r1 & r2
            r1 = r1 | r3
            r2 = -1032769152(0xffffffffc2713180, float:-60.29834)
            if (r1 == r2) goto L_0x0984
        L_0x0889:
            if (r40 == 0) goto L_0x0c93
            r1 = 2
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x0051 }
            r1 = 42
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0051 }
            r1 = 1
            r2[r1] = r3     // Catch:{ all -> 0x0051 }
            r1 = 0
            r2[r1] = r40     // Catch:{ all -> 0x0051 }
            r3 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0051 }
            if (r6 != 0) goto L_0x08e5
            int r3 = android.os.Process.getGidForName(r39)     // Catch:{ all -> 0x0051 }
            int r48 = r3 + 25
            int r3 = android.view.KeyEvent.getDeadChar(r1, r1)     // Catch:{ all -> 0x0051 }
            char r3 = (char) r3     // Catch:{ all -> 0x0051 }
            int r6 = android.graphics.Color.red(r1)     // Catch:{ all -> 0x0051 }
            int r6 = 689 - r6
            byte[] r7 = $$a     // Catch:{ all -> 0x0051 }
            int r7 = r7.length     // Catch:{ all -> 0x0051 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x0051 }
            r8 = 5
            int r9 = r7 + -5
            byte r8 = (byte) r9     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r10 = r8 + 1
            byte r10 = (byte) r10     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r7, r8, r10, r12)     // Catch:{ all -> 0x0051 }
            r1 = 0
            r7 = r12[r1]     // Catch:{ all -> 0x0051 }
            r53 = r7
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            r7 = 2
            java.lang.Class[] r8 = new java.lang.Class[r7]     // Catch:{ all -> 0x0051 }
            r8[r1] = r15     // Catch:{ all -> 0x0051 }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0051 }
            r9 = 1
            r8[r9] = r7     // Catch:{ all -> 0x0051 }
            r51 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r52 = 0
            r49 = r3
            r50 = r6
            r54 = r8
            java.lang.Object r6 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x08e5:
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0051 }
            r3 = 0
            java.lang.Object r2 = r6.invoke(r3, r2)     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0051 }
            long r2 = r2.longValue()     // Catch:{ all -> 0x0051 }
            r6 = 1627176943(0x60fcbfef, float:1.4570031E20)
            long r6 = (long) r6
            r8 = -391(0xfffffffffffffe79, float:NaN)
            long r8 = (long) r8
            long r8 = r8 * r6
            r10 = -195(0xffffffffffffff3d, float:NaN)
            long r12 = (long) r10
            long r12 = r12 * r2
            long r12 = r12 + r8
            r8 = -196(0xffffffffffffff3c, float:NaN)
            long r8 = (long) r8
            long r48 = r2 ^ r41
            long r50 = r48 | r6
            long r50 = r50 ^ r41
            long r52 = r2 | r4
            long r52 = r52 ^ r41
            long r50 = r50 | r52
            long r8 = r8 * r50
            long r8 = r8 + r12
            r10 = 392(0x188, float:5.5E-43)
            long r12 = (long) r10
            long r2 = r2 | r6
            long r12 = r12 * r2
            long r12 = r12 + r8
            r2 = 196(0xc4, float:2.75E-43)
            long r2 = (long) r2
            long r6 = r6 ^ r41
            long r6 = r6 | r48
            long r6 = r6 ^ r41
            long r6 = r6 | r52
            long r2 = r2 * r6
            long r2 = r2 + r12
            r6 = 10470604(0x9fc4cc, float:1.4672441E-38)
            long r6 = (long) r6
            long r2 = r2 + r6
            r6 = 32
            long r7 = r2 >> r6
            int r6 = (int) r7
            r7 = -2102358376(0xffffffff82b08e98, float:-2.594272E-37)
            r8 = r38 | r7
            int r8 = ~r8
            r9 = 755380325(0x2d063065, float:7.627764E-12)
            r8 = r8 | r9
            int r8 = r8 * -160
            r9 = -886082102(0xffffffffcb2f75ca, float:-1.1498954E7)
            int r8 = r8 + r9
            r9 = 755382509(0x2d0638ed, float:7.629658E-12)
            r9 = r9 | r38
            int r9 = ~r9
            r7 = r7 | r9
            int r7 = r7 * 160
            int r7 = r7 + r8
            r6 = r6 & r7
            int r3 = (int) r2
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r7 = r2.freeMemory()
            int r2 = (int) r7
            int r7 = ~r2
            r8 = -690050442(0xffffffffd6deaa76, float:-1.22411853E14)
            r7 = r7 | r8
            int r7 = r7 * 1444
            r8 = 1153123995(0x44bb469b, float:1498.2064)
            int r7 = r7 + r8
            r8 = 1622814566(0x60ba2f66, float:1.0732843E20)
            r8 = r8 | r2
            int r8 = ~r8
            r9 = -1773895664(0xffffffff96448010, float:-1.5873163E-25)
            r8 = r8 | r9
            r9 = 1234926319(0x499b7aef, float:1273693.9)
            r2 = r2 | r9
            int r2 = ~r2
            r2 = r2 | r8
            r8 = -1444(0xfffffffffffffa5c, float:NaN)
            r9 = 212066(0x33c62, float:2.97168E-40)
            int r2 = android.support.v4.media.session.h.k(r2, r8, r7, r9)
            r2 = r2 & r3
            r3 = r6 ^ r2
            r2 = r2 & r6
            r2 = r2 | r3
            r3 = 542074309(0x204f65c5, float:1.7567255E-19)
            if (r2 != r3) goto L_0x0c93
        L_0x0984:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 33
            if (r2 <= r3) goto L_0x0ba9
            int r2 = j
            r3 = r2 ^ 87
            r2 = r2 & 87
            r6 = 1
            int r2 = r2 << r6
            int r3 = r3 + r2
            int r2 = r3 % 128
            f11182i = r2
            r2 = 2
            int r3 = r3 % r2
            r1 = 0
            if (r3 == 0) goto L_0x0a9e
            int r2 = android.view.KeyEvent.getDeadChar(r6, r1)
            int r2 = -r2
            r3 = r2 & 46
            r2 = r2 | 46
            int r3 = r3 + r2
            java.lang.Object[] r2 = new java.lang.Object[r6]
            java.lang.String r7 = ""
            r8 = 0
            m(r8, r8, r3, r7, r2)
            r2 = r2[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object[] r3 = new java.lang.Object[r6]     // Catch:{ all -> 0x0051 }
            r3[r1] = r2     // Catch:{ all -> 0x0051 }
            r2 = 1072162292(0x3fe7e5f4, float:1.8117051)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0051 }
            if (r2 != 0) goto L_0x09fd
            int r2 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0051 }
            r6 = 16
            int r2 = r2 >> r6
            int r48 = r2 + 23
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r30)     // Catch:{ all -> 0x0051 }
            int r2 = r2 + 24220
            char r2 = (char) r2     // Catch:{ all -> 0x0051 }
            int r7 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0051 }
            int r7 = r7 >> r6
            int r6 = r7 + 2019
            r1 = 0
            byte r7 = (byte) r1     // Catch:{ all -> 0x0051 }
            r8 = 1
            int r9 = r7 + -1
            byte r9 = (byte) r9     // Catch:{ all -> 0x0051 }
            int r10 = r9 + 1
            byte r10 = (byte) r10     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r8]     // Catch:{ all -> 0x0051 }
            k(r7, r9, r10, r12)     // Catch:{ all -> 0x0051 }
            r7 = r12[r1]     // Catch:{ all -> 0x0051 }
            r53 = r7
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r7 = new java.lang.Class[r8]     // Catch:{ all -> 0x0051 }
            r7[r1] = r15     // Catch:{ all -> 0x0051 }
            r51 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
            r52 = 0
            r49 = r2
            r50 = r6
            r54 = r7
            java.lang.Object r2 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x09fd:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0051 }
            r6 = 0
            java.lang.Object r2 = r2.invoke(r6, r3)     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0051 }
            long r2 = r2.longValue()     // Catch:{ all -> 0x0051 }
            r6 = -119180012(0xfffffffff8e57514, float:-3.7231581E34)
            long r6 = (long) r6
            r8 = -721(0xfffffffffffffd2f, float:NaN)
            long r8 = (long) r8
            long r12 = r8 * r6
            long r8 = r8 * r2
            long r8 = r8 + r12
            r10 = 1444(0x5a4, float:2.023E-42)
            long r12 = (long) r10
            long r48 = r6 ^ r41
            long r50 = r2 ^ r41
            long r52 = r48 | r50
            long r52 = r52 ^ r41
            long r43 = r43 | r52
            long r52 = r6 | r2
            long r52 = r52 ^ r41
            long r43 = r43 | r52
            long r12 = r12 * r43
            long r12 = r12 + r8
            r8 = -1444(0xfffffffffffffa5c, float:NaN)
            long r8 = (long) r8
            long r43 = r6 | r4
            long r43 = r43 ^ r41
            long r43 = r52 | r43
            long r4 = r4 | r2
            long r4 = r4 ^ r41
            long r4 = r43 | r4
            long r8 = r8 * r4
            long r8 = r8 + r12
            r4 = 722(0x2d2, float:1.012E-42)
            long r4 = (long) r4
            long r2 = r48 | r2
            long r2 = r2 ^ r41
            long r6 = r50 | r6
            long r6 = r6 ^ r41
            long r2 = r2 | r6
            long r4 = r4 * r2
            long r4 = r4 + r8
            r2 = -624872628(0xffffffffdac1334c, float:-2.7190536E16)
            long r2 = (long) r2
            long r4 = r4 + r2
            r2 = 69
            long r6 = r4 >> r2
            int r2 = (int) r6
            r3 = 737487755(0x2bf52b8b, float:1.7420383E-12)
            r3 = r3 | r38
            int r3 = ~r3
            r6 = 2120253129(0x7e607ec9, float:7.4601344E37)
            r6 = r6 | r11
            int r6 = ~r6
            r3 = r3 | r6
            int r3 = r3 * 210
            r6 = 411908830(0x188d3ade, float:3.6507086E-24)
            int r3 = r3 + r6
            r6 = -26542339(0xfffffffffe6afefd, float:-7.809083E37)
            r6 = r38 | r6
            int r6 = ~r6
            r7 = -1409307713(0xffffffffabffabbf, float:-1.8166509E-12)
            r7 = r7 | r11
            int r7 = ~r7
            r6 = r6 | r7
            int r6 = r6 * 210
            int r6 = r6 + r3
            r2 = r2 & r6
            int r3 = (int) r4
            int r4 = android.os.Process.myTid()
            int r4 = ~r4
            r5 = 524557301(0x1f441bf5, float:4.152774E-20)
            r4 = r4 | r5
            int r4 = ~r4
            r5 = 340005269(0x14441195, float:9.898939E-27)
            r5 = r5 | r4
            int r5 = r5 * -970
            r6 = -971441881(0xffffffffc618f927, float:-9790.288)
            int r5 = r5 + r6
            r6 = 184552032(0xb000a60, float:2.465971E-32)
            r4 = r4 | r6
            int r4 = r4 * 970
            int r4 = r4 + r5
            r3 = r3 & r4
            r4 = r2 ^ r3
            r2 = r2 & r3
            r2 = r2 | r4
            r3 = 1
            if (r2 != r3) goto L_0x0ba4
            goto L_0x0b9f
        L_0x0a9e:
            int r2 = android.view.KeyEvent.getDeadChar(r1, r1)
            int r2 = -r2
            r3 = r2 | 127(0x7f, float:1.78E-43)
            r4 = 1
            int r3 = r3 << r4
            r2 = r2 ^ 127(0x7f, float:1.78E-43)
            int r3 = r3 - r2
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.String r5 = ""
            r6 = 0
            m(r6, r6, r3, r5, r2)
            r2 = r2[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x0051 }
            r3[r1] = r2     // Catch:{ all -> 0x0051 }
            r2 = 1072162292(0x3fe7e5f4, float:1.8117051)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0051 }
            if (r2 != 0) goto L_0x0b06
            float r2 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0051 }
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            int r48 = r2 + 22
            int r2 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0051 }
            r4 = 16
            int r2 = r2 >> r4
            int r2 = 24219 - r2
            char r2 = (char) r2     // Catch:{ all -> 0x0051 }
            int r4 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0051 }
            r5 = 8
            int r4 = r4 >> r5
            int r4 = r4 + 2019
            r1 = 0
            byte r5 = (byte) r1     // Catch:{ all -> 0x0051 }
            r6 = 1
            int r7 = r5 + -1
            byte r7 = (byte) r7     // Catch:{ all -> 0x0051 }
            int r8 = r7 + 1
            byte r8 = (byte) r8     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ all -> 0x0051 }
            k(r5, r7, r8, r9)     // Catch:{ all -> 0x0051 }
            r5 = r9[r1]     // Catch:{ all -> 0x0051 }
            r53 = r5
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r5 = new java.lang.Class[r6]     // Catch:{ all -> 0x0051 }
            r5[r1] = r15     // Catch:{ all -> 0x0051 }
            r51 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
            r52 = 0
            r49 = r2
            r50 = r4
            r54 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x0b06:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r2 = r2.invoke(r4, r3)     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0051 }
            long r2 = r2.longValue()     // Catch:{ all -> 0x0051 }
            r4 = -496547251(0xffffffffe2674a4d, float:-1.06663795E21)
            long r4 = (long) r4
            int r6 = android.support.v4.media.session.h.h()
            r7 = 253(0xfd, float:3.55E-43)
            long r7 = (long) r7
            long r9 = r7 * r4
            long r7 = r7 * r2
            long r7 = r7 + r9
            r9 = -252(0xffffffffffffff04, float:NaN)
            long r9 = (long) r9
            long r12 = r4 ^ r41
            long r43 = r2 ^ r41
            long r12 = r12 | r43
            long r12 = r12 ^ r41
            r48 = r2
            long r1 = (long) r6
            long r50 = r1 ^ r41
            long r43 = r43 | r50
            long r50 = r43 ^ r41
            long r12 = r12 | r50
            long r48 = r4 | r48
            long r1 = r48 | r1
            long r1 = r1 ^ r41
            long r12 = r12 | r1
            long r12 = r12 * r9
            long r12 = r12 + r7
            long r9 = r9 * r48
            long r9 = r9 + r12
            r3 = 252(0xfc, float:3.53E-43)
            long r6 = (long) r3
            long r3 = r43 | r4
            long r3 = r3 ^ r41
            long r1 = r1 | r3
            long r6 = r6 * r1
            long r6 = r6 + r9
            r1 = -247505389(0xfffffffff13f5e13, float:-9.4760585E29)
            long r1 = (long) r1
            long r6 = r6 + r1
            r1 = 32
            long r2 = r6 >> r1
            int r1 = (int) r2
            r2 = 294324844(0x118b0a6c, float:2.1936756E-28)
            r3 = r2 | r11
            int r3 = ~r3
            r4 = 1142901566(0x441f4b3e, float:637.17566)
            r3 = r3 | r4
            int r3 = r3 * 191
            r4 = -1727137349(0xffffffff990df9bb, float:-7.339962E-24)
            int r3 = r3 + r4
            r2 = r38 | r2
            int r2 = ~r2
            r4 = 1142178066(0x44144112, float:593.0167)
            r2 = r2 | r4
            int r2 = r2 * 191
            int r2 = r2 + r3
            r1 = r1 & r2
            int r2 = (int) r6
            int r3 = android.support.v4.media.session.h.h()
            r4 = -74871828(0xfffffffffb898bec, float:-1.4283652E36)
            r5 = r4 | r3
            int r5 = ~r5
            r6 = -1582742959(0xffffffffa1a94251, float:-1.1469439E-18)
            r5 = r5 | r6
            r6 = 262(0x106, float:3.67E-43)
            int r5 = r5 * 262
            r7 = 1403564669(0x53a8b27d, float:1.44909808E12)
            int r5 = r5 + r7
            int r3 = ~r3
            r3 = r3 | r4
            int r3 = ~r3
            r4 = -1582742959(0xffffffffa1a94251, float:-1.1469439E-18)
            r3 = r3 | r4
            int r3 = r3 * 262
            int r3 = r3 + r5
            r2 = r2 & r3
            r3 = r1 ^ r2
            r1 = r1 & r2
            r1 = r1 | r3
            r2 = 1
            if (r1 != r2) goto L_0x0ba4
        L_0x0b9f:
            r2 = r39
            r13 = 1
            goto L_0x0c8f
        L_0x0ba4:
            r2 = r39
            r13 = 0
            goto L_0x0c8f
        L_0x0ba9:
            r1 = 0
            int r2 = android.graphics.ImageFormat.getBitsPerPixel(r1)
            int r2 = 8512 - r2
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r5 = "布罟᳝㷖?馂뛑吞留ኙ㏖턘"
            l(r5, r2, r4)
            r2 = r4[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x0051 }
            r4[r1] = r2     // Catch:{ all -> 0x0051 }
            r2 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0051 }
            if (r3 != 0) goto L_0x0c11
            r2 = r39
            int r3 = android.text.TextUtils.getOffsetAfter(r2, r1)     // Catch:{ all -> 0x0051 }
            r5 = 24
            int r48 = r3 + 24
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0051 }
            r5 = 16
            int r3 = r3 >> r5
            r5 = 52382(0xcc9e, float:7.3403E-41)
            int r5 = r5 - r3
            char r3 = (char) r5     // Catch:{ all -> 0x0051 }
            int r5 = android.view.View.resolveSize(r1, r1)     // Catch:{ all -> 0x0051 }
            int r5 = r5 + 1923
            byte[] r6 = $$a     // Catch:{ all -> 0x0051 }
            int r6 = r6.length     // Catch:{ all -> 0x0051 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x0051 }
            r7 = 5
            int r8 = r6 + -5
            byte r7 = (byte) r8     // Catch:{ all -> 0x0051 }
            r8 = 1
            int r9 = r7 + 1
            byte r9 = (byte) r9     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x0051 }
            k(r6, r7, r9, r10)     // Catch:{ all -> 0x0051 }
            r1 = 0
            r6 = r10[r1]     // Catch:{ all -> 0x0051 }
            r53 = r6
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r6 = new java.lang.Class[r8]     // Catch:{ all -> 0x0051 }
            r6[r1] = r15     // Catch:{ all -> 0x0051 }
            r51 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r52 = 0
            r49 = r3
            r50 = r5
            r54 = r6
            java.lang.Object r3 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
            goto L_0x0c13
        L_0x0c11:
            r2 = r39
        L_0x0c13:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0051 }
            r5 = 0
            java.lang.Object r3 = r3.invoke(r5, r4)     // Catch:{ all -> 0x0051 }
            int r4 = android.view.ViewConfiguration.getTouchSlop()
            r5 = 8
            int r4 = r4 >> r5
            int r4 = -r4
            int r5 = com.facetec.sdk.fa.AnonymousClass9.c()
            int r6 = r4 * 989
            r7 = -125349(0xfffffffffffe165b, float:NaN)
            r8 = r6 | r7
            r9 = 1
            int r8 = r8 << r9
            r6 = r6 ^ r7
            int r8 = r8 - r6
            int r6 = ~r5
            r7 = -128(0xffffffffffffff80, float:NaN)
            r6 = r6 | r7
            r7 = r6 ^ r4
            r6 = r6 & r4
            r6 = r6 | r7
            int r6 = ~r6
            r7 = r4 ^ 127(0x7f, float:1.78E-43)
            r9 = r4 & 127(0x7f, float:1.78E-43)
            r7 = r7 | r9
            r9 = r7 ^ r5
            r7 = r7 & r5
            r7 = r7 | r9
            int r7 = ~r7
            r9 = r6 ^ r7
            r6 = r6 & r7
            r6 = r6 | r9
            int r6 = r6 * 988
            r7 = r8 | r6
            r9 = 1
            int r7 = r7 << r9
            r6 = r6 ^ r8
            int r7 = r7 - r6
            r6 = -128(0xffffffffffffff80, float:NaN)
            r8 = r4 ^ -128(0xffffffffffffff80, float:NaN)
            r9 = r4 & -128(0xffffffffffffff80, float:NaN)
            r8 = r8 | r9
            int r8 = r8 * -988
            int r8 = r8 + r7
            int r7 = ~r4
            r9 = r7 ^ -128(0xffffffffffffff80, float:NaN)
            r7 = r7 & r6
            r7 = r7 | r9
            int r7 = ~r7
            r9 = r6 ^ r5
            r10 = r6 & r5
            r6 = r9 | r10
            int r6 = ~r6
            r9 = r7 ^ r6
            r6 = r6 & r7
            r6 = r6 | r9
            int r5 = ~r5
            r4 = r4 | r5
            r4 = r4 | 127(0x7f, float:1.78E-43)
            int r4 = ~r4
            r5 = r6 ^ r4
            r4 = r4 & r6
            r4 = r4 | r5
            int r4 = r4 * 988
            int r4 = -r4
            int r4 = -r4
            r5 = r8 | r4
            r6 = 1
            int r5 = r5 << r6
            r4 = r4 ^ r8
            int r5 = r5 - r4
            java.lang.Object[] r4 = new java.lang.Object[r6]
            java.lang.String r6 = ""
            r7 = 0
            m(r7, r7, r5, r6, r4)
            r1 = 0
            r4 = r4[r1]
            java.lang.String r4 = (java.lang.String) r4
            boolean r13 = r3.equals(r4)
        L_0x0c8f:
            if (r13 == 0) goto L_0x0ca2
            r13 = 1
            goto L_0x0ca3
        L_0x0c93:
            r2 = r39
            goto L_0x0ca2
        L_0x0c96:
            r11 = r1
            r41 = r2
        L_0x0c99:
            r2 = r13
            r38 = r14
            goto L_0x0ca2
        L_0x0c9d:
            r11 = r1
            r41 = r2
            r15 = r12
            goto L_0x0c99
        L_0x0ca2:
            r13 = 0
        L_0x0ca3:
            if (r13 == 0) goto L_0x0ca8
            r3 = 93
            goto L_0x0caa
        L_0x0ca8:
            r3 = 70
        L_0x0caa:
            r4 = 93
            if (r3 == r4) goto L_0x4191
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()
            r4 = 16
            int r3 = r3 >> r4
            int r3 = -r3
            int r3 = -r3
            r4 = 48731(0xbe5b, float:6.8287E-41)
            r4 = r4 | r3
            r6 = 1
            int r4 = r4 << r6
            r7 = 48731(0xbe5b, float:6.8287E-41)
            r3 = r3 ^ r7
            int r4 = r4 - r3
            java.lang.Object[] r3 = new java.lang.Object[r6]
            java.lang.String r6 = "帐⊥政ꝶ⠪橿"
            l(r6, r4, r3)
            r1 = 0
            r3 = r3[r1]
            r48 = r3
            java.lang.String r48 = (java.lang.String) r48
            int r3 = android.text.TextUtils.getTrimmedLength(r2)
            int r4 = com.facetec.sdk.on.c.e()
            int r6 = r3 * 503
            r7 = 63881(0xf989, float:8.9516E-41)
            int r6 = r6 + r7
            r7 = r3 ^ 127(0x7f, float:1.78E-43)
            r8 = r3 & 127(0x7f, float:1.78E-43)
            r7 = r7 | r8
            int r7 = r7 * -502
            int r7 = -r7
            int r7 = -r7
            int r7 = ~r7
            int r6 = r6 - r7
            r7 = 1
            int r6 = r6 - r7
            int r7 = ~r3
            r8 = -128(0xffffffffffffff80, float:NaN)
            r9 = r7 ^ -128(0xffffffffffffff80, float:NaN)
            r10 = r7 & -128(0xffffffffffffff80, float:NaN)
            r8 = r9 | r10
            int r8 = ~r8
            int r9 = ~r3
            int r10 = ~r4
            r12 = r9 ^ r10
            r9 = r9 & r10
            r9 = r9 | r12
            int r9 = ~r9
            r12 = r8 ^ r9
            r8 = r8 & r9
            r8 = r8 | r12
            r3 = r3 | 127(0x7f, float:1.78E-43)
            r9 = r3 ^ r4
            r12 = r3 & r4
            r9 = r9 | r12
            int r9 = ~r9
            r12 = r8 ^ r9
            r8 = r8 & r9
            r8 = r8 | r12
            int r8 = r8 * -502
            int r8 = -r8
            int r8 = -r8
            r9 = r6 | r8
            r12 = 1
            int r9 = r9 << r12
            r6 = r6 ^ r8
            int r9 = r9 - r6
            r6 = r7 ^ r10
            r7 = r7 & r10
            r6 = r6 | r7
            r6 = r6 | 127(0x7f, float:1.78E-43)
            int r6 = ~r6
            r3 = r3 | r4
            int r3 = ~r3
            r3 = r3 | r6
            int r3 = r3 * 502
            int r3 = -r3
            int r3 = -r3
            r4 = r9 & r3
            r3 = r3 | r9
            int r4 = r4 + r3
            r3 = 1
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r7 = ""
            r8 = 0
            m(r8, r8, r4, r7, r6)
            r1 = 0
            r4 = r6[r1]
            r49 = r4
            java.lang.String r49 = (java.lang.String) r49
            int r4 = android.view.Gravity.getAbsoluteGravity(r1, r1)
            int r4 = -r4
            int r4 = -r4
            int r4 = ~r4
            int r4 = 126 - r4
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r7 = ""
            m(r8, r8, r4, r7, r6)
            r4 = r6[r1]
            r50 = r4
            java.lang.String r50 = (java.lang.String) r50
            int r4 = android.view.ViewConfiguration.getPressedStateDuration()
            r6 = 16
            int r4 = r4 >> r6
            int r4 = -r4
            r6 = r4 | 127(0x7f, float:1.78E-43)
            int r6 = r6 << r3
            r4 = r4 ^ 127(0x7f, float:1.78E-43)
            int r6 = r6 - r4
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r3 = ""
            r7 = 0
            m(r7, r7, r6, r3, r4)
            r1 = 0
            r3 = r4[r1]
            r51 = r3
            java.lang.String r51 = (java.lang.String) r51
            int r3 = android.os.Process.myTid()
            int r3 = r3 >> 22
            int r3 = -r3
            int r3 = -r3
            int r3 = ~r3
            int r3 = 126 - r3
            r4 = 1
            java.lang.Object[] r6 = new java.lang.Object[r4]
            java.lang.String r4 = ""
            r7 = 0
            m(r7, r7, r3, r4, r6)
            r1 = 0
            r3 = r6[r1]
            r52 = r3
            java.lang.String r52 = (java.lang.String) r52
            int r3 = android.view.MotionEvent.axisFromString(r2)
            int r4 = r3 * -109
            r6 = 527472(0x80c70, float:7.39146E-40)
            r6 = r6 ^ r4
            r7 = 527472(0x80c70, float:7.39146E-40)
            r4 = r4 & r7
            r7 = 1
            int r4 = r4 << r7
            int r6 = r6 + r4
            int r4 = ~r3
            r7 = r11 ^ 4752(0x1290, float:6.659E-42)
            r8 = r11 & 4752(0x1290, float:6.659E-42)
            r7 = r7 | r8
            int r7 = ~r7
            r8 = r4 ^ r7
            r7 = r7 & r4
            r7 = r7 | r8
            int r7 = r7 * -220
            int r7 = r7 + r6
            r6 = r3 | 4752(0x1290, float:6.659E-42)
            int r6 = ~r6
            r8 = r11 | 4752(0x1290, float:6.659E-42)
            int r8 = ~r8
            r9 = r6 ^ r8
            r6 = r6 & r8
            r6 = r6 | r9
            int r6 = r6 * 220
            int r6 = ~r6
            int r7 = r7 - r6
            r6 = 1
            int r7 = r7 - r6
            r6 = r4 ^ 4752(0x1290, float:6.659E-42)
            r4 = r4 & 4752(0x1290, float:6.659E-42)
            r4 = r4 | r6
            int r4 = ~r4
            r6 = -4753(0xffffffffffffed6f, float:NaN)
            r6 = r6 ^ r3
            r8 = -4753(0xffffffffffffed6f, float:NaN)
            r3 = r3 & r8
            r3 = r3 | r6
            int r3 = ~r3
            r6 = r4 ^ r3
            r3 = r3 & r4
            r3 = r3 | r6
            int r3 = r3 * 110
            int r3 = -r3
            int r3 = -r3
            r4 = r7 & r3
            r3 = r3 | r7
            int r4 = r4 + r3
            r3 = 1
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r7 = "帘䲐笆榨ᑠ˞ㅎ?쩼螺鈦肦"
            l(r7, r4, r6)
            r1 = 0
            r4 = r6[r1]
            r53 = r4
            java.lang.String r53 = (java.lang.String) r53
            int r4 = android.graphics.Color.blue(r1)
            int r4 = -r4
            r6 = r4 | 127(0x7f, float:1.78E-43)
            int r6 = r6 << r3
            r4 = r4 ^ 127(0x7f, float:1.78E-43)
            int r6 = r6 - r4
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r3 = ""
            r7 = 0
            m(r7, r7, r6, r3, r4)
            r3 = r4[r1]
            r54 = r3
            java.lang.String r54 = (java.lang.String) r54
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            r4 = 16
            int r3 = r3 >> r4
            int r3 = -r3
            r4 = r3 ^ 3037(0xbdd, float:4.256E-42)
            r3 = r3 & 3037(0xbdd, float:4.256E-42)
            r6 = 1
            int r3 = r3 << r6
            int r4 = r4 + r3
            java.lang.Object[] r3 = new java.lang.Object[r6]
            java.lang.String r6 = "帘嗜䦮綔煣攓"
            l(r6, r4, r3)
            r1 = 0
            r3 = r3[r1]
            r55 = r3
            java.lang.String r55 = (java.lang.String) r55
            float r3 = android.view.ViewConfiguration.getScrollFriction()
            java.lang.String r4 = "帘싑"
            java.lang.String r6 = ""
            java.lang.String r7 = "帝첧筤ᓴ莋⹃嵐쯋皓"
            java.lang.String r8 = "币័춸荫祏⼏嫟"
            java.lang.String r9 = "币⯤滠뗦㿳䋶觼쳷Ꮷ囊"
            java.lang.String r10 = ""
            java.lang.String r12 = "布Ӈ乧㕈頀绷"
            java.lang.String r13 = ""
            java.lang.String r14 = ""
            java.lang.String r1 = ""
            java.lang.String r5 = ""
            r43 = r15
            java.lang.String r15 = ""
            r44 = r15
            java.lang.String r15 = ""
            r68 = r15
            java.lang.String r15 = "市ᎅ씵뚧桑?轵䄇㊫姐ୢﳬ꺔怢햹"
            r69 = r15
            java.lang.String r15 = "帅縤Ṟ㹧?ﻂ黺뼔弡"
            r70 = r15
            java.lang.String r15 = ""
            r71 = r15
            java.lang.String r15 = "帅꘢깒뙱뺐蚦軘難鼍"
            r72 = r15
            java.lang.String r15 = "帄㾪鵬笇?뚜ᐐ厷ㅊ輌"
            r73 = r15
            java.lang.String r15 = ""
            r74 = r15
            java.lang.String r15 = "帄洺㡌읷銋ꆬ泰㠁유鉑ꅡ沉㮡웣"
            r75 = r15
            java.lang.String r15 = "布㼳鰅綞?믢ᤛ坸㒖闖"
            r21 = 0
            int r3 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            int r3 = -r3
            r56 = 40152(0x9cd8, float:5.6265E-41)
            r56 = r3 | r56
            r76 = r15
            r15 = 1
            int r20 = r56 << 1
            r56 = 40152(0x9cd8, float:5.6265E-41)
            r3 = r3 ^ r56
            int r3 = r20 - r3
            r66 = r5
            java.lang.Object[] r5 = new java.lang.Object[r15]
            l(r4, r3, r5)
            r3 = 0
            r4 = r5[r3]
            r56 = r4
            java.lang.String r56 = (java.lang.String) r56
            int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            r5 = 16
            int r4 = r4 >> r5
            int r4 = -r4
            r5 = r4 ^ 127(0x7f, float:1.78E-43)
            r4 = r4 & 127(0x7f, float:1.78E-43)
            int r4 = r4 << r15
            int r5 = r5 + r4
            java.lang.Object[] r4 = new java.lang.Object[r15]
            r15 = 0
            m(r15, r15, r5, r6, r4)
            r3 = 0
            r4 = r4[r3]
            r57 = r4
            java.lang.String r57 = (java.lang.String) r57
            int r4 = android.view.ViewConfiguration.getScrollBarSize()
            r5 = 8
            int r4 = r4 >> r5
            int r5 = r4 * 70
            r6 = 2554148(0x26f924, float:3.579124E-39)
            int r5 = r5 - r6
            int r6 = ~r4
            r15 = -37562(0xffffffffffff6d46, float:NaN)
            r15 = r15 ^ r6
            r40 = -37562(0xffffffffffff6d46, float:NaN)
            r40 = r6 & r40
            r15 = r15 | r40
            r15 = r15 | r11
            int r15 = ~r15
            r40 = 37561(0x92b9, float:5.2634E-41)
            r40 = r4 ^ r40
            r58 = 37561(0x92b9, float:5.2634E-41)
            r58 = r4 & r58
            r40 = r40 | r58
            r58 = r40 ^ r11
            r40 = r40 & r11
            r3 = r58 | r40
            int r3 = ~r3
            r40 = r15 ^ r3
            r3 = r3 & r15
            r3 = r40 | r3
            r15 = 69
            int r3 = r3 * 69
            int r3 = r3 + r5
            r5 = 37561(0x92b9, float:5.2634E-41)
            r5 = r5 | r6
            int r5 = ~r5
            r15 = r6 ^ r11
            r6 = r6 & r11
            r6 = r6 | r15
            int r6 = ~r6
            r15 = r5 ^ r6
            r5 = r5 & r6
            r5 = r5 | r15
            r6 = 37561(0x92b9, float:5.2634E-41)
            r6 = r6 | r11
            int r6 = ~r6
            r15 = r5 ^ r6
            r5 = r5 & r6
            r5 = r5 | r15
            int r5 = r5 * -69
            int r5 = r5 + r3
            r3 = -37562(0xffffffffffff6d46, float:NaN)
            r3 = r3 ^ r4
            r6 = -37562(0xffffffffffff6d46, float:NaN)
            r4 = r4 & r6
            r3 = r3 | r4
            int r3 = ~r3
            r4 = 69
            int r3 = r3 * 69
            int r3 = -r3
            int r3 = -r3
            r4 = r5 | r3
            r6 = 1
            int r4 = r4 << r6
            r3 = r3 ^ r5
            int r4 = r4 - r3
            java.lang.Object[] r3 = new java.lang.Object[r6]
            l(r7, r4, r3)
            r4 = 0
            r3 = r3[r4]
            r58 = r3
            java.lang.String r58 = (java.lang.String) r58
            int r3 = android.view.ViewConfiguration.getEdgeSlop()
            r5 = 16
            int r3 = r3 >> r5
            int r3 = -r3
            r5 = r3 ^ 18899(0x49d3, float:2.6483E-41)
            r3 = r3 & 18899(0x49d3, float:2.6483E-41)
            r6 = 1
            int r3 = r3 << r6
            int r5 = r5 + r3
            java.lang.Object[] r3 = new java.lang.Object[r6]
            l(r8, r5, r3)
            r4 = 0
            r3 = r3[r4]
            r59 = r3
            java.lang.String r59 = (java.lang.String) r59
            int r3 = android.text.TextUtils.indexOf(r2, r2, r4, r4)
            int r3 = -r3
            int r3 = -r3
            int r3 = ~r3
            r5 = 47868(0xbafc, float:6.7077E-41)
            int r5 = r5 - r3
            java.lang.Object[] r3 = new java.lang.Object[r6]
            l(r9, r5, r3)
            r3 = r3[r4]
            r60 = r3
            java.lang.String r60 = (java.lang.String) r60
            int r3 = android.view.KeyEvent.getMaxKeyCode()
            r5 = 16
            int r3 = r3 >> r5
            int r3 = -r3
            r5 = r3 ^ 127(0x7f, float:1.78E-43)
            r3 = r3 & 127(0x7f, float:1.78E-43)
            int r3 = r3 << r6
            int r5 = r5 + r3
            java.lang.Object[] r3 = new java.lang.Object[r6]
            r7 = 0
            m(r7, r7, r5, r10, r3)
            r4 = 0
            r3 = r3[r4]
            r61 = r3
            java.lang.String r61 = (java.lang.String) r61
            long r7 = android.os.SystemClock.uptimeMillis()
            int r3 = (r7 > r30 ? 1 : (r7 == r30 ? 0 : -1))
            int r3 = -r3
            int r3 = -r3
            r5 = r3 | 23250(0x5ad2, float:3.258E-41)
            int r5 = r5 << r6
            r3 = r3 ^ 23250(0x5ad2, float:3.258E-41)
            int r5 = r5 - r3
            java.lang.Object[] r3 = new java.lang.Object[r6]
            l(r12, r5, r3)
            r4 = 0
            r3 = r3[r4]
            r62 = r3
            java.lang.String r62 = (java.lang.String) r62
            float r3 = android.media.AudioTrack.getMinVolume()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r3 = 127 - r3
            java.lang.Object[] r5 = new java.lang.Object[r6]
            r6 = 0
            m(r6, r6, r3, r13, r5)
            r3 = r5[r4]
            r63 = r3
            java.lang.String r63 = (java.lang.String) r63
            int r3 = android.view.ViewConfiguration.getLongPressTimeout()
            r5 = 16
            int r3 = r3 >> r5
            int r3 = -r3
            int r3 = -r3
            r5 = r3 & 127(0x7f, float:1.78E-43)
            r3 = r3 | 127(0x7f, float:1.78E-43)
            int r5 = r5 + r3
            r3 = 1
            java.lang.Object[] r6 = new java.lang.Object[r3]
            r7 = 0
            m(r7, r7, r5, r14, r6)
            r4 = 0
            r5 = r6[r4]
            r64 = r5
            java.lang.String r64 = (java.lang.String) r64
            int r5 = android.view.KeyEvent.normalizeMetaState(r4)
            int r5 = r5 + 127
            java.lang.Object[] r6 = new java.lang.Object[r3]
            m(r7, r7, r5, r1, r6)
            r1 = r6[r4]
            r65 = r1
            java.lang.String r65 = (java.lang.String) r65
            int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            r5 = 24
            int r1 = r1 >> r5
            int r1 = -r1
            r5 = r1 & 127(0x7f, float:1.78E-43)
            r1 = r1 | 127(0x7f, float:1.78E-43)
            int r5 = r5 + r1
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r6 = r66
            m(r7, r7, r5, r6, r1)
            r1 = r1[r4]
            r66 = r1
            java.lang.String r66 = (java.lang.String) r66
            int r1 = android.text.TextUtils.getCapsMode(r2, r4, r4)
            int r1 = -r1
            int r1 = -r1
            r5 = r1 | 127(0x7f, float:1.78E-43)
            int r5 = r5 << r3
            r1 = r1 ^ 127(0x7f, float:1.78E-43)
            int r5 = r5 - r1
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r7 = r44
            r6 = 0
            m(r6, r6, r5, r7, r1)
            r1 = r1[r4]
            r67 = r1
            java.lang.String r67 = (java.lang.String) r67
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            r5 = 16
            int r1 = r1 >> r5
            r5 = r1 ^ 127(0x7f, float:1.78E-43)
            r1 = r1 & 127(0x7f, float:1.78E-43)
            int r1 = r1 << r3
            int r5 = r5 + r1
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r7 = r68
            m(r6, r6, r5, r7, r1)
            r1 = r1[r4]
            r68 = r1
            java.lang.String r68 = (java.lang.String) r68
            int r1 = android.text.TextUtils.getTrimmedLength(r2)
            r5 = r1 ^ 19861(0x4d95, float:2.7831E-41)
            r1 = r1 & 19861(0x4d95, float:2.7831E-41)
            int r1 = r1 << r3
            int r5 = r5 + r1
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r6 = r69
            l(r6, r5, r1)
            r4 = 0
            r1 = r1[r4]
            r69 = r1
            java.lang.String r69 = (java.lang.String) r69
            r1 = 48
            int r5 = android.text.TextUtils.indexOf(r2, r1, r4, r4)
            int r5 = r5 + 8232
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r6 = r70
            l(r6, r5, r1)
            r1 = r1[r4]
            r70 = r1
            java.lang.String r70 = (java.lang.String) r70
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
            r5 = 16
            int r1 = r1 >> r5
            int r1 = -r1
            int r1 = ~r1
            int r1 = 126 - r1
            java.lang.Object[] r6 = new java.lang.Object[r3]
            r7 = r71
            r3 = 0
            m(r3, r3, r1, r7, r6)
            r1 = r6[r4]
            r71 = r1
            java.lang.String r71 = (java.lang.String) r71
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            int r1 = r1 >> r5
            int r1 = -r1
            int r1 = -r1
            r4 = 63521(0xf821, float:8.9012E-41)
            r4 = r4 ^ r1
            r5 = 63521(0xf821, float:8.9012E-41)
            r1 = r1 & r5
            r5 = 1
            int r1 = r1 << r5
            int r4 = r4 + r1
            java.lang.Object[] r1 = new java.lang.Object[r5]
            r6 = r72
            l(r6, r4, r1)
            r3 = 0
            r1 = r1[r3]
            r72 = r1
            java.lang.String r72 = (java.lang.String) r72
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r30)
            int r1 = -r1
            r4 = r1 ^ 25013(0x61b5, float:3.505E-41)
            r1 = r1 & 25013(0x61b5, float:3.505E-41)
            int r1 = r1 << r5
            int r4 = r4 + r1
            java.lang.Object[] r1 = new java.lang.Object[r5]
            r6 = r73
            l(r6, r4, r1)
            r3 = 0
            r1 = r1[r3]
            r73 = r1
            java.lang.String r73 = (java.lang.String) r73
            long r6 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r1 = (r6 > r30 ? 1 : (r6 == r30 ? 0 : -1))
            int r1 = -r1
            int r1 = ~r1
            int r1 = 127 - r1
            java.lang.Object[] r4 = new java.lang.Object[r5]
            r6 = r74
            r5 = 0
            m(r5, r5, r1, r6, r4)
            r1 = r4[r3]
            r74 = r1
            java.lang.String r74 = (java.lang.String) r74
            long r4 = android.os.SystemClock.elapsedRealtimeNanos()
            int r1 = (r4 > r30 ? 1 : (r4 == r30 ? 0 : -1))
            int r4 = com.facetec.sdk.gd.a.AnonymousClass5.b()
            int r5 = r1 * 677
            r6 = 8837100(0x86d7ec, float:1.2383415E-38)
            int r5 = r5 - r6
            r6 = r1 ^ r4
            r7 = r1 & r4
            r6 = r6 | r7
            r7 = r6 ^ -13093(0xffffffffffffccdb, float:NaN)
            r6 = r6 & -13093(0xffffffffffffccdb, float:NaN)
            r6 = r6 | r7
            int r6 = r6 * -676
            int r6 = -r6
            int r6 = -r6
            r7 = r5 ^ r6
            r5 = r5 & r6
            r6 = 1
            int r5 = r5 << r6
            int r7 = r7 + r5
            r5 = -13093(0xffffffffffffccdb, float:NaN)
            r5 = r5 ^ r1
            r6 = -13093(0xffffffffffffccdb, float:NaN)
            r6 = r6 & r1
            r5 = r5 | r6
            int r5 = ~r5
            int r6 = ~r4
            r8 = r6 ^ r1
            r9 = r6 & r1
            r8 = r8 | r9
            int r8 = ~r8
            r9 = r5 ^ r8
            r5 = r5 & r8
            r5 = r5 | r9
            int r5 = r5 * 676
            int r5 = ~r5
            int r7 = r7 - r5
            r5 = 1
            int r7 = r7 - r5
            int r5 = ~r1
            r5 = r5 | -13093(0xffffffffffffccdb, float:NaN)
            int r5 = ~r5
            r8 = -13093(0xffffffffffffccdb, float:NaN)
            r6 = r6 | r8
            int r6 = ~r6
            r8 = r5 ^ r6
            r5 = r5 & r6
            r5 = r5 | r8
            r6 = r1 ^ 13092(0x3324, float:1.8346E-41)
            r1 = r1 & 13092(0x3324, float:1.8346E-41)
            r1 = r1 | r6
            r6 = r1 ^ r4
            r1 = r1 & r4
            r1 = r1 | r6
            int r1 = ~r1
            r4 = r5 ^ r1
            r1 = r1 & r5
            r1 = r1 | r4
            int r1 = r1 * 676
            int r1 = ~r1
            int r7 = r7 - r1
            r1 = 1
            int r7 = r7 - r1
            java.lang.Object[] r4 = new java.lang.Object[r1]
            r1 = r75
            l(r1, r7, r4)
            r1 = 0
            r3 = r4[r1]
            r75 = r3
            java.lang.String r75 = (java.lang.String) r75
            java.lang.String[] r3 = new java.lang.String[]{r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75}
            int r4 = android.view.View.resolveSize(r1, r1)
            int r4 = -r4
            r5 = r4 ^ 24877(0x612d, float:3.486E-41)
            r4 = r4 & 24877(0x612d, float:3.486E-41)
            r6 = 1
            int r4 = r4 << r6
            int r5 = r5 + r4
            java.lang.Object[] r4 = new java.lang.Object[r6]
            r7 = r76
            l(r7, r5, r4)
            r4 = r4[r1]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x0051 }
            r5[r1] = r4     // Catch:{ all -> 0x0051 }
            r4 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0051 }
            if (r6 != 0) goto L_0x116e
            int r4 = android.graphics.Color.blue(r1)     // Catch:{ all -> 0x0051 }
            r6 = 24
            int r48 = r4 + 24
            int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0051 }
            r6 = 16
            int r4 = r4 >> r6
            r6 = 52382(0xcc9e, float:7.3403E-41)
            int r6 = r6 - r4
            char r4 = (char) r6     // Catch:{ all -> 0x0051 }
            int r6 = android.view.KeyEvent.keyCodeFromString(r2)     // Catch:{ all -> 0x0051 }
            int r6 = r6 + 1923
            byte[] r7 = $$a     // Catch:{ all -> 0x0051 }
            int r7 = r7.length     // Catch:{ all -> 0x0051 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x0051 }
            r8 = 5
            int r9 = r7 + -5
            byte r8 = (byte) r9     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r15 = r8 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r7, r8, r10, r12)     // Catch:{ all -> 0x0051 }
            r1 = 0
            r7 = r12[r1]     // Catch:{ all -> 0x0051 }
            r53 = r7
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ all -> 0x0051 }
            r7[r1] = r43     // Catch:{ all -> 0x0051 }
            r51 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r52 = 0
            r49 = r4
            r50 = r6
            r54 = r7
            java.lang.Object r6 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x116e:
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r5 = r6.invoke(r4, r5)     // Catch:{ all -> 0x0051 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0051 }
            if (r5 == 0) goto L_0x1783
            int r4 = j
            r6 = r4 ^ 119(0x77, float:1.67E-43)
            r4 = r4 & 119(0x77, float:1.67E-43)
            r7 = 1
            int r4 = r4 << r7
            int r6 = r6 + r4
            int r6 = r6 % 128
            f11182i = r6
            r1 = 0
            int r4 = android.graphics.Color.rgb(r1, r1, r1)
            int r4 = -r4
            r6 = -16777089(0xffffffffff00007f, float:-1.7014376E38)
            r8 = r4 ^ r6
            r4 = r4 & r6
            int r4 = r4 << r7
            int r8 = r8 + r4
            java.lang.Object[] r4 = new java.lang.Object[r7]
            java.lang.String r6 = ""
            r7 = 0
            m(r7, r7, r8, r6, r4)
            r4 = r4[r1]
            java.lang.String r4 = (java.lang.String) r4
            r6 = 48
            int r7 = android.text.TextUtils.indexOf(r2, r6)
            int r6 = -r7
            int r7 = com.facetec.sdk.C0491n.AnonymousClass5.a()
            int r8 = r6 * 1773
            r9 = -27158880(0xfffffffffe6196a0, float:-7.4964597E37)
            r10 = r8 ^ r9
            r8 = r8 & r9
            r9 = 1
            int r8 = r8 << r9
            int r10 = r10 + r8
            int r8 = ~r6
            r9 = r8 ^ -30689(0xffffffffffff881f, float:NaN)
            r12 = -30689(0xffffffffffff881f, float:NaN)
            r8 = r8 & r12
            r8 = r8 | r9
            int r8 = ~r8
            r9 = r12 ^ r7
            r12 = r12 & r7
            r9 = r9 | r12
            int r9 = ~r9
            r8 = r8 | r9
            int r7 = ~r7
            r9 = r7 | r6
            r12 = r9 ^ 30688(0x77e0, float:4.3003E-41)
            r13 = r9 & 30688(0x77e0, float:4.3003E-41)
            r12 = r12 | r13
            int r12 = ~r12
            r8 = r8 | r12
            int r8 = r8 * 886
            int r8 = r8 + r10
            r10 = r7 ^ 30688(0x77e0, float:4.3003E-41)
            r7 = r7 & 30688(0x77e0, float:4.3003E-41)
            r7 = r7 | r10
            int r7 = ~r7
            r10 = r6 ^ r7
            r6 = r6 & r7
            r6 = r6 | r10
            int r6 = r6 * -1772
            int r6 = ~r6
            int r8 = r8 - r6
            r6 = 1
            int r8 = r8 - r6
            int r7 = ~r9
            int r7 = r7 * 886
            int r7 = -r7
            int r7 = -r7
            r9 = r8 ^ r7
            r7 = r7 & r8
            int r7 = r7 << r6
            int r9 = r9 + r7
            java.lang.Object[] r7 = new java.lang.Object[r6]
            java.lang.String r6 = "帖⧿뇟㦶膓ॽ酄᤾"
            l(r6, r9, r7)
            r1 = 0
            r6 = r7[r1]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String[] r4 = new java.lang.String[]{r4, r6}
            r6 = 2
            r13 = 0
        L_0x11fd:
            if (r13 >= r6) goto L_0x1213
            r6 = r4[r13]
            boolean r6 = r5.contains(r6)
            if (r6 == 0) goto L_0x1209
            r13 = 1
            goto L_0x1214
        L_0x1209:
            int r13 = r13 + 82
            r6 = r13 & -81
            r7 = r13 | -81
            int r13 = r6 + r7
            r6 = 2
            goto L_0x11fd
        L_0x1213:
            r13 = 0
        L_0x1214:
            if (r13 == 0) goto L_0x1783
            r1 = 0
            int r4 = android.text.TextUtils.getOffsetBefore(r2, r1)
            int r4 = -r4
            r5 = r4 ^ 127(0x7f, float:1.78E-43)
            r4 = r4 & 127(0x7f, float:1.78E-43)
            r6 = 1
            int r4 = r4 << r6
            int r5 = r5 + r4
            java.lang.Object[] r4 = new java.lang.Object[r6]
            java.lang.String r7 = ""
            r8 = 0
            m(r8, r8, r5, r7, r4)
            r4 = r4[r1]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x0051 }
            r5[r1] = r4     // Catch:{ all -> 0x0051 }
            r4 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0051 }
            if (r6 != 0) goto L_0x127e
            int r4 = android.view.View.resolveSize(r1, r1)     // Catch:{ all -> 0x0051 }
            r6 = 24
            int r48 = 24 - r4
            int r4 = android.graphics.drawable.Drawable.resolveOpacity(r1, r1)     // Catch:{ all -> 0x0051 }
            r6 = 52382(0xcc9e, float:7.3403E-41)
            int r4 = r4 + r6
            char r4 = (char) r4     // Catch:{ all -> 0x0051 }
            int r6 = android.graphics.Color.green(r1)     // Catch:{ all -> 0x0051 }
            int r6 = r6 + 1923
            byte[] r7 = $$a     // Catch:{ all -> 0x0051 }
            int r7 = r7.length     // Catch:{ all -> 0x0051 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x0051 }
            r8 = 5
            int r9 = r7 + -5
            byte r8 = (byte) r9     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r15 = r8 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r7, r8, r10, r12)     // Catch:{ all -> 0x0051 }
            r1 = 0
            r7 = r12[r1]     // Catch:{ all -> 0x0051 }
            r53 = r7
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ all -> 0x0051 }
            r7[r1] = r43     // Catch:{ all -> 0x0051 }
            r51 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r52 = 0
            r49 = r4
            r50 = r6
            r54 = r7
            java.lang.Object r6 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x127e:
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r5 = r6.invoke(r4, r5)     // Catch:{ all -> 0x0051 }
            r1 = 0
            int r6 = android.view.View.MeasureSpec.getSize(r1)
            r7 = r6 ^ 127(0x7f, float:1.78E-43)
            r6 = r6 & 127(0x7f, float:1.78E-43)
            r8 = 1
            int r6 = r6 << r8
            int r7 = r7 + r6
            java.lang.Object[] r6 = new java.lang.Object[r8]
            java.lang.String r9 = ""
            m(r4, r4, r7, r9, r6)
            r4 = r6[r1]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object[] r6 = new java.lang.Object[r8]     // Catch:{ all -> 0x0051 }
            r6[r1] = r4     // Catch:{ all -> 0x0051 }
            r4 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0051 }
            if (r7 != 0) goto L_0x12ed
            int r4 = android.graphics.Color.argb(r1, r1, r1, r1)     // Catch:{ all -> 0x0051 }
            r7 = 24
            int r48 = 24 - r4
            int r4 = android.view.MotionEvent.axisFromString(r2)     // Catch:{ all -> 0x0051 }
            r7 = 52381(0xcc9d, float:7.3401E-41)
            int r7 = r7 - r4
            char r4 = (char) r7     // Catch:{ all -> 0x0051 }
            r7 = 48
            int r8 = android.text.TextUtils.indexOf(r2, r7, r1)     // Catch:{ all -> 0x0051 }
            int r7 = 1922 - r8
            byte[] r8 = $$a     // Catch:{ all -> 0x0051 }
            int r8 = r8.length     // Catch:{ all -> 0x0051 }
            byte r8 = (byte) r8     // Catch:{ all -> 0x0051 }
            r9 = 5
            int r10 = r8 + -5
            byte r9 = (byte) r10     // Catch:{ all -> 0x0051 }
            r10 = 1
            int r15 = r9 + 1
            byte r12 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0051 }
            k(r8, r9, r12, r13)     // Catch:{ all -> 0x0051 }
            r1 = 0
            r8 = r13[r1]     // Catch:{ all -> 0x0051 }
            r53 = r8
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ all -> 0x0051 }
            r8[r1] = r43     // Catch:{ all -> 0x0051 }
            r51 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r52 = 0
            r49 = r4
            r50 = r7
            r54 = r8
            java.lang.Object r7 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x12ed:
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r6 = r7.invoke(r4, r6)     // Catch:{ all -> 0x0051 }
            if (r5 == 0) goto L_0x151c
            int r4 = j
            r7 = r4 ^ 27
            r4 = r4 & 27
            r8 = 1
            int r4 = r4 << r8
            int r7 = r7 + r4
            int r4 = r7 % 128
            f11182i = r4
            r4 = 2
            int r7 = r7 % r4
            if (r7 == 0) goto L_0x1419
            java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ all -> 0x0051 }
            r4 = 4
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0051 }
            r7[r8] = r9     // Catch:{ all -> 0x0051 }
            r1 = 0
            r7[r1] = r5     // Catch:{ all -> 0x0051 }
            r4 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0051 }
            if (r5 != 0) goto L_0x1365
            int r4 = android.text.TextUtils.indexOf(r2, r2)     // Catch:{ all -> 0x0051 }
            r5 = 24
            int r48 = 24 - r4
            r4 = 48
            int r5 = android.text.TextUtils.indexOf(r2, r4)     // Catch:{ all -> 0x0051 }
            int r4 = -1 - r5
            char r4 = (char) r4     // Catch:{ all -> 0x0051 }
            r1 = 0
            int r5 = android.text.TextUtils.getCapsMode(r2, r1, r1)     // Catch:{ all -> 0x0051 }
            int r5 = r5 + 689
            byte[] r8 = $$a     // Catch:{ all -> 0x0051 }
            int r8 = r8.length     // Catch:{ all -> 0x0051 }
            byte r8 = (byte) r8     // Catch:{ all -> 0x0051 }
            r9 = 5
            int r10 = r8 + -5
            byte r9 = (byte) r10     // Catch:{ all -> 0x0051 }
            r10 = 1
            int r15 = r9 + 1
            byte r12 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0051 }
            k(r8, r9, r12, r13)     // Catch:{ all -> 0x0051 }
            r1 = 0
            r8 = r13[r1]     // Catch:{ all -> 0x0051 }
            r53 = r8
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            r8 = 2
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x0051 }
            r9[r1] = r43     // Catch:{ all -> 0x0051 }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0051 }
            r10 = 1
            r9[r10] = r8     // Catch:{ all -> 0x0051 }
            r51 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r52 = 0
            r49 = r4
            r50 = r5
            r54 = r9
            java.lang.Object r5 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x1365:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r5 = r5.invoke(r4, r7)     // Catch:{ all -> 0x0051 }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x0051 }
            long r4 = r5.longValue()     // Catch:{ all -> 0x0051 }
            r7 = 427762940(0x197f24fc, float:1.319066E-23)
            long r7 = (long) r7
            r9 = -813(0xfffffffffffffcd3, float:NaN)
            long r9 = (long) r9
            long r9 = r9 * r7
            r12 = 408(0x198, float:5.72E-43)
            long r12 = (long) r12
            long r12 = r12 * r4
            long r12 = r12 + r9
            r9 = -814(0xfffffffffffffcd2, float:NaN)
            long r9 = (long) r9
            long r14 = r4 ^ r41
            long r48 = r14 | r7
            long r48 = r48 ^ r41
            r40 = r2
            long r1 = (long) r11
            long r50 = r7 | r1
            long r50 = r50 ^ r41
            long r48 = r48 | r50
            long r9 = r9 * r48
            long r9 = r9 + r12
            r12 = 407(0x197, float:5.7E-43)
            long r12 = (long) r12
            long r48 = r1 ^ r41
            long r14 = r14 | r48
            long r14 = r14 ^ r41
            long r7 = r7 ^ r41
            long r48 = r7 | r4
            long r48 = r48 ^ r41
            long r14 = r14 | r48
            long r14 = r14 | r50
            long r14 = r14 * r12
            long r14 = r14 + r9
            long r7 = r7 | r1
            long r7 = r7 ^ r41
            long r7 = r48 | r7
            long r1 = r1 | r4
            long r1 = r1 ^ r41
            long r1 = r1 | r7
            long r12 = r12 * r1
            long r12 = r12 + r14
            r1 = 1209884607(0x481d5fbf, float:161150.98)
            long r1 = (long) r1
            long r12 = r12 + r1
            r1 = 69
            long r4 = r12 >> r1
            int r1 = (int) r4
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r4 = r2.freeMemory()
            int r2 = (int) r4
            r4 = -1214367493(0xffffffffb79e38fb, float:-1.8861601E-5)
            r4 = r4 | r2
            int r4 = ~r4
            r5 = 138446340(0x8408604, float:5.7935433E-34)
            r4 = r4 | r5
            int r4 = r4 * 576
            r5 = -1771464918(0xffffffff9669972a, float:-1.8869289E-25)
            int r4 = r4 + r5
            int r2 = ~r2
            r5 = -1075921153(0xffffffffbfdebeff, float:-1.7402037)
            r2 = r2 | r5
            int r2 = ~r2
            r5 = 84412578(0x50808a2, float:6.396275E-36)
            r2 = r2 | r5
            r5 = 576(0x240, float:8.07E-43)
            r7 = -1859286784(0xffffffff912d8900, float:-1.368951E-28)
            int r2 = android.support.v4.media.session.h.k(r2, r5, r4, r7)
            r1 = r1 & r2
            int r2 = (int) r12
            r4 = 585180207(0x22e1242f, float:6.1024683E-18)
            r5 = r4 | r11
            int r5 = ~r5
            int r5 = r5 * 216
            r7 = -839187987(0xffffffffcdfb01ed, float:-5.26400928E8)
            int r5 = r5 + r7
            r7 = 2062253567(0x7aeb7dff, float:6.1137263E35)
            r7 = r7 | r38
            int r7 = r7 * -216
            int r7 = r7 + r5
            r4 = r38 | r4
            int r4 = ~r4
            r5 = -2022406618(0xffffffff87748626, float:-1.8395942E-34)
            r4 = r4 | r5
            int r4 = r4 * 216
            int r4 = r4 + r7
            r2 = r2 & r4
            r4 = r1 ^ r2
            r1 = r1 & r2
            r1 = r1 | r4
            r2 = 477111747(0x1c7025c3, float:7.9458145E-22)
            if (r1 == r2) goto L_0x162e
            goto L_0x151e
        L_0x1419:
            r40 = r2
            r1 = 2
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x0051 }
            r1 = 42
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0051 }
            r1 = 1
            r2[r1] = r4     // Catch:{ all -> 0x0051 }
            r1 = 0
            r2[r1] = r5     // Catch:{ all -> 0x0051 }
            r4 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0051 }
            if (r5 != 0) goto L_0x147d
            int r4 = android.view.View.resolveSize(r1, r1)     // Catch:{ all -> 0x0051 }
            r5 = 24
            int r48 = 24 - r4
            r4 = 0
            float r5 = android.util.TypedValue.complexToFraction(r1, r4, r4)     // Catch:{ all -> 0x0051 }
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            char r4 = (char) r5     // Catch:{ all -> 0x0051 }
            int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0051 }
            r7 = 16
            int r5 = r5 >> r7
            int r5 = r5 + 689
            byte[] r7 = $$a     // Catch:{ all -> 0x0051 }
            int r7 = r7.length     // Catch:{ all -> 0x0051 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x0051 }
            r8 = 5
            int r9 = r7 + -5
            byte r8 = (byte) r9     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r15 = r8 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r7, r8, r10, r12)     // Catch:{ all -> 0x0051 }
            r1 = 0
            r7 = r12[r1]     // Catch:{ all -> 0x0051 }
            r53 = r7
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            r7 = 2
            java.lang.Class[] r8 = new java.lang.Class[r7]     // Catch:{ all -> 0x0051 }
            r8[r1] = r43     // Catch:{ all -> 0x0051 }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0051 }
            r9 = 1
            r8[r9] = r7     // Catch:{ all -> 0x0051 }
            r51 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r52 = 0
            r49 = r4
            r50 = r5
            r54 = r8
            java.lang.Object r5 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x147d:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r2 = r5.invoke(r4, r2)     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0051 }
            long r4 = r2.longValue()     // Catch:{ all -> 0x0051 }
            r2 = 118520969(0x7107c89, float:1.0869954E-34)
            long r7 = (long) r2
            r2 = 477(0x1dd, float:6.68E-43)
            long r9 = (long) r2
            long r9 = r9 * r7
            r2 = -475(0xfffffffffffffe25, float:NaN)
            long r12 = (long) r2
            long r12 = r12 * r4
            long r12 = r12 + r9
            r2 = -476(0xfffffffffffffe24, float:NaN)
            long r9 = (long) r2
            long r14 = r7 ^ r41
            long r14 = r14 | r4
            long r14 = r14 ^ r41
            long r4 = r4 ^ r41
            long r48 = r4 | r7
            long r1 = (long) r11
            long r48 = r48 | r1
            long r48 = r48 ^ r41
            long r14 = r14 | r48
            long r9 = r9 * r14
            long r9 = r9 + r12
            r12 = 952(0x3b8, float:1.334E-42)
            long r12 = (long) r12
            long r12 = r12 * r48
            long r12 = r12 + r9
            r9 = 476(0x1dc, float:6.67E-43)
            long r9 = (long) r9
            long r1 = r1 ^ r41
            long r1 = r1 | r4
            long r1 = r1 | r7
            long r1 = r1 ^ r41
            long r9 = r9 * r1
            long r9 = r9 + r12
            r1 = 1519126578(0x5a8c0832, float:1.97077538E16)
            long r1 = (long) r1
            long r9 = r9 + r1
            r1 = 32
            long r4 = r9 >> r1
            int r1 = (int) r4
            r2 = -1666802438(0xffffffff9ca69cfa, float:-1.1025536E-21)
            r4 = r2 | r11
            int r4 = ~r4
            r5 = 1190938447(0x46fc474f, float:32291.654)
            r4 = r4 | r5
            int r4 = r4 * -465
            r7 = 815897030(0x30a199c6, float:1.1757997E-9)
            int r4 = r4 + r7
            r5 = r5 | r11
            int r5 = ~r5
            r2 = r2 | r5
            int r2 = r2 * 930
            int r2 = r2 + r4
            r4 = -553721857(0xffffffffdefedfff, float:-9.1828391E18)
            r4 = r4 | r11
            int r4 = r4 * 465
            int r4 = r4 + r2
            r1 = r1 & r4
            int r2 = (int) r9
            long r4 = android.os.SystemClock.elapsedRealtime()
            int r5 = (int) r4
            r4 = 905774419(0x35fd0553, float:1.8851518E-6)
            r7 = r4 | r5
            int r7 = ~r7
            r8 = 363659346(0x15ad0052, float:6.987465E-26)
            r7 = r7 | r8
            int r7 = r7 * -502
            r8 = -368524745(0xffffffffea08c237, float:-4.1332766E25)
            int r7 = r7 + r8
            int r8 = ~r5
            r9 = -167792645(0xfffffffff5ffaffb, float:-6.4824463E32)
            r8 = r8 | r9
            int r8 = ~r8
            int r8 = r8 * -502
            int r8 = r8 + r7
            r7 = 531451990(0x1fad5056, float:7.3401255E-20)
            r5 = r5 | r7
            int r5 = ~r5
            r4 = r4 | r5
            int r4 = r4 * 502
            int r4 = r4 + r8
            r2 = r2 & r4
            r4 = r1 ^ r2
            r1 = r1 & r2
            r1 = r1 | r4
            r2 = 477111747(0x1c7025c3, float:7.9458145E-22)
            if (r1 == r2) goto L_0x162e
            goto L_0x151e
        L_0x151c:
            r40 = r2
        L_0x151e:
            if (r6 == 0) goto L_0x1523
            r1 = 33
            goto L_0x1525
        L_0x1523:
            r1 = 81
        L_0x1525:
            r2 = 33
            if (r1 == r2) goto L_0x152b
            goto L_0x1785
        L_0x152b:
            r1 = 2
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x0051 }
            r1 = 42
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0051 }
            r1 = 1
            r2[r1] = r4     // Catch:{ all -> 0x0051 }
            r1 = 0
            r2[r1] = r6     // Catch:{ all -> 0x0051 }
            r4 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0051 }
            if (r4 != 0) goto L_0x158b
            int r4 = android.widget.ExpandableListView.getPackedPositionChild(r30)     // Catch:{ all -> 0x0051 }
            int r48 = 23 - r4
            r4 = 0
            float r5 = android.graphics.PointF.length(r4, r4)     // Catch:{ all -> 0x0051 }
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            char r4 = (char) r5     // Catch:{ all -> 0x0051 }
            int r5 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0051 }
            r6 = 16
            int r5 = r5 >> r6
            int r5 = r5 + 689
            byte[] r6 = $$a     // Catch:{ all -> 0x0051 }
            int r6 = r6.length     // Catch:{ all -> 0x0051 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x0051 }
            r7 = 5
            int r8 = r6 + -5
            byte r7 = (byte) r8     // Catch:{ all -> 0x0051 }
            r8 = 1
            int r15 = r7 + 1
            byte r9 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x0051 }
            k(r6, r7, r9, r10)     // Catch:{ all -> 0x0051 }
            r1 = 0
            r6 = r10[r1]     // Catch:{ all -> 0x0051 }
            r53 = r6
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            r6 = 2
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch:{ all -> 0x0051 }
            r7[r1] = r43     // Catch:{ all -> 0x0051 }
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0051 }
            r8 = 1
            r7[r8] = r6     // Catch:{ all -> 0x0051 }
            r51 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r52 = 0
            r49 = r4
            r50 = r5
            r54 = r7
            java.lang.Object r4 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x158b:
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0051 }
            r5 = 0
            java.lang.Object r2 = r4.invoke(r5, r2)     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0051 }
            long r4 = r2.longValue()     // Catch:{ all -> 0x0051 }
            r2 = 1058384442(0x3f15aa3a, float:0.5846287)
            long r6 = (long) r2
            int r2 = android.os.Process.myPid()
            r8 = -381(0xfffffffffffffe83, float:NaN)
            long r8 = (long) r8
            long r8 = r8 * r6
            r10 = 192(0xc0, float:2.69E-43)
            long r12 = (long) r10
            long r12 = r12 * r4
            long r12 = r12 + r8
            r8 = -191(0xffffffffffffff41, float:NaN)
            long r8 = (long) r8
            long r14 = r6 ^ r41
            long r8 = r8 * r14
            long r8 = r8 + r12
            r10 = 191(0xbf, float:2.68E-43)
            long r12 = (long) r10
            long r1 = (long) r2
            long r48 = r4 | r1
            long r48 = r48 ^ r41
            long r6 = r6 | r48
            long r6 = r6 * r12
            long r6 = r6 + r8
            long r8 = r14 | r4
            long r8 = r8 ^ r41
            long r1 = r1 ^ r41
            long r1 = r1 | r4
            long r1 = r1 ^ r41
            long r1 = r1 | r8
            long r12 = r12 * r1
            long r12 = r12 + r6
            r1 = 579263105(0x2286da81, float:3.6552123E-18)
            long r1 = (long) r1
            long r12 = r12 + r1
            r1 = 32
            long r4 = r12 >> r1
            int r1 = (int) r4
            int r2 = android.os.Process.myTid()
            r4 = -1588046847(0xffffffffa1585401, float:-7.3294825E-19)
            r5 = r4 | r2
            int r5 = ~r5
            r6 = -1269694039(0xffffffffb45201a9, float:-1.9558378E-7)
            r5 = r5 | r6
            int r5 = r5 * 56
            r7 = 1143625130(0x442a55aa, float:681.3385)
            int r5 = r5 + r7
            int r2 = ~r2
            r2 = r2 | r6
            int r2 = ~r2
            r2 = r2 | r4
            int r2 = r2 * 56
            int r2 = r2 + r5
            r1 = r1 & r2
            int r2 = (int) r12
            r4 = -1158778898(0xffffffffbaee6fee, float:-0.0018191317)
            r4 = r4 | r11
            int r4 = ~r4
            int r4 = r4 * 623
            r5 = 811080370(0x30581ab2, float:7.861828E-10)
            int r4 = r4 + r5
            r5 = 4194308(0x400004, float:5.877477E-39)
            r5 = r38 | r5
            int r5 = r5 * -623
            int r5 = r5 + r4
            r4 = -2006162738(0xffffffff886c62ce, float:-7.113481E-34)
            r4 = r4 | r11
            int r4 = ~r4
            r6 = 1158778897(0x45119011, float:2329.0042)
            r4 = r4 | r6
            r6 = 851578148(0x32c20d24, float:2.2590548E-8)
            r6 = r6 | r11
            int r6 = ~r6
            r4 = r4 | r6
            int r4 = r4 * 623
            int r4 = r4 + r5
            r2 = r2 & r4
            r4 = r1 ^ r2
            r1 = r1 & r2
            r1 = r1 | r4
            r2 = 477111747(0x1c7025c3, float:7.9458145E-22)
            if (r1 != r2) goto L_0x1628
            r6 = 65
            r1 = 42
            goto L_0x162c
        L_0x1628:
            r1 = 42
            r6 = 42
        L_0x162c:
            if (r6 == r1) goto L_0x1785
        L_0x162e:
            r1 = 0
            r13 = 0
        L_0x1630:
            r2 = 28
            if (r13 >= r2) goto L_0x1770
            int r2 = f11182i
            r4 = r2 ^ 51
            r2 = r2 & 51
            r5 = 1
            int r2 = r2 << r5
            int r4 = r4 + r2
            int r4 = r4 % 128
            j = r4
            r2 = r3[r13]
            long r6 = android.os.Process.getElapsedCpuTime()
            java.lang.String r4 = ""
            int r8 = (r6 > r30 ? 1 : (r6 == r30 ? 0 : -1))
            int r6 = -r8
            r7 = r6 | 128(0x80, float:1.794E-43)
            int r7 = r7 << r5
            r6 = r6 ^ 128(0x80, float:1.794E-43)
            int r7 = r7 - r6
            java.lang.Object[] r6 = new java.lang.Object[r5]
            r8 = 0
            m(r8, r8, r7, r4, r6)
            r4 = 0
            r6 = r6[r4]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r2 = r6.concat(r2)
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0051 }
            r6[r4] = r2     // Catch:{ all -> 0x0051 }
            r4 = 649460466(0x26b5faf2, float:1.2627417E-15)
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0051 }
            if (r4 != 0) goto L_0x16b4
            int r4 = android.widget.ExpandableListView.getPackedPositionType(r30)     // Catch:{ all -> 0x0051 }
            int r48 = r4 + 23
            int r4 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0051 }
            r5 = 16
            int r4 = r4 >> r5
            int r4 = 24219 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x0051 }
            r2 = 0
            int r5 = android.view.KeyEvent.normalizeMetaState(r2)     // Catch:{ all -> 0x0051 }
            int r5 = r5 + 2019
            int r7 = $$b     // Catch:{ all -> 0x0051 }
            r8 = 3
            r7 = r7 & r8
            byte r7 = (byte) r7     // Catch:{ all -> 0x0051 }
            int r9 = r7 + -3
            byte r8 = (byte) r9     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r15 = r8 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r7, r8, r10, r12)     // Catch:{ all -> 0x0051 }
            r2 = 0
            r7 = r12[r2]     // Catch:{ all -> 0x0051 }
            r53 = r7
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ all -> 0x0051 }
            r7[r2] = r43     // Catch:{ all -> 0x0051 }
            r51 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
            r52 = 0
            r49 = r4
            r50 = r5
            r54 = r7
            java.lang.Object r4 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
        L_0x16b4:
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0051 }
            r5 = 0
            java.lang.Object r4 = r4.invoke(r5, r6)     // Catch:{ all -> 0x0051 }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0051 }
            long r4 = r4.longValue()     // Catch:{ all -> 0x0051 }
            r6 = -747093855(0xffffffffd37840a1, float:-1.06623618E12)
            long r6 = (long) r6
            java.lang.Runtime r8 = java.lang.Runtime.getRuntime()
            long r8 = r8.maxMemory()
            int r9 = (int) r8
            r8 = 85
            long r14 = (long) r8
            long r27 = r14 * r6
            long r14 = r14 * r4
            long r14 = r14 + r27
            r8 = -84
            r10 = r3
            long r2 = (long) r8
            long r27 = r6 ^ r41
            long r48 = r4 ^ r41
            long r50 = r27 | r48
            long r50 = r50 ^ r41
            long r8 = (long) r9
            long r52 = r8 ^ r41
            long r27 = r27 | r52
            long r27 = r27 ^ r41
            long r27 = r50 | r27
            long r50 = r48 | r52
            long r50 = r50 ^ r41
            long r27 = r27 | r50
            long r50 = r6 | r4
            long r54 = r50 | r8
            long r54 = r54 ^ r41
            long r27 = r27 | r54
            long r27 = r27 * r2
            long r27 = r27 + r14
            long r8 = r48 | r8
            long r8 = r8 ^ r41
            long r6 = r6 | r8
            long r4 = r52 | r4
            long r4 = r4 ^ r41
            long r6 = r6 | r4
            long r2 = r2 * r6
            long r2 = r2 + r27
            r6 = 84
            long r6 = (long) r6
            long r8 = r50 ^ r41
            long r4 = r4 | r8
            long r6 = r6 * r4
            long r6 = r6 + r2
            r2 = -119407125(0xfffffffff8e1fdeb, float:-3.6669277E34)
            long r2 = (long) r2
            long r6 = r6 + r2
            r2 = 32
            long r3 = r6 >> r2
            int r2 = (int) r3
            r3 = 1832473974(0x6d395576, float:3.5848777E27)
            r3 = r3 | r11
            int r3 = ~r3
            r4 = 268697736(0x10040088, float:2.603282E-29)
            r3 = r3 | r4
            int r3 = r3 * -566
            r4 = -1098677670(0xffffffffbe83825a, float:-0.25685388)
            int r3 = r3 + r4
            r4 = 2101171710(0x7d3d55fe, float:1.5729412E37)
            r4 = r4 | r11
            int r4 = ~r4
            int r4 = r4 * 566
            int r4 = r4 + r3
            r2 = r2 & r4
            int r3 = (int) r6
            r4 = -1611826701(0xffffffff9fed79f3, float:-1.0057515E-19)
            r4 = r38 | r4
            int r4 = ~r4
            int r4 = r4 * -116
            r5 = 2072280017(0x7b847bd1, float:1.375789E36)
            int r4 = r4 + r5
            r5 = 535572722(0x1fec30f2, float:1.0003086E-19)
            r5 = r5 | r11
            int r5 = r5 * 116
            int r5 = r5 + r4
            r4 = 1972799132(0x7596869c, float:3.816283E32)
            r4 = r4 | r11
            int r4 = ~r4
            r6 = 174600290(0xa683062, float:1.11794935E-32)
            r4 = r4 | r6
            int r4 = r4 * 116
            int r4 = r4 + r5
            r3 = r3 & r4
            r4 = r2 ^ r3
            r2 = r2 & r3
            r2 = r2 | r4
            if (r2 != 0) goto L_0x1760
            r2 = 0
            goto L_0x1761
        L_0x1760:
            r2 = 1
        L_0x1761:
            int r2 = ~r2
            int r1 = r1 - r2
            r2 = 1
            int r1 = r1 - r2
            r3 = r13 | -52
            int r3 = r3 << r2
            r2 = r13 ^ -52
            int r3 = r3 - r2
            int r13 = r3 + 53
            r3 = r10
            goto L_0x1630
        L_0x1770:
            double r1 = (double) r1
            r3 = 4627786387095237427(0x4039333333333333, double:25.2)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r1 = 1
            if (r5 < 0) goto L_0x177d
            r13 = 1
            goto L_0x177e
        L_0x177d:
            r13 = 0
        L_0x177e:
            if (r13 == r1) goto L_0x1781
            goto L_0x1785
        L_0x1781:
            r13 = 1
            goto L_0x1786
        L_0x1783:
            r40 = r2
        L_0x1785:
            r13 = 0
        L_0x1786:
            if (r13 == 0) goto L_0x17f7
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r3 = new int[r2]
            r4 = 2
            r1[r4] = r3
            int[] r4 = new int[r2]
            r2 = 3
            r1[r2] = r4
            r2 = r11 & -262(0xfffffffffffffefa, float:NaN)
            r5 = r38
            r5 = r5 & 261(0x105, float:3.66E-43)
            r2 = r2 | r5
            int[] r4 = (int[]) r4
            r5 = 0
            r4[r5] = r11
            int[] r3 = (int[]) r3
            r3[r5] = r2
            r2 = 0
            r1[r5] = r2
            int r2 = android.support.v4.media.session.h.h()
            r3 = 305840817(0x123ac2b1, float:5.8931227E-28)
            r4 = r2 | r3
            int r4 = r4 * -859
            r5 = -1593880320(0xffffffffa0ff5100, float:-4.3252282E-19)
            int r4 = r4 + r5
            int r5 = ~r2
            r3 = r3 | r5
            int r3 = ~r3
            r6 = -270680193(0xffffffffefddbf7f, float:-1.3725538E29)
            r2 = r2 | r6
            int r2 = ~r2
            r2 = r2 | r3
            int r2 = r2 * 859
            int r2 = r2 + r4
            r3 = 52005433(0x3198a39, float:4.512133E-37)
            r3 = r3 | r5
            int r3 = ~r3
            r4 = -322685626(0xffffffffecc43546, float:-1.8976083E27)
            r3 = r3 | r4
            int r3 = r3 * 859
            int r3 = r3 + r2
            r2 = 16
            r4 = r3 & 16
            r2 = r2 | r3
            int r4 = r4 + r2
            r2 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            int r4 = r4 + r2
            r2 = 13
            int r2 = r4 << 13
            r2 = r2 ^ r4
            int r3 = r2 >>> 17
            int r4 = ~r3
            r4 = r4 & r2
            int r2 = ~r2
            r2 = r2 & r3
            r2 = r2 | r4
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x17f7:
            r5 = r38
            r4 = 0
            long r1 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)
            java.lang.String r3 = ""
            int r6 = (r1 > r30 ? 1 : (r1 == r30 ? 0 : -1))
            int r1 = -r6
            int r1 = -r1
            r2 = r1 & 128(0x80, float:1.794E-43)
            r1 = r1 | 128(0x80, float:1.794E-43)
            int r2 = r2 + r1
            r1 = 1
            java.lang.Object[] r6 = new java.lang.Object[r1]
            r7 = 0
            m(r7, r7, r2, r3, r6)
            r2 = r6[r4]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x0051 }
            r3[r4] = r2     // Catch:{ all -> 0x0051 }
            r1 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0051 }
            if (r1 != 0) goto L_0x1861
            r2 = r40
            int r1 = android.text.TextUtils.getCapsMode(r2, r4, r4)     // Catch:{ all -> 0x0051 }
            r6 = 24
            int r48 = 24 - r1
            int r1 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0051 }
            r6 = 16
            int r1 = r1 >> r6
            char r1 = (char) r1     // Catch:{ all -> 0x0051 }
            int r6 = android.text.TextUtils.indexOf(r2, r2)     // Catch:{ all -> 0x0051 }
            int r6 = 593 - r6
            r4 = 0
            byte r7 = (byte) r4     // Catch:{ all -> 0x0051 }
            r8 = 1
            int r9 = r7 + -1
            byte r9 = (byte) r9     // Catch:{ all -> 0x0051 }
            int r15 = r9 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r8]     // Catch:{ all -> 0x0051 }
            k(r7, r9, r10, r12)     // Catch:{ all -> 0x0051 }
            r7 = r12[r4]     // Catch:{ all -> 0x0051 }
            r53 = r7
            java.lang.String r53 = (java.lang.String) r53     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r7 = new java.lang.Class[r8]     // Catch:{ all -> 0x0051 }
            r7[r4] = r43     // Catch:{ all -> 0x0051 }
            r51 = 1038394133(0x3de4a315, float:0.11163918)
            r52 = 0
            r49 = r1
            r50 = r6
            r54 = r7
            java.lang.Object r1 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ all -> 0x0051 }
            goto L_0x1863
        L_0x1861:
            r2 = r40
        L_0x1863:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0051 }
            r6 = 0
            java.lang.Object r1 = r1.invoke(r6, r3)     // Catch:{ all -> 0x0051 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x0051 }
            long r6 = r1.longValue()     // Catch:{ all -> 0x0051 }
            r1 = -876267019(0xffffffffcbc539f5, float:-2.5850858E7)
            long r8 = (long) r1
            r1 = -813(0xfffffffffffffcd3, float:NaN)
            long r12 = (long) r1
            long r12 = r12 * r8
            r1 = 408(0x198, float:5.72E-43)
            long r14 = (long) r1
            long r14 = r14 * r6
            long r14 = r14 + r12
            r1 = -814(0xfffffffffffffcd2, float:NaN)
            long r12 = (long) r1
            long r27 = r6 ^ r41
            long r48 = r27 | r8
            long r48 = r48 ^ r41
            r38 = r5
            long r4 = (long) r11
            long r50 = r8 | r4
            long r50 = r50 ^ r41
            long r48 = r48 | r50
            long r12 = r12 * r48
            long r12 = r12 + r14
            r1 = 407(0x197, float:5.7E-43)
            long r14 = (long) r1
            long r48 = r4 ^ r41
            long r27 = r27 | r48
            long r27 = r27 ^ r41
            long r8 = r8 ^ r41
            long r52 = r8 | r6
            long r52 = r52 ^ r41
            long r27 = r27 | r52
            long r27 = r27 | r50
            long r27 = r27 * r14
            long r27 = r27 + r12
            long r8 = r8 | r4
            long r8 = r8 ^ r41
            long r8 = r52 | r8
            long r6 = r6 | r4
            long r6 = r6 ^ r41
            long r6 = r6 | r8
            long r14 = r14 * r6
            long r14 = r14 + r27
            r1 = 1043195879(0x3e2de7e7, float:0.16982995)
            long r6 = (long) r1
            long r14 = r14 + r6
            r1 = 32
            long r6 = r14 >> r1
            int r1 = (int) r6
            long r6 = android.os.SystemClock.elapsedRealtime()
            int r3 = (int) r6
            int r6 = ~r3
            r7 = 1849974082(0x6e445d42, float:1.5192951E28)
            r7 = r7 | r6
            int r7 = ~r7
            r8 = -1007766803(0xffffffffc3eeb2ed, float:-477.39786)
            r7 = r7 | r8
            int r7 = r7 * 519
            r9 = -1453938172(0xffffffffa956aa04, float:-4.766501E-14)
            int r7 = r7 + r9
            r9 = -269549585(0xffffffffefeeffef, float:-1.4793367E29)
            r6 = r6 | r9
            int r6 = ~r6
            r9 = -738217219(0xffffffffd3ffb2fd, float:-2.19643917E12)
            r9 = r9 | r3
            int r9 = ~r9
            r6 = r6 | r9
            int r6 = r6 * -519
            int r6 = r6 + r7
            r3 = r3 | r8
            int r3 = ~r3
            r7 = -1849974083(0xffffffff91bba2bd, float:-2.9603693E-28)
            r3 = r3 | r7
            int r3 = r3 * 519
            int r3 = r3 + r6
            r1 = r1 & r3
            int r3 = (int) r14
            r6 = 1157335526(0x44fb89e6, float:2012.3093)
            r6 = r6 | r38
            int r6 = r6 * -757
            r7 = -224229576(0xfffffffff2a28738, float:-6.438405E30)
            int r6 = r6 + r7
            r7 = -553656330(0xffffffffdeffdff6, float:-9.2188629E18)
            r7 = r7 | r11
            int r7 = ~r7
            int r7 = r7 * 1514
            int r7 = r7 + r6
            r6 = -1700405360(0xffffffff9aa5df90, float:-6.8603585E-23)
            r6 = r6 | r38
            int r6 = ~r6
            r8 = 1146749030(0x445a0066, float:872.0062)
            r6 = r6 | r8
            r8 = 1710991855(0x65fba9ef, float:1.4855609E23)
            r8 = r8 | r11
            int r8 = ~r8
            r6 = r6 | r8
            int r6 = r6 * 757
            int r6 = r6 + r7
            r3 = r3 & r6
            r6 = r1 ^ r3
            r1 = r1 & r3
            r1 = r1 | r6
            long r6 = (long) r1
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r30)
            int r1 = -r1
            int r1 = -r1
            int r1 = ~r1
            r3 = 53113(0xcf79, float:7.4427E-41)
            int r3 = r3 - r1
            r1 = 1
            java.lang.Object[] r8 = new java.lang.Object[r1]
            java.lang.String r9 = "幞酸샱ふ揶匃苔◕ᕖ䓤됱휵ڛ瘓ꦒ"
            l(r9, r3, r8)
            r3 = 0
            r8 = r8[r3]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object[] r9 = new java.lang.Object[r1]     // Catch:{ all -> 0x0051 }
            r9[r3] = r8     // Catch:{ all -> 0x0051 }
            r1 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0051 }
            if (r1 != 0) goto L_0x197c
            int r1 = android.os.Process.myPid()     // Catch:{ all -> 0x0051 }
            int r1 = r1 >> 22
            r8 = 24
            int r50 = r1 + 24
            int r1 = android.view.KeyEvent.getDeadChar(r3, r3)     // Catch:{ all -> 0x0051 }
            char r1 = (char) r1     // Catch:{ all -> 0x0051 }
            int r8 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)     // Catch:{ all -> 0x0051 }
            int r8 = r8 + 593
            byte r10 = (byte) r3     // Catch:{ all -> 0x0051 }
            r12 = 1
            int r13 = r10 + -1
            byte r13 = (byte) r13     // Catch:{ all -> 0x0051 }
            int r15 = r13 + 1
            byte r14 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r15 = new java.lang.Object[r12]     // Catch:{ all -> 0x0051 }
            k(r10, r13, r14, r15)     // Catch:{ all -> 0x0051 }
            r10 = r15[r3]     // Catch:{ all -> 0x0051 }
            r55 = r10
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r10 = new java.lang.Class[r12]     // Catch:{ all -> 0x0051 }
            r10[r3] = r43     // Catch:{ all -> 0x0051 }
            r53 = 1038394133(0x3de4a315, float:0.11163918)
            r54 = 0
            r51 = r1
            r52 = r8
            r56 = r10
            java.lang.Object r1 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x197c:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0051 }
            r8 = 0
            java.lang.Object r1 = r1.invoke(r8, r9)     // Catch:{ all -> 0x0051 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x0051 }
            long r8 = r1.longValue()     // Catch:{ all -> 0x0051 }
            r1 = -244014082(0xfffffffff174a3fe, float:-1.21140155E30)
            long r12 = (long) r1
            int r1 = android.os.Process.myPid()
            r10 = -574(0xfffffffffffffdc2, float:NaN)
            long r14 = (long) r10
            long r27 = r14 * r12
            long r14 = r14 * r8
            long r14 = r14 + r27
            r10 = 1150(0x47e, float:1.611E-42)
            r27 = r4
            long r3 = (long) r10
            long r50 = r12 ^ r41
            r52 = r6
            long r5 = (long) r1
            long r54 = r5 ^ r41
            long r56 = r50 | r54
            long r56 = r56 ^ r41
            long r58 = r8 ^ r41
            long r58 = r58 | r5
            long r58 = r58 ^ r41
            long r56 = r56 | r58
            long r3 = r3 * r56
            long r3 = r3 + r14
            r1 = -575(0xfffffffffffffdc1, float:NaN)
            long r14 = (long) r1
            long r8 = r54 | r8
            long r8 = r8 ^ r41
            long r8 = r58 | r8
            long r14 = r14 * r8
            long r14 = r14 + r3
            r1 = 575(0x23f, float:8.06E-43)
            long r3 = (long) r1
            long r5 = r50 | r5
            long r5 = r5 ^ r41
            long r8 = r54 | r12
            long r8 = r8 ^ r41
            long r5 = r5 | r8
            long r3 = r3 * r5
            long r3 = r3 + r14
            r1 = 410942942(0x187e7dde, float:3.2892277E-24)
            long r5 = (long) r1
            long r3 = r3 + r5
            r1 = 32
            long r5 = r3 >> r1
            int r1 = (int) r5
            r5 = -363896909(0xffffffffea4f5fb3, float:-6.2674892E25)
            r5 = r5 | r38
            int r5 = ~r5
            r6 = 905486668(0x35f8a14c, float:1.8524383E-6)
            r6 = r6 | r11
            int r6 = ~r6
            r5 = r5 | r6
            int r5 = r5 * 520
            r6 = -1782867686(0xffffffff95bb991a, float:-7.577025E-26)
            int r5 = r5 + r6
            r6 = -905486669(0xffffffffca075eb3, float:-2217900.8)
            r6 = r6 | r38
            int r6 = ~r6
            r8 = 531739742(0x1fb1b45e, float:7.526081E-20)
            r8 = r8 | r11
            int r8 = ~r8
            r6 = r6 | r8
            int r6 = r6 * -1040
            int r6 = r6 + r5
            r5 = -531739743(0xffffffffe04e4ba1, float:-5.946061E19)
            r5 = r5 | r38
            int r5 = ~r5
            r9 = 541589760(0x20480100, float:1.694099E-19)
            r5 = r5 | r9
            r5 = r5 | r8
            int r5 = r5 * 520
            int r5 = r5 + r6
            r1 = r1 & r5
            int r4 = (int) r3
            int r3 = java.lang.Thread.activeCount()
            r5 = -337035433(0xffffffffebe93f57, float:-5.6395766E26)
            r5 = r5 | r3
            int r5 = ~r5
            r6 = -1774261843(0xffffffff963ee9ad, float:-1.5421813E-25)
            r6 = r6 | r3
            int r6 = ~r6
            r5 = r5 | r6
            r6 = 69
            int r5 = r5 * 69
            r6 = -1424807762(0xffffffffab1328ae, float:-5.2281345E-13)
            int r5 = r5 + r6
            r6 = 1807826514(0x6bc13e52, float:4.6723397E26)
            r6 = r6 | r3
            int r6 = ~r6
            r8 = -2144861947(0xffffffff80280105, float:-3.673786E-39)
            r6 = r6 | r8
            r8 = 370600104(0x1616e8a8, float:1.2190317E-25)
            r3 = r3 | r8
            int r3 = ~r3
            r3 = r3 | r6
            r6 = -69
            r8 = -1979004928(0xffffffff8a0ac800, float:-6.682074E-33)
            int r3 = android.support.v4.media.session.h.k(r3, r6, r5, r8)
            r3 = r3 & r4
            r1 = r1 | r3
            long r3 = (long) r1
            int r1 = (r52 > r30 ? 1 : (r52 == r30 ? 0 : -1))
            if (r1 <= 0) goto L_0x1a44
            r1 = 40
            goto L_0x1a46
        L_0x1a44:
            r1 = 46
        L_0x1a46:
            r5 = 40
            if (r1 == r5) goto L_0x1a4b
            goto L_0x1a5e
        L_0x1a4b:
            int r1 = (r3 > r30 ? 1 : (r3 == r30 ? 0 : -1))
            if (r1 <= 0) goto L_0x1a51
            r13 = 0
            goto L_0x1a52
        L_0x1a51:
            r13 = 1
        L_0x1a52:
            if (r13 == 0) goto L_0x1a55
            goto L_0x1a5e
        L_0x1a55:
            r5 = 3
            long r3 = r3 - r5
            int r1 = (r3 > r52 ? 1 : (r3 == r52 ? 0 : -1))
            if (r1 >= 0) goto L_0x1a5e
            r13 = 1
            goto L_0x1a5f
        L_0x1a5e:
            r13 = 0
        L_0x1a5f:
            if (r13 == 0) goto L_0x1ae0
            com.facetec.sdk.C0491n.AnonymousClass5.a()
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r4 = new int[r2]
            r5 = 2
            r1[r5] = r4
            int[] r5 = new int[r2]
            r2 = 3
            r1[r2] = r5
            r2 = r11 & 247(0xf7, float:3.46E-43)
            int r2 = ~r2
            r6 = r11 | 247(0xf7, float:3.46E-43)
            r2 = r2 & r6
            int[] r5 = (int[]) r5
            r6 = 0
            r5[r6] = r11
            int[] r4 = (int[]) r4
            r4[r6] = r2
            r2 = 0
            r1[r6] = r2
            r2 = 891927176(0x3529ba88, float:6.3228845E-7)
            r2 = r2 | r11
            int r2 = r2 * -676
            r4 = 399053371(0x17c9123b, float:1.2993923E-24)
            int r2 = r2 + r4
            r4 = 606714496(0x2429ba80, float:3.6804005E-17)
            r4 = r38 | r4
            int r4 = ~r4
            r5 = -891927177(0xffffffffcad64577, float:-7021243.5)
            r4 = r4 | r5
            int r4 = r4 * 676
            int r4 = r4 + r2
            r2 = 352879112(0x15088208, float:2.7567558E-26)
            r2 = r2 | r38
            int r2 = ~r2
            r5 = 539048064(0x20213880, float:1.3655925E-19)
            r2 = r2 | r5
            r5 = -285212681(0xffffffffeefffff7, float:-3.961406E28)
            r5 = r5 | r11
            int r5 = ~r5
            r2 = r2 | r5
            int r2 = r2 * 676
            int r2 = r2 + r4
            r4 = 16
            r5 = r2 | 16
            r6 = 1
            int r5 = r5 << r6
            r2 = r2 ^ r4
            int r5 = r5 - r2
            r2 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            r4 = r5 | r2
            int r4 = r4 << r6
            r2 = r2 ^ r5
            int r4 = r4 - r2
            r2 = 13
            int r2 = r4 << 13
            r5 = r4 & r2
            int r5 = ~r5
            r2 = r2 | r4
            r2 = r2 & r5
            int r4 = r2 >>> 17
            int r5 = ~r4
            r5 = r5 & r2
            int r2 = ~r2
            r2 = r2 & r4
            r2 = r2 | r5
            r4 = 5
            int r4 = r2 << 5
            r5 = r2 & r4
            int r5 = ~r5
            r2 = r2 | r4
            r2 = r2 & r5
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x1ae0:
            r4 = 0
            long r5 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)
            java.lang.String r1 = ""
            int r3 = (r5 > r30 ? 1 : (r5 == r30 ? 0 : -1))
            int r3 = -r3
            int r3 = -r3
            r5 = r3 ^ 128(0x80, float:1.794E-43)
            r3 = r3 & 128(0x80, float:1.794E-43)
            r6 = 1
            int r3 = r3 << r6
            int r5 = r5 + r3
            java.lang.Object[] r3 = new java.lang.Object[r6]
            r7 = 0
            m(r7, r7, r5, r1, r3)
            r1 = r3[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object[] r3 = new java.lang.Object[r6]     // Catch:{ all -> 0x0051 }
            r3[r4] = r1     // Catch:{ all -> 0x0051 }
            r1 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0051 }
            if (r1 != 0) goto L_0x1b4b
            int r1 = android.os.Process.getThreadPriority(r4)     // Catch:{ all -> 0x0051 }
            int r1 = r1 + 20
            int r1 = r1 >> 6
            r5 = 24
            int r50 = r1 + 24
            long r5 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0051 }
            int r1 = (r5 > r30 ? 1 : (r5 == r30 ? 0 : -1))
            int r1 = r1 + -1
            char r1 = (char) r1     // Catch:{ all -> 0x0051 }
            r4 = 0
            int r5 = android.graphics.ImageFormat.getBitsPerPixel(r4)     // Catch:{ all -> 0x0051 }
            int r5 = r5 + 594
            byte r6 = (byte) r4     // Catch:{ all -> 0x0051 }
            r7 = 1
            int r8 = r6 + -1
            byte r8 = (byte) r8     // Catch:{ all -> 0x0051 }
            int r15 = r8 + 1
            byte r9 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r10 = new java.lang.Object[r7]     // Catch:{ all -> 0x0051 }
            k(r6, r8, r9, r10)     // Catch:{ all -> 0x0051 }
            r6 = r10[r4]     // Catch:{ all -> 0x0051 }
            r55 = r6
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r6 = new java.lang.Class[r7]     // Catch:{ all -> 0x0051 }
            r6[r4] = r43     // Catch:{ all -> 0x0051 }
            r53 = 1038394133(0x3de4a315, float:0.11163918)
            r54 = 0
            r51 = r1
            r52 = r5
            r56 = r6
            java.lang.Object r1 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x1b4b:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0051 }
            r5 = 0
            java.lang.Object r1 = r1.invoke(r5, r3)     // Catch:{ all -> 0x0051 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x0051 }
            long r5 = r1.longValue()     // Catch:{ all -> 0x0051 }
            r1 = -954012537(0xffffffffc722ec87, float:-41708.527)
            long r7 = (long) r1
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            int r1 = r1.getPriority()
            r3 = -661(0xfffffffffffffd6b, float:NaN)
            long r9 = (long) r3
            long r12 = r9 * r7
            long r9 = r9 * r5
            long r9 = r9 + r12
            r3 = 1324(0x52c, float:1.855E-42)
            long r12 = (long) r3
            long r14 = (long) r1
            long r50 = r14 ^ r41
            long r52 = r7 ^ r41
            long r54 = r5 ^ r41
            long r56 = r52 | r54
            long r56 = r56 ^ r41
            long r50 = r50 | r56
            long r12 = r12 * r50
            long r12 = r12 + r9
            r1 = -1324(0xfffffffffffffad4, float:NaN)
            long r9 = (long) r1
            long r50 = r7 | r14
            long r50 = r50 ^ r41
            long r14 = r14 | r5
            long r14 = r14 ^ r41
            long r14 = r50 | r14
            long r9 = r9 * r14
            long r9 = r9 + r12
            r1 = 662(0x296, float:9.28E-43)
            long r12 = (long) r1
            long r5 = r52 | r5
            long r5 = r5 ^ r41
            long r7 = r54 | r7
            long r7 = r7 ^ r41
            long r5 = r5 | r7
            long r12 = r12 * r5
            long r12 = r12 + r9
            r1 = 1120941397(0x42d03555, float:104.104164)
            long r5 = (long) r1
            long r12 = r12 + r5
            r1 = 32
            long r5 = r12 >> r1
            int r1 = (int) r5
            r3 = 1553909919(0x5c9ec89f, float:3.57549052E17)
            r3 = r38 | r3
            int r3 = ~r3
            r5 = -116683509(0xfffffffff90b8d0b, float:-4.528687E34)
            r3 = r3 | r5
            int r3 = r3 * -328
            r6 = -1957156134(0xffffffff8b582ada, float:-4.1632325E-32)
            int r3 = r3 + r6
            r5 = r5 | r11
            int r5 = r5 * 164
            int r5 = r5 + r3
            r3 = -1553909920(0xffffffffa3613760, float:-1.22090006E-17)
            r3 = r3 | r11
            int r3 = ~r3
            r6 = 1477085195(0x580a880b, float:6.0926762E14)
            r3 = r3 | r6
            r6 = -39858785(0xfffffffffd9fcd9f, float:-2.6551862E37)
            r6 = r38 | r6
            int r6 = ~r6
            r3 = r3 | r6
            int r3 = r3 * 164
            int r3 = r3 + r5
            r1 = r1 & r3
            int r3 = (int) r12
            r5 = -484855009(0xffffffffe319b31f, float:-2.835259E21)
            r5 = r5 | r11
            int r5 = ~r5
            r6 = 208030816(0xc664c60, float:1.7741539E-31)
            r5 = r5 | r6
            int r5 = r5 * 1504
            r6 = 1320243365(0x4eb150a5, float:1.48742618E9)
            int r5 = r5 + r6
            r6 = -276824193(0xffffffffef7fff7f, float:-7.9227553E28)
            r6 = r6 | r11
            int r6 = ~r6
            r7 = -1504(0xfffffffffffffa20, float:NaN)
            r8 = -2103204432(0xffffffff82a3a5b0, float:-2.4045797E-37)
            int r5 = android.support.v4.media.session.h.k(r6, r7, r5, r8)
            r3 = r3 & r5
            r5 = r1 ^ r3
            r1 = r1 & r3
            r1 = r1 | r5
            long r5 = (long) r1
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            r3 = 8
            int r1 = r1 >> r3
            int r3 = com.facetec.sdk.on.c.e()
            int r7 = r1 * 624
            r8 = -16259702(0xffffffffff07e58a, float:-1.8063761E38)
            int r7 = r7 + r8
            r8 = -26142(0xffffffffffff99e2, float:NaN)
            r9 = r8 | r1
            r10 = r9 ^ r3
            r9 = r9 & r3
            r9 = r9 | r10
            int r9 = ~r9
            int r9 = r9 * 623
            r10 = r7 | r9
            r12 = 1
            int r10 = r10 << r12
            r7 = r7 ^ r9
            int r10 = r10 - r7
            int r7 = ~r3
            int r9 = ~r1
            r9 = r9 | 26141(0x661d, float:3.6631E-41)
            int r9 = ~r9
            r7 = r7 | r9
            int r7 = r7 * -623
            r9 = r10 | r7
            r12 = 1
            int r9 = r9 << r12
            r7 = r7 ^ r10
            int r9 = r9 - r7
            r7 = r8 ^ r1
            r8 = r8 & r1
            r7 = r7 | r8
            int r7 = ~r7
            r8 = -26142(0xffffffffffff99e2, float:NaN)
            r10 = r8 ^ r3
            r8 = r8 & r3
            r8 = r8 | r10
            int r8 = ~r8
            r10 = r7 ^ r8
            r7 = r7 & r8
            r7 = r7 | r10
            r8 = r1 ^ r3
            r1 = r1 & r3
            r1 = r1 | r8
            int r1 = ~r1
            r1 = r1 | r7
            int r1 = r1 * 623
            int r1 = -r1
            int r1 = -r1
            int r1 = ~r1
            int r9 = r9 - r1
            r1 = 1
            int r9 = r9 - r1
            java.lang.Object[] r3 = new java.lang.Object[r1]
            java.lang.String r7 = "幞㠈鈮汐"
            l(r7, r9, r3)
            r4 = 0
            r3 = r3[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch:{ all -> 0x0051 }
            r7[r4] = r3     // Catch:{ all -> 0x0051 }
            r3 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0051 }
            if (r3 != 0) goto L_0x1c97
            r4 = 48
            char r3 = android.text.AndroidCharacter.getMirror(r4)     // Catch:{ all -> 0x0051 }
            int r50 = 72 - r3
            int r3 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0051 }
            r4 = 16
            int r3 = r3 >> r4
            char r3 = (char) r3     // Catch:{ all -> 0x0051 }
            r1 = 0
            int r4 = android.view.View.combineMeasuredStates(r1, r1)     // Catch:{ all -> 0x0051 }
            int r4 = 593 - r4
            byte r8 = (byte) r1     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r10 = r8 + -1
            byte r10 = (byte) r10     // Catch:{ all -> 0x0051 }
            int r15 = r10 + 1
            byte r12 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r13 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r8, r10, r12, r13)     // Catch:{ all -> 0x0051 }
            r8 = r13[r1]     // Catch:{ all -> 0x0051 }
            r55 = r8
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r8 = new java.lang.Class[r9]     // Catch:{ all -> 0x0051 }
            r8[r1] = r43     // Catch:{ all -> 0x0051 }
            r53 = 1038394133(0x3de4a315, float:0.11163918)
            r54 = 0
            r51 = r3
            r52 = r4
            r56 = r8
            java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x1c97:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r3 = r3.invoke(r4, r7)     // Catch:{ all -> 0x0051 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0051 }
            long r3 = r3.longValue()     // Catch:{ all -> 0x0051 }
            r7 = -629989818(0xffffffffda731e46, float:-1.71079263E16)
            long r7 = (long) r7
            r9 = -129(0xffffffffffffff7f, float:NaN)
            long r9 = (long) r9
            long r9 = r9 * r7
            r12 = 131(0x83, float:1.84E-43)
            long r12 = (long) r12
            long r12 = r12 * r3
            long r12 = r12 + r9
            r9 = 130(0x82, float:1.82E-43)
            long r9 = (long) r9
            long r14 = r3 ^ r41
            long r50 = r14 | r48
            long r50 = r50 | r7
            long r50 = r50 ^ r41
            long r50 = r50 * r9
            long r50 = r50 + r12
            r12 = -260(0xfffffffffffffefc, float:NaN)
            long r12 = (long) r12
            long r14 = r14 | r7
            long r52 = r14 ^ r41
            long r12 = r12 * r52
            long r12 = r12 + r50
            long r7 = r7 ^ r41
            long r3 = r3 | r7
            long r3 = r3 ^ r41
            long r7 = r14 | r27
            long r7 = r7 ^ r41
            long r3 = r3 | r7
            long r9 = r9 * r3
            long r9 = r9 + r12
            r3 = 796918678(0x2f800396, float:2.3285612E-10)
            long r3 = (long) r3
            long r9 = r9 + r3
            r3 = 32
            long r7 = r9 >> r3
            int r3 = (int) r7
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
            long r7 = r4.freeMemory()
            int r4 = (int) r7
            int r7 = ~r4
            r8 = -1306849234(0xffffffffb21b102e, float:-9.025866E-9)
            r12 = r8 | r7
            int r12 = ~r12
            r13 = 130377177(0x7c565d9, float:2.9701126E-34)
            r14 = r13 | r4
            int r14 = ~r14
            r12 = r12 | r14
            int r12 = r12 * 959
            r14 = -1518042783(0xffffffffa5848161, float:-2.298602E-16)
            int r12 = r12 + r14
            r4 = r4 | r8
            int r4 = ~r4
            r7 = r7 | r13
            int r7 = ~r7
            r4 = r4 | r7
            int r4 = r4 * 959
            int r4 = r4 + r12
            r3 = r3 & r4
            int r4 = (int) r9
            r7 = -218154081(0xfffffffff2ff3b9f, float:-1.01108166E31)
            r7 = r7 | r38
            int r7 = ~r7
            r8 = 1655380490(0x62ab1a0a, float:1.5781348E21)
            r7 = r7 | r8
            r8 = -1929329292(0xffffffff8d00c574, float:-3.968072E-31)
            r8 = r8 | r11
            int r8 = ~r8
            r7 = r7 | r8
            int r7 = r7 * -68
            r8 = 11404105(0xae0349, float:1.5980555E-38)
            int r7 = r7 + r8
            r8 = -273948802(0xffffffffefabdf7e, float:-1.0638424E29)
            r8 = r38 | r8
            int r8 = ~r8
            int r8 = r8 * -68
            int r8 = r8 + r7
            r7 = 1929329291(0x72ff3a8b, float:1.011065E31)
            r7 = r7 | r38
            int r7 = ~r7
            r9 = -492102882(0xffffffffe2ab1b1e, float:-1.5781736E21)
            r7 = r7 | r9
            int r7 = r7 * 68
            int r7 = r7 + r8
            r4 = r4 & r7
            r7 = r3 ^ r4
            r3 = r3 & r4
            r3 = r3 | r7
            long r3 = (long) r3
            int r7 = (r5 > r30 ? 1 : (r5 == r30 ? 0 : -1))
            if (r7 <= 0) goto L_0x1d5e
            int r7 = (r3 > r30 ? 1 : (r3 == r30 ? 0 : -1))
            if (r7 <= 0) goto L_0x1d47
            r7 = 1
            r13 = 0
            goto L_0x1d49
        L_0x1d47:
            r7 = 1
            r13 = 1
        L_0x1d49:
            if (r13 == r7) goto L_0x1d5e
            r7 = 100
            long r3 = r3 + r7
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L_0x1d55
            r3 = 39
            goto L_0x1d57
        L_0x1d55:
            r3 = 91
        L_0x1d57:
            r4 = 39
            if (r3 == r4) goto L_0x1d5c
            goto L_0x1d5e
        L_0x1d5c:
            r13 = 1
            goto L_0x1d5f
        L_0x1d5e:
            r13 = 0
        L_0x1d5f:
            if (r13 == 0) goto L_0x1de0
            int r2 = f11182i
            int r2 = r2 + 123
            int r2 = r2 % 128
            j = r2
            r2 = 4
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 1
            int[] r4 = new int[r3]
            r2[r3] = r4
            int[] r4 = new int[r3]
            r5 = 2
            r2[r5] = r4
            int[] r5 = new int[r3]
            r3 = 3
            r2[r3] = r5
            r3 = r11 & 248(0xf8, float:3.48E-43)
            int r3 = ~r3
            r6 = r11 | 248(0xf8, float:3.48E-43)
            r3 = r3 & r6
            int[] r5 = (int[]) r5
            r1 = 0
            r5[r1] = r11
            int[] r4 = (int[]) r4
            r4[r1] = r3
            r3 = 0
            r2[r1] = r3
            int r1 = android.support.v4.media.session.h.h()
            r3 = -615059228(0xffffffffdb56f0e4, float:-6.0500507E16)
            r4 = r1 | r3
            int r4 = r4 * 140
            r5 = 2057888635(0x7aa8e37b, float:4.3845986E35)
            int r4 = r4 + r5
            int r5 = ~r1
            r3 = r3 | r5
            int r3 = ~r3
            r6 = 545785619(0x20880713, float:2.3043977E-19)
            r3 = r3 | r6
            int r3 = r3 * -280
            int r3 = r3 + r4
            r4 = 868894611(0x33ca4793, float:9.419377E-8)
            r4 = r4 | r5
            int r4 = ~r4
            r5 = -938168220(0xffffffffc814b064, float:-152257.56)
            r4 = r4 | r5
            r5 = -545785620(0xffffffffdf77f8ec, float:-1.7868291E19)
            r1 = r1 | r5
            int r1 = ~r1
            r1 = r1 | r4
            int r1 = r1 * 140
            int r1 = r1 + r3
            r3 = 16
            r4 = r1 & 16
            r1 = r1 | r3
            int r4 = r4 + r1
            int r1 = ~r4
            r3 = -445850042(0xffffffffe56cde46, float:-6.991117E22)
            int r3 = r3 - r1
            r1 = 13
            int r1 = r3 << 13
            r1 = r1 ^ r3
            int r3 = r1 >>> 17
            r4 = r1 & r3
            int r4 = ~r4
            r1 = r1 | r3
            r1 = r1 & r4
            r3 = 5
            int r3 = r1 << 5
            r4 = r1 & r3
            int r4 = ~r4
            r1 = r1 | r3
            r1 = r1 & r4
            r3 = 1
            r3 = r2[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r1
            return r2
        L_0x1de0:
            long r3 = android.os.SystemClock.uptimeMillis()
            java.lang.String r5 = ""
            java.lang.String r6 = "幞뙫軚ﾡ퐙ⱪҁᵛ疩䨅"
            r7 = 59497(0xe869, float:8.3373E-41)
            java.lang.String r8 = "幞?傺젉䍡睊爊擊鰲ᝢ軌"
            r9 = 34649(0x8759, float:4.8554E-41)
            java.lang.String r10 = ""
            java.lang.String r12 = ""
            java.lang.String r13 = ""
            java.lang.String r14 = "幞ᴧ?鞋"
            int r40 = (r3 > r30 ? 1 : (r3 == r30 ? 0 : -1))
            r3 = r40 & 126(0x7e, float:1.77E-43)
            r4 = r40 | 126(0x7e, float:1.77E-43)
            int r3 = r3 + r4
            r4 = 1
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r15 = 0
            m(r15, r15, r3, r5, r1)
            r3 = 0
            r1 = r1[r3]
            r50 = r1
            java.lang.String r50 = (java.lang.String) r50
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            r5 = 8
            int r1 = r1 >> r5
            int r1 = -r1
            r5 = r1 | r7
            int r5 = r5 << r4
            r1 = r1 ^ r7
            int r5 = r5 - r1
            java.lang.Object[] r1 = new java.lang.Object[r4]
            l(r6, r5, r1)
            r1 = r1[r3]
            r51 = r1
            java.lang.String r51 = (java.lang.String) r51
            int r1 = android.text.TextUtils.getCapsMode(r2, r3, r3)
            int r1 = -r1
            r5 = r1 | r9
            int r5 = r5 << r4
            r1 = r1 ^ r9
            int r5 = r5 - r1
            java.lang.Object[] r1 = new java.lang.Object[r4]
            l(r8, r5, r1)
            r1 = r1[r3]
            r52 = r1
            java.lang.String r52 = (java.lang.String) r52
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
            r5 = 16
            int r1 = r1 >> r5
            int r1 = 127 - r1
            java.lang.Object[] r5 = new java.lang.Object[r4]
            r4 = 0
            m(r4, r4, r1, r10, r5)
            r1 = r5[r3]
            r53 = r1
            java.lang.String r53 = (java.lang.String) r53
            int r1 = android.os.Process.getThreadPriority(r3)
            r4 = r1 & 20
            r1 = r1 | 20
            int r4 = r4 + r1
            int r1 = r4 >> 6
            r4 = r1 | 127(0x7f, float:1.78E-43)
            r5 = 1
            int r4 = r4 << r5
            r1 = r1 ^ 127(0x7f, float:1.78E-43)
            int r4 = r4 - r1
            java.lang.Object[] r1 = new java.lang.Object[r5]
            r6 = 0
            m(r6, r6, r4, r12, r1)
            r3 = 0
            r1 = r1[r3]
            r54 = r1
            java.lang.String r54 = (java.lang.String) r54
            int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            r4 = 24
            int r1 = r1 >> r4
            int r1 = -r1
            r4 = r1 | 127(0x7f, float:1.78E-43)
            int r4 = r4 << r5
            r1 = r1 ^ 127(0x7f, float:1.78E-43)
            int r4 = r4 - r1
            java.lang.Object[] r1 = new java.lang.Object[r5]
            m(r6, r6, r4, r13, r1)
            r1 = r1[r3]
            r55 = r1
            java.lang.String r55 = (java.lang.String) r55
            long r4 = android.os.Process.getElapsedCpuTime()
            int r1 = (r4 > r30 ? 1 : (r4 == r30 ? 0 : -1))
            int r1 = -r1
            int r4 = com.facetec.sdk.on.c.e()
            int r5 = r1 * 567
            r6 = -9720260(0xffffffffff6bae3c, float:-3.1327326E38)
            int r5 = r5 + r6
            int r6 = ~r1
            r7 = r6 ^ 17204(0x4334, float:2.4108E-41)
            r8 = r6 & 17204(0x4334, float:2.4108E-41)
            r7 = r7 | r8
            int r7 = ~r7
            int r8 = ~r1
            r8 = r8 | r4
            int r8 = ~r8
            r9 = r7 ^ r8
            r7 = r7 & r8
            r7 = r7 | r9
            int r7 = r7 * -566
            int r7 = r7 + r5
            r5 = -17205(0xffffffffffffbccb, float:NaN)
            r8 = r5 ^ r1
            r1 = r1 & r5
            r1 = r1 | r8
            int r1 = ~r1
            int r1 = r1 * 566
            int r1 = -r1
            int r1 = -r1
            r5 = r7 | r1
            r8 = 1
            int r5 = r5 << r8
            r1 = r1 ^ r7
            int r5 = r5 - r1
            r1 = r6 | -17205(0xffffffffffffbccb, float:NaN)
            r6 = r1 ^ r4
            r1 = r1 & r4
            r1 = r1 | r6
            int r1 = ~r1
            int r1 = r1 * 566
            int r1 = -r1
            int r1 = -r1
            int r1 = ~r1
            int r5 = r5 - r1
            r1 = 1
            int r5 = r5 - r1
            java.lang.Object[] r4 = new java.lang.Object[r1]
            l(r14, r5, r4)
            r1 = 0
            r3 = r4[r1]
            r56 = r3
            java.lang.String r56 = (java.lang.String) r56
            java.lang.String[] r3 = new java.lang.String[]{r50, r51, r52, r53, r54, r55, r56}
            r13 = 0
        L_0x1eda:
            r4 = 7
            if (r13 >= r4) goto L_0x1ee0
            r4 = 8
            goto L_0x1ee2
        L_0x1ee0:
            r4 = 34
        L_0x1ee2:
            r5 = 34
            if (r4 == r5) goto L_0x200a
            r4 = r3[r13]
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0051 }
            r1 = 0
            r6[r1] = r4     // Catch:{ all -> 0x0051 }
            r4 = -1797641616(0xffffffff94da2a70, float:-2.2029113E-26)
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0051 }
            if (r4 != 0) goto L_0x1f3a
            int r4 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0051 }
            byte r4 = (byte) r4     // Catch:{ all -> 0x0051 }
            int r50 = r4 + 25
            int r4 = android.os.Process.myTid()     // Catch:{ all -> 0x0051 }
            int r4 = r4 >> 22
            r5 = 65173(0xfe95, float:9.1327E-41)
            int r4 = r4 + r5
            char r4 = (char) r4     // Catch:{ all -> 0x0051 }
            int r5 = android.view.MotionEvent.axisFromString(r2)     // Catch:{ all -> 0x0051 }
            int r5 = 712 - r5
            byte[] r7 = $$a     // Catch:{ all -> 0x0051 }
            int r7 = r7.length     // Catch:{ all -> 0x0051 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x0051 }
            r8 = 5
            int r9 = r7 + -5
            byte r8 = (byte) r9     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r15 = r8 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r7, r8, r10, r12)     // Catch:{ all -> 0x0051 }
            r1 = 0
            r7 = r12[r1]     // Catch:{ all -> 0x0051 }
            r55 = r7
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ all -> 0x0051 }
            r7[r1] = r43     // Catch:{ all -> 0x0051 }
            r53 = 1145138782(0x44416e5e, float:773.7245)
            r54 = 0
            r51 = r4
            r52 = r5
            r56 = r7
            java.lang.Object r4 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x1f3a:
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0051 }
            r5 = 0
            java.lang.Object r4 = r4.invoke(r5, r6)     // Catch:{ all -> 0x0051 }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0051 }
            long r4 = r4.longValue()     // Catch:{ all -> 0x0051 }
            r6 = -1648354305(0xffffffff9dc01bff, float:-5.0850924E-21)
            long r6 = (long) r6
            long r8 = android.os.SystemClock.elapsedRealtime()
            int r9 = (int) r8
            r8 = 273(0x111, float:3.83E-43)
            long r14 = (long) r8
            long r14 = r14 * r6
            r8 = -271(0xfffffffffffffef1, float:NaN)
            r40 = r2
            long r1 = (long) r8
            long r1 = r1 * r4
            long r1 = r1 + r14
            r8 = -272(0xfffffffffffffef0, float:NaN)
            long r14 = (long) r8
            long r50 = r6 ^ r41
            long r52 = r4 ^ r41
            long r52 = r50 | r52
            long r8 = (long) r9
            long r54 = r8 ^ r41
            long r52 = r52 | r54
            long r52 = r52 ^ r41
            long r54 = r6 | r4
            long r54 = r54 | r8
            long r54 = r54 ^ r41
            long r52 = r52 | r54
            long r52 = r52 * r14
            long r52 = r52 + r1
            long r1 = r50 | r4
            long r1 = r1 ^ r41
            long r50 = r50 | r8
            long r50 = r50 ^ r41
            long r1 = r1 | r50
            long r14 = r14 * r1
            long r14 = r14 + r52
            r1 = 272(0x110, float:3.81E-43)
            long r1 = (long) r1
            long r6 = r6 | r8
            long r6 = r6 ^ r41
            long r4 = r4 | r6
            long r1 = r1 * r4
            long r1 = r1 + r14
            r4 = 2068072274(0x7b444752, float:1.0191367E36)
            long r4 = (long) r4
            long r1 = r1 + r4
            r4 = 32
            long r5 = r1 >> r4
            int r4 = (int) r5
            r5 = -528198499(0xffffffffe084549d, float:-7.628335E19)
            r6 = r5 | r11
            int r6 = ~r6
            r7 = -1965424910(0xffffffff8ad9fef2, float:-2.099224E-32)
            r6 = r6 | r7
            int r6 = r6 * -465
            r8 = -353957197(0xffffffffeae70ab3, float:-1.39656195E26)
            int r6 = r6 + r8
            r7 = r7 | r11
            int r7 = ~r7
            r5 = r5 | r7
            int r5 = r5 * 930
            int r5 = r5 + r6
            r6 = -354550017(0xffffffffeaddfeff, float:-1.341884E26)
            r6 = r6 | r11
            int r6 = r6 * 465
            int r6 = r6 + r5
            r4 = r4 & r6
            int r2 = (int) r1
            long r5 = android.os.SystemClock.uptimeMillis()
            int r1 = (int) r5
            int r5 = ~r1
            r6 = -113461729(0xfffffffff93cb61f, float:-6.1240354E34)
            r6 = r6 | r5
            int r6 = ~r6
            r7 = 16416(0x4020, float:2.3004E-41)
            r6 = r6 | r7
            int r6 = r6 * -1188
            r8 = -125884475(0xfffffffff87f27c5, float:-2.0700661E34)
            int r6 = r6 + r8
            r8 = 113461728(0x6c349e0, float:7.3459397E-35)
            r1 = r1 | r8
            int r1 = ~r1
            r1 = r1 | r7
            r7 = -1323764682(0xffffffffb118f436, float:-2.225773E-9)
            r7 = r7 | r5
            int r7 = ~r7
            r1 = r1 | r7
            int r1 = r1 * 594
            int r1 = r1 + r6
            r5 = r5 | r8
            int r5 = ~r5
            r6 = 1210319369(0x48240209, float:167944.14)
            r5 = r5 | r6
            r5 = r5 | r7
            int r5 = r5 * 594
            int r5 = r5 + r1
            r1 = r2 & r5
            r2 = r4 ^ r1
            r1 = r1 & r4
            r1 = r1 | r2
            if (r1 == 0) goto L_0x1ff9
            r1 = r13 | 90
            r2 = 1
            int r1 = r1 << r2
            r2 = r13 ^ 90
            int r13 = r1 - r2
            r1 = r13
            goto L_0x200d
        L_0x1ff9:
            r1 = r13 & -16
            r2 = r13 | -16
            int r1 = r1 + r2
            r2 = r1 ^ 17
            r1 = r1 & 17
            r4 = 1
            int r1 = r1 << r4
            int r13 = r2 + r1
            r2 = r40
            goto L_0x1eda
        L_0x200a:
            r40 = r2
            r1 = 0
        L_0x200d:
            if (r1 == 0) goto L_0x2011
            r13 = 0
            goto L_0x2012
        L_0x2011:
            r13 = 1
        L_0x2012:
            if (r13 == 0) goto L_0x4124
            int r1 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ Exception -> 0x22cf }
            byte r1 = (byte) r1     // Catch:{ Exception -> 0x22cf }
            int r1 = -r1
            int r1 = ~r1     // Catch:{ Exception -> 0x22cf }
            int r1 = 125 - r1
            java.lang.String r2 = ""
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x22cf }
            r5 = 0
            m(r5, r5, r1, r2, r4)     // Catch:{ Exception -> 0x22cf }
            r1 = 0
            r2 = r4[r1]     // Catch:{ Exception -> 0x22cf }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x22cf }
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x22c1 }
            r4[r1] = r2     // Catch:{ all -> 0x22c1 }
            r2 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x22c1 }
            if (r3 != 0) goto L_0x208c
            long r2 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x2088 }
            int r5 = (r2 > r30 ? 1 : (r2 == r30 ? 0 : -1))
            int r50 = r5 + 23
            r2 = r40
            int r3 = android.text.TextUtils.indexOf(r2, r2, r1, r1)     // Catch:{ all -> 0x2080 }
            r5 = 52382(0xcc9e, float:7.3403E-41)
            int r5 = r5 - r3
            char r3 = (char) r5     // Catch:{ all -> 0x2080 }
            int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x2080 }
            r6 = 16
            int r5 = r5 >> r6
            int r5 = 1923 - r5
            byte[] r6 = $$a     // Catch:{ all -> 0x2080 }
            int r6 = r6.length     // Catch:{ all -> 0x2080 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x2080 }
            r7 = 5
            int r8 = r6 + -5
            byte r7 = (byte) r8     // Catch:{ all -> 0x2080 }
            r8 = 1
            int r15 = r7 + 1
            byte r9 = (byte) r15     // Catch:{ all -> 0x2080 }
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x2080 }
            k(r6, r7, r9, r10)     // Catch:{ all -> 0x2080 }
            r1 = 0
            r6 = r10[r1]     // Catch:{ all -> 0x2080 }
            r55 = r6
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x2080 }
            java.lang.Class[] r6 = new java.lang.Class[r8]     // Catch:{ all -> 0x2086 }
            r6[r1] = r43     // Catch:{ all -> 0x2086 }
            r53 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r54 = 0
            r51 = r3
            r52 = r5
            r56 = r6
            java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x2080 }
            goto L_0x208e
        L_0x2080:
            r0 = move-exception
        L_0x2081:
            r3 = r0
            r6 = r38
            goto L_0x22c7
        L_0x2086:
            r0 = move-exception
            goto L_0x2081
        L_0x2088:
            r0 = move-exception
            r2 = r40
            goto L_0x2081
        L_0x208c:
            r2 = r40
        L_0x208e:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x22bc }
            r5 = 0
            java.lang.Object r3 = r3.invoke(r5, r4)     // Catch:{ all -> 0x22bc }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x22bc }
            if (r3 == 0) goto L_0x20ed
            java.lang.String r4 = "帒쩫盖ྒ믹⑆傪ﴄ楥闋"
            r1 = 0
            long r5 = android.widget.ExpandableListView.getPackedPositionForGroup(r1)     // Catch:{ Exception -> 0x20d9 }
            r7 = 37987(0x9463, float:5.3231E-41)
            int r8 = (r5 > r30 ? 1 : (r5 == r30 ? 0 : -1))
            int r5 = -r8
            int r5 = -r5
            r6 = r5 & r7
            r5 = r5 | r7
            int r6 = r6 + r5
            r5 = 1
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x20d9 }
            l(r4, r6, r7)     // Catch:{ Exception -> 0x20d9 }
            r1 = 0
            r4 = r7[r1]     // Catch:{ Exception -> 0x20d9 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x20d9 }
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch:{ Exception -> 0x20d9 }
            r13 = 0
        L_0x20bb:
            if (r13 > 0) goto L_0x20db
            r5 = r4[r13]     // Catch:{ Exception -> 0x20d9 }
            boolean r5 = r3.contains(r5)     // Catch:{ Exception -> 0x20d9 }
            if (r5 == 0) goto L_0x20c8
            r5 = 45
            goto L_0x20ca
        L_0x20c8:
            r5 = 21
        L_0x20ca:
            r6 = 45
            if (r5 == r6) goto L_0x20d7
            r5 = 1
            r6 = r13 | 1
            int r6 = r6 << r5
            r7 = r13 ^ 1
            int r13 = r6 - r7
            goto L_0x20bb
        L_0x20d7:
            r13 = 1
            goto L_0x20dc
        L_0x20d9:
            goto L_0x20e8
        L_0x20db:
            r13 = 0
        L_0x20dc:
            if (r13 != 0) goto L_0x20e1
            r3 = 92
            goto L_0x20e3
        L_0x20e1:
            r3 = 8
        L_0x20e3:
            r4 = 92
            if (r3 == r4) goto L_0x20e8
            goto L_0x20ed
        L_0x20e8:
            r6 = r38
        L_0x20ea:
            r13 = 0
            goto L_0x22d4
        L_0x20ed:
            long r3 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ Exception -> 0x229f }
            r5 = -1
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r3 = -r7
            int r3 = ~r3     // Catch:{ Exception -> 0x229f }
            int r3 = 127 - r3
            java.lang.String r4 = ""
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x229f }
            r7 = 0
            m(r7, r7, r3, r4, r6)     // Catch:{ Exception -> 0x229f }
            r1 = 0
            r3 = r6[r1]     // Catch:{ Exception -> 0x229f }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x229f }
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x22b0 }
            r4[r1] = r3     // Catch:{ all -> 0x22b0 }
            r3 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x22b0 }
            if (r5 != 0) goto L_0x2161
            int r3 = android.text.TextUtils.indexOf(r2, r2, r1)     // Catch:{ all -> 0x2159 }
            r5 = 24
            int r50 = r3 + 24
            r3 = 48
            int r5 = android.text.TextUtils.indexOf(r2, r3, r1)     // Catch:{ all -> 0x2159 }
            r3 = 52381(0xcc9d, float:7.3401E-41)
            int r3 = r3 - r5
            char r3 = (char) r3     // Catch:{ all -> 0x2159 }
            int r5 = android.text.TextUtils.indexOf(r2, r2, r1, r1)     // Catch:{ all -> 0x2159 }
            int r5 = 1923 - r5
            byte[] r6 = $$a     // Catch:{ all -> 0x2159 }
            int r6 = r6.length     // Catch:{ all -> 0x2159 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x2159 }
            r7 = 5
            int r8 = r6 + -5
            byte r7 = (byte) r8     // Catch:{ all -> 0x2159 }
            r8 = 1
            int r15 = r7 + 1
            byte r9 = (byte) r15     // Catch:{ all -> 0x2159 }
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x2159 }
            k(r6, r7, r9, r10)     // Catch:{ all -> 0x2159 }
            r1 = 0
            r6 = r10[r1]     // Catch:{ all -> 0x2159 }
            r55 = r6
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x2159 }
            java.lang.Class[] r6 = new java.lang.Class[r8]     // Catch:{ all -> 0x215f }
            r6[r1] = r43     // Catch:{ all -> 0x215f }
            r53 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r54 = 0
            r51 = r3
            r52 = r5
            r56 = r6
            java.lang.Object r5 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x2159 }
            goto L_0x2161
        L_0x2159:
            r0 = move-exception
        L_0x215a:
            r3 = r0
            r6 = r38
            goto L_0x22b4
        L_0x215f:
            r0 = move-exception
            goto L_0x215a
        L_0x2161:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x22b0 }
            r3 = 0
            java.lang.Object r4 = r5.invoke(r3, r4)     // Catch:{ all -> 0x22b0 }
            if (r4 == 0) goto L_0x20e8
            int r3 = j
            r5 = 3
            r6 = r3 | 3
            r7 = 1
            int r6 = r6 << r7
            r3 = r3 ^ r5
            int r6 = r6 - r3
            int r3 = r6 % 128
            f11182i = r3
            r3 = 2
            int r6 = r6 % r3
            if (r6 == 0) goto L_0x2197
            int r3 = android.view.MotionEvent.axisFromString(r2)     // Catch:{ Exception -> 0x20d9 }
            r1 = 0
            int r14 = r1 % r3
            java.lang.String r3 = ""
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x20d9 }
            r5 = 0
            m(r5, r5, r14, r3, r6)     // Catch:{ Exception -> 0x20d9 }
            r3 = r6[r1]     // Catch:{ Exception -> 0x20d9 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x20d9 }
            boolean r3 = r4.equals(r3)     // Catch:{ Exception -> 0x20d9 }
            if (r3 != 0) goto L_0x21b4
        L_0x2195:
            goto L_0x20e8
        L_0x2197:
            int r3 = android.view.MotionEvent.axisFromString(r2)     // Catch:{ Exception -> 0x229f }
            int r3 = -r3
            int r3 = ~r3     // Catch:{ Exception -> 0x229f }
            int r3 = 125 - r3
            java.lang.String r5 = ""
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x229f }
            r6 = 0
            m(r6, r6, r3, r5, r7)     // Catch:{ Exception -> 0x229f }
            r1 = 0
            r3 = r7[r1]     // Catch:{ Exception -> 0x229f }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x229f }
            boolean r3 = r4.equals(r3)     // Catch:{ Exception -> 0x229f }
            if (r3 != 0) goto L_0x21b4
            goto L_0x2195
        L_0x21b4:
            int r3 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ Exception -> 0x229f }
            r4 = 8
            int r3 = r3 >> r4
            int r3 = -r3
            r4 = r3 & 127(0x7f, float:1.78E-43)
            r3 = r3 | 127(0x7f, float:1.78E-43)
            int r4 = r4 + r3
            java.lang.String r3 = ""
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x229f }
            r7 = 0
            m(r7, r7, r4, r3, r6)     // Catch:{ Exception -> 0x229f }
            r1 = 0
            r3 = r6[r1]     // Catch:{ Exception -> 0x229f }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x229f }
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x22a4 }
            r4[r1] = r3     // Catch:{ all -> 0x22a4 }
            r3 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x22a4 }
            if (r5 != 0) goto L_0x222b
            int r3 = android.view.KeyEvent.normalizeMetaState(r1)     // Catch:{ all -> 0x2223 }
            r5 = 24
            int r50 = 24 - r3
            long r5 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x2223 }
            r3 = 52383(0xcc9f, float:7.3404E-41)
            int r7 = (r5 > r30 ? 1 : (r5 == r30 ? 0 : -1))
            int r3 = r3 - r7
            char r3 = (char) r3     // Catch:{ all -> 0x2223 }
            int r5 = android.os.Process.myTid()     // Catch:{ all -> 0x2223 }
            int r5 = r5 >> 22
            int r5 = 1923 - r5
            byte[] r6 = $$a     // Catch:{ all -> 0x2223 }
            int r6 = r6.length     // Catch:{ all -> 0x2223 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x2223 }
            r7 = 5
            int r8 = r6 + -5
            byte r7 = (byte) r8     // Catch:{ all -> 0x2223 }
            r8 = 1
            int r15 = r7 + 1
            byte r9 = (byte) r15     // Catch:{ all -> 0x2223 }
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x2223 }
            k(r6, r7, r9, r10)     // Catch:{ all -> 0x2223 }
            r1 = 0
            r6 = r10[r1]     // Catch:{ all -> 0x2223 }
            r55 = r6
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x2223 }
            java.lang.Class[] r6 = new java.lang.Class[r8]     // Catch:{ all -> 0x2229 }
            r6[r1] = r43     // Catch:{ all -> 0x2229 }
            r53 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r54 = 0
            r51 = r3
            r52 = r5
            r56 = r6
            java.lang.Object r5 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x2223 }
            goto L_0x222b
        L_0x2223:
            r0 = move-exception
        L_0x2224:
            r3 = r0
            r6 = r38
            goto L_0x22a8
        L_0x2229:
            r0 = move-exception
            goto L_0x2224
        L_0x222b:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x22a4 }
            r3 = 0
            java.lang.Object r4 = r5.invoke(r3, r4)     // Catch:{ all -> 0x22a4 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x22a4 }
            if (r4 == 0) goto L_0x20e8
            int r3 = f11182i
            r5 = 1
            int r3 = r3 + r5
            int r3 = r3 % 128
            j = r3
            int r3 = java.lang.Integer.parseInt(r4)     // Catch:{ Exception -> 0x229f }
            if (r3 == 0) goto L_0x20e8
            int r4 = f11182i
            int r4 = r4 + 19
            int r4 = r4 % 128
            j = r4
            int r4 = r3 * -675
            r5 = 115090(0x1c192, float:1.61275E-40)
            r6 = r5 & r4
            r4 = r4 | r5
            int r6 = r6 + r4
            r4 = r11 ^ 170(0xaa, float:2.38E-43)
            r5 = r11 & 170(0xaa, float:2.38E-43)
            r4 = r4 | r5
            int r5 = ~r3
            r4 = r4 | r5
            int r4 = r4 * -676
            int r4 = -r4
            int r4 = -r4
            r7 = r6 & r4
            r4 = r4 | r6
            int r7 = r7 + r4
            r4 = r5 | 170(0xaa, float:2.38E-43)
            int r4 = ~r4
            r6 = r38
            r8 = r6 ^ 170(0xaa, float:2.38E-43)
            r9 = r6 & 170(0xaa, float:2.38E-43)
            r8 = r8 | r9
            int r8 = ~r8
            r9 = r4 ^ r8
            r4 = r4 & r8
            r4 = r4 | r9
            int r4 = r4 * 676
            r8 = r7 & r4
            r4 = r4 | r7
            int r8 = r8 + r4
            int r4 = ~r3
            r7 = -171(0xffffffffffffff55, float:NaN)
            r9 = r7 ^ r4
            r4 = r4 & r7
            r4 = r4 | r9
            int r4 = ~r4
            r7 = r5 ^ r6
            r5 = r5 & r6
            r5 = r5 | r7
            int r5 = ~r5
            r7 = r4 ^ r5
            r4 = r4 & r5
            r4 = r4 | r7
            r5 = r3 ^ 170(0xaa, float:2.38E-43)
            r3 = r3 & 170(0xaa, float:2.38E-43)
            r3 = r3 | r5
            r3 = r3 | r11
            int r3 = ~r3
            r5 = r4 ^ r3
            r3 = r3 & r4
            r3 = r3 | r5
            int r3 = r3 * 676
            int r3 = -r3
            int r3 = -r3
            int r3 = ~r3
            int r8 = r8 - r3
            r3 = 1
            int r13 = r8 + -1
            goto L_0x22d4
        L_0x229f:
            r6 = r38
        L_0x22a1:
            goto L_0x20ea
        L_0x22a4:
            r0 = move-exception
            r6 = r38
            r3 = r0
        L_0x22a8:
            java.lang.Throwable r4 = r3.getCause()     // Catch:{ Exception -> 0x22a1 }
            if (r4 == 0) goto L_0x22af
            throw r4     // Catch:{ Exception -> 0x22a1 }
        L_0x22af:
            throw r3     // Catch:{ Exception -> 0x22a1 }
        L_0x22b0:
            r0 = move-exception
            r6 = r38
            r3 = r0
        L_0x22b4:
            java.lang.Throwable r4 = r3.getCause()     // Catch:{ Exception -> 0x22a1 }
            if (r4 == 0) goto L_0x22bb
            throw r4     // Catch:{ Exception -> 0x22a1 }
        L_0x22bb:
            throw r3     // Catch:{ Exception -> 0x22a1 }
        L_0x22bc:
            r0 = move-exception
            r6 = r38
        L_0x22bf:
            r3 = r0
            goto L_0x22c7
        L_0x22c1:
            r0 = move-exception
            r6 = r38
            r2 = r40
            goto L_0x22bf
        L_0x22c7:
            java.lang.Throwable r4 = r3.getCause()     // Catch:{ Exception -> 0x22a1 }
            if (r4 == 0) goto L_0x22ce
            throw r4     // Catch:{ Exception -> 0x22a1 }
        L_0x22ce:
            throw r3     // Catch:{ Exception -> 0x22a1 }
        L_0x22cf:
            r6 = r38
            r2 = r40
            goto L_0x22a1
        L_0x22d4:
            if (r13 == 0) goto L_0x2341
            r3 = 4
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r3 = 1
            int[] r4 = new int[r3]
            r2[r3] = r4
            int[] r4 = new int[r3]
            r5 = 2
            r2[r5] = r4
            int[] r5 = new int[r3]
            r3 = 3
            r2[r3] = r5
            r3 = r11 ^ r13
            int[] r5 = (int[]) r5
            r1 = 0
            r5[r1] = r11
            int[] r4 = (int[]) r4
            r4[r1] = r3
            r3 = 0
            r2[r1] = r3
            long r3 = android.os.SystemClock.uptimeMillis()
            int r1 = (int) r3
            r3 = 758084496(0x2d2f7390, float:9.973258E-12)
            r4 = r1 | r3
            int r4 = ~r4
            r5 = 504249112(0x1e0e3b18, float:7.529638E-21)
            r4 = r4 | r5
            int r4 = r4 * -668
            r6 = -1398778317(0xffffffffaca05633, float:-4.5570435E-12)
            int r4 = r4 + r6
            r5 = r5 | r1
            int r5 = ~r5
            r3 = r3 | r5
            int r3 = r3 * 1336
            int r3 = r3 + r4
            r4 = 1060076440(0x3f2f7b98, float:0.68547964)
            r1 = r1 | r4
            r4 = 668(0x29c, float:9.36E-43)
            r5 = 16
            int r1 = android.support.v4.media.session.h.k(r1, r4, r3, r5)
            int r1 = -r1
            int r1 = -r1
            int r1 = ~r1
            r3 = -445850042(0xffffffffe56cde46, float:-6.991117E22)
            int r3 = r3 - r1
            r1 = 13
            int r1 = r3 << 13
            int r4 = ~r1
            r4 = r4 & r3
            int r3 = ~r3
            r1 = r1 & r3
            r1 = r1 | r4
            int r3 = r1 >>> 17
            r1 = r1 ^ r3
            r3 = 5
            int r3 = r1 << 5
            int r4 = ~r3
            r4 = r4 & r1
            int r1 = ~r1
            r1 = r1 & r3
            r1 = r1 | r4
            r3 = 1
            r3 = r2[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r1
            return r2
        L_0x2341:
            r3 = 1
            r4 = 0
            long r7 = android.os.Process.getElapsedCpuTime()
            java.lang.String r1 = ""
            int r5 = (r7 > r30 ? 1 : (r7 == r30 ? 0 : -1))
            int r5 = -r5
            int r5 = ~r5
            int r5 = 127 - r5
            java.lang.Object[] r7 = new java.lang.Object[r3]
            r8 = 0
            m(r8, r8, r5, r1, r7)
            r1 = r7[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x0051 }
            r5[r4] = r1     // Catch:{ all -> 0x0051 }
            r3 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0051 }
            if (r3 != 0) goto L_0x23ad
            int r3 = android.widget.ExpandableListView.getPackedPositionGroup(r30)     // Catch:{ all -> 0x0051 }
            r4 = 24
            int r50 = 24 - r3
            int r3 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0051 }
            r4 = 16
            int r3 = r3 >> r4
            r4 = 52382(0xcc9e, float:7.3403E-41)
            int r4 = r4 - r3
            char r3 = (char) r4     // Catch:{ all -> 0x0051 }
            int r4 = android.os.Process.myPid()     // Catch:{ all -> 0x0051 }
            int r4 = r4 >> 22
            int r4 = 1923 - r4
            byte[] r7 = $$a     // Catch:{ all -> 0x0051 }
            int r7 = r7.length     // Catch:{ all -> 0x0051 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x0051 }
            r8 = 5
            int r9 = r7 + -5
            byte r8 = (byte) r9     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r15 = r8 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r7, r8, r10, r12)     // Catch:{ all -> 0x0051 }
            r1 = 0
            r7 = r12[r1]     // Catch:{ all -> 0x0051 }
            r55 = r7
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ all -> 0x0051 }
            r7[r1] = r43     // Catch:{ all -> 0x0051 }
            r53 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r54 = 0
            r51 = r3
            r52 = r4
            r56 = r7
            java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x23ad:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r3 = r3.invoke(r4, r5)     // Catch:{ all -> 0x0051 }
            if (r3 == 0) goto L_0x285a
            int r4 = f11182i
            r5 = r4 | 61
            r7 = 1
            int r5 = r5 << r7
            r4 = r4 ^ 61
            int r5 = r5 - r4
            int r5 = r5 % 128
            j = r5
            int r4 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r4 = (byte) r4
            int r5 = com.facetec.sdk.rk.a()
            int r7 = r4 * 302
            r8 = 22906764(0x15d878c, float:4.068854E-38)
            r9 = r7 ^ r8
            r7 = r7 & r8
            r8 = 1
            int r7 = r7 << r8
            int r9 = r9 + r7
            int r7 = ~r4
            int r8 = ~r5
            r10 = r7 | r8
            int r10 = ~r10
            r12 = 37988(0x9464, float:5.3233E-41)
            r13 = r10 ^ r12
            r10 = r10 & r12
            r10 = r10 | r13
            int r10 = r10 * -602
            r13 = r9 & r10
            r9 = r9 | r10
            int r13 = r13 + r9
            int r9 = ~r4
            r10 = -37989(0xffffffffffff6b9b, float:NaN)
            r14 = r9 ^ r10
            r9 = r9 & r10
            r9 = r9 | r14
            int r9 = ~r9
            r10 = r7 ^ r5
            r7 = r7 & r5
            r7 = r7 | r10
            int r7 = ~r7
            r7 = r7 | r9
            int r5 = ~r5
            r9 = r5 ^ r4
            r4 = r4 & r5
            r4 = r4 | r9
            r5 = r4 ^ r12
            r4 = r4 & r12
            r4 = r4 | r5
            int r4 = ~r4
            r5 = r7 ^ r4
            r4 = r4 & r7
            r4 = r4 | r5
            int r4 = r4 * -301
            int r4 = -r4
            int r4 = -r4
            r5 = r13 | r4
            r7 = 1
            int r5 = r5 << r7
            r4 = r4 ^ r13
            int r5 = r5 - r4
            r4 = r8 ^ r12
            r8 = r8 & r12
            r4 = r4 | r8
            int r4 = ~r4
            int r4 = r4 * 301
            r8 = r5 ^ r4
            r4 = r4 & r5
            int r4 = r4 << r7
            int r8 = r8 + r4
            java.lang.Object[] r4 = new java.lang.Object[r7]
            java.lang.String r5 = "帒쩫盖ྒ믹⑆傪ﴄ楥闋"
            l(r5, r8, r4)
            r1 = 0
            r4 = r4[r1]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r5 = 2
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x0051 }
            r8[r7] = r4     // Catch:{ all -> 0x0051 }
            r8[r1] = r3     // Catch:{ all -> 0x0051 }
            r3 = 1111658202(0x42428eda, float:48.639503)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0051 }
            if (r3 != 0) goto L_0x2481
            long r3 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0051 }
            int r5 = (r3 > r30 ? 1 : (r3 == r30 ? 0 : -1))
            int r50 = 25 - r5
            r3 = 48
            int r4 = android.text.TextUtils.indexOf(r2, r3)     // Catch:{ all -> 0x0051 }
            r3 = 1
            int r4 = r4 + r3
            char r4 = (char) r4     // Catch:{ all -> 0x0051 }
            long r9 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0051 }
            int r5 = (r9 > r30 ? 1 : (r9 == r30 ? 0 : -1))
            int r5 = r5 + 830
            r1 = 0
            byte r7 = (byte) r1     // Catch:{ all -> 0x0051 }
            int r9 = r7 + -1
            byte r9 = (byte) r9     // Catch:{ all -> 0x0051 }
            int r15 = r9 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r3]     // Catch:{ all -> 0x0051 }
            k(r7, r9, r10, r12)     // Catch:{ all -> 0x0051 }
            r3 = r12[r1]     // Catch:{ all -> 0x0051 }
            r55 = r3
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            r3 = 2
            java.lang.Class[] r7 = new java.lang.Class[r3]     // Catch:{ all -> 0x0051 }
            r7[r1] = r43     // Catch:{ all -> 0x0051 }
            java.lang.Class<java.lang.String[]> r3 = java.lang.String[].class
            r9 = 1
            r7[r9] = r3     // Catch:{ all -> 0x0051 }
            r53 = -1831220492(0xffffffff92d9caf4, float:-1.3744657E-27)
            r54 = 0
            r51 = r4
            r52 = r5
            r56 = r7
            java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x2481:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r3 = r3.invoke(r4, r8)     // Catch:{ all -> 0x0051 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0051 }
            long r3 = r3.longValue()     // Catch:{ all -> 0x0051 }
            r5 = 1492521353(0x58f61189, float:2.16444139E15)
            long r7 = (long) r5
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            int r5 = r5.getPriority()
            r9 = -958(0xfffffffffffffc42, float:NaN)
            long r9 = (long) r9
            long r12 = r9 * r7
            long r9 = r9 * r3
            long r9 = r9 + r12
            r12 = 959(0x3bf, float:1.344E-42)
            long r12 = (long) r12
            long r14 = r3 ^ r41
            r40 = r2
            long r1 = (long) r5
            long r50 = r1 ^ r41
            long r52 = r14 | r50
            long r52 = r52 ^ r41
            long r54 = r7 ^ r41
            long r56 = r54 | r1
            long r56 = r56 ^ r41
            long r52 = r52 | r56
            long r56 = r50 | r7
            long r56 = r56 ^ r41
            long r52 = r52 | r56
            long r52 = r52 * r12
            long r52 = r52 + r9
            r5 = -959(0xfffffffffffffc41, float:NaN)
            long r9 = (long) r5
            long r3 = r3 | r7
            long r3 = r3 ^ r41
            long r9 = r9 * r3
            long r9 = r9 + r52
            long r3 = r54 | r50
            long r3 = r3 ^ r41
            long r14 = r14 | r1
            long r14 = r14 ^ r41
            long r3 = r3 | r14
            long r1 = r1 | r7
            long r1 = r1 ^ r41
            long r1 = r1 | r3
            long r12 = r12 * r1
            long r12 = r12 + r9
            r1 = -2045607710(0xffffffff861280e2, float:-2.7554236E-35)
            long r1 = (long) r1
            long r12 = r12 + r1
            r1 = 32
            long r2 = r12 >> r1
            int r1 = (int) r2
            r2 = 1300206105(0x4d7f9219, float:2.67985296E8)
            r2 = r2 | r11
            int r2 = ~r2
            r3 = 1163219336(0x45555188, float:3413.0957)
            r3 = r3 | r2
            int r3 = r3 * -658
            r4 = -1974629830(0xffffffff8a4d8a3a, float:-9.8963885E-33)
            int r3 = r3 + r4
            r4 = 16768(0x4180, float:2.3497E-41)
            r2 = r2 | r4
            int r2 = r2 * 658
            int r2 = r2 + r3
            r1 = r1 & r2
            int r2 = (int) r12
            int r3 = android.os.Process.myPid()
            int r3 = ~r3
            r4 = -139744779(0xfffffffff7aba9f5, float:-6.963515E33)
            r4 = r4 | r3
            int r4 = ~r4
            r5 = -1297481632(0xffffffffb2aa0060, float:-1.9790775E-8)
            r4 = r4 | r5
            int r4 = r4 * -828
            r5 = -1754753727(0xffffffff97689541, float:-7.515163E-25)
            int r4 = r4 + r5
            r5 = -139744779(0xfffffffff7aba9f5, float:-6.963515E33)
            r3 = r3 | r5
            r5 = -828(0xfffffffffffffcc4, float:NaN)
            r7 = -255440808(0xfffffffff0c64858, float:-4.9092392E29)
            int r3 = android.support.v4.media.session.h.k(r3, r5, r4, r7)
            r2 = r2 & r3
            r3 = r1 ^ r2
            r1 = r1 & r2
            r1 = r1 | r3
            r2 = 1
            if (r1 == r2) goto L_0x2855
            r1 = 33851(0x843b, float:4.7435E-41)
            r3 = 0
            int r4 = android.view.View.resolveSizeAndState(r3, r3, r3)
            int r1 = r1 - r4
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.String r2 = "幞?噦튴仼쭹䝿쎃翊瑓"
            l(r2, r1, r4)
            r1 = r4[r3]
            r50 = r1
            java.lang.String r50 = (java.lang.String) r50
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r30)
            int r1 = -r1
            int r3 = r1 * 860
            r4 = -108966(0xfffffffffffe565a, float:NaN)
            r5 = r3 & r4
            r3 = r3 | r4
            int r5 = r5 + r3
            r3 = r1 ^ r11
            r4 = r1 & r11
            r3 = r3 | r4
            int r3 = r3 * -859
            int r3 = ~r3
            int r5 = r5 - r3
            r3 = 1
            int r5 = r5 - r3
            int r3 = ~r11
            r4 = r3 ^ r1
            r7 = r3 & r1
            r4 = r4 | r7
            int r4 = ~r4
            int r7 = ~r1
            r8 = -128(0xffffffffffffff80, float:NaN)
            r9 = r7 ^ -128(0xffffffffffffff80, float:NaN)
            r7 = r7 & r8
            r7 = r7 | r9
            r8 = r7 ^ r11
            r7 = r7 & r11
            r7 = r7 | r8
            int r7 = ~r7
            r8 = r4 ^ r7
            r4 = r4 & r7
            r4 = r4 | r8
            int r4 = r4 * 859
            int r4 = r4 + r5
            r5 = -128(0xffffffffffffff80, float:NaN)
            r7 = r5 ^ r6
            r8 = r5 & r6
            r7 = r7 | r8
            int r7 = ~r7
            r1 = r1 | r5
            int r1 = ~r1
            r1 = r1 | r7
            int r1 = r1 * 859
            int r1 = -r1
            int r1 = -r1
            r5 = r4 ^ r1
            r1 = r1 & r4
            r4 = 1
            int r1 = r1 << r4
            int r5 = r5 + r1
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r7 = ""
            r8 = 0
            m(r8, r8, r5, r7, r1)
            r2 = 0
            r1 = r1[r2]
            r51 = r1
            java.lang.String r51 = (java.lang.String) r51
            r1 = r40
            int r5 = android.text.TextUtils.indexOf(r1, r1, r2, r2)
            r7 = r5 | 127(0x7f, float:1.78E-43)
            int r7 = r7 << r4
            r5 = r5 ^ 127(0x7f, float:1.78E-43)
            int r7 = r7 - r5
            java.lang.Object[] r5 = new java.lang.Object[r4]
            java.lang.String r9 = ""
            m(r8, r8, r7, r9, r5)
            r5 = r5[r2]
            r52 = r5
            java.lang.String r52 = (java.lang.String) r52
            int r5 = android.view.View.resolveSizeAndState(r2, r2, r2)
            int r5 = r5 + 127
            java.lang.Object[] r7 = new java.lang.Object[r4]
            java.lang.String r4 = ""
            m(r8, r8, r5, r4, r7)
            r4 = r7[r2]
            r53 = r4
            java.lang.String r53 = (java.lang.String) r53
            long r4 = android.view.ViewConfiguration.getZoomControlsTimeout()
            java.lang.String r8 = ""
            java.lang.String r9 = ""
            java.lang.String r10 = "幞㒅謆憗䪷ℶ럯ਫ睙춓ꁃ㛋赺援䳧⍩똑೒"
            java.lang.String r12 = "幞拓➪굁渁㋺뢊経㹴싲蟟䢅൱칡"
            java.lang.String r13 = ""
            java.lang.String r14 = ""
            java.lang.String r15 = "幞塽勰䵨䞺繎磎獐涖"
            java.lang.String r2 = ""
            int r7 = (r4 > r30 ? 1 : (r4 == r30 ? 0 : -1))
            int r4 = r7 * -405
            r5 = 51282(0xc852, float:7.1861E-41)
            int r4 = r4 + r5
            r5 = -127(0xffffffffffffff81, float:NaN)
            r5 = r5 | r11
            int r5 = ~r5
            r38 = r6 ^ r7
            r44 = r6 & r7
            r38 = r38 | r44
            r44 = r38 ^ 126(0x7e, float:1.77E-43)
            r38 = r38 & 126(0x7e, float:1.77E-43)
            r54 = r2
            r2 = r44 | r38
            int r2 = ~r2
            r38 = r5 ^ r2
            r2 = r2 & r5
            r2 = r38 | r2
            int r2 = r2 * -406
            r5 = r4 | r2
            r20 = 1
            int r5 = r5 << 1
            r2 = r2 ^ r4
            int r5 = r5 - r2
            r2 = -127(0xffffffffffffff81, float:NaN)
            r4 = r2 ^ r6
            r2 = r2 & r6
            r2 = r2 | r4
            r2 = r2 | r7
            int r2 = ~r2
            int r2 = r2 * -406
            int r2 = -r2
            int r2 = -r2
            r4 = r5 | r2
            r20 = 1
            int r4 = r4 << 1
            r2 = r2 ^ r5
            int r4 = r4 - r2
            int r2 = ~r7
            r5 = r2 ^ r11
            r2 = r2 & r11
            r2 = r2 | r5
            int r2 = ~r2
            r5 = r6 ^ 126(0x7e, float:1.77E-43)
            r7 = r6 & 126(0x7e, float:1.77E-43)
            r5 = r5 | r7
            int r5 = ~r5
            r7 = r2 ^ r5
            r2 = r2 & r5
            r2 = r2 | r7
            int r2 = r2 * 406
            int r2 = -r2
            int r2 = -r2
            r5 = r4 | r2
            r7 = 1
            int r5 = r5 << r7
            r2 = r2 ^ r4
            int r5 = r5 - r2
            java.lang.Object[] r2 = new java.lang.Object[r7]
            r4 = 0
            m(r4, r4, r5, r8, r2)
            r5 = 0
            r2 = r2[r5]
            java.lang.String r2 = (java.lang.String) r2
            int r8 = android.view.ViewConfiguration.getJumpTapTimeout()
            r19 = 16
            int r8 = r8 >> 16
            r20 = r8 & 127(0x7f, float:1.78E-43)
            r8 = r8 | 127(0x7f, float:1.78E-43)
            int r8 = r20 + r8
            r38 = r6
            java.lang.Object[] r6 = new java.lang.Object[r7]
            m(r4, r4, r8, r9, r6)
            r4 = r6[r5]
            r55 = r4
            java.lang.String r55 = (java.lang.String) r55
            int r4 = android.graphics.Color.blue(r5)
            int r4 = ~r4
            int r4 = 27270 - r4
            java.lang.Object[] r6 = new java.lang.Object[r7]
            l(r10, r4, r6)
            r4 = r6[r5]
            r56 = r4
            java.lang.String r56 = (java.lang.String) r56
            int r4 = android.view.KeyEvent.normalizeMetaState(r5)
            int r4 = -r4
            r6 = r4 & 15569(0x3cd1, float:2.1817E-41)
            r4 = r4 | 15569(0x3cd1, float:2.1817E-41)
            int r6 = r6 + r4
            java.lang.Object[] r4 = new java.lang.Object[r7]
            l(r12, r6, r4)
            r4 = r4[r5]
            r57 = r4
            java.lang.String r57 = (java.lang.String) r57
            int r4 = android.text.TextUtils.indexOf(r1, r1, r5, r5)
            int r6 = r4 * -523
            r7 = -33401(0xffffffffffff7d87, float:NaN)
            int r6 = r6 - r7
            int r7 = ~r4
            r8 = r7 ^ 127(0x7f, float:1.78E-43)
            r7 = r7 & 127(0x7f, float:1.78E-43)
            r7 = r7 | r8
            int r7 = ~r7
            r8 = -128(0xffffffffffffff80, float:NaN)
            r9 = r8 ^ r4
            r10 = r8 & r4
            r9 = r9 | r10
            int r9 = ~r9
            r10 = r7 ^ r9
            r7 = r7 & r9
            r7 = r7 | r10
            r9 = r8 ^ r11
            r10 = r8 & r11
            r8 = r9 | r10
            int r8 = ~r8
            r9 = r7 ^ r8
            r7 = r7 & r8
            r7 = r7 | r9
            r8 = 262(0x106, float:3.67E-43)
            int r7 = r7 * 262
            int r7 = -r7
            int r7 = -r7
            r8 = r6 | r7
            r9 = 1
            int r8 = r8 << r9
            r6 = r6 ^ r7
            int r8 = r8 - r6
            r6 = -128(0xffffffffffffff80, float:NaN)
            r7 = r6 ^ r4
            r10 = r6 & r4
            r7 = r7 | r10
            int r7 = ~r7
            int r7 = r7 * -786
            r10 = r8 | r7
            int r10 = r10 << r9
            r7 = r7 ^ r8
            int r10 = r10 - r7
            r7 = r6 ^ r3
            r3 = r3 & r6
            r3 = r3 | r7
            int r3 = ~r3
            int r7 = ~r4
            r8 = r7 ^ 127(0x7f, float:1.78E-43)
            r7 = r7 & 127(0x7f, float:1.78E-43)
            r7 = r7 | r8
            int r7 = ~r7
            r8 = r3 ^ r7
            r3 = r3 & r7
            r3 = r3 | r8
            r4 = r4 | r6
            int r4 = ~r4
            r6 = r3 ^ r4
            r3 = r3 & r4
            r3 = r3 | r6
            r4 = 262(0x106, float:3.67E-43)
            int r3 = r3 * 262
            int r3 = -r3
            int r3 = -r3
            int r3 = ~r3
            int r10 = r10 - r3
            r3 = 1
            int r10 = r10 - r3
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r6 = 0
            m(r6, r6, r10, r13, r4)
            r5 = 0
            r4 = r4[r5]
            r58 = r4
            java.lang.String r58 = (java.lang.String) r58
            int r4 = android.view.KeyEvent.keyCodeFromString(r1)
            r7 = r4 & 127(0x7f, float:1.78E-43)
            r4 = r4 | 127(0x7f, float:1.78E-43)
            int r7 = r7 + r4
            java.lang.Object[] r4 = new java.lang.Object[r3]
            m(r6, r6, r7, r14, r4)
            r4 = r4[r5]
            r59 = r4
            java.lang.String r59 = (java.lang.String) r59
            int r4 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r4 = (byte) r4
            int r4 = ~r4
            int r4 = 1657 - r4
            java.lang.Object[] r6 = new java.lang.Object[r3]
            l(r15, r4, r6)
            r4 = r6[r5]
            r60 = r4
            java.lang.String r60 = (java.lang.String) r60
            int r4 = android.text.TextUtils.getOffsetBefore(r1, r5)
            int r4 = -r4
            r6 = r4 | 127(0x7f, float:1.78E-43)
            int r6 = r6 << r3
            r4 = r4 ^ 127(0x7f, float:1.78E-43)
            int r6 = r6 - r4
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r7 = r54
            r3 = 0
            m(r3, r3, r6, r7, r4)
            r3 = r4[r5]
            r61 = r3
            java.lang.String r61 = (java.lang.String) r61
            r54 = r2
            java.lang.String[] r2 = new java.lang.String[]{r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61}
            r13 = 0
        L_0x272e:
            r3 = 12
            if (r13 >= r3) goto L_0x285d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r5 = r2[r13]
            r3.append(r5)
            int r5 = android.view.ViewConfiguration.getWindowTouchSlop()
            r6 = 8
            int r5 = r5 >> r6
            int r5 = 127 - r5
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]
            java.lang.String r8 = ""
            r9 = 0
            m(r9, r9, r5, r8, r7)
            r4 = 0
            r5 = r7[r4]
            java.lang.String r5 = (java.lang.String) r5
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x0051 }
            r5[r4] = r3     // Catch:{ all -> 0x0051 }
            r3 = 649460466(0x26b5faf2, float:1.2627417E-15)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0051 }
            if (r3 != 0) goto L_0x27a5
            int r3 = android.text.TextUtils.getOffsetAfter(r1, r4)     // Catch:{ all -> 0x0051 }
            int r50 = 23 - r3
            int r3 = android.os.Process.getGidForName(r1)     // Catch:{ all -> 0x0051 }
            int r3 = 24218 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x0051 }
            int r6 = android.widget.ExpandableListView.getPackedPositionType(r30)     // Catch:{ all -> 0x0051 }
            int r6 = r6 + 2019
            int r7 = $$b     // Catch:{ all -> 0x0051 }
            r8 = 3
            r7 = r7 & r8
            byte r7 = (byte) r7     // Catch:{ all -> 0x0051 }
            int r9 = r7 + -3
            byte r8 = (byte) r9     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r15 = r8 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r7, r8, r10, r12)     // Catch:{ all -> 0x0051 }
            r4 = 0
            r7 = r12[r4]     // Catch:{ all -> 0x0051 }
            r55 = r7
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ all -> 0x0051 }
            r7[r4] = r43     // Catch:{ all -> 0x0051 }
            r53 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
            r54 = 0
            r51 = r3
            r52 = r6
            r56 = r7
            java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x27a5:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0051 }
            r6 = 0
            java.lang.Object r3 = r3.invoke(r6, r5)     // Catch:{ all -> 0x0051 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0051 }
            long r5 = r3.longValue()     // Catch:{ all -> 0x0051 }
            r3 = -25628201(0xfffffffffe78f1d7, float:-8.272606E37)
            long r7 = (long) r3
            r3 = -523(0xfffffffffffffdf5, float:NaN)
            long r9 = (long) r3
            long r9 = r9 * r7
            r3 = 263(0x107, float:3.69E-43)
            long r14 = (long) r3
            long r14 = r14 * r5
            long r14 = r14 + r9
            r3 = 262(0x106, float:3.67E-43)
            long r9 = (long) r3
            long r50 = r7 ^ r41
            long r50 = r50 | r5
            long r50 = r50 ^ r41
            long r5 = r5 ^ r41
            long r7 = r7 | r5
            long r7 = r7 ^ r41
            long r52 = r50 | r7
            long r54 = r5 | r27
            long r54 = r54 ^ r41
            long r52 = r52 | r54
            long r52 = r52 * r9
            long r52 = r52 + r14
            r3 = -786(0xfffffffffffffcee, float:NaN)
            long r14 = (long) r3
            long r14 = r14 * r7
            long r14 = r14 + r52
            long r5 = r5 | r48
            long r5 = r5 ^ r41
            long r5 = r5 | r50
            long r5 = r5 | r7
            long r9 = r9 * r5
            long r9 = r9 + r14
            r3 = -840872779(0xffffffffcde14cb5, float:-4.72487584E8)
            long r5 = (long) r3
            long r9 = r9 + r5
            r3 = 32
            long r5 = r9 >> r3
            int r3 = (int) r5
            r5 = 1098972141(0x4180fbed, float:16.12301)
            r6 = r5 | r38
            int r6 = ~r6
            r7 = -1758768744(0xffffffff972b5198, float:-5.5356066E-25)
            r8 = r7 | r11
            int r8 = ~r8
            r6 = r6 | r8
            int r6 = r6 * 959
            r8 = 52478563(0x320c263, float:4.724292E-37)
            int r6 = r6 + r8
            r5 = r5 | r11
            int r5 = ~r5
            r7 = r38 | r7
            int r7 = ~r7
            r5 = r5 | r7
            int r5 = r5 * 959
            int r5 = r5 + r6
            r3 = r3 & r5
            int r5 = (int) r9
            long r6 = android.os.SystemClock.elapsedRealtime()
            int r7 = (int) r6
            int r6 = ~r7
            r8 = -469585161(0xffffffffe402b2f7, float:-9.64389E21)
            r8 = r8 | r6
            int r8 = ~r8
            r9 = 296026112(0x11a50000, float:2.603241E-28)
            r8 = r8 | r9
            r9 = -1906811571(0xffffffff8e585d4d, float:-2.6668978E-30)
            r9 = r9 | r6
            int r9 = ~r9
            r8 = r8 | r9
            r9 = 2080370618(0x7bffefba, float:2.6577959E36)
            r7 = r7 | r9
            int r7 = ~r7
            r7 = r7 | r8
            int r7 = r7 * 590
            r9 = 477506383(0x1c762b4f, float:8.1450547E-22)
            int r7 = r7 + r9
            int r8 = r8 * -1180
            int r8 = r8 + r7
            r7 = 1906811570(0x71a7a2b2, float:1.6601819E30)
            r7 = r7 | r6
            int r7 = ~r7
            r9 = 469585160(0x1bfd4d08, float:4.190512E-22)
            r6 = r6 | r9
            int r6 = ~r6
            r6 = r6 | r7
            int r6 = r6 * 590
            int r6 = r6 + r8
            r5 = r5 & r6
            r3 = r3 | r5
            if (r3 == 0) goto L_0x284c
            int r13 = r13 + 110
            goto L_0x285e
        L_0x284c:
            r3 = 1
            r5 = r13 & 1
            r6 = r13 | 1
            int r13 = r5 + r6
            goto L_0x272e
        L_0x2855:
            r38 = r6
            r1 = r40
            goto L_0x285d
        L_0x285a:
            r1 = r2
            r38 = r6
        L_0x285d:
            r13 = 0
        L_0x285e:
            if (r13 == 0) goto L_0x28df
            r2 = 4
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r5 = new int[r2]
            r6 = 2
            r1[r6] = r5
            int[] r6 = new int[r2]
            r2 = 3
            r1[r2] = r6
            r2 = r11 & r13
            int r2 = ~r2
            r7 = r11 | r13
            r2 = r2 & r7
            int[] r6 = (int[]) r6
            r4 = 0
            r6[r4] = r11
            int[] r5 = (int[]) r5
            r5[r4] = r2
            r2 = 0
            r1[r4] = r2
            r2 = -19070993(0xfffffffffedcffef, float:-1.4687952E38)
            r2 = r2 | r38
            int r2 = r2 * -369
            r4 = -570188802(0xffffffffde039bfe, float:-2.37086318E18)
            int r2 = r2 + r4
            r4 = -876886441(0xffffffffcbbbc657, float:-2.4612014E7)
            r4 = r4 | r38
            int r4 = ~r4
            r5 = -623051057(0xffffffffdadcfecf, float:-3.11023299E16)
            r4 = r4 | r5
            int r4 = r4 * -369
            int r4 = r4 + r2
            r2 = 876886440(0x344439a8, float:1.8274898E-7)
            r2 = r2 | r11
            int r2 = ~r2
            r5 = -895957433(0xffffffffca98c647, float:-5006115.5)
            r2 = r2 | r5
            r5 = -603980065(0xffffffffdbfffedf, float:-1.44112706E17)
            r5 = r38 | r5
            int r5 = ~r5
            r2 = r2 | r5
            int r2 = r2 * 369
            int r2 = r2 + r4
            r4 = 16
            r5 = r2 | 16
            r6 = 1
            int r5 = r5 << r6
            r2 = r2 ^ r4
            int r5 = r5 - r2
            int r2 = -r5
            int r2 = -r2
            r4 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            r5 = r2 ^ r4
            r2 = r2 & r4
            int r2 = r2 << r6
            int r5 = r5 + r2
            r2 = 13
            int r2 = r5 << 13
            int r4 = ~r2
            r4 = r4 & r5
            int r5 = ~r5
            r2 = r2 & r5
            r2 = r2 | r4
            int r4 = r2 >>> 17
            r5 = r2 & r4
            int r5 = ~r5
            r2 = r2 | r4
            r2 = r2 & r5
            r4 = 5
            int r4 = r2 << 5
            int r5 = ~r4
            r5 = r5 & r2
            int r2 = ~r2
            r2 = r2 & r4
            r2 = r2 | r5
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x28df:
            r2 = 1
            r4 = 0
            long[] r3 = new long[r2]
            r5 = 472001035(0x1c222a0b, double:2.33199496E-315)
            r3[r4] = r5
            int r5 = android.os.Process.myPid()
            int r5 = r5 >> 22
            int r5 = 127 - r5
            java.lang.Object[] r6 = new java.lang.Object[r2]
            java.lang.String r2 = ""
            r7 = 0
            m(r7, r7, r5, r2, r6)
            r2 = r6[r4]
            java.lang.String r2 = (java.lang.String) r2
            r5 = 4
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0051 }
            r5 = 3
            r6[r5] = r3     // Catch:{ all -> 0x0051 }
            r7 = 1073741823(0x3fffffff, double:5.304989472E-315)
            java.lang.Long r5 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0051 }
            r7 = 2
            r6[r7] = r5     // Catch:{ all -> 0x0051 }
            r5 = 5
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0051 }
            r5 = 1
            r6[r5] = r7     // Catch:{ all -> 0x0051 }
            r4 = 0
            r6[r4] = r2     // Catch:{ all -> 0x0051 }
            r2 = 1378049443(0x52235da3, float:1.75412658E11)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0051 }
            if (r2 != 0) goto L_0x2975
            int r2 = android.os.Process.myPid()     // Catch:{ all -> 0x0051 }
            int r2 = r2 >> 22
            r5 = 24
            int r50 = 24 - r2
            int r2 = android.view.View.MeasureSpec.getMode(r4)     // Catch:{ all -> 0x0051 }
            r5 = 34240(0x85c0, float:4.798E-41)
            int r2 = r2 + r5
            char r2 = (char) r2     // Catch:{ all -> 0x0051 }
            long r7 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0051 }
            r9 = -1
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            int r5 = r5 + 664
            r7 = 3
            byte r8 = (byte) r7     // Catch:{ all -> 0x0051 }
            int r7 = r8 + -4
            byte r7 = (byte) r7     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r15 = r7 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r8, r7, r10, r12)     // Catch:{ all -> 0x0051 }
            r4 = 0
            r7 = r12[r4]     // Catch:{ all -> 0x0051 }
            r55 = r7
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            r7 = 4
            java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch:{ all -> 0x0051 }
            r7[r4] = r43     // Catch:{ all -> 0x0051 }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0051 }
            r9 = 1
            r7[r9] = r8     // Catch:{ all -> 0x0051 }
            java.lang.Class r8 = java.lang.Long.TYPE     // Catch:{ all -> 0x0051 }
            r9 = 2
            r7[r9] = r8     // Catch:{ all -> 0x0051 }
            java.lang.Class<long[]> r8 = long[].class
            r9 = 3
            r7[r9] = r8     // Catch:{ all -> 0x0051 }
            r53 = -2101864051(0xffffffff82b8198d, float:-2.7051035E-37)
            r54 = 0
            r51 = r2
            r52 = r5
            r56 = r7
            java.lang.Object r2 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x2975:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0051 }
            r5 = 0
            java.lang.Object r2 = r2.invoke(r5, r6)     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0051 }
            long r5 = r2.longValue()     // Catch:{ all -> 0x0051 }
            r2 = 604065325(0x24014e2d, float:2.8038634E-17)
            long r7 = (long) r2
            r2 = 881(0x371, float:1.235E-42)
            long r9 = (long) r2
            long r12 = r9 * r7
            long r9 = r9 * r5
            long r9 = r9 + r12
            r2 = -880(0xfffffffffffffc90, float:NaN)
            long r12 = (long) r2
            long r14 = r7 ^ r41
            long r50 = r5 ^ r41
            long r52 = r14 | r50
            long r52 = r52 ^ r41
            long r54 = r14 | r27
            long r54 = r54 ^ r41
            long r52 = r52 | r54
            long r50 = r50 | r27
            long r50 = r50 ^ r41
            long r50 = r52 | r50
            long r50 = r50 * r12
            long r50 = r50 + r9
            long r9 = r14 | r48
            long r9 = r9 ^ r41
            long r5 = r5 | r9
            long r7 = r7 | r27
            long r7 = r7 ^ r41
            long r5 = r5 | r7
            long r12 = r12 * r5
            long r12 = r12 + r50
            r2 = 880(0x370, float:1.233E-42)
            long r5 = (long) r2
            long r5 = r5 * r7
            long r5 = r5 + r12
            r2 = 743833951(0x2c56015f, float:3.041199E-12)
            long r7 = (long) r2
            long r5 = r5 + r7
            r2 = 32
            long r7 = r5 >> r2
            int r2 = (int) r7
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            int r7 = r7.getPriority()
            int r7 = ~r7
            r8 = -2014448449(0xffffffff87edf4bf, float:-3.5803645E-34)
            r9 = r7 | r8
            int r9 = ~r9
            r10 = 805440256(0x30020b00, float:4.7309356E-10)
            r9 = r9 | r10
            int r9 = r9 * -160
            r10 = 1647853130(0x62383e4a, float:8.496723E20)
            int r9 = r9 + r10
            r10 = 843292436(0x32439f14, float:1.1386664E-8)
            r7 = r7 | r10
            int r7 = ~r7
            r7 = r7 | r8
            int r7 = r7 * 160
            int r7 = r7 + r9
            r2 = r2 & r7
            int r6 = (int) r5
            r5 = -67108865(0xfffffffffbffffff, float:-2.6584558E36)
            r5 = r38 | r5
            int r5 = ~r5
            r7 = -1487577677(0xffffffffa7555db3, float:-2.9610482E-15)
            r7 = r7 | r11
            int r7 = ~r7
            r5 = r5 | r7
            int r5 = r5 * -302
            r7 = 1039894599(0x3dfb8847, float:0.12281852)
            int r5 = r5 + r7
            r7 = -67108865(0xfffffffffbffffff, float:-2.6584558E36)
            r7 = r7 | r11
            int r7 = ~r7
            int r7 = r7 * -604
            int r7 = r7 + r5
            r5 = -1554686541(0xffffffffa3555db3, float:-1.1566595E-17)
            r5 = r5 | r11
            int r5 = ~r5
            r8 = -1605037807(0xffffffffa0551111, float:-1.8047449E-19)
            r5 = r5 | r8
            int r5 = r5 * 302
            int r5 = r5 + r7
            r5 = r5 & r6
            r6 = r2 ^ r5
            r2 = r2 & r5
            r2 = r2 | r6
            if (r2 == 0) goto L_0x2a27
            int r2 = j
            r3 = r2 & 15
            r2 = r2 | 15
            int r3 = r3 + r2
            int r3 = r3 % 128
            f11182i = r3
            r13 = 240(0xf0, float:3.36E-43)
            goto L_0x2bde
        L_0x2a27:
            int r2 = android.os.Build.VERSION.SDK_INT
            r5 = 24
            if (r2 < r5) goto L_0x2a30
        L_0x2a2d:
            r13 = 0
            goto L_0x2bde
        L_0x2a30:
            r2 = 48
            int r5 = android.text.TextUtils.indexOf(r1, r2)
            int r2 = -r5
            int r2 = ~r2
            int r2 = 125 - r2
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.String r5 = "¤£¢¡ "
            r7 = 0
            m(r7, r7, r2, r5, r6)
            r2 = 0
            r4 = r6[r2]
            java.lang.String r4 = (java.lang.String) r4
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4)
            java.util.regex.Matcher r4 = r4.matcher(r1)
            java.io.File r5 = new java.io.File
            long r6 = android.os.SystemClock.currentThreadTimeMillis()
            r8 = -1
            java.lang.String r10 = "幞驔횩ዡ但请"
            r12 = 50262(0xc456, float:7.0432E-41)
            r13 = 28398030(0x1b151ce, float:6.5136915E-38)
            r14 = -50263(0xffffffffffff3ba9, float:NaN)
            int r15 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            int r6 = -r15
            int r7 = com.facetec.sdk.qc.AnonymousClass6.a()
            int r8 = r6 * -563
            r9 = r8 ^ r13
            r8 = r8 & r13
            r13 = 1
            int r8 = r8 << r13
            int r9 = r9 + r8
            int r8 = ~r6
            int r13 = ~r7
            r15 = r14 ^ r13
            r14 = r14 & r13
            r14 = r14 | r15
            int r14 = ~r14
            r15 = r8 ^ r14
            r14 = r14 & r8
            r14 = r14 | r15
            r15 = r7 ^ r12
            r17 = r7 & r12
            r15 = r15 | r17
            int r15 = ~r15
            r17 = r14 ^ r15
            r14 = r14 & r15
            r14 = r17 | r14
            int r14 = r14 * -564
            int r14 = -r14
            int r14 = -r14
            r15 = r9 | r14
            r17 = 1
            int r15 = r15 << 1
            r9 = r9 ^ r14
            int r15 = r15 - r9
            int r9 = ~r6
            r14 = r9 ^ r12
            r9 = r9 & r12
            r9 = r9 | r14
            r14 = r9 ^ r7
            r7 = r7 & r9
            r7 = r7 | r14
            int r7 = ~r7
            int r7 = r7 * 1128
            int r7 = -r7
            int r7 = -r7
            r9 = r15 | r7
            r14 = 1
            int r9 = r9 << r14
            r7 = r7 ^ r15
            int r9 = r9 - r7
            r7 = r8 ^ r13
            r8 = r8 & r13
            r7 = r7 | r8
            int r7 = ~r7
            r6 = r6 | r12
            int r6 = ~r6
            r8 = r7 ^ r6
            r6 = r6 & r7
            r6 = r6 | r8
            int r6 = r6 * 564
            r7 = r9 | r6
            r8 = 1
            int r7 = r7 << r8
            r6 = r6 ^ r9
            int r7 = r7 - r6
            java.lang.Object[] r6 = new java.lang.Object[r8]
            l(r10, r7, r6)
            r2 = 0
            r6 = r6[r2]
            java.lang.String r6 = (java.lang.String) r6
            r5.<init>(r6)
            java.io.File[] r5 = r5.listFiles()
            if (r5 == 0) goto L_0x2a2d
            r6 = 0
            r13 = 0
        L_0x2ad1:
            int r7 = r5.length
            if (r13 >= r7) goto L_0x2ad7
            r7 = 1
        L_0x2ad5:
            r8 = 1
            goto L_0x2ad9
        L_0x2ad7:
            r7 = 0
            goto L_0x2ad5
        L_0x2ad9:
            if (r7 == r8) goto L_0x2add
            goto L_0x2a2d
        L_0x2add:
            int r7 = j
            r9 = r7 ^ 95
            r7 = r7 & 95
            int r7 = r7 << r8
            int r9 = r9 + r7
            int r9 = r9 % 128
            f11182i = r9
            r7 = 3
            if (r6 >= r7) goto L_0x2a2d
            r7 = 13
            int r9 = r9 + r7
            int r8 = r9 % 128
            j = r8
            r8 = 2
            int r9 = r9 % r8
            if (r9 == 0) goto L_0x2bda
            r8 = r5[r13]
            if (r8 == 0) goto L_0x2b00
            r18 = 56
            r9 = 56
            goto L_0x2b02
        L_0x2b00:
            r9 = 13
        L_0x2b02:
            if (r9 == r7) goto L_0x2bca
            boolean r7 = r8.isDirectory()
            r8 = 1
            r7 = r7 ^ r8
            if (r7 == r8) goto L_0x2bca
            r7 = r5[r13]
            java.lang.String r7 = r7.getName()
            java.util.regex.Matcher r7 = r4.reset(r7)
            boolean r7 = r7.matches()
            if (r7 == 0) goto L_0x2bca
            int r6 = r6 + r8
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r9 = r5[r13]
            java.lang.String r9 = r9.getAbsolutePath()
            r7.append(r9)
            int r9 = android.os.Process.getGidForName(r1)
            int r9 = -r9
            r10 = r9 | 3592(0xe08, float:5.033E-42)
            int r10 = r10 << r8
            r9 = r9 ^ 3592(0xe08, float:5.033E-42)
            int r10 = r10 - r9
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.String r8 = "幞倕䈌琟昻ᠨ਴"
            l(r8, r10, r9)
            r2 = 0
            r8 = r9[r2]
            java.lang.String r8 = (java.lang.String) r8
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.io.BufferedInputStream r8 = new java.io.BufferedInputStream     // Catch:{ IOException -> 0x2b9e, all -> 0x2b9a }
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch:{ IOException -> 0x2b9e, all -> 0x2b9a }
            r9.<init>(r7)     // Catch:{ IOException -> 0x2b9e, all -> 0x2b9a }
            r8.<init>(r9)     // Catch:{ IOException -> 0x2b9e, all -> 0x2b9a }
            r9 = r30
        L_0x2b55:
            int r7 = r8.read()     // Catch:{ IOException -> 0x2b92, all -> 0x2b8e }
            r12 = -1
            if (r7 == r12) goto L_0x2b94
            int r12 = f11182i
            r14 = r12 & 89
            r12 = r12 | 89
            int r14 = r14 + r12
            int r14 = r14 % 128
            j = r14
            r12 = 5
            long r9 = r9 << r12
            long r14 = (long) r7
            long r9 = r9 ^ r14
            r14 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r9 = r9 & r14
            r7 = 0
        L_0x2b70:
            r12 = 1
            if (r7 >= r12) goto L_0x2b75
            r14 = 0
            goto L_0x2b76
        L_0x2b75:
            r14 = 1
        L_0x2b76:
            if (r14 == r12) goto L_0x2b55
            r14 = r3[r7]     // Catch:{ IOException -> 0x2b92, all -> 0x2b8e }
            int r17 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r17 != 0) goto L_0x2b85
            int r7 = r7 + r12
            r8.close()     // Catch:{ Exception -> 0x2b83 }
            goto L_0x2bab
        L_0x2b83:
            goto L_0x2bab
        L_0x2b85:
            r14 = r7 | 107(0x6b, float:1.5E-43)
            int r14 = r14 << r12
            r7 = r7 ^ 107(0x6b, float:1.5E-43)
            int r14 = r14 - r7
            int r7 = r14 + -106
            goto L_0x2b70
        L_0x2b8e:
            r0 = move-exception
            r1 = r0
            r4 = r8
            goto L_0x2ba0
        L_0x2b92:
            goto L_0x2ba7
        L_0x2b94:
            r8.close()     // Catch:{ Exception -> 0x2b98 }
            goto L_0x2baa
        L_0x2b98:
            goto L_0x2baa
        L_0x2b9a:
            r0 = move-exception
            r1 = r0
            r4 = 0
            goto L_0x2ba0
        L_0x2b9e:
            goto L_0x2ba6
        L_0x2ba0:
            if (r4 == 0) goto L_0x2ba5
            r4.close()     // Catch:{ Exception -> 0x2ba5 }
        L_0x2ba5:
            throw r1
        L_0x2ba6:
            r8 = 0
        L_0x2ba7:
            if (r8 == 0) goto L_0x2baa
            goto L_0x2b94
        L_0x2baa:
            r7 = 0
        L_0x2bab:
            if (r7 == 0) goto L_0x2baf
            r7 = 1
            goto L_0x2bb0
        L_0x2baf:
            r7 = 0
        L_0x2bb0:
            if (r7 == 0) goto L_0x2bca
            int r3 = f11182i
            r4 = 13
            r5 = r3 ^ 13
            r3 = r3 & r4
            r4 = 1
            int r3 = r3 << r4
            int r5 = r5 + r3
            int r3 = r5 % 128
            j = r3
            r3 = 2
            int r5 = r5 % r3
            if (r5 != 0) goto L_0x2bc7
            r13 = 31287(0x7a37, float:4.3842E-41)
            goto L_0x2bde
        L_0x2bc7:
            r13 = 241(0xf1, float:3.38E-43)
            goto L_0x2bde
        L_0x2bca:
            r7 = r13 | 86
            r8 = 1
            int r7 = r7 << r8
            r9 = r13 ^ 86
            int r7 = r7 - r9
            r9 = r7 | -85
            int r9 = r9 << r8
            r7 = r7 ^ -85
            int r13 = r9 - r7
            goto L_0x2ad1
        L_0x2bda:
            r1 = r5[r13]
            r1 = 0
            throw r1
        L_0x2bde:
            if (r13 == 0) goto L_0x2c54
            r3 = 4
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r3 = 1
            int[] r4 = new int[r3]
            r1[r3] = r4
            int[] r4 = new int[r3]
            r5 = 2
            r1[r5] = r4
            int[] r5 = new int[r3]
            r3 = 3
            r1[r3] = r5
            int r3 = ~r13
            r3 = r3 & r11
            r6 = r13 & r38
            r3 = r3 | r6
            int[] r5 = (int[]) r5
            r2 = 0
            r5[r2] = r11
            int[] r4 = (int[]) r4
            r4[r2] = r3
            r3 = 0
            r1[r2] = r3
            int r2 = android.os.Process.myUid()
            r3 = 495699354(0x1d8bc59a, float:3.699731E-21)
            r3 = r3 | r2
            int r3 = ~r3
            r4 = 539245056(0x20243a00, float:1.3910531E-19)
            r3 = r3 | r4
            int r3 = r3 * 104
            r4 = -375240673(0xffffffffe9a2481f, float:-2.452332E25)
            int r3 = r3 + r4
            int r4 = ~r2
            r5 = -285409673(0xffffffffeefcfe77, float:-3.9148926E28)
            r4 = r4 | r5
            int r4 = ~r4
            int r4 = r4 * -104
            int r4 = r4 + r3
            r3 = 749534738(0x2cacfe12, float:4.9167415E-12)
            r2 = r2 | r3
            int r2 = r2 * 104
            int r2 = r2 + r4
            r3 = 16
            r4 = r2 & 16
            r2 = r2 | r3
            int r4 = r4 + r2
            int r2 = -r4
            int r2 = -r2
            r3 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            r4 = r2 | r3
            r5 = 1
            int r4 = r4 << r5
            r2 = r2 ^ r3
            int r4 = r4 - r2
            r2 = 13
            int r2 = r4 << 13
            int r3 = ~r2
            r3 = r3 & r4
            int r4 = ~r4
            r2 = r2 & r4
            r2 = r2 | r3
            int r3 = r2 >>> 17
            r4 = r2 & r3
            int r4 = ~r4
            r2 = r2 | r3
            r2 = r2 & r4
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x2c54:
            r3 = 1
            r4 = 0
            long[] r2 = new long[r3]
            r5 = 472001035(0x1c222a0b, double:2.33199496E-315)
            r2[r4] = r5
            int r5 = android.view.KeyEvent.getDeadChar(r4, r4)
            int r5 = -r5
            int r5 = -r5
            r6 = r5 ^ 127(0x7f, float:1.78E-43)
            r5 = r5 & 127(0x7f, float:1.78E-43)
            int r5 = r5 << r3
            int r6 = r6 + r5
            java.lang.Object[] r5 = new java.lang.Object[r3]
            java.lang.String r3 = ""
            r7 = 0
            m(r7, r7, r6, r3, r5)
            r3 = r5[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.io.BufferedInputStream r5 = new java.io.BufferedInputStream     // Catch:{ IOException -> 0x2ce8, all -> 0x2ce4 }
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch:{ IOException -> 0x2ce8, all -> 0x2ce4 }
            r6.<init>(r3)     // Catch:{ IOException -> 0x2ce8, all -> 0x2ce4 }
            r5.<init>(r6)     // Catch:{ IOException -> 0x2ce8, all -> 0x2ce4 }
            r6 = r30
        L_0x2c81:
            int r3 = r5.read()     // Catch:{ IOException -> 0x2ce2, all -> 0x2cde }
            r8 = -1
            if (r3 == r8) goto L_0x2c8a
            r13 = 0
            goto L_0x2c8c
        L_0x2c8a:
            r13 = 68
        L_0x2c8c:
            if (r13 == 0) goto L_0x2ca1
            r5.close()     // Catch:{ Exception -> 0x2c9f }
            int r2 = f11182i
            r3 = r2 | 49
            r5 = 1
            int r3 = r3 << r5
            r2 = r2 ^ 49
            int r3 = r3 - r2
            int r3 = r3 % 128
            j = r3
            goto L_0x2cf6
        L_0x2c9f:
            goto L_0x2cf6
        L_0x2ca1:
            r8 = 5
            long r6 = r6 << r8
            long r8 = (long) r3
            long r6 = r6 ^ r8
            r8 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r6 = r6 & r8
            r3 = 1
            r13 = 0
        L_0x2cab:
            if (r13 >= r3) goto L_0x2c81
            r8 = r2[r13]     // Catch:{ IOException -> 0x2ce2, all -> 0x2cde }
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 != 0) goto L_0x2cd4
            int r2 = f11182i
            int r2 = r2 + 61
            int r3 = r2 % 128
            j = r3
            r3 = 2
            int r2 = r2 % r3
            if (r2 != 0) goto L_0x2cc6
            r5.close()     // Catch:{ Exception -> 0x2cc4 }
        L_0x2cc2:
            r3 = 1
            goto L_0x2cf7
        L_0x2cc4:
            goto L_0x2cc2
        L_0x2cc6:
            r3 = 1
            r2 = r13 | 1
            int r2 = r2 << r3
            r6 = r13 ^ 1
            int r13 = r2 - r6
            r5.close()     // Catch:{ Exception -> 0x2cd2 }
            goto L_0x2cf7
        L_0x2cd2:
            goto L_0x2cf7
        L_0x2cd4:
            r3 = 1
            r8 = r13 | 1
            int r8 = r8 << r3
            r9 = r13 ^ 1
            int r13 = r8 - r9
            r3 = 1
            goto L_0x2cab
        L_0x2cde:
            r0 = move-exception
            r1 = r0
            r4 = r5
            goto L_0x2cea
        L_0x2ce2:
            goto L_0x2cf1
        L_0x2ce4:
            r0 = move-exception
            r1 = r0
            r4 = 0
            goto L_0x2cea
        L_0x2ce8:
            goto L_0x2cf0
        L_0x2cea:
            if (r4 == 0) goto L_0x2cef
            r4.close()     // Catch:{ Exception -> 0x2cef }
        L_0x2cef:
            throw r1
        L_0x2cf0:
            r5 = 0
        L_0x2cf1:
            if (r5 == 0) goto L_0x2cf6
            r5.close()     // Catch:{ Exception -> 0x2c9f }
        L_0x2cf6:
            r13 = 0
        L_0x2cf7:
            if (r13 == 0) goto L_0x2cfb
            r13 = 1
            goto L_0x2cfc
        L_0x2cfb:
            r13 = 0
        L_0x2cfc:
            if (r13 == 0) goto L_0x2d70
            r2 = 4
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r5 = new int[r2]
            r6 = 2
            r1[r6] = r5
            int[] r6 = new int[r2]
            r2 = 3
            r1[r2] = r6
            r2 = r11 & -243(0xffffffffffffff0d, float:NaN)
            r7 = r38
            r8 = r7 & 242(0xf2, float:3.39E-43)
            r2 = r2 | r8
            int[] r6 = (int[]) r6
            r4 = 0
            r6[r4] = r11
            int[] r5 = (int[]) r5
            r5[r4] = r2
            r2 = 0
            r1[r4] = r2
            r2 = 302081222(0x120164c6, float:4.0829436E-28)
            r2 = r2 | r11
            int r2 = ~r2
            r4 = 555915576(0x21229938, float:5.509052E-19)
            r2 = r2 | r4
            int r2 = r2 * 576
            r4 = 73542839(0x4622cb7, float:2.6586704E-36)
            int r2 = r2 + r4
            r4 = 857996798(0x3323fdfe, float:3.81824E-8)
            r4 = r4 | r7
            int r4 = ~r4
            r5 = 1030(0x406, float:1.443E-42)
            r4 = r4 | r5
            r5 = 576(0x240, float:8.07E-43)
            r6 = -1915175424(0xffffffff8dd8be00, float:-1.3357769E-30)
            int r2 = android.support.v4.media.session.h.k(r4, r5, r2, r6)
            r4 = 16
            r5 = r2 ^ 16
            r2 = r2 & r4
            r4 = 1
            int r2 = r2 << r4
            int r5 = r5 + r2
            int r2 = -r5
            int r2 = -r2
            r5 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            r6 = r2 | r5
            int r4 = r6 << 1
            r2 = r2 ^ r5
            int r4 = r4 - r2
            r2 = 13
            int r2 = r4 << 13
            r5 = r4 & r2
            int r5 = ~r5
            r2 = r2 | r4
            r2 = r2 & r5
            int r4 = r2 >>> 17
            r2 = r2 ^ r4
            r4 = 5
            int r4 = r2 << 5
            r5 = r2 & r4
            int r5 = ~r5
            r2 = r2 | r4
            r2 = r2 & r5
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x2d70:
            r7 = r38
            r4 = 0
            r2 = -2135537705(0xffffffff80b647d7, float:-1.6739832E-38)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0051 }
            if (r2 != 0) goto L_0x2dbf
            int r2 = android.graphics.Color.blue(r4)     // Catch:{ all -> 0x0051 }
            r3 = 24
            int r50 = 24 - r2
            r2 = 48
            int r3 = android.text.TextUtils.lastIndexOf(r1, r2, r4, r4)     // Catch:{ all -> 0x0051 }
            r4 = 1
            int r3 = r3 + r4
            char r3 = (char) r3     // Catch:{ all -> 0x0051 }
            float r4 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0051 }
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            int r4 = r4 + 1803
            byte[] r5 = $$a     // Catch:{ all -> 0x0051 }
            int r5 = r5.length     // Catch:{ all -> 0x0051 }
            byte r5 = (byte) r5     // Catch:{ all -> 0x0051 }
            r6 = 5
            int r8 = r5 + -5
            byte r6 = (byte) r8     // Catch:{ all -> 0x0051 }
            r8 = 1
            int r15 = r6 + 1
            byte r9 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x0051 }
            k(r5, r6, r9, r10)     // Catch:{ all -> 0x0051 }
            r2 = 0
            r5 = r10[r2]     // Catch:{ all -> 0x0051 }
            r55 = r5
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch:{ all -> 0x0051 }
            r53 = 1345127417(0x502d03f9, float:1.16108749E10)
            r54 = 0
            r51 = r3
            r52 = r4
            r56 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x2dbf:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0051 }
            r3 = 0
            java.lang.Object r2 = r2.invoke(r3, r3)     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0051 }
            long r2 = r2.longValue()     // Catch:{ all -> 0x0051 }
            r4 = 746035422(0x2c7798de, float:3.518567E-12)
            long r4 = (long) r4
            java.lang.Runtime r8 = java.lang.Runtime.getRuntime()
            long r8 = r8.freeMemory()
            int r9 = (int) r8
            r8 = -520(0xfffffffffffffdf8, float:NaN)
            long r12 = (long) r8
            long r12 = r12 * r4
            r8 = 522(0x20a, float:7.31E-43)
            long r14 = (long) r8
            long r14 = r14 * r2
            long r14 = r14 + r12
            r8 = 521(0x209, float:7.3E-43)
            long r12 = (long) r8
            long r50 = r4 ^ r41
            long r52 = r50 | r2
            long r8 = (long) r9
            long r52 = r52 | r8
            long r52 = r52 ^ r41
            long r52 = r52 * r12
            long r52 = r52 + r14
            r10 = -1042(0xfffffffffffffbee, float:NaN)
            long r14 = (long) r10
            long r54 = r2 ^ r41
            long r4 = r54 | r4
            long r4 = r4 ^ r41
            long r14 = r14 * r4
            long r14 = r14 + r52
            long r8 = r8 ^ r41
            long r8 = r50 | r8
            long r2 = r2 | r8
            long r2 = r2 ^ r41
            long r2 = r2 | r4
            long r12 = r12 * r2
            long r12 = r12 + r14
            r2 = 1212272445(0x4841cf3d, float:198460.95)
            long r2 = (long) r2
            long r12 = r12 + r2
            r2 = 32
            long r3 = r12 >> r2
            int r2 = (int) r3
            r3 = -1490059789(0xffffffffa72f7df3, float:-2.4354406E-15)
            r3 = r3 | r11
            int r3 = ~r3
            r4 = 2146872941(0x7ff6ae6d, float:NaN)
            r4 = r4 | r7
            int r4 = ~r4
            r3 = r3 | r4
            int r3 = r3 * 497
            r4 = 1925611500(0x72c67fec, float:7.863383E30)
            int r3 = r3 + r4
            r4 = -2094039565(0xffffffff832f7df3, float:-5.157246E-37)
            r4 = r4 | r7
            int r4 = ~r4
            r5 = 603979776(0x24000000, float:2.7755576E-17)
            r4 = r4 | r5
            r5 = 2146872941(0x7ff6ae6d, float:NaN)
            r5 = r5 | r11
            int r5 = ~r5
            r4 = r4 | r5
            int r4 = r4 * 497
            int r4 = r4 + r3
            r2 = r2 & r4
            int r3 = (int) r12
            r4 = -578(0xfffffffffffffdbe, float:NaN)
            r4 = r4 | r11
            int r4 = ~r4
            r5 = 86134784(0x5225000, float:7.631897E-36)
            r5 = r5 | r4
            int r5 = r5 * -476
            r8 = 907950457(0x361e3979, float:2.3577288E-6)
            int r5 = r5 + r8
            int r4 = r4 * 952
            int r4 = r4 + r5
            r5 = r7 | -578(0xfffffffffffffdbe, float:NaN)
            int r5 = ~r5
            int r5 = r5 * 476
            int r5 = r5 + r4
            r3 = r3 & r5
            r4 = r2 ^ r3
            r2 = r2 & r3
            r2 = r2 | r4
            if (r2 == 0) goto L_0x2e66
            int r2 = f11182i
            r3 = 69
            r4 = r2 & 69
            r2 = r2 | r3
            int r4 = r4 + r2
            int r4 = r4 % 128
            j = r4
            r13 = 1
            goto L_0x2e67
        L_0x2e66:
            r13 = 0
        L_0x2e67:
            if (r13 == 0) goto L_0x2ed1
            r2 = 4
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r2 = 1
            int[] r4 = new int[r2]
            r3[r2] = r4
            int[] r4 = new int[r2]
            r5 = 2
            r3[r5] = r4
            int[] r5 = new int[r2]
            r2 = 3
            r3[r2] = r5
            r2 = r11 & -265(0xfffffffffffffef7, float:NaN)
            r8 = r7 & 264(0x108, float:3.7E-43)
            r2 = r2 | r8
            int[] r5 = (int[]) r5
            r6 = 0
            r5[r6] = r11
            int[] r4 = (int[]) r4
            r4[r6] = r2
            r2 = 0
            r3[r6] = r2
            int r4 = android.os.Process.myTid()
            r5 = -545407241(0xffffffffdf7dbef7, float:-1.8284323E19)
            int r6 = ~r4
            r5 = r5 | r6
            int r5 = ~r5
            r6 = 291571856(0x11610890, float:1.7752009E-28)
            r5 = r5 | r6
            int r5 = r5 * -591
            r6 = 987242670(0x3ad820ae, float:0.0016489231)
            int r5 = r5 + r6
            r6 = -545407241(0xffffffffdf7dbef7, float:-1.8284323E19)
            r4 = r4 | r6
            r6 = 591(0x24f, float:8.28E-43)
            r8 = -445850025(0xffffffffe56cde57, float:-6.9911246E22)
            int r4 = android.support.v4.media.session.h.k(r4, r6, r5, r8)
            r5 = 13
            int r6 = r4 << 13
            r5 = r4 & r6
            int r5 = ~r5
            r4 = r4 | r6
            r4 = r4 & r5
            int r5 = r4 >>> 17
            r6 = r4 & r5
            int r6 = ~r6
            r4 = r4 | r5
            r4 = r4 & r6
            r5 = 5
            int r6 = r4 << 5
            int r5 = ~r6
            r5 = r5 & r4
            int r4 = ~r4
            r4 = r4 & r6
            r4 = r4 | r5
            r5 = 1
            r6 = r3[r5]
            int[] r6 = (int[]) r6
            r2 = 0
            r6[r2] = r4
        L_0x2ecd:
            r2 = 3
            r13 = 0
            goto L_0x3566
        L_0x2ed1:
            r2 = 0
            r3 = -49596118(0xfffffffffd0b392a, float:-1.1566219E37)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0051 }
            if (r3 != 0) goto L_0x2f17
            int r3 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0051 }
            r4 = 8
            int r3 = r3 >> r4
            r4 = 24
            int r50 = 24 - r3
            int r3 = android.view.KeyEvent.getDeadChar(r2, r2)     // Catch:{ all -> 0x0051 }
            char r3 = (char) r3     // Catch:{ all -> 0x0051 }
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0051 }
            int r6 = (r4 > r30 ? 1 : (r4 == r30 ? 0 : -1))
            int r4 = r6 + 854
            byte r5 = (byte) r2     // Catch:{ all -> 0x0051 }
            r6 = 1
            int r8 = r5 + -1
            byte r8 = (byte) r8     // Catch:{ all -> 0x0051 }
            int r15 = r8 + 1
            byte r9 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x0051 }
            k(r5, r8, r9, r10)     // Catch:{ all -> 0x0051 }
            r5 = r10[r2]     // Catch:{ all -> 0x0051 }
            r55 = r5
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch:{ all -> 0x0051 }
            r53 = 764443908(0x2d907d04, float:1.6426423E-11)
            r54 = 0
            r51 = r3
            r52 = r4
            r56 = r5
            java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x2f17:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r3 = r3.invoke(r4, r4)     // Catch:{ all -> 0x0051 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0051 }
            long r3 = r3.longValue()     // Catch:{ all -> 0x0051 }
            r5 = 1079989149(0x405f539d, float:3.4894783)
            long r5 = (long) r5
            long r8 = android.os.SystemClock.uptimeMillis()
            int r9 = (int) r8
            r8 = -716(0xfffffffffffffd34, float:NaN)
            long r12 = (long) r8
            long r12 = r12 * r5
            r8 = 1435(0x59b, float:2.011E-42)
            long r14 = (long) r8
            long r14 = r14 * r3
            long r14 = r14 + r12
            r8 = -1434(0xfffffffffffffa66, float:NaN)
            long r12 = (long) r8
            long r50 = r5 ^ r41
            long r52 = r3 | r50
            long r12 = r12 * r52
            long r12 = r12 + r14
            r8 = 717(0x2cd, float:1.005E-42)
            long r14 = (long) r8
            long r8 = (long) r9
            long r52 = r8 ^ r41
            long r54 = r52 | r3
            long r54 = r54 ^ r41
            long r5 = r5 | r3
            long r5 = r5 ^ r41
            long r54 = r54 | r5
            long r56 = r3 ^ r41
            long r50 = r50 | r56
            long r56 = r50 | r8
            long r56 = r56 ^ r41
            long r54 = r54 | r56
            long r54 = r54 * r14
            long r54 = r54 + r12
            long r12 = r50 | r52
            long r12 = r12 ^ r41
            long r5 = r5 | r12
            long r3 = r3 | r8
            long r3 = r3 ^ r41
            long r3 = r3 | r5
            long r14 = r14 * r3
            long r14 = r14 + r54
            r3 = 724080217(0x2b289659, float:5.989424E-13)
            long r3 = (long) r3
            long r14 = r14 + r3
            r3 = 32
            long r4 = r14 >> r3
            int r3 = (int) r4
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            long r4 = r4.getId()
            int r5 = (int) r4
            r4 = 497481584(0x1da6f770, float:4.419568E-21)
            r4 = r4 | r5
            int r4 = ~r4
            r6 = -2146959228(0xffffffff80080084, float:-7.34869E-40)
            r4 = r4 | r6
            int r4 = r4 * -566
            r6 = 1734048130(0x675b7982, float:1.0364397E24)
            int r4 = r4 + r6
            r6 = -1649477644(0xffffffff9daef7f4, float:-4.6313794E-21)
            r5 = r5 | r6
            int r5 = ~r5
            int r5 = r5 * 566
            int r5 = r5 + r4
            r3 = r3 & r5
            int r4 = (int) r14
            long r5 = android.os.Process.getElapsedCpuTime()
            int r6 = (int) r5
            int r5 = ~r6
            r8 = 2141658440(0x7fa71d48, float:NaN)
            r9 = r8 | r5
            int r9 = ~r9
            r10 = 704432030(0x29fcc79e, float:1.1225676E-13)
            r12 = r10 | r6
            int r12 = ~r12
            r9 = r9 | r12
            int r9 = r9 * 333
            r12 = 1418095645(0x54866c1d, float:4.6187157E12)
            int r9 = r9 + r12
            r6 = r6 | r8
            int r6 = ~r6
            r5 = r5 | r10
            int r5 = ~r5
            r5 = r5 | r6
            int r5 = r5 * 333
            int r5 = r5 + r9
            r4 = r4 & r5
            r5 = r3 ^ r4
            r3 = r3 & r4
            r3 = r3 | r5
            if (r3 == 0) goto L_0x2fc7
            r3 = r11 & 281(0x119, float:3.94E-43)
            int r3 = ~r3
            r4 = r11 | 281(0x119, float:3.94E-43)
            r3 = r3 & r4
            goto L_0x2fc8
        L_0x2fc7:
            r3 = r11
        L_0x2fc8:
            if (r3 == r11) goto L_0x3035
            r4 = 4
            java.lang.Object[] r5 = new java.lang.Object[r4]
            r4 = 1
            int[] r6 = new int[r4]
            r5[r4] = r6
            int[] r6 = new int[r4]
            r8 = 2
            r5[r8] = r6
            int[] r8 = new int[r4]
            r4 = 3
            r5[r4] = r8
            int[] r8 = (int[]) r8
            r2 = 0
            r8[r2] = r11
            int[] r6 = (int[]) r6
            r6[r2] = r3
            r3 = 0
            r5[r2] = r3
            int r3 = android.os.Process.myTid()
            r4 = 463099963(0x1b9a583b, float:2.553418E-22)
            r6 = r4 | r3
            int r6 = ~r6
            r8 = -824297609(0xffffffffcede3777, float:-1.86408845E9)
            r6 = r6 | r8
            r8 = 262(0x106, float:3.67E-43)
            int r6 = r6 * 262
            r9 = -1107415581(0xffffffffbdfe2de3, float:-0.12411096)
            int r6 = r6 + r9
            int r3 = ~r3
            r3 = r3 | r4
            int r3 = ~r3
            r4 = -824297609(0xffffffffcede3777, float:-1.86408845E9)
            r3 = r3 | r4
            r4 = 16
            int r3 = android.support.v4.media.session.h.k(r3, r8, r6, r4)
            int r3 = -r3
            int r3 = -r3
            int r3 = ~r3
            r4 = -445850042(0xffffffffe56cde46, float:-6.991117E22)
            int r4 = r4 - r3
            r3 = 13
            int r6 = r4 << 13
            r3 = r4 & r6
            int r3 = ~r3
            r4 = r4 | r6
            r3 = r3 & r4
            int r4 = r3 >>> 17
            int r6 = ~r4
            r6 = r6 & r3
            int r3 = ~r3
            r3 = r3 & r4
            r3 = r3 | r6
            r4 = 5
            int r6 = r3 << 5
            r4 = r3 & r6
            int r4 = ~r4
            r3 = r3 | r6
            r3 = r3 & r4
            r4 = 1
            r6 = r5[r4]
            int[] r6 = (int[]) r6
            r2 = 0
            r6[r2] = r3
            r3 = r5
            goto L_0x2ecd
        L_0x3035:
            r3 = 651076159(0x26cea23f, float:1.4338098E-15)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0051 }
            if (r3 != 0) goto L_0x307d
            r4 = 0
            float r3 = android.graphics.PointF.length(r4, r4)     // Catch:{ all -> 0x0051 }
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            int r50 = 23 - r3
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0051 }
            int r5 = (r3 > r30 ? 1 : (r3 == r30 ? 0 : -1))
            int r3 = 32493 - r5
            char r3 = (char) r3     // Catch:{ all -> 0x0051 }
            r2 = 48
            r4 = 0
            int r5 = android.text.TextUtils.indexOf(r1, r2, r4)     // Catch:{ all -> 0x0051 }
            int r2 = r5 + 2043
            byte r5 = (byte) r4     // Catch:{ all -> 0x0051 }
            r6 = 1
            int r8 = r5 + -1
            byte r8 = (byte) r8     // Catch:{ all -> 0x0051 }
            int r15 = r8 + 1
            byte r9 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x0051 }
            k(r5, r8, r9, r10)     // Catch:{ all -> 0x0051 }
            r5 = r10[r4]     // Catch:{ all -> 0x0051 }
            r55 = r5
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch:{ all -> 0x0051 }
            r53 = -162142703(0xfffffffff655e611, float:-1.08459525E33)
            r54 = 0
            r51 = r3
            r52 = r2
            r56 = r5
            java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x307d:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0051 }
            r2 = 0
            java.lang.Object r3 = r3.invoke(r2, r2)     // Catch:{ all -> 0x0051 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0051 }
            long r2 = r3.longValue()     // Catch:{ all -> 0x0051 }
            r5 = 627876576(0x256ca2e0, float:2.0524921E-16)
            long r5 = (long) r5
            r8 = -515(0xfffffffffffffdfd, float:NaN)
            long r8 = (long) r8
            long r8 = r8 * r5
            r10 = 517(0x205, float:7.24E-43)
            long r12 = (long) r10
            long r12 = r12 * r2
            long r12 = r12 + r8
            r8 = -516(0xfffffffffffffdfc, float:NaN)
            long r8 = (long) r8
            long r14 = r2 ^ r41
            long r50 = r14 | r27
            long r50 = r50 ^ r41
            long r52 = r48 | r5
            long r52 = r52 ^ r41
            long r50 = r50 | r52
            long r52 = r48 | r2
            long r52 = r52 ^ r41
            long r50 = r50 | r52
            long r8 = r8 * r50
            long r8 = r8 + r12
            r10 = 516(0x204, float:7.23E-43)
            long r12 = (long) r10
            long r5 = r5 ^ r41
            long r14 = r14 | r5
            long r14 = r14 | r27
            long r14 = r14 ^ r41
            long r50 = r5 | r48
            long r50 = r50 | r2
            long r50 = r50 ^ r41
            long r14 = r14 | r50
            long r14 = r14 * r12
            long r14 = r14 + r8
            long r2 = r2 | r5
            long r2 = r2 ^ r41
            long r2 = r2 | r52
            long r12 = r12 * r2
            long r12 = r12 + r14
            r2 = 180177832(0xabd4ba8, float:1.8228497E-32)
            long r2 = (long) r2
            long r12 = r12 + r2
            r2 = 32
            long r5 = r12 >> r2
            int r2 = (int) r5
            r3 = 2063096253(0x7af859bd, float:6.4475486E35)
            r3 = r3 | r11
            int r3 = ~r3
            r5 = -2147310016(0xffffffff8002a640, float:-2.4331E-40)
            r3 = r3 | r5
            r5 = -794644632(0xffffffffd0a2af68, float:-2.18352353E10)
            r6 = r7 | r5
            r8 = -710430870(0xffffffffd5a7af6a, float:-2.30464799E13)
            r8 = r8 | r7
            int r8 = ~r8
            r3 = r3 | r8
            int r3 = r3 * 886
            r8 = 323424542(0x1347111e, float:2.512577E-27)
            int r3 = r3 + r8
            r8 = -2063096254(0xffffffff8507a642, float:-6.378206E-36)
            r8 = r8 | r7
            int r8 = ~r8
            r5 = r5 | r8
            int r5 = r5 * -1772
            int r5 = r5 + r3
            int r3 = ~r6
            int r3 = r3 * 886
            int r3 = r3 + r5
            r2 = r2 & r3
            int r3 = (int) r12
            r5 = 811730220(0x3062052c, float:8.222567E-10)
            int r5 = android.support.v4.media.session.h.i(r5)
            r6 = -1744987821(0xffffffff97fd9953, float:-1.6388446E-24)
            r8 = r6 | r5
            int r8 = ~r8
            r9 = 307761410(0x12581102, float:6.8178546E-28)
            r8 = r8 | r9
            int r8 = r8 * -756
            r9 = -42001631(0xfffffffffd7f1b21, float:-2.1193375E37)
            int r8 = r8 + r9
            int r5 = ~r5
            r5 = r5 | r6
            int r5 = r5 * 756
            int r5 = r5 + r8
            r3 = r3 & r5
            r5 = r2 ^ r3
            r2 = r2 & r3
            r2 = r2 | r5
            if (r2 == 0) goto L_0x318e
            int r2 = f11182i
            int r2 = r2 + 81
            int r2 = r2 % 128
            j = r2
            r2 = 4
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r2 = 1
            int[] r5 = new int[r2]
            r3[r2] = r5
            int[] r6 = new int[r2]
            r8 = 2
            r3[r8] = r6
            int[] r8 = new int[r2]
            r2 = 3
            r3[r2] = r8
            r2 = r11 ^ 268(0x10c, float:3.76E-43)
            int[] r8 = (int[]) r8
            r4 = 0
            r8[r4] = r11
            int[] r6 = (int[]) r6
            r6[r4] = r2
            r2 = 0
            r3[r4] = r2
            r4 = 469214512(0x1bf7a530, float:4.0969472E-22)
            r4 = r4 | r11
            int r4 = ~r4
            r6 = 723049896(0x2b18dda8, float:5.430886E-13)
            r4 = r4 | r6
            int r4 = r4 * -366
            r6 = -619722009(0xffffffffdb0fcae7, float:-4.0474015E16)
            int r4 = r4 + r6
            r6 = 1006632376(0x3bfffdb8, float:0.007812228)
            r6 = r6 | r11
            int r6 = ~r6
            r8 = 185632032(0xb108520, float:2.7833543E-32)
            r6 = r6 | r8
            int r6 = r6 * 366
            int r6 = r6 + r4
            r4 = 16
            r8 = r6 | 16
            r9 = 1
            int r8 = r8 << r9
            r6 = r6 ^ r4
            int r8 = r8 - r6
            r4 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            int r8 = r8 + r4
            r4 = 13
            int r6 = r8 << 13
            r4 = r8 & r6
            int r4 = ~r4
            r6 = r6 | r8
            r4 = r4 & r6
            int r6 = r4 >>> 17
            int r8 = ~r6
            r8 = r8 & r4
            int r4 = ~r4
            r4 = r4 & r6
            r4 = r4 | r8
            r6 = 5
            int r8 = r4 << 5
            r4 = r4 ^ r8
            int[] r5 = (int[]) r5
            r2 = 0
            r5[r2] = r4
            goto L_0x2ecd
        L_0x318e:
            r2 = 0
            r3 = 651075198(0x26ce9e7e, float:1.4337081E-15)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0051 }
            if (r3 != 0) goto L_0x31d3
            long r3 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0051 }
            int r5 = (r3 > r30 ? 1 : (r3 == r30 ? 0 : -1))
            int r50 = r5 + 22
            r3 = 48
            int r4 = android.text.TextUtils.lastIndexOf(r1, r3, r2)     // Catch:{ all -> 0x0051 }
            int r4 = r4 + 32493
            char r3 = (char) r4     // Catch:{ all -> 0x0051 }
            int r4 = android.view.View.resolveSizeAndState(r2, r2, r2)     // Catch:{ all -> 0x0051 }
            int r4 = r4 + 2042
            r5 = 1
            byte r6 = (byte) r5     // Catch:{ all -> 0x0051 }
            int r8 = -r6
            byte r8 = (byte) r8     // Catch:{ all -> 0x0051 }
            int r15 = r8 + 1
            byte r9 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch:{ all -> 0x0051 }
            k(r6, r8, r9, r10)     // Catch:{ all -> 0x0051 }
            r2 = 0
            r5 = r10[r2]     // Catch:{ all -> 0x0051 }
            r55 = r5
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch:{ all -> 0x0051 }
            r53 = -162145712(0xfffffffff655da50, float:-1.0843624E33)
            r54 = 0
            r51 = r3
            r52 = r4
            r56 = r5
            java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x31d3:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r3 = r3.invoke(r4, r4)     // Catch:{ all -> 0x0051 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0051 }
            long r3 = r3.longValue()     // Catch:{ all -> 0x0051 }
            r5 = 134181164(0x7ff712c, float:3.8434652E-34)
            long r5 = (long) r5
            long r8 = android.os.SystemClock.elapsedRealtime()
            int r9 = (int) r8
            r8 = 569(0x239, float:7.97E-43)
            long r12 = (long) r8
            long r14 = r12 * r5
            long r12 = r12 * r3
            long r12 = r12 + r14
            r8 = -1136(0xfffffffffffffb90, float:NaN)
            long r14 = (long) r8
            long r50 = r5 ^ r41
            long r52 = r3 ^ r41
            long r54 = r50 | r52
            long r56 = r54 ^ r41
            long r8 = (long) r9
            long r58 = r8 ^ r41
            long r60 = r50 | r58
            long r60 = r60 ^ r41
            long r56 = r56 | r60
            long r60 = r52 | r58
            long r60 = r60 ^ r41
            long r56 = r56 | r60
            long r14 = r14 * r56
            long r14 = r14 + r12
            r10 = -568(0xfffffffffffffdc8, float:NaN)
            long r12 = (long) r10
            long r50 = r50 | r8
            long r50 = r50 ^ r41
            long r52 = r52 | r8
            long r52 = r52 ^ r41
            long r50 = r50 | r52
            long r5 = r58 | r5
            long r52 = r5 | r3
            long r52 = r52 ^ r41
            long r50 = r50 | r52
            long r12 = r12 * r50
            long r12 = r12 + r14
            r10 = 568(0x238, float:7.96E-43)
            long r14 = (long) r10
            long r5 = r5 ^ r41
            long r3 = r58 | r3
            long r3 = r3 ^ r41
            long r3 = r3 | r5
            long r5 = r54 | r8
            long r5 = r5 ^ r41
            long r3 = r3 | r5
            long r14 = r14 * r3
            long r14 = r14 + r12
            r3 = 658565001(0x2740e789, float:2.6770868E-15)
            long r3 = (long) r3
            long r14 = r14 + r3
            r3 = 32
            long r4 = r14 >> r3
            int r3 = (int) r4
            r4 = -1605737240(0xffffffffa04a64e8, float:-1.7143453E-19)
            r4 = r4 | r7
            int r4 = ~r4
            r5 = 1437899283(0x55b49a13, float:2.48217296E13)
            r4 = r4 | r5
            int r4 = r4 * 168
            r5 = 501358106(0x1de21e1a, float:5.9852826E-21)
            int r4 = r4 + r5
            r5 = -1437899284(0xffffffffaa4b65ec, float:-1.8065383E-13)
            r5 = r5 | r11
            int r5 = ~r5
            int r5 = r5 * 168
            int r5 = r5 + r4
            r4 = 168510828(0xa0b456c, float:6.705663E-33)
            r4 = r4 | r7
            int r4 = ~r4
            r6 = -1606410112(0xffffffffa0402080, float:-1.6273786E-19)
            r4 = r4 | r6
            r6 = -167837957(0xfffffffff5fefefb, float:-6.464917E32)
            r6 = r6 | r11
            int r6 = ~r6
            r4 = r4 | r6
            int r4 = r4 * 168
            int r4 = r4 + r5
            r3 = r3 & r4
            int r4 = (int) r14
            long r5 = android.os.SystemClock.uptimeMillis()
            int r6 = (int) r5
            r5 = -590715302(0xffffffffdcca665a, float:-4.55763856E17)
            r5 = r5 | r6
            int r5 = ~r5
            r8 = 16843169(0x10101a1, float:2.3694727E-38)
            r8 = r8 | r5
            int r8 = r8 * -814
            r9 = 1731021878(0x672d4c36, float:8.1837525E23)
            int r8 = r8 + r9
            int r9 = ~r6
            r10 = 846511108(0x3274bc04, float:1.4245419E-8)
            r9 = r9 | r10
            int r9 = ~r9
            r10 = 272638976(0x10402400, float:3.7893057E-29)
            r9 = r9 | r10
            r5 = r5 | r9
            int r5 = r5 * 407
            int r5 = r5 + r8
            r8 = 590715301(0x233599a5, float:9.844565E-18)
            r8 = r8 | r6
            int r8 = ~r8
            r8 = r8 | r10
            r9 = -846511109(0xffffffffcd8b43fb, float:-2.92061024E8)
            r6 = r6 | r9
            int r6 = ~r6
            r6 = r6 | r8
            int r6 = r6 * 407
            int r6 = r6 + r5
            r4 = r4 & r6
            r3 = r3 | r4
            if (r3 == 0) goto L_0x3373
            r3 = 4
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r3 = 1
            int[] r5 = new int[r3]
            r4[r3] = r5
            int[] r5 = new int[r3]
            r6 = 2
            r4[r6] = r5
            int[] r6 = new int[r3]
            r3 = 3
            r4[r3] = r6
            r3 = r11 & -267(0xfffffffffffffef5, float:NaN)
            r8 = r7 & 266(0x10a, float:3.73E-43)
            r3 = r3 | r8
            int[] r6 = (int[]) r6
            r2 = 0
            r6[r2] = r11
            int[] r5 = (int[]) r5
            r5[r2] = r3
            r3 = 0
            r4[r2] = r3
            long r5 = android.os.SystemClock.uptimeMillis()
            int r3 = (int) r5
            r5 = -566261799(0xffffffffde3f87d9, float:-3.45030954E18)
            r5 = r5 | r3
            int r5 = ~r5
            r6 = 549466118(0x20c03006, float:3.2557844E-19)
            r5 = r5 | r6
            int r5 = r5 * -140
            r6 = -1485283755(0xffffffffa7785e55, float:-3.4468051E-15)
            int r5 = r5 + r6
            r6 = -16795681(0xfffffffffeffb7df, float:-1.6995393E38)
            r6 = r6 | r3
            int r6 = ~r6
            int r6 = r6 * 70
            int r6 = r6 + r5
            r5 = 820097182(0x30e1b09e, float:1.6421102E-9)
            r3 = r3 | r5
            int r3 = ~r3
            r5 = -287426745(0xffffffffeede3747, float:-3.438625E28)
            r3 = r3 | r5
            int r3 = r3 * 70
            int r3 = r3 + r6
            r5 = 16
            r6 = r3 ^ 16
            r3 = r3 & r5
            r5 = 1
            int r3 = r3 << r5
            int r6 = r6 + r3
            int r3 = com.facetec.sdk.gd.a.AnonymousClass5.b()
            int r5 = r6 * -589
            r8 = -1504369175(0xffffffffa65525e9, float:-7.39506E-16)
            int r5 = r5 + r8
            int r8 = ~r3
            r9 = 445850040(0x1a9321b8, float:6.085225E-23)
            r10 = r9 ^ r8
            r12 = r9 & r8
            r10 = r10 | r12
            int r10 = ~r10
            r12 = r9 ^ r6
            r9 = r9 & r6
            r9 = r9 | r12
            int r9 = ~r9
            r12 = r10 ^ r9
            r9 = r9 & r10
            r9 = r9 | r12
            r10 = r8 ^ r6
            r12 = r8 & r6
            r10 = r10 | r12
            int r10 = ~r10
            r9 = r9 | r10
            int r10 = ~r6
            r12 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            r13 = r10 | r12
            r12 = r13 ^ r3
            r13 = r13 & r3
            r12 = r12 | r13
            int r12 = ~r12
            r13 = r9 ^ r12
            r9 = r9 & r12
            r9 = r9 | r13
            int r9 = r9 * 590
            int r9 = ~r9
            int r5 = r5 - r9
            r9 = 1
            int r5 = r5 - r9
            r9 = 445850040(0x1a9321b8, float:6.085225E-23)
            r12 = r9 | r8
            int r12 = ~r12
            r13 = r9 ^ r6
            r9 = r9 & r6
            r9 = r9 | r13
            int r9 = ~r9
            r9 = r9 | r12
            int r3 = ~r3
            r6 = r6 | r3
            int r6 = ~r6
            r12 = r9 ^ r6
            r6 = r6 & r9
            r6 = r6 | r12
            int r6 = r6 * -1180
            int r6 = r6 + r5
            r3 = r3 | r10
            int r3 = ~r3
            r5 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            r9 = r8 ^ r5
            r8 = r8 & r5
            r5 = r9 | r8
            int r5 = ~r5
            r3 = r3 | r5
            int r3 = r3 * 590
            r5 = r6 ^ r3
            r3 = r3 & r6
            r6 = 1
            int r3 = r3 << r6
            int r5 = r5 + r3
            r3 = 13
            int r6 = r5 << 13
            int r3 = ~r6
            r3 = r3 & r5
            int r5 = ~r5
            r5 = r5 & r6
            r3 = r3 | r5
            int r5 = r3 >>> 17
            r3 = r3 ^ r5
            r5 = 5
            int r6 = r3 << 5
            r3 = r3 ^ r6
            r5 = 1
            r6 = r4[r5]
            int[] r6 = (int[]) r6
            r2 = 0
            r6[r2] = r3
        L_0x3370:
            r3 = r4
            goto L_0x2ecd
        L_0x3373:
            r2 = 0
            r3 = -2136815869(0xffffffff80a2c703, float:-1.4948742E-38)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0051 }
            if (r3 != 0) goto L_0x33c0
            int r3 = android.view.KeyEvent.getDeadChar(r2, r2)     // Catch:{ all -> 0x0051 }
            r4 = 24
            int r50 = 24 - r3
            int r3 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0051 }
            r4 = 8
            int r3 = r3 >> r4
            r4 = 41501(0xa21d, float:5.8155E-41)
            int r3 = r3 + r4
            char r3 = (char) r3     // Catch:{ all -> 0x0051 }
            int r4 = android.graphics.ImageFormat.getBitsPerPixel(r2)     // Catch:{ all -> 0x0051 }
            int r4 = 1393 - r4
            byte[] r5 = $$a     // Catch:{ all -> 0x0051 }
            int r5 = r5.length     // Catch:{ all -> 0x0051 }
            byte r5 = (byte) r5     // Catch:{ all -> 0x0051 }
            r6 = 5
            int r8 = r5 + -5
            byte r6 = (byte) r8     // Catch:{ all -> 0x0051 }
            r8 = 1
            int r15 = r6 + 1
            byte r9 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x0051 }
            k(r5, r6, r9, r10)     // Catch:{ all -> 0x0051 }
            r2 = 0
            r5 = r10[r2]     // Catch:{ all -> 0x0051 }
            r55 = r5
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch:{ all -> 0x0051 }
            r53 = 1345946413(0x5039832d, float:1.24495268E10)
            r54 = 0
            r51 = r3
            r52 = r4
            r56 = r5
            java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x33c0:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r3 = r3.invoke(r4, r4)     // Catch:{ all -> 0x0051 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0051 }
            long r3 = r3.longValue()     // Catch:{ all -> 0x0051 }
            r5 = -1565791611(0xffffffffa2abea85, float:-4.659795E-18)
            long r5 = (long) r5
            r8 = -380(0xfffffffffffffe84, float:NaN)
            long r8 = (long) r8
            long r8 = r8 * r5
            r10 = 382(0x17e, float:5.35E-43)
            long r12 = (long) r10
            long r12 = r12 * r3
            long r12 = r12 + r8
            r8 = -381(0xfffffffffffffe83, float:NaN)
            long r8 = (long) r8
            long r14 = r3 | r27
            long r50 = r5 ^ r41
            long r14 = r14 | r50
            long r8 = r8 * r14
            long r8 = r8 + r12
            r10 = 381(0x17d, float:5.34E-43)
            long r12 = (long) r10
            long r14 = r3 ^ r41
            long r14 = r50 | r14
            long r14 = r14 ^ r41
            long r52 = r48 | r3
            long r52 = r52 ^ r41
            long r14 = r14 | r52
            long r5 = r5 | r3
            long r5 = r5 ^ r41
            long r5 = r5 | r14
            long r5 = r5 * r12
            long r5 = r5 + r8
            long r3 = r50 | r3
            long r3 = r3 ^ r41
            long r12 = r12 * r3
            long r12 = r12 + r5
            r3 = 2012394882(0x77f2b582, float:9.845447E33)
            long r3 = (long) r3
            long r12 = r12 + r3
            r3 = 32
            long r4 = r12 >> r3
            int r3 = (int) r4
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
            long r4 = r4.totalMemory()
            int r5 = (int) r4
            int r4 = ~r5
            r6 = -1944993954(0xffffffff8c11bf5e, float:-1.1227981E-31)
            r6 = r6 | r4
            int r6 = ~r6
            r8 = 507767542(0x1e43eaf6, float:1.0371803E-20)
            r6 = r6 | r8
            r9 = 1944993953(0x73ee40a1, float:3.7752609E31)
            r9 = r9 | r5
            int r9 = ~r9
            r6 = r6 | r9
            int r6 = r6 * -564
            r9 = 1815240842(0x6c32608a, float:8.6257875E26)
            int r6 = r6 + r9
            r9 = 2146429687(0x7fefeaf7, float:NaN)
            r5 = r5 | r9
            int r5 = ~r5
            int r5 = r5 * 1128
            int r5 = r5 + r6
            r4 = r4 | r8
            int r4 = ~r4
            r6 = 201435734(0xc01aa56, float:9.989057E-32)
            r4 = r4 | r6
            int r4 = r4 * 564
            int r4 = r4 + r5
            r3 = r3 & r4
            int r4 = (int) r12
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
            long r5 = r5.freeMemory()
            int r6 = (int) r5
            r5 = -96736683(0xfffffffffa3bea55, float:-2.4392808E35)
            r8 = r5 | r6
            int r8 = ~r8
            r9 = -1340489728(0xffffffffb019c000, float:-5.5933924E-10)
            r8 = r8 | r9
            int r8 = r8 * -756
            r9 = -1116690607(0xffffffffbd70a751, float:-0.058753315)
            int r8 = r8 + r9
            int r6 = ~r6
            r5 = r5 | r6
            int r5 = r5 * 756
            int r5 = r5 + r8
            r4 = r4 & r5
            r3 = r3 | r4
            if (r3 == 0) goto L_0x3511
            r3 = 4
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r3 = 1
            int[] r5 = new int[r3]
            r4[r3] = r5
            int[] r5 = new int[r3]
            r6 = 2
            r4[r6] = r5
            int[] r6 = new int[r3]
            r3 = 3
            r4[r3] = r6
            r3 = r11 & -281(0xfffffffffffffee7, float:NaN)
            r8 = r7 & 280(0x118, float:3.92E-43)
            r3 = r3 | r8
            int[] r6 = (int[]) r6
            r2 = 0
            r6[r2] = r11
            int[] r5 = (int[]) r5
            r5[r2] = r3
            r3 = 0
            r4[r2] = r3
            int r3 = android.os.Process.myUid()
            int r3 = ~r3
            r5 = -228727500(0xfffffffff25de534, float:-4.3950897E30)
            r3 = r3 | r5
            int r3 = ~r3
            r5 = -501439436(0xffffffffe21ca434, float:-7.2238104E20)
            r5 = r5 | r3
            int r5 = r5 * -970
            r6 = 946281343(0x38671b7f, float:5.51003E-5)
            int r5 = r5 + r6
            r6 = 272711936(0x10414100, float:3.8112613E-29)
            r3 = r3 | r6
            int r3 = r3 * 970
            int r3 = r3 + r5
            int r5 = r3 * 503
            r6 = -8016(0xffffffffffffe0b0, float:NaN)
            r8 = r6 & r5
            r5 = r5 | r6
            int r8 = r8 + r5
            int r5 = ~r3
            r6 = r5 | r11
            int r6 = ~r6
            r9 = 16
            r10 = r3 ^ 16
            r12 = r3 & 16
            r9 = r10 | r12
            int r9 = ~r9
            r6 = r6 | r9
            int r6 = r6 * -502
            int r6 = -r6
            int r6 = -r6
            r9 = r8 | r6
            r10 = 1
            int r9 = r9 << r10
            r6 = r6 ^ r8
            int r9 = r9 - r6
            int r3 = ~r3
            int r6 = ~r11
            r8 = r3 ^ r6
            r3 = r3 & r6
            r3 = r3 | r8
            r6 = 16
            r8 = r3 ^ 16
            r3 = r3 & r6
            r3 = r3 | r8
            int r3 = ~r3
            int r3 = r3 * -502
            int r3 = -r3
            int r3 = -r3
            r6 = r9 & r3
            r3 = r3 | r9
            int r6 = r6 + r3
            r3 = -17
            r8 = r3 ^ r11
            r3 = r3 & r11
            r3 = r3 | r8
            int r3 = ~r3
            r8 = r5 ^ r3
            r3 = r3 & r5
            r3 = r3 | r8
            int r3 = r3 * 502
            int r3 = ~r3
            int r6 = r6 - r3
            r3 = 1
            int r6 = r6 - r3
            int r5 = -r6
            int r5 = -r5
            r6 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            r8 = r5 | r6
            int r8 = r8 << r3
            r3 = r5 ^ r6
            int r8 = r8 - r3
            r3 = 13
            int r5 = r8 << 13
            r3 = r8 ^ r5
            int r5 = r3 >>> 17
            int r6 = ~r5
            r6 = r6 & r3
            int r3 = ~r3
            r3 = r3 & r5
            r3 = r3 | r6
            r5 = 5
            int r6 = r3 << 5
            r5 = r3 & r6
            int r5 = ~r5
            r3 = r3 | r6
            r3 = r3 & r5
            r5 = 1
            r6 = r4[r5]
            int[] r6 = (int[]) r6
            r2 = 0
            r6[r2] = r3
            goto L_0x3370
        L_0x3511:
            r2 = 0
            r3 = 4
            r5 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]
            int[] r3 = new int[r5]
            r4[r5] = r3
            int[] r6 = new int[r5]
            r8 = 2
            r4[r8] = r6
            int[] r8 = new int[r5]
            r5 = 3
            r4[r5] = r8
            int[] r8 = (int[]) r8
            r8[r2] = r11
            int[] r6 = (int[]) r6
            r6[r2] = r11
            r5 = 0
            r4[r2] = r5
            r5 = -390152321(0xffffffffe8bebf7f, float:-7.206257E24)
            r5 = r5 | r7
            int r5 = r5 * -490
            r6 = -1175660347(0xffffffffb9ecd8c5, float:-4.5174934E-4)
            int r5 = r5 + r6
            r6 = 682408281(0x28acb959, float:1.9176218E-14)
            r6 = r6 | r11
            int r6 = ~r6
            r8 = -1072560602(0xffffffffc0120626, float:-2.2816253)
            r6 = r6 | r8
            r8 = 490(0x1ea, float:6.87E-43)
            r9 = 356254291(0x153c0253, float:3.796813E-26)
            int r5 = android.support.v4.media.session.h.k(r6, r8, r5, r9)
            r6 = 13
            int r8 = r5 << 13
            int r6 = ~r8
            r6 = r6 & r5
            int r5 = ~r5
            r5 = r5 & r8
            r5 = r5 | r6
            int r6 = r5 >>> 17
            r8 = r5 & r6
            int r8 = ~r8
            r5 = r5 | r6
            r5 = r5 & r8
            r6 = 5
            int r8 = r5 << 5
            r5 = r5 ^ r8
            int[] r3 = (int[]) r3
            r13 = 0
            r3[r13] = r5
            r3 = r4
            r2 = 3
        L_0x3566:
            r4 = r3[r2]
            int[] r4 = (int[]) r4
            r2 = r4[r13]
            r4 = 2
            r5 = r3[r4]
            int[] r5 = (int[]) r5
            r5 = r5[r13]
            if (r2 == r5) goto L_0x3578
            r2 = 1
        L_0x3576:
            r5 = 1
            goto L_0x357a
        L_0x3578:
            r2 = 0
            goto L_0x3576
        L_0x357a:
            if (r2 == r5) goto L_0x4115
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r3 = new java.lang.Object[r5]     // Catch:{ all -> 0x0051 }
            r3[r13] = r2     // Catch:{ all -> 0x0051 }
            r2 = -1061919337(0xffffffffc0b46597, float:-5.637401)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0051 }
            if (r2 != 0) goto L_0x35cd
            long r4 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0051 }
            int r2 = (r4 > r30 ? 1 : (r4 == r30 ? 0 : -1))
            int r50 = 25 - r2
            int r2 = android.graphics.Color.red(r13)     // Catch:{ all -> 0x0051 }
            char r2 = (char) r2     // Catch:{ all -> 0x0051 }
            int r5 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0051 }
            r6 = 16
            int r5 = r5 >> r6
            int r5 = r5 + 1178
            r6 = 3
            byte r8 = (byte) r6     // Catch:{ all -> 0x0051 }
            int r6 = r8 + -4
            byte r6 = (byte) r6     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r15 = r6 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r8, r6, r10, r12)     // Catch:{ all -> 0x0051 }
            r4 = 0
            r6 = r12[r4]     // Catch:{ all -> 0x0051 }
            r55 = r6
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r6 = new java.lang.Class[r9]     // Catch:{ all -> 0x0051 }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0051 }
            r6[r4] = r8     // Catch:{ all -> 0x0051 }
            r53 = 271524281(0x102f21b9, float:3.4538644E-29)
            r54 = 0
            r51 = r2
            r52 = r5
            r56 = r6
            java.lang.Object r2 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x35cd:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0051 }
            r5 = 0
            java.lang.Object r2 = r2.invoke(r5, r3)     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0051 }
            long r2 = r2.longValue()     // Catch:{ all -> 0x0051 }
            r5 = -123062731(0xfffffffff8aa3635, float:-2.7618435E34)
            long r5 = (long) r5
            int r8 = android.support.v4.media.session.h.h()
            r9 = -721(0xfffffffffffffd2f, float:NaN)
            long r9 = (long) r9
            long r12 = r9 * r5
            long r9 = r9 * r2
            long r9 = r9 + r12
            r12 = 1444(0x5a4, float:2.023E-42)
            long r12 = (long) r12
            long r14 = (long) r8
            long r50 = r14 ^ r41
            long r52 = r5 ^ r41
            long r54 = r2 ^ r41
            long r56 = r52 | r54
            long r56 = r56 ^ r41
            long r50 = r50 | r56
            long r56 = r5 | r2
            long r56 = r56 ^ r41
            long r50 = r50 | r56
            long r12 = r12 * r50
            long r12 = r12 + r9
            r8 = -1444(0xfffffffffffffa5c, float:NaN)
            long r8 = (long) r8
            long r50 = r5 | r14
            long r50 = r50 ^ r41
            long r50 = r56 | r50
            long r14 = r14 | r2
            long r14 = r14 ^ r41
            long r14 = r50 | r14
            long r8 = r8 * r14
            long r8 = r8 + r12
            r10 = 722(0x2d2, float:1.012E-42)
            long r12 = (long) r10
            long r2 = r52 | r2
            long r2 = r2 ^ r41
            long r5 = r54 | r5
            long r5 = r5 ^ r41
            long r2 = r2 | r5
            long r12 = r12 * r2
            long r12 = r12 + r8
            r2 = -1142980050(0xffffffffbbdf822e, float:-0.0068209385)
            long r2 = (long) r2
            long r12 = r12 + r2
            r2 = 32
            long r5 = r12 >> r2
            int r2 = (int) r5
            r3 = -1238330984(0xffffffffb6309198, float:-2.631079E-6)
            r3 = r3 | r7
            int r3 = ~r3
            r5 = -198895428(0xfffffffff42518bc, float:-5.2321207E31)
            r5 = r5 | r11
            int r5 = ~r5
            r3 = r3 | r5
            int r3 = r3 * 210
            r5 = 402125612(0x17f7f32c, float:1.6023386E-24)
            int r3 = r3 + r5
            r5 = -34636033(0xfffffffffdef7eff, float:-3.9793112E37)
            r5 = r5 | r7
            int r5 = ~r5
            r6 = -1074071589(0xffffffffbffaf7db, float:-1.960689)
            r6 = r6 | r11
            int r6 = ~r6
            r5 = r5 | r6
            int r5 = r5 * 210
            int r5 = r5 + r3
            r2 = r2 & r5
            int r3 = (int) r12
            r5 = -1064844192(0xffffffffc087c460, float:-4.2427216)
            r5 = r5 | r7
            int r5 = ~r5
            r6 = -1792896695(0xffffffff95229149, float:-3.283025E-26)
            r5 = r5 | r6
            int r5 = r5 * -865
            r8 = 157551006(0x964099e, float:2.7449024E-33)
            int r5 = r5 + r8
            r8 = 1064844191(0x3f783b9f, float:0.96965975)
            r9 = r8 | r11
            int r9 = ~r9
            int r9 = r9 * 865
            int r9 = r9 + r5
            r5 = r6 | r7
            int r5 = ~r5
            r6 = r7 | r8
            int r6 = ~r6
            r5 = r5 | r6
            int r5 = r5 * 865
            int r5 = r5 + r9
            r3 = r3 & r5
            r2 = r2 | r3
            r3 = 2
            if (r2 != r3) goto L_0x3677
            r13 = 0
            goto L_0x3678
        L_0x3677:
            r13 = 1
        L_0x3678:
            if (r13 == 0) goto L_0x40a9
            r2 = 338797758(0x1431a4be, float:8.968706E-27)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0051 }
            if (r2 != 0) goto L_0x36be
            r3 = 0
            int r2 = android.text.TextUtils.getOffsetAfter(r1, r3)     // Catch:{ all -> 0x0051 }
            r4 = 24
            int r50 = r2 + 24
            int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0051 }
            int r2 = r2 >> r4
            int r2 = 10111 - r2
            char r2 = (char) r2     // Catch:{ all -> 0x0051 }
            int r4 = android.view.View.MeasureSpec.getSize(r3)     // Catch:{ all -> 0x0051 }
            int r4 = 1250 - r4
            r5 = 1
            byte r6 = (byte) r5     // Catch:{ all -> 0x0051 }
            int r8 = -r6
            byte r8 = (byte) r8     // Catch:{ all -> 0x0051 }
            int r15 = r8 + 1
            byte r9 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch:{ all -> 0x0051 }
            k(r6, r8, r9, r10)     // Catch:{ all -> 0x0051 }
            r3 = 0
            r5 = r10[r3]     // Catch:{ all -> 0x0051 }
            r55 = r5
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch:{ all -> 0x0051 }
            r53 = -995434352(0xffffffffc4aae090, float:-1367.0176)
            r54 = 0
            r51 = r2
            r52 = r4
            r56 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x36be:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r2 = r2.invoke(r4, r4)     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0051 }
            long r4 = r2.longValue()     // Catch:{ all -> 0x0051 }
            r2 = -664071967(0xffffffffd86b10e1, float:-1.03383091E15)
            long r8 = (long) r2
            long r12 = android.os.SystemClock.elapsedRealtime()
            int r2 = (int) r12
            r6 = -112(0xffffffffffffff90, float:NaN)
            long r12 = (long) r6
            long r14 = r12 * r8
            long r12 = r12 * r4
            long r12 = r12 + r14
            r6 = 226(0xe2, float:3.17E-43)
            long r14 = (long) r6
            long r50 = r4 ^ r41
            r52 = r4
            long r3 = (long) r2
            long r5 = r3 ^ r41
            long r5 = r50 | r5
            long r54 = r5 ^ r41
            long r54 = r8 | r54
            long r14 = r14 * r54
            long r14 = r14 + r12
            r2 = -113(0xffffffffffffff8f, float:NaN)
            long r12 = (long) r2
            long r54 = r8 ^ r41
            long r52 = r54 | r52
            long r52 = r52 ^ r41
            long r54 = r54 | r3
            long r54 = r54 ^ r41
            long r52 = r52 | r54
            long r5 = r5 | r8
            long r5 = r5 ^ r41
            long r5 = r52 | r5
            long r12 = r12 * r5
            long r12 = r12 + r14
            r2 = 113(0x71, float:1.58E-43)
            long r5 = (long) r2
            long r2 = r50 | r3
            long r2 = r2 ^ r41
            long r5 = r5 * r2
            long r5 = r5 + r12
            r2 = 976284261(0x3a30ea65, float:6.7487947E-4)
            long r2 = (long) r2
            long r5 = r5 + r2
            r2 = 32
            long r3 = r5 >> r2
            int r2 = (int) r3
            int r3 = android.os.Process.myUid()
            r4 = -134370836(0xfffffffff7fda9ec, float:-1.02898245E34)
            r4 = r4 | r3
            int r4 = ~r4
            int r8 = ~r3
            r9 = 1302855575(0x4da7ff97, float:3.52318176E8)
            r8 = r8 | r9
            int r8 = ~r8
            r4 = r4 | r8
            int r4 = r4 * -318
            r8 = -1734750(0xffffffffffe587a2, float:NaN)
            int r4 = r4 + r8
            r8 = 153615891(0x927fe13, float:2.0221359E-33)
            r8 = r8 | r3
            int r8 = ~r8
            r9 = 1149239684(0x44800184, float:1024.0474)
            r8 = r8 | r9
            int r8 = r8 * -318
            int r8 = r8 + r4
            r4 = -153615892(0xfffffffff6d801ec, float:-2.1905764E33)
            r3 = r3 | r4
            int r3 = ~r3
            r4 = -1283610520(0xffffffffb37da868, float:-5.9059317E-8)
            r3 = r3 | r4
            int r3 = r3 * 318
            int r3 = r3 + r8
            r2 = r2 & r3
            int r3 = (int) r5
            r4 = 476786717(0x1c6b301d, float:7.7817163E-22)
            r4 = r4 | r7
            int r4 = ~r4
            r5 = -960439693(0xffffffffc6c0da73, float:-24685.225)
            r4 = r4 | r5
            int r4 = r4 * 519
            r6 = 1453938690(0x56a95802, float:9.3097728E13)
            int r4 = r4 + r6
            r6 = -554960257(0xffffffffdeebfa7f, float:-8.5020215E18)
            r6 = r6 | r7
            int r6 = ~r6
            r8 = -405479437(0xffffffffe7d4dff3, float:-2.0105457E24)
            r8 = r8 | r11
            int r8 = ~r8
            r6 = r6 | r8
            int r6 = r6 * -519
            int r6 = r6 + r4
            r4 = r5 | r11
            int r4 = ~r4
            r5 = -476786718(0xffffffffe394cfe2, float:-5.4901953E21)
            r4 = r4 | r5
            int r4 = r4 * 519
            int r4 = r4 + r6
            r3 = r3 & r4
            r2 = r2 | r3
            if (r2 == 0) goto L_0x3778
            r2 = 29
            goto L_0x377a
        L_0x3778:
            r2 = 12
        L_0x377a:
            r3 = 29
            if (r2 == r3) goto L_0x4026
            r2 = 1
            long[] r3 = new long[r2]
            r4 = 624887784092251(0x238550665325b, double:3.087355866258434E-309)
            r6 = 0
            r3[r6] = r4
            int r4 = android.os.Process.myTid()
            int r4 = r4 >> 22
            int r4 = -r4
            int r4 = -r4
            int r4 = ~r4
            int r4 = 126 - r4
            java.lang.Object[] r5 = new java.lang.Object[r2]
            java.lang.String r2 = ""
            r8 = 0
            m(r8, r8, r4, r2, r5)
            r2 = r5[r6]
            java.lang.String r2 = (java.lang.String) r2
            r5 = 4
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0051 }
            r5 = 3
            r6[r5] = r3     // Catch:{ all -> 0x0051 }
            r8 = 2251799813685247(0x7ffffffffffff, double:1.1125369292536E-308)
            java.lang.Long r3 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x0051 }
            r8 = 2
            r6[r8] = r3     // Catch:{ all -> 0x0051 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0051 }
            r5 = 1
            r6[r5] = r3     // Catch:{ all -> 0x0051 }
            r3 = 0
            r6[r3] = r2     // Catch:{ all -> 0x0051 }
            r2 = 1378049443(0x52235da3, float:1.75412658E11)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0051 }
            if (r2 != 0) goto L_0x3817
            int r2 = android.graphics.Color.red(r3)     // Catch:{ all -> 0x0051 }
            r4 = 24
            int r50 = r2 + 24
            int r2 = android.graphics.Color.green(r3)     // Catch:{ all -> 0x0051 }
            r4 = 34240(0x85c0, float:4.798E-41)
            int r2 = r2 + r4
            char r2 = (char) r2     // Catch:{ all -> 0x0051 }
            int r4 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0051 }
            r5 = 16
            int r4 = r4 >> r5
            int r4 = 665 - r4
            r5 = 3
            byte r8 = (byte) r5     // Catch:{ all -> 0x0051 }
            int r5 = r8 + -4
            byte r5 = (byte) r5     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r15 = r5 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r8, r5, r10, r12)     // Catch:{ all -> 0x0051 }
            r3 = 0
            r5 = r12[r3]     // Catch:{ all -> 0x0051 }
            r55 = r5
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            r5 = 4
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x0051 }
            r5[r3] = r43     // Catch:{ all -> 0x0051 }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0051 }
            r9 = 1
            r5[r9] = r8     // Catch:{ all -> 0x0051 }
            java.lang.Class r8 = java.lang.Long.TYPE     // Catch:{ all -> 0x0051 }
            r9 = 2
            r5[r9] = r8     // Catch:{ all -> 0x0051 }
            java.lang.Class<long[]> r8 = long[].class
            r9 = 3
            r5[r9] = r8     // Catch:{ all -> 0x0051 }
            r53 = -2101864051(0xffffffff82b8198d, float:-2.7051035E-37)
            r54 = 0
            r51 = r2
            r52 = r4
            r56 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x3817:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r2 = r2.invoke(r4, r6)     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0051 }
            long r4 = r2.longValue()     // Catch:{ all -> 0x0051 }
            r2 = 57682462(0x3702a1e, float:7.057801E-37)
            long r8 = (long) r2
            r2 = 592(0x250, float:8.3E-43)
            long r12 = (long) r2
            long r12 = r12 * r8
            r2 = -590(0xfffffffffffffdb2, float:NaN)
            long r14 = (long) r2
            long r14 = r14 * r4
            long r14 = r14 + r12
            r2 = -1182(0xfffffffffffffb62, float:NaN)
            long r12 = (long) r2
            long r50 = r8 ^ r41
            long r52 = r50 | r4
            long r52 = r52 ^ r41
            long r12 = r12 * r52
            long r12 = r12 + r14
            r2 = -591(0xfffffffffffffdb1, float:NaN)
            long r14 = (long) r2
            long r52 = r4 ^ r41
            long r54 = r50 | r52
            long r54 = r54 | r48
            long r54 = r54 ^ r41
            long r4 = r4 | r8
            long r4 = r4 ^ r41
            long r4 = r54 | r4
            long r14 = r14 * r4
            long r14 = r14 + r12
            r2 = 591(0x24f, float:8.28E-43)
            long r4 = (long) r2
            long r8 = r27 | r50
            long r8 = r8 | r52
            long r4 = r4 * r8
            long r4 = r4 + r14
            r2 = 1290216814(0x4ce7256e, float:1.21187184E8)
            long r8 = (long) r2
            long r4 = r4 + r8
            r2 = 32
            long r8 = r4 >> r2
            int r2 = (int) r8
            r6 = -675612676(0xffffffffd7baf7fc, float:-4.11148495E14)
            r6 = r6 | r7
            int r6 = r6 * -490
            r8 = 1364859154(0x515a1912, float:5.8545218E10)
            int r6 = r6 + r8
            r8 = -692391332(0xffffffffd6baf25c, float:-1.02775044E14)
            r8 = r8 | r11
            int r8 = ~r8
            r9 = 16778656(0x10005a0, float:2.3513923E-38)
            r8 = r8 | r9
            r9 = 490(0x1ea, float:6.87E-43)
            r10 = 103030960(0x62420b0, float:3.0868987E-35)
            int r6 = android.support.v4.media.session.h.k(r8, r9, r6, r10)
            r2 = r2 & r6
            int r5 = (int) r4
            r4 = 74636773(0x472dde5, float:2.8548852E-36)
            r4 = r4 | r11
            int r4 = ~r4
            r6 = 1511863183(0x5a1d338f, float:1.10620652E16)
            r6 = r6 | r4
            int r6 = r6 * -220
            r8 = 1279077019(0x4c3d2a9b, float:4.9588844E7)
            int r6 = r6 + r8
            r8 = 1510810122(0x5a0d220a, float:9.9313495E15)
            r4 = r4 | r8
            r8 = 220(0xdc, float:3.08E-43)
            r9 = 1810337286(0x6be78e06, float:5.598651E26)
            int r4 = android.support.v4.media.session.h.k(r4, r8, r6, r9)
            r4 = r4 & r5
            r5 = r2 ^ r4
            r2 = r2 & r4
            r2 = r2 | r5
            if (r2 == 0) goto L_0x38aa
            r2 = 57
            goto L_0x38ac
        L_0x38aa:
            r2 = 80
        L_0x38ac:
            r4 = 57
            if (r2 == r4) goto L_0x38b2
            r13 = 0
            goto L_0x38bb
        L_0x38b2:
            int r2 = j
            int r2 = r2 + 113
            int r2 = r2 % 128
            f11182i = r2
            r13 = 1
        L_0x38bb:
            if (r13 == 0) goto L_0x3931
            r2 = 4
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r2 = 1
            int[] r4 = new int[r2]
            r1[r2] = r4
            int[] r5 = new int[r2]
            r6 = 2
            r1[r6] = r5
            int[] r6 = new int[r2]
            r2 = 3
            r1[r2] = r6
            r2 = r11 ^ 275(0x113, float:3.85E-43)
            int[] r6 = (int[]) r6
            r3 = 0
            r6[r3] = r11
            int[] r5 = (int[]) r5
            r5[r3] = r2
            r2 = 0
            r1[r3] = r2
            r2 = 248559207(0xed0b667, float:5.1451606E-30)
            r2 = r2 | r11
            int r2 = r2 * 614
            r3 = -1258871523(0xffffffffb4f7251d, float:-4.603434E-7)
            int r2 = r2 + r3
            r3 = -111695725(0xfffffffff957a893, float:-6.998518E34)
            r3 = r3 | r7
            int r3 = ~r3
            r5 = 109057636(0x6801664, float:4.818115E-35)
            r3 = r3 | r5
            r5 = 142139659(0x878e10b, float:7.489432E-34)
            r5 = r5 | r7
            int r5 = ~r5
            r3 = r3 | r5
            int r3 = r3 * -1228
            int r3 = r3 + r2
            r2 = -2638089(0xffffffffffd7bef7, float:NaN)
            r2 = r2 | r7
            int r2 = ~r2
            r5 = 251197295(0xef8f76f, float:6.137499E-30)
            r5 = r5 | r7
            int r5 = ~r5
            r2 = r2 | r5
            int r2 = r2 * 614
            int r2 = r2 + r3
            r3 = 16
            r5 = r2 | 16
            r6 = 1
            int r5 = r5 << r6
            r2 = r2 ^ r3
            int r5 = r5 - r2
            r2 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            int r5 = r5 + r2
            r2 = 13
            int r2 = r5 << 13
            r3 = r5 & r2
            int r3 = ~r3
            r2 = r2 | r5
            r2 = r2 & r3
            int r3 = r2 >>> 17
            r5 = r2 & r3
            int r5 = ~r5
            r2 = r2 | r3
            r2 = r2 & r5
            r3 = 5
            int r3 = r2 << 5
            r5 = r2 & r3
            int r5 = ~r5
            r2 = r2 | r3
            r2 = r2 & r5
            int[] r4 = (int[]) r4
            r3 = 0
            r4[r3] = r2
            return r1
        L_0x3931:
            r2 = 48
            r3 = 0
            int r4 = android.text.TextUtils.lastIndexOf(r1, r2, r3)
            int r3 = r4 * -559
            r5 = 71808(0x11880, float:1.00624E-40)
            r6 = r3 & r5
            r3 = r3 | r5
            int r6 = r6 + r3
            r3 = r7 ^ r4
            r5 = r7 & r4
            r3 = r3 | r5
            int r3 = ~r3
            int r3 = r3 * -560
            int r3 = -r3
            int r3 = -r3
            r5 = r6 & r3
            r3 = r3 | r6
            int r5 = r5 + r3
            r3 = -129(0xffffffffffffff7f, float:NaN)
            r3 = r3 | r4
            r6 = r3 ^ r11
            r3 = r3 & r11
            r3 = r3 | r6
            int r3 = ~r3
            int r3 = r3 * -560
            int r3 = r3 + r5
            int r4 = ~r4
            r4 = r4 | 128(0x80, float:1.794E-43)
            int r4 = ~r4
            int r5 = ~r11
            r6 = r5 ^ 128(0x80, float:1.794E-43)
            r8 = r5 & 128(0x80, float:1.794E-43)
            r6 = r6 | r8
            int r6 = ~r6
            r8 = r4 ^ r6
            r4 = r4 & r6
            r4 = r4 | r8
            int r4 = r4 * 560
            int r4 = r4 + r3
            r3 = 1
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r8 = "¥"
            r9 = 0
            m(r9, r9, r4, r8, r6)
            r2 = 0
            r4 = r6[r2]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ all -> 0x0051 }
            r6[r2] = r4     // Catch:{ all -> 0x0051 }
            r3 = 1072162292(0x3fe7e5f4, float:1.8117051)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0051 }
            if (r3 != 0) goto L_0x39c8
            r4 = 0
            float r3 = android.graphics.PointF.length(r4, r4)     // Catch:{ all -> 0x0051 }
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            int r50 = 23 - r3
            long r3 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0051 }
            int r8 = (r3 > r30 ? 1 : (r3 == r30 ? 0 : -1))
            int r3 = 24220 - r8
            char r3 = (char) r3     // Catch:{ all -> 0x0051 }
            long r8 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0051 }
            int r4 = (r8 > r30 ? 1 : (r8 == r30 ? 0 : -1))
            int r4 = 2020 - r4
            r2 = 0
            byte r8 = (byte) r2     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r10 = r8 + -1
            byte r10 = (byte) r10     // Catch:{ all -> 0x0051 }
            int r15 = r10 + 1
            byte r12 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r13 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r8, r10, r12, r13)     // Catch:{ all -> 0x0051 }
            r8 = r13[r2]     // Catch:{ all -> 0x0051 }
            r55 = r8
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r8 = new java.lang.Class[r9]     // Catch:{ all -> 0x0051 }
            r8[r2] = r43     // Catch:{ all -> 0x0051 }
            r53 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
            r54 = 0
            r51 = r3
            r52 = r4
            r56 = r8
            java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x39c8:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0051 }
            r4 = 0
            java.lang.Object r3 = r3.invoke(r4, r6)     // Catch:{ all -> 0x0051 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0051 }
            long r3 = r3.longValue()     // Catch:{ all -> 0x0051 }
            r6 = -544768508(0xffffffffdf877e04, float:-1.952649E19)
            long r8 = (long) r6
            long r12 = r23 * r8
            long r14 = r23 * r3
            long r14 = r14 + r12
            long r12 = r8 ^ r41
            long r23 = r3 ^ r41
            long r23 = r12 | r23
            long r23 = r23 ^ r41
            long r23 = r27 | r23
            long r30 = r8 | r3
            long r30 = r30 ^ r41
            long r23 = r23 | r30
            long r23 = r23 * r36
            long r23 = r23 + r14
            long r8 = r48 | r8
            long r8 = r8 ^ r41
            long r8 = r8 | r30
            long r8 = r8 * r45
            long r8 = r8 + r23
            long r12 = r12 | r27
            long r12 = r12 ^ r41
            long r3 = r3 | r12
            long r3 = r3 * r36
            long r3 = r3 + r8
            r6 = -199284132(0xfffffffff41f2a5c, float:-5.044155E31)
            long r8 = (long) r6
            long r3 = r3 + r8
            r6 = 32
            long r8 = r3 >> r6
            int r6 = (int) r8
            java.lang.Runtime r8 = java.lang.Runtime.getRuntime()
            long r8 = r8.maxMemory()
            int r9 = (int) r8
            int r8 = ~r9
            r10 = -1001968653(0xffffffffc4472bf3, float:-796.6867)
            r10 = r10 | r8
            int r10 = ~r10
            r12 = 570971136(0x22085400, float:1.8475906E-18)
            r10 = r10 | r12
            r12 = -4260243(0xffffffffffbefe6d, float:NaN)
            r9 = r9 | r12
            int r9 = ~r9
            r10 = r10 | r9
            int r10 = r10 * -713
            r12 = 1775168008(0x69ceea08, float:3.1267988E25)
            int r10 = r10 + r12
            int r9 = r9 * 1426
            int r9 = r9 + r10
            r10 = -435257759(0xffffffffe60e7e61, float:-1.6822683E23)
            r8 = r8 | r10
            int r8 = ~r8
            int r8 = r8 * 713
            int r8 = r8 + r9
            r6 = r6 & r8
            int r4 = (int) r3
            r3 = -1128384357(0xffffffffbcbe389b, float:-0.023220351)
            r8 = r3 | r11
            int r8 = ~r8
            r9 = 1124188768(0x4301c260, float:129.75928)
            r8 = r8 | r9
            int r8 = r8 * 336
            r9 = -501357939(0xffffffffe21de28d, float:-7.281159E20)
            int r8 = r8 + r9
            r9 = 1729356529(0x6713e2f1, float:6.983742E23)
            r10 = r9 | r11
            int r10 = ~r10
            r12 = -1733552118(0xffffffff98ac180a, float:-4.448523E-24)
            r10 = r10 | r12
            int r10 = r10 * -168
            int r10 = r10 + r8
            r8 = r7 | r9
            int r8 = ~r8
            r3 = r3 | r8
            int r3 = r3 * 168
            int r3 = r3 + r10
            r3 = r3 & r4
            r3 = r3 | r6
            if (r3 == 0) goto L_0x3a64
            r13 = 1
            goto L_0x3a65
        L_0x3a64:
            r13 = 0
        L_0x3a65:
            if (r13 != 0) goto L_0x3fc2
            int r3 = j
            r4 = r3 & 107(0x6b, float:1.5E-43)
            r3 = r3 | 107(0x6b, float:1.5E-43)
            int r4 = r4 + r3
            int r3 = r4 % 128
            f11182i = r3
            r3 = 2
            int r4 = r4 % r3
            if (r4 == 0) goto L_0x3b7a
            r3 = 1686235882(0x6481eaea, float:1.9172459E22)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0051 }
            if (r3 != 0) goto L_0x3ac2
            int r3 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0051 }
            r4 = 24
            int r3 = r3 >> r4
            int r50 = 23 - r3
            r2 = 48
            r3 = 0
            int r2 = android.text.TextUtils.lastIndexOf(r1, r2, r3, r3)     // Catch:{ all -> 0x0051 }
            r4 = 1
            int r2 = r2 + r4
            char r2 = (char) r2     // Catch:{ all -> 0x0051 }
            int r4 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0051 }
            byte r4 = (byte) r4     // Catch:{ all -> 0x0051 }
            int r4 = r4 + 1758
            byte[] r6 = $$a     // Catch:{ all -> 0x0051 }
            int r6 = r6.length     // Catch:{ all -> 0x0051 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x0051 }
            r8 = 5
            int r9 = r6 + -5
            byte r8 = (byte) r9     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r15 = r8 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r6, r8, r10, r12)     // Catch:{ all -> 0x0051 }
            r3 = 0
            r6 = r12[r3]     // Catch:{ all -> 0x0051 }
            r55 = r6
            java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r6 = new java.lang.Class[r3]     // Catch:{ all -> 0x0051 }
            r53 = -1273319740(0xffffffffb41aaec4, float:-1.4405947E-7)
            r54 = 0
            r51 = r2
            r52 = r4
            r56 = r6
            java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0051 }
        L_0x3ac2:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0051 }
            r2 = 0
            java.lang.Object r3 = r3.invoke(r2, r2)     // Catch:{ all -> 0x0051 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0051 }
            long r2 = r3.longValue()     // Catch:{ all -> 0x0051 }
            r4 = -644475330(0xffffffffd996163e, float:-5.2807128E15)
            long r9 = (long) r4
            r4 = 319(0x13f, float:4.47E-43)
            long r12 = (long) r4
            long r12 = r12 * r9
            r4 = -317(0xfffffffffffffec3, float:NaN)
            long r14 = (long) r4
            long r14 = r14 * r2
            long r14 = r14 + r12
            r4 = -318(0xfffffffffffffec2, float:NaN)
            long r12 = (long) r4
            long r23 = r2 ^ r41
            long r25 = r9 ^ r41
            long r25 = r25 | r27
            long r25 = r25 ^ r41
            long r25 = r23 | r25
            long r12 = r12 * r25
            long r12 = r12 + r14
            r4 = 318(0x13e, float:4.46E-43)
            long r14 = (long) r4
            long r25 = r23 | r27
            long r25 = r25 ^ r41
            long r30 = r48 | r9
            long r30 = r30 | r2
            long r30 = r30 ^ r41
            long r25 = r25 | r30
            long r25 = r25 * r14
            long r25 = r25 + r12
            long r12 = r23 | r48
            long r12 = r12 | r9
            long r12 = r12 ^ r41
            long r2 = r2 | r9
            long r2 = r2 | r27
            long r2 = r2 ^ r41
            long r2 = r2 | r12
            long r14 = r14 * r2
            long r14 = r14 + r25
            r2 = 1153695674(0x44c3ffba, float:1567.9915)
            long r2 = (long) r2
            long r14 = r14 + r2
            r2 = 92
            long r2 = r14 >> r2
            int r3 = (int) r2
            r2 = -454517828(0xffffffffe4e89bbc, float:-3.4326932E22)
            r4 = r2 | r7
            int r4 = ~r4
            r6 = -982708584(0xffffffffc56d0e98, float:-3792.912)
            r9 = r6 | r11
            int r9 = ~r9
            r4 = r4 | r9
            int r4 = r4 * -370
            r9 = 635053406(0x25da255e, float:3.7842293E-16)
            int r4 = r4 + r9
            r6 = r6 | r7
            int r6 = ~r6
            r2 = r2 | r11
            int r2 = ~r2
            r2 = r2 | r6
            r6 = -999814504(0xffffffffc4680a98, float:-928.1655)
            r2 = r2 | r6
            r6 = -370(0xfffffffffffffe8e, float:NaN)
            r9 = -564179024(0xffffffffde5f4fb0, float:-4.02281838E18)
            int r2 = android.support.v4.media.session.h.k(r2, r6, r4, r9)
            r2 = r2 & r3
            int r3 = (int) r14
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
            long r9 = r4.totalMemory()
            int r4 = (int) r9
            r6 = -2113592759(0xffffffff82052249, float:-9.781136E-38)
            r9 = r4 | r6
            int r9 = r9 * 988
            r10 = -153911371(0xfffffffff6d37fb5, float:-2.1448532E33)
            int r9 = r9 + r10
            int r10 = ~r4
            r12 = -1843059121(0xffffffff9225264f, float:-5.211204E-28)
            r12 = r12 | r10
            int r12 = ~r12
            r13 = 135299072(0x8108000, float:4.3483887E-34)
            r12 = r12 | r13
            int r12 = r12 * -1976
            int r12 = r12 + r9
            r9 = -405832711(0xffffffffe7cf7bf9, float:-1.9596335E24)
            r4 = r4 | r9
            int r4 = ~r4
            r4 = r4 | r6
            r6 = 405832710(0x18308406, float:2.2814122E-24)
            r6 = r6 | r10
            int r6 = ~r6
            r4 = r4 | r6
            int r4 = r4 * 988
            int r4 = r4 + r12
            r3 = r3 & r4
            r4 = r2 ^ r3
            r2 = r2 & r3
            r2 = r2 | r4
            if (r2 == 0) goto L_0x3d2c
            goto L_0x3c77
        L_0x3b7a:
            r2 = 1686235882(0x6481eaea, float:1.9172459E22)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0051 }
            if (r2 != 0) goto L_0x3bc4
            int r2 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0051 }
            r3 = 16
            int r2 = r2 >> r3
            int r45 = 23 - r2
            int r2 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0051 }
            int r2 = r2 >> r3
            char r2 = (char) r2     // Catch:{ all -> 0x0051 }
            r3 = 48
            r4 = 0
            int r3 = android.text.TextUtils.lastIndexOf(r1, r3, r4)     // Catch:{ all -> 0x0051 }
            int r3 = r3 + 1758
            byte[] r6 = $$a     // Catch:{ all -> 0x0051 }
            int r6 = r6.length     // Catch:{ all -> 0x0051 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x0051 }
            r8 = 5
            int r9 = r6 + -5
            byte r8 = (byte) r9     // Catch:{ all -> 0x0051 }
            r9 = 1
            int r15 = r8 + 1
            byte r10 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0051 }
            k(r6, r8, r10, r12)     // Catch:{ all -> 0x0051 }
            r4 = 0
            r6 = r12[r4]     // Catch:{ all -> 0x0051 }
            r50 = r6
            java.lang.String r50 = (java.lang.String) r50     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r6 = new java.lang.Class[r4]     // Catch:{ all -> 0x0051 }
            r48 = -1273319740(0xffffffffb41aaec4, float:-1.4405947E-7)
            r49 = 0
            r46 = r2
            r47 = r3
            r51 = r6
            java.lang.Object r2 = com.facetec.sdk.jf.c(r45, r46, r47, r48, r49, r50, r51)     // Catch:{ all -> 0x0051 }
        L_0x3bc4:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0051 }
            r3 = 0
            java.lang.Object r2 = r2.invoke(r3, r3)     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0051 }
            long r2 = r2.longValue()     // Catch:{ all -> 0x0051 }
            r6 = -1052309867(0xffffffffc1470695, float:-12.439107)
            long r8 = (long) r6
            r6 = 70
            long r12 = (long) r6
            long r12 = r12 * r8
            r6 = -68
            long r14 = (long) r6
            long r14 = r14 * r2
            long r14 = r14 + r12
            r6 = 69
            long r12 = (long) r6
            long r23 = r8 ^ r41
            long r25 = r2 ^ r41
            long r30 = r23 | r25
            long r30 = r30 | r27
            long r30 = r30 ^ r41
            long r36 = r8 | r2
            long r36 = r36 | r27
            long r36 = r36 ^ r41
            long r30 = r30 | r36
            long r30 = r30 * r12
            long r30 = r30 + r14
            r6 = -69
            long r14 = (long) r6
            long r36 = r23 | r2
            long r36 = r36 ^ r41
            long r23 = r23 | r27
            long r23 = r23 ^ r41
            long r23 = r36 | r23
            long r2 = r2 | r27
            long r2 = r2 ^ r41
            long r2 = r23 | r2
            long r14 = r14 * r2
            long r14 = r14 + r30
            long r2 = r25 | r8
            long r2 = r2 ^ r41
            long r12 = r12 * r2
            long r12 = r12 + r14
            r2 = 1561530211(0x5d130f63, float:6.6229983E17)
            long r2 = (long) r2
            long r12 = r12 + r2
            r2 = 32
            long r8 = r12 >> r2
            int r2 = (int) r8
            long r8 = android.os.SystemClock.elapsedRealtime()
            int r3 = (int) r8
            int r6 = ~r3
            r8 = -168821763(0xfffffffff5effbfd, float:-6.0843256E32)
            r8 = r8 | r6
            int r8 = ~r8
            r9 = -2142818(0xffffffffffdf4d9e, float:NaN)
            r9 = r9 | r3
            int r9 = ~r9
            r8 = r8 | r9
            int r8 = r8 * 988
            r9 = -434675386(0xffffffffe6176146, float:-1.7871793E23)
            int r8 = r8 + r9
            r9 = -1608190991(0xffffffffa024f3f1, float:-1.3972054E-19)
            r3 = r3 | r9
            int r3 = ~r3
            r9 = 1439369228(0x55cb080c, float:2.79044277E13)
            r3 = r3 | r9
            r9 = -2142818(0xffffffffffdf4d9e, float:NaN)
            r6 = r6 | r9
            int r6 = ~r6
            r3 = r3 | r6
            int r3 = r3 * 988
            int r3 = r3 + r8
            r2 = r2 & r3
            int r3 = (int) r12
            long r8 = android.os.SystemClock.uptimeMillis()
            int r6 = (int) r8
            int r8 = ~r6
            r9 = -922827352(0xffffffffc8fec5a8, float:-521773.25)
            r9 = r9 | r8
            int r9 = ~r9
            r10 = 553656325(0x21002005, float:4.3410464E-19)
            r9 = r9 | r10
            int r9 = r9 * 184
            r10 = 721379005(0x2aff5ebd, float:4.5362837E-13)
            int r9 = r9 + r10
            r10 = 145228032(0x8a80100, float:1.0111367E-33)
            r6 = r6 | r10
            int r6 = r6 * -184
            int r6 = r6 + r9
            r9 = 514399058(0x1ea91b52, float:1.790487E-20)
            r8 = r8 | r9
            int r8 = ~r8
            int r8 = r8 * 184
            int r8 = r8 + r6
            r3 = r3 & r8
            r6 = r2 ^ r3
            r2 = r2 & r3
            r2 = r2 | r6
            if (r2 == 0) goto L_0x3d2c
        L_0x3c77:
            int r1 = f11182i
            int r1 = r1 + 97
            int r1 = r1 % 128
            j = r1
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r3 = new int[r2]
            r6 = 2
            r1[r6] = r3
            int[] r6 = new int[r2]
            r2 = 3
            r1[r2] = r6
            r2 = r11 & -274(0xfffffffffffffeee, float:NaN)
            r7 = r7 & 273(0x111, float:3.83E-43)
            r2 = r2 | r7
            int[] r6 = (int[]) r6
            r4 = 0
            r6[r4] = r11
            int[] r3 = (int[]) r3
            r3[r4] = r2
            r2 = 0
            r1[r4] = r2
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            int r2 = r2.getPriority()
            int r3 = ~r2
            r4 = -463173948(0xffffffffe46486c4, float:-1.6862274E22)
            r6 = r4 | r3
            int r6 = ~r6
            r7 = -209338564(0xfffffffff385bf3c, float:-2.119306E31)
            r8 = r2 | r7
            int r8 = ~r8
            r6 = r6 | r8
            int r6 = r6 * 333
            r8 = -354531055(0xffffffffeade4911, float:-1.3436329E26)
            int r6 = r6 + r8
            r2 = r2 | r4
            int r2 = ~r2
            r3 = r3 | r7
            int r3 = ~r3
            r2 = r2 | r3
            int r2 = r2 * 333
            int r2 = r2 + r6
            int r3 = r2 * -755
            r4 = -12080(0xffffffffffffd0d0, float:NaN)
            r6 = r4 & r3
            r3 = r3 | r4
            int r6 = r6 + r3
            r3 = -17
            int r4 = ~r2
            r3 = r3 | r4
            int r3 = ~r3
            int r3 = r3 * 1512
            int r3 = -r3
            int r3 = -r3
            int r3 = ~r3
            int r6 = r6 - r3
            r3 = 1
            int r6 = r6 - r3
            int r3 = ~r2
            r4 = -17
            r7 = r4 ^ r3
            r3 = r3 & r4
            r3 = r3 | r7
            int r3 = ~r3
            r4 = 16
            r7 = r2 ^ 16
            r2 = r2 & r4
            r2 = r2 | r7
            r4 = r2 ^ r11
            r7 = r2 & r11
            r4 = r4 | r7
            int r4 = ~r4
            r7 = r3 ^ r4
            r3 = r3 & r4
            r3 = r3 | r7
            int r3 = r3 * -756
            r4 = r6 | r3
            r7 = 1
            int r4 = r4 << r7
            r3 = r3 ^ r6
            int r4 = r4 - r3
            r3 = r2 ^ r5
            r2 = r2 & r5
            r2 = r2 | r3
            int r2 = r2 * 756
            int r2 = ~r2
            int r4 = r4 - r2
            int r4 = r4 - r7
            r2 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            r3 = r4 & r2
            r2 = r2 | r4
            int r3 = r3 + r2
            r2 = 13
            int r2 = r3 << 13
            r4 = r3 & r2
            int r4 = ~r4
            r2 = r2 | r3
            r2 = r2 & r4
            int r3 = r2 >>> 17
            int r4 = ~r3
            r4 = r4 & r2
            int r2 = ~r2
            r2 = r2 & r3
            r2 = r2 | r4
            r3 = 5
            int r3 = r2 << 5
            r4 = r2 & r3
            int r4 = ~r4
            r2 = r2 | r3
            r2 = r2 & r4
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x3d2c:
            r3 = -1973610220(0xffffffff8a5d1914, float:-1.06454796E-32)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0051 }
            if (r3 != 0) goto L_0x3d76
            int r3 = android.os.Process.myTid()     // Catch:{ all -> 0x0051 }
            int r3 = r3 >> 22
            int r45 = 23 - r3
            r2 = 0
            int r1 = android.text.TextUtils.indexOf(r1, r1, r2, r2)     // Catch:{ all -> 0x0051 }
            r3 = 36277(0x8db5, float:5.0835E-41)
            int r3 = r3 - r1
            char r1 = (char) r3     // Catch:{ all -> 0x0051 }
            int r3 = android.view.View.MeasureSpec.getSize(r2)     // Catch:{ all -> 0x0051 }
            int r2 = r3 + 1466
            int r3 = $$b     // Catch:{ all -> 0x0051 }
            r4 = 3
            r3 = r3 & r4
            byte r3 = (byte) r3     // Catch:{ all -> 0x0051 }
            int r5 = r3 + -3
            byte r4 = (byte) r5     // Catch:{ all -> 0x0051 }
            r5 = 1
            int r15 = r4 + 1
            byte r6 = (byte) r15     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x0051 }
            k(r3, r4, r6, r8)     // Catch:{ all -> 0x0051 }
            r3 = 0
            r4 = r8[r3]     // Catch:{ all -> 0x0051 }
            r50 = r4
            java.lang.String r50 = (java.lang.String) r50     // Catch:{ all -> 0x0051 }
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ all -> 0x0051 }
            r48 = 1522949434(0x5ac65d3a, float:2.79172745E16)
            r49 = 0
            r46 = r1
            r47 = r2
            r51 = r4
            java.lang.Object r3 = com.facetec.sdk.jf.c(r45, r46, r47, r48, r49, r50, r51)     // Catch:{ all -> 0x0051 }
        L_0x3d76:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0051 }
            r1 = 0
            java.lang.Object r2 = r3.invoke(r1, r1)     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0051 }
            long r1 = r2.longValue()     // Catch:{ all -> 0x0051 }
            r3 = -61724806(0xfffffffffc52277a, float:-4.364732E36)
            long r3 = (long) r3
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            long r5 = r5.getId()
            int r6 = (int) r5
            r5 = 471(0x1d7, float:6.6E-43)
            long r8 = (long) r5
            long r14 = r8 * r3
            long r8 = r8 * r1
            long r8 = r8 + r14
            r5 = -470(0xfffffffffffffe2a, float:NaN)
            long r14 = (long) r5
            long r23 = r3 | r1
            long r23 = r23 * r14
            long r23 = r23 + r8
            long r8 = r3 ^ r41
            long r25 = r1 ^ r41
            long r8 = r8 | r25
            long r8 = r8 ^ r41
            long r5 = (long) r6
            long r27 = r25 | r5
            long r27 = r27 ^ r41
            long r8 = r8 | r27
            long r27 = r5 ^ r41
            long r27 = r27 | r3
            long r1 = r27 | r1
            long r1 = r1 ^ r41
            long r8 = r8 | r1
            long r14 = r14 * r8
            long r14 = r14 + r23
            r8 = 470(0x1d6, float:6.59E-43)
            long r8 = (long) r8
            long r3 = r25 | r3
            long r3 = r3 | r5
            long r3 = r3 ^ r41
            long r1 = r1 | r3
            long r8 = r8 * r1
            long r8 = r8 + r14
            r1 = -1544224609(0xffffffffa3f5009f, float:-2.6563216E-17)
            long r1 = (long) r1
            long r8 = r8 + r1
            r1 = 32
            long r1 = r8 >> r1
            int r2 = (int) r1
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
            long r3 = r1.freeMemory()
            int r1 = (int) r3
            r3 = -173150789(0xfffffffff5adedbb, float:-4.4096148E32)
            r3 = r3 | r1
            r4 = 376(0x178, float:5.27E-43)
            int r3 = r3 * 376
            r4 = -2088991750(0xffffffff837c83fa, float:-7.4207646E-37)
            int r3 = r3 + r4
            int r4 = ~r1
            r5 = 670966711(0x27fe23b7, float:7.0537884E-15)
            r4 = r4 | r5
            int r4 = ~r4
            r5 = -805188600(0xffffffffd001cc08, float:-8.710529E9)
            r4 = r4 | r5
            int r4 = r4 * -376
            int r4 = r4 + r3
            r3 = -670966712(0xffffffffd801dc48, float:-5.711324E14)
            r1 = r1 | r3
            int r1 = ~r1
            r3 = 766259699(0x2dac31f3, float:1.9576318E-11)
            r1 = r1 | r3
            r3 = 376(0x178, float:5.27E-43)
            int r1 = r1 * 376
            int r1 = r1 + r4
            r1 = r1 & r2
            int r2 = (int) r8
            r3 = 836774979(0x31e02c43, float:6.52429E-9)
            r3 = r3 | r7
            int r3 = ~r3
            r4 = 600451430(0x23ca2966, float:2.1918417E-17)
            r3 = r3 | r4
            int r3 = r3 * -983
            r5 = 749420840(0x2cab4128, float:4.867346E-12)
            int r3 = r3 + r5
            r4 = r4 | r7
            int r4 = ~r4
            r5 = 270533633(0x10200401, float:3.155752E-29)
            r4 = r4 | r5
            int r4 = r4 * 983
            int r4 = r4 + r3
            r2 = r2 & r4
            r3 = r1 ^ r2
            r1 = r1 & r2
            r1 = r1 | r3
            if (r1 == 0) goto L_0x3e86
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r4 = new int[r2]
            r5 = 2
            r1[r5] = r4
            int[] r5 = new int[r2]
            r2 = 3
            r1[r2] = r5
            r2 = r11 & 279(0x117, float:3.91E-43)
            int r2 = ~r2
            r6 = r11 | 279(0x117, float:3.91E-43)
            r2 = r2 & r6
            int[] r5 = (int[]) r5
            r6 = 0
            r5[r6] = r11
            int[] r4 = (int[]) r4
            r4[r6] = r2
            r2 = 0
            r1[r6] = r2
            r2 = -70648121(0xfffffffffbc9fec7, float:-2.0976383E36)
            r2 = r2 | r11
            int r2 = ~r2
            r4 = 68419584(0x4140000, float:1.7397316E-36)
            r2 = r2 | r4
            int r2 = r2 * -283
            r4 = -1858258825(0xffffffff913d3877, float:-1.4926871E-28)
            int r2 = r2 + r4
            r4 = -2228537(0xffffffffffddfec7, float:NaN)
            r4 = r4 | r11
            int r4 = ~r4
            r5 = 283(0x11b, float:3.97E-43)
            r6 = 16
            int r2 = android.support.v4.media.session.h.k(r4, r5, r2, r6)
            r4 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            r5 = r2 ^ r4
            r2 = r2 & r4
            r4 = 1
            int r2 = r2 << r4
            int r5 = r5 + r2
            r2 = 13
            int r2 = r5 << 13
            r2 = r2 ^ r5
            int r4 = r2 >>> 17
            int r5 = ~r4
            r5 = r5 & r2
            int r2 = ~r2
            r2 = r2 & r4
            r2 = r2 | r5
            r4 = 5
            int r4 = r2 << 5
            int r5 = ~r4
            r5 = r5 & r2
            int r2 = ~r2
            r2 = r2 & r4
            r2 = r2 | r5
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x3e86:
            r1 = 4
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x0051 }
            r1 = 16777216(0x1000000, float:2.3509887E-38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0051 }
            r3 = 3
            r2[r3] = r1     // Catch:{ all -> 0x0051 }
            r1 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0051 }
            r3 = 2
            r2[r3] = r1     // Catch:{ all -> 0x0051 }
            r1 = 1
            r2[r1] = r78     // Catch:{ all -> 0x0051 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r77)     // Catch:{ all -> 0x0051 }
            r3 = 0
            r2[r3] = r1     // Catch:{ all -> 0x0051 }
            r1 = 2007935931(0x77aeabbb, float:7.0854903E33)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0051 }
            if (r1 != 0) goto L_0x3f07
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0051 }
            r4 = 16
            int r1 = r1 >> r4
            r5 = 24
            int r23 = 24 - r1
            int r1 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)     // Catch:{ all -> 0x0051 }
            r3 = 35514(0x8aba, float:4.9766E-41)
            int r1 = r1 + r3
            char r1 = (char) r1     // Catch:{ all -> 0x0051 }
            int r3 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0051 }
            int r3 = r3 >> r4
            int r3 = 2089 - r3
            int r5 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0051 }
            int r5 = r5 >> r4
            r6 = 24
            int r5 = r5 + r6
            int r6 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0051 }
            int r6 = r6 >> r4
            char r4 = (char) r6     // Catch:{ all -> 0x0051 }
            r6 = 0
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r6)     // Catch:{ all -> 0x0051 }
            int r8 = r8 + 2065
            java.lang.Object r4 = com.facetec.sdk.jf.e(r5, r4, r8)     // Catch:{ all -> 0x0051 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0051 }
            r5 = 4
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x0051 }
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0051 }
            r8 = 0
            r5[r8] = r6     // Catch:{ all -> 0x0051 }
            r8 = 1
            r5[r8] = r4     // Catch:{ all -> 0x0051 }
            r4 = 2
            r5[r4] = r6     // Catch:{ all -> 0x0051 }
            r4 = 3
            r5[r4] = r6     // Catch:{ all -> 0x0051 }
            r26 = -1489637483(0xffffffffa735ef95, float:-2.5248674E-15)
            r27 = 0
            r28 = 0
            r24 = r1
            r25 = r3
            r29 = r5
            java.lang.Object r1 = com.facetec.sdk.jf.c(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ all -> 0x0051 }
        L_0x3f07:
            java.lang.reflect.Constructor r1 = (java.lang.reflect.Constructor) r1     // Catch:{ all -> 0x0051 }
            java.lang.Object r1 = r1.newInstance(r2)     // Catch:{ all -> 0x0051 }
            int r2 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x3fb8 }
            r3 = 16
            int r2 = r2 >> r3
            int r2 = -r2
            int r2 = -r2
            r3 = r2 ^ 127(0x7f, float:1.78E-43)
            r2 = r2 & 127(0x7f, float:1.78E-43)
            r4 = 1
            int r2 = r2 << r4
            int r3 = r3 + r2
            java.lang.String r2 = "§¦"
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x3fb8 }
            r4 = 0
            m(r4, r4, r3, r2, r5)     // Catch:{ all -> 0x3fb8 }
            r2 = 0
            r3 = r5[r2]     // Catch:{ all -> 0x3fb8 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x3fb8 }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x3fb8 }
            java.lang.String r4 = "市䍘撪ؔ⭱"
            int r5 = android.view.View.MeasureSpec.getMode(r2)     // Catch:{ all -> 0x3fb8 }
            int r5 = -r5
            int r5 = ~r5     // Catch:{ all -> 0x3fb8 }
            int r5 = 7516 - r5
            r6 = 1
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x3fb8 }
            l(r4, r5, r8)     // Catch:{ all -> 0x3fb8 }
            r4 = r8[r2]     // Catch:{ all -> 0x3fb8 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x3fb8 }
            r2 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r4, r2)     // Catch:{ all -> 0x3fb8 }
            r3.invoke(r1, r2)     // Catch:{ all -> 0x3fb8 }
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r4 = new int[r2]
            r5 = 2
            r1[r5] = r4
            int[] r5 = new int[r2]
            r2 = 3
            r1[r2] = r5
            int[] r5 = (int[]) r5
            r2 = 0
            r5[r2] = r11
            int[] r4 = (int[]) r4
            r4[r2] = r11
            r4 = 0
            r1[r2] = r4
            r2 = 291284924(0x115ca7bc, float:1.7406627E-28)
            r2 = r2 | r11
            int r2 = ~r2
            r4 = -327151613(0xffffffffec801003, float:-1.238545E27)
            r4 = r4 | r2
            int r4 = r4 * -814
            r5 = 1309014524(0x4e05f9fc, float:5.6193818E8)
            int r4 = r4 + r5
            r5 = 37449540(0x23b6f44, float:1.3770522E-37)
            r5 = r5 | r7
            int r5 = ~r5
            r6 = 1582852(0x182704, float:2.218048E-39)
            r5 = r5 | r6
            r2 = r2 | r5
            int r2 = r2 * 407
            int r2 = r2 + r4
            r4 = -291284925(0xffffffffeea35843, float:-2.527638E28)
            r4 = r4 | r11
            int r4 = ~r4
            r4 = r4 | r6
            r5 = -37449541(0xfffffffffdc490bb, float:-3.2660021E37)
            r5 = r5 | r11
            int r5 = ~r5
            r4 = r4 | r5
            int r4 = r4 * 407
            int r4 = r4 + r2
            r2 = 1
            int r2 = r4 << 1
            int r2 = r2 - r4
            int r2 = -r2
            int r2 = -r2
            int r2 = ~r2
            r4 = -445850042(0xffffffffe56cde46, float:-6.991117E22)
            int r4 = r4 - r2
            r2 = 13
            int r2 = r4 << 13
            r5 = r4 & r2
            int r5 = ~r5
            r2 = r2 | r4
            r2 = r2 & r5
            int r4 = r2 >>> 17
            r5 = r2 & r4
            int r5 = ~r5
            r2 = r2 | r4
            r2 = r2 & r5
            r4 = 5
            int r4 = r2 << 5
            r2 = r2 ^ r4
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x3fb8:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x3fc1
            throw r2
        L_0x3fc1:
            throw r1
        L_0x3fc2:
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r4 = new int[r2]
            r5 = 2
            r1[r5] = r4
            int[] r5 = new int[r2]
            r2 = 3
            r1[r2] = r5
            r2 = r11 & 276(0x114, float:3.87E-43)
            int r2 = ~r2
            r6 = r11 | 276(0x114, float:3.87E-43)
            r2 = r2 & r6
            int[] r5 = (int[]) r5
            r6 = 0
            r5[r6] = r11
            int[] r4 = (int[]) r4
            r4[r6] = r2
            r2 = 0
            r1[r6] = r2
            r2 = -24206743(0xfffffffffe8ea269, float:-9.479683E37)
            r2 = r2 | r7
            int r2 = ~r2
            r4 = -301195167(0xffffffffee0c2061, float:-1.0841761E28)
            r4 = r4 | r2
            int r4 = r4 * -970
            r5 = 2056467889(0x7a9335b1, float:3.821783E35)
            int r4 = r4 + r5
            r5 = 276988424(0x10828208, float:5.1476304E-29)
            r2 = r2 | r5
            int r2 = r2 * 970
            int r2 = r2 + r4
            r4 = 16
            r5 = r2 | 16
            r6 = 1
            int r5 = r5 << r6
            r2 = r2 ^ r4
            int r5 = r5 - r2
            r2 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            int r5 = r5 + r2
            r2 = 13
            int r2 = r5 << 13
            r4 = r5 & r2
            int r4 = ~r4
            r2 = r2 | r5
            r2 = r2 & r4
            int r4 = r2 >>> 17
            int r5 = ~r4
            r5 = r5 & r2
            int r2 = ~r2
            r2 = r2 & r4
            r2 = r2 | r5
            r4 = 5
            int r4 = r2 << 5
            r5 = r2 & r4
            int r5 = ~r5
            r2 = r2 | r4
            r2 = r2 & r5
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x4026:
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r3 = new int[r2]
            r4 = 2
            r1[r4] = r3
            int[] r4 = new int[r2]
            r2 = 3
            r1[r2] = r4
            r2 = r11 & -273(0xfffffffffffffeef, float:NaN)
            r5 = r7 & 272(0x110, float:3.81E-43)
            r2 = r2 | r5
            int[] r4 = (int[]) r4
            r5 = 0
            r4[r5] = r11
            int[] r3 = (int[]) r3
            r3[r5] = r2
            r2 = 0
            r1[r5] = r2
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r2 = r2.maxMemory()
            int r3 = (int) r2
            r2 = 283298232(0x10e2c9b8, float:8.945208E-29)
            r2 = r2 | r3
            r4 = 376(0x178, float:5.27E-43)
            int r2 = r2 * 376
            r4 = -698988113(0xffffffffd65649af, float:-5.8902989E13)
            int r2 = r2 + r4
            int r4 = ~r3
            r5 = 286144283(0x110e371b, float:1.1218806E-28)
            r4 = r4 | r5
            int r4 = ~r4
            r5 = 14731424(0xe0c8a0, float:2.0643122E-38)
            r4 = r4 | r5
            int r4 = r4 * -376
            int r4 = r4 + r2
            r2 = -286144284(0xffffffffeef1c8e4, float:-3.7414375E28)
            r2 = r2 | r3
            int r2 = ~r2
            r3 = -32308900(0xfffffffffe13015c, float:-4.8850893E37)
            r2 = r2 | r3
            r3 = 376(0x178, float:5.27E-43)
            int r2 = r2 * 376
            int r2 = r2 + r4
            r3 = 16
            r4 = r2 ^ 16
            r2 = r2 & r3
            r3 = 1
            int r2 = r2 << r3
            int r4 = r4 + r2
            int r2 = -r4
            int r2 = -r2
            int r2 = ~r2
            r3 = -445850042(0xffffffffe56cde46, float:-6.991117E22)
            int r3 = r3 - r2
            r2 = 13
            int r2 = r3 << 13
            r4 = r3 & r2
            int r4 = ~r4
            r2 = r2 | r3
            r2 = r2 & r4
            int r3 = r2 >>> 17
            int r4 = ~r3
            r4 = r4 & r2
            int r2 = ~r2
            r2 = r2 & r3
            r2 = r2 | r4
            r3 = 5
            int r3 = r2 << 5
            r4 = r2 & r3
            int r4 = ~r4
            r2 = r2 | r3
            r2 = r2 & r4
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x40a9:
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r3 = new int[r2]
            r4 = 2
            r1[r4] = r3
            int[] r4 = new int[r2]
            r2 = 3
            r1[r2] = r4
            r2 = r11 & -271(0xfffffffffffffef1, float:NaN)
            r5 = r7 & 270(0x10e, float:3.78E-43)
            r2 = r2 | r5
            int[] r4 = (int[]) r4
            r5 = 0
            r4[r5] = r11
            int[] r3 = (int[]) r3
            r3[r5] = r2
            r2 = 0
            r1[r5] = r2
            int r2 = android.os.Process.myPid()
            int r3 = ~r2
            r4 = -41485640(0xfffffffffd86fab8, float:-2.2427295E37)
            r5 = r4 | r3
            int r5 = ~r5
            r6 = -212349745(0xfffffffff357cccf, float:-1.709744E31)
            r7 = r6 | r2
            int r7 = ~r7
            r5 = r5 | r7
            r7 = 212349744(0xca83330, float:2.5915306E-31)
            r8 = r3 | r7
            int r8 = ~r8
            r5 = r5 | r8
            int r5 = r5 * 959
            r8 = 2034597174(0x79457d36, float:6.408888E34)
            int r5 = r5 + r8
            r3 = r3 | r6
            int r3 = ~r3
            r4 = r4 | r2
            int r4 = ~r4
            r3 = r3 | r4
            r2 = r2 | r7
            int r2 = ~r2
            r2 = r2 | r3
            r3 = 959(0x3bf, float:1.344E-42)
            r4 = -445850025(0xffffffffe56cde57, float:-6.9911246E22)
            int r2 = android.support.v4.media.session.h.k(r2, r3, r5, r4)
            r3 = 13
            int r3 = r2 << 13
            r4 = r2 & r3
            int r4 = ~r4
            r2 = r2 | r3
            r2 = r2 & r4
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x4115:
            int r1 = f11182i
            int r1 = r1 + 75
            int r2 = r1 % 128
            j = r2
            r2 = 2
            int r1 = r1 % r2
            if (r1 == 0) goto L_0x4122
            return r3
        L_0x4122:
            r1 = 0
            throw r1
        L_0x4124:
            r2 = 4
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 1
            int[] r4 = new int[r3]
            r2[r3] = r4
            int[] r4 = new int[r3]
            r5 = 2
            r2[r5] = r4
            int[] r5 = new int[r3]
            r3 = 3
            r2[r3] = r5
            r1 = r1 ^ r11
            int[] r5 = (int[]) r5
            r3 = 0
            r5[r3] = r11
            int[] r4 = (int[]) r4
            r4[r3] = r1
            r1 = 0
            r2[r3] = r1
            long r3 = android.os.SystemClock.uptimeMillis()
            int r1 = (int) r3
            int r3 = ~r1
            r4 = -454536457(0xffffffffe4e852f7, float:-3.4284983E22)
            r4 = r4 | r3
            int r4 = ~r4
            r5 = 168862976(0xa10a500, float:6.964381E-33)
            r4 = r4 | r5
            int r4 = r4 * -108
            r5 = 1696506179(0x651ea143, float:4.681929E22)
            int r4 = r4 + r5
            r5 = -708371841(0xffffffffd5c71a7f, float:-2.73645767E13)
            r5 = r5 | r1
            int r5 = ~r5
            r6 = -994045321(0xffffffffc4c01277, float:-1536.577)
            r5 = r5 | r6
            r7 = 708371840(0x2a38e580, float:1.6422107E-13)
            r3 = r3 | r7
            int r3 = ~r3
            r3 = r3 | r5
            int r3 = r3 * 54
            int r3 = r3 + r4
            r4 = 54
            r1 = r1 | r6
            r5 = 16
            int r1 = android.support.v4.media.session.h.k(r1, r4, r3, r5)
            int r1 = ~r1
            r3 = -445850042(0xffffffffe56cde46, float:-6.991117E22)
            int r3 = r3 - r1
            r1 = 13
            int r1 = r3 << 13
            r1 = r1 ^ r3
            int r3 = r1 >>> 17
            r1 = r1 ^ r3
            r3 = 5
            int r3 = r1 << 5
            r4 = r1 & r3
            int r4 = ~r4
            r1 = r1 | r3
            r1 = r1 & r4
            r3 = 1
            r3 = r2[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r1
            return r2
        L_0x4191:
            r7 = r38
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r4 = new int[r2]
            r5 = 2
            r1[r5] = r4
            int[] r5 = new int[r2]
            r2 = 3
            r1[r2] = r5
            r2 = r11 ^ 260(0x104, float:3.64E-43)
            int[] r5 = (int[]) r5
            r6 = 0
            r5[r6] = r11
            int[] r4 = (int[]) r4
            r4[r6] = r2
            r2 = 0
            r1[r6] = r2
            r2 = 684880561(0x28d272b1, float:2.3364423E-14)
            r2 = r2 | r7
            int r2 = ~r2
            r4 = 143667761(0x8903231, float:8.678485E-34)
            r4 = r4 | r2
            int r4 = r4 * -374
            r5 = 1895846157(0x7100510d, float:6.3539305E29)
            int r4 = r4 + r5
            r5 = 541212800(0x20424080, float:1.645378E-19)
            r2 = r2 | r5
            r5 = 374(0x176, float:5.24E-43)
            r6 = 16
            int r2 = android.support.v4.media.session.h.k(r2, r5, r4, r6)
            r4 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            r5 = r2 ^ r4
            r2 = r2 & r4
            r4 = 1
            int r2 = r2 << r4
            int r5 = r5 + r2
            r2 = 13
            int r2 = r5 << 13
            int r4 = ~r2
            r4 = r4 & r5
            int r5 = ~r5
            r2 = r2 & r5
            r2 = r2 | r4
            int r4 = r2 >>> 17
            r5 = r2 & r4
            int r5 = ~r5
            r2 = r2 | r4
            r2 = r2 & r5
            r4 = 5
            int r4 = r2 << 5
            r5 = r2 & r4
            int r5 = ~r5
            r2 = r2 | r4
            r2 = r2 & r5
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x41f5:
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x41fc
            throw r2
        L_0x41fc:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fa.e$7a2981e8(int, java.lang.Object):java.lang.Object[]");
    }

    public static void init$0() {
        $$a = new byte[]{32, -60, -73, -113};
        $$b = 78;
    }

    public static void init$1() {
        $$c = new byte[]{67, 81, -116, -39};
        $$d = 223;
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void k(short r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = $$a
            int r6 = 101 - r6
            int r8 = r8 * 4
            int r8 = 1 - r8
            int r7 = r7 + 4
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L_0x0013
            r3 = r6
            r6 = r8
            r4 = 0
            goto L_0x0027
        L_0x0013:
            r3 = 0
        L_0x0014:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r8) goto L_0x0023
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L_0x0023:
            int r7 = r7 + 1
            byte r3 = r0[r7]
        L_0x0027:
            int r6 = r6 + r3
            r3 = r4
            goto L_0x0014
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fa.k(short, byte, short, java.lang.Object[]):void");
    }

    private static void l(String str, int i6, Object[] objArr) {
        Object obj;
        Class<Object> cls;
        char c9 = 2;
        char c10 = 1;
        int i9 = ($11 + 25) % 128;
        $10 = i9;
        if (str != null) {
            $11 = (i9 + 37) % 128;
            obj = str.toCharArray();
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        hf hfVar = new hf();
        hfVar.f11803d = i6;
        int length = cArr.length;
        long[] jArr = new long[length];
        hfVar.f11802a = 0;
        while (true) {
            int i10 = hfVar.f11802a;
            cls = Object.class;
            if (i10 >= cArr.length) {
                break;
            }
            char c11 = cArr[i10];
            try {
                Object[] objArr2 = new Object[3];
                objArr2[c9] = hfVar;
                objArr2[c10] = hfVar;
                objArr2[0] = Integer.valueOf(c11);
                Object c12 = jf.c(-1044989401);
                if (c12 == null) {
                    byte length2 = (byte) $$c.length;
                    byte b9 = (byte) (length2 - 4);
                    c12 = jf.c((ViewConfiguration.getKeyRepeatDelay() >> 16) + 24, (char) (TextUtils.indexOf("", "", 0) + 62215), TextUtils.indexOf("", "") + 1591, 288226825, false, $$e(length2, b9, (byte) b9), new Class[]{Integer.TYPE, cls, cls});
                }
                jArr[i10] = ((Long) ((Method) c12).invoke((Object) null, objArr2)).longValue() ^ (f11177a ^ 4993223195589676842L);
                Object[] objArr3 = new Object[2];
                objArr3[1] = hfVar;
                objArr3[0] = hfVar;
                Object c13 = jf.c(263167737);
                if (c13 == null) {
                    c13 = jf.c(25 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), (char) (10665 - Gravity.getAbsoluteGravity(0, 0)), 237 - TextUtils.getCapsMode("", 0, 0), -550184233, false, "H", new Class[]{cls, cls});
                }
                ((Method) c13).invoke((Object) null, objArr3);
                c9 = 2;
                c10 = 1;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        char[] cArr2 = new char[length];
        hfVar.f11802a = 0;
        while (true) {
            int i11 = hfVar.f11802a;
            if (i11 < cArr.length) {
                $11 = ($10 + 113) % 128;
                cArr2[i11] = (char) ((int) jArr[i11]);
                Object[] objArr4 = new Object[2];
                objArr4[1] = hfVar;
                objArr4[0] = hfVar;
                Object c14 = jf.c(263167737);
                if (c14 == null) {
                    c14 = jf.c(Process.getGidForName("") + 25, (char) (10664 - TextUtils.indexOf("", '0')), 237 - View.resolveSizeAndState(0, 0, 0), -550184233, false, "H", new Class[]{cls, cls});
                }
                ((Method) c14).invoke((Object) null, objArr4);
            } else {
                objArr[0] = new String(cArr2);
                return;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v23, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v24, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void m(java.lang.String r22, int[] r23, int r24, java.lang.String r25, java.lang.Object[] r26) {
        /*
            r0 = r23
            r1 = r25
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x000e
            java.lang.String r5 = "ISO-8859-1"
            byte[] r1 = r1.getBytes(r5)
        L_0x000e:
            byte[] r1 = (byte[]) r1
            if (r22 == 0) goto L_0x0017
            char[] r5 = r22.toCharArray()
            goto L_0x0019
        L_0x0017:
            r5 = r22
        L_0x0019:
            char[] r5 = (char[]) r5
            com.facetec.sdk.hj r6 = new com.facetec.sdk.hj
            r6.<init>()
            char[] r7 = f11178b
            r9 = 0
            if (r7 == 0) goto L_0x0094
            int r10 = r7.length
            char[] r11 = new char[r10]
            r12 = 0
        L_0x0029:
            if (r12 >= r10) goto L_0x0093
            int r13 = $11
            int r13 = r13 + 95
            int r13 = r13 % 128
            $10 = r13
            char r13 = r7[r12]
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ all -> 0x007d }
            java.lang.Object[] r14 = new java.lang.Object[r4]     // Catch:{ all -> 0x007d }
            r14[r3] = r13     // Catch:{ all -> 0x007d }
            r13 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
            java.lang.Object r13 = com.facetec.sdk.jf.c((int) r13)     // Catch:{ all -> 0x007d }
            if (r13 != 0) goto L_0x0080
            int r13 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x007d }
            int r13 = r13 >> 16
            int r15 = 23 - r13
            int r13 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x007d }
            int r13 = r13 >> 16
            int r13 = r13 + 7054
            char r13 = (char) r13     // Catch:{ all -> 0x007d }
            float r16 = android.graphics.PointF.length(r9, r9)     // Catch:{ all -> 0x007d }
            int r2 = (r16 > r9 ? 1 : (r16 == r9 ? 0 : -1))
            int r2 = 1710 - r2
            byte r9 = (byte) r3     // Catch:{ all -> 0x007d }
            byte r8 = (byte) r9     // Catch:{ all -> 0x007d }
            byte r3 = (byte) r8     // Catch:{ all -> 0x007d }
            java.lang.String r20 = $$e(r9, r8, r3)     // Catch:{ all -> 0x007d }
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch:{ all -> 0x007d }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x007d }
            r9 = 0
            r3[r9] = r8     // Catch:{ all -> 0x007d }
            r18 = 327672258(0x1387e1c2, float:3.4301405E-27)
            r19 = 0
            r16 = r13
            r17 = r2
            r21 = r3
            java.lang.Object r13 = com.facetec.sdk.jf.c(r15, r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x007d }
            goto L_0x0080
        L_0x007d:
            r0 = move-exception
            goto L_0x020e
        L_0x0080:
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13     // Catch:{ all -> 0x007d }
            r2 = 0
            java.lang.Object r3 = r13.invoke(r2, r14)     // Catch:{ all -> 0x007d }
            java.lang.Character r3 = (java.lang.Character) r3     // Catch:{ all -> 0x007d }
            char r2 = r3.charValue()     // Catch:{ all -> 0x007d }
            r11[r12] = r2
            int r12 = r12 + r4
            r3 = 0
            r9 = 0
            goto L_0x0029
        L_0x0093:
            r7 = r11
        L_0x0094:
            int r2 = f11179f
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x007d }
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x007d }
            r8 = 0
            r3[r8] = r2     // Catch:{ all -> 0x007d }
            r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x007d }
            if (r2 != 0) goto L_0x00d3
            long r8 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x007d }
            r10 = 0
            int r2 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            int r8 = 25 - r2
            r2 = 0
            int r9 = android.view.Gravity.getAbsoluteGravity(r2, r2)     // Catch:{ all -> 0x007d }
            int r9 = r9 + 10665
            char r9 = (char) r9     // Catch:{ all -> 0x007d }
            int r2 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x007d }
            int r2 = r2 >> 16
            int r10 = r2 + 237
            java.lang.String r13 = "D"
            java.lang.Class[] r14 = new java.lang.Class[r4]     // Catch:{ all -> 0x007d }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x007d }
            r11 = 0
            r14[r11] = r2     // Catch:{ all -> 0x007d }
            r11 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
            r12 = 0
            java.lang.Object r2 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x007d }
        L_0x00d3:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x007d }
            r8 = 0
            java.lang.Object r2 = r2.invoke(r8, r3)     // Catch:{ all -> 0x007d }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x007d }
            int r2 = r2.intValue()     // Catch:{ all -> 0x007d }
            boolean r3 = f11181h
            r8 = 2077780618(0x7bd86a8a, float:2.247394E36)
            java.lang.String r9 = ""
            java.lang.Class<java.lang.Object> r10 = java.lang.Object.class
            if (r3 == 0) goto L_0x0161
            int r0 = $11
            int r0 = r0 + 123
            int r0 = r0 % 128
            $10 = r0
            int r0 = r1.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r3 = 0
            r6.f11811a = r3
        L_0x00fb:
            int r3 = r6.f11811a
            int r5 = r6.f11812c
            if (r3 >= r5) goto L_0x0158
            int r5 = r5 - r4
            int r5 = r5 - r3
            byte r5 = r1[r5]
            int r5 = r5 + r24
            char r5 = r7[r5]
            int r5 = r5 - r2
            char r5 = (char) r5
            r0[r3] = r5
            r3 = 2
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x007d }
            r5[r4] = r6     // Catch:{ all -> 0x007d }
            r3 = 0
            r5[r3] = r6     // Catch:{ all -> 0x007d }
            java.lang.Object r11 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x007d }
            if (r11 != 0) goto L_0x014e
            int r11 = android.text.TextUtils.indexOf(r9, r9, r3)     // Catch:{ all -> 0x007d }
            int r12 = 24 - r11
            int r3 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x007d }
            int r3 = r3 >> 16
            char r13 = (char) r3     // Catch:{ all -> 0x007d }
            int r3 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x007d }
            int r3 = r3 >> 16
            int r14 = 1489 - r3
            int r3 = $$d     // Catch:{ all -> 0x007d }
            r3 = r3 & 7
            byte r3 = (byte) r3     // Catch:{ all -> 0x007d }
            r11 = 0
            byte r15 = (byte) r11     // Catch:{ all -> 0x007d }
            byte r8 = (byte) r15     // Catch:{ all -> 0x007d }
            java.lang.String r17 = $$e(r3, r15, r8)     // Catch:{ all -> 0x007d }
            r3 = 2
            java.lang.Class[] r8 = new java.lang.Class[r3]     // Catch:{ all -> 0x007d }
            r8[r11] = r10     // Catch:{ all -> 0x007d }
            r8[r4] = r10     // Catch:{ all -> 0x007d }
            r15 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r16 = 0
            r18 = r8
            java.lang.Object r11 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x007d }
        L_0x014e:
            java.lang.reflect.Method r11 = (java.lang.reflect.Method) r11     // Catch:{ all -> 0x007d }
            r3 = 0
            r11.invoke(r3, r5)     // Catch:{ all -> 0x007d }
            r8 = 2077780618(0x7bd86a8a, float:2.247394E36)
            goto L_0x00fb
        L_0x0158:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r3 = 0
            r26[r3] = r1
            return
        L_0x0161:
            r3 = 0
            boolean r1 = f11180g
            if (r1 == r4) goto L_0x0194
            int r1 = r0.length
            r6.f11812c = r1
            char[] r1 = new char[r1]
            r6.f11811a = r3
        L_0x016d:
            int r3 = r6.f11811a
            int r5 = r6.f11812c
            if (r3 >= r5) goto L_0x018b
            int r5 = r5 - r4
            int r5 = r5 - r3
            r5 = r0[r5]
            int r5 = r5 - r24
            char r5 = r7[r5]
            int r5 = r5 - r2
            char r5 = (char) r5
            r1[r3] = r5
            int r3 = r3 + r4
            r6.f11811a = r3
            int r3 = $10
            int r3 = r3 + 71
            int r3 = r3 % 128
            $11 = r3
            goto L_0x016d
        L_0x018b:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r1 = 0
            r26[r1] = r0
            return
        L_0x0194:
            r1 = 0
            int r0 = r5.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r6.f11811a = r1
        L_0x019c:
            int r1 = r6.f11811a
            int r3 = r6.f11812c
            if (r1 >= r3) goto L_0x0205
            int r8 = $11
            int r8 = r8 + 87
            int r8 = r8 % 128
            $10 = r8
            int r3 = r3 - r4
            int r3 = r3 - r1
            char r3 = r5[r3]
            int r3 = r3 - r24
            char r3 = r7[r3]
            int r3 = r3 - r2
            char r3 = (char) r3
            r0[r1] = r3
            r1 = 2
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x007d }
            r3[r4] = r6     // Catch:{ all -> 0x007d }
            r1 = 0
            r3[r1] = r6     // Catch:{ all -> 0x007d }
            r8 = 2077780618(0x7bd86a8a, float:2.247394E36)
            java.lang.Object r11 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x007d }
            if (r11 != 0) goto L_0x01fb
            int r11 = android.view.View.getDefaultSize(r1, r1)     // Catch:{ all -> 0x007d }
            int r12 = r11 + 24
            int r1 = android.view.KeyEvent.keyCodeFromString(r9)     // Catch:{ all -> 0x007d }
            char r13 = (char) r1     // Catch:{ all -> 0x007d }
            float r1 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x007d }
            r19 = 0
            int r1 = (r1 > r19 ? 1 : (r1 == r19 ? 0 : -1))
            int r14 = r1 + 1488
            int r1 = $$d     // Catch:{ all -> 0x007d }
            r1 = r1 & 7
            byte r1 = (byte) r1     // Catch:{ all -> 0x007d }
            r11 = 0
            byte r15 = (byte) r11     // Catch:{ all -> 0x007d }
            byte r8 = (byte) r15     // Catch:{ all -> 0x007d }
            java.lang.String r17 = $$e(r1, r15, r8)     // Catch:{ all -> 0x007d }
            r1 = 2
            java.lang.Class[] r8 = new java.lang.Class[r1]     // Catch:{ all -> 0x007d }
            r8[r11] = r10     // Catch:{ all -> 0x007d }
            r8[r4] = r10     // Catch:{ all -> 0x007d }
            r15 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r16 = 0
            r18 = r8
            java.lang.Object r11 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x007d }
            goto L_0x01fe
        L_0x01fb:
            r1 = 2
            r19 = 0
        L_0x01fe:
            java.lang.reflect.Method r11 = (java.lang.reflect.Method) r11     // Catch:{ all -> 0x007d }
            r8 = 0
            r11.invoke(r8, r3)     // Catch:{ all -> 0x007d }
            goto L_0x019c
        L_0x0205:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r0 = 0
            r26[r0] = r1
            return
        L_0x020e:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0215
            throw r1
        L_0x0215:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fa.m(java.lang.String, int[], int, java.lang.String, java.lang.Object[]):void");
    }

    public final String toString() {
        String str;
        int i6 = j + 85;
        f11182i = i6 % 128;
        if (i6 % 2 != 0) {
            str = this.f11185e.toString();
            int i9 = 72 / 0;
        } else {
            str = this.f11185e.toString();
        }
        int i10 = j + 103;
        f11182i = i10 % 128;
        if (i10 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final <T> fk<T> c(gj<T> gjVar) {
        fk<T> fkVar;
        j = (f11182i + 7) % 128;
        final Type a3 = gjVar.a();
        final Class<? super T> d9 = gjVar.d();
        final ei eiVar = this.f11185e.get(a3);
        if (eiVar != null) {
            return new fk<T>() {

                /* renamed from: b  reason: collision with root package name */
                public static int f11243b;

                /* renamed from: e  reason: collision with root package name */
                public static int f11244e;

                public static int e() {
                    int i6 = f11244e;
                    int i9 = i6 % 9847289;
                    f11244e = i6 + 1;
                    if (i9 != 0) {
                        return f11243b;
                    }
                    int h5 = h.h();
                    f11243b = h5;
                    return h5;
                }

                public final T a() {
                    return eiVar.d();
                }
            };
        }
        final ei eiVar2 = this.f11185e.get(d9);
        if (eiVar2 != null) {
            return new fk<T>() {

                /* renamed from: a  reason: collision with root package name */
                public static int f11195a;

                /* renamed from: e  reason: collision with root package name */
                public static int f11196e;

                public static int e() {
                    int i6 = f11195a;
                    int i9 = i6 % 9162641;
                    f11195a = i6 + 1;
                    if (i9 != 0) {
                        return f11196e;
                    }
                    int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                    f11196e = elapsedCpuTime;
                    return elapsedCpuTime;
                }

                public final T a() {
                    return eiVar2.d();
                }
            };
        }
        fk<T> fkVar2 = null;
        if (EnumSet.class.isAssignableFrom(d9)) {
            fkVar = new fk() {

                /* renamed from: d  reason: collision with root package name */
                public static int f11228d;

                /* renamed from: e  reason: collision with root package name */
                public static int f11229e;

                public static int c() {
                    int i6 = f11228d;
                    int i9 = i6 % 7629703;
                    f11228d = i6 + 1;
                    if (i9 != 0) {
                        return f11229e;
                    }
                    int priority = Thread.currentThread().getPriority();
                    f11229e = priority;
                    return priority;
                }

                public final Object a() {
                    Type type = a3;
                    if (type instanceof ParameterizedType) {
                        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                        if (type2 instanceof Class) {
                            return EnumSet.noneOf((Class) type2);
                        }
                        StringBuilder sb = new StringBuilder("Invalid EnumSet type: ");
                        sb.append(a3.toString());
                        throw new eg(sb.toString());
                    }
                    StringBuilder sb2 = new StringBuilder("Invalid EnumSet type: ");
                    sb2.append(a3.toString());
                    throw new eg(sb2.toString());
                }
            };
        } else {
            fkVar = d9 == EnumMap.class ? new fk() {

                /* renamed from: c  reason: collision with root package name */
                public static int f11236c;

                /* renamed from: e  reason: collision with root package name */
                public static int f11237e;

                public static int e() {
                    int i6 = f11237e;
                    int i9 = i6 % 8827996;
                    f11237e = i6 + 1;
                    if (i9 != 0) {
                        return f11236c;
                    }
                    int h5 = h.h();
                    f11236c = h5;
                    return h5;
                }

                public final Object a() {
                    Type type = a3;
                    if (type instanceof ParameterizedType) {
                        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                        if (type2 instanceof Class) {
                            return new EnumMap((Class) type2);
                        }
                        StringBuilder sb = new StringBuilder("Invalid EnumMap type: ");
                        sb.append(a3.toString());
                        throw new eg(sb.toString());
                    }
                    StringBuilder sb2 = new StringBuilder("Invalid EnumMap type: ");
                    sb2.append(a3.toString());
                    throw new eg(sb2.toString());
                }
            } : null;
        }
        if (fkVar != null) {
            f11182i = (j + 73) % 128;
            return fkVar;
        }
        et.c c9 = fl.c(this.f11183c, d9);
        fk<T> b9 = b(d9, c9);
        if (b9 != null) {
            return b9;
        }
        if (!Collection.class.isAssignableFrom(d9)) {
            if (Map.class.isAssignableFrom(d9)) {
                j = (f11182i + 39) % 128;
                if (ConcurrentNavigableMap.class.isAssignableFrom(d9)) {
                    fkVar2 = new fk() {

                        /* renamed from: d  reason: collision with root package name */
                        public static int f11248d;

                        /* renamed from: e  reason: collision with root package name */
                        public static int f11249e;

                        public static int d() {
                            int i6 = f11249e;
                            int i9 = i6 % 8912138;
                            f11249e = i6 + 1;
                            if (i9 != 0) {
                                return f11248d;
                            }
                            int maxMemory = (int) Runtime.getRuntime().maxMemory();
                            f11248d = maxMemory;
                            return maxMemory;
                        }

                        public final Object a() {
                            return new ConcurrentSkipListMap();
                        }
                    };
                } else if (ConcurrentMap.class.isAssignableFrom(d9)) {
                    fkVar2 = new fk() {

                        /* renamed from: c  reason: collision with root package name */
                        public static int f11254c;

                        /* renamed from: e  reason: collision with root package name */
                        public static int f11255e;

                        public static int c() {
                            int i6 = f11255e;
                            int i9 = i6 % 9319613;
                            f11255e = i6 + 1;
                            if (i9 != 0) {
                                return f11254c;
                            }
                            int uptimeMillis = (int) SystemClock.uptimeMillis();
                            f11254c = uptimeMillis;
                            return uptimeMillis;
                        }

                        public final Object a() {
                            return new ConcurrentHashMap();
                        }
                    };
                } else if (SortedMap.class.isAssignableFrom(d9)) {
                    fkVar2 = new fk() {
                        private static final byte[] $$a = null;
                        private static final int $$b = 0;
                        private static int $10 = 0;
                        private static int $11 = 1;

                        /* renamed from: a  reason: collision with root package name */
                        private static int f11188a = 1171865561;

                        /* renamed from: b  reason: collision with root package name */
                        private static byte[] f11189b = {39, -63, 35, -50, 17, 34, 35, 36, -41, 47, -12, -35, 55, -6, 28, 43, -54, 36, -8, -3, 101, 34, 35, 36, -41, 47, -12, -35, 54, -46, Framer.STDIN_REQUEST_FRAME_PREFIX, -84, 84, -95, Framer.STDIN_REQUEST_FRAME_PREFIX, 70, -70, -84, 84, -92, 90, 80, 67, 112, -109, -81, 16, -24, 84, 91, -93, 84, -83, 94, 103, -104, -87, -88, -81, 92, -92, Framer.STDIN_REQUEST_FRAME_PREFIX, -79, 64, -99, 92, 70, -66, 78, -80, -70, -87, 100, -73, 70, -126, 115, -82, 111, 117, -115, 125, -125, -119, -102, -87, 74, 118, -55, Framer.STDOUT_FRAME_PREFIX, -115, -126, 122, -115, 116, -121, -66, 65, 112, 113, 118, -123, 125, -122, -22, 24, -28, 53, 101, 97, -103, 115, 96, 121, -125, -109, 113, -100, -104, 97, -97, -105, 96, 111, 64, 119, -40, 96, 111, 96, 87, -41, 103, 105, -107, -97, 112, -100, -112, 39, -81, -119, 119, -107, 123, -116, 116, -108, Framer.EXIT_FRAME_PREFIX, 124, 92, -84, 118, -121, -102, -108, 104, 122, -102, 110, -105, Byte.MAX_VALUE, 76, -88, -108, 43, -45, 111, 96, -104, 111, -106, 101, 92, -93, -110, -109, -108, 103, -97, 100, 67, -95, 76, 72, -79, 79, 71, -80, -65, -112, 108, 67, -95, 93, -65, 69, -69, 76, 86, -84, 90, 91, -88, 88, -86, Byte.MAX_VALUE, 125, 93, -90, Byte.MIN_VALUE, -71, 76, -93, -90, 85, -80, Byte.MAX_VALUE, -126, 82, -93, -55, -55, -55, -55, -55, -55, -55, -55, -55, -55};

                        /* renamed from: c  reason: collision with root package name */
                        private static int f11190c = 299287215;

                        /* renamed from: d  reason: collision with root package name */
                        private static int f11191d = -569631570;

                        /* renamed from: e  reason: collision with root package name */
                        private static char[] f11192e = {25556, 25476, 25482, 25486, 25476, 25482, 25481, 25487, 25475, 25506, 25554, 25552, 25508, 25505, 25549, 25554, 25552, 25524, 25521, 25513, 25484, 25494, 25481, 25509, 25521, 25492, 25484, 25487, 25489, 25486, 25478, 25486, 25522, 25521, 25486, 25481, 25481, 25479, 25562, 25493, 25494, 25486, 25535, 25561, 25513, 25485, 25495, 25499, 25494, 25488, 25474, 25514, 25516, 25523, 25506, 25523, 25485, 25495, 25499, 25494, 25488, 25474, 25514, 25517, 25508, 25514, 25535, 25520, 25515, 25552, 25486, 25491, 25484, 25531, 25562, 25523, 25491, 25483, 25486, 25491, 25484, 25483, 25514, 25515, 25476, 25486, 25490, 25481, 25483, 25477, 25480, 25492, 25534, 25427, 25422, 25416, 25423, 25423, 25471, 25469, 25422, 25416, 25422, 25423, 25418, 25468, 25418, 25424, 25422, 25522, 25414, 25408, 25456, 25462, 25411, 25469, 25411, 25408, 25471, 25457, 25471, 25413, 25411, 25563, 25486, 25481, 25489, 25494, 25480, 25477, 25480, 25482, 25484, 25461, 25280, 25340, 25285, 25324, 25322, 25283, 25289, 25328, 25327, 25284, 25514, 25461, 25463, 25455, 25459, 25456, 25456, 25467, 25468, 25460, 25501, 25483, 25533, 25535, 25491, 25484, 25502, 25468, 25460, 25453, 25489, 25500, 25411, 25467, 25466, 25468, 25461, 25453, 25461, 25497, 25488, 25460, 25460, 25458};

                        /* renamed from: f  reason: collision with root package name */
                        private static int f11193f = 0;

                        /* renamed from: h  reason: collision with root package name */
                        private static int f11194h = 1;
                        private static short[] j;

                        /* JADX WARNING: Removed duplicated region for block: B:7:0x0026  */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        private static java.lang.String $$c(byte r5, byte r6, short r7) {
                            /*
                                byte[] r0 = $$a
                                int r5 = r5 * 4
                                int r1 = r5 + 1
                                int r7 = r7 * 3
                                int r7 = 3 - r7
                                int r6 = 119 - r6
                                byte[] r1 = new byte[r1]
                                r2 = -1
                                if (r0 != 0) goto L_0x0016
                                r6 = r5
                                r2 = r0
                                r3 = -1
                                r0 = r7
                                goto L_0x002d
                            L_0x0016:
                                int r2 = r2 + 1
                                byte r3 = (byte) r6
                                r1[r2] = r3
                                int r7 = r7 + 1
                                if (r2 != r5) goto L_0x0026
                                java.lang.String r5 = new java.lang.String
                                r6 = 0
                                r5.<init>(r1, r6)
                                return r5
                            L_0x0026:
                                byte r3 = r0[r7]
                                r4 = r0
                                r0 = r7
                                r7 = r3
                                r3 = r2
                                r2 = r4
                            L_0x002d:
                                int r6 = r6 + r7
                                r7 = r0
                                r0 = r2
                                r2 = r3
                                goto L_0x0016
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fa.AnonymousClass10.$$c(byte, byte, short):java.lang.String");
                        }

                        static {
                            init$0();
                        }

                        /* JADX WARNING: Removed duplicated region for block: B:91:0x0b7b A[Catch:{ all -> 0x0b9d, all -> 0x0b93, all -> 0x0b87, all -> 0x0b7d, all -> 0x0b60, all -> 0x0b55, all -> 0x0b4a, all -> 0x0b29, all -> 0x0b6d }] */
                        /* JADX WARNING: Removed duplicated region for block: B:92:0x0b7c A[Catch:{ all -> 0x0b9d, all -> 0x0b93, all -> 0x0b87, all -> 0x0b7d, all -> 0x0b60, all -> 0x0b55, all -> 0x0b4a, all -> 0x0b29, all -> 0x0b6d }] */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public static java.lang.Object[] d(android.content.Context r38, int r39, int r40) {
                            /*
                                r0 = r38
                                r1 = r39
                                r2 = r40
                                r9 = -16
                                r11 = 17
                                java.lang.String r12 = "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001"
                                java.lang.Class<java.lang.String> r13 = java.lang.String.class
                                java.lang.String r14 = ""
                                r15 = -1
                                r3 = 4
                                r17 = 3
                                r10 = 2
                                r4 = 0
                                r5 = 0
                                r6 = 1
                                if (r0 != 0) goto L_0x00a5
                                java.lang.Object[] r0 = new java.lang.Object[r3]
                                int[] r3 = new int[r6]
                                r0[r5] = r3
                                int[] r7 = new int[r6]
                                r0[r10] = r7
                                int[] r8 = new int[r6]
                                r0[r17] = r8
                                int[] r8 = (int[]) r8
                                r8[r5] = r1
                                int[] r7 = (int[]) r7
                                r7[r5] = r1
                                r0[r6] = r4
                                int r4 = ~r1
                                r7 = -286543383(0xffffffffeeebb1e9, float:-3.6472029E28)
                                r7 = r7 | r4
                                int r7 = ~r7
                                r8 = 282112(0x44e00, float:3.95323E-40)
                                r7 = r7 | r8
                                r8 = 1066545343(0x3f9230bf, float:1.1421126)
                                r8 = r8 | r4
                                int r8 = ~r8
                                r7 = r7 | r8
                                r8 = -780284074(0xffffffffd17dcf56, float:-6.8131578E10)
                                r8 = r8 | r1
                                int r8 = ~r8
                                r8 = r8 | r7
                                int r8 = r8 * 590
                                r9 = 713432407(0x2a861d57, float:2.382354E-13)
                                int r8 = r8 + r9
                                int r7 = r7 * -1180
                                int r7 = r7 + r8
                                r8 = -1066545344(0xffffffffc06dcf40, float:-3.7157745)
                                r8 = r8 | r4
                                int r8 = ~r8
                                r9 = 286543382(0x11144e16, float:1.1699203E-28)
                                r9 = r9 | r4
                                int r9 = ~r9
                                r8 = r8 | r9
                                int r8 = r8 * 590
                                int r8 = r8 + r7
                                int r7 = r8 * -782
                                int r9 = r7 << 1
                                int r9 = r9 - r7
                                int r7 = ~r8
                                int r7 = r7 * -783
                                int r7 = -r7
                                int r7 = -r7
                                r10 = r9 ^ r7
                                r7 = r7 & r9
                                int r7 = r7 << r6
                                int r10 = r10 + r7
                                int r1 = ~r1
                                r7 = r15 ^ r1
                                r1 = r1 | r7
                                r7 = r1 ^ r8
                                r1 = r1 & r8
                                r1 = r1 | r7
                                int r1 = ~r1
                                int r1 = r1 * -783
                                int r1 = ~r1
                                int r10 = r10 - r1
                                int r10 = r10 - r6
                                r1 = r4 | r8
                                int r1 = ~r1
                                r4 = r15 ^ r1
                                r1 = r1 | r4
                                int r1 = r1 * 783
                                int r1 = r1 + r10
                                int r1 = -r1
                                int r1 = -r1
                                r4 = r2 & r1
                                r1 = r1 | r2
                                int r4 = r4 + r1
                                int r1 = r4 << 13
                                r2 = r4 & r1
                                int r2 = ~r2
                                r1 = r1 | r4
                                r1 = r1 & r2
                                int r2 = r1 >>> 17
                                int r4 = ~r2
                                r4 = r4 & r1
                                int r1 = ~r1
                                r1 = r1 & r2
                                r1 = r1 | r4
                                int r2 = r1 << 5
                                int r4 = ~r2
                                r4 = r4 & r1
                                int r1 = ~r1
                                r1 = r1 & r2
                                r1 = r1 | r4
                                int[] r3 = (int[]) r3
                                r3[r5] = r1
                                return r0
                            L_0x00a5:
                                r3 = 38
                                int[] r15 = new int[]{r5, r3, r5, r5}     // Catch:{ all -> 0x0b91 }
                                java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b91 }
                                g(r6, r12, r15, r7)     // Catch:{ all -> 0x0b91 }
                                r7 = r7[r5]     // Catch:{ all -> 0x0b91 }
                                java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0b91 }
                                java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x0b91 }
                                java.lang.Object r7 = java.lang.reflect.Array.newInstance(r7, r10)     // Catch:{ all -> 0x0b91 }
                                java.lang.Object[] r7 = (java.lang.Object[]) r7     // Catch:{ all -> 0x0b91 }
                                int r15 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0b91 }
                                int r15 = r15 >> 16
                                int r8 = r15 * -963
                                r10 = r8 ^ -964(0xfffffffffffffc3c, float:NaN)
                                r8 = r8 & -964(0xfffffffffffffc3c, float:NaN)
                                int r8 = r8 << r6
                                int r10 = r10 + r8
                                r8 = r10 & 15440(0x3c50, float:2.1636E-41)
                                r10 = r10 | 15440(0x3c50, float:2.1636E-41)
                                int r8 = r8 + r10
                                int r10 = ~r15     // Catch:{ all -> 0x0b91 }
                                r24 = -17
                                r25 = r24 ^ r1
                                r26 = r24 & r1
                                r4 = r25 | r26
                                int r4 = ~r4     // Catch:{ all -> 0x0b91 }
                                r25 = r10 ^ r4
                                r4 = r4 & r10
                                r4 = r25 | r4
                                int r4 = r4 * -964
                                int r4 = -r4
                                int r4 = -r4
                                r10 = r8 | r4
                                int r10 = r10 << r6
                                r4 = r4 ^ r8
                                int r10 = r10 - r4
                                int r4 = ~r1     // Catch:{ all -> 0x0b91 }
                                r8 = r24 ^ r4
                                r24 = r24 & r4
                                r8 = r8 | r24
                                int r8 = ~r8     // Catch:{ all -> 0x0b91 }
                                r24 = -17
                                r25 = r24 ^ r15
                                r15 = r24 & r15
                                r15 = r25 | r15
                                int r15 = ~r15     // Catch:{ all -> 0x0b91 }
                                r24 = r8 ^ r15
                                r8 = r8 & r15
                                r8 = r24 | r8
                                int r8 = r8 * -964
                                int r8 = r8 + r10
                                byte r8 = (byte) r8     // Catch:{ all -> 0x0b91 }
                                int r10 = android.os.Process.myTid()     // Catch:{ all -> 0x0b91 }
                                int r10 = r10 >> 22
                                int r15 = com.facetec.sdk.nz.AnonymousClass1.b()     // Catch:{ all -> 0x0b91 }
                                int r11 = r10 * -391
                                r25 = 137220521(0x82dd1a9, float:5.230675E-34)
                                r26 = r11 & r25
                                r11 = r11 | r25
                                int r26 = r26 + r11
                                r11 = 1410333986(0x540ffd22, float:2.47370875E12)
                                r25 = r11 ^ r10
                                r27 = r11 & r10
                                r3 = r25 | r27
                                int r3 = ~r3     // Catch:{ all -> 0x0b91 }
                                r25 = -1410333987(0xffffffffabf002dd, float:-1.705382E-12)
                                r27 = r15 ^ r25
                                r15 = r15 & r25
                                r15 = r27 | r15
                                int r15 = ~r15     // Catch:{ all -> 0x0b91 }
                                r27 = r3 ^ r15
                                r3 = r3 & r15
                                r3 = r27 | r3
                                int r3 = r3 * -196
                                int r3 = -r3
                                int r3 = -r3
                                r27 = r26 ^ r3
                                r3 = r26 & r3
                                int r3 = r3 << r6
                                int r27 = r27 + r3
                                r3 = r10 | r25
                                int r3 = r3 * 392
                                int r3 = r3 + r27
                                int r10 = ~r10     // Catch:{ all -> 0x0b91 }
                                r10 = r10 | r11
                                int r10 = ~r10     // Catch:{ all -> 0x0b91 }
                                r11 = r10 ^ r15
                                r10 = r10 & r15
                                r10 = r10 | r11
                                int r10 = r10 * 196
                                int r28 = r10 + r3
                                int r3 = android.view.KeyEvent.getDeadChar(r5, r5)     // Catch:{ all -> 0x0b91 }
                                short r3 = (short) r3     // Catch:{ all -> 0x0b91 }
                                int r10 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0b91 }
                                int r10 = r10 >> 16
                                int r11 = com.facetec.sdk.ga.d.c()     // Catch:{ all -> 0x0b91 }
                                int r15 = r10 * 471
                                r5 = r15 & 7065(0x1b99, float:9.9E-42)
                                r15 = r15 | 7065(0x1b99, float:9.9E-42)
                                int r5 = r5 + r15
                                r15 = r10 ^ 15
                                r26 = r10 & 15
                                r15 = r15 | r26
                                int r15 = r15 * -470
                                int r15 = -r15
                                int r15 = -r15
                                r26 = r5 & r15
                                r5 = r5 | r15
                                int r26 = r26 + r5
                                int r5 = ~r10     // Catch:{ all -> 0x0b91 }
                                r15 = r5 ^ -16
                                r5 = r5 & r9
                                r5 = r5 | r15
                                int r5 = ~r5     // Catch:{ all -> 0x0b91 }
                                r15 = r9 | r11
                                int r15 = ~r15     // Catch:{ all -> 0x0b91 }
                                r27 = r5 ^ r15
                                r5 = r5 & r15
                                r5 = r27 | r5
                                int r15 = ~r11     // Catch:{ all -> 0x0b91 }
                                r27 = r15 ^ r10
                                r29 = r15 & r10
                                r27 = r27 | r29
                                r9 = r27 | 15
                                int r9 = ~r9     // Catch:{ all -> 0x0b91 }
                                r27 = r5 ^ r9
                                r5 = r5 & r9
                                r5 = r27 | r5
                                int r5 = r5 * -470
                                r9 = r26 ^ r5
                                r5 = r26 & r5
                                int r5 = r5 << r6
                                int r9 = r9 + r5
                                r5 = -16
                                r26 = r5 ^ r10
                                r5 = r5 & r10
                                r5 = r26 | r5
                                r26 = r5 ^ r11
                                r5 = r5 & r11
                                r5 = r26 | r5
                                int r5 = ~r5     // Catch:{ all -> 0x0b91 }
                                r11 = r15 ^ r10
                                r10 = r10 & r15
                                r10 = r10 | r11
                                r11 = r10 ^ 15
                                r10 = r10 & 15
                                r10 = r10 | r11
                                int r10 = ~r10     // Catch:{ all -> 0x0b91 }
                                r11 = r5 ^ r10
                                r5 = r5 & r10
                                r5 = r5 | r11
                                int r5 = r5 * 470
                                int r30 = r5 + r9
                                long r9 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0b91 }
                                r33 = 0
                                r5 = 1680530586(0x642adc9a, float:1.260737E22)
                                r11 = 611888706(0x2478ae42, float:5.392403E-17)
                                r26 = -1680530587(0xffffffff9bd52365, float:-3.5260767E-22)
                                int r15 = (r9 > r33 ? 1 : (r9 == r33 ? 0 : -1))
                                int r9 = -r15
                                int r10 = r9 * 477
                                r15 = r10 ^ r11
                                r10 = r10 & r11
                                int r10 = r10 << r6
                                int r15 = r15 + r10
                                int r10 = ~r9     // Catch:{ all -> 0x0b91 }
                                r11 = r10 ^ r5
                                r5 = r5 & r10
                                r5 = r5 | r11
                                int r5 = ~r5     // Catch:{ all -> 0x0b91 }
                                r10 = -1680530587(0xffffffff9bd52365, float:-3.5260767E-22)
                                r11 = r10 ^ r9
                                r10 = r10 & r9
                                r10 = r10 | r11
                                r11 = r10 ^ r1
                                r10 = r10 & r1
                                r10 = r10 | r11
                                int r10 = ~r10     // Catch:{ all -> 0x0b91 }
                                r11 = r5 ^ r10
                                r5 = r5 & r10
                                r5 = r5 | r11
                                int r5 = r5 * -476
                                r10 = r15 & r5
                                r5 = r5 | r15
                                int r10 = r10 + r5
                                r5 = r26 ^ r9
                                r11 = r26 & r9
                                r5 = r5 | r11
                                r5 = r5 | r1
                                int r5 = ~r5     // Catch:{ all -> 0x0b91 }
                                int r5 = r5 * 952
                                r11 = r10 & r5
                                r5 = r5 | r10
                                int r11 = r11 + r5
                                r5 = r26 ^ r4
                                r10 = r26 & r4
                                r5 = r5 | r10
                                r10 = r5 ^ r9
                                r5 = r5 & r9
                                r5 = r5 | r10
                                int r5 = ~r5     // Catch:{ all -> 0x0b91 }
                                int r5 = r5 * 476
                                r9 = r11 & r5
                                r5 = r5 | r11
                                int r31 = r9 + r5
                                java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b91 }
                                r27 = r8
                                r29 = r3
                                r32 = r5
                                i(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0b91 }
                                r3 = 0
                                r5 = r5[r3]     // Catch:{ all -> 0x0b91 }
                                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0b91 }
                                java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b9d }
                                r8[r3] = r5     // Catch:{ all -> 0x0b9d }
                                r5 = 38
                                int[] r9 = new int[]{r3, r5, r3, r3}     // Catch:{ all -> 0x0b9d }
                                java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b9d }
                                g(r6, r12, r9, r5)     // Catch:{ all -> 0x0b9d }
                                r5 = r5[r3]     // Catch:{ all -> 0x0b9d }
                                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0b9d }
                                java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x0b9d }
                                java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x0b9d }
                                r9[r3] = r13     // Catch:{ all -> 0x0b9d }
                                java.lang.reflect.Constructor r5 = r5.getDeclaredConstructor(r9)     // Catch:{ all -> 0x0b9d }
                                java.lang.Object r5 = r5.newInstance(r8)     // Catch:{ all -> 0x0b9d }
                                r7[r3] = r5     // Catch:{ all -> 0x0b91 }
                                java.lang.String r5 = "\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000"
                                r8 = 31
                                r9 = 9
                                r10 = 38
                                int[] r8 = new int[]{r10, r8, r9, r3}     // Catch:{ all -> 0x0b91 }
                                java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b91 }
                                g(r6, r5, r8, r9)     // Catch:{ all -> 0x0b91 }
                                r5 = r9[r3]     // Catch:{ all -> 0x0b91 }
                                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0b91 }
                                java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b93 }
                                r8[r3] = r5     // Catch:{ all -> 0x0b93 }
                                r5 = 38
                                int[] r5 = new int[]{r3, r5, r3, r3}     // Catch:{ all -> 0x0b93 }
                                java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b93 }
                                g(r6, r12, r5, r9)     // Catch:{ all -> 0x0b93 }
                                r5 = r9[r3]     // Catch:{ all -> 0x0b93 }
                                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0b93 }
                                java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x0b93 }
                                java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x0b93 }
                                r9[r3] = r13     // Catch:{ all -> 0x0b93 }
                                java.lang.reflect.Constructor r3 = r5.getDeclaredConstructor(r9)     // Catch:{ all -> 0x0b93 }
                                java.lang.Object r3 = r3.newInstance(r8)     // Catch:{ all -> 0x0b93 }
                                r7[r6] = r3     // Catch:{ all -> 0x0b91 }
                                java.lang.String r3 = "\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000"
                                r5 = 21
                                r8 = 69
                                r9 = 23
                                r10 = 0
                                int[] r8 = new int[]{r8, r9, r10, r5}     // Catch:{ all -> 0x0b87 }
                                java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b87 }
                                g(r6, r3, r8, r9)     // Catch:{ all -> 0x0b87 }
                                r3 = r9[r10]     // Catch:{ all -> 0x0b87 }
                                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0b87 }
                                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x0b87 }
                                java.lang.String r8 = "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000"
                                r9 = 92
                                r11 = 70
                                r12 = 17
                                int[] r9 = new int[]{r9, r12, r11, r10}     // Catch:{ all -> 0x0b87 }
                                java.lang.Object[] r11 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b87 }
                                g(r6, r8, r9, r11)     // Catch:{ all -> 0x0b87 }
                                r8 = r11[r10]     // Catch:{ all -> 0x0b87 }
                                java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0b87 }
                                r9 = 0
                                java.lang.reflect.Method r3 = r3.getMethod(r8, r9)     // Catch:{ all -> 0x0b87 }
                                java.lang.Object r3 = r3.invoke(r0, r9)     // Catch:{ all -> 0x0b87 }
                                java.lang.String r8 = "\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000"
                                r9 = 69
                                r10 = 23
                                r11 = 0
                                int[] r9 = new int[]{r9, r10, r11, r5}     // Catch:{ all -> 0x0b7d }
                                java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b7d }
                                g(r6, r8, r9, r10)     // Catch:{ all -> 0x0b7d }
                                r8 = r10[r11]     // Catch:{ all -> 0x0b7d }
                                java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0b7d }
                                java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x0b7d }
                                java.lang.String r9 = "\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000"
                                r10 = 109(0x6d, float:1.53E-43)
                                r12 = 14
                                r15 = 59
                                int[] r10 = new int[]{r10, r12, r15, r11}     // Catch:{ all -> 0x0b7d }
                                java.lang.Object[] r12 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b7d }
                                g(r6, r9, r10, r12)     // Catch:{ all -> 0x0b7d }
                                r9 = r12[r11]     // Catch:{ all -> 0x0b7d }
                                java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0b7d }
                                r10 = 0
                                java.lang.reflect.Method r8 = r8.getMethod(r9, r10)     // Catch:{ all -> 0x0b7d }
                                java.lang.Object r0 = r8.invoke(r0, r10)     // Catch:{ all -> 0x0b7d }
                                r8 = 2
                                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0b73 }
                                r8 = 64
                                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0b73 }
                                r9[r6] = r8     // Catch:{ all -> 0x0b73 }
                                r8 = 0
                                r9[r8] = r0     // Catch:{ all -> 0x0b73 }
                                int r0 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0b73 }
                                int r0 = r0 >> 16
                                int r0 = -r0
                                r8 = r0 ^ -101(0xffffffffffffff9b, float:NaN)
                                r0 = r0 & -101(0xffffffffffffff9b, float:NaN)
                                int r0 = r0 << r6
                                int r8 = r8 + r0
                                byte r0 = (byte) r8     // Catch:{ all -> 0x0b73 }
                                r8 = 0
                                int r10 = android.graphics.Color.argb(r8, r8, r8, r8)     // Catch:{ all -> 0x0b73 }
                                r11 = -1410333957(0xffffffffabf002fb, float:-1.7053853E-12)
                                int r28 = r11 - r10
                                r10 = 48
                                int r11 = android.text.TextUtils.lastIndexOf(r14, r10, r8)     // Catch:{ all -> 0x0b73 }
                                r8 = r11 ^ 1
                                r11 = r11 & r6
                                int r11 = r11 << r6
                                int r8 = r8 + r11
                                short r8 = (short) r8     // Catch:{ all -> 0x0b73 }
                                int r11 = android.text.TextUtils.getTrimmedLength(r14)     // Catch:{ all -> 0x0b73 }
                                int r12 = com.facetec.sdk.ea.AnonymousClass4.b()     // Catch:{ all -> 0x0b73 }
                                int r15 = r11 * -1965
                                r5 = r15 | 16728(0x4158, float:2.3441E-41)
                                int r5 = r5 << r6
                                r15 = r15 ^ 16728(0x4158, float:2.3441E-41)
                                int r5 = r5 - r15
                                r15 = -18
                                r23 = r11 ^ -18
                                r27 = r11 & -18
                                r10 = r23 | r27
                                int r10 = r10 * 983
                                int r10 = -r10
                                int r10 = -r10
                                r23 = r5 & r10
                                r5 = r5 | r10
                                int r23 = r23 + r5
                                int r5 = ~r11     // Catch:{ all -> 0x0b73 }
                                int r10 = ~r12     // Catch:{ all -> 0x0b73 }
                                r10 = r10 | r15
                                int r10 = ~r10     // Catch:{ all -> 0x0b73 }
                                r10 = r10 | r5
                                int r10 = r10 * -983
                                int r10 = -r10
                                int r10 = -r10
                                r11 = r23 | r10
                                int r11 = r11 << r6
                                r10 = r23 ^ r10
                                int r11 = r11 - r10
                                int r10 = ~r12     // Catch:{ all -> 0x0b73 }
                                r12 = r5 ^ r10
                                r10 = r10 & r5
                                r10 = r10 | r12
                                int r10 = ~r10     // Catch:{ all -> 0x0b73 }
                                r12 = 17
                                r15 = r5 ^ 17
                                r5 = r5 & r12
                                r5 = r5 | r15
                                int r5 = ~r5     // Catch:{ all -> 0x0b73 }
                                r12 = r10 ^ r5
                                r5 = r5 & r10
                                r5 = r5 | r12
                                int r5 = r5 * 983
                                int r5 = -r5
                                int r5 = -r5
                                r10 = r11 & r5
                                r5 = r5 | r11
                                int r30 = r10 + r5
                                r5 = 0
                                int r10 = android.graphics.Color.green(r5)     // Catch:{ all -> 0x0b73 }
                                int r5 = -r10
                                int r5 = -r5
                                r10 = 1680530615(0x642adcb7, float:1.2607403E22)
                                r11 = r5 & r10
                                r5 = r5 | r10
                                int r31 = r11 + r5
                                java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b73 }
                                r27 = r0
                                r29 = r8
                                r32 = r5
                                i(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0b73 }
                                r8 = 0
                                r0 = r5[r8]     // Catch:{ all -> 0x0b73 }
                                java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0b73 }
                                java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ all -> 0x0b73 }
                                int r5 = android.os.Process.getGidForName(r14)     // Catch:{ all -> 0x0b73 }
                                int r5 = -r5
                                r8 = r5 | 112(0x70, float:1.57E-43)
                                int r8 = r8 << r6
                                r5 = r5 ^ 112(0x70, float:1.57E-43)
                                int r8 = r8 - r5
                                byte r5 = (byte) r8     // Catch:{ all -> 0x0b73 }
                                int r8 = android.text.TextUtils.indexOf(r14, r14)     // Catch:{ all -> 0x0b73 }
                                r10 = -1410333951(0xffffffffabf00301, float:-1.7053859E-12)
                                int r28 = r8 + r10
                                int r8 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0b73 }
                                int r8 = r8 >> 16
                                short r8 = (short) r8     // Catch:{ all -> 0x0b73 }
                                int r11 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0b73 }
                                int r11 = r11 >> 16
                                int r12 = com.facetec.sdk.od.b()     // Catch:{ all -> 0x0b73 }
                                int r15 = r11 * -183
                                int r15 = r15 + -370
                                int r10 = ~r11
                                r27 = r10 ^ -2
                                r29 = r10 & -2
                                r6 = r27 | r29
                                int r6 = ~r6
                                int r2 = ~r12
                                r27 = r2 ^ -2
                                r29 = r2 & -2
                                r35 = r7
                                r7 = r27 | r29
                                int r7 = ~r7
                                r27 = r6 ^ r7
                                r6 = r6 & r7
                                r6 = r27 | r6
                                int r6 = r6 * 184
                                r7 = r15 ^ r6
                                r6 = r6 & r15
                                r15 = 1
                                int r6 = r6 << r15
                                int r7 = r7 + r6
                                r6 = r15 ^ r11
                                r11 = r11 & r15
                                r6 = r6 | r11
                                int r6 = ~r6
                                r6 = r6 | r12
                                int r6 = r6 * -184
                                int r6 = r6 + r7
                                r7 = r10 ^ r2
                                r2 = r2 & r10
                                r2 = r2 | r7
                                int r2 = ~r2
                                int r2 = r2 * 184
                                int r30 = r2 + r6
                                r2 = 0
                                int r6 = android.view.View.MeasureSpec.getMode(r2)     // Catch:{ all -> 0x0b6f }
                                r2 = 1680530647(0x642adcd7, float:1.2607439E22)
                                r7 = r6 & r2
                                r2 = r2 | r6
                                int r31 = r7 + r2
                                r2 = 1
                                java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch:{ all -> 0x0b6f }
                                r27 = r5
                                r29 = r8
                                r32 = r6
                                i(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0b6f }
                                r2 = 0
                                r5 = r6[r2]     // Catch:{ all -> 0x0b6f }
                                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0b6f }
                                r6 = 2
                                java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch:{ all -> 0x0b6f }
                                r7[r2] = r13     // Catch:{ all -> 0x0b6f }
                                java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0b6f }
                                r6 = 1
                                r7[r6] = r2     // Catch:{ all -> 0x0b6f }
                                java.lang.reflect.Method r0 = r0.getMethod(r5, r7)     // Catch:{ all -> 0x0b6f }
                                java.lang.Object r0 = r0.invoke(r3, r9)     // Catch:{ all -> 0x0b6f }
                                r2 = 48
                                char r3 = android.text.AndroidCharacter.getMirror(r2)     // Catch:{ all -> 0x0b6b }
                                int r2 = -r3
                                int r2 = ~r2     // Catch:{ all -> 0x0b6b }
                                int r2 = 113 - r2
                                byte r5 = (byte) r2     // Catch:{ all -> 0x0b6b }
                                r2 = 0
                                int r3 = android.view.View.getDefaultSize(r2, r2)     // Catch:{ all -> 0x0b6b }
                                r2 = -1410333957(0xffffffffabf002fb, float:-1.7053853E-12)
                                r6 = r3 ^ r2
                                r3 = r3 & r2
                                r2 = 1
                                int r3 = r3 << r2
                                int r6 = r6 + r3
                                int r2 = android.text.TextUtils.indexOf(r14, r14)     // Catch:{ all -> 0x0b6b }
                                short r7 = (short) r2     // Catch:{ all -> 0x0b6b }
                                r2 = 0
                                float r3 = android.graphics.PointF.length(r2, r2)     // Catch:{ all -> 0x0b6b }
                                int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                                int r2 = -r2
                                int r2 = ~r2     // Catch:{ all -> 0x0b6b }
                                int r8 = 13 - r2
                                r2 = 0
                                int r3 = android.text.TextUtils.indexOf(r14, r14, r2)     // Catch:{ all -> 0x0b6b }
                                int r2 = -r3
                                r3 = 1680530660(0x642adce4, float:1.2607453E22)
                                r9 = r2 & r3
                                r2 = r2 | r3
                                int r9 = r9 + r2
                                r2 = 1
                                java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x0b6b }
                                r10 = r3
                                i(r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0b6b }
                                r2 = 0
                                r3 = r3[r2]     // Catch:{ all -> 0x0b6b }
                                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0b6b }
                                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x0b6b }
                                java.lang.String r5 = "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000"
                                r6 = 123(0x7b, float:1.72E-43)
                                r7 = 10
                                int[] r6 = new int[]{r6, r7, r2, r2}     // Catch:{ all -> 0x0b6b }
                                r7 = 1
                                java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0b6b }
                                g(r7, r5, r6, r8)     // Catch:{ all -> 0x0b6b }
                                r5 = r8[r2]     // Catch:{ all -> 0x0b6b }
                                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0b6b }
                                java.lang.reflect.Field r2 = r3.getField(r5)     // Catch:{ all -> 0x0b6b }
                                java.lang.Object r0 = r2.get(r0)     // Catch:{ all -> 0x0b6b }
                                java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch:{ all -> 0x0b6b }
                                int r2 = r0.length     // Catch:{ all -> 0x0b6b }
                                r3 = 0
                            L_0x0476:
                                if (r3 >= r2) goto L_0x0b6b
                                r5 = r0[r3]     // Catch:{ all -> 0x0b6b }
                                r6 = 0
                                int r7 = android.graphics.Color.rgb(r6, r6, r6)     // Catch:{ all -> 0x0b6b }
                                int r6 = com.facetec.sdk.nz.AnonymousClass1.b()     // Catch:{ all -> 0x0b6b }
                                int r8 = r7 * 881
                                r9 = 1895862410(0x7100908a, float:6.366211E29)
                                r10 = r8 & r9
                                r8 = r8 | r9
                                int r10 = r10 + r8
                                int r8 = ~r7     // Catch:{ all -> 0x0b6b }
                                r9 = -16777259(0xfffffffffeffffd5, float:-1.7014075E38)
                                r8 = r8 | r9
                                int r8 = ~r8     // Catch:{ all -> 0x0b6b }
                                int r9 = ~r7     // Catch:{ all -> 0x0b6b }
                                r11 = r9 ^ r6
                                r12 = r9 & r6
                                r11 = r11 | r12
                                int r11 = ~r11     // Catch:{ all -> 0x0b6b }
                                r12 = r8 ^ r11
                                r8 = r8 & r11
                                r8 = r8 | r12
                                r11 = -16777259(0xfffffffffeffffd5, float:-1.7014075E38)
                                r11 = r11 | r6
                                int r11 = ~r11     // Catch:{ all -> 0x0b6b }
                                r12 = r8 ^ r11
                                r8 = r8 & r11
                                r8 = r8 | r12
                                int r8 = r8 * -880
                                int r8 = r8 + r10
                                int r10 = ~r6     // Catch:{ all -> 0x0b6b }
                                r11 = r9 ^ r10
                                r9 = r9 & r10
                                r9 = r9 | r11
                                int r9 = ~r9     // Catch:{ all -> 0x0b6b }
                                r10 = 16777258(0x100002a, float:2.3510005E-38)
                                r11 = r9 ^ r10
                                r9 = r9 & r10
                                r9 = r9 | r11
                                r10 = r7 ^ r6
                                r6 = r6 & r7
                                r6 = r6 | r10
                                int r7 = ~r6     // Catch:{ all -> 0x0b6b }
                                r10 = r9 ^ r7
                                r7 = r7 & r9
                                r7 = r7 | r10
                                int r7 = r7 * -880
                                int r7 = ~r7     // Catch:{ all -> 0x0b6b }
                                int r8 = r8 - r7
                                r7 = 1
                                int r8 = r8 - r7
                                int r6 = ~r6     // Catch:{ all -> 0x0b6b }
                                int r6 = r6 * 880
                                int r6 = -r6
                                int r6 = -r6
                                r9 = r8 ^ r6
                                r6 = r6 & r8
                                int r6 = r6 << r7
                                int r9 = r9 + r6
                                byte r6 = (byte) r9     // Catch:{ all -> 0x0b6b }
                                r8 = 0
                                int r9 = android.text.TextUtils.indexOf(r14, r14, r8)     // Catch:{ all -> 0x0b6b }
                                int r9 = -r9
                                r10 = -1410333966(0xffffffffabf002f2, float:-1.7053843E-12)
                                r11 = r9 | r10
                                int r11 = r11 << r7
                                r9 = r9 ^ r10
                                int r28 = r11 - r9
                                r9 = 48
                                int r10 = android.text.TextUtils.indexOf(r14, r9, r8)     // Catch:{ all -> 0x0b6b }
                                int r9 = -r10
                                r10 = -1
                                r11 = r9 ^ -1
                                int r9 = r9 << r7
                                int r11 = r11 + r9
                                short r7 = (short) r11     // Catch:{ all -> 0x0b6b }
                                int r9 = android.view.Gravity.getAbsoluteGravity(r8, r8)     // Catch:{ all -> 0x0b6b }
                                int r8 = -r9
                                r9 = r8 & -11
                                r8 = r8 | -11
                                int r30 = r9 + r8
                                int r8 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0b6b }
                                int r8 = r8 >> 16
                                int r8 = -r8
                                int r8 = -r8
                                r9 = 1680530689(0x642add01, float:1.2607486E22)
                                r10 = r8 & r9
                                r8 = r8 | r9
                                int r31 = r10 + r8
                                r8 = 1
                                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0b6b }
                                r27 = r6
                                r29 = r7
                                r32 = r9
                                i(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0b6b }
                                r6 = 0
                                r7 = r9[r6]     // Catch:{ all -> 0x0b6b }
                                java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0b6b }
                                r8 = 1
                                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0b60 }
                                r9[r6] = r7     // Catch:{ all -> 0x0b60 }
                                int r6 = android.widget.ExpandableListView.getPackedPositionType(r33)     // Catch:{ all -> 0x0b60 }
                                int r6 = -r6
                                r7 = r6 ^ -85
                                r6 = r6 & -85
                                int r6 = r6 << r8
                                int r7 = r7 + r6
                                byte r6 = (byte) r7     // Catch:{ all -> 0x0b60 }
                                int r7 = android.os.Process.myTid()     // Catch:{ all -> 0x0b60 }
                                int r7 = r7 >> 22
                                int r7 = -r7
                                int r8 = r7 * -716
                                r10 = -899618964(0xffffffffca60e76c, float:-3684827.0)
                                int r8 = r8 + r10
                                int r10 = ~r7     // Catch:{ all -> 0x0b60 }
                                r11 = -1410333948(0xffffffffabf00304, float:-1.7053863E-12)
                                r12 = r10 ^ r11
                                r15 = r10 & r11
                                r12 = r12 | r15
                                int r12 = r12 * -1434
                                int r12 = -r12
                                int r12 = -r12
                                r15 = r8 | r12
                                r21 = 1
                                int r15 = r15 << 1
                                r8 = r8 ^ r12
                                int r15 = r15 - r8
                                r8 = r4 ^ r11
                                r12 = r4 & r11
                                r8 = r8 | r12
                                int r8 = ~r8     // Catch:{ all -> 0x0b60 }
                                r7 = r7 | r11
                                int r12 = ~r7     // Catch:{ all -> 0x0b60 }
                                r21 = r8 ^ r12
                                r8 = r8 & r12
                                r8 = r21 | r8
                                r12 = 1410333947(0x540ffcfb, float:2.47369853E12)
                                r21 = r10 ^ r12
                                r12 = r12 & r10
                                r12 = r21 | r12
                                r21 = r12 ^ r1
                                r12 = r12 & r1
                                r12 = r21 | r12
                                int r12 = ~r12     // Catch:{ all -> 0x0b60 }
                                r8 = r8 | r12
                                int r8 = r8 * 717
                                int r8 = r8 + r15
                                r12 = 1410333947(0x540ffcfb, float:2.47369853E12)
                                r15 = r10 ^ r12
                                r10 = r10 & r12
                                r10 = r10 | r15
                                r10 = r10 | r4
                                int r10 = ~r10     // Catch:{ all -> 0x0b60 }
                                int r7 = ~r7     // Catch:{ all -> 0x0b60 }
                                r15 = r10 ^ r7
                                r7 = r7 & r10
                                r7 = r7 | r15
                                r10 = r1 ^ r11
                                r11 = r11 & r1
                                r10 = r10 | r11
                                int r10 = ~r10     // Catch:{ all -> 0x0b60 }
                                r11 = r7 ^ r10
                                r7 = r7 & r10
                                r7 = r7 | r11
                                int r7 = r7 * 717
                                int r28 = r7 + r8
                                int r7 = android.os.Process.myPid()     // Catch:{ all -> 0x0b60 }
                                int r7 = r7 >> 22
                                short r7 = (short) r7     // Catch:{ all -> 0x0b60 }
                                r8 = 0
                                int r10 = android.view.KeyEvent.getDeadChar(r8, r8)     // Catch:{ all -> 0x0b60 }
                                r8 = r10 ^ 21
                                r11 = 21
                                r10 = r10 & r11
                                r15 = 1
                                int r10 = r10 << r15
                                int r30 = r8 + r10
                                int r8 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0b60 }
                                int r8 = r8 >> 16
                                r10 = 1680530693(0x642add05, float:1.260749E22)
                                int r31 = r10 - r8
                                java.lang.Object[] r8 = new java.lang.Object[r15]     // Catch:{ all -> 0x0b60 }
                                r27 = r6
                                r29 = r7
                                r32 = r8
                                i(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0b60 }
                                r6 = 0
                                r7 = r8[r6]     // Catch:{ all -> 0x0b60 }
                                java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0b60 }
                                java.lang.Class r6 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x0b60 }
                                long r7 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0b60 }
                                int r10 = (r7 > r33 ? 1 : (r7 == r33 ? 0 : -1))
                                int r7 = ~r10     // Catch:{ all -> 0x0b60 }
                                int r7 = -82 - r7
                                byte r7 = (byte) r7     // Catch:{ all -> 0x0b60 }
                                int r8 = android.os.Process.myTid()     // Catch:{ all -> 0x0b60 }
                                int r8 = r8 >> 22
                                int r8 = -r8
                                int r10 = com.facetec.sdk.nt.AnonymousClass1.d()     // Catch:{ all -> 0x0b60 }
                                int r15 = r8 * 399
                                r21 = -82530673(0xfffffffffb14ae8f, float:-7.720004E35)
                                r26 = r15 & r21
                                r15 = r15 | r21
                                int r26 = r26 + r15
                                int r15 = ~r8     // Catch:{ all -> 0x0b60 }
                                r21 = -1410333951(0xffffffffabf00301, float:-1.7053859E-12)
                                r27 = r15 ^ r21
                                r28 = r15 & r21
                                r11 = r27 | r28
                                int r11 = ~r11     // Catch:{ all -> 0x0b60 }
                                r20 = 1410333950(0x540ffcfe, float:2.47369931E12)
                                r27 = r20 ^ r8
                                r28 = r20 & r8
                                r12 = r27 | r28
                                int r12 = ~r12     // Catch:{ all -> 0x0b60 }
                                r27 = r11 ^ r12
                                r11 = r11 & r12
                                r11 = r27 | r11
                                r12 = r20 ^ r10
                                r27 = r20 & r10
                                r12 = r12 | r27
                                int r12 = ~r12     // Catch:{ all -> 0x0b60 }
                                r27 = r11 ^ r12
                                r11 = r11 & r12
                                r11 = r27 | r11
                                int r11 = r11 * 398
                                int r11 = -r11
                                int r11 = -r11
                                int r11 = ~r11     // Catch:{ all -> 0x0b60 }
                                int r26 = r26 - r11
                                r11 = 1
                                int r26 = r26 + -1
                                r12 = -1410333951(0xffffffffabf00301, float:-1.7053859E-12)
                                r27 = r8 ^ r12
                                r28 = r8 & r12
                                r12 = r27 | r28
                                int r12 = r12 * -1194
                                r27 = r26 | r12
                                int r27 = r27 << 1
                                r11 = r26 ^ r12
                                int r27 = r27 - r11
                                int r10 = ~r10     // Catch:{ all -> 0x0b60 }
                                r11 = 1410333950(0x540ffcfe, float:2.47369931E12)
                                r12 = r11 ^ r10
                                r10 = r10 & r11
                                r10 = r10 | r12
                                int r10 = ~r10     // Catch:{ all -> 0x0b60 }
                                r12 = -1410333951(0xffffffffabf00301, float:-1.7053859E-12)
                                r20 = r15 ^ r12
                                r15 = r15 & r12
                                r12 = r20 | r15
                                int r12 = ~r12     // Catch:{ all -> 0x0b60 }
                                r10 = r10 | r12
                                r8 = r8 | r11
                                int r8 = ~r8     // Catch:{ all -> 0x0b60 }
                                r11 = r10 ^ r8
                                r8 = r8 & r10
                                r8 = r8 | r11
                                int r8 = r8 * 398
                                r10 = r27 & r8
                                r8 = r27 | r8
                                int r28 = r10 + r8
                                int r8 = android.view.MotionEvent.axisFromString(r14)     // Catch:{ all -> 0x0b60 }
                                int r8 = -r8
                                int r10 = r8 * 714
                                r11 = r10 ^ 712(0x2c8, float:9.98E-43)
                                r10 = r10 & 712(0x2c8, float:9.98E-43)
                                r12 = 1
                                int r10 = r10 << r12
                                int r11 = r11 + r10
                                int r10 = ~r8     // Catch:{ all -> 0x0b60 }
                                r12 = r10 ^ r4
                                r15 = r10 & r4
                                r12 = r12 | r15
                                int r12 = ~r12     // Catch:{ all -> 0x0b60 }
                                int r15 = ~r10     // Catch:{ all -> 0x0b60 }
                                r10 = r10 | r15
                                int r10 = ~r10     // Catch:{ all -> 0x0b60 }
                                r15 = r12 ^ r10
                                r10 = r10 & r12
                                r10 = r10 | r15
                                r12 = r8 ^ r1
                                r15 = r8 & r1
                                r12 = r12 | r15
                                int r12 = ~r12     // Catch:{ all -> 0x0b60 }
                                r15 = r10 ^ r12
                                r10 = r10 & r12
                                r10 = r10 | r15
                                int r10 = r10 * -713
                                int r10 = -r10
                                int r10 = -r10
                                r12 = r11 ^ r10
                                r10 = r10 & r11
                                r11 = 1
                                int r10 = r10 << r11
                                int r12 = r12 + r10
                                r10 = r8 ^ r1
                                r8 = r8 & r1
                                r8 = r8 | r10
                                int r8 = ~r8     // Catch:{ all -> 0x0b60 }
                                int r8 = r8 * 1426
                                int r8 = -r8
                                int r8 = -r8
                                int r8 = ~r8     // Catch:{ all -> 0x0b60 }
                                int r12 = r12 - r8
                                r8 = 1
                                int r12 = r12 - r8
                                int r10 = ~r4     // Catch:{ all -> 0x0b60 }
                                int r10 = r10 * 713
                                int r10 = ~r10     // Catch:{ all -> 0x0b60 }
                                int r12 = r12 - r10
                                int r12 = r12 - r8
                                short r8 = (short) r12     // Catch:{ all -> 0x0b60 }
                                int r10 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0b60 }
                                int r10 = r10 >> 16
                                int r30 = -5 - r10
                                int r10 = android.text.TextUtils.getTrimmedLength(r14)     // Catch:{ all -> 0x0b60 }
                                r11 = 1680530729(0x642add29, float:1.2607531E22)
                                int r31 = r11 - r10
                                r10 = 1
                                java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x0b60 }
                                r27 = r7
                                r29 = r8
                                r32 = r11
                                i(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0b60 }
                                r7 = 0
                                r8 = r11[r7]     // Catch:{ all -> 0x0b60 }
                                java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0b60 }
                                r10 = 1
                                java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x0b60 }
                                r11[r7] = r13     // Catch:{ all -> 0x0b60 }
                                java.lang.reflect.Method r6 = r6.getMethod(r8, r11)     // Catch:{ all -> 0x0b60 }
                                r7 = 0
                                java.lang.Object r6 = r6.invoke(r7, r9)     // Catch:{ all -> 0x0b60 }
                                java.io.ByteArrayInputStream r7 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x0b6b }
                                long r8 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0b55 }
                                int r10 = (r8 > r33 ? 1 : (r8 == r33 ? 0 : -1))
                                int r8 = r10 * 221
                                int r8 = r8 + 21243
                                int r9 = ~r10     // Catch:{ all -> 0x0b55 }
                                r11 = r9 ^ 96
                                r9 = r9 & 96
                                r9 = r9 | r11
                                int r9 = ~r9     // Catch:{ all -> 0x0b55 }
                                int r11 = ~r1     // Catch:{ all -> 0x0b55 }
                                r12 = r11 | r10
                                r15 = r12 ^ -97
                                r12 = r12 & -97
                                r12 = r12 | r15
                                int r12 = ~r12     // Catch:{ all -> 0x0b55 }
                                r15 = r9 ^ r12
                                r9 = r9 & r12
                                r9 = r9 | r15
                                int r9 = r9 * 220
                                int r9 = -r9
                                int r9 = -r9
                                r12 = r8 ^ r9
                                r8 = r8 & r9
                                r9 = 1
                                int r8 = r8 << r9
                                int r12 = r12 + r8
                                r8 = r11 ^ -97
                                r9 = r11 & -97
                                r8 = r8 | r9
                                int r8 = ~r8     // Catch:{ all -> 0x0b55 }
                                r8 = r8 | r10
                                int r8 = r8 * -440
                                r9 = r12 & r8
                                r8 = r8 | r12
                                int r9 = r9 + r8
                                r8 = r10 ^ -97
                                r10 = r10 & -97
                                r8 = r8 | r10
                                r8 = r8 | r1
                                int r8 = r8 * 220
                                r10 = r9 | r8
                                r12 = 1
                                int r10 = r10 << r12
                                r8 = r8 ^ r9
                                int r10 = r10 - r8
                                byte r8 = (byte) r10     // Catch:{ all -> 0x0b55 }
                                long r9 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0b55 }
                                r27 = -1
                                int r12 = (r9 > r27 ? 1 : (r9 == r27 ? 0 : -1))
                                int r9 = -r12
                                int r9 = ~r9     // Catch:{ all -> 0x0b55 }
                                r10 = -1410333957(0xffffffffabf002fb, float:-1.7053853E-12)
                                int r28 = r10 - r9
                                int r9 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0b55 }
                                int r9 = r9 >> 16
                                short r9 = (short) r9     // Catch:{ all -> 0x0b55 }
                                r12 = 0
                                int r15 = android.view.View.getDefaultSize(r12, r12)     // Catch:{ all -> 0x0b55 }
                                int r12 = -r15
                                int r12 = -r12
                                r15 = r12 | 12
                                r10 = 1
                                int r15 = r15 << r10
                                r12 = r12 ^ 12
                                int r30 = r15 - r12
                                int r12 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0b55 }
                                int r12 = r12 >> 16
                                int r12 = -r12
                                r15 = 1680530739(0x642add33, float:1.2607542E22)
                                r26 = r12 ^ r15
                                r12 = r12 & r15
                                int r12 = r12 << r10
                                int r31 = r26 + r12
                                java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x0b55 }
                                r27 = r8
                                r29 = r9
                                r32 = r12
                                i(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0b55 }
                                r8 = 0
                                r9 = r12[r8]     // Catch:{ all -> 0x0b55 }
                                java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0b55 }
                                java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x0b55 }
                                java.lang.String r10 = "\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001"
                                r12 = 133(0x85, float:1.86E-43)
                                r15 = 11
                                r26 = r0
                                r0 = 181(0xb5, float:2.54E-43)
                                int[] r0 = new int[]{r12, r15, r0, r8}     // Catch:{ all -> 0x0b55 }
                                r12 = 1
                                java.lang.Object[] r15 = new java.lang.Object[r12]     // Catch:{ all -> 0x0b55 }
                                g(r12, r10, r0, r15)     // Catch:{ all -> 0x0b55 }
                                r0 = r15[r8]     // Catch:{ all -> 0x0b55 }
                                java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0b55 }
                                r8 = 0
                                java.lang.reflect.Method r0 = r9.getMethod(r0, r8)     // Catch:{ all -> 0x0b55 }
                                java.lang.Object r0 = r0.invoke(r5, r8)     // Catch:{ all -> 0x0b55 }
                                byte[] r0 = (byte[]) r0     // Catch:{ all -> 0x0b55 }
                                r7.<init>(r0)     // Catch:{ all -> 0x0b6b }
                                r5 = 1
                                java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x0b4a }
                                r5 = 0
                                r0[r5] = r7     // Catch:{ all -> 0x0b4a }
                                int r7 = android.text.TextUtils.getOffsetAfter(r14, r5)     // Catch:{ all -> 0x0b4a }
                                int r7 = ~r7     // Catch:{ all -> 0x0b4a }
                                int r7 = -86 - r7
                                byte r7 = (byte) r7     // Catch:{ all -> 0x0b4a }
                                int r8 = android.graphics.Color.alpha(r5)     // Catch:{ all -> 0x0b4a }
                                int r5 = com.facetec.sdk.ep.b()     // Catch:{ all -> 0x0b4a }
                                int r9 = r8 * 503
                                r10 = -728372004(0xffffffffd495ecdc, float:-5.1513917E12)
                                r12 = r9 | r10
                                r15 = 1
                                int r12 = r12 << r15
                                r9 = r9 ^ r10
                                int r12 = r12 - r9
                                r9 = -1410333948(0xffffffffabf00304, float:-1.7053863E-12)
                                r10 = r8 ^ r9
                                r27 = r8 & r9
                                r10 = r10 | r27
                                int r9 = r10 * -502
                                int r9 = ~r9     // Catch:{ all -> 0x0b4a }
                                int r12 = r12 - r9
                                int r12 = r12 - r15
                                int r9 = ~r8     // Catch:{ all -> 0x0b4a }
                                r15 = 1410333947(0x540ffcfb, float:2.47369853E12)
                                r28 = r9 ^ r15
                                r15 = r15 & r9
                                r15 = r28 | r15
                                int r15 = ~r15     // Catch:{ all -> 0x0b4a }
                                r36 = r2
                                int r2 = ~r5     // Catch:{ all -> 0x0b4a }
                                r28 = r9 ^ r2
                                r2 = r2 & r9
                                r2 = r28 | r2
                                int r2 = ~r2     // Catch:{ all -> 0x0b4a }
                                r2 = r2 | r15
                                r15 = -1410333948(0xffffffffabf00304, float:-1.7053863E-12)
                                r8 = r8 | r15
                                r8 = r8 | r5
                                int r8 = ~r8     // Catch:{ all -> 0x0b4a }
                                r2 = r2 | r8
                                int r2 = r2 * -502
                                int r2 = -r2
                                int r2 = -r2
                                r8 = r12 | r2
                                r15 = 1
                                int r8 = r8 << r15
                                r2 = r2 ^ r12
                                int r8 = r8 - r2
                                int r2 = ~r5     // Catch:{ all -> 0x0b4a }
                                r12 = r9 ^ r2
                                r2 = r2 & r9
                                r2 = r2 | r12
                                r9 = -1410333948(0xffffffffabf00304, float:-1.7053863E-12)
                                r2 = r2 | r9
                                int r2 = ~r2     // Catch:{ all -> 0x0b4a }
                                r9 = r10 ^ r5
                                r5 = r5 & r10
                                r5 = r5 | r9
                                int r5 = ~r5     // Catch:{ all -> 0x0b4a }
                                r9 = r2 ^ r5
                                r2 = r2 & r5
                                r2 = r2 | r9
                                int r2 = r2 * 502
                                int r28 = r2 + r8
                                r2 = 0
                                int r5 = android.view.View.MeasureSpec.getMode(r2)     // Catch:{ all -> 0x0b4a }
                                short r5 = (short) r5     // Catch:{ all -> 0x0b4a }
                                r8 = 48
                                int r9 = android.text.TextUtils.indexOf(r14, r8, r2)     // Catch:{ all -> 0x0b4a }
                                int r2 = -r9
                                r9 = r2 ^ 20
                                r2 = r2 & 20
                                r10 = 1
                                int r2 = r2 << r10
                                int r30 = r9 + r2
                                int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0b4a }
                                int r2 = r2 >> 16
                                int r2 = -r2
                                int r2 = -r2
                                int r2 = ~r2     // Catch:{ all -> 0x0b4a }
                                r9 = 1680530692(0x642add04, float:1.2607489E22)
                                int r31 = r9 - r2
                                java.lang.Object[] r2 = new java.lang.Object[r10]     // Catch:{ all -> 0x0b4a }
                                r27 = r7
                                r29 = r5
                                r32 = r2
                                i(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0b4a }
                                r5 = 0
                                r2 = r2[r5]     // Catch:{ all -> 0x0b4a }
                                java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0b4a }
                                java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x0b4a }
                                int r7 = android.text.TextUtils.indexOf(r14, r14, r5)     // Catch:{ all -> 0x0b4a }
                                int r5 = ~r7     // Catch:{ all -> 0x0b4a }
                                int r5 = 122 - r5
                                byte r5 = (byte) r5     // Catch:{ all -> 0x0b4a }
                                int r7 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0b4a }
                                int r7 = r7 >> 8
                                r9 = -1410333951(0xffffffffabf00301, float:-1.7053859E-12)
                                int r28 = r9 - r7
                                int r7 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0b4a }
                                int r7 = r7 >> 16
                                short r7 = (short) r7     // Catch:{ all -> 0x0b4a }
                                r9 = 0
                                int r10 = android.view.View.getDefaultSize(r9, r9)     // Catch:{ all -> 0x0b4a }
                                r9 = r10 ^ 3
                                r10 = r10 & 3
                                r12 = 1
                                int r10 = r10 << r12
                                int r30 = r9 + r10
                                int r9 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0b4a }
                                int r9 = r9 >> 16
                                int r9 = -r9
                                int r10 = r9 * -1529
                                r12 = -269716280(0xffffffffefec74c8, float:-1.4635928E29)
                                int r10 = r10 - r12
                                int r12 = ~r9     // Catch:{ all -> 0x0b4a }
                                r15 = -1680530767(0xffffffff9bd522b1, float:-3.5260313E-22)
                                r27 = r12 ^ r15
                                r29 = r12 & r15
                                r15 = r27 | r29
                                r27 = r15 ^ r4
                                r15 = r15 & r4
                                r15 = r27 | r15
                                int r15 = ~r15     // Catch:{ all -> 0x0b4a }
                                r27 = 1680530766(0x642add4e, float:1.2607573E22)
                                r29 = r12 ^ r27
                                r12 = r12 & r27
                                r12 = r29 | r12
                                r27 = r12 ^ r1
                                r12 = r12 & r1
                                r12 = r27 | r12
                                int r12 = ~r12     // Catch:{ all -> 0x0b4a }
                                r27 = r15 ^ r12
                                r12 = r12 & r15
                                r12 = r27 | r12
                                r15 = -1680530767(0xffffffff9bd522b1, float:-3.5260313E-22)
                                r27 = r15 | r9
                                r15 = r27 ^ r1
                                r27 = r27 & r1
                                r15 = r15 | r27
                                int r15 = ~r15     // Catch:{ all -> 0x0b4a }
                                r12 = r12 | r15
                                int r12 = r12 * 765
                                int r12 = -r12
                                int r12 = -r12
                                r15 = r10 | r12
                                r27 = 1
                                int r15 = r15 << 1
                                r10 = r10 ^ r12
                                int r15 = r15 - r10
                                int r10 = ~r9     // Catch:{ all -> 0x0b4a }
                                r12 = -1680530767(0xffffffff9bd522b1, float:-3.5260313E-22)
                                r8 = r10 | r12
                                int r8 = ~r8     // Catch:{ all -> 0x0b4a }
                                r12 = r10 ^ r11
                                r27 = r10 & r11
                                r12 = r12 | r27
                                int r12 = ~r12     // Catch:{ all -> 0x0b4a }
                                r8 = r8 | r12
                                int r8 = r8 * 1530
                                int r8 = -r8
                                int r8 = -r8
                                r12 = r15 ^ r8
                                r8 = r8 & r15
                                r15 = 1
                                int r8 = r8 << r15
                                int r12 = r12 + r8
                                r8 = r10 ^ r1
                                r10 = r10 & r1
                                r8 = r8 | r10
                                int r8 = ~r8     // Catch:{ all -> 0x0b4a }
                                r10 = -1680530767(0xffffffff9bd522b1, float:-3.5260313E-22)
                                r15 = r10 ^ r11
                                r19 = r10 & r11
                                r15 = r15 | r19
                                r19 = r15 ^ r9
                                r9 = r9 & r15
                                r9 = r19 | r9
                                int r9 = ~r9     // Catch:{ all -> 0x0b4a }
                                r15 = r8 ^ r9
                                r8 = r8 & r9
                                r8 = r8 | r15
                                int r8 = r8 * 765
                                int r31 = r8 + r12
                                r8 = 1
                                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0b4a }
                                r27 = r5
                                r29 = r7
                                r32 = r9
                                i(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0b4a }
                                r5 = 0
                                r7 = r9[r5]     // Catch:{ all -> 0x0b4a }
                                java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0b4a }
                                r8 = 1
                                java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x0b4a }
                                java.lang.Class<java.io.InputStream> r8 = java.io.InputStream.class
                                r9[r5] = r8     // Catch:{ all -> 0x0b4a }
                                java.lang.reflect.Method r2 = r2.getMethod(r7, r9)     // Catch:{ all -> 0x0b4a }
                                java.lang.Object r0 = r2.invoke(r6, r0)     // Catch:{ all -> 0x0b4a }
                                r2 = 0
                                r5 = 2
                            L_0x08d0:
                                if (r2 >= r5) goto L_0x0b34
                                r5 = r35[r2]     // Catch:{ all -> 0x0b6b }
                                java.lang.String r6 = "\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001"
                                r7 = 144(0x90, float:2.02E-43)
                                r8 = 34
                                r9 = 43
                                r12 = 0
                                int[] r7 = new int[]{r7, r8, r9, r12}     // Catch:{ all -> 0x0b29 }
                                r8 = 1
                                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0b29 }
                                g(r8, r6, r7, r9)     // Catch:{ all -> 0x0b29 }
                                r6 = r9[r12]     // Catch:{ all -> 0x0b29 }
                                java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0b29 }
                                java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x0b29 }
                                int r7 = android.view.View.MeasureSpec.getMode(r12)     // Catch:{ all -> 0x0b29 }
                                r8 = r7 ^ -108(0xffffffffffffff94, float:NaN)
                                r7 = r7 & -108(0xffffffffffffff94, float:NaN)
                                r9 = 1
                                int r7 = r7 << r9
                                int r8 = r8 + r7
                                byte r7 = (byte) r8     // Catch:{ all -> 0x0b29 }
                                int r8 = android.view.KeyEvent.normalizeMetaState(r12)     // Catch:{ all -> 0x0b29 }
                                int r8 = -r8
                                int r9 = com.facetec.sdk.ps.e.c()     // Catch:{ all -> 0x0b29 }
                                int r12 = r8 * 628
                                r15 = -926458252(0xffffffffc8c75e74, float:-408307.62)
                                int r12 = r12 + r15
                                r15 = -1410333951(0xffffffffabf00301, float:-1.7053859E-12)
                                r19 = r9 ^ r15
                                r27 = r9 & r15
                                r15 = r19 | r27
                                int r10 = ~r8     // Catch:{ all -> 0x0b29 }
                                r27 = r15 ^ r10
                                r10 = r10 & r15
                                r10 = r27 | r10
                                int r10 = r10 * -627
                                int r10 = -r10
                                int r10 = -r10
                                r15 = r12 & r10
                                r10 = r10 | r12
                                int r15 = r15 + r10
                                r10 = 1410333950(0x540ffcfe, float:2.47369931E12)
                                r12 = r10 ^ r9
                                r20 = r10 & r9
                                r12 = r12 | r20
                                int r12 = ~r12     // Catch:{ all -> 0x0b29 }
                                r12 = r12 | r8
                                int r12 = r12 * -627
                                r20 = r15 ^ r12
                                r12 = r12 & r15
                                r15 = 1
                                int r12 = r12 << r15
                                int r20 = r20 + r12
                                int r12 = ~r9     // Catch:{ all -> 0x0b29 }
                                r15 = -1410333951(0xffffffffabf00301, float:-1.7053859E-12)
                                r23 = r12 ^ r15
                                r12 = r12 & r15
                                r12 = r23 | r12
                                int r12 = ~r12     // Catch:{ all -> 0x0b29 }
                                r23 = r8 ^ r9
                                r8 = r8 & r9
                                r8 = r23 | r8
                                int r8 = ~r8     // Catch:{ all -> 0x0b29 }
                                r9 = r12 ^ r8
                                r8 = r8 & r12
                                r8 = r8 | r9
                                int r8 = r8 * 627
                                int r8 = ~r8     // Catch:{ all -> 0x0b29 }
                                int r20 = r20 - r8
                                r8 = 1
                                int r28 = r20 + -1
                                r8 = 0
                                int r9 = android.graphics.ImageFormat.getBitsPerPixel(r8)     // Catch:{ all -> 0x0b29 }
                                int r8 = -r9
                                int r9 = r8 * -751
                                int r9 = r9 + 751
                                int r12 = ~r8     // Catch:{ all -> 0x0b29 }
                                int r10 = ~r12     // Catch:{ all -> 0x0b29 }
                                r23 = r12 ^ r1
                                r12 = r12 & r1
                                r12 = r23 | r12
                                int r12 = ~r12     // Catch:{ all -> 0x0b29 }
                                r23 = r10 ^ r12
                                r10 = r10 & r12
                                r10 = r23 | r10
                                int r10 = r10 * 1504
                                r12 = r9 & r10
                                r9 = r9 | r10
                                int r12 = r12 + r9
                                r9 = -1
                                r10 = r9 ^ r1
                                r10 = r10 | r1
                                int r10 = ~r10     // Catch:{ all -> 0x0b29 }
                                int r10 = r10 * -1504
                                int r10 = -r10
                                int r10 = -r10
                                r22 = r12 | r10
                                r23 = 1
                                int r22 = r22 << 1
                                r10 = r10 ^ r12
                                int r22 = r22 - r10
                                int r10 = ~r8     // Catch:{ all -> 0x0b29 }
                                int r12 = ~r10     // Catch:{ all -> 0x0b29 }
                                r10 = r10 | r12
                                int r10 = ~r10     // Catch:{ all -> 0x0b29 }
                                int r8 = ~r8     // Catch:{ all -> 0x0b29 }
                                r12 = r10 ^ r8
                                r8 = r8 & r10
                                r8 = r8 | r12
                                int r8 = r8 * 752
                                int r8 = ~r8     // Catch:{ all -> 0x0b29 }
                                int r22 = r22 - r8
                                r8 = 1
                                int r10 = r22 + -1
                                short r8 = (short) r10     // Catch:{ all -> 0x0b29 }
                                int r10 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0b29 }
                                int r10 = r10 >> 8
                                int r10 = -r10
                                int r12 = r10 * 471
                                r9 = r12 ^ 3297(0xce1, float:4.62E-42)
                                r12 = r12 & 3297(0xce1, float:4.62E-42)
                                r23 = 1
                                int r12 = r12 << 1
                                int r9 = r9 + r12
                                r12 = r10 ^ 7
                                r27 = r10 & 7
                                r12 = r12 | r27
                                int r12 = r12 * -470
                                r27 = r9 ^ r12
                                r9 = r9 & r12
                                int r9 = r9 << 1
                                int r27 = r27 + r9
                                int r9 = ~r10     // Catch:{ all -> 0x0b29 }
                                r12 = -8
                                r18 = r9 ^ -8
                                r9 = r9 & r12
                                r9 = r18 | r9
                                int r9 = ~r9     // Catch:{ all -> 0x0b29 }
                                r23 = r12 ^ r1
                                r29 = r12 & r1
                                r12 = r23 | r29
                                int r12 = ~r12     // Catch:{ all -> 0x0b29 }
                                r23 = r9 ^ r12
                                r9 = r9 & r12
                                r9 = r23 | r9
                                r12 = r11 ^ r10
                                r23 = r11 & r10
                                r12 = r12 | r23
                                r23 = r12 ^ 7
                                r12 = r12 & 7
                                r12 = r23 | r12
                                int r12 = ~r12     // Catch:{ all -> 0x0b29 }
                                r23 = r9 ^ r12
                                r9 = r9 & r12
                                r9 = r23 | r9
                                int r9 = r9 * -470
                                int r9 = r9 + r27
                                r12 = -8
                                r18 = r12 ^ r10
                                r23 = r12 & r10
                                r18 = r18 | r23
                                r23 = r18 ^ r1
                                r18 = r18 & r1
                                r12 = r23 | r18
                                int r12 = ~r12     // Catch:{ all -> 0x0b29 }
                                r18 = r4 ^ r10
                                r10 = r10 & r4
                                r10 = r18 | r10
                                r18 = r10 ^ 7
                                r10 = r10 & 7
                                r10 = r18 | r10
                                int r10 = ~r10     // Catch:{ all -> 0x0b29 }
                                r18 = r12 ^ r10
                                r10 = r10 & r12
                                r10 = r18 | r10
                                int r10 = r10 * 470
                                r12 = r9 | r10
                                r18 = 1
                                int r12 = r12 << 1
                                r9 = r9 ^ r10
                                int r30 = r12 - r9
                                long r9 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0b29 }
                                r18 = -781592223(0xffffffffd169d961, float:-6.27734E10)
                                int r15 = (r9 > r33 ? 1 : (r9 == r33 ? 0 : -1))
                                int r9 = r15 * -317
                                r10 = r9 ^ r18
                                r9 = r9 & r18
                                r18 = 1
                                int r9 = r9 << 1
                                int r10 = r10 + r9
                                int r9 = ~r15     // Catch:{ all -> 0x0b29 }
                                r16 = -1680530784(0xffffffff9bd522a0, float:-3.526027E-22)
                                r18 = r9 ^ r16
                                r27 = r9 & r16
                                r18 = r18 | r27
                                r27 = r18 ^ r1
                                r18 = r18 & r1
                                r12 = r27 | r18
                                int r12 = ~r12     // Catch:{ all -> 0x0b29 }
                                r18 = r4 | r15
                                r27 = 1680530783(0x642add5f, float:1.2607592E22)
                                r29 = r18 ^ r27
                                r18 = r18 & r27
                                r37 = r4
                                r4 = r29 | r18
                                int r4 = ~r4     // Catch:{ all -> 0x0b29 }
                                r18 = r12 ^ r4
                                r4 = r4 & r12
                                r4 = r18 | r4
                                int r4 = r4 * -318
                                int r4 = ~r4     // Catch:{ all -> 0x0b29 }
                                int r10 = r10 - r4
                                r4 = 1
                                int r10 = r10 - r4
                                r4 = -1680530784(0xffffffff9bd522a0, float:-3.526027E-22)
                                r12 = r4 ^ r15
                                r18 = r4 & r15
                                r4 = r12 | r18
                                int r4 = ~r4     // Catch:{ all -> 0x0b29 }
                                r12 = r15 ^ r1
                                r15 = r15 & r1
                                r12 = r12 | r15
                                int r12 = ~r12     // Catch:{ all -> 0x0b29 }
                                r15 = r4 ^ r12
                                r4 = r4 & r12
                                r4 = r4 | r15
                                int r4 = r4 * -318
                                int r4 = r4 + r10
                                r10 = r9 ^ r1
                                r9 = r9 & r1
                                r9 = r9 | r10
                                int r9 = ~r9     // Catch:{ all -> 0x0b29 }
                                r10 = -1680530784(0xffffffff9bd522a0, float:-3.526027E-22)
                                r12 = r10 ^ r9
                                r9 = r9 & r10
                                r9 = r9 | r12
                                int r9 = r9 * 318
                                int r9 = ~r9     // Catch:{ all -> 0x0b29 }
                                int r4 = r4 - r9
                                r9 = 1
                                int r31 = r4 + -1
                                java.lang.Object[] r4 = new java.lang.Object[r9]     // Catch:{ all -> 0x0b29 }
                                r27 = r7
                                r29 = r8
                                r32 = r4
                                i(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0b29 }
                                r7 = 0
                                r4 = r4[r7]     // Catch:{ all -> 0x0b29 }
                                java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0b29 }
                                r7 = 0
                                java.lang.reflect.Method r4 = r6.getMethod(r4, r7)     // Catch:{ all -> 0x0b29 }
                                java.lang.Object r4 = r4.invoke(r0, r7)     // Catch:{ all -> 0x0b29 }
                                boolean r4 = r5.equals(r4)     // Catch:{ all -> 0x0b6b }
                                if (r4 == 0) goto L_0x0b19
                                r4 = 1
                                r0 = r1 ^ 1
                                r2 = 4
                                java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x0b6b }
                                int[] r2 = new int[r4]     // Catch:{ all -> 0x0b6b }
                                r5 = 0
                                r3[r5] = r2     // Catch:{ all -> 0x0b6b }
                                int[] r2 = new int[r4]     // Catch:{ all -> 0x0b6b }
                                r5 = 2
                                r3[r5] = r2     // Catch:{ all -> 0x0b6b }
                                int[] r5 = new int[r4]     // Catch:{ all -> 0x0b6b }
                                r3[r17] = r5     // Catch:{ all -> 0x0b6b }
                                int[] r5 = (int[]) r5     // Catch:{ all -> 0x0b6b }
                                r4 = 0
                                r5[r4] = r1     // Catch:{ all -> 0x0b6b }
                                int[] r2 = (int[]) r2     // Catch:{ all -> 0x0b6b }
                                r2[r4] = r0     // Catch:{ all -> 0x0b6b }
                                r2 = 0
                                r4 = 1
                                r3[r4] = r2     // Catch:{ all -> 0x0b6b }
                                java.lang.Runtime r0 = java.lang.Runtime.getRuntime()     // Catch:{ all -> 0x0b6b }
                                long r4 = r0.maxMemory()     // Catch:{ all -> 0x0b6b }
                                int r0 = (int) r4
                                int r2 = ~r0
                                r4 = -516476851(0xffffffffe137304d, float:-2.1120216E20)
                                r5 = r4 | r2
                                int r5 = ~r5
                                r6 = -836611876(0xffffffffce2250dc, float:-6.8080205E8)
                                r7 = r6 | r2
                                int r7 = ~r7
                                r5 = r5 | r7
                                int r5 = r5 * -867
                                r7 = 1954941492(0x74860a34, float:8.495785E31)
                                int r5 = r5 + r7
                                r4 = r4 | r0
                                int r4 = ~r4
                                r7 = 281579298(0x10c88f22, float:7.910662E-29)
                                r4 = r4 | r7
                                r6 = r6 | r0
                                int r6 = ~r6
                                r4 = r4 | r6
                                int r4 = r4 * -1734
                                int r4 = r4 + r5
                                r5 = -281579299(0xffffffffef3770dd, float:-5.67722E28)
                                r2 = r2 | r5
                                int r2 = ~r2
                                r5 = -234897553(0xfffffffff1ffbf6f, float:-2.5328034E30)
                                r5 = r5 | r0
                                int r5 = ~r5
                                r2 = r2 | r5
                                r5 = -555032578(0xffffffffdeeadffe, float:-8.4622626E18)
                                r0 = r0 | r5
                                int r0 = ~r0
                                r0 = r0 | r2
                                int r0 = r0 * 867
                                int r0 = r0 + r4
                                r2 = r0 & 16
                                r0 = r0 | 16
                                int r2 = r2 + r0
                                int r0 = -r2
                                int r0 = -r0
                                r4 = r40
                                r2 = r4 | r0
                                r5 = 1
                                int r2 = r2 << r5
                                r0 = r0 ^ r4
                                int r2 = r2 - r0
                                int r0 = r2 << 13
                                r5 = r2 & r0
                                int r5 = ~r5
                                r0 = r0 | r2
                                r0 = r0 & r5
                                r2 = 17
                                int r5 = r0 >>> 17
                                r2 = r0 & r5
                                int r2 = ~r2
                                r0 = r0 | r5
                                r0 = r0 & r2
                                int r2 = r0 << 5
                                r5 = r0 & r2
                                int r5 = ~r5
                                r0 = r0 | r2
                                r0 = r0 & r5
                                r2 = 0
                                r5 = r3[r2]     // Catch:{ all -> 0x0b6d }
                                int[] r5 = (int[]) r5     // Catch:{ all -> 0x0b6d }
                                r5[r2] = r0     // Catch:{ all -> 0x0b6d }
                                return r3
                            L_0x0b19:
                                r4 = r40
                                r5 = 1
                                r6 = r2 ^ 1
                                r2 = r2 & r5
                                int r2 = r2 << r5
                                int r2 = r2 + r6
                                r4 = r37
                                r5 = 2
                                r10 = -1680530767(0xffffffff9bd522b1, float:-3.5260313E-22)
                                goto L_0x08d0
                            L_0x0b29:
                                r0 = move-exception
                                r4 = r40
                                java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0b6d }
                                if (r2 == 0) goto L_0x0b33
                                throw r2     // Catch:{ all -> 0x0b6d }
                            L_0x0b33:
                                throw r0     // Catch:{ all -> 0x0b6d }
                            L_0x0b34:
                                r37 = r4
                                r2 = 1
                                r10 = -1680530784(0xffffffff9bd522a0, float:-3.526027E-22)
                                r4 = r40
                                r0 = r3 | 1
                                int r0 = r0 << r2
                                r3 = r3 ^ r2
                                int r3 = r0 - r3
                                r0 = r26
                                r2 = r36
                                r4 = r37
                                goto L_0x0476
                            L_0x0b4a:
                                r0 = move-exception
                                r4 = r40
                                java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0b6d }
                                if (r2 == 0) goto L_0x0b54
                                throw r2     // Catch:{ all -> 0x0b6d }
                            L_0x0b54:
                                throw r0     // Catch:{ all -> 0x0b6d }
                            L_0x0b55:
                                r0 = move-exception
                                r4 = r40
                                java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0b6d }
                                if (r2 == 0) goto L_0x0b5f
                                throw r2     // Catch:{ all -> 0x0b6d }
                            L_0x0b5f:
                                throw r0     // Catch:{ all -> 0x0b6d }
                            L_0x0b60:
                                r0 = move-exception
                                r4 = r40
                                java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0b6d }
                                if (r2 == 0) goto L_0x0b6a
                                throw r2     // Catch:{ all -> 0x0b6d }
                            L_0x0b6a:
                                throw r0     // Catch:{ all -> 0x0b6d }
                            L_0x0b6b:
                                r4 = r40
                            L_0x0b6d:
                                r2 = 4
                                goto L_0x0ba7
                            L_0x0b6f:
                                r0 = move-exception
                                r4 = r40
                                goto L_0x0b75
                            L_0x0b73:
                                r0 = move-exception
                                r4 = r2
                            L_0x0b75:
                                java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0b6d }
                                if (r2 == 0) goto L_0x0b7c
                                throw r2     // Catch:{ all -> 0x0b6d }
                            L_0x0b7c:
                                throw r0     // Catch:{ all -> 0x0b6d }
                            L_0x0b7d:
                                r0 = move-exception
                                r4 = r2
                                java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0b6d }
                                if (r2 == 0) goto L_0x0b86
                                throw r2     // Catch:{ all -> 0x0b6d }
                            L_0x0b86:
                                throw r0     // Catch:{ all -> 0x0b6d }
                            L_0x0b87:
                                r0 = move-exception
                                r4 = r2
                                java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0b6d }
                                if (r2 == 0) goto L_0x0b90
                                throw r2     // Catch:{ all -> 0x0b6d }
                            L_0x0b90:
                                throw r0     // Catch:{ all -> 0x0b6d }
                            L_0x0b91:
                                r4 = r2
                                goto L_0x0b6d
                            L_0x0b93:
                                r0 = move-exception
                                r4 = r2
                                java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0b6d }
                                if (r2 == 0) goto L_0x0b9c
                                throw r2     // Catch:{ all -> 0x0b6d }
                            L_0x0b9c:
                                throw r0     // Catch:{ all -> 0x0b6d }
                            L_0x0b9d:
                                r0 = move-exception
                                r4 = r2
                                java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0b6d }
                                if (r2 == 0) goto L_0x0ba6
                                throw r2     // Catch:{ all -> 0x0b6d }
                            L_0x0ba6:
                                throw r0     // Catch:{ all -> 0x0b6d }
                            L_0x0ba7:
                                java.lang.Object[] r0 = new java.lang.Object[r2]
                                r2 = 1
                                int[] r3 = new int[r2]
                                r5 = 0
                                r0[r5] = r3
                                int[] r3 = new int[r2]
                                r6 = 2
                                r0[r6] = r3
                                int[] r6 = new int[r2]
                                r0[r17] = r6
                                int[] r6 = (int[]) r6
                                r6[r5] = r1
                                int[] r3 = (int[]) r3
                                r3[r5] = r1
                                r3 = 0
                                r0[r2] = r3
                                r2 = -487856064(0xffffffffe2ebe840, float:-2.1758601E21)
                                r2 = r2 | r1
                                int r2 = ~r2
                                r3 = -865232663(0xffffffffcc6d98e9, float:-6.2284708E7)
                                r2 = r2 | r3
                                int r2 = r2 * -948
                                r3 = 82358441(0x4e8b0a9, float:5.4705175E-36)
                                int r2 = r2 + r3
                                r3 = -286263063(0xffffffffeeeff8e9, float:-3.7133916E28)
                                int r1 = ~r1
                                r1 = r1 | r3
                                int r1 = ~r1
                                r3 = -948(0xfffffffffffffc4c, float:NaN)
                                r5 = -2131604872(0xffffffff80f24a78, float:-2.2250904E-38)
                                int r1 = android.support.v4.media.session.h.k(r1, r3, r2, r5)
                                r2 = 1
                                int r3 = r1 << 1
                                int r3 = r3 - r1
                                int r1 = com.facetec.sdk.fa.AnonymousClass1.b()
                                int r5 = r3 * -563
                                int r6 = r4 * 565
                                int r6 = ~r6
                                int r5 = r5 - r6
                                int r5 = r5 - r2
                                int r2 = ~r3
                                int r6 = ~r4
                                int r7 = ~r1
                                r6 = r6 | r7
                                int r6 = ~r6
                                r7 = r2 ^ r6
                                r2 = r2 & r6
                                r2 = r2 | r7
                                r6 = r4 ^ r1
                                r7 = r4 & r1
                                r6 = r6 | r7
                                int r6 = ~r6
                                r7 = r2 ^ r6
                                r2 = r2 & r6
                                r2 = r2 | r7
                                int r2 = r2 * -564
                                int r2 = r2 + r5
                                int r5 = ~r3
                                r6 = r5 | r4
                                r6 = r6 | r1
                                int r6 = ~r6
                                int r6 = r6 * 1128
                                r7 = r2 & r6
                                r2 = r2 | r6
                                int r7 = r7 + r2
                                int r1 = ~r1
                                r1 = r1 | r5
                                int r1 = ~r1
                                r2 = r3 ^ r4
                                r3 = r3 & r4
                                r2 = r2 | r3
                                int r2 = ~r2
                                r3 = r1 ^ r2
                                r1 = r1 & r2
                                r1 = r1 | r3
                                int r1 = r1 * 564
                                int r1 = -r1
                                int r1 = -r1
                                int r1 = ~r1
                                int r7 = r7 - r1
                                r1 = 1
                                int r7 = r7 - r1
                                int r1 = r7 << 13
                                r2 = r7 & r1
                                int r2 = ~r2
                                r1 = r1 | r7
                                r1 = r1 & r2
                                r2 = 17
                                int r2 = r1 >>> 17
                                r3 = r1 & r2
                                int r3 = ~r3
                                r1 = r1 | r2
                                r1 = r1 & r3
                                int r2 = r1 << 5
                                int r3 = ~r2
                                r3 = r3 & r1
                                int r1 = ~r1
                                r1 = r1 & r2
                                r1 = r1 | r3
                                r2 = 0
                                r3 = r0[r2]
                                int[] r3 = (int[]) r3
                                r3[r2] = r1
                                return r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fa.AnonymousClass10.d(android.content.Context, int, int):java.lang.Object[]");
                        }

                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.String} */
                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v19, resolved type: byte[]} */
                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v20, resolved type: java.lang.String} */
                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v21, resolved type: java.lang.String} */
                        /* JADX WARNING: Multi-variable type inference failed */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        private static void g(boolean r28, java.lang.String r29, int[] r30, java.lang.Object[] r31) {
                            /*
                                r0 = r29
                                r1 = 2
                                r2 = 0
                                r3 = 1
                                if (r0 == 0) goto L_0x0015
                                int r4 = $11
                                int r4 = r4 + 61
                                int r4 = r4 % 128
                                $10 = r4
                                java.lang.String r4 = "ISO-8859-1"
                                byte[] r0 = r0.getBytes(r4)
                            L_0x0015:
                                byte[] r0 = (byte[]) r0
                                com.facetec.sdk.hd r4 = new com.facetec.sdk.hd
                                r4.<init>()
                                r5 = r30[r2]
                                r6 = r30[r3]
                                r7 = r30[r1]
                                r8 = 3
                                r8 = r30[r8]
                                char[] r9 = f11192e
                                java.lang.String r10 = ""
                                r11 = 0
                                if (r9 == 0) goto L_0x00a3
                                int r15 = r9.length
                                char[] r1 = new char[r15]
                                r14 = 0
                            L_0x0031:
                                if (r14 >= r15) goto L_0x00a1
                                char r16 = r9[r14]
                                java.lang.Integer r16 = java.lang.Integer.valueOf(r16)     // Catch:{ all -> 0x0082 }
                                java.lang.Object[] r13 = new java.lang.Object[r3]     // Catch:{ all -> 0x0082 }
                                r13[r2] = r16     // Catch:{ all -> 0x0082 }
                                r16 = 127723732(0x79ce8d4, float:2.3609115E-34)
                                java.lang.Object r16 = com.facetec.sdk.jf.c((int) r16)     // Catch:{ all -> 0x0082 }
                                if (r16 != 0) goto L_0x0085
                                int r16 = android.widget.ExpandableListView.getPackedPositionType(r11)     // Catch:{ all -> 0x0082 }
                                int r18 = 31 - r16
                                float r16 = android.util.TypedValue.complexToFloat(r2)     // Catch:{ all -> 0x0082 }
                                r17 = 0
                                int r11 = (r16 > r17 ? 1 : (r16 == r17 ? 0 : -1))
                                int r11 = r11 + 16304
                                char r11 = (char) r11     // Catch:{ all -> 0x0082 }
                                int r12 = android.os.Process.getGidForName(r10)     // Catch:{ all -> 0x0082 }
                                int r12 = 1099 - r12
                                byte r3 = (byte) r2     // Catch:{ all -> 0x0082 }
                                int r2 = r3 + 5
                                byte r2 = (byte) r2     // Catch:{ all -> 0x0082 }
                                r27 = r9
                                int r9 = r2 + -5
                                byte r9 = (byte) r9     // Catch:{ all -> 0x0082 }
                                java.lang.String r23 = $$c(r3, r2, r9)     // Catch:{ all -> 0x0082 }
                                r2 = 1
                                java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch:{ all -> 0x0082 }
                                java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0082 }
                                r9 = 0
                                r3[r9] = r2     // Catch:{ all -> 0x0082 }
                                r21 = -687362822(0xffffffffd707acfa, float:-1.49176998E14)
                                r22 = 0
                                r19 = r11
                                r20 = r12
                                r24 = r3
                                java.lang.Object r16 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0082 }
                                goto L_0x0087
                            L_0x0082:
                                r0 = move-exception
                                goto L_0x01cf
                            L_0x0085:
                                r27 = r9
                            L_0x0087:
                                r2 = r16
                                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0082 }
                                r3 = 0
                                java.lang.Object r2 = r2.invoke(r3, r13)     // Catch:{ all -> 0x0082 }
                                java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0082 }
                                char r2 = r2.charValue()     // Catch:{ all -> 0x0082 }
                                r1[r14] = r2
                                r2 = 1
                                int r14 = r14 + r2
                                r9 = r27
                                r2 = 0
                                r3 = 1
                                r11 = 0
                                goto L_0x0031
                            L_0x00a1:
                                r9 = r1
                                goto L_0x00a5
                            L_0x00a3:
                                r27 = r9
                            L_0x00a5:
                                char[] r1 = new char[r6]
                                r2 = 0
                                java.lang.System.arraycopy(r9, r5, r1, r2, r6)
                                if (r0 == 0) goto L_0x01d8
                                char[] r3 = new char[r6]
                                r4.f11799a = r2
                                r2 = 0
                            L_0x00b2:
                                int r5 = r4.f11799a
                                if (r5 >= r6) goto L_0x01d7
                                byte r9 = r0[r5]
                                r11 = 1
                                if (r9 != r11) goto L_0x011b
                                char r9 = r1[r5]
                                r12 = 2
                                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0082 }
                                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0082 }
                                r13[r11] = r2     // Catch:{ all -> 0x0082 }
                                java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0082 }
                                r9 = 0
                                r13[r9] = r2     // Catch:{ all -> 0x0082 }
                                r2 = 1156791717(0x44f33da5, float:1945.9264)
                                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0082 }
                                if (r2 != 0) goto L_0x0108
                                float r2 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0082 }
                                r9 = 0
                                int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                                int r18 = 25 - r2
                                int r2 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0082 }
                                int r2 = r2 >> 16
                                char r2 = (char) r2     // Catch:{ all -> 0x0082 }
                                int r9 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0082 }
                                int r9 = r9 >> 16
                                int r20 = r9 + 48
                                java.lang.String r23 = "s"
                                r9 = 2
                                java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x0082 }
                                java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0082 }
                                r12 = 0
                                r11[r12] = r9     // Catch:{ all -> 0x0082 }
                                r12 = 1
                                r11[r12] = r9     // Catch:{ all -> 0x0082 }
                                r21 = -1805092469(0xffffffff9468798b, float:-1.1736977E-26)
                                r22 = 0
                                r19 = r2
                                r24 = r11
                                java.lang.Object r2 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0082 }
                            L_0x0108:
                                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0082 }
                                r9 = 0
                                java.lang.Object r2 = r2.invoke(r9, r13)     // Catch:{ all -> 0x0082 }
                                java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0082 }
                                char r2 = r2.charValue()     // Catch:{ all -> 0x0082 }
                                r3[r5] = r2
                                r9 = 0
                                r18 = 0
                                goto L_0x017f
                            L_0x011b:
                                char r9 = r1[r5]
                                r11 = 2
                                java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0082 }
                                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0082 }
                                r11 = 1
                                r12[r11] = r2     // Catch:{ all -> 0x0082 }
                                java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0082 }
                                r9 = 0
                                r12[r9] = r2     // Catch:{ all -> 0x0082 }
                                r2 = -618215645(0xffffffffdb26c723, float:-4.6943799E16)
                                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0082 }
                                if (r2 != 0) goto L_0x016d
                                long r13 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0082 }
                                r18 = 0
                                int r2 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
                                int r20 = r2 + 23
                                float r2 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0082 }
                                r9 = 0
                                int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                                r11 = 1
                                int r2 = 1 - r2
                                char r2 = (char) r2     // Catch:{ all -> 0x0082 }
                                r11 = 0
                                int r13 = android.text.TextUtils.getOffsetBefore(r10, r11)     // Catch:{ all -> 0x0082 }
                                int r22 = 48 - r13
                                java.lang.String r25 = "q"
                                r13 = 2
                                java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x0082 }
                                java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0082 }
                                r14[r11] = r13     // Catch:{ all -> 0x0082 }
                                r11 = 1
                                r14[r11] = r13     // Catch:{ all -> 0x0082 }
                                r23 = 196969229(0xbbd830d, float:7.2997335E-32)
                                r24 = 0
                                r21 = r2
                                r26 = r14
                                java.lang.Object r2 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x0082 }
                                goto L_0x0170
                            L_0x016d:
                                r9 = 0
                                r18 = 0
                            L_0x0170:
                                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0082 }
                                r11 = 0
                                java.lang.Object r2 = r2.invoke(r11, r12)     // Catch:{ all -> 0x0082 }
                                java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0082 }
                                char r2 = r2.charValue()     // Catch:{ all -> 0x0082 }
                                r3[r5] = r2
                            L_0x017f:
                                int r2 = r4.f11799a
                                char r2 = r3[r2]
                                r5 = 2
                                java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x0082 }
                                r5 = 1
                                r11[r5] = r4     // Catch:{ all -> 0x0082 }
                                r5 = 0
                                r11[r5] = r4     // Catch:{ all -> 0x0082 }
                                r12 = -1772808291(0xffffffff9655179d, float:-1.7213454E-25)
                                java.lang.Object r12 = com.facetec.sdk.jf.c((int) r12)     // Catch:{ all -> 0x0082 }
                                if (r12 != 0) goto L_0x01c7
                                int r12 = android.view.View.getDefaultSize(r5, r5)     // Catch:{ all -> 0x0082 }
                                int r20 = 24 - r12
                                int r12 = android.view.View.combineMeasuredStates(r5, r5)     // Catch:{ all -> 0x0082 }
                                char r12 = (char) r12     // Catch:{ all -> 0x0082 }
                                int r13 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0082 }
                                byte r13 = (byte) r13     // Catch:{ all -> 0x0082 }
                                int r13 = r13 + 618
                                byte r14 = (byte) r5     // Catch:{ all -> 0x0082 }
                                byte r15 = (byte) r14     // Catch:{ all -> 0x0082 }
                                byte r9 = (byte) r15     // Catch:{ all -> 0x0082 }
                                java.lang.String r25 = $$c(r14, r15, r9)     // Catch:{ all -> 0x0082 }
                                r9 = 2
                                java.lang.Class[] r14 = new java.lang.Class[r9]     // Catch:{ all -> 0x0082 }
                                java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
                                r14[r5] = r9     // Catch:{ all -> 0x0082 }
                                r5 = 1
                                r14[r5] = r9     // Catch:{ all -> 0x0082 }
                                r23 = 1187926963(0x46ce53b3, float:26409.85)
                                r24 = 0
                                r21 = r12
                                r22 = r13
                                r26 = r14
                                java.lang.Object r12 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x0082 }
                            L_0x01c7:
                                java.lang.reflect.Method r12 = (java.lang.reflect.Method) r12     // Catch:{ all -> 0x0082 }
                                r5 = 0
                                r12.invoke(r5, r11)     // Catch:{ all -> 0x0082 }
                                goto L_0x00b2
                            L_0x01cf:
                                java.lang.Throwable r1 = r0.getCause()
                                if (r1 == 0) goto L_0x01d6
                                throw r1
                            L_0x01d6:
                                throw r0
                            L_0x01d7:
                                r1 = r3
                            L_0x01d8:
                                if (r8 <= 0) goto L_0x01f1
                                int r0 = $10
                                int r0 = r0 + 9
                                int r0 = r0 % 128
                                $11 = r0
                                char[] r0 = new char[r6]
                                r2 = 0
                                java.lang.System.arraycopy(r1, r2, r0, r2, r6)
                                int r3 = r6 - r8
                                java.lang.System.arraycopy(r0, r2, r1, r3, r8)
                                java.lang.System.arraycopy(r0, r8, r1, r2, r3)
                                goto L_0x01f2
                            L_0x01f1:
                                r2 = 0
                            L_0x01f2:
                                if (r28 == 0) goto L_0x0211
                                int r0 = $11
                                int r0 = r0 + 61
                                int r3 = r0 % 128
                                $10 = r3
                                r3 = 2
                                int r0 = r0 % r3
                                char[] r0 = new char[r6]
                            L_0x0200:
                                r4.f11799a = r2
                                int r2 = r4.f11799a
                                if (r2 >= r6) goto L_0x0210
                                int r3 = r6 - r2
                                r5 = 1
                                int r3 = r3 - r5
                                char r3 = r1[r3]
                                r0[r2] = r3
                                int r2 = r2 + r5
                                goto L_0x0200
                            L_0x0210:
                                r1 = r0
                            L_0x0211:
                                if (r7 <= 0) goto L_0x0230
                                r0 = 0
                                r4.f11799a = r0
                            L_0x0216:
                                int r0 = r4.f11799a
                                if (r0 >= r6) goto L_0x0230
                                char r2 = r1[r0]
                                r3 = 2
                                r5 = r30[r3]
                                int r2 = r2 - r5
                                char r2 = (char) r2
                                r1[r0] = r2
                                r2 = 1
                                int r0 = r0 + r2
                                r4.f11799a = r0
                                int r0 = $10
                                int r0 = r0 + 27
                                int r0 = r0 % 128
                                $11 = r0
                                goto L_0x0216
                            L_0x0230:
                                java.lang.String r0 = new java.lang.String
                                r0.<init>(r1)
                                r1 = 0
                                r31[r1] = r0
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fa.AnonymousClass10.g(boolean, java.lang.String, int[], java.lang.Object[]):void");
                        }

                        /* JADX WARNING: Code restructure failed: missing block: B:51:0x01fc, code lost:
                            if (r9 != false) goto L_0x0210;
                         */
                        /* JADX WARNING: Code restructure failed: missing block: B:53:0x020e, code lost:
                            if (r9 != false) goto L_0x0210;
                         */
                        /* JADX WARNING: Code restructure failed: missing block: B:55:0x0212, code lost:
                            r1 = 0;
                         */
                        /* JADX WARNING: Removed duplicated region for block: B:16:0x0081  */
                        /* JADX WARNING: Removed duplicated region for block: B:48:0x01e0  */
                        /* JADX WARNING: Removed duplicated region for block: B:84:0x0322  */
                        /* JADX WARNING: Removed duplicated region for block: B:86:0x0325  */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        private static void i(byte r26, int r27, short r28, int r29, int r30, java.lang.Object[] r31) {
                            /*
                                r2 = 2
                                r3 = 0
                                r4 = 1
                                com.facetec.sdk.hh r5 = new com.facetec.sdk.hh
                                r5.<init>()
                                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                                r6.<init>()
                                int r7 = f11188a
                                java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x005c }
                                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x005c }
                                r8[r4] = r7     // Catch:{ all -> 0x005c }
                                java.lang.Integer r7 = java.lang.Integer.valueOf(r29)     // Catch:{ all -> 0x005c }
                                r8[r3] = r7     // Catch:{ all -> 0x005c }
                                r7 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                                java.lang.Object r9 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x005c }
                                r10 = 61914(0xf1da, float:8.676E-41)
                                if (r9 != 0) goto L_0x005f
                                int r9 = android.graphics.Color.green(r3)     // Catch:{ all -> 0x005c }
                                int r11 = r9 + 24
                                int r9 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x005c }
                                int r9 = r9 >> 16
                                int r9 = r9 + r10
                                char r12 = (char) r9     // Catch:{ all -> 0x005c }
                                int r9 = android.os.Process.getThreadPriority(r3)     // Catch:{ all -> 0x005c }
                                int r9 = r9 + 20
                                int r9 = r9 >> 6
                                int r13 = 411 - r9
                                byte r9 = (byte) r3     // Catch:{ all -> 0x005c }
                                r14 = r9 | 44
                                byte r14 = (byte) r14     // Catch:{ all -> 0x005c }
                                java.lang.String r16 = $$c(r9, r14, r9)     // Catch:{ all -> 0x005c }
                                java.lang.Class[] r9 = new java.lang.Class[r2]     // Catch:{ all -> 0x005c }
                                java.lang.Class r14 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005c }
                                r9[r3] = r14     // Catch:{ all -> 0x005c }
                                r9[r4] = r14     // Catch:{ all -> 0x005c }
                                r14 = 1172566895(0x45e3f36f, float:7294.429)
                                r15 = 0
                                r17 = r9
                                java.lang.Object r9 = com.facetec.sdk.jf.c(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x005c }
                                goto L_0x005f
                            L_0x005c:
                                r0 = move-exception
                                goto L_0x0326
                            L_0x005f:
                                java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x005c }
                                r11 = 0
                                java.lang.Object r8 = r9.invoke(r11, r8)     // Catch:{ all -> 0x005c }
                                java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x005c }
                                int r8 = r8.intValue()     // Catch:{ all -> 0x005c }
                                r9 = -1
                                if (r8 != r9) goto L_0x007a
                                int r9 = $11
                                int r9 = r9 + 49
                                int r12 = r9 % 128
                                $10 = r12
                                int r9 = r9 % r2
                                if (r9 == 0) goto L_0x007c
                            L_0x007a:
                                r9 = 0
                                goto L_0x007d
                            L_0x007c:
                                r9 = 1
                            L_0x007d:
                                r12 = r9 ^ 1
                                if (r12 == r4) goto L_0x01de
                                byte[] r8 = f11189b
                                java.lang.String r12 = ""
                                if (r8 == 0) goto L_0x014d
                                int r15 = r8.length
                                byte[] r0 = new byte[r15]
                                r1 = 0
                            L_0x008b:
                                if (r1 >= r15) goto L_0x014c
                                int r18 = $11
                                int r13 = r18 + 69
                                int r14 = r13 % 128
                                $10 = r14
                                int r13 = r13 % r2
                                r14 = 977406282(0x3a42094a, float:7.401897E-4)
                                if (r13 == 0) goto L_0x00f3
                                byte r13 = r8[r1]
                                java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ all -> 0x005c }
                                java.lang.Object[] r10 = new java.lang.Object[r4]     // Catch:{ all -> 0x005c }
                                r10[r3] = r13     // Catch:{ all -> 0x005c }
                                java.lang.Object r13 = com.facetec.sdk.jf.c((int) r14)     // Catch:{ all -> 0x005c }
                                if (r13 != 0) goto L_0x00dd
                                int r13 = android.text.TextUtils.getOffsetAfter(r12, r3)     // Catch:{ all -> 0x005c }
                                int r19 = r13 + 23
                                int r13 = android.view.View.getDefaultSize(r3, r3)     // Catch:{ all -> 0x005c }
                                int r13 = 19788 - r13
                                char r13 = (char) r13     // Catch:{ all -> 0x005c }
                                int r14 = android.os.Process.myPid()     // Catch:{ all -> 0x005c }
                                int r14 = r14 >> 22
                                int r14 = r14 + 808
                                byte r7 = (byte) r3     // Catch:{ all -> 0x005c }
                                r2 = r7 | 43
                                byte r2 = (byte) r2     // Catch:{ all -> 0x005c }
                                java.lang.String r24 = $$c(r7, r2, r7)     // Catch:{ all -> 0x005c }
                                java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch:{ all -> 0x005c }
                                java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005c }
                                r2[r3] = r7     // Catch:{ all -> 0x005c }
                                r22 = -354857628(0xffffffffead94d64, float:-1.31351185E26)
                                r23 = 0
                                r20 = r13
                                r21 = r14
                                r25 = r2
                                java.lang.Object r13 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x005c }
                            L_0x00dd:
                                java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13     // Catch:{ all -> 0x005c }
                                java.lang.Object r2 = r13.invoke(r11, r10)     // Catch:{ all -> 0x005c }
                                java.lang.Byte r2 = (java.lang.Byte) r2     // Catch:{ all -> 0x005c }
                                byte r2 = r2.byteValue()     // Catch:{ all -> 0x005c }
                                r0[r1] = r2
                            L_0x00eb:
                                r2 = 2
                                r7 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                                r10 = 61914(0xf1da, float:8.676E-41)
                                goto L_0x008b
                            L_0x00f3:
                                byte r2 = r8[r1]
                                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x005c }
                                java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ all -> 0x005c }
                                r7[r3] = r2     // Catch:{ all -> 0x005c }
                                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r14)     // Catch:{ all -> 0x005c }
                                if (r2 != 0) goto L_0x013c
                                int r2 = android.os.Process.getThreadPriority(r3)     // Catch:{ all -> 0x005c }
                                int r2 = r2 + 20
                                int r2 = r2 >> 6
                                int r19 = 23 - r2
                                int r2 = android.os.Process.myPid()     // Catch:{ all -> 0x005c }
                                int r2 = r2 >> 22
                                int r2 = 19788 - r2
                                char r2 = (char) r2     // Catch:{ all -> 0x005c }
                                float r10 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x005c }
                                r13 = 0
                                int r10 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
                                int r10 = 808 - r10
                                byte r13 = (byte) r3     // Catch:{ all -> 0x005c }
                                r14 = r13 | 43
                                byte r14 = (byte) r14     // Catch:{ all -> 0x005c }
                                java.lang.String r24 = $$c(r13, r14, r13)     // Catch:{ all -> 0x005c }
                                java.lang.Class[] r13 = new java.lang.Class[r4]     // Catch:{ all -> 0x005c }
                                java.lang.Class r14 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005c }
                                r13[r3] = r14     // Catch:{ all -> 0x005c }
                                r22 = -354857628(0xffffffffead94d64, float:-1.31351185E26)
                                r23 = 0
                                r20 = r2
                                r21 = r10
                                r25 = r13
                                java.lang.Object r2 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x005c }
                            L_0x013c:
                                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x005c }
                                java.lang.Object r2 = r2.invoke(r11, r7)     // Catch:{ all -> 0x005c }
                                java.lang.Byte r2 = (java.lang.Byte) r2     // Catch:{ all -> 0x005c }
                                byte r2 = r2.byteValue()     // Catch:{ all -> 0x005c }
                                r0[r1] = r2
                                int r1 = r1 + r4
                                goto L_0x00eb
                            L_0x014c:
                                r8 = r0
                            L_0x014d:
                                if (r8 == 0) goto L_0x01c3
                                byte[] r0 = f11189b
                                int r1 = f11191d
                                r2 = 2
                                java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch:{ all -> 0x005c }
                                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x005c }
                                r7[r4] = r1     // Catch:{ all -> 0x005c }
                                java.lang.Integer r1 = java.lang.Integer.valueOf(r30)     // Catch:{ all -> 0x005c }
                                r7[r3] = r1     // Catch:{ all -> 0x005c }
                                r1 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x005c }
                                if (r1 != 0) goto L_0x01a4
                                int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x005c }
                                int r1 = r1 >> 16
                                int r19 = 24 - r1
                                int r1 = android.view.KeyEvent.keyCodeFromString(r12)     // Catch:{ all -> 0x005c }
                                r2 = 61914(0xf1da, float:8.676E-41)
                                int r1 = r1 + r2
                                char r1 = (char) r1     // Catch:{ all -> 0x005c }
                                int r2 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x005c }
                                int r2 = r2 >> 16
                                int r2 = r2 + 411
                                byte r8 = (byte) r3     // Catch:{ all -> 0x005c }
                                r10 = r8 | 44
                                byte r10 = (byte) r10     // Catch:{ all -> 0x005c }
                                java.lang.String r24 = $$c(r8, r10, r8)     // Catch:{ all -> 0x005c }
                                r8 = 2
                                java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x005c }
                                java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005c }
                                r10[r3] = r8     // Catch:{ all -> 0x005c }
                                r10[r4] = r8     // Catch:{ all -> 0x005c }
                                r22 = 1172566895(0x45e3f36f, float:7294.429)
                                r23 = 0
                                r20 = r1
                                r21 = r2
                                r25 = r10
                                java.lang.Object r1 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x005c }
                            L_0x01a4:
                                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x005c }
                                java.lang.Object r1 = r1.invoke(r11, r7)     // Catch:{ all -> 0x005c }
                                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x005c }
                                int r1 = r1.intValue()     // Catch:{ all -> 0x005c }
                                byte r0 = r0[r1]
                                long r0 = (long) r0
                                r7 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                                long r0 = r0 ^ r7
                                int r1 = (int) r0
                                byte r0 = (byte) r1
                                int r1 = f11188a
                                long r1 = (long) r1
                                long r1 = r1 ^ r7
                                int r2 = (int) r1
                                int r0 = r0 + r2
                                byte r8 = (byte) r0
                                goto L_0x01de
                            L_0x01c3:
                                short[] r0 = j
                                int r1 = f11191d
                                long r1 = (long) r1
                                r7 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                                long r1 = r1 ^ r7
                                int r2 = (int) r1
                                int r2 = r30 + r2
                                short r0 = r0[r2]
                                long r0 = (long) r0
                                long r0 = r0 ^ r7
                                int r1 = (int) r0
                                short r0 = (short) r1
                                int r1 = f11188a
                                long r1 = (long) r1
                                long r1 = r1 ^ r7
                                int r2 = (int) r1
                                int r0 = r0 + r2
                                short r8 = (short) r0
                            L_0x01de:
                                if (r8 <= 0) goto L_0x0312
                                int r0 = $10
                                int r0 = r0 + 101
                                int r1 = r0 % 128
                                $11 = r1
                                r1 = 2
                                int r0 = r0 % r1
                                if (r0 != 0) goto L_0x01ff
                                int r0 = r30 >> r8
                                r1 = 3
                                int r0 = r0 >> r1
                                int r1 = f11191d
                                long r1 = (long) r1
                                r12 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                                long r1 = r1 * r12
                                int r2 = (int) r1
                                int r0 = r0 << r2
                                if (r9 == 0) goto L_0x0212
                                goto L_0x0210
                            L_0x01ff:
                                r12 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                                int r0 = r30 + r8
                                r1 = 2
                                int r0 = r0 - r1
                                int r1 = f11191d
                                long r1 = (long) r1
                                long r1 = r1 ^ r12
                                int r2 = (int) r1
                                int r0 = r0 + r2
                                if (r9 == 0) goto L_0x0212
                            L_0x0210:
                                r1 = 1
                                goto L_0x0213
                            L_0x0212:
                                r1 = 0
                            L_0x0213:
                                int r0 = r0 + r1
                                r5.f11806a = r0
                                int r0 = f11190c
                                r1 = 4
                                java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x005c }
                                r1 = 3
                                r2[r1] = r6     // Catch:{ all -> 0x005c }
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x005c }
                                r1 = 2
                                r2[r1] = r0     // Catch:{ all -> 0x005c }
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r27)     // Catch:{ all -> 0x005c }
                                r2[r4] = r0     // Catch:{ all -> 0x005c }
                                r2[r3] = r5     // Catch:{ all -> 0x005c }
                                r0 = 737241846(0x2bf16af6, float:1.7153768E-12)
                                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x005c }
                                if (r0 != 0) goto L_0x0271
                                int r0 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ all -> 0x005c }
                                int r19 = r0 + 24
                                int r0 = android.view.View.getDefaultSize(r3, r3)     // Catch:{ all -> 0x005c }
                                char r0 = (char) r0     // Catch:{ all -> 0x005c }
                                int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x005c }
                                int r1 = r1 >> 16
                                int r1 = r1 + 1178
                                byte r7 = (byte) r3     // Catch:{ all -> 0x005c }
                                r9 = r7 | 45
                                byte r9 = (byte) r9     // Catch:{ all -> 0x005c }
                                java.lang.String r24 = $$c(r7, r9, r7)     // Catch:{ all -> 0x005c }
                                r7 = 4
                                java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch:{ all -> 0x005c }
                                java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
                                r7[r3] = r9     // Catch:{ all -> 0x005c }
                                java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005c }
                                r7[r4] = r10     // Catch:{ all -> 0x005c }
                                r12 = 2
                                r7[r12] = r10     // Catch:{ all -> 0x005c }
                                r10 = 3
                                r7[r10] = r9     // Catch:{ all -> 0x005c }
                                r22 = -76927272(0xfffffffffb6a2ed8, float:-1.2159476E36)
                                r23 = 0
                                r20 = r0
                                r21 = r1
                                r25 = r7
                                java.lang.Object r0 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x005c }
                            L_0x0271:
                                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x005c }
                                java.lang.Object r0 = r0.invoke(r11, r2)     // Catch:{ all -> 0x005c }
                                java.lang.StringBuilder r0 = (java.lang.StringBuilder) r0
                                char r1 = r5.f11809e
                                r0.append(r1)
                                char r0 = r5.f11809e
                                r5.f11808d = r0
                                byte[] r0 = f11189b
                                if (r0 == 0) goto L_0x02ac
                                int r1 = $10
                                int r1 = r1 + 63
                                int r2 = r1 % 128
                                $11 = r2
                                r2 = 2
                                int r1 = r1 % r2
                                if (r1 != 0) goto L_0x0296
                                int r1 = r0.length
                                byte[] r2 = new byte[r1]
                                goto L_0x0299
                            L_0x0296:
                                int r1 = r0.length
                                byte[] r2 = new byte[r1]
                            L_0x0299:
                                r7 = 0
                            L_0x029a:
                                if (r7 >= r1) goto L_0x02ab
                                byte r9 = r0[r7]
                                long r9 = (long) r9
                                r12 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                                long r9 = r9 ^ r12
                                int r10 = (int) r9
                                byte r9 = (byte) r10
                                r2[r7] = r9
                                int r7 = r7 + r4
                                goto L_0x029a
                            L_0x02ab:
                                r0 = r2
                            L_0x02ac:
                                if (r0 == 0) goto L_0x02b8
                                int r0 = $10
                                int r0 = r0 + 123
                                int r0 = r0 % 128
                                $11 = r0
                                r0 = 1
                                goto L_0x02b9
                            L_0x02b8:
                                r0 = 0
                            L_0x02b9:
                                r5.f11807c = r4
                            L_0x02bb:
                                int r1 = r5.f11807c
                                if (r1 >= r8) goto L_0x0312
                                if (r0 == 0) goto L_0x02e5
                                byte[] r1 = f11189b
                                int r2 = r5.f11806a
                                int r7 = r2 + -1
                                r5.f11806a = r7
                                byte r1 = r1[r2]
                                long r1 = (long) r1
                                r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                                long r1 = r1 ^ r9
                                int r2 = (int) r1
                                byte r1 = (byte) r2
                                char r2 = r5.f11808d
                                int r1 = r1 + r28
                                byte r1 = (byte) r1
                                r1 = r1 ^ r26
                                int r2 = r2 + r1
                                char r1 = (char) r2
                                r5.f11809e = r1
                                r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                                goto L_0x0303
                            L_0x02e5:
                                short[] r1 = j
                                int r2 = r5.f11806a
                                int r7 = r2 + -1
                                r5.f11806a = r7
                                short r1 = r1[r2]
                                long r1 = (long) r1
                                r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                                long r1 = r1 ^ r9
                                int r2 = (int) r1
                                short r1 = (short) r2
                                char r2 = r5.f11808d
                                int r1 = r1 + r28
                                short r1 = (short) r1
                                r1 = r1 ^ r26
                                int r2 = r2 + r1
                                char r1 = (char) r2
                                r5.f11809e = r1
                            L_0x0303:
                                char r1 = r5.f11809e
                                r6.append(r1)
                                char r1 = r5.f11809e
                                r5.f11808d = r1
                                int r1 = r5.f11807c
                                int r1 = r1 + r4
                                r5.f11807c = r1
                                goto L_0x02bb
                            L_0x0312:
                                java.lang.String r0 = r6.toString()
                                int r1 = $10
                                int r1 = r1 + 85
                                int r2 = r1 % 128
                                $11 = r2
                                r2 = 2
                                int r1 = r1 % r2
                                if (r1 == 0) goto L_0x0325
                                r31[r3] = r0
                                return
                            L_0x0325:
                                throw r11
                            L_0x0326:
                                java.lang.Throwable r1 = r0.getCause()
                                if (r1 == 0) goto L_0x032d
                                throw r1
                            L_0x032d:
                                throw r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fa.AnonymousClass10.i(byte, int, short, int, int, java.lang.Object[]):void");
                        }

                        public static void init$0() {
                            $$a = new byte[]{18, -109, 83, -16};
                            $$b = 37;
                        }

                        public final Object a() {
                            TreeMap treeMap = new TreeMap();
                            int i6 = f11194h + 53;
                            f11193f = i6 % 128;
                            if (i6 % 2 == 0) {
                                return treeMap;
                            }
                            throw null;
                        }
                    };
                } else {
                    if (a3 instanceof ParameterizedType) {
                        j = (f11182i + 115) % 128;
                        if (!String.class.isAssignableFrom(gj.d(((ParameterizedType) a3).getActualTypeArguments()[0]).d())) {
                            fkVar2 = new fk() {

                                /* renamed from: a  reason: collision with root package name */
                                public static int f11250a;

                                /* renamed from: c  reason: collision with root package name */
                                public static int f11251c;

                                public static int b() {
                                    int i6 = f11251c;
                                    int i9 = i6 % 8518744;
                                    f11251c = i6 + 1;
                                    if (i9 != 0) {
                                        return f11250a;
                                    }
                                    int myUid = Process.myUid();
                                    f11250a = myUid;
                                    return myUid;
                                }

                                public final Object a() {
                                    return new LinkedHashMap();
                                }
                            };
                            j = (f11182i + 93) % 128;
                        }
                    }
                    fkVar2 = new fk() {

                        /* renamed from: a  reason: collision with root package name */
                        public static int f11252a;

                        /* renamed from: c  reason: collision with root package name */
                        public static int f11253c;

                        public static int e() {
                            int i6 = f11253c;
                            int i9 = i6 % 9473212;
                            f11253c = i6 + 1;
                            if (i9 != 0) {
                                return f11252a;
                            }
                            int id2 = (int) Thread.currentThread().getId();
                            f11252a = id2;
                            return id2;
                        }

                        public final Object a() {
                            return new fh();
                        }
                    };
                }
            }
        } else if (SortedSet.class.isAssignableFrom(d9)) {
            fkVar2 = new fk() {

                /* renamed from: a  reason: collision with root package name */
                public static int f11234a;

                /* renamed from: e  reason: collision with root package name */
                public static int f11235e;

                public static int c() {
                    int i6 = f11235e;
                    int i9 = i6 % 8401046;
                    f11235e = i6 + 1;
                    if (i9 != 0) {
                        return f11234a;
                    }
                    int myUid = Process.myUid();
                    f11234a = myUid;
                    return myUid;
                }

                public final Object a() {
                    return new TreeSet();
                }
            };
        } else if (Set.class.isAssignableFrom(d9)) {
            fkVar2 = new fk() {

                /* renamed from: c  reason: collision with root package name */
                public static int f11239c;

                /* renamed from: d  reason: collision with root package name */
                public static int f11240d;

                public static int c() {
                    int i6 = f11240d;
                    int i9 = i6 % 8158933;
                    f11240d = i6 + 1;
                    if (i9 != 0) {
                        return f11239c;
                    }
                    int activeCount = Thread.activeCount();
                    f11239c = activeCount;
                    return activeCount;
                }

                public final Object a() {
                    return new LinkedHashSet();
                }
            };
        } else if (Queue.class.isAssignableFrom(d9)) {
            fkVar2 = new fk() {

                /* renamed from: a  reason: collision with root package name */
                public static int f11186a;

                /* renamed from: c  reason: collision with root package name */
                public static int f11187c;

                public static int b() {
                    int i6 = f11186a;
                    int i9 = i6 % 9562625;
                    f11186a = i6 + 1;
                    if (i9 != 0) {
                        return f11187c;
                    }
                    int freeMemory = (int) Runtime.getRuntime().freeMemory();
                    f11187c = freeMemory;
                    return freeMemory;
                }

                public final Object a() {
                    return new ArrayDeque();
                }
            };
        } else {
            fkVar2 = new fk() {

                /* renamed from: a  reason: collision with root package name */
                public static int f11241a;

                /* renamed from: d  reason: collision with root package name */
                public static int f11242d;

                public static int c() {
                    int i6 = f11241a;
                    int i9 = i6 % 9181490;
                    f11241a = i6 + 1;
                    if (i9 != 0) {
                        return f11242d;
                    }
                    int priority = Thread.currentThread().getPriority();
                    f11242d = priority;
                    return priority;
                }

                public final Object a() {
                    return new ArrayList();
                }
            };
        }
        if (fkVar2 != null) {
            return fkVar2;
        }
        final String c10 = c((Class<?>) d9);
        if (c10 != null) {
            return new fk<T>() {
                private static final byte[] $$a = null;
                private static final int $$b = 0;
                private static final byte[] $$c = null;
                private static final int $$d = 0;
                private static int $10 = 0;
                private static int $11 = 1;

                /* renamed from: b  reason: collision with root package name */
                private static int f11214b = 738587461;

                /* renamed from: c  reason: collision with root package name */
                private static int f11215c = 1171865591;

                /* renamed from: e  reason: collision with root package name */
                private static int f11216e = 1286540788;

                /* renamed from: f  reason: collision with root package name */
                private static short[] f11217f;

                /* renamed from: g  reason: collision with root package name */
                private static int f11218g = 1;

                /* renamed from: h  reason: collision with root package name */
                private static byte[] f11219h = {16, 53, -38, 56, -49, 54, -27, -36, 115, -49, -64, 56, -49, 54, -59, -4, 3, Framer.STDERR_FRAME_PREFIX, 51, 52, -57, 63, -60, 29, -64, Framer.STDOUT_FRAME_PREFIX, -20, 18, 54, -49, 60, -38, 55, 51, 52, 53, -55, -26, 4, -58, 55, Framer.STDIN_FRAME_PREFIX, -64, Framer.STDOUT_FRAME_PREFIX, -20, 18, 54, -49, 60, -38, 55, 51, 52, 53, -55, -26, -38, 8, 52, -117, 115, -49, -64, 56, -49, 54, -59, -4, 3, Framer.STDERR_FRAME_PREFIX, 51, 52, -57, 63, -60, 14, -59, -49, 60, -49, 23, 56, -115, 0, 48, -61, -56, 51, -55, 59, -38, 52, -56, -2, 0, 48, 54, -55, -12, 114, -62, Framer.STDERR_FRAME_PREFIX, -52, -13, 5, 38, -58, -1, 6, 48, -61, -56, 51, -55, 59, -38, 52, -56, -1, 118, 52, 10};
                private static int j = 0;

                /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static java.lang.String $$e(short r6, short r7, int r8) {
                    /*
                        int r7 = r7 * 4
                        int r7 = r7 + 1
                        int r6 = r6 + 74
                        byte[] r0 = $$c
                        int r8 = r8 + 4
                        byte[] r1 = new byte[r7]
                        r2 = 0
                        if (r0 != 0) goto L_0x0013
                        r3 = r6
                        r6 = r7
                        r5 = 0
                        goto L_0x0025
                    L_0x0013:
                        r3 = 0
                    L_0x0014:
                        int r8 = r8 + 1
                        byte r4 = (byte) r6
                        int r5 = r3 + 1
                        r1[r3] = r4
                        if (r5 != r7) goto L_0x0023
                        java.lang.String r6 = new java.lang.String
                        r6.<init>(r1, r2)
                        return r6
                    L_0x0023:
                        byte r3 = r0[r8]
                    L_0x0025:
                        int r6 = r6 + r3
                        r3 = r5
                        goto L_0x0014
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fa.AnonymousClass15.$$e(short, short, int):java.lang.String");
                }

                static {
                    init$1();
                    init$0();
                }

                /* JADX WARNING: Code restructure failed: missing block: B:18:0x008c, code lost:
                    if (r8 != null) goto L_0x0093;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:20:0x0091, code lost:
                    if (r8 != null) goto L_0x0093;
                 */
                /* JADX WARNING: Removed duplicated region for block: B:62:0x0282  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static void i(byte r26, int r27, short r28, int r29, int r30, java.lang.Object[] r31) {
                    /*
                        r1 = 3
                        r2 = 2
                        r3 = 0
                        r4 = 1
                        com.facetec.sdk.hh r5 = new com.facetec.sdk.hh
                        r5.<init>()
                        java.lang.StringBuilder r6 = new java.lang.StringBuilder
                        r6.<init>()
                        int r7 = f11215c
                        java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x005d }
                        java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x005d }
                        r8[r4] = r7     // Catch:{ all -> 0x005d }
                        java.lang.Integer r7 = java.lang.Integer.valueOf(r29)     // Catch:{ all -> 0x005d }
                        r8[r3] = r7     // Catch:{ all -> 0x005d }
                        r7 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                        java.lang.Object r9 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x005d }
                        r10 = 61914(0xf1da, float:8.676E-41)
                        java.lang.String r11 = ""
                        if (r9 != 0) goto L_0x0060
                        int r9 = android.text.TextUtils.indexOf(r11, r11, r3)     // Catch:{ all -> 0x005d }
                        int r12 = r9 + 24
                        int r9 = android.view.KeyEvent.getDeadChar(r3, r3)     // Catch:{ all -> 0x005d }
                        int r9 = r9 + r10
                        char r13 = (char) r9     // Catch:{ all -> 0x005d }
                        int r9 = android.text.TextUtils.indexOf(r11, r11, r3)     // Catch:{ all -> 0x005d }
                        int r14 = 411 - r9
                        byte r9 = (byte) r4     // Catch:{ all -> 0x005d }
                        int r15 = r9 + -1
                        byte r15 = (byte) r15     // Catch:{ all -> 0x005d }
                        int r0 = r15 + -1
                        byte r0 = (byte) r0     // Catch:{ all -> 0x005d }
                        java.lang.String r17 = $$e(r9, r15, r0)     // Catch:{ all -> 0x005d }
                        java.lang.Class[] r0 = new java.lang.Class[r2]     // Catch:{ all -> 0x005d }
                        java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005d }
                        r0[r3] = r9     // Catch:{ all -> 0x005d }
                        r0[r4] = r9     // Catch:{ all -> 0x005d }
                        r15 = 1172566895(0x45e3f36f, float:7294.429)
                        r16 = 0
                        r18 = r0
                        java.lang.Object r9 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x005d }
                        goto L_0x0060
                    L_0x005d:
                        r0 = move-exception
                        goto L_0x03d8
                    L_0x0060:
                        java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x005d }
                        r0 = 0
                        java.lang.Object r8 = r9.invoke(r0, r8)     // Catch:{ all -> 0x005d }
                        java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x005d }
                        int r8 = r8.intValue()     // Catch:{ all -> 0x005d }
                        r9 = -1
                        if (r8 != r9) goto L_0x0072
                        r9 = 1
                        goto L_0x007b
                    L_0x0072:
                        int r9 = $10
                        int r9 = r9 + 109
                        int r9 = r9 % 128
                        $11 = r9
                        r9 = 0
                    L_0x007b:
                        if (r9 == 0) goto L_0x01e8
                        int r8 = $11
                        int r8 = r8 + r1
                        int r14 = r8 % 128
                        $10 = r14
                        int r8 = r8 % r2
                        if (r8 == 0) goto L_0x008f
                        byte[] r8 = f11219h
                        r14 = 58
                        int r14 = r14 / r3
                        if (r8 == 0) goto L_0x0162
                        goto L_0x0093
                    L_0x008f:
                        byte[] r8 = f11219h
                        if (r8 == 0) goto L_0x0162
                    L_0x0093:
                        int r14 = r8.length
                        byte[] r15 = new byte[r14]
                        r1 = 0
                    L_0x0097:
                        if (r1 >= r14) goto L_0x0161
                        int r17 = $11
                        int r12 = r17 + 25
                        int r13 = r12 % 128
                        $10 = r13
                        int r12 = r12 % r2
                        r13 = 977406282(0x3a42094a, float:7.401897E-4)
                        if (r12 == 0) goto L_0x0108
                        byte r12 = r8[r1]
                        java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x005d }
                        java.lang.Object[] r10 = new java.lang.Object[r4]     // Catch:{ all -> 0x005d }
                        r10[r3] = r12     // Catch:{ all -> 0x005d }
                        java.lang.Object r12 = com.facetec.sdk.jf.c((int) r13)     // Catch:{ all -> 0x005d }
                        if (r12 != 0) goto L_0x00f0
                        r12 = 48
                        char r13 = android.text.AndroidCharacter.getMirror(r12)     // Catch:{ all -> 0x005d }
                        int r19 = r13 + -25
                        char r12 = android.text.AndroidCharacter.getMirror(r12)     // Catch:{ all -> 0x005d }
                        int r12 = r12 + 19740
                        char r12 = (char) r12     // Catch:{ all -> 0x005d }
                        long r17 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x005d }
                        r20 = 0
                        int r13 = (r17 > r20 ? 1 : (r17 == r20 ? 0 : -1))
                        int r13 = r13 + 807
                        byte r7 = (byte) r2     // Catch:{ all -> 0x005d }
                        int r0 = r7 + -2
                        byte r0 = (byte) r0     // Catch:{ all -> 0x005d }
                        int r2 = r0 + -1
                        byte r2 = (byte) r2     // Catch:{ all -> 0x005d }
                        java.lang.String r24 = $$e(r7, r0, r2)     // Catch:{ all -> 0x005d }
                        java.lang.Class[] r0 = new java.lang.Class[r4]     // Catch:{ all -> 0x005d }
                        java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005d }
                        r0[r3] = r2     // Catch:{ all -> 0x005d }
                        r22 = -354857628(0xffffffffead94d64, float:-1.31351185E26)
                        r23 = 0
                        r20 = r12
                        r21 = r13
                        r25 = r0
                        java.lang.Object r12 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x005d }
                    L_0x00f0:
                        java.lang.reflect.Method r12 = (java.lang.reflect.Method) r12     // Catch:{ all -> 0x005d }
                        r0 = 0
                        java.lang.Object r2 = r12.invoke(r0, r10)     // Catch:{ all -> 0x005d }
                        java.lang.Byte r2 = (java.lang.Byte) r2     // Catch:{ all -> 0x005d }
                        byte r0 = r2.byteValue()     // Catch:{ all -> 0x005d }
                        r15[r1] = r0
                    L_0x00ff:
                        r0 = 0
                        r2 = 2
                        r7 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                        r10 = 61914(0xf1da, float:8.676E-41)
                        goto L_0x0097
                    L_0x0108:
                        byte r0 = r8[r1]
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x005d }
                        java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch:{ all -> 0x005d }
                        r2[r3] = r0     // Catch:{ all -> 0x005d }
                        java.lang.Object r0 = com.facetec.sdk.jf.c((int) r13)     // Catch:{ all -> 0x005d }
                        if (r0 != 0) goto L_0x0150
                        int r0 = android.text.TextUtils.indexOf(r11, r11, r3)     // Catch:{ all -> 0x005d }
                        int r19 = r0 + 23
                        int r0 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x005d }
                        int r0 = r0 >> 16
                        int r0 = r0 + 19788
                        char r0 = (char) r0     // Catch:{ all -> 0x005d }
                        int r7 = android.os.Process.myPid()     // Catch:{ all -> 0x005d }
                        int r7 = r7 >> 22
                        int r7 = 808 - r7
                        r10 = 2
                        byte r12 = (byte) r10     // Catch:{ all -> 0x005d }
                        int r13 = r12 + -2
                        byte r10 = (byte) r13     // Catch:{ all -> 0x005d }
                        int r13 = r10 + -1
                        byte r13 = (byte) r13     // Catch:{ all -> 0x005d }
                        java.lang.String r24 = $$e(r12, r10, r13)     // Catch:{ all -> 0x005d }
                        java.lang.Class[] r10 = new java.lang.Class[r4]     // Catch:{ all -> 0x005d }
                        java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005d }
                        r10[r3] = r12     // Catch:{ all -> 0x005d }
                        r22 = -354857628(0xffffffffead94d64, float:-1.31351185E26)
                        r23 = 0
                        r20 = r0
                        r21 = r7
                        r25 = r10
                        java.lang.Object r0 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x005d }
                    L_0x0150:
                        java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x005d }
                        r7 = 0
                        java.lang.Object r0 = r0.invoke(r7, r2)     // Catch:{ all -> 0x005d }
                        java.lang.Byte r0 = (java.lang.Byte) r0     // Catch:{ all -> 0x005d }
                        byte r0 = r0.byteValue()     // Catch:{ all -> 0x005d }
                        r15[r1] = r0
                        int r1 = r1 + r4
                        goto L_0x00ff
                    L_0x0161:
                        r8 = r15
                    L_0x0162:
                        if (r8 == 0) goto L_0x0265
                        int r0 = $10
                        int r0 = r0 + 93
                        int r1 = r0 % 128
                        $11 = r1
                        r1 = 2
                        int r0 = r0 % r1
                        if (r0 != 0) goto L_0x01ef
                        byte[] r0 = f11219h
                        int r2 = f11214b
                        java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch:{ all -> 0x005d }
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x005d }
                        r7[r4] = r1     // Catch:{ all -> 0x005d }
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r30)     // Catch:{ all -> 0x005d }
                        r7[r3] = r1     // Catch:{ all -> 0x005d }
                        r1 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                        java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x005d }
                        if (r1 != 0) goto L_0x01c9
                        int r1 = android.graphics.Color.rgb(r3, r3, r3)     // Catch:{ all -> 0x005d }
                        r2 = 16777240(0x1000018, float:2.3509954E-38)
                        int r19 = r1 + r2
                        int r1 = android.view.KeyEvent.keyCodeFromString(r11)     // Catch:{ all -> 0x005d }
                        r2 = 61914(0xf1da, float:8.676E-41)
                        int r10 = r2 - r1
                        char r1 = (char) r10     // Catch:{ all -> 0x005d }
                        int r2 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x005d }
                        int r2 = r2 >> 8
                        int r2 = 411 - r2
                        byte r8 = (byte) r4     // Catch:{ all -> 0x005d }
                        int r10 = r8 + -1
                        byte r10 = (byte) r10     // Catch:{ all -> 0x005d }
                        int r12 = r10 + -1
                        byte r12 = (byte) r12     // Catch:{ all -> 0x005d }
                        java.lang.String r24 = $$e(r8, r10, r12)     // Catch:{ all -> 0x005d }
                        r8 = 2
                        java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x005d }
                        java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005d }
                        r10[r3] = r8     // Catch:{ all -> 0x005d }
                        r10[r4] = r8     // Catch:{ all -> 0x005d }
                        r22 = 1172566895(0x45e3f36f, float:7294.429)
                        r23 = 0
                        r20 = r1
                        r21 = r2
                        r25 = r10
                        java.lang.Object r1 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x005d }
                    L_0x01c9:
                        java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x005d }
                        r2 = 0
                        java.lang.Object r1 = r1.invoke(r2, r7)     // Catch:{ all -> 0x005d }
                        java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x005d }
                        int r1 = r1.intValue()     // Catch:{ all -> 0x005d }
                        byte r0 = r0[r1]
                        long r0 = (long) r0
                        r7 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                        long r0 = r0 + r7
                        int r1 = (int) r0
                        byte r0 = (byte) r1
                        int r1 = f11215c
                        long r1 = (long) r1
                        long r1 = r1 ^ r7
                        int r2 = (int) r1
                        int r0 = r0 >>> r2
                    L_0x01e7:
                        byte r8 = (byte) r0
                    L_0x01e8:
                        r12 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                        goto L_0x0280
                    L_0x01ef:
                        byte[] r0 = f11219h
                        int r1 = f11214b
                        r2 = 2
                        java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch:{ all -> 0x005d }
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x005d }
                        r7[r4] = r1     // Catch:{ all -> 0x005d }
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r30)     // Catch:{ all -> 0x005d }
                        r7[r3] = r1     // Catch:{ all -> 0x005d }
                        r1 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                        java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x005d }
                        if (r1 != 0) goto L_0x0246
                        int r1 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x005d }
                        int r1 = r1 >> 16
                        int r19 = r1 + 24
                        int r1 = android.graphics.Color.blue(r3)     // Catch:{ all -> 0x005d }
                        r2 = 61914(0xf1da, float:8.676E-41)
                        int r10 = r2 - r1
                        char r1 = (char) r10     // Catch:{ all -> 0x005d }
                        int r2 = android.os.Process.getGidForName(r11)     // Catch:{ all -> 0x005d }
                        int r2 = 410 - r2
                        byte r8 = (byte) r4     // Catch:{ all -> 0x005d }
                        int r10 = r8 + -1
                        byte r10 = (byte) r10     // Catch:{ all -> 0x005d }
                        int r12 = r10 + -1
                        byte r12 = (byte) r12     // Catch:{ all -> 0x005d }
                        java.lang.String r24 = $$e(r8, r10, r12)     // Catch:{ all -> 0x005d }
                        r8 = 2
                        java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x005d }
                        java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005d }
                        r10[r3] = r8     // Catch:{ all -> 0x005d }
                        r10[r4] = r8     // Catch:{ all -> 0x005d }
                        r22 = 1172566895(0x45e3f36f, float:7294.429)
                        r23 = 0
                        r20 = r1
                        r21 = r2
                        r25 = r10
                        java.lang.Object r1 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x005d }
                    L_0x0246:
                        java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x005d }
                        r2 = 0
                        java.lang.Object r1 = r1.invoke(r2, r7)     // Catch:{ all -> 0x005d }
                        java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x005d }
                        int r1 = r1.intValue()     // Catch:{ all -> 0x005d }
                        byte r0 = r0[r1]
                        long r0 = (long) r0
                        r7 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                        long r0 = r0 ^ r7
                        int r1 = (int) r0
                        byte r0 = (byte) r1
                        int r1 = f11215c
                        long r1 = (long) r1
                        long r1 = r1 ^ r7
                        int r2 = (int) r1
                        int r0 = r0 + r2
                        goto L_0x01e7
                    L_0x0265:
                        short[] r0 = f11217f
                        int r1 = f11214b
                        long r1 = (long) r1
                        r12 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                        long r1 = r1 ^ r12
                        int r2 = (int) r1
                        int r2 = r30 + r2
                        short r0 = r0[r2]
                        long r0 = (long) r0
                        long r0 = r0 ^ r12
                        int r1 = (int) r0
                        short r0 = (short) r1
                        int r1 = f11215c
                        long r1 = (long) r1
                        long r1 = r1 ^ r12
                        int r2 = (int) r1
                        int r0 = r0 + r2
                        short r8 = (short) r0
                    L_0x0280:
                        if (r8 <= 0) goto L_0x03d1
                        int r0 = r30 + r8
                        r1 = 2
                        int r0 = r0 - r1
                        int r1 = f11214b
                        long r1 = (long) r1
                        long r1 = r1 ^ r12
                        int r2 = (int) r1
                        int r0 = r0 + r2
                        if (r9 == 0) goto L_0x0298
                        int r1 = $11
                        int r1 = r1 + 97
                        int r1 = r1 % 128
                        $10 = r1
                        r1 = 1
                        goto L_0x0299
                    L_0x0298:
                        r1 = 0
                    L_0x0299:
                        int r0 = r0 + r1
                        r5.f11806a = r0
                        int r0 = f11216e
                        r1 = 4
                        java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x005d }
                        r1 = 3
                        r2[r1] = r6     // Catch:{ all -> 0x005d }
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x005d }
                        r1 = 2
                        r2[r1] = r0     // Catch:{ all -> 0x005d }
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r27)     // Catch:{ all -> 0x005d }
                        r2[r4] = r0     // Catch:{ all -> 0x005d }
                        r2[r3] = r5     // Catch:{ all -> 0x005d }
                        r0 = 737241846(0x2bf16af6, float:1.7153768E-12)
                        java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x005d }
                        if (r0 != 0) goto L_0x02fb
                        int r0 = android.os.Process.myPid()     // Catch:{ all -> 0x005d }
                        int r0 = r0 >> 22
                        int r19 = r0 + 24
                        int r0 = android.text.TextUtils.getTrimmedLength(r11)     // Catch:{ all -> 0x005d }
                        char r0 = (char) r0     // Catch:{ all -> 0x005d }
                        float r1 = android.util.TypedValue.complexToFloat(r3)     // Catch:{ all -> 0x005d }
                        r7 = 0
                        int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
                        int r1 = 1178 - r1
                        byte r7 = (byte) r3     // Catch:{ all -> 0x005d }
                        byte r9 = (byte) r7     // Catch:{ all -> 0x005d }
                        int r10 = r9 + -1
                        byte r10 = (byte) r10     // Catch:{ all -> 0x005d }
                        java.lang.String r24 = $$e(r7, r9, r10)     // Catch:{ all -> 0x005d }
                        r7 = 4
                        java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch:{ all -> 0x005d }
                        java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
                        r7[r3] = r9     // Catch:{ all -> 0x005d }
                        java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005d }
                        r7[r4] = r10     // Catch:{ all -> 0x005d }
                        r11 = 2
                        r7[r11] = r10     // Catch:{ all -> 0x005d }
                        r10 = 3
                        r7[r10] = r9     // Catch:{ all -> 0x005d }
                        r22 = -76927272(0xfffffffffb6a2ed8, float:-1.2159476E36)
                        r23 = 0
                        r20 = r0
                        r21 = r1
                        r25 = r7
                        java.lang.Object r0 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x005d }
                    L_0x02fb:
                        java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x005d }
                        r1 = 0
                        java.lang.Object r0 = r0.invoke(r1, r2)     // Catch:{ all -> 0x005d }
                        java.lang.StringBuilder r0 = (java.lang.StringBuilder) r0
                        char r1 = r5.f11809e
                        r0.append(r1)
                        char r0 = r5.f11809e
                        r5.f11808d = r0
                        byte[] r0 = f11219h
                        if (r0 == 0) goto L_0x0342
                        int r1 = r0.length
                        byte[] r2 = new byte[r1]
                        r7 = 0
                    L_0x0315:
                        if (r7 >= r1) goto L_0x0341
                        int r9 = $10
                        int r9 = r9 + 57
                        int r10 = r9 % 128
                        $11 = r10
                        r10 = 2
                        int r9 = r9 % r10
                        if (r9 != 0) goto L_0x0332
                        byte r9 = r0[r7]
                        long r9 = (long) r9
                        r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                        long r9 = r9 & r11
                        int r10 = (int) r9
                        byte r9 = (byte) r10
                        r2[r7] = r9
                        int r7 = r7 % r3
                        goto L_0x0315
                    L_0x0332:
                        r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                        byte r9 = r0[r7]
                        long r9 = (long) r9
                        long r9 = r9 ^ r11
                        int r10 = (int) r9
                        byte r9 = (byte) r10
                        r2[r7] = r9
                        int r7 = r7 + r4
                        goto L_0x0315
                    L_0x0341:
                        r0 = r2
                    L_0x0342:
                        if (r0 == 0) goto L_0x0346
                        r0 = 1
                        goto L_0x0347
                    L_0x0346:
                        r0 = 0
                    L_0x0347:
                        r5.f11807c = r4
                    L_0x0349:
                        int r1 = r5.f11807c
                        if (r1 >= r8) goto L_0x03d1
                        int r1 = $10
                        int r2 = r1 + 73
                        int r2 = r2 % 128
                        $11 = r2
                        if (r0 == 0) goto L_0x03a2
                        int r1 = r1 + 89
                        int r2 = r1 % 128
                        $11 = r2
                        r2 = 2
                        int r1 = r1 % r2
                        if (r1 != 0) goto L_0x0386
                        byte[] r1 = f11219h
                        int r7 = r5.f11806a
                        int r9 = r7 + -1
                        r5.f11806a = r9
                        byte r1 = r1[r7]
                        long r9 = (long) r1
                        r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                        long r9 = r9 - r11
                        int r1 = (int) r9
                        byte r1 = (byte) r1
                        char r7 = r5.f11808d
                        int r1 = r1 / r28
                        byte r1 = (byte) r1
                        r1 = r1 ^ r26
                        int r7 = r7 * r1
                    L_0x037d:
                        char r1 = (char) r7
                        r5.f11809e = r1
                        r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                        goto L_0x03c1
                    L_0x0386:
                        byte[] r1 = f11219h
                        int r7 = r5.f11806a
                        int r9 = r7 + -1
                        r5.f11806a = r9
                        byte r1 = r1[r7]
                        long r9 = (long) r1
                        r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                        long r9 = r9 ^ r11
                        int r1 = (int) r9
                        byte r1 = (byte) r1
                        char r7 = r5.f11808d
                        int r1 = r1 + r28
                        byte r1 = (byte) r1
                        r1 = r1 ^ r26
                        int r7 = r7 + r1
                        goto L_0x037d
                    L_0x03a2:
                        r2 = 2
                        short[] r1 = f11217f
                        int r7 = r5.f11806a
                        int r9 = r7 + -1
                        r5.f11806a = r9
                        short r1 = r1[r7]
                        long r9 = (long) r1
                        r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                        long r9 = r9 ^ r11
                        int r1 = (int) r9
                        short r1 = (short) r1
                        char r7 = r5.f11808d
                        int r1 = r1 + r28
                        short r1 = (short) r1
                        r1 = r1 ^ r26
                        int r7 = r7 + r1
                        char r1 = (char) r7
                        r5.f11809e = r1
                    L_0x03c1:
                        char r1 = r5.f11809e
                        r6.append(r1)
                        char r1 = r5.f11809e
                        r5.f11808d = r1
                        int r1 = r5.f11807c
                        int r1 = r1 + r4
                        r5.f11807c = r1
                        goto L_0x0349
                    L_0x03d1:
                        java.lang.String r0 = r6.toString()
                        r31[r3] = r0
                        return
                    L_0x03d8:
                        java.lang.Throwable r1 = r0.getCause()
                        if (r1 == 0) goto L_0x03df
                        throw r1
                    L_0x03df:
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fa.AnonymousClass15.i(byte, int, short, int, int, java.lang.Object[]):void");
                }

                public static void init$0() {
                    $$a = new byte[]{58, 15, -105, -93};
                    $$b = 105;
                }

                public static void init$1() {
                    $$c = new byte[]{91, 36, 46, -38};
                    $$d = 120;
                }

                /* JADX WARNING: Removed duplicated region for block: B:7:0x0025  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static void k(short r5, int r6, int r7, java.lang.Object[] r8) {
                    /*
                        int r7 = r7 * 3
                        int r0 = r7 + 1
                        int r6 = r6 + 4
                        int r5 = r5 + 97
                        byte[] r1 = $$a
                        byte[] r0 = new byte[r0]
                        r2 = -1
                        if (r1 != 0) goto L_0x0013
                        r2 = r1
                        r3 = -1
                        r1 = r6
                        goto L_0x002c
                    L_0x0013:
                        int r2 = r2 + 1
                        int r6 = r6 + 1
                        byte r3 = (byte) r5
                        r0[r2] = r3
                        if (r2 != r7) goto L_0x0025
                        java.lang.String r5 = new java.lang.String
                        r6 = 0
                        r5.<init>(r0, r6)
                        r8[r6] = r5
                        return
                    L_0x0025:
                        byte r3 = r1[r6]
                        r4 = r1
                        r1 = r6
                        r6 = r3
                        r3 = r2
                        r2 = r4
                    L_0x002c:
                        int r6 = -r6
                        int r5 = r5 + r6
                        r6 = r1
                        r1 = r2
                        r2 = r3
                        goto L_0x0013
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fa.AnonymousClass15.k(short, int, int, java.lang.Object[]):void");
                }

                public final T a() {
                    throw new eg(c10);
                }

                /* JADX WARNING: Code restructure failed: missing block: B:39:0x06b9, code lost:
                    if (r0.contains(((java.lang.reflect.Field) r3).get((java.lang.Object) null)) != false) goto L_0x06bb;
                 */
                /* JADX WARNING: Removed duplicated region for block: B:93:0x0ad5  */
                /* JADX WARNING: Removed duplicated region for block: B:94:0x0ad8  */
                /* JADX WARNING: Removed duplicated region for block: B:97:0x0ade  */
                /* JADX WARNING: Removed duplicated region for block: B:99:0x0bc1  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public static java.lang.Object[] a(android.content.Context r32, int r33, int r34, int r35) {
                    /*
                        r0 = r32
                        r1 = r33
                        r2 = r35
                        r3 = 4
                        r10 = 8
                        r12 = 0
                        r13 = 1
                        java.lang.String r14 = ""
                        int r15 = ~r1
                        int r4 = ~r1
                        r5 = 3
                        r6 = 2
                        r11 = 0
                        if (r0 != 0) goto L_0x00af
                        int r0 = f11218g
                        r7 = r0 ^ 125(0x7d, float:1.75E-43)
                        r0 = r0 & 125(0x7d, float:1.75E-43)
                        int r0 = r0 << r13
                        int r7 = r7 + r0
                        int r7 = r7 % 128
                        j = r7
                        java.lang.Object[] r0 = new java.lang.Object[r3]
                        int[] r3 = new int[r13]
                        r0[r12] = r3
                        int[] r3 = new int[r13]
                        r0[r6] = r3
                        int[] r6 = new int[r13]
                        r0[r5] = r6
                        int[] r6 = (int[]) r6
                        r6[r12] = r1
                        int[] r3 = (int[]) r3
                        r3[r12] = r1
                        r0[r13] = r11
                        r3 = -445455284(0xffffffffe572e44c, float:-7.1689E22)
                        r5 = r3 | r1
                        int r5 = ~r5
                        r6 = -1050508212(0xffffffffc162844c, float:-14.157299)
                        r5 = r5 | r6
                        int r5 = r5 * -502
                        r6 = 1267886891(0x4b926b2b, float:1.9191382E7)
                        int r5 = r5 + r6
                        r6 = -142874770(0xfffffffff77be76e, float:-5.1092206E33)
                        r4 = r4 | r6
                        int r4 = ~r4
                        int r4 = r4 * -502
                        int r4 = r4 + r5
                        r5 = -907633443(0xffffffffc9e69cdd, float:-1889179.6)
                        r1 = r1 | r5
                        int r1 = ~r1
                        r1 = r1 | r3
                        int r1 = r1 * 502
                        int r1 = r1 + r4
                        int r3 = r1 << 1
                        int r3 = r3 - r1
                        int r1 = com.facetec.sdk.qt.b()
                        int r4 = r3 * 934
                        int r5 = r2 * -932
                        int r5 = r5 + r4
                        int r4 = ~r2
                        int r6 = ~r3
                        int r7 = ~r1
                        r8 = r6 ^ r7
                        r6 = r6 & r7
                        r6 = r6 | r8
                        int r6 = ~r6
                        r6 = r6 | r4
                        int r6 = r6 * -933
                        int r6 = -r6
                        int r6 = -r6
                        r7 = r5 | r6
                        int r7 = r7 << r13
                        r5 = r5 ^ r6
                        int r7 = r7 - r5
                        int r5 = ~r2
                        int r1 = ~r1
                        r6 = r5 ^ r1
                        r1 = r1 & r5
                        r1 = r1 | r6
                        int r1 = ~r1
                        r5 = r4 ^ r3
                        r4 = r4 & r3
                        r4 = r4 | r5
                        int r4 = ~r4
                        r1 = r1 | r4
                        int r1 = r1 * 933
                        int r1 = r1 + r7
                        r4 = r3 ^ r2
                        r2 = r2 & r3
                        r2 = r2 | r4
                        int r2 = ~r2
                        int r2 = r2 * 933
                        r3 = r1 ^ r2
                        r1 = r1 & r2
                        int r1 = r1 << r13
                        int r3 = r3 + r1
                        int r1 = r3 << 13
                        int r2 = ~r1
                        r2 = r2 & r3
                        int r3 = ~r3
                        r1 = r1 & r3
                        r1 = r1 | r2
                        int r2 = r1 >>> 17
                        r3 = r1 & r2
                        int r3 = ~r3
                        r1 = r1 | r2
                        r1 = r1 & r3
                        int r2 = r1 << 5
                        r3 = r1 & r2
                        int r3 = ~r3
                        r1 = r1 | r2
                        r1 = r1 & r3
                        r2 = r0[r12]
                        int[] r2 = (int[]) r2
                        r2[r12] = r1
                        return r0
                    L_0x00af:
                        int r19 = j
                        int r5 = r19 + 91
                        int r5 = r5 % 128
                        f11218g = r5
                        float r5 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0c83 }
                        r3 = 0
                        r6 = -1
                        int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                        int r5 = r5 + r6
                        byte r5 = (byte) r5     // Catch:{ all -> 0x0c83 }
                        int r20 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0c83 }
                        int r3 = r20 >> 24
                        int r3 = -r3
                        int r6 = r3 * -129
                        r20 = 679771244(0x28847c6c, float:1.4708903E-14)
                        r21 = r6 ^ r20
                        r6 = r6 & r20
                        int r6 = r6 << r13
                        int r21 = r21 + r6
                        r6 = 158740955(0x97631db, float:2.9634615E-33)
                        r20 = r6 ^ r15
                        r22 = r6 & r15
                        r20 = r20 | r22
                        r22 = r20 ^ r3
                        r20 = r20 & r3
                        r7 = r22 | r20
                        int r7 = ~r7     // Catch:{ all -> 0x0c83 }
                        int r7 = r7 * 130
                        int r7 = -r7
                        int r7 = -r7
                        r20 = r21 ^ r7
                        r7 = r21 & r7
                        int r7 = r7 << r13
                        int r20 = r20 + r7
                        r7 = 158740955(0x97631db, float:2.9634615E-33)
                        r21 = r7 ^ r3
                        r7 = r7 & r3
                        r7 = r21 | r7
                        int r7 = ~r7     // Catch:{ all -> 0x0c83 }
                        int r7 = r7 * -260
                        r21 = r20 & r7
                        r7 = r20 | r7
                        int r21 = r21 + r7
                        int r7 = ~r3     // Catch:{ all -> 0x0c83 }
                        r20 = -158740956(0xfffffffff689ce24, float:-1.3975111E33)
                        r22 = r7 ^ r20
                        r7 = r7 & r20
                        r7 = r22 | r7
                        int r7 = ~r7     // Catch:{ all -> 0x0c83 }
                        r20 = r6 ^ r3
                        r3 = r3 & r6
                        r3 = r20 | r3
                        r6 = r3 ^ r1
                        r3 = r3 & r1
                        r3 = r3 | r6
                        int r3 = ~r3     // Catch:{ all -> 0x0c83 }
                        r6 = r7 ^ r3
                        r3 = r3 & r7
                        r3 = r3 | r6
                        int r3 = r3 * 130
                        r6 = r21 | r3
                        int r6 = r6 << r13
                        r3 = r21 ^ r3
                        int r21 = r6 - r3
                        int r3 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0c83 }
                        int r3 = r3 >> r10
                        short r3 = (short) r3     // Catch:{ all -> 0x0c83 }
                        int r6 = android.os.Process.getThreadPriority(r12)     // Catch:{ all -> 0x0c83 }
                        int r7 = com.facetec.sdk.qt.b()     // Catch:{ all -> 0x0c83 }
                        int r10 = r6 * -209
                        int r10 = -r10
                        int r10 = -r10
                        r20 = -4180(0xffffffffffffefac, float:NaN)
                        r22 = r20 & r10
                        r10 = r20 | r10
                        int r22 = r22 + r10
                        int r10 = ~r6     // Catch:{ all -> 0x0c83 }
                        r20 = -21
                        r10 = r20 | r10
                        int r10 = ~r10     // Catch:{ all -> 0x0c83 }
                        int r10 = r10 * 210
                        r23 = r22 | r10
                        int r23 = r23 << 1
                        r10 = r22 ^ r10
                        int r23 = r23 - r10
                        int r10 = ~r6     // Catch:{ all -> 0x0c83 }
                        int r8 = ~r7     // Catch:{ all -> 0x0c83 }
                        r22 = r10 ^ r8
                        r24 = r10 & r8
                        r11 = r22 | r24
                        int r11 = ~r11     // Catch:{ all -> 0x0c83 }
                        r9 = r20 | r7
                        int r9 = ~r9     // Catch:{ all -> 0x0c83 }
                        r20 = r11 ^ r9
                        r9 = r9 & r11
                        r9 = r20 | r9
                        int r9 = r9 * 210
                        r11 = r23 & r9
                        r9 = r23 | r9
                        int r11 = r11 + r9
                        r9 = -21
                        r8 = r8 | r9
                        r9 = r8 ^ r6
                        r6 = r6 & r8
                        r6 = r6 | r9
                        int r6 = ~r6     // Catch:{ all -> 0x0c83 }
                        r8 = r10 ^ 20
                        r9 = r10 & 20
                        r8 = r8 | r9
                        r9 = r8 ^ r7
                        r7 = r7 & r8
                        r7 = r7 | r9
                        int r7 = ~r7     // Catch:{ all -> 0x0c83 }
                        r8 = r6 ^ r7
                        r6 = r6 & r7
                        r6 = r6 | r8
                        int r6 = r6 * 210
                        int r6 = -r6
                        int r6 = -r6
                        r7 = r11 ^ r6
                        r6 = r6 & r11
                        int r6 = r6 << r13
                        int r7 = r7 + r6
                        int r6 = r7 >> 6
                        int r6 = -r6
                        int r7 = r6 * 714
                        r8 = -44856(0xffffffffffff50c8, float:NaN)
                        int r7 = r7 - r8
                        int r8 = ~r6     // Catch:{ all -> 0x0c83 }
                        r9 = r8 ^ r4
                        r10 = r8 & r4
                        r9 = r9 | r10
                        int r9 = ~r9     // Catch:{ all -> 0x0c83 }
                        r10 = r8 ^ -63
                        r8 = r8 & -63
                        r8 = r8 | r10
                        int r8 = ~r8     // Catch:{ all -> 0x0c83 }
                        r8 = r8 | r9
                        r9 = 62
                        r10 = r9 | r6
                        r10 = r10 | r1
                        int r10 = ~r10     // Catch:{ all -> 0x0c83 }
                        r11 = r8 ^ r10
                        r8 = r8 & r10
                        r8 = r8 | r11
                        int r8 = r8 * -713
                        int r8 = r8 + r7
                        r7 = r9 ^ r6
                        r6 = r6 & r9
                        r6 = r6 | r7
                        r7 = r6 ^ r1
                        r6 = r6 & r1
                        r6 = r6 | r7
                        int r6 = ~r6     // Catch:{ all -> 0x0c83 }
                        int r6 = r6 * 1426
                        int r6 = r6 + r8
                        r7 = 62
                        r8 = r7 ^ r15
                        r7 = r7 & r15
                        r7 = r7 | r8
                        int r7 = ~r7     // Catch:{ all -> 0x0c83 }
                        int r7 = r7 * 713
                        int r7 = -r7
                        int r7 = -r7
                        int r7 = ~r7     // Catch:{ all -> 0x0c83 }
                        int r6 = r6 - r7
                        int r23 = r6 + -1
                        r6 = 48
                        int r7 = android.text.TextUtils.indexOf(r14, r6, r12)     // Catch:{ all -> 0x0c83 }
                        int r6 = -r7
                        int r6 = -r6
                        r7 = -1776077963(0xffffffff96233375, float:-1.3183272E-25)
                        r8 = r6 | r7
                        int r8 = r8 << r13
                        r6 = r6 ^ r7
                        int r24 = r8 - r6
                        java.lang.Object[] r6 = new java.lang.Object[r13]     // Catch:{ all -> 0x0c83 }
                        r20 = r5
                        r22 = r3
                        r25 = r6
                        i(r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0c83 }
                        r3 = r6[r12]     // Catch:{ all -> 0x0c83 }
                        java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0c83 }
                        java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x0c83 }
                        int r5 = android.graphics.Color.green(r12)     // Catch:{ all -> 0x0c83 }
                        byte r6 = (byte) r5     // Catch:{ all -> 0x0c83 }
                        r5 = 48
                        int r7 = android.text.TextUtils.indexOf(r14, r5, r12)     // Catch:{ all -> 0x0c83 }
                        int r5 = -r7
                        r7 = -158740951(0xfffffffff689ce29, float:-1.3975119E33)
                        r8 = r5 ^ r7
                        r5 = r5 & r7
                        int r5 = r5 << r13
                        int r7 = r8 + r5
                        long r8 = android.widget.ExpandableListView.getPackedPositionForChild(r12, r12)     // Catch:{ all -> 0x0c83 }
                        r20 = 0
                        int r5 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
                        int r5 = -r5
                        int r8 = com.facetec.sdk.C0505u.a()     // Catch:{ all -> 0x0c83 }
                        int r9 = r5 * -751
                        int r9 = r9 + 751
                        int r10 = ~r5     // Catch:{ all -> 0x0c83 }
                        int r11 = ~r10     // Catch:{ all -> 0x0c83 }
                        r22 = r10 ^ r8
                        r23 = r10 & r8
                        r12 = r22 | r23
                        int r12 = ~r12     // Catch:{ all -> 0x0c83 }
                        r22 = r11 ^ r12
                        r11 = r11 & r12
                        r11 = r22 | r11
                        int r11 = r11 * 1504
                        r12 = r9 ^ r11
                        r9 = r9 & r11
                        int r9 = r9 << r13
                        int r12 = r12 + r9
                        int r9 = ~r10     // Catch:{ all -> 0x0c83 }
                        r9 = r9 | r10
                        r10 = r9 ^ r8
                        r8 = r8 & r9
                        r8 = r8 | r10
                        int r8 = ~r8     // Catch:{ all -> 0x0c83 }
                        int r8 = r8 * -1504
                        r9 = r12 & r8
                        r8 = r8 | r12
                        int r9 = r9 + r8
                        int r8 = ~r5     // Catch:{ all -> 0x0c83 }
                        int r10 = ~r8     // Catch:{ all -> 0x0c83 }
                        r8 = r8 | r10
                        int r8 = ~r8     // Catch:{ all -> 0x0c83 }
                        int r5 = ~r5     // Catch:{ all -> 0x0c83 }
                        r10 = r8 ^ r5
                        r5 = r5 & r8
                        r5 = r5 | r10
                        int r5 = r5 * 752
                        int r5 = -r5
                        int r5 = -r5
                        r8 = r9 ^ r5
                        r5 = r5 & r9
                        int r5 = r5 << r13
                        int r8 = r8 + r5
                        short r8 = (short) r8     // Catch:{ all -> 0x0c83 }
                        int r5 = android.os.Process.getGidForName(r14)     // Catch:{ all -> 0x0c83 }
                        int r9 = r5 + -62
                        int r5 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0c83 }
                        byte r5 = (byte) r5     // Catch:{ all -> 0x0c83 }
                        int r10 = r5 * 51
                        r11 = -1128473140(0xffffffffbcbcddcc, float:-0.02305498)
                        int r10 = r10 - r11
                        r11 = r5 ^ r1
                        r12 = r5 & r1
                        r11 = r11 | r12
                        int r11 = r11 * -50
                        int r11 = -r11
                        int r11 = -r11
                        r12 = r10 & r11
                        r10 = r10 | r11
                        int r12 = r12 + r10
                        int r10 = ~r5     // Catch:{ all -> 0x0c83 }
                        r11 = 1776077939(0x69dccc73, float:3.3366146E25)
                        r22 = r10 ^ r11
                        r10 = r10 & r11
                        r10 = r22 | r10
                        r22 = r10 ^ r1
                        r10 = r10 & r1
                        r10 = r22 | r10
                        int r10 = ~r10     // Catch:{ all -> 0x0c83 }
                        r22 = r11 ^ r15
                        r23 = r11 & r15
                        r22 = r22 | r23
                        r23 = r22 ^ r5
                        r22 = r22 & r5
                        r13 = r23 | r22
                        int r13 = ~r13     // Catch:{ all -> 0x0c83 }
                        r22 = r10 ^ r13
                        r10 = r10 & r13
                        r10 = r22 | r10
                        int r10 = r10 * 50
                        int r10 = r10 + r12
                        r12 = 1776077939(0x69dccc73, float:3.3366146E25)
                        r13 = r12 ^ r4
                        r12 = r12 & r4
                        r12 = r12 | r13
                        int r12 = ~r12     // Catch:{ all -> 0x0c83 }
                        r13 = r11 ^ r5
                        r11 = r11 & r5
                        r11 = r11 | r13
                        int r11 = ~r11     // Catch:{ all -> 0x0c83 }
                        r13 = r12 ^ r11
                        r11 = r11 & r12
                        r11 = r11 | r13
                        r12 = r4 ^ r5
                        r5 = r5 & r4
                        r5 = r5 | r12
                        int r5 = ~r5     // Catch:{ all -> 0x0c83 }
                        r12 = r11 ^ r5
                        r5 = r5 & r11
                        r5 = r5 | r12
                        int r5 = r5 * 50
                        int r5 = -r5
                        int r5 = -r5
                        r11 = r10 ^ r5
                        r5 = r5 & r10
                        r10 = 1
                        int r5 = r5 << r10
                        int r5 = r5 + r11
                        java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x0c83 }
                        r10 = r5
                        r11 = r12
                        i(r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x0c83 }
                        r5 = 0
                        r6 = r12[r5]     // Catch:{ all -> 0x0c83 }
                        java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0c83 }
                        r7 = 0
                        java.lang.reflect.Method r3 = r3.getMethod(r6, r7)     // Catch:{ all -> 0x0c83 }
                        java.lang.Object r0 = r3.invoke(r0, r7)     // Catch:{ all -> 0x0c83 }
                        int r3 = android.graphics.ImageFormat.getBitsPerPixel(r5)
                        int r3 = -r3
                        int r3 = ~r3
                        r6 = -2
                        int r8 = -2 - r3
                        byte r3 = (byte) r8
                        int r6 = android.text.TextUtils.getOffsetBefore(r14, r5)
                        int r5 = -r6
                        r6 = -158740956(0xfffffffff689ce24, float:-1.3975111E33)
                        r7 = r5 | r6
                        r8 = 1
                        int r7 = r7 << r8
                        r5 = r5 ^ r6
                        int r27 = r7 - r5
                        long r5 = android.os.SystemClock.elapsedRealtime()
                        r8 = -1776077924(0xffffffff9623339c, float:-1.318332E-25)
                        int r7 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
                        int r5 = com.facetec.sdk.qt.b()
                        r6 = 69
                        int r22 = r7 * 69
                        r6 = r22 ^ 67
                        r22 = r22 & 67
                        r23 = 1
                        int r22 = r22 << 1
                        int r6 = r6 + r22
                        int r13 = ~r7
                        int r12 = ~r5
                        r26 = r13 ^ r12
                        r13 = r13 & r12
                        r13 = r26 | r13
                        int r13 = ~r13
                        r26 = r5 ^ -1
                        r5 = r26 | r5
                        int r5 = ~r5
                        r5 = r5 | r13
                        int r5 = r5 * -68
                        int r5 = r5 + r6
                        int r6 = ~r7
                        int r7 = ~r12
                        r12 = r6 ^ r7
                        r6 = r6 & r7
                        r6 = r6 | r12
                        int r6 = r6 * 68
                        r7 = r5 | r6
                        r12 = 1
                        int r7 = r7 << r12
                        r5 = r5 ^ r6
                        int r7 = r7 - r5
                        short r5 = (short) r7
                        r6 = 0
                        int r7 = android.graphics.ImageFormat.getBitsPerPixel(r6)
                        int r6 = com.facetec.sdk.gh.AnonymousClass5.d()
                        int r12 = r7 * 141
                        int r12 = r12 + 8618
                        int r13 = ~r7
                        r26 = r13 ^ -62
                        r13 = r13 & -62
                        r13 = r26 | r13
                        int r13 = ~r13
                        int r11 = ~r7
                        r26 = r11 ^ r6
                        r28 = r11 & r6
                        r9 = r26 | r28
                        int r9 = ~r9
                        r26 = r13 ^ r9
                        r9 = r9 & r13
                        r9 = r26 | r9
                        int r9 = r9 * -280
                        int r9 = r9 + r12
                        r12 = r11 | r6
                        int r12 = ~r12
                        r13 = 61
                        r18 = r13 ^ r6
                        r26 = r13 & r6
                        r10 = r18 | r26
                        int r10 = ~r10
                        r10 = r10 | r12
                        int r10 = r10 * 140
                        r12 = r9 ^ r10
                        r9 = r9 & r10
                        r10 = 1
                        int r9 = r9 << r10
                        int r12 = r12 + r9
                        r9 = r11 ^ 61
                        r10 = r11 & 61
                        r9 = r9 | r10
                        r10 = r9 ^ r6
                        r9 = r9 & r6
                        r9 = r9 | r10
                        int r9 = ~r9
                        int r6 = ~r6
                        r10 = r11 | r6
                        r11 = r10 ^ -62
                        r10 = r10 & -62
                        r10 = r10 | r11
                        int r10 = ~r10
                        r11 = r9 ^ r10
                        r9 = r9 & r10
                        r9 = r9 | r11
                        r10 = 61
                        r11 = r10 ^ r6
                        r6 = r6 & r10
                        r6 = r6 | r11
                        r6 = r6 | r7
                        int r6 = ~r6
                        r7 = r9 ^ r6
                        r6 = r6 & r9
                        r6 = r6 | r7
                        int r6 = r6 * 140
                        int r29 = r6 + r12
                        long r6 = android.os.SystemClock.currentThreadTimeMillis()
                        r9 = -1
                        int r11 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
                        r6 = r11 & r8
                        r7 = r11 | r8
                        int r30 = r6 + r7
                        r6 = 1
                        java.lang.Object[] r7 = new java.lang.Object[r6]
                        r26 = r3
                        r28 = r5
                        r31 = r7
                        i(r26, r27, r28, r29, r30, r31)
                        r3 = 0
                        r5 = r7[r3]
                        java.lang.String r5 = (java.lang.String) r5
                        java.lang.Class r5 = java.lang.Class.forName(r5)
                        int r6 = android.view.ViewConfiguration.getKeyRepeatDelay()
                        int r6 = r6 >> 16
                        byte r7 = (byte) r6
                        int r6 = android.graphics.Color.red(r3)
                        int r3 = r6 * 450
                        r8 = -1898497984(0xffffffff8ed73840, float:-5.305576E-30)
                        r9 = r3 ^ r8
                        r3 = r3 & r8
                        r8 = 1
                        int r3 = r3 << r8
                        int r9 = r9 + r3
                        int r3 = ~r6
                        r8 = -158740951(0xfffffffff689ce29, float:-1.3975119E33)
                        r10 = r3 ^ r8
                        r3 = r3 & r8
                        r3 = r3 | r10
                        int r8 = ~r3
                        r10 = 158740950(0x97631d6, float:2.9634606E-33)
                        r11 = r10 ^ r6
                        r10 = r10 & r6
                        r10 = r10 | r11
                        r11 = r10 ^ r1
                        r10 = r10 & r1
                        r10 = r10 | r11
                        int r10 = ~r10
                        r11 = r8 ^ r10
                        r10 = r10 & r8
                        r10 = r10 | r11
                        int r10 = r10 * 449
                        r11 = r9 ^ r10
                        r9 = r9 & r10
                        r10 = 1
                        int r9 = r9 << r10
                        int r11 = r11 + r9
                        int r3 = ~r3
                        int r3 = r3 * -1347
                        int r3 = r3 + r11
                        r9 = 158740950(0x97631d6, float:2.9634606E-33)
                        r10 = r9 ^ r4
                        r9 = r9 & r4
                        r9 = r9 | r10
                        r10 = r9 ^ r6
                        r6 = r6 & r9
                        r6 = r6 | r10
                        int r6 = ~r6
                        r9 = r8 ^ r6
                        r6 = r6 & r8
                        r6 = r6 | r9
                        int r6 = r6 * 449
                        int r6 = -r6
                        int r6 = -r6
                        int r6 = ~r6
                        int r3 = r3 - r6
                        r6 = 1
                        int r8 = r3 + -1
                        int r3 = android.os.Process.myPid()
                        int r3 = r3 >> 22
                        short r9 = (short) r3
                        int r3 = android.view.ViewConfiguration.getScrollBarSize()
                        r6 = 8
                        int r3 = r3 >> r6
                        int r3 = -r3
                        r10 = r3 & -63
                        r3 = r3 | -63
                        int r10 = r10 + r3
                        r3 = 0
                        int r11 = android.graphics.Color.rgb(r3, r3, r3)
                        r3 = -1759300673(0xffffffff972333bf, float:-5.2733453E-25)
                        r12 = r11 ^ r3
                        r3 = r3 & r11
                        r11 = 1
                        int r3 = r3 << r11
                        int r3 = r3 + r12
                        java.lang.Object[] r13 = new java.lang.Object[r11]
                        r11 = r3
                        r12 = r13
                        i(r7, r8, r9, r10, r11, r12)
                        r3 = 0
                        r7 = r13[r3]
                        java.lang.String r7 = (java.lang.String) r7
                        java.lang.reflect.Field r3 = r5.getField(r7)
                        int r0 = r3.getInt(r0)
                        r3 = 2
                        r0 = r0 & r3
                        if (r0 == 0) goto L_0x04e9
                        int r0 = f11218g
                        r3 = r0 & 49
                        r5 = r0 | 49
                        int r3 = r3 + r5
                        int r3 = r3 % 128
                        j = r3
                        r3 = 1
                        r5 = r1 & 1
                        int r5 = ~r5
                        r7 = r1 | 1
                        r5 = r5 & r7
                        r7 = 4
                        java.lang.Object[] r8 = new java.lang.Object[r7]
                        int[] r7 = new int[r3]
                        r9 = 0
                        r8[r9] = r7
                        int[] r10 = new int[r3]
                        r11 = 2
                        r8[r11] = r10
                        int[] r11 = new int[r3]
                        r12 = 3
                        r8[r12] = r11
                        int[] r11 = (int[]) r11
                        r11[r9] = r1
                        int[] r10 = (int[]) r10
                        r10[r9] = r5
                        r5 = 0
                        r8[r3] = r5
                        r3 = 563570038(0x21976576, float:1.0259014E-18)
                        r5 = r1 | r3
                        int r5 = ~r5
                        r9 = -798981504(0xffffffffd0608280, float:-1.50665953E10)
                        r5 = r5 | r9
                        int r5 = r5 * 305
                        r9 = 1728290044(0x67039cfc, float:6.2152586E23)
                        int r5 = r5 + r9
                        r3 = r3 | r4
                        int r3 = ~r3
                        r9 = -789518688(0xffffffffd0f0e6a0, float:-3.23331686E10)
                        r3 = r3 | r9
                        int r3 = r3 * 305
                        int r3 = r3 + r5
                        int r5 = r3 * 53
                        int r5 = -r5
                        int r5 = -r5
                        r9 = -816(0xfffffffffffffcd0, float:NaN)
                        r10 = r9 & r5
                        r5 = r5 | r9
                        int r10 = r10 + r5
                        r5 = r4 ^ 16
                        r9 = r4 & 16
                        r5 = r5 | r9
                        r9 = r5 ^ r3
                        r5 = r5 & r3
                        r5 = r5 | r9
                        int r5 = ~r5
                        int r5 = r5 * 52
                        int r5 = -r5
                        int r5 = -r5
                        int r5 = ~r5
                        int r10 = r10 - r5
                        r5 = 1
                        int r10 = r10 - r5
                        int r5 = ~r3
                        r9 = r5 ^ r4
                        r5 = r5 & r4
                        r5 = r5 | r9
                        int r5 = ~r5
                        int r9 = ~r3
                        r11 = r9 ^ 16
                        r9 = r9 & 16
                        r9 = r9 | r11
                        int r9 = ~r9
                        r5 = r5 | r9
                        r9 = r15 ^ 16
                        r11 = r15 & 16
                        r9 = r9 | r11
                        int r9 = ~r9
                        r5 = r5 | r9
                        int r5 = r5 * -52
                        int r5 = -r5
                        int r5 = -r5
                        int r5 = ~r5
                        int r10 = r10 - r5
                        r5 = 1
                        int r10 = r10 - r5
                        r5 = -17
                        r9 = r5 ^ r4
                        r11 = r5 & r4
                        r9 = r9 | r11
                        int r9 = ~r9
                        r11 = r5 ^ r3
                        r3 = r3 & r5
                        r3 = r3 | r11
                        int r3 = ~r3
                        r5 = r9 ^ r3
                        r3 = r3 & r9
                        r3 = r3 | r5
                        int r3 = r3 * 52
                        r5 = r10 | r3
                        r9 = 1
                        int r5 = r5 << r9
                        r3 = r3 ^ r10
                        int r5 = r5 - r3
                        r3 = r2 & r5
                        r5 = r5 | r2
                        int r3 = r3 + r5
                        int r5 = r3 << 13
                        int r9 = ~r5
                        r9 = r9 & r3
                        int r3 = ~r3
                        r3 = r3 & r5
                        r3 = r3 | r9
                        int r5 = r3 >>> 17
                        r9 = r3 & r5
                        int r9 = ~r9
                        r3 = r3 | r5
                        r3 = r3 & r9
                        int r5 = r3 << 5
                        r9 = r3 & r5
                        int r9 = ~r9
                        r3 = r3 | r5
                        r3 = r3 & r9
                        int[] r7 = (int[]) r7
                        r5 = 0
                        r7[r5] = r3
                        r3 = r0 | 85
                        r5 = 1
                        int r3 = r3 << r5
                        r0 = r0 ^ 85
                        int r3 = r3 - r0
                        int r3 = r3 % 128
                        j = r3
                        r3 = 0
                    L_0x04e6:
                        r5 = 2
                        goto L_0x05b6
                    L_0x04e9:
                        r3 = 4
                        r5 = 1
                        java.lang.Object[] r8 = new java.lang.Object[r3]
                        int[] r0 = new int[r5]
                        r3 = 0
                        r8[r3] = r0
                        int[] r0 = new int[r5]
                        r7 = 2
                        r8[r7] = r0
                        int[] r7 = new int[r5]
                        r9 = 3
                        r8[r9] = r7
                        int[] r7 = (int[]) r7
                        r7[r3] = r1
                        int[] r0 = (int[]) r0
                        r0[r3] = r1
                        r3 = 0
                        r8[r5] = r3
                        java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
                        long r9 = r0.totalMemory()
                        int r0 = (int) r9
                        r3 = 1030316459(0x3d6961ab, float:0.05697791)
                        r5 = r0 | r3
                        int r5 = ~r5
                        r7 = -1065188780(0xffffffffc0828254, float:-4.078409)
                        r5 = r5 | r7
                        int r5 = r5 * 305
                        r7 = 1728290044(0x67039cfc, float:6.2152586E23)
                        int r5 = r5 + r7
                        int r0 = ~r0
                        r0 = r0 | r3
                        int r0 = ~r0
                        r3 = -322772267(0xffffffffecc2e2d5, float:-1.8848223E27)
                        r0 = r0 | r3
                        int r0 = r0 * 305
                        int r0 = r0 + r5
                        int r3 = r0 * -279
                        r5 = r0 | r1
                        int r5 = r5 * 140
                        r7 = r3 & r5
                        r3 = r3 | r5
                        int r7 = r7 + r3
                        r3 = r4 ^ r0
                        r5 = r4 & r0
                        r3 = r3 | r5
                        int r3 = ~r3
                        int r3 = r3 * -280
                        r5 = r7 | r3
                        r9 = 1
                        int r5 = r5 << r9
                        r3 = r3 ^ r7
                        int r5 = r5 - r3
                        int r3 = ~r0
                        int r3 = ~r3
                        int r7 = ~r4
                        r9 = r3 ^ r7
                        r3 = r3 & r7
                        r3 = r3 | r9
                        r7 = -1
                        r9 = r7 ^ r0
                        r0 = r0 | r9
                        r7 = r0 ^ r1
                        r0 = r0 & r1
                        r0 = r0 | r7
                        int r0 = ~r0
                        r7 = r3 ^ r0
                        r0 = r0 & r3
                        r0 = r0 | r7
                        int r0 = r0 * 140
                        int r0 = r0 + r5
                        int r3 = r0 * 628
                        int r5 = r2 * 628
                        int r5 = -r5
                        int r5 = -r5
                        r7 = r3 | r5
                        r9 = 1
                        int r7 = r7 << r9
                        r3 = r3 ^ r5
                        int r7 = r7 - r3
                        r3 = r2 ^ r1
                        r5 = r2 & r1
                        r3 = r3 | r5
                        int r5 = ~r0
                        r9 = r3 ^ r5
                        r3 = r3 & r5
                        r3 = r3 | r9
                        int r3 = r3 * -627
                        int r3 = -r3
                        int r3 = -r3
                        int r3 = ~r3
                        int r7 = r7 - r3
                        r3 = 1
                        int r7 = r7 - r3
                        int r3 = ~r2
                        r3 = r3 | r1
                        int r3 = ~r3
                        r3 = r3 | r0
                        int r3 = r3 * -627
                        int r3 = r3 + r7
                        r5 = r15 ^ r2
                        r7 = r15 & r2
                        r5 = r5 | r7
                        int r5 = ~r5
                        r7 = r0 ^ r1
                        r0 = r0 & r1
                        r0 = r0 | r7
                        int r0 = ~r0
                        r7 = r5 ^ r0
                        r0 = r0 & r5
                        r0 = r0 | r7
                        int r0 = r0 * 627
                        int r0 = r0 + r3
                        int r3 = r0 << 13
                        int r5 = ~r3
                        r5 = r5 & r0
                        int r0 = ~r0
                        r0 = r0 & r3
                        r0 = r0 | r5
                        int r3 = r0 >>> 17
                        r5 = r0 & r3
                        int r5 = ~r5
                        r0 = r0 | r3
                        r0 = r0 & r5
                        int r3 = r0 << 5
                        int r5 = ~r3
                        r5 = r5 & r0
                        int r0 = ~r0
                        r0 = r0 & r3
                        r0 = r0 | r5
                        r3 = 0
                        r5 = r8[r3]
                        int[] r5 = (int[]) r5
                        r5[r3] = r0
                        int r0 = j
                        int r0 = r0 + 113
                        int r0 = r0 % 128
                        f11218g = r0
                        goto L_0x04e6
                    L_0x05b6:
                        r0 = r8[r5]
                        int[] r0 = (int[]) r0
                        r0 = r0[r3]
                        if (r0 == r1) goto L_0x05d8
                        int r0 = j
                        r1 = -17
                        int r0 = r0 - r1
                        int r1 = r0 % 128
                        f11218g = r1
                        int r0 = r0 % r5
                        if (r0 != 0) goto L_0x05cd
                        r7 = 69
                        goto L_0x05cf
                    L_0x05cd:
                        r7 = 47
                    L_0x05cf:
                        r0 = 47
                        if (r7 == r0) goto L_0x05d7
                        r0 = 27
                        r1 = 0
                        int r0 = r0 / r1
                    L_0x05d7:
                        return r8
                    L_0x05d8:
                        r0 = 1918958650(0x7260fc3a, float:4.4562922E30)
                        java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x061e }
                        if (r0 != 0) goto L_0x0621
                        int r0 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x061e }
                        int r0 = r0 >> 16
                        int r7 = r0 + 24
                        long r8 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x061e }
                        int r0 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
                        r3 = 1
                        int r13 = 1 - r0
                        char r8 = (char) r13     // Catch:{ all -> 0x061e }
                        long r9 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x061e }
                        r11 = -1
                        int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                        int r9 = r0 + 1417
                        int r0 = $$b     // Catch:{ all -> 0x061e }
                        r0 = r0 & 7
                        byte r0 = (byte) r0     // Catch:{ all -> 0x061e }
                        int r3 = -r0
                        byte r3 = (byte) r3     // Catch:{ all -> 0x061e }
                        r5 = 1
                        int r13 = r3 + 1
                        byte r10 = (byte) r13     // Catch:{ all -> 0x061e }
                        java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x061e }
                        k(r0, r3, r10, r11)     // Catch:{ all -> 0x061e }
                        r3 = 0
                        r0 = r11[r3]     // Catch:{ all -> 0x061e }
                        r12 = r0
                        java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x061e }
                        java.lang.Class[] r13 = new java.lang.Class[r3]     // Catch:{ all -> 0x061e }
                        r10 = -1560561644(0xffffffffa2fbb814, float:-6.8228587E-18)
                        r11 = 0
                        java.lang.Object r0 = com.facetec.sdk.jf.c(r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x061e }
                        goto L_0x0621
                    L_0x061e:
                        r0 = move-exception
                        goto L_0x0c7b
                    L_0x0621:
                        java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x061e }
                        r3 = 0
                        java.lang.Object r0 = r0.invoke(r3, r3)     // Catch:{ all -> 0x061e }
                        java.util.Set r0 = (java.util.Set) r0     // Catch:{ all -> 0x061e }
                        r3 = 1580732257(0x5e380f61, float:3.31573152E18)
                        java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
                        if (r3 != 0) goto L_0x0664
                        int r3 = android.view.ViewConfiguration.getTapTimeout()
                        int r3 = r3 >> 16
                        int r7 = 24 - r3
                        r3 = 0
                        int r5 = android.view.View.MeasureSpec.getMode(r3)
                        char r8 = (char) r5
                        int r5 = android.view.MotionEvent.axisFromString(r14)
                        int r9 = 1417 - r5
                        r5 = 3
                        byte r10 = (byte) r5
                        r5 = 4
                        int r11 = r10 + -4
                        byte r5 = (byte) r11
                        r11 = 1
                        int r13 = r5 + 1
                        byte r12 = (byte) r13
                        java.lang.Object[] r13 = new java.lang.Object[r11]
                        k(r10, r5, r12, r13)
                        r5 = r13[r3]
                        r12 = r5
                        java.lang.String r12 = (java.lang.String) r12
                        r13 = 0
                        r10 = -1901900977(0xffffffff8ea34b4f, float:-4.0255122E-30)
                        r11 = 0
                        java.lang.Object r3 = com.facetec.sdk.jf.c(r7, r8, r9, r10, r11, r12, r13)
                    L_0x0664:
                        java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
                        r5 = 0
                        java.lang.Object r3 = r3.get(r5)
                        boolean r3 = r0.contains(r3)
                        if (r3 != 0) goto L_0x06bb
                        r3 = 1577961694(0x5e0dc8de, float:2.55416496E18)
                        java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
                        if (r3 != 0) goto L_0x06ae
                        r5 = 0
                        int r3 = android.text.TextUtils.getCapsMode(r14, r5, r5)
                        int r7 = 24 - r3
                        r3 = 16777216(0x1000000, float:2.3509887E-38)
                        int r8 = android.graphics.Color.rgb(r5, r5, r5)
                        int r8 = r8 + r3
                        char r8 = (char) r8
                        float r3 = android.view.ViewConfiguration.getScrollFriction()
                        r10 = -1902736144(0xffffffff8e968cf0, float:-3.7113573E-30)
                        r9 = 0
                        int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
                        int r9 = r3 + 1417
                        byte r3 = (byte) r5
                        r12 = 1
                        int r13 = r3 + -1
                        byte r13 = (byte) r13
                        int r6 = r13 + 1
                        byte r6 = (byte) r6
                        java.lang.Object[] r11 = new java.lang.Object[r12]
                        k(r3, r13, r6, r11)
                        r3 = r11[r5]
                        r12 = r3
                        java.lang.String r12 = (java.lang.String) r12
                        r13 = 0
                        r3 = 0
                        r11 = r3
                        java.lang.Object r3 = com.facetec.sdk.jf.c(r7, r8, r9, r10, r11, r12, r13)
                    L_0x06ae:
                        java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
                        r5 = 0
                        java.lang.Object r3 = r3.get(r5)
                        boolean r0 = r0.contains(r3)
                        if (r0 == 0) goto L_0x077d
                    L_0x06bb:
                        int r0 = android.os.Build.VERSION.SDK_INT
                        r3 = 30
                        if (r0 != r3) goto L_0x077d
                        r3 = 4
                        java.lang.Object[] r0 = new java.lang.Object[r3]
                        r3 = 1
                        int[] r5 = new int[r3]
                        r6 = 0
                        r0[r6] = r5
                        int[] r5 = new int[r3]
                        r7 = 2
                        r0[r7] = r5
                        int[] r7 = new int[r3]
                        r8 = 3
                        r0[r8] = r7
                        int[] r7 = (int[]) r7
                        r7[r6] = r1
                        int[] r5 = (int[]) r5
                        r5[r6] = r1
                        r5 = 0
                        r0[r3] = r5
                        r3 = 264486122(0xfc3bcea, float:1.9301252E-29)
                        r5 = r1 | r3
                        int r5 = r5 * -50
                        r6 = -1198029661(0xffffffffb89784a3, float:-7.2249466E-5)
                        int r5 = r5 + r6
                        r6 = -12746987(0xffffffffff3d7f15, float:-2.5188394E38)
                        r1 = r1 | r6
                        int r1 = ~r1
                        r6 = -1088602604(0xffffffffbf1d3e14, float:-0.6142285)
                        r6 = r6 | r4
                        r7 = -1075855618(0xffffffffbfdfbefe, float:-1.7480161)
                        r7 = r7 | r4
                        int r7 = ~r7
                        r1 = r1 | r7
                        int r1 = r1 * 50
                        int r1 = r1 + r5
                        int r5 = ~r6
                        r6 = 1075855617(0x40204101, float:2.5039675)
                        r5 = r5 | r6
                        r3 = r3 | r4
                        int r3 = ~r3
                        r3 = r3 | r5
                        int r3 = r3 * 50
                        int r3 = r3 + r1
                        int r1 = com.facetec.sdk.FaceTecGuidanceCustomization.c()
                        int r4 = r3 * -613
                        r5 = -1
                        r6 = r5 ^ r3
                        r5 = r6 | r3
                        int r5 = ~r5
                        r6 = r1 ^ r5
                        r5 = r5 & r1
                        r5 = r5 | r6
                        int r6 = ~r3
                        int r6 = ~r6
                        r7 = r5 ^ r6
                        r5 = r5 & r6
                        r5 = r5 | r7
                        int r5 = r5 * 614
                        int r5 = r5 + r4
                        int r4 = ~r1
                        r6 = -1
                        r7 = r6 ^ r4
                        r7 = r7 | r4
                        int r7 = ~r7
                        r8 = r6 ^ r3
                        r6 = r8 | r3
                        int r6 = ~r6
                        r8 = r7 ^ r6
                        r6 = r6 & r7
                        r6 = r6 | r8
                        int r1 = ~r1
                        r7 = r1 ^ r3
                        r8 = r1 & r3
                        r7 = r7 | r8
                        int r7 = ~r7
                        r6 = r6 | r7
                        int r6 = r6 * -1228
                        int r6 = r6 + r5
                        int r5 = ~r3
                        r7 = -1
                        r7 = r7 ^ r5
                        r5 = r5 | r7
                        r7 = r5 ^ r1
                        r1 = r1 & r5
                        r1 = r1 | r7
                        int r1 = ~r1
                        r3 = r3 | r4
                        int r3 = ~r3
                        r4 = r1 ^ r3
                        r1 = r1 & r3
                        r1 = r1 | r4
                        int r1 = r1 * 614
                        int r1 = r1 + r6
                        r3 = r2 | r1
                        r4 = 1
                        int r3 = r3 << r4
                        r1 = r1 ^ r2
                        int r3 = r3 - r1
                        int r1 = r3 << 13
                        int r2 = ~r1
                        r2 = r2 & r3
                        int r3 = ~r3
                        r1 = r1 & r3
                        r1 = r1 | r2
                        int r2 = r1 >>> 17
                        int r3 = ~r2
                        r3 = r3 & r1
                        int r1 = ~r1
                        r1 = r1 & r2
                        r1 = r1 | r3
                        int r2 = r1 << 5
                        int r3 = ~r2
                        r3 = r3 & r1
                        int r1 = ~r1
                        r1 = r1 & r2
                        r1 = r1 | r3
                        r2 = 0
                        r3 = r0[r2]
                        int[] r3 = (int[]) r3
                        r3[r2] = r1
                        int r1 = f11218g
                        int r1 = r1 + 105
                        int r2 = r1 % 128
                        j = r2
                        r2 = 2
                        int r1 = r1 % r2
                        if (r1 != 0) goto L_0x077b
                        return r0
                    L_0x077b:
                        r1 = 0
                        throw r1
                    L_0x077d:
                        r0 = r34 & 32
                        if (r0 != 0) goto L_0x0bc6
                        com.facetec.sdk.ea.AnonymousClass2.b()
                        com.facetec.sdk.qt.b()
                        int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x0956 }
                        r3 = 33
                        if (r0 <= r3) goto L_0x0959
                        int r0 = f11218g
                        r3 = r0 | 29
                        r5 = 1
                        int r3 = r3 << r5
                        r0 = r0 ^ 29
                        int r3 = r3 - r0
                        int r3 = r3 % 128
                        j = r3
                        r3 = 0
                        int r0 = android.text.TextUtils.indexOf(r14, r14, r3)     // Catch:{ Exception -> 0x0956 }
                        byte r5 = (byte) r0     // Catch:{ Exception -> 0x0956 }
                        int r0 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ Exception -> 0x0956 }
                        int r0 = r0 >> 16
                        int r0 = -r0
                        int r3 = r0 * 881
                        r6 = 1883094482(0x703dbdd2, float:2.3488858E29)
                        r7 = r3 ^ r6
                        r3 = r3 & r6
                        r6 = 1
                        int r3 = r3 << r6
                        int r7 = r7 + r3
                        int r3 = ~r0     // Catch:{ Exception -> 0x0956 }
                        r6 = 158741005(0x976320d, float:2.9634707E-33)
                        r8 = r3 ^ r6
                        r6 = r6 & r3
                        r6 = r6 | r8
                        int r6 = ~r6     // Catch:{ Exception -> 0x0956 }
                        r8 = r3 ^ r1
                        r9 = r3 & r1
                        r8 = r8 | r9
                        int r8 = ~r8     // Catch:{ Exception -> 0x0956 }
                        r9 = r6 ^ r8
                        r6 = r6 & r8
                        r6 = r6 | r9
                        r8 = 158741005(0x976320d, float:2.9634707E-33)
                        r9 = r8 ^ r1
                        r8 = r8 & r1
                        r8 = r8 | r9
                        int r8 = ~r8     // Catch:{ Exception -> 0x0956 }
                        r9 = r6 ^ r8
                        r6 = r6 & r8
                        r6 = r6 | r9
                        int r6 = r6 * -880
                        int r6 = -r6
                        int r6 = -r6
                        r8 = r7 | r6
                        r9 = 1
                        int r8 = r8 << r9
                        r6 = r6 ^ r7
                        int r8 = r8 - r6
                        r6 = r3 ^ r4
                        r3 = r3 & r4
                        r3 = r3 | r6
                        int r3 = ~r3     // Catch:{ Exception -> 0x0956 }
                        r6 = -158741006(0xfffffffff689cdf2, float:-1.3975034E33)
                        r7 = r3 ^ r6
                        r3 = r3 & r6
                        r3 = r3 | r7
                        r6 = r0 | r1
                        int r6 = ~r6     // Catch:{ Exception -> 0x0956 }
                        r7 = r3 ^ r6
                        r3 = r3 & r6
                        r3 = r3 | r7
                        int r3 = r3 * -880
                        int r3 = r3 + r8
                        r6 = r0 ^ r1
                        r0 = r0 & r1
                        r0 = r0 | r6
                        int r0 = ~r0     // Catch:{ Exception -> 0x0956 }
                        int r0 = r0 * 880
                        int r6 = r0 + r3
                        int r0 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ Exception -> 0x0956 }
                        int r0 = r0 >> 16
                        short r7 = (short) r0     // Catch:{ Exception -> 0x0956 }
                        r3 = 0
                        int r0 = android.graphics.ImageFormat.getBitsPerPixel(r3)     // Catch:{ Exception -> 0x0956 }
                        int r0 = -r0
                        int r3 = r0 * -711
                        r8 = 45632(0xb240, float:6.3944E-41)
                        int r3 = r3 - r8
                        r8 = 63
                        r9 = r8 ^ r0
                        r8 = r8 & r0
                        r8 = r8 | r9
                        int r8 = ~r8     // Catch:{ Exception -> 0x0956 }
                        r9 = r4 ^ r0
                        r10 = r4 & r0
                        r9 = r9 | r10
                        int r9 = ~r9     // Catch:{ Exception -> 0x0956 }
                        r8 = r8 | r9
                        int r8 = r8 * -712
                        r9 = r3 ^ r8
                        r3 = r3 & r8
                        r8 = 1
                        int r3 = r3 << r8
                        int r9 = r9 + r3
                        r3 = 63
                        r8 = r3 ^ r4
                        r10 = r3 & r4
                        r8 = r8 | r10
                        r10 = r8 ^ r0
                        r8 = r8 & r0
                        r8 = r8 | r10
                        int r8 = ~r8     // Catch:{ Exception -> 0x0956 }
                        r10 = r0 ^ -64
                        r11 = r0 & -64
                        r10 = r10 | r11
                        r10 = r10 | r1
                        int r10 = ~r10     // Catch:{ Exception -> 0x0956 }
                        r11 = r8 ^ r10
                        r8 = r8 & r10
                        r8 = r8 | r11
                        int r8 = r8 * -712
                        int r8 = -r8
                        int r8 = -r8
                        int r8 = ~r8     // Catch:{ Exception -> 0x0956 }
                        int r9 = r9 - r8
                        r8 = 1
                        int r9 = r9 - r8
                        r0 = r0 | r4
                        int r0 = ~r0     // Catch:{ Exception -> 0x0956 }
                        r0 = r0 | r3
                        int r0 = r0 * 712
                        r3 = r9 | r0
                        int r3 = r3 << r8
                        r0 = r0 ^ r9
                        int r0 = r3 - r0
                        int r3 = android.widget.ExpandableListView.getPackedPositionChild(r20)     // Catch:{ Exception -> 0x0956 }
                        int r3 = -r3
                        int r3 = -r3
                        r9 = -1776077883(0xffffffff962333c5, float:-1.3183371E-25)
                        r10 = r3 | r9
                        int r10 = r10 << r8
                        r3 = r3 ^ r9
                        int r9 = r10 - r3
                        java.lang.Object[] r3 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x0956 }
                        r8 = r0
                        r10 = r3
                        i(r5, r6, r7, r8, r9, r10)     // Catch:{ Exception -> 0x0956 }
                        r5 = 0
                        r0 = r3[r5]     // Catch:{ Exception -> 0x0956 }
                        java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0956 }
                        r3 = 1
                        java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ all -> 0x08af }
                        r6[r5] = r0     // Catch:{ all -> 0x08af }
                        r0 = 1072162292(0x3fe7e5f4, float:1.8117051)
                        java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x08af }
                        if (r0 != 0) goto L_0x08b2
                        int r0 = android.view.Gravity.getAbsoluteGravity(r5, r5)     // Catch:{ all -> 0x08af }
                        int r7 = 23 - r0
                        int r0 = android.view.View.resolveSizeAndState(r5, r5, r5)     // Catch:{ all -> 0x08af }
                        int r0 = r0 + 24219
                        char r8 = (char) r0     // Catch:{ all -> 0x08af }
                        int r0 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x08af }
                        byte r0 = (byte) r0     // Catch:{ all -> 0x08af }
                        int r9 = r0 + 2020
                        byte[] r0 = $$a     // Catch:{ all -> 0x08af }
                        int r0 = r0.length     // Catch:{ all -> 0x08af }
                        byte r0 = (byte) r0     // Catch:{ all -> 0x08af }
                        int r3 = r0 + -5
                        byte r3 = (byte) r3     // Catch:{ all -> 0x08af }
                        r5 = 1
                        int r13 = r3 + 1
                        byte r10 = (byte) r13     // Catch:{ all -> 0x08af }
                        java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x08af }
                        k(r0, r3, r10, r11)     // Catch:{ all -> 0x08af }
                        r3 = 0
                        r0 = r11[r3]     // Catch:{ all -> 0x08af }
                        r12 = r0
                        java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x08af }
                        java.lang.Class[] r13 = new java.lang.Class[r5]     // Catch:{ all -> 0x08af }
                        java.lang.Class<java.lang.String> r0 = java.lang.String.class
                        r13[r3] = r0     // Catch:{ all -> 0x08af }
                        r10 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                        r11 = 0
                        java.lang.Object r0 = com.facetec.sdk.jf.c(r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x08af }
                        goto L_0x08b2
                    L_0x08af:
                        r0 = move-exception
                        goto L_0x094f
                    L_0x08b2:
                        java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x08af }
                        r3 = 0
                        java.lang.Object r0 = r0.invoke(r3, r6)     // Catch:{ all -> 0x08af }
                        java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x08af }
                        long r5 = r0.longValue()     // Catch:{ all -> 0x08af }
                        r0 = 396849403(0x17a770fb, float:1.0820642E-24)
                        long r7 = (long) r0
                        r3 = 765(0x2fd, float:1.072E-42)
                        long r9 = (long) r3
                        long r9 = r9 * r7
                        r0 = -1527(0xfffffffffffffa09, float:NaN)
                        long r11 = (long) r0
                        long r11 = r11 * r5
                        long r11 = r11 + r9
                        r0 = 764(0x2fc, float:1.07E-42)
                        long r9 = (long) r0
                        long r13 = (long) r1
                        r0 = -1
                        long r2 = (long) r0
                        long r13 = r13 ^ r2
                        long r16 = r13 | r7
                        long r16 = r16 ^ r2
                        long r20 = r5 | r16
                        long r20 = r20 * r9
                        long r20 = r20 + r11
                        r0 = -1528(0xfffffffffffffa08, float:NaN)
                        long r11 = (long) r0
                        long r22 = r7 ^ r2
                        long r22 = r22 | r5
                        long r22 = r22 ^ r2
                        long r13 = r13 | r5
                        long r13 = r13 ^ r2
                        long r13 = r22 | r13
                        long r11 = r11 * r13
                        long r11 = r11 + r20
                        long r5 = r5 ^ r2
                        long r5 = r5 | r7
                        long r2 = r2 ^ r5
                        long r2 = r22 | r2
                        long r2 = r2 | r16
                        long r9 = r9 * r2
                        long r9 = r9 + r11
                        r0 = -1140902043(0xffffffffbbff3765, float:-0.007788586)
                        long r2 = (long) r0
                        long r9 = r9 + r2
                        r0 = 32
                        long r2 = r9 >> r0
                        int r0 = (int) r2
                        r2 = 262375635(0xfa388d3, float:1.6125744E-29)
                        r2 = r2 | r4
                        int r2 = ~r2
                        r3 = 1615615532(0x604c562c, float:5.8896018E19)
                        r2 = r2 | r3
                        r3 = -178389122(0xfffffffff55dff7e, float:-2.8141592E32)
                        r3 = r3 | r1
                        int r3 = ~r3
                        r2 = r2 | r3
                        int r2 = r2 * -252
                        r5 = 550447354(0x20cf28fa, float:3.509428E-19)
                        int r2 = r2 + r5
                        r5 = 1877991167(0x6fefdeff, float:1.4847301E29)
                        r5 = r5 | r4
                        int r5 = ~r5
                        r3 = r3 | r5
                        int r3 = r3 * 252
                        int r3 = r3 + r2
                        r0 = r0 & r3
                        int r2 = (int) r9
                        r3 = -589247002(0xffffffffdce0cde6, float:-5.0621426E17)
                        r5 = r3 | r1
                        int r5 = ~r5
                        r6 = 847979408(0x328b2390, float:1.6197902E-8)
                        r5 = r5 | r6
                        int r5 = r5 * -465
                        r7 = 275072810(0x1065472a, float:4.521711E-29)
                        int r5 = r5 + r7
                        r6 = r6 | r1
                        int r6 = ~r6
                        r3 = r3 | r6
                        int r3 = r3 * 930
                        int r3 = r3 + r5
                        r5 = -18092042(0xfffffffffeebeff6, float:-1.5680726E38)
                        r5 = r5 | r1
                        int r5 = r5 * 465
                        int r5 = r5 + r3
                        r2 = r2 & r5
                        r3 = r0 ^ r2
                        r0 = r0 & r2
                        r0 = r0 | r3
                        r2 = 1
                        if (r0 != r2) goto L_0x094c
                        r0 = 1
                        goto L_0x0ad3
                    L_0x094c:
                        r0 = 0
                        goto L_0x0ad3
                    L_0x094f:
                        java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0956 }
                        if (r2 == 0) goto L_0x0958
                        throw r2     // Catch:{ Exception -> 0x0956 }
                    L_0x0956:
                        goto L_0x094c
                    L_0x0958:
                        throw r0     // Catch:{ Exception -> 0x0956 }
                    L_0x0959:
                        r2 = 0
                        int r0 = android.view.KeyEvent.getDeadChar(r2, r2)     // Catch:{ Exception -> 0x0956 }
                        byte r5 = (byte) r0     // Catch:{ Exception -> 0x0956 }
                        r0 = 48
                        int r0 = android.text.TextUtils.indexOf(r14, r0, r2)     // Catch:{ Exception -> 0x0956 }
                        int r0 = -r0
                        int r0 = -r0
                        r3 = -158740938(0xfffffffff689ce36, float:-1.3975139E33)
                        r6 = r0 | r3
                        r7 = 1
                        int r6 = r6 << r7
                        r0 = r0 ^ r3
                        int r6 = r6 - r0
                        long r8 = android.widget.ExpandableListView.getPackedPositionForChild(r2, r2)     // Catch:{ Exception -> 0x0956 }
                        int r0 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
                        int r0 = -r0
                        int r0 = -r0
                        r3 = r0 & 1
                        r0 = r0 | r7
                        int r3 = r3 + r0
                        short r0 = (short) r3     // Catch:{ Exception -> 0x0956 }
                        int r3 = android.text.TextUtils.indexOf(r14, r14, r2, r2)     // Catch:{ Exception -> 0x0956 }
                        r2 = r3 | -63
                        int r2 = r2 << r7
                        r3 = r3 ^ -63
                        int r8 = r2 - r3
                        long r2 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x0956 }
                        r7 = -1776077857(0xffffffff962333df, float:-1.3183403E-25)
                        r9 = -1261867869(0xffffffffb4c96ca3, float:-3.751821E-7)
                        r10 = 1776077856(0x69dccc20, float:3.3365954E25)
                        r11 = 1776077856(0x69dccc20, float:3.3365954E25)
                        int r12 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
                        r2 = 69
                        int r2 = r12 * 69
                        r3 = r2 & r9
                        r2 = r2 | r9
                        int r3 = r3 + r2
                        int r2 = ~r12     // Catch:{ Exception -> 0x0956 }
                        r9 = r2 ^ r10
                        r10 = r10 & r2
                        r9 = r9 | r10
                        r10 = r9 ^ r15
                        r9 = r9 & r15
                        r9 = r9 | r10
                        int r9 = ~r9     // Catch:{ Exception -> 0x0956 }
                        r10 = r12 ^ r7
                        r13 = r12 & r7
                        r10 = r10 | r13
                        int r10 = ~r10     // Catch:{ Exception -> 0x0956 }
                        r9 = r9 | r10
                        r10 = r1 ^ r7
                        r13 = r1 & r7
                        r10 = r10 | r13
                        int r10 = ~r10     // Catch:{ Exception -> 0x0956 }
                        r9 = r9 | r10
                        int r9 = r9 * -68
                        int r9 = r9 + r3
                        int r3 = ~r12     // Catch:{ Exception -> 0x0956 }
                        r10 = r3 ^ r4
                        r3 = r3 & r4
                        r3 = r3 | r10
                        r10 = r3 ^ r7
                        r3 = r3 & r7
                        r3 = r3 | r10
                        int r3 = ~r3     // Catch:{ Exception -> 0x0956 }
                        int r3 = r3 * -68
                        int r3 = -r3
                        int r3 = -r3
                        r7 = r9 | r3
                        r10 = 1
                        int r7 = r7 << r10
                        r3 = r3 ^ r9
                        int r7 = r7 - r3
                        r3 = r11 ^ r4
                        r9 = r11 & r4
                        r3 = r3 | r9
                        int r3 = ~r3     // Catch:{ Exception -> 0x0956 }
                        r9 = r2 ^ r3
                        r2 = r2 & r3
                        r2 = r2 | r9
                        int r2 = r2 * 68
                        int r9 = r2 + r7
                        r2 = 1
                        java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ Exception -> 0x0956 }
                        r7 = r0
                        r10 = r3
                        i(r5, r6, r7, r8, r9, r10)     // Catch:{ Exception -> 0x0956 }
                        r2 = 0
                        r0 = r3[r2]     // Catch:{ Exception -> 0x0956 }
                        java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0956 }
                        r3 = 1
                        java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x0a34 }
                        r5[r2] = r0     // Catch:{ all -> 0x0a34 }
                        r0 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                        java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0a34 }
                        if (r0 != 0) goto L_0x0a37
                        int r0 = android.view.KeyEvent.getDeadChar(r2, r2)     // Catch:{ all -> 0x0a34 }
                        int r6 = 24 - r0
                        long r2 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0a34 }
                        r0 = 52381(0xcc9d, float:7.3401E-41)
                        int r7 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
                        int r7 = r7 + r0
                        char r7 = (char) r7     // Catch:{ all -> 0x0a34 }
                        int r0 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0a34 }
                        byte r0 = (byte) r0     // Catch:{ all -> 0x0a34 }
                        int r8 = 1922 - r0
                        r2 = 0
                        byte r0 = (byte) r2     // Catch:{ all -> 0x0a34 }
                        r3 = 1
                        int r9 = r0 + -1
                        byte r9 = (byte) r9     // Catch:{ all -> 0x0a34 }
                        int r13 = r9 + 1
                        byte r10 = (byte) r13     // Catch:{ all -> 0x0a34 }
                        java.lang.Object[] r11 = new java.lang.Object[r3]     // Catch:{ all -> 0x0a34 }
                        k(r0, r9, r10, r11)     // Catch:{ all -> 0x0a34 }
                        r0 = r11[r2]     // Catch:{ all -> 0x0a34 }
                        r11 = r0
                        java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0a34 }
                        java.lang.Class[] r12 = new java.lang.Class[r3]     // Catch:{ all -> 0x0a34 }
                        java.lang.Class<java.lang.String> r0 = java.lang.String.class
                        r12[r2] = r0     // Catch:{ all -> 0x0a34 }
                        r9 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                        r10 = 0
                        java.lang.Object r0 = com.facetec.sdk.jf.c(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0a34 }
                        goto L_0x0a37
                    L_0x0a34:
                        r0 = move-exception
                        goto L_0x0acb
                    L_0x0a37:
                        java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0a34 }
                        r2 = 0
                        java.lang.Object r0 = r0.invoke(r2, r5)     // Catch:{ all -> 0x0a34 }
                        r2 = 0
                        r3 = 0
                        float r5 = android.util.TypedValue.complexToFraction(r3, r2, r2)     // Catch:{ Exception -> 0x0956 }
                        int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
                        byte r5 = (byte) r2     // Catch:{ Exception -> 0x0956 }
                        long r2 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ Exception -> 0x0956 }
                        r6 = -158741005(0xfffffffff689cdf3, float:-1.3975035E33)
                        r7 = -1
                        int r9 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                        int r2 = -r9
                        int r2 = -r2
                        r3 = r2 ^ r6
                        r2 = r2 & r6
                        r6 = 1
                        int r2 = r2 << r6
                        int r6 = r3 + r2
                        long r2 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ Exception -> 0x0956 }
                        int r7 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
                        int r2 = -r7
                        int r3 = r2 * 960
                        r7 = r3 | -1917(0xfffffffffffff883, float:NaN)
                        r8 = 1
                        int r7 = r7 << r8
                        r3 = r3 ^ -1917(0xfffffffffffff883, float:NaN)
                        int r7 = r7 - r3
                        r3 = -2
                        r8 = r3 ^ r4
                        r9 = r3 & r4
                        r3 = r8 | r9
                        int r3 = ~r3     // Catch:{ Exception -> 0x0956 }
                        r8 = r2 ^ r1
                        r9 = r2 & r1
                        r8 = r8 | r9
                        int r8 = ~r8     // Catch:{ Exception -> 0x0956 }
                        r9 = r3 ^ r8
                        r3 = r3 & r8
                        r3 = r3 | r9
                        int r3 = r3 * 959
                        int r3 = r3 + r7
                        r7 = r3 & 1918(0x77e, float:2.688E-42)
                        r3 = r3 | 1918(0x77e, float:2.688E-42)
                        int r7 = r7 + r3
                        r3 = -2
                        r8 = r3 ^ r1
                        r3 = r3 & r1
                        r3 = r3 | r8
                        int r3 = ~r3     // Catch:{ Exception -> 0x0956 }
                        r8 = r4 ^ r2
                        r2 = r2 & r4
                        r2 = r2 | r8
                        int r2 = ~r2     // Catch:{ Exception -> 0x0956 }
                        r8 = r3 ^ r2
                        r2 = r2 & r3
                        r2 = r2 | r8
                        int r2 = r2 * 959
                        r3 = r7 & r2
                        r2 = r2 | r7
                        int r3 = r3 + r2
                        short r7 = (short) r3     // Catch:{ Exception -> 0x0956 }
                        long r2 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ Exception -> 0x0956 }
                        int r8 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
                        int r2 = -r8
                        int r2 = -r2
                        r3 = r2 ^ -64
                        r2 = r2 & -64
                        r8 = 1
                        int r2 = r2 << r8
                        int r2 = r2 + r3
                        int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ Exception -> 0x0956 }
                        int r3 = r3 >> 16
                        int r3 = -r3
                        r9 = -1776077843(0xffffffff962333ed, float:-1.318342E-25)
                        r10 = r3 | r9
                        int r10 = r10 << r8
                        r3 = r3 ^ r9
                        int r9 = r10 - r3
                        java.lang.Object[] r3 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x0956 }
                        r8 = r2
                        r10 = r3
                        i(r5, r6, r7, r8, r9, r10)     // Catch:{ Exception -> 0x0956 }
                        r2 = 0
                        r3 = r3[r2]     // Catch:{ Exception -> 0x0956 }
                        java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0956 }
                        boolean r0 = r0.equals(r3)     // Catch:{ Exception -> 0x0956 }
                        goto L_0x0ad3
                    L_0x0acb:
                        java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0956 }
                        if (r2 == 0) goto L_0x0ad2
                        throw r2     // Catch:{ Exception -> 0x0956 }
                    L_0x0ad2:
                        throw r0     // Catch:{ Exception -> 0x0956 }
                    L_0x0ad3:
                        if (r0 == 0) goto L_0x0ad8
                        r10 = 8
                        goto L_0x0ada
                    L_0x0ad8:
                        r10 = 37
                    L_0x0ada:
                        r0 = 37
                        if (r10 == r0) goto L_0x0bc1
                        r0 = r1 & -11
                        r2 = r4 & 10
                        r0 = r0 | r2
                        r2 = 4
                        java.lang.Object[] r2 = new java.lang.Object[r2]
                        r3 = 1
                        int[] r5 = new int[r3]
                        r6 = 0
                        r2[r6] = r5
                        int[] r5 = new int[r3]
                        r7 = 2
                        r2[r7] = r5
                        int[] r7 = new int[r3]
                        r8 = 3
                        r2[r8] = r7
                        int[] r7 = (int[]) r7
                        r7[r6] = r1
                        int[] r5 = (int[]) r5
                        r5[r6] = r0
                        r5 = 0
                        r2[r3] = r5
                        int r0 = android.os.Process.myUid()
                        int r3 = ~r0
                        r5 = -1171123097(0xffffffffba321467, float:-6.7932013E-4)
                        r5 = r5 | r3
                        int r5 = ~r5
                        r6 = 1157982336(0x45056880, float:2134.5312)
                        r5 = r5 | r6
                        r7 = 181965629(0xad8933d, float:2.0855428E-32)
                        r3 = r3 | r7
                        int r3 = ~r3
                        r3 = r3 | r5
                        int r3 = r3 * 464
                        r5 = 1945524709(0x73f659e5, float:3.9035898E31)
                        int r3 = r3 + r5
                        r5 = -13140761(0xffffffffff377ce7, float:-2.4389725E38)
                        r5 = r5 | r0
                        int r5 = r5 * -464
                        int r5 = r5 + r3
                        r0 = r0 | r7
                        int r0 = ~r0
                        r0 = r0 | r6
                        int r0 = r0 * 464
                        int r0 = r0 + r5
                        int r3 = com.facetec.sdk.gh.AnonymousClass5.d()
                        int r5 = r0 * 628
                        int r5 = -r5
                        int r5 = -r5
                        r6 = 10048(0x2740, float:1.408E-41)
                        r7 = r6 ^ r5
                        r5 = r5 & r6
                        r6 = 1
                        int r5 = r5 << r6
                        int r7 = r7 + r5
                        r5 = r0 ^ r3
                        r8 = r0 & r3
                        r5 = r5 | r8
                        r8 = -17
                        r5 = r5 | r8
                        int r5 = r5 * -627
                        r8 = r7 | r5
                        int r8 = r8 << r6
                        r5 = r5 ^ r7
                        int r8 = r8 - r5
                        int r5 = ~r0
                        r6 = r5 ^ r3
                        r5 = r5 & r3
                        r5 = r5 | r6
                        int r5 = ~r5
                        r6 = r5 ^ 16
                        r5 = r5 & 16
                        r5 = r5 | r6
                        int r5 = r5 * -627
                        int r5 = r5 + r8
                        int r6 = ~r3
                        r7 = r6 ^ r0
                        r0 = r0 & r6
                        r0 = r0 | r7
                        int r0 = ~r0
                        r6 = r3 ^ 16
                        r3 = r3 & 16
                        r3 = r3 | r6
                        int r3 = ~r3
                        r6 = r0 ^ r3
                        r0 = r0 & r3
                        r0 = r0 | r6
                        int r0 = r0 * 627
                        int r0 = r0 + r5
                        int r3 = r0 * -711
                        r5 = r35
                        int r6 = r5 * 713
                        int r6 = r6 + r3
                        int r3 = ~r5
                        r7 = r3 | r0
                        int r7 = ~r7
                        r8 = r4 ^ r0
                        r9 = r4 & r0
                        r8 = r8 | r9
                        int r8 = ~r8
                        r9 = r7 ^ r8
                        r7 = r7 & r8
                        r7 = r7 | r9
                        int r7 = r7 * -712
                        int r7 = -r7
                        int r7 = -r7
                        r9 = r6 ^ r7
                        r6 = r6 & r7
                        r7 = 1
                        int r6 = r6 << r7
                        int r9 = r9 + r6
                        r3 = r3 | r4
                        r4 = r3 ^ r0
                        r3 = r3 & r0
                        r3 = r3 | r4
                        int r3 = ~r3
                        r4 = r0 ^ r5
                        r0 = r0 & r5
                        r0 = r0 | r4
                        r4 = r0 ^ r1
                        r0 = r0 & r1
                        r0 = r0 | r4
                        int r0 = ~r0
                        r1 = r3 ^ r0
                        r0 = r0 & r3
                        r0 = r0 | r1
                        int r0 = r0 * -712
                        r1 = r9 & r0
                        r0 = r0 | r9
                        int r1 = r1 + r0
                        int r0 = ~r5
                        r3 = r0 ^ r8
                        r0 = r0 & r8
                        r0 = r0 | r3
                        int r0 = r0 * 712
                        int r0 = r0 + r1
                        int r1 = r0 << 13
                        r3 = r0 & r1
                        int r3 = ~r3
                        r0 = r0 | r1
                        r0 = r0 & r3
                        int r1 = r0 >>> 17
                        r3 = r0 & r1
                        int r3 = ~r3
                        r0 = r0 | r1
                        r0 = r0 & r3
                        int r1 = r0 << 5
                        r0 = r0 ^ r1
                        r3 = 0
                        r1 = r2[r3]
                        int[] r1 = (int[]) r1
                        r1[r3] = r0
                        return r2
                    L_0x0bc1:
                        r5 = r35
                    L_0x0bc3:
                        r3 = 0
                        r2 = 4
                        goto L_0x0bc8
                    L_0x0bc6:
                        r5 = r2
                        goto L_0x0bc3
                    L_0x0bc8:
                        java.lang.Object[] r0 = new java.lang.Object[r2]
                        r2 = 1
                        int[] r4 = new int[r2]
                        r0[r3] = r4
                        int[] r4 = new int[r2]
                        r6 = 2
                        r0[r6] = r4
                        int[] r6 = new int[r2]
                        r7 = 3
                        r0[r7] = r6
                        int[] r6 = (int[]) r6
                        r6[r3] = r1
                        int[] r4 = (int[]) r4
                        r4[r3] = r1
                        r1 = 0
                        r0[r2] = r1
                        long r1 = android.os.SystemClock.uptimeMillis()
                        int r2 = (int) r1
                        int r1 = ~r2
                        r3 = -304612073(0xffffffffedd7fd17, float:-8.3556555E27)
                        r3 = r3 | r1
                        int r3 = ~r3
                        r4 = -541487105(0xffffffffdfb98fff, float:-2.6742372E19)
                        r4 = r4 | r2
                        int r4 = ~r4
                        r3 = r3 | r4
                        r4 = -202377478(0xfffffffff3eff6fa, float:-3.8023933E31)
                        r4 = r4 | r2
                        int r4 = ~r4
                        r3 = r3 | r4
                        r4 = 765(0x2fd, float:1.072E-42)
                        int r3 = r3 * 765
                        r4 = -1693442804(0xffffffff9b101d0c, float:-1.1920786E-22)
                        int r3 = r3 + r4
                        r4 = -846099177(0xffffffffcd918d17, float:-3.05242848E8)
                        r6 = r4 | r1
                        int r6 = ~r6
                        r7 = 304612072(0x122802e8, float:5.3015035E-28)
                        r6 = r6 | r7
                        int r6 = r6 * 1530
                        int r6 = r6 + r3
                        r2 = r2 | r4
                        int r2 = ~r2
                        r3 = -202377478(0xfffffffff3eff6fa, float:-3.8023933E31)
                        r1 = r1 | r3
                        int r1 = ~r1
                        r1 = r1 | r2
                        r2 = 765(0x2fd, float:1.072E-42)
                        int r1 = r1 * 765
                        int r1 = r1 + r6
                        int r2 = com.facetec.sdk.ad.c()
                        int r3 = r1 * -112
                        int r4 = r5 * -112
                        r6 = r3 | r4
                        r7 = 1
                        int r6 = r6 << r7
                        r3 = r3 ^ r4
                        int r6 = r6 - r3
                        int r3 = ~r5
                        int r4 = ~r2
                        r7 = r3 ^ r4
                        r3 = r3 & r4
                        r3 = r3 | r7
                        int r4 = ~r3
                        r4 = r4 | r1
                        int r4 = r4 * 226
                        r7 = r6 | r4
                        r8 = 1
                        int r7 = r7 << r8
                        r4 = r4 ^ r6
                        int r7 = r7 - r4
                        int r4 = ~r1
                        r6 = r4 ^ r5
                        r8 = r4 & r5
                        r6 = r6 | r8
                        int r6 = ~r6
                        r4 = r4 | r2
                        int r4 = ~r4
                        r8 = r6 ^ r4
                        r4 = r4 & r6
                        r4 = r4 | r8
                        r1 = r1 | r3
                        int r1 = ~r1
                        r1 = r1 | r4
                        int r1 = r1 * -113
                        int r1 = r1 + r7
                        int r3 = ~r5
                        r4 = r3 ^ r2
                        r2 = r2 & r3
                        r2 = r2 | r4
                        int r2 = ~r2
                        int r2 = r2 * 113
                        int r2 = -r2
                        int r2 = -r2
                        r3 = r1 ^ r2
                        r1 = r1 & r2
                        r2 = 1
                        int r1 = r1 << r2
                        int r3 = r3 + r1
                        int r1 = r3 << 13
                        int r2 = ~r1
                        r2 = r2 & r3
                        int r3 = ~r3
                        r1 = r1 & r3
                        r1 = r1 | r2
                        int r2 = r1 >>> 17
                        int r3 = ~r2
                        r3 = r3 & r1
                        int r1 = ~r1
                        r1 = r1 & r2
                        r1 = r1 | r3
                        int r2 = r1 << 5
                        r3 = r1 & r2
                        int r3 = ~r3
                        r1 = r1 | r2
                        r1 = r1 & r3
                        r2 = 0
                        r3 = r0[r2]
                        int[] r3 = (int[]) r3
                        r3[r2] = r1
                        return r0
                    L_0x0c7b:
                        java.lang.Throwable r1 = r0.getCause()
                        if (r1 == 0) goto L_0x0c82
                        throw r1
                    L_0x0c82:
                        throw r0
                    L_0x0c83:
                        r0 = move-exception
                        java.lang.Throwable r1 = r0.getCause()
                        if (r1 == 0) goto L_0x0c8b
                        throw r1
                    L_0x0c8b:
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fa.AnonymousClass15.a(android.content.Context, int, int, int):java.lang.Object[]");
                }
            };
        }
        if (c9 != et.c.ALLOW) {
            StringBuilder sb = new StringBuilder("Unable to create instance of ");
            sb.append(d9);
            sb.append("; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
            final String obj = sb.toString();
            return new fk<T>() {
                private static final byte[] $$a = null;
                private static final int $$b = 0;

                /* renamed from: c  reason: collision with root package name */
                public static int f11208c;

                /* renamed from: d  reason: collision with root package name */
                private static int f11209d = 0;

                /* renamed from: e  reason: collision with root package name */
                public static int f11210e;

                /* renamed from: i  reason: collision with root package name */
                private static int f11211i = 1;

                static {
                    init$0();
                }

                public static void d(long j, long j5) {
                    int i6 = f11211i;
                    f11209d = (((i6 ^ 38) + ((i6 & 38) << 1)) - 1) % 128;
                    Class<bu.a> cls = bu.a.class;
                    Object obj = cls.getField("b").get((Object) null);
                    int i9 = f11209d;
                    int i10 = i9 ^ 89;
                    int i11 = (i9 & 89) << 1;
                    f11211i = ((i10 & i11) + (i10 | i11)) % 128;
                    f11211i = ((i9 ^ 115) + ((i9 & 115) << 1)) % 128;
                    try {
                        Object[] objArr = new Object[2];
                        objArr[1] = obj;
                        objArr[0] = null;
                        byte[] bArr = $$a;
                        byte b9 = (byte) bArr[9];
                        byte b10 = (byte) (b9 - 1);
                        Object[] objArr2 = new Object[1];
                        f(b9, b10, (byte) b10, objArr2);
                        Class<?> cls2 = Class.forName((String) objArr2[0]);
                        byte b11 = bArr[9];
                        byte b12 = (byte) b11;
                        Object[] objArr3 = new Object[1];
                        f((byte) (b11 - 1), b12, (byte) b12, objArr3);
                        Method method = cls2.getMethod((String) objArr3[0], new Class[]{Context.class, cls});
                        method.setAccessible(true);
                        method.invoke((Object) null, objArr);
                        int i12 = f11209d + 47;
                        f11211i = i12 % 128;
                        if (i12 % 2 == 0) {
                            throw null;
                        }
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th;
                    }
                }

                /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static void f(byte r5, short r6, byte r7, java.lang.Object[] r8) {
                    /*
                        int r6 = r6 * 17
                        int r6 = r6 + 4
                        int r7 = r7 * 17
                        int r0 = 18 - r7
                        int r5 = r5 * 2
                        int r5 = r5 + 97
                        byte[] r1 = $$a
                        byte[] r0 = new byte[r0]
                        int r7 = 17 - r7
                        r2 = 0
                        if (r1 != 0) goto L_0x0018
                        r4 = r7
                        r3 = 0
                        goto L_0x002a
                    L_0x0018:
                        r3 = 0
                    L_0x0019:
                        byte r4 = (byte) r5
                        r0[r3] = r4
                        if (r3 != r7) goto L_0x0026
                        java.lang.String r5 = new java.lang.String
                        r5.<init>(r0, r2)
                        r8[r2] = r5
                        return
                    L_0x0026:
                        int r3 = r3 + 1
                        byte r4 = r1[r6]
                    L_0x002a:
                        int r4 = -r4
                        int r5 = r5 + r4
                        int r5 = r5 + 3
                        int r6 = r6 + 1
                        goto L_0x0019
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fa.AnonymousClass14.f(byte, short, byte, java.lang.Object[]):void");
                }

                public static void init$0() {
                    $$a = new byte[]{14, 75, -36, 121, -9, 5, 66, -53, 8, 1, 1, -12, 18, 5, 56, -66, 18, -4, 64, -49, -16};
                    $$b = 59;
                }

                public final T a() {
                    throw new eg(obj);
                }

                public static int d() {
                    int i6 = f11208c;
                    int i9 = i6 % 7183838;
                    f11208c = i6 + 1;
                    if (i9 != 0) {
                        return f11210e;
                    }
                    int priority = Thread.currentThread().getPriority();
                    f11210e = priority;
                    return priority;
                }
            };
        } else if (this.f11184d) {
            return new fk() {

                /* renamed from: d  reason: collision with root package name */
                public static int f11204d;

                /* renamed from: e  reason: collision with root package name */
                public static int f11205e;

                public static int c() {
                    int i6 = f11204d;
                    int i9 = i6 % 6574540;
                    f11204d = i6 + 1;
                    if (i9 != 0) {
                        return f11205e;
                    }
                    int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                    f11205e = elapsedCpuTime;
                    return elapsedCpuTime;
                }

                public final Object a() {
                    try {
                        return fr.f11378e.c(d9);
                    } catch (Exception e9) {
                        StringBuilder sb = new StringBuilder("Unable to create instance of ");
                        sb.append(d9);
                        sb.append(". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.");
                        throw new RuntimeException(sb.toString(), e9);
                    }
                }
            };
        } else {
            StringBuilder sb2 = new StringBuilder("Unable to create instance of ");
            sb2.append(d9);
            sb2.append("; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
            final String obj2 = sb2.toString();
            return new fk() {

                /* renamed from: a  reason: collision with root package name */
                public static int f11200a;

                /* renamed from: c  reason: collision with root package name */
                public static int f11201c;

                public static int e() {
                    int i6 = f11200a;
                    int i9 = i6 % 9041762;
                    f11200a = i6 + 1;
                    if (i9 != 0) {
                        return f11201c;
                    }
                    int myTid = Process.myTid();
                    f11201c = myTid;
                    return myTid;
                }

                public final Object a() {
                    throw new eg(obj2);
                }
            };
        }
    }
}
