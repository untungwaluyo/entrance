package com.facetec.sdk;

import android.os.SystemClock;
import android.support.v4.media.session.h;
import com.facetec.sdk.et;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ga implements ex {

    /* renamed from: d  reason: collision with root package name */
    public static int f11468d;

    /* renamed from: e  reason: collision with root package name */
    public static int f11469e;

    /* renamed from: a  reason: collision with root package name */
    private final ff f11470a;

    /* renamed from: b  reason: collision with root package name */
    private final ee f11471b;

    /* renamed from: c  reason: collision with root package name */
    private final fa f11472c;

    /* renamed from: f  reason: collision with root package name */
    private final List<et> f11473f;

    /* renamed from: i  reason: collision with root package name */
    private final ft f11474i;

    public static final class a<T> extends d<T, T> {

        /* renamed from: a  reason: collision with root package name */
        public static int f11487a;

        /* renamed from: b  reason: collision with root package name */
        public static int f11488b;

        /* renamed from: c  reason: collision with root package name */
        private final fk<T> f11489c;

        public a(fk<T> fkVar, Map<String, b> map) {
            super(map);
            this.f11489c = fkVar;
        }

        public static int a() {
            int i6 = f11487a;
            int i9 = i6 % 9135768;
            f11487a = i6 + 1;
            if (i9 != 0) {
                return f11488b;
            }
            int elapsedRealtime = (int) SystemClock.elapsedRealtime();
            f11488b = elapsedRealtime;
            return elapsedRealtime;
        }

        public final T d() {
            return this.f11489c.a();
        }

        public final T e(T t2) {
            return t2;
        }

        public final void d(T t2, gm gmVar, b bVar) {
            bVar.e(gmVar, (Object) t2);
        }
    }

    public static abstract class b {

        /* renamed from: f  reason: collision with root package name */
        public static int f11490f;
        public static int j;

        /* renamed from: b  reason: collision with root package name */
        final String f11491b;

        /* renamed from: c  reason: collision with root package name */
        final String f11492c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f11493d;

        /* renamed from: g  reason: collision with root package name */
        final boolean f11494g;

        public b(String str, String str2, boolean z9, boolean z10) {
            this.f11492c = str;
            this.f11491b = str2;
            this.f11493d = z9;
            this.f11494g = z10;
        }

        public static int e() {
            int i6 = j;
            int i9 = i6 % 7953997;
            j = i6 + 1;
            if (i9 != 0) {
                return f11490f;
            }
            int i10 = h.i(1274965581);
            f11490f = i10;
            return i10;
        }

        public abstract void d(gm gmVar, int i6, Object[] objArr);

        public abstract void e(gm gmVar, Object obj);

        public abstract void e(gr grVar, Object obj);
    }

    public ga(fa faVar, ee eeVar, ff ffVar, ft ftVar, List<et> list) {
        this.f11472c = faVar;
        this.f11471b = eeVar;
        this.f11470a = ffVar;
        this.f11474i = ftVar;
        this.f11473f = list;
    }

    public static /* synthetic */ void b(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (!fl.b(accessibleObject, obj)) {
            String a3 = ge.a(accessibleObject, true);
            StringBuilder sb = new StringBuilder();
            sb.append(a3);
            sb.append(" is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
            throw new eg(sb.toString());
        }
    }

    private boolean d(Field field, boolean z9) {
        List<dw> list;
        ff ffVar = this.f11470a;
        if (ffVar.b(field.getType()) || ffVar.a(z9)) {
            return false;
        }
        ff ffVar2 = this.f11470a;
        if ((ffVar2.f11280e & field.getModifiers()) != 0) {
            return false;
        }
        if ((ffVar2.f11277b != -1.0d && !ffVar2.b((fb) field.getAnnotation(fb.class), (ez) field.getAnnotation(ez.class))) || field.isSynthetic()) {
            return false;
        }
        if (ffVar2.f11279d) {
            eu euVar = (eu) field.getAnnotation(eu.class);
            if (euVar == null) {
                return false;
            }
            if (z9) {
                if (!euVar.e()) {
                    return false;
                }
            } else if (!euVar.b()) {
                return false;
            }
        }
        if ((!ffVar2.f11278c && ff.e(field.getType())) || ff.c(field.getType())) {
            return false;
        }
        if (z9) {
            list = ffVar2.j;
        } else {
            list = ffVar2.f11281f;
        }
        if (list.isEmpty()) {
            return true;
        }
        new eb(field);
        for (dw d9 : list) {
            if (d9.d()) {
                return false;
            }
        }
        return true;
    }

    public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
        Class<? super T> d9 = gjVar.d();
        if (!Object.class.isAssignableFrom(d9)) {
            return null;
        }
        et.c c9 = fl.c(this.f11473f, d9);
        if (c9 != et.c.BLOCK_ALL) {
            boolean z9 = c9 == et.c.BLOCK_INACCESSIBLE;
            if (ge.c((Class<?>) d9)) {
                return new c(d9, a(eaVar, gjVar, d9, z9, true), z9);
            }
            return new a(this.f11472c.c(gjVar), a(eaVar, gjVar, d9, z9, false));
        }
        StringBuilder sb = new StringBuilder("ReflectionAccessFilter does not permit using reflection for ");
        sb.append(d9);
        sb.append(". Register a TypeAdapter for this type or adjust the access filter.");
        throw new eg(sb.toString());
    }

    public static final class c<T> extends d<T, Object[]> {

        /* renamed from: c  reason: collision with root package name */
        private static Map<Class<?>, Object> f11495c;

        /* renamed from: a  reason: collision with root package name */
        private final Object[] f11496a;

        /* renamed from: b  reason: collision with root package name */
        private final Constructor<T> f11497b;

        /* renamed from: i  reason: collision with root package name */
        private final Map<String, Integer> f11498i = new HashMap();

        static {
            HashMap hashMap = new HashMap();
            hashMap.put(Byte.TYPE, (byte) 0);
            hashMap.put(Short.TYPE, (short) 0);
            hashMap.put(Integer.TYPE, 0);
            hashMap.put(Long.TYPE, 0L);
            hashMap.put(Float.TYPE, Float.valueOf(0.0f));
            hashMap.put(Double.TYPE, Double.valueOf(0.0d));
            hashMap.put(Character.TYPE, 0);
            hashMap.put(Boolean.TYPE, Boolean.FALSE);
            f11495c = hashMap;
        }

        public c(Class<T> cls, Map<String, b> map, boolean z9) {
            super(map);
            Constructor<T> d9 = ge.d(cls);
            this.f11497b = d9;
            if (z9) {
                ga.b((Object) null, d9);
            } else {
                ge.d((AccessibleObject) d9);
            }
            String[] b9 = ge.b((Class<?>) cls);
            for (int i6 = 0; i6 < b9.length; i6++) {
                this.f11498i.put(b9[i6], Integer.valueOf(i6));
            }
            Class[] parameterTypes = this.f11497b.getParameterTypes();
            this.f11496a = new Object[parameterTypes.length];
            for (int i9 = 0; i9 < parameterTypes.length; i9++) {
                this.f11496a[i9] = f11495c.get(parameterTypes[i9]);
            }
        }

        public final /* synthetic */ void d(Object obj, gm gmVar, b bVar) {
            Object[] objArr = (Object[]) obj;
            Integer num = this.f11498i.get(bVar.f11491b);
            if (num != null) {
                bVar.d(gmVar, num.intValue(), objArr);
                return;
            }
            StringBuilder sb = new StringBuilder("Could not find the index in the constructor '");
            sb.append(ge.e(this.f11497b));
            sb.append("' for field with name '");
            sb.append(bVar.f11491b);
            sb.append("', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
            throw new IllegalStateException(sb.toString());
        }

        /* access modifiers changed from: private */
        /* renamed from: d */
        public T e(Object[] objArr) {
            try {
                return this.f11497b.newInstance(objArr);
            } catch (IllegalAccessException e9) {
                throw ge.b(e9);
            } catch (IllegalArgumentException | InstantiationException e10) {
                StringBuilder sb = new StringBuilder("Failed to invoke constructor '");
                sb.append(ge.e(this.f11497b));
                sb.append("' with args ");
                sb.append(Arrays.toString(objArr));
                throw new RuntimeException(sb.toString(), e10);
            } catch (InvocationTargetException e11) {
                StringBuilder sb2 = new StringBuilder("Failed to invoke constructor '");
                sb2.append(ge.e(this.f11497b));
                sb2.append("' with args ");
                sb2.append(Arrays.toString(objArr));
                throw new RuntimeException(sb2.toString(), e11.getCause());
            }
        }

        public final /* synthetic */ Object d() {
            return (Object[]) this.f11496a.clone();
        }
    }

    public static abstract class d<T, A> extends ey<T> {

        /* renamed from: d  reason: collision with root package name */
        public static int f11499d;

        /* renamed from: e  reason: collision with root package name */
        public static int f11500e;

        /* renamed from: c  reason: collision with root package name */
        private Map<String, b> f11501c;

        public d(Map<String, b> map) {
            this.f11501c = map;
        }

        public static int c() {
            int i6 = f11499d;
            int i9 = i6 % 5724506;
            f11499d = i6 + 1;
            if (i9 != 0) {
                return f11500e;
            }
            int activeCount = Thread.activeCount();
            f11500e = activeCount;
            return activeCount;
        }

        public final void b(gr grVar, T t2) {
            if (t2 == null) {
                grVar.f();
                return;
            }
            grVar.d();
            try {
                for (b e9 : this.f11501c.values()) {
                    e9.e(grVar, (Object) t2);
                }
                grVar.b();
            } catch (IllegalAccessException e10) {
                throw ge.b(e10);
            }
        }

        public abstract A d();

        public abstract void d(A a3, gm gmVar, b bVar);

        public abstract T e(A a3);

        public final T b(gm gmVar) {
            if (gmVar.h() == gi.NULL) {
                gmVar.m();
                return null;
            }
            Object d9 = d();
            try {
                gmVar.c();
                while (gmVar.d()) {
                    b bVar = this.f11501c.get(gmVar.j());
                    if (bVar != null) {
                        if (bVar.f11494g) {
                            d(d9, gmVar, bVar);
                        }
                    }
                    gmVar.n();
                }
                gmVar.b();
                return e(d9);
            } catch (IllegalStateException e9) {
                throw new ep((Throwable) e9);
            } catch (IllegalAccessException e10) {
                throw ge.b(e10);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x021c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0207 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.Map<java.lang.String, com.facetec.sdk.ga.b> a(com.facetec.sdk.ea r41, com.facetec.sdk.gj<?> r42, java.lang.Class<?> r43, boolean r44, boolean r45) {
        /*
            r40 = this;
            r15 = r40
            r14 = r41
            r13 = r43
            java.util.LinkedHashMap r12 = new java.util.LinkedHashMap
            r12.<init>()
            boolean r0 = r43.isInterface()
            if (r0 == 0) goto L_0x0012
            return r12
        L_0x0012:
            java.lang.reflect.Type r11 = r42.a()
            r16 = r42
            r0 = r44
            r10 = r13
        L_0x001b:
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            if (r10 == r1) goto L_0x0260
            java.lang.reflect.Field[] r9 = r10.getDeclaredFields()
            r8 = 1
            r7 = 0
            if (r10 == r13) goto L_0x003b
            int r1 = r9.length
            if (r1 <= 0) goto L_0x003b
            java.util.List<com.facetec.sdk.et> r0 = r15.f11473f
            com.facetec.sdk.et$c r0 = com.facetec.sdk.fl.c(r0, r10)
            com.facetec.sdk.et$c r1 = com.facetec.sdk.et.c.BLOCK_ALL
            if (r0 == r1) goto L_0x003e
            com.facetec.sdk.et$c r1 = com.facetec.sdk.et.c.BLOCK_INACCESSIBLE
            if (r0 != r1) goto L_0x003a
            r0 = 1
            goto L_0x003b
        L_0x003a:
            r0 = 0
        L_0x003b:
            r17 = r0
            goto L_0x005f
        L_0x003e:
            com.facetec.sdk.eg r0 = new com.facetec.sdk.eg
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ReflectionAccessFilter does not permit using reflection for "
            r1.<init>(r2)
            r1.append(r10)
            java.lang.String r2 = " (supertype of "
            r1.append(r2)
            r1.append(r13)
            java.lang.String r2 = "). Register a TypeAdapter for this type or adjust the access filter."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x005f:
            int r6 = r9.length
            r5 = 0
        L_0x0061:
            if (r5 >= r6) goto L_0x023c
            r4 = r9[r5]
            boolean r0 = r15.d(r4, r8)
            boolean r1 = r15.d(r4, r7)
            if (r0 != 0) goto L_0x0083
            if (r1 == 0) goto L_0x0072
            goto L_0x0083
        L_0x0072:
            r31 = r5
            r32 = r6
            r36 = r9
            r44 = r10
            r37 = r11
            r0 = r12
            r33 = 0
            r35 = 1
            goto L_0x0207
        L_0x0083:
            java.lang.Class<com.facetec.sdk.ew> r2 = com.facetec.sdk.ew.class
            r18 = 0
            if (r45 == 0) goto L_0x00d0
            int r3 = r4.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isStatic(r3)
            if (r3 == 0) goto L_0x0098
            r20 = r18
            r19 = 0
            goto L_0x00d4
        L_0x0098:
            java.lang.reflect.Method r3 = com.facetec.sdk.ge.a((java.lang.Class<?>) r10, (java.lang.reflect.Field) r4)
            if (r17 != 0) goto L_0x00a1
            com.facetec.sdk.ge.d((java.lang.reflect.AccessibleObject) r3)
        L_0x00a1:
            java.lang.annotation.Annotation r19 = r3.getAnnotation(r2)
            if (r19 == 0) goto L_0x00cb
            java.lang.annotation.Annotation r19 = r4.getAnnotation(r2)
            if (r19 == 0) goto L_0x00ae
            goto L_0x00cb
        L_0x00ae:
            java.lang.String r0 = com.facetec.sdk.ge.a((java.lang.reflect.AccessibleObject) r3, (boolean) r7)
            com.facetec.sdk.eg r1 = new com.facetec.sdk.eg
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "@SerializedName on "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = " is not supported"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>((java.lang.String) r0)
            throw r1
        L_0x00cb:
            r19 = r1
            r20 = r3
            goto L_0x00d4
        L_0x00d0:
            r19 = r1
            r20 = r18
        L_0x00d4:
            if (r17 != 0) goto L_0x00db
            if (r20 != 0) goto L_0x00db
            com.facetec.sdk.ge.d((java.lang.reflect.AccessibleObject) r4)
        L_0x00db:
            java.lang.reflect.Type r1 = r16.a()
            java.lang.reflect.Type r3 = r4.getGenericType()
            java.lang.reflect.Type r21 = com.facetec.sdk.fd.d(r1, r10, r3)
            java.lang.annotation.Annotation r1 = r4.getAnnotation(r2)
            com.facetec.sdk.ew r1 = (com.facetec.sdk.ew) r1
            if (r1 != 0) goto L_0x00fb
            com.facetec.sdk.ee r1 = r15.f11471b
            java.lang.String r1 = r1.c(r4)
            java.util.List r1 = java.util.Collections.singletonList(r1)
        L_0x00f9:
            r7 = r1
            goto L_0x0119
        L_0x00fb:
            java.lang.String r2 = r1.c()
            java.lang.String[] r1 = r1.e()
            int r3 = r1.length
            if (r3 != 0) goto L_0x010b
            java.util.List r1 = java.util.Collections.singletonList(r2)
            goto L_0x00f9
        L_0x010b:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r7 = r1.length
            int r7 = r7 + r8
            r3.<init>(r7)
            r3.add(r2)
            java.util.Collections.addAll(r3, r1)
            r7 = r3
        L_0x0119:
            int r3 = r7.size()
            r1 = r18
            r2 = 0
        L_0x0120:
            if (r2 >= r3) goto L_0x01f4
            java.lang.Object r22 = r7.get(r2)
            r13 = r22
            java.lang.String r13 = (java.lang.String) r13
            if (r2 == 0) goto L_0x012f
            r22 = 0
            goto L_0x0131
        L_0x012f:
            r22 = r0
        L_0x0131:
            com.facetec.sdk.gj r0 = com.facetec.sdk.gj.d(r21)
            java.lang.Class r8 = r0.d()
            r23 = r1
            boolean r1 = r8 instanceof java.lang.Class
            if (r1 == 0) goto L_0x0148
            boolean r1 = r8.isPrimitive()
            if (r1 == 0) goto L_0x0148
            r24 = 1
            goto L_0x014a
        L_0x0148:
            r24 = 0
        L_0x014a:
            int r1 = r4.getModifiers()
            boolean r8 = java.lang.reflect.Modifier.isStatic(r1)
            if (r8 == 0) goto L_0x015d
            boolean r1 = java.lang.reflect.Modifier.isFinal(r1)
            if (r1 == 0) goto L_0x015d
            r25 = 1
            goto L_0x015f
        L_0x015d:
            r25 = 0
        L_0x015f:
            java.lang.Class<com.facetec.sdk.ev> r1 = com.facetec.sdk.ev.class
            java.lang.annotation.Annotation r1 = r4.getAnnotation(r1)
            com.facetec.sdk.ev r1 = (com.facetec.sdk.ev) r1
            if (r1 == 0) goto L_0x0170
            com.facetec.sdk.fa r8 = r15.f11472c
            com.facetec.sdk.ey r1 = com.facetec.sdk.ft.e(r8, r14, r0, r1)
            goto L_0x0172
        L_0x0170:
            r1 = r18
        L_0x0172:
            if (r1 == 0) goto L_0x0177
            r26 = 1
            goto L_0x0179
        L_0x0177:
            r26 = 0
        L_0x0179:
            if (r1 != 0) goto L_0x017f
            com.facetec.sdk.ey r1 = r14.d(r0)
        L_0x017f:
            r27 = r1
            com.facetec.sdk.ga$3 r8 = new com.facetec.sdk.ga$3
            java.lang.String r28 = r4.getName()
            r29 = r0
            r0 = r8
            r15 = r23
            r1 = r40
            r23 = r2
            r2 = r13
            r30 = r3
            r3 = r28
            r28 = r4
            r4 = r22
            r31 = r5
            r5 = r19
            r32 = r6
            r6 = r17
            r34 = r7
            r33 = 0
            r7 = r20
            r42 = r15
            r35 = 1
            r15 = r8
            r8 = r28
            r36 = r9
            r9 = r26
            r44 = r10
            r10 = r27
            r37 = r11
            r11 = r41
            r38 = r12
            r12 = r29
            r39 = r13
            r13 = r24
            r14 = r25
            r0.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r38
            r1 = r39
            java.lang.Object r1 = r0.put(r1, r15)
            com.facetec.sdk.ga$b r1 = (com.facetec.sdk.ga.b) r1
            if (r42 != 0) goto L_0x01d4
            goto L_0x01d6
        L_0x01d4:
            r1 = r42
        L_0x01d6:
            int r2 = r23 + 1
            r15 = r40
            r14 = r41
            r13 = r43
            r10 = r44
            r12 = r0
            r0 = r22
            r4 = r28
            r3 = r30
            r5 = r31
            r6 = r32
            r7 = r34
            r9 = r36
            r11 = r37
            r8 = 1
            goto L_0x0120
        L_0x01f4:
            r42 = r1
            r31 = r5
            r32 = r6
            r36 = r9
            r44 = r10
            r37 = r11
            r0 = r12
            r33 = 0
            r35 = 1
            if (r42 != 0) goto L_0x021c
        L_0x0207:
            int r5 = r31 + 1
            r15 = r40
            r14 = r41
            r13 = r43
            r10 = r44
            r12 = r0
            r6 = r32
            r9 = r36
            r11 = r37
            r7 = 0
            r8 = 1
            goto L_0x0061
        L_0x021c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = r37
            r1.append(r2)
            java.lang.String r2 = " declares multiple JSON fields named "
            r1.append(r2)
            r2 = r42
            java.lang.String r2 = r2.f11492c
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x023c:
            r44 = r10
            r2 = r11
            r0 = r12
            java.lang.reflect.Type r1 = r16.a()
            java.lang.reflect.Type r3 = r44.getGenericSuperclass()
            r13 = r44
            java.lang.reflect.Type r1 = com.facetec.sdk.fd.d(r1, r13, r3)
            com.facetec.sdk.gj r16 = com.facetec.sdk.gj.d(r1)
            java.lang.Class r10 = r16.d()
            r15 = r40
            r14 = r41
            r13 = r43
            r0 = r17
            goto L_0x001b
        L_0x0260:
            r0 = r12
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ga.a(com.facetec.sdk.ea, com.facetec.sdk.gj, java.lang.Class, boolean, boolean):java.util.Map");
    }

    public static int a() {
        int i6 = f11469e;
        int i9 = i6 % 5001487;
        f11469e = i6 + 1;
        if (i9 != 0) {
            return f11468d;
        }
        int activeCount = Thread.activeCount();
        f11468d = activeCount;
        return activeCount;
    }
}
